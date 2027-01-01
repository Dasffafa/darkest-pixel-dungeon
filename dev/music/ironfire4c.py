import tempfile
from pathlib import Path

import numpy as np

from ironfire import ROOT, S, encode
from ironfire3 import LENGTH, room
from ironfire4b import export
from rya import stems, level


def build():
    parts = (ROOT/'ironfire4c.mid').read_bytes().split(b'MTrk')
    with tempfile.TemporaryDirectory(dir=ROOT) as folder:
        midi = Path(folder)/'violin.mid'
        midi.write_bytes(b'MTrk'.join([parts[0][:10]+b'\0\2'+parts[0][12:],parts[1],parts[5]]))
        violin, = stems(midi, LENGTH+2*S, 1)
    tone = level(np.tanh(.27*room(violin,.22,-.21)))
    cole = encode('4c_cole',.073*tone)
    files = [ROOT/'ironfire_4_bram.ogg',ROOT/'ironfire_4_rya.ogg',cole,ROOT/'ironfire_4b_necromancer.ogg']
    export(files,'4c',ROOT/'ironfire_4_cole.ogg')


if __name__ == '__main__':
    build()
