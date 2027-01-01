import base64
import tempfile
from pathlib import Path

import numpy as np
import soundfile as sf

from ironfire import ROOT, S, encode
from ironfire3 import LENGTH, room
from rya import stems, level


def build():
    parts = (ROOT/'ironfire5.mid').read_bytes().split(b'MTrk')
    with tempfile.TemporaryDirectory(dir=ROOT) as folder:
        score = Path(folder)/'strings.mid'
        score.write_bytes(b'MTrk'.join([parts[0][:10]+b'\0\3'+parts[0][12:],parts[1],*parts[4:6]]))
        harp, violin = stems(score, LENGTH+2*S, 2)
    old = [ROOT/'ironfire_4d_rya.ogg',ROOT/'ironfire_4c_cole.ogg']
    instruments = [room(1.12*harp,.24,.23),room(violin,.22,-.21)]
    harp_curve = np.interp(np.arange(LENGTH)*24/LENGTH,
                           [0,3.5,4,5.4,7.8,8.4,11.7,12.5,13.7,15.6,16,18,20,22,24],
                           [.91,.86,1.19,1.30,1.05,.85,.85,1.22,1.38,1.07,.80,.78,.92,1.06,.91])
    instruments[0] *= harp_curve[:,None]
    duo = [level(np.tanh(.27*x))*np.std(sf.read(f)[0]) for x,f in zip(instruments,old)]
    rya,cole = [encode('5_'+name,x) for name,x in zip(['rya','cole'],duo)]
    files = [ROOT/'ironfire_4_bram.ogg',rya,cole,ROOT/'ironfire_4d_necromancer.ogg']
    layers = [sf.read(f)[0] for f in files]
    master = .80
    for key, mix in [('mix',master*sum(layers)),('duet',master*(layers[1]+layers[2]))]:
        if np.max(abs(mix))>=1:
            raise ValueError('Mix clips')
        encode('5_'+key,mix,rate=44100)
    files.extend([ROOT/'../../core/src/main/assets/sounds/track_snow_is_falling.ogg',*old])
    audio = ','.join('"'+base64.b64encode(f.read_bytes()).decode()+'"' for f in files)
    page = (ROOT/'ironfire4.template').read_text().replace('/*MASTER*/1',str(master))
    page = page.replace('IV-B · 连奏','V · 回声').replace('IV · 短音','IV-D · 余烬')
    page = page.replace('IV-B · 余烬','V · 回声').replace('IRONFIRE IV　','IRONFIRE V　').replace('矿坑 · 余烬','矿坑 · 回声')
    page = page.replace('术士伴奏','竖琴与小提琴').replace('<section id="compare">','<section id="compare"><button data-mask="-1" style="grid-column:1/-1">只听两把琴</button>')
    (ROOT/'ironfire5.html').write_text(page.replace('/*AUDIO_DATA*/',audio))


if __name__ == '__main__':
    build()
