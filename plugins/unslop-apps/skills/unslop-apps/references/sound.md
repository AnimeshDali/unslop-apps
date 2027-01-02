# Sound

Read this when the app makes sound: music, places, voices, or buttons that click.

**You cannot hear.** You can measure a sound, and that finds many faults, but it does not tell you whether
it is good. Say what you measured, and ask the user to listen before anything is called done.

"Ours" means the game this was learned on, [Under the Eaves](https://github.com/AnimeshDali/Under-the-Eaves-Public-Repo).

## Signs

Signs marked **[A]** are accessibility faults as well. Fix those whatever the direction says.

### What it is

- A voice that nobody can make out → a person, recorded on a phone. Ask for a voice message, cut it and
  clean it up
- Long calls and sentences → two or three clear words
- Music that sounds like an old ringtone → recorded instruments, or a tune simple enough to get away with
- An instrument that sounds like the country next door → ours was a Vietnamese zither that people took for
  a Chinese one. Compare it with a recording from the place, or choose one that nobody can mistake
- Another tune for every place, so that moving between them jars → one melody and speed for all, played on
  each place's own instruments
- One sample for every step, tap or bark → a few takes of each, with the loudness a little different every
  time. Apple suggests
  [changing pitch and volume](https://developer.apple.com/design/human-interface-guidelines/playing-audio)
  for the same reason

### How it sits together

- Everything equally loud → background lowest, music under the voices, buttons short and quiet
- A hit that makes people jump → compare it with the music under it. Ours was 12 to 16 dB louder, and had
  to come down
- Drums and thunder that a phone hardly plays → small speakers
  [lose most of what lies below 200 Hz](https://blog.landr.com/make-bass-audible-phone-speakers). Add
  overtones above that, and listen on the phone itself
- Calls on top of each other → leave a gap. Ours is at least 2.5 seconds
- A loop that clicks or jumps when it starts again → fade its end into its beginning
- Sound that does not know what is on the screen → one set of numbers for both. Rain is heard when it
  falls, crickets at night, and a shut window makes the street dull
- Two pieces of music at once → one makes way and comes back later
- Full volume at the first second → fade in

### Whose phone it is

- No way to turn it off, or only inside a menu → switches for music and for sound, next to each other on
  the main screen
- **[A]** Something important that is only heard → show it as well
- On an iPhone, sound that ignores the silent switch → the
  [`.ambient`](https://developer.apple.com/documentation/avfaudio/avaudiosession/category-swift.struct/ambient)
  category. It follows the switch and leaves the user's own music playing. An app people open to listen
  to something is the exception
- On Android, playing over other apps → ask for
  [audio focus](https://developer.android.com/media/optimize/audio-focus) and mark a game's sound with
  `USAGE_GAME`
- Sound that goes on when the app is closed → stop with the screen

## Measure it

This was run on real sound files before being written down.

```python
# python measure.py one.ogg two.wav      needs: pip install soundfile numpy
import sys
import numpy as np
import soundfile as sf

for path in sys.argv[1:]:
    x, rate = sf.read(path, always_2d=True)
    x = x.mean(axis=1)
    loud = 10 * np.log10(np.mean(x**2) + 1e-12)
    power = np.abs(np.fft.rfft(x)) ** 2
    deep = power[np.fft.rfftfreq(len(x), 1 / rate) < 200].sum() / power.sum()
    seam = abs(x[0] - x[-1]) / (np.abs(np.diff(x)).mean() + 1e-12)
    print(f"{path}: {len(x) / rate:.1f} s, {loud:.1f} dB, peak {np.abs(x).max():.2f}, "
          f"{deep:.0%} below 200 Hz, seam {seam:.1f}")
```

- **dB** is the average loudness. Compare sounds that play together, not one alone.
- **Peak** at 1.00 means the sound is cut off at the top. Keep it under about 0.9.
- **Below 200 Hz** is the part a phone may not play. Most of a sound there means it is nearly silent on
  one.
- **Seam** is the jump from the end of a loop to its start, in usual steps. Far above 3 can be heard as a
  click.
- **Words:** play the call to a speech recognizer, with the background under it. If it cannot make out the
  words, people may not either.

## Whose sound it is

- **A song and a recording of it are
  [two separate works](https://www.copyright.gov/circs/circ56a.pdf).** An old folk tune can be free while
  the recording you found is not.
- **A video site is a place to listen, not a source.** Take recordings that carry a licence, such as CC0,
  and keep the link, the author and the licence beside the file.
- **A person who lends a voice says yes in writing** to this app, to its videos and to selling it, if that
  may happen. Ask how they want to be named.

## Checklist

- [ ] The user has listened to it on a phone, without headphones
- [ ] No hit stands far above the music, and nothing reaches a peak of 1.00
- [ ] Deep sounds have something above 200 Hz
- [ ] Loops start again without a click
- [ ] Music and sound can be turned off from the main screen
- [ ] The silent switch and the user's own music are respected
- [ ] Every recording has its source, licence and credit, and every voice has agreed

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
