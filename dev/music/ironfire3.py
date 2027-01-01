import base64

import numpy as np
from scipy.signal import fftconvolve

from ironfire import ROOT, S, NAMES, encode
from rya import stems, level


LENGTH = round(51.2*S)


def room(x, wet, pan):
    dry = x[:LENGTH].copy()
    dry[:len(x)-LENGTH] += x[LENGTH:]
    t = np.arange(round(1.7*S))/S
    stereo = []
    for side,seed in [(-1,61),(1,77)]:
        impulse = np.random.default_rng(seed).normal(size=len(t))*np.exp(-6*t/1.7)
        impulse[:round(.057*S)] = 0
        tail = fftconvolve(dry,impulse)
        tail[:len(tail)-LENGTH] += tail[LENGTH:]
        stereo.append(dry*np.sqrt(1+side*pan)+wet*level(tail[:LENGTH])*np.std(dry))
    return np.stack(stereo,axis=1)


def build():
    horn, drums, harp, violin, strings, piano, bass = stems(ROOT/'ironfire3.mid', LENGTH+2*S, 7)
    layers = np.stack([room(.78*horn,.28,-.32)+room(.84*drums,.125,0),
                       room(1.12*harp,.24,.23),
                       room(.89*violin+.42*strings,.32,-.16),
                       room(.62*piano+.48*bass,.12,.03)])
    layers = np.tanh(layers*.27)
    layers *= .90/np.max(np.abs(layers).sum(axis=0))
    files = [encode('3_'+key,x) for key,x in zip(NAMES,layers)]
    encode('3_mix',layers.sum(axis=0))
    files.append(ROOT/'../../core/src/main/assets/sounds/track_snow_is_falling.ogg')
    audio = ','.join('"'+base64.b64encode(path.read_bytes()).decode()+'"' for path in files)
    page = (ROOT/'ironfire.template').read_text()
    page = page.replace('NO QUARTER / 160 BPM','III / 112.5 BPM · 51.2 s').replace('/*AUDIO_DATA*/',audio)
    (ROOT/'ironfire3.html').write_text(page)


if __name__ == '__main__':
    build()
