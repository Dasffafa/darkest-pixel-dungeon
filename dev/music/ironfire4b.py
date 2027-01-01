import base64
import tempfile
from pathlib import Path

import numpy as np
import soundfile as sf

from ironfire import ROOT, S, NAMES, encode
from ironfire3 import LENGTH, room
from rya import stems, level


def build():
    parts = (ROOT/'ironfire4b.mid').read_bytes().split(b'MTrk')
    with tempfile.TemporaryDirectory(dir=ROOT) as folder:
        midi = Path(folder)/'duo.mid'
        midi.write_bytes(b'MTrk'.join([parts[0][:10]+b'\0\3'+parts[0][12:],parts[1],*parts[-2:]]))
        piano, bass = stems(midi, LENGTH+2*S, 2)
    voice = room(piano+.72*bass,.14,0)
    revised = encode('4b_necromancer',.046*level(np.tanh(.28*voice)))
    files = [ROOT/f'ironfire_4_{key}.ogg' for key in NAMES[:3]]+[revised]
    export(files,'4b',ROOT/'ironfire_4_necromancer.ogg')


def export(files,version,previous):
    mix = sum(sf.read(f)[0] for f in files)
    if abs(mix).max() >= 1:
        raise ValueError('Mix clips')
    encode(version+'_mix',mix,rate=44100)
    files = [*files,ROOT/'../../core/src/main/assets/sounds/track_snow_is_falling.ogg',previous]
    audio = ','.join('"'+base64.b64encode(f.read_bytes()).decode()+'"' for f in files)
    page = (ROOT/'ironfire4.template').read_text()
    if version=='4c':
        page = page.replace('/*VARIANT*/3','2').replace('术士伴奏','科尔小提琴')
        page = page.replace('IV-B · 连奏','IV-C · 长弓').replace('IV · 短音','IV-B · 短句')
        page = page.replace('IV-B · 余烬','IV-C · 余烬').replace('IRONFIRE IV　','IRONFIRE IV-C　')
    if version=='4d':
        page = page.replace('IV-B · 连奏','IV-D · 长和弦').replace('IV · 短音','IV-C · 分解和弦')
        page = page.replace('IV-B · 余烬','IV-D · 余烬').replace('IRONFIRE IV　','IRONFIRE IV-D　')
        page = page.replace('术士伴奏 · 原位切换','术士伴奏 · 原位切换（两版竖琴均 +25%）')
    (ROOT/f'ironfire{version}.html').write_text(page.replace('/*AUDIO_DATA*/',audio))


if __name__ == '__main__':
    build()
