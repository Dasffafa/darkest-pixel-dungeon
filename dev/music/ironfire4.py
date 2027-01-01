import base64

import numpy as np

from ironfire import ROOT, S, NAMES, encode
from ironfire3 import LENGTH, room
from rya import stems, level


def build():
    drums, timpani, harp, violin, piano, bass = stems(ROOT/'ironfire4.mid', LENGTH+2*S, 6)
    layers = np.stack([
        room(drums,.10,0)+room(.64*timpani,.22,-.18),
        room(1.12*harp,.24,.23),
        room(violin,.22,-.21),
        room(piano+.75*bass,.055,0),
    ])
    layers = np.tanh(.27*layers)
    for layer, weight in zip(layers, (1.12,1,.86,.42)):
        layer[:] = weight*level(layer)
    layers *= min(.087,.91/np.max(np.abs(layers).sum(axis=0)))
    files = [encode('4_'+key,x) for key,x in zip(NAMES,layers)]
    encode('4_mix',layers.sum(axis=0))
    files.append(ROOT/'../../core/src/main/assets/sounds/track_snow_is_falling.ogg')
    audio = ','.join('"'+base64.b64encode(path.read_bytes()).decode()+'"' for path in files)
    page = (ROOT/'ironfire4.template').read_text()
    (ROOT/'ironfire4.html').write_text(page.replace('/*AUDIO_DATA*/',audio))


if __name__ == '__main__':
    build()
