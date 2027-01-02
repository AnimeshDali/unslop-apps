# Making the controls

Read this in stages 4 and 6 of a full run. It turns the platform's controls into things made of the app's
medium, which can be seen, heard and felt, without losing what the platform does for free.

## The starter files

They have no look of their own. They hold the parts that are easy to get wrong, and leave the drawing to you.
Copy the ones you need into the project, change the package line on Android, and draw the rest new.

| File | Gives |
|---|---|
| `Pressable` ([Android](../assets/android/Pressable.kt), [iPhone](../assets/apple/Pressable.swift)) | A button that goes down at once, stays down long enough to be seen, and comes back. It works with a keyboard and a screen reader |
| `Living` ([Android](../assets/android/Living.kt), [iPhone](../assets/apple/Living.swift)) | A clock that stops when nobody is looking, small idle movements, and a value that follows another and settles |
| `Noises` ([Android](../assets/android/Noises.kt), [iPhone](../assets/apple/Noises.swift)) | Short sounds of wood, paper, felt, clay, glass, metal and water, made by calculation |
| [`DESIGN.md`](../assets/DESIGN.md) | The record of the theme and the stages |

They need Android 8 with Compose and `androidx.lifecycle:lifecycle-runtime-compose` 2.8 or newer, or iOS 17. For
anything older, or for Views and UIKit, use them as a
description of what to build. Keep the credit line at the top of each file.

## Which ones to draw

- **Draw the main button, the secondary button and the slider.** They are large, and they are what people
  touch most.
- **Keep the switch, the checkbox, the text field and the pickers native**, in the app's colors. People know
  them by feel, and every setting for accessibility already works.
- **Never draw a keyboard, a permission dialog or a system sheet.**

## Buttons

- **Going down has to be visible at arm's length.** The whole thing moves 4 to 8 points, tilts, lines up or
  flattens, in whatever way the medium would. What is written on it moves with it.
- **Down is fast and up is slower.** About 45 milliseconds down, at least 75 held, then a spring back.
- **It acts after it has come back up**, about a tenth of a second later, so the press is not covered by what it
  opens. A button that has to be quick acts at once.
- **The springy return belongs to the app's own buttons**, when the theme is made of something that would give.
  Sheets, lists and pages keep the platform's own movement.
- **One that cannot be pressed is already down**, and says why beside it.
- **The focus is drawn too**, as a line around it that reaches 3:1 against what is next to it.

## Sliders

- **The track and the handle are two things from the theme**, such as a channel and a float, or a ruler and a
  pointer. The filled part looks different in shape or surface, and not only in color.
- **It snaps to values people would say**, like 5 minutes, and ticks as it passes them.
- **The ends mean something.** If there is a "no limit", give it a clear place at the end of the track and write
  its name there.
- **The value is large, above the track**, where the finger does not cover it.
- **Keep the platform's slider underneath.** On Android, give `Slider` your own `track` and `thumb`. On iPhone,
  draw your own and give it the real one with `.accessibilityRepresentation { Slider(…) }`.

## Questions and pop-ups

- **Ask before anything that cannot be taken back**, and say what will happen in one sentence. The choices are
  buttons that say what they do, and one plain way out.
- **A sheet has the page's own paper**, edge and type. The system's white box in the middle of a made world is the
  place where it breaks.

## Sound

Read [sound.md](sound.md) as well, when it is more than clicks.

- **Two sounds for a button**, one going down, and one higher and quieter coming up. Add one tick for the slider
  and one for the living thing. That is enough for most apps.
- **All from one material**, the one the theme is made of.
- **Silent when the phone is silent**, never over somebody's music, and with a switch of its own in the
  settings.
- **Somebody has to listen.** You can measure a sound and not hear it. Say so, and name the files.

## Touch

- **A light knock down and a tick up**, through the platform's own feedback. Both follow the user's vibration
  setting.
- **Nothing buzzes by itself.** Vibration answers a finger, or an alert the user asked for.

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
