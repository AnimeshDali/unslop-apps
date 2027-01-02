# The living thing

Read this in stage 5 of a full run. One thing on the main screen shows the app's state by what it is doing.
It is a creature, a machine or a place, whatever the theme is, and it is the part people remember. An app
whose theme is only a material has none, and goes on to stage 6.

It is an instrument first. Somebody who opens the app looks at it and knows where they stand before they
have read the number.

## 1. Write the states before drawing

Fill in the table in `DESIGN.md`. Each row is a state the code can really be in, what the thing does then,
and what is written beside it.

| From the app | The thing | In words |
|---|---|---|
| How much of the value is left, 0 to 1 | One big movement over the whole range, not a switch between two pictures | The figure itself |
| Nothing left | A different shape, and not only a different color | What happens now, and when it ends |
| Switched off | At rest, or gone. It must not look like a fault | That it is off, and the button to turn it on |
| Outside its hours | Waiting | When it starts |
| Locked, or not allowed to change | Something is added that holds it shut | Until when |
| No permission, nothing recorded yet | Empty, and clearly waiting for the user | What to allow, and why |

- **It never shows more than the app knows.** An estimate looks like an estimate. A missing record is not
  drawn as zero.
- **What it shows is also written**, close by. A picture cannot be read aloud, and nobody has to learn it.

## 2. Make the pose out of data

Write one small type that says how the thing stands, and one function that makes it from the app's own
state. Neither knows anything about drawing, so both can be tested.

```kotlin
data class Pose(val level: Float, val awake: Boolean, val locked: Boolean)
fun poseOf(status: Status): Pose
```

The drawing takes a pose, a size, and the seconds it has been alive for. Nothing else. Then the page, the
blocking screen, the widget and the icon all draw the same thing, and a test can draw any state.

Test the function, not the pixels: every state gives its own pose, a fuller value never looks emptier, and
the values outside the range are held at its ends.

## 3. Draw where a picture takes seconds

A build for every look at a drawing is too slow to get it right. Draft it where it appears in a second or
two, then carry the numbers over. A page with an HTML canvas works, and so does Python with
[skia-python](https://github.com/kyamagu/skia-python), whose calls are close to Android's `Canvas`. Ask
before installing anything.

Work in this order, and look at the picture after each step.

1. **The silhouette**, in black, in all the states side by side. Move on when you can tell them apart.
2. **The big forms** in flat inks, with the page's background behind them.
3. **The light**, made the way the medium makes it.
4. **The surface**: cuts, stitches, grain.
5. **The night version.**
6. **The idle movement**, then the touch.

Look at it at its real size on a phone, and not only enlarged. What is lost at that size comes out of the
drawing.

## 4. Give it a stage

- **The top of the main screen**, edge to edge, or standing on the edge of the card with the figure. Keep the
  figure and the main button on the first screen of a small phone.
- **Nothing is written on it.** Where text has to cross it, the drawing stays under 18% strength there and
  the contrast is measured against its darkest or lightest spot.
- **The status bar lies over it**, so the sky or the wall goes on behind it.
- **On a tablet** it stops growing at about 560 points, or it pushes everything else away.

## 5. Let it live quietly

- **One entrance.** When the screen opens, it goes from full to where things stand now, once, in about a second
  and a half. Nothing else on the page enters.
- **Two or three small idle movements** at different speeds: a breath, a blink, a drift, a flicker. Each
  takes little, and never all together. `Living.breath` and `Living.nowAndThen` in the starter files do it.
- **It answers a touch** with the sound of its material, and goes back to what it was doing.
- **Calm is the aim.** If somebody reading the number notices it move, it moves too much.
- **With animations off it is a still picture** of the right state, drawn with care. `LivingCanvas`,
  `rememberLivingSeconds` and `LivingView` stop by themselves. So does every `Animatable` that you check.

## 6. Keep it cheap

- **Draw what never moves once** and keep it as a picture, in two layers if something moves between them.
  Draw again only when the size, the state or the theme changes.
- **Make paths, paints and lists once** and reuse them.
- **Stop when nobody is looking**: another app in front, the screen off, the thing scrolled away.
- **Count the frames on the slowest phone you support.** You cannot tell from a rendered picture.

## 7. Use it everywhere it belongs

The screen that blocks, warns or finishes shows the same thing at its strongest moment. The icon shows one
part of it. The widget shows its state without moving. The notification uses its palette and its words. Stage 7
has the list.

A screen that is only settings does not need it. Once is a character, and on every page it is wallpaper.

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
