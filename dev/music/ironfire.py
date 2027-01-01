import base64
import subprocess
from pathlib import Path

import numpy as np
from scipy.signal import resample_poly, sosfilt, butter

from render import read_score

ROOT = Path(__file__).resolve().parent
S = 32000
NAMES = ['bram', 'rya', 'cole', 'necromancer']


def harp_sample(p):
    f = 440 * 2**((p-69)/12)
    t = np.arange(3*S)/S
    x = np.zeros_like(t)
    for h in range(1, min(15, int(11000/f)+1)):
        amp = np.sin(.22*np.pi*h) / h**1.22
        phase = 2*np.pi*h*f*np.sqrt(1 + .000019*(h*h-1))*t
        decay = (1.48 + .0016*f) * (1 + .105*(h*h-1))
        x += amp*np.sin(phase)*np.exp(-decay*t)
    noise = np.random.default_rng(1200+p).normal(size=len(t))
    pluck = sosfilt(butter(2, [1100, 6200], fs=S, btype='bandpass', output='sos'), noise)
    x += .12*pluck*np.exp(-185*t)
    for mode in (197, 312, 493):
        x += .043*np.sin(2*np.pi*mode*t)*np.exp(-19*t)
    return .51*x


def synth(events, length):
    rng = np.random.default_rng(71)
    n = round(length * S)
    layers = np.zeros((4, n, 2), dtype=np.float32)
    harp = {p: harp_sample(p) for _, _, c, p, _ in events if c == 1}
    for start, dur, c, p, vel in events:
        release = .38 if c == 1 else .12
        t = np.arange(round((dur + release)*S))/S
        a = 2*np.pi*440*2**((p-69)/12)*t
        pan = 0 if c == 9 else [-.12,.42,-.42,0][c]
        if c == 9:
            noise = sosfilt(butter(2, [980, 7900], fs=S, btype='bandpass', output='sos'), rng.normal(size=len(t)))
            if p == 36:
                x = .91*np.sin(2*np.pi*(68*t + 2.6*(1-np.exp(-55*t)))) + .24*noise*np.exp(-85*t)
            else:
                x = .74*noise + .33*np.sin(2*np.pi*183*t) + .2*np.sin(2*np.pi*322*t)
            x *= np.exp(-16*t)
        elif c == 0:
            a -= .61*(1-np.exp(-85*t))
            x = sum(np.sin(h*a)/h**.75 for h in range(1, 12))*.29*(.76+.24*np.exp(-12*t))
        elif c == 1:
            x = harp[p][:len(t)].copy()*1.28
            t = t[:len(x)]
        elif c == 2:
            a += .15*np.sin(36*t)*np.minimum(1, t*6)
            x = sum((np.sin(h*a)+np.sin(h*a*1.005))/h for h in range(1, 9))*.30
            x *= .84+.37*np.exp(-22*t)
        else:
            x = (.66*np.sin(a)+.58*np.sin(2*a)+.29*np.sin(3*a)+.22*np.sin(4*a)+.13*np.sin(6*a))*.54
        attack = .0007 if c == 9 else [.006,.0008,.009,.003][c]
        damping = 15 if c == 1 else 65
        x *= (1-np.exp(-t/attack))*np.exp(-damping*np.maximum(0,t-dur))*vel/100
        x = np.round(x*512)/512
        i = round(start*S) % n
        y = x[:,None]*np.sqrt([1-pan,1+pan])
        m = min(n-i,len(x))
        layer = layers[0 if c == 9 else c]
        layer[i:i+m] += y[:m]
        layer[:len(x)-m] += y[m:]
    for layer in layers:
        for lag,g in [(62,.14),(125,.08)]:
            layer += g*np.roll(layer[:,::-1],lag*32,axis=0)
        np.tanh(layer, out=layer)
    layers *= .89/np.max(np.abs(layers).sum(axis=0))
    return layers


def encode(name, x, rate=S):
    samples = resample_poly(x,44100,rate,axis=0,padtype='wrap') if rate != 44100 else x
    path = ROOT / f'ironfire_{name}.ogg'
    subprocess.run(['ffmpeg','-loglevel','error','-y','-f','f32le','-ar','44100','-ac','2','-i','-','-c:a','libvorbis','-b:a','49k','-minrate','49k','-maxrate','49k',path],input=samples.astype('<f4').tobytes(),check=True)
    return path


def build():
    layers = synth(*read_score(ROOT/'ironfire.mid'))
    files = [encode(name,x) for name,x in zip(NAMES,layers)]
    encode('mix',layers.sum(axis=0))
    files.append(ROOT/'../../core/src/main/assets/sounds/track_snow_is_falling.ogg')
    audio = ','.join('"'+base64.b64encode(path.read_bytes()).decode()+'"' for path in files)
    template = (ROOT/'ironfire.template').read_text()
    (ROOT/'ironfire.html').write_text(template.replace('/*AUDIO_DATA*/',audio))


if __name__ == '__main__':
    build()
