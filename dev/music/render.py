import argparse
import struct
import subprocess
from pathlib import Path

import numpy as np
from scipy.signal import butter, sosfilt

RATE = 44100


def read_score(path):
    data = path.read_bytes()
    tag, size, fmt, tracks, division = struct.unpack_from('>4sIHHH', data)
    if tag != b'MThd' or fmt > 1 or not 0 < division < 32768:
        raise ValueError('Expected a type 0/1 MIDI with beat-based timing')
    pos = 8 + size
    notes = []
    tempo = {0: 500000}
    end = 0

    def number():
        nonlocal pos
        value = 0
        while True:
            byte = data[pos]
            pos += 1
            value = value * 128 + (byte & 127)
            if byte < 128:
                return value

    for _ in range(tracks):
        tag, size = struct.unpack_from('>4sI', data, pos)
        if tag != b'MTrk':
            raise ValueError('Missing MIDI track')
        pos += 8
        stop = pos + size
        tick = status = 0
        active = {}
        while pos < stop:
            tick += number()
            if data[pos] >= 128:
                status = data[pos]
                pos += 1
            if status in (240, 247, 255):
                kind = data[pos] if status == 255 else None
                pos += int(status == 255)
                count = number()
                if kind == 81:
                    tempo[tick] = int.from_bytes(data[pos:pos + count], 'big')
                pos += count
                continue
            cmd, channel = divmod(status, 16)
            if not 8 <= cmd <= 14:
                raise ValueError('Invalid MIDI status')
            p = data[pos]
            pos += 1
            if cmd in (12, 13):
                continue
            v = data[pos]
            pos += 1
            key = channel, p
            if cmd == 9 and v:
                if channel not in (0, 1, 2, 3, 9):
                    raise ValueError('Use MIDI channels 1–4 and 10')
                active.setdefault(key, []).append((tick, v))
            elif cmd in (8, 9) and active.get(key):
                start, velocity = active[key].pop(0)
                notes.append((start, tick, channel, p, velocity))
        end = max(end, tick)
    if not notes:
        raise ValueError('No complete MIDI notes')
    ticks = sorted(tempo)
    times = np.r_[0., np.cumsum(np.diff(ticks) * np.array([tempo[t] for t in ticks[:-1]]) / division / 1e6)]

    def seconds(t):
        i = np.searchsorted(ticks, t, side='right') - 1
        return times[i] + (t - ticks[i]) * tempo[ticks[i]] / division / 1e6

    events = [(seconds(a), seconds(b) - seconds(a), c, p, v) for a, b, c, p, v in sorted(notes)]
    return events, seconds(end)


def render(score, rich, target):
    events, length = score
    n = round(length * RATE)
    out = np.zeros((n, 2))
    rng = np.random.default_rng(24)
    pi = np.pi
    string_index = 0

    def put(x, start, pan=0):
        i = round(start * RATE) % n
        y = x[:, None] * np.sqrt([1 - pan, 1 + pan])
        while len(y):
            m = min(len(y), n - i)
            out[i:i + m] += y[:m]
            y, i = y[m:], 0

    for start, duration, c, p, vel in events:
        if c == 9:
            t = np.arange(int(RATE * .42)) / RATE
            noise = sosfilt(butter(2, [700, 6000], fs=RATE, btype='bandpass', output='sos'), rng.standard_normal(len(t)))
            freq = 81 if p == 41 else 57
            hit = np.sin(2 * pi * (freq * t + 1.65 * (1 - np.exp(-t * 39))))
            x = noise * np.exp(-t * 25) * (.11 if p == 41 else .045) + hit * np.exp(-t * 11) * (.35 if p == 36 else .14)
            put(x * vel / 88, start)
            continue
        if c == 3 and not rich:
            continue
        pan = [-.1, (-1) ** round(start / .36) * .35, 0, (string_index % 3 - 1) * .56][c]
        string_index += c == 3
        v = vel * [.0025, .0025, .00375, .001][c]
        t = np.arange(round((duration + (.23 if rich else .02)) * RATE)) / RATE
        f = 440 * 2 ** ((p - 69) / 12)
        a = 2 * pi * t * f
        if c == 0:
            a += .3 * np.sin(t * 31) * np.minimum(1, t * 3)
        if rich:
            if c == 0:
                x = np.sin(a) + .29 * np.sin(2*a) + .14 * np.sin(3*a) + .06 * np.sin(4*a)
                v *= .78
            elif c == 1:
                x = np.sin(a) + .5 * np.sin(2*a) * np.exp(-6*t) + .31 * np.sin(3.002*a) + .16 * np.sin(5*a)
            elif c == 2:
                x = np.sin(a) + .36 * np.sin(2*a) + .12 * np.sin(3*a)
            else:
                x = sum((np.sin(h*a) + np.sin(h*a*1.004)) / (2*h**1.2) for h in range(1, 7))
        elif c == 2:
            x = np.round(7 * 2/pi * np.arcsin(np.sin(a))) / 7
        else:
            duty = .25 if c == 1 else .5
            x = sum(np.sin(h*pi*duty) * np.cos(h*a) / h for h in range(1, max(2, min(14, int(11500/f))))) * .79
        attack = [.035 if rich else .008, .003, .009, .21][c]
        decay = [.68, 5, .85, .28][c]
        x *= v * (1 - np.exp(-t/attack)) * np.exp(-decay*t - np.maximum(t-duration, 0) * (23 if rich else 280))
        x[-200:] *= np.linspace(1, 0, 200)
        put(x, start, pan)
        if c == 0:
            put(x * (.22 if rich else .135), start + .54, .47)
    if rich:
        for dt, gain in [(.063, .12), (.109, .095), (.173, .075), (.337, .05)]:
            out += gain * np.roll(out[:, ::-1], round(dt * RATE), axis=0)
    out = np.tanh(out * 1.53)
    out /= max(abs(out).max(), 1e-8)
    out *= np.interp(np.arange(n) * 32/n, [0, 6, 9, 15, 18, 23, 26, 30, 32], [.68, .76, .95, .89, 1, 1, .82, .68, .68])[:, None]
    out[:120] *= np.linspace(0, 1, 120)[:, None]
    out[-120:] *= np.linspace(1, 0, 120)[:, None]
    subprocess.run(['ffmpeg', '-v', 'error', '-f', 'f32le', '-ar', str(RATE), '-ac', '2', '-i', '-',
                    '-af', 'volume=-5.4dB' if rich else 'volume=-4.2dB', '-c:a', 'libvorbis',
                    '-b:a', '49k', '-minrate', '49k', '-maxrate', '49k', '-y', target],
                   input=out.astype('<f4').tobytes(), check=True)
    print(target)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description='Render Homeward MIDI: channels 1 whistle, 2 pluck, 3 bass, 4 strings, 10 drums.')
    parser.add_argument('midi', nargs='?', type=Path, default=Path(__file__).with_name('homeward.mid'))
    args = parser.parse_args()
    score = read_score(args.midi)
    for rich in (False, True):
        render(score, rich, args.midi.with_name(args.midi.stem + ('_render_16bit.ogg' if rich else '_render_8bit.ogg')))
