import os
import subprocess
import tempfile
from pathlib import Path

import numpy as np
import soundfile as sf
from scipy.signal import butter, fftconvolve, sosfilt

ROOT = Path(__file__).resolve().parent
USR = ROOT.parents[1] / 'build/rya/usr'
S = 32000
N = 20*S


def stems(score=ROOT/'rya.mid', length=N, count=4):
    engine = USR / 'bin/fluidsynth'
    env = os.environ.copy()
    if engine.exists():
        env['LD_LIBRARY_PATH'] = str(USR / 'lib/x86_64-linux-gnu')
    else:
        engine = 'fluidsynth'
    fonts = [p for base in (USR, Path('/usr')) for p in (base/'share/sounds/sf3').glob('*.[sS][fF]3') if 'fluid' in p.name.lower()]
    font = os.getenv('RYA_SF') or next(iter(fonts), None)
    if not font:
        raise FileNotFoundError('Set RYA_SF to a FluidR3 SoundFont path')
    data = score.read_bytes()
    tracks = []
    pos = 14
    while pos < len(data):
        end = pos + 8 + int.from_bytes(data[pos+4:pos+8], 'big')
        tracks.append(data[pos:end])
        pos = end
    if len(tracks) != count+1:
        raise ValueError(f'Expected conductor and {count} instrument tracks')
    with tempfile.TemporaryDirectory(dir=ROOT) as folder:
        midi, wav = Path(folder)/'part.mid', Path(folder)/'part.wav'
        for part in tracks[1:]:
            midi.write_bytes(data[:10]+b'\0\2'+data[12:14]+tracks[0]+part)
            subprocess.run([engine,'-niq','-R','0','-C','0','-r',str(S),'-O','float','-F',wav,font,midi],env=env,check=True)
            x, rate = sf.read(wav)
            if rate != S or not np.any(x):
                raise ValueError('Empty or invalid FluidSynth stem')
            yield level(np.pad(x.mean(axis=1)[:length], (0,max(0,length-len(x)))))


def level(x):
    return x / np.sqrt(np.mean(x*x))


def space(x, wet, decay):
    t = np.arange(round(decay*S))/S
    out = []
    for seed in (61, 77):
        impulse = np.random.default_rng(seed).normal(size=len(t))*np.exp(-6*t/decay)
        impulse[:round(.057*S)] = 0
        tail = fftconvolve(x,impulse)[:N]
        tail = sosfilt(butter(2, [240,4800], btype='bandpass', fs=S,output='sos'),tail)
        out.append(x + wet*level(tail))
    return level(np.stack(out, axis=1))


def build():
    harp, melody, harmony, halo = stems()
    t = np.arange(N)/S
    choir = melody + .61*harmony
    distant = space(choir + .32*halo, 1.55, 3.8)
    for side in range(2):
        drift = .022 + .0018*np.sin(2*np.pi*(.39+.08*side)*t+side)
        distant[:,side] += .35*np.interp(t-drift,t,choir,left=0)
    distant = level(distant)
    pluck = space(harp,.24,1.7)
    versions = [('harp','竖琴','听拨弦的起音和自然衰减。',pluck),
                ('ooh','单线人声','Voice Oohs 单声部，听长音本身的质感。',np.column_stack([melody,melody])),
                ('choir','双声部合唱','加入 Choir Aahs 和声与短混响。',space(choir,.32,1.8)),
                ('halo','远处的和声','加入高声部、轻微失谐与矿洞长混响。',distant),
                ('rya','莉亚 · 竖琴与人声','近处的琴弦，远处的歌声。',pluck+.89*distant)]
    html = '''<!doctype html><html lang="zh"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>莉亚 · 音色试听</title>
<style>body{background:#101820;color:#e2e8e9;font:16px/1.5 sans-serif;margin:5vh auto;padding:0 5%;max-width:660px}small,b{color:#dfbf87}p{color:#aec0c9;margin:4px 0 10px}audio{width:100%}section{border-top:1px solid #405060;padding:14px 0}a{color:#dfbf87}</style>
<small>铁火长眠　/　RYA</small><h1>冰下的歌声</h1><p>FluidR3 Mono · 110 BPM · 每段 20 秒　<a href="rya.mid">MIDI</a></p>'''
    for i,(key,title,desc,x) in enumerate(versions,1):
        x = level(x)
        x[-S//2:] *= np.linspace(1,0,S//2)[:,None]
        x *= min(.093,.83/np.max(abs(x)))
        file = f'rya_{key}.ogg'
        subprocess.run(['ffmpeg','-v','error','-y','-f','f32le','-ar',str(S),'-ac','2','-i','-','-ar','44100','-c:a','libvorbis','-b:a','49k',ROOT/file],input=x.astype('<f4').tobytes(),check=True)
        html += f'<section><b>0{i}　{title}</b><p>{desc}</p><audio controls src="{file}"></audio></section>'
    html += '''<script>document.addEventListener('play',e=>{for(const a of document.querySelectorAll('audio'))if(a!==e.target)a.pause()},true)</script></html>'''
    (ROOT/'rya.html').write_text(html,encoding='utf-8')


if __name__ == '__main__':
    build()
