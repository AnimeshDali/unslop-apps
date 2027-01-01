# Effects

Named effects and how each is built on Android and on iPhone. Read this when writing the direction, and
again in pass 9.

**Propose one, and say why.** Pick the one effect that fits the product, name where it goes
and what it costs, and put it in the direction for the user to approve. Propose none when the
screen is a tool people hurry through, or when nothing here belongs to the product's world.
An effect picked because it looks good on any app is the slop this skill removes.

**Four rules hold for all of them.**

- **One moving moment per screen.** Everything else moves only as feedback.
- **It never delays the job.** The main action stays visible and pressable while it runs.
- **It has a still version**, used when the user has turned animations off, and on phones too
  old for the API it needs.
- **It holds the frame rate on the slowest phone you support.** Measure there, in a release
  build. If it stutters, use the still version.

| Effect | What it does | On Android | On iPhone and iPad | Fits |
|---|---|---|---|---|
| **Parallax** | Layers move at different speeds on scroll or tilt | `graphicsLayer { translationY = … }` read from the scroll state, or a rotation sensor for tilt | `.visualEffect` with the scroll position, or Core Motion for tilt | Headers, onboarding, game menus |
| **Exploded view** | An object comes apart as you scroll | A 3D model through SceneView or Filament. For a simple shape, project the points yourself on a `Canvas` | A 3D model through RealityKit's `RealityView`, or projected points on a `Canvas` | A device, a product, a structure with parts |
| **Before and after** | A handle reveals one image over another | Two stacked images, the top one clipped with `drawWithContent { clipRect(right = x) { … } }` | Two stacked images, the top one under a `.mask` whose width follows the drag | Edits, scans, restorations, comparisons |
| **Liquid distortion** | An image ripples under the finger | An AGSL `RuntimeShader`, Android 13 and up | A Metal shader through `.distortionEffect`, iOS 17 and up | Onboarding or a cover image, never a tool |
| **Gooey button** | A button stretches toward the finger | Shape morphing with `androidx.graphics:graphics-shapes` | `GlassEffectContainer` on iOS 26, or a `Canvas` with blur and alpha-threshold filters | The one main action, never keys or settings |
| **Spiral gallery** | Images turn past on a curve | A `HorizontalPager` with `rotationY` and `cameraDistance` in `graphicsLayer` | A horizontal `ScrollView` with `.scrollTransition` and `.rotation3DEffect` | Portfolios, collections, covers |
| **Particle portrait** | Thousands of dots form an image and scatter | Sample the bitmap once, then `drawPoints` on a `Canvas` | Sample the image once, then one `Path` on a `Canvas` inside a `TimelineView` | A splash or an about screen |
| **Image accordion** | Narrow strips, and the tapped one widens | A `Row` with an animated `weight` | An `HStack` with an animated frame width | Choosing between a few modes or projects |
| **ASCII animation** | A picture drawn as moving characters | Text in a mono font on a `Canvas`, on a coarse grid | The same, with resolved `Text` on a `Canvas` | Developer tools, title and loading screens |
| **Dither burst** | A dotted image breaks apart and settles | An ordered-dither pattern with `drawPoints` | A Metal `.colorEffect`, or dots on a `Canvas` | Title screens, revealing a result |
| **Hidden cut** | Something passes in front, and the place behind it has changed | Both places in one `Box`, a cover that crosses on `translationX`, and the swap while it fills the screen | The same in a `ZStack`, with `.offset` on the cover | Travel between places, levels or years |

The accordion animates width, which costs a new layout on every frame. Keep the strips few and their
contents simple.

## Cost and care

- **Move layers, not layouts.** On Android, read the animated value inside the `graphicsLayer` lambda, so
  the layer redraws without recomposing. On iPhone, use offset, scale, rotation and opacity.
- **Make images, paths and point lists once** and keep them. Anything built on every frame turns into
  stutter.
- **Stop when nobody can see it.** A sensor or a frame loop that runs behind another app drains the
  battery.
- **A frame loop you write yourself ignores the system's motion setting.** On Android, check
  `ValueAnimator.areAnimatorsEnabled()`. On iPhone, read `accessibilityReduceMotion` and pass it to
  `TimelineView(.animation(paused:))`. Draw one still frame instead.
- **Add up movement, never multiply it.** `phase += speed * dt` on each frame. With `phase = time * speed`,
  a small change of speed moves everything at once, and people race or tremble. Take the steps of
  somebody who walks from the distance they have gone.
- **Count a very long frame as a short one**, such as 0.05 seconds. Otherwise everything jumps after a
  hitch.
- **The same thing stays in the same spot** when one screen replaces another. Put a shared title, button
  or object at the same coordinates on both, and only the rest seems to move.
- **A tap skips anything longer than a second.**
- **Text over an effect meets its contrast floor against the worst frame**, not the average one.
- **Check the licence** of every model, font and image, and credit it.

## Seeing it move

One screenshot says nothing about movement. Record a clip, then lay its frames out on one sheet. Android
records with [`adb shell screenrecord`](https://developer.android.com/tools/adb#screenrecord), the iPhone
simulator with `xcrun simctl io booted recordVideo clip.mp4`.

```bash
# Eight seconds from second 4, as four frames a second on one sheet
ffmpeg -ss 4 -t 8 -i clip.mp4 -vf "fps=4,scale=200:-1,tile=8x4" -frames:v 1 sheet.png
```

- **Read it in rows.** Look for a frame that does not belong, something that appears from nowhere, a
  subject that leaves the picture, and two frames that are the same in the middle of a move.
- **Take the same seconds again after a change**, and compare the two sheets.
- **Look at the start, the middle and the end** of every change of speed. Faults hide there.
- **A sheet does not show smoothness.** Count the frames on a weak phone for that, or ask the user.

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
