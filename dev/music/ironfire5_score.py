from pathlib import Path
from struct import pack

from rya_legato import vlq

ROOT = Path(__file__).resolve().parent

# Pitch : duration in eighth notes : attack velocity
VIOLIN = [
    'A4:3:68 D5:2:75 F5:2:82 E5:1:74',
    'D5:5:71 A4:3:60',
    'G4:3:61 Bb4:2:68 D5:2:76 C5:1:69',
    'C#5:3:71 A4:2:63 E4:3:56',

    'F4:6:58 A4:2:62',
    'G4:5:57 E4:3:51',
    'D4:3:53 F4:2:57 A4:3:62',
    'G4:3:57 E4:3:52 A4:2:65',

    'Bb4:3:71 D5:2:78 G5:2:87 F5:1:79',
    'D5:4:73 F5:2:81 E5:2:74',
    'D5:3:70 A4:2:61 C5:1:66 D5:2:72',
    'E5:3:74 D5:2:67 C5:2:61 G4:1:53',

    'D4:5:51 Bb3:3:45',
    'G4:6:55 Bb4:2:60',
    'A4:5:59 G4:1:55 A4:2:62',
    'C#5:3:70 E5:2:78 D5:1:72 C#5:2:69',

    'A4:3:74 D5:2:82 F5:2:88 G5:1:92',
    'A5:5:96 G5:1:87 F5:2:83',
    'E5:2:75 F5:3:81 C5:3:69',
    'D5:3:72 E5:2:78 G5:2:85 E5:1:75',

    'D5:5:72 Bb4:2:64 A4:1:57',
    'F4:5:59 D4:3:53',
    'D4:3:48 F4:2:56 A4:2:64 G4:1:57',
    'E4:5:54 C#4:3:46',
]

HARP = [
    'D3:1:64 A3:1:69 D4:2:75 A3:1:64 F4:2:77 E4:1:71',
    'D4:2:67 F4:1:72 A4:2:79 F4:1:70 D4:2:62',
    'G3:1:61 Bb3:1:65 D4:2:72 G4:1:77 F4:1:70 D4:2:65',
    'A3:2:59 C#4:1:64 E4:2:69 G4:2:76 A4:1:79',

    'A4:3:78 D5:2:86 F5:2:96 E5:1:87',
    'D5:2:81 C5:2:74 G4:1:66 C5:1:76 E5:2:85',
    'F5:2:88 D5:1:79 A4:2:71 F4:1:61 A4:2:68',
    'C#5:3:76 A4:2:66 E4:2:56 C#4:1:51',

    'G3:1:64 D4:2:72 G4:1:79 D4:2:70 Bb3:1:64 D4:1:70',
    'Bb3:2:62 D4:1:69 F4:2:74 A4:1:80 F4:2:70',
    'D4:2:67 F4:1:72 A4:2:79 E4:1:68 D4:2:61',
    'C4:1:59 E4:1:65 G4:2:71 E4:1:63 D4:1:58 C4:2:53',

    'F4:3:61 Bb4:2:72 D5:2:82 C5:1:74',
    'Bb4:3:70 D5:2:80 G5:2:92 F5:1:84',
    'E5:2:79 D5:3:73 A4:1:64 D5:2:78',
    'C#5:2:77 A4:2:69 G4:1:63 E4:1:57 A4:2:72',

    'D4:1:73 F4:1:78 A4:2:85 D5:1:93 A4:1:82 F4:2:74',
    'Bb3:1:72 D4:1:77 F4:1:83 A4:2:89 D5:1:98 A4:2:85',
    'F4:2:75 A4:1:80 C5:2:86 A4:1:78 F4:2:69',
    'C4:1:67 E4:1:73 G4:2:80 C5:2:89 G4:1:77 E4:1:69',

    'G4:3:73 Bb4:2:82 D5:2:89 C5:1:78',
    'A4:3:71 D5:2:80 F5:2:86 E5:1:77',
    'D5:3:70 A4:2:62 F4:2:55 D4:1:50',
    'C#4:2:49 E4:2:56 A4:2:64 E4:1:53 C#4:1:48',
]

# Expression at bar lines, with additional turning points inside the phrase.
BOW = [94,108,92,104,83,88,79,86,93,114,110,98,76,81,89,98,105,123,117,106,109,94,80,84,91]
PEAKS = {3:114,11:109,21:88,35:119,62:109,69:127,79:114,94:74}


def pitch(name):
    accidental = {'':0,'#':1,'b':-1}[name[1:-1]]
    return (int(name[-1])+1)*12 + dict(C=0,D=2,E=4,F=5,G=7,A=9,B=11)[name[0]] + accidental


def track(rows, channel, program, title):
    events = []
    if channel == 2:
        curve = sorted(({4*i:v for i,v in enumerate(BOW)} | PEAKS).items())
        for (a,x),(b,y) in zip(curve,curve[1:]):
            for tick in range(a*480,b*480,60):
                value = round(x+(y-x)*(tick/480-a)/(b-a))
                events.append((tick,bytes([178,11,value])))
    notes = []
    for bar,row in enumerate(rows):
        start = bar*1920
        for token in row.split():
            name,duration,velocity = token.split(':')
            end = start+240*int(duration)
            notes.append((start,end,pitch(name),int(velocity)))
            start = end
        assert start == (bar+1)*1920, bar+1
    for i,(start,end,key,velocity) in enumerate(notes):
        following = notes[(i+1)%len(notes)][2]
        if channel == 1:
            release = min(end+110,46072)
        elif end%7680 == 0 or key == following:
            release = end-72
        else:
            release = end+29
        events.extend([(start,bytes([144+channel,key,velocity])),(release,bytes([128+channel,key,0]))])
    data = b'\0\xff\x03'+vlq(len(title))+title+bytes([0,192+channel,program])
    prev = 0
    for tick,msg in sorted(events,key=lambda e:e[0]):
        data += vlq(tick-prev)+msg
        prev = tick
    data += vlq(46080-prev)+b'\xff/\0'
    return pack('>I',len(data))+data


if __name__ == '__main__':
    parts = (ROOT/'ironfire4d.mid').read_bytes().split(b'MTrk')
    parts[1] = parts[1].replace(b'Ironfire IV ',b'Ironfire V  ')
    parts[4] = track(HARP,1,46,b'Rya - Harp')
    parts[5] = track(VIOLIN,2,40,b'Cole - Violin')
    (ROOT/'ironfire5.mid').write_bytes(b'MTrk'.join(parts))
