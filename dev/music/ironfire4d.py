import tempfile
from pathlib import Path

import numpy as np
import soundfile as sf

from ironfire import ROOT, S, encode
from ironfire3 import LENGTH, room
from ironfire4b import export
from rya import stems, level


def build():
    parts = (ROOT/'ironfire4d.mid').read_bytes().split(b'MTrk')
    with tempfile.TemporaryDirectory(dir=ROOT) as folder:
        score = Path(folder)/'parts.mid'
        score.write_bytes(b'MTrk'.join([parts[0][:10]+b'\0\4'+parts[0][12:],parts[1],parts[4],*parts[-2:]]))
        harp, piano, bass = stems(score, LENGTH+2*S, 3)
    original, _ = sf.read(ROOT/'ironfire_4_rya.ogg')
    pluck = level(np.tanh(.27*room(1.12*harp,.24,.23)))
    rya = encode('4d_rya',1.25*np.std(original)*pluck)
    bed = room(piano+.59*bass,.19,0)
    necromancer = encode('4d_necromancer',.041*level(np.tanh(.24*bed)))
    files = [ROOT/'ironfire_4_bram.ogg',rya,ROOT/'ironfire_4c_cole.ogg',necromancer]
    export(files,'4d',ROOT/'ironfire_4b_necromancer.ogg')


if __name__ == '__main__':
    build()
