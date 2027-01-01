import struct
import subprocess
import tempfile
from pathlib import Path

import numpy as np
from scipy.signal import butter, sosfilt

from render import read_score
from rya import ROOT, S, N, level, space, stems


def vlq(n):
    result = [n & 127]
    while n > 127:
        n >>= 7
        result.insert(0, 128 | (n & 127))
    return bytes(result)


def smooth(x):
    u = np.clip(x, 0, 1)
    return u*u*(3-2*u)


def voice(notes, channel, expressive, tick_rate):
    rng = np.random.default_rng(40+channel)
    events = []

    def send(sec, cmd, *values):
        events.append((round(sec*tick_rate), bytes([cmd+channel, *values])))

    send(0, 192, 53 if channel == 1 else 52)
    for cc, v in [(101,0),(100,0),(6,12),(38,0),(101,127),(100,127)]:
        send(0,176,cc,v)
    groups = [[]]
    for note in notes:
        if groups[-1] and note[0]-sum(groups[-1][-1][:2]) > .125:
            groups.append([])
        groups[-1].append(note)
    for group in groups:
        start = group[0][0]
        end = sum(group[-1][:2])
        pitches = [n[3] for n in group]
        key = round((min(pitches)+max(pitches))/2)
        t = np.arange(start,end,.003)
        age = t-start
        pitch = np.full_like(t,pitches[0])
        strength = 1 if channel == 1 else .48
        gain = np.full_like(t,97.)
        for a,b in zip(group,group[1:]):
            delta = b[3]-a[3]
            width = .041+.016*abs(delta)
            blend = smooth((t-b[0])/width+.62)
            pitch += delta*blend
            if expressive:
                gain += (b[4]-a[4])*.6*blend - 7*np.exp(-((t-b[0])/.065)**2)
        if expressive:
            freq = rng.uniform(4.9,5.55) + .24*np.sin(4*age)
            phase = 2*np.pi*.003*np.cumsum(freq)
            starts = np.array([n[0] for n in group])
            since = t-starts[np.searchsorted(starts,t,side='right')-1]
            depth = smooth((since-.17)/.55)*(.18+.045*np.sin(age*5))
            knots = np.arange(0,age[-1]+.26,.25)
            drift = np.interp(age,knots,rng.normal(0,.039,len(knots)))
            pitch += strength*(drift+depth*np.sin(phase)-.37*np.exp(-age/.065)-.18*smooth(1-(end-t)/.20))
            gain += 9*np.sin(np.pi*age/(end-start))+2*np.sin(phase)+3*np.sin(age*4.7)
            gain *= (.65+.35*smooth(age/.24))*(.35+.65*smooth((end-t)/.28))
        bend = np.rint(8192+(pitch-key)*8192/12).astype(int)
        volume = np.clip(np.rint(gain),0,127).astype(int)
        for i,sec in enumerate(t):
            if not i or bend[i]!=bend[i-1]:
                send(sec,224,bend[i]&127,bend[i]>>7)
            if not i or volume[i]!=volume[i-1]:
                send(sec,176,11,volume[i])
        send(start,144,key,group[0][4])
        send(end,128,key,0)
    data = bytearray()
    prev = 0
    for tick, msg in sorted(events,key=lambda e:e[0]):
        data.extend(vlq(tick-prev)+msg)
        prev = tick
    data.extend(b'\0\xff/\0')
    return b'MTrk'+struct.pack('>I',len(data))+data


def score(path, expressive):
    source = ROOT/'rya.mid'
    notes, _ = read_score(source)
    data = source.read_bytes()
    pos = 14
    for _ in range(2):
        pos += 8+int.from_bytes(data[pos+4:pos+8],'big')
    tempo = data.index(b'\xffQ\x03',14,pos)+3
    rate = int.from_bytes(data[12:14],'big')*1e6/int.from_bytes(data[tempo:tempo+3],'big')
    path.write_bytes(data[:pos]+b''.join(voice([n for n in notes if n[2]==c],c,expressive,rate) for c in (1,2,3)))


def build():
    with tempfile.TemporaryDirectory(dir=ROOT) as folder:
        dry = Path(folder)/'plain.mid'
        score(dry,False)
        plain = list(stems(dry))[1]
    midi = ROOT/'rya_legato.mid'
    score(midi,True)
    harp, lead, harmony, halo = stems(midi)
    t = np.arange(N)/S
    upper = lead-sosfilt(butter(2,1250,fs=S,output='sos'),lead)
    lead = level(lead+upper*(.21*np.sin(3.1*t)+.13*np.sin(4.7*t)))
    choir = level(space(lead,.26,1.8)+.56*space(harmony+.52*halo,1.48,3.8))
    for name,x in [('legato',plain),('breath',lead),('echo',choir),('duet',space(harp,.24,1.7)+.89*choir)]:
        if x.ndim == 1:
            x = np.column_stack([x,x])
        x = level(x)
        x[-S//2:] *= np.linspace(1,0,S//2)[:,None]
        x *= min(.093,.83/np.max(abs(x)))
        subprocess.run(['ffmpeg','-v','error','-y','-f','f32le','-ar',str(S),'-ac','2','-i','-','-ar','44100','-c:a','libvorbis','-b:a','49k',ROOT/f'rya_{name}.ogg'],input=x.astype('<f4').tobytes(),check=True)


if __name__ == '__main__':
    build()
