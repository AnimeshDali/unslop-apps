# Effects

Named effects and how each is built on Android. Read this when writing the direction, and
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

| Effect | What it does | How on Android | Fits |
|---|---|---|---|
| **Parallax** | Layers move at different speeds on scroll or tilt | `graphicsLayer { translationY = … }` read from the scroll state, or a rotation sensor for tilt | Headers, onboarding, game menus |
| **Exploded view** | An object comes apart as you scroll | A 3D model through SceneView or Filament. For a simple shape, project the points yourself and draw on a `Canvas` | A device, a product, a structure with parts |
| **Before and after** | A handle reveals one image over another | Two stacked images, the top one clipped with `drawWithContent { clipRect(right = x) { … } }` | Edits, scans, restorations, comparisons |
| **Liquid distortion** | An image ripples under the finger | An AGSL `RuntimeShader`, Android 13 and up. Older phones get the still image | Onboarding or a cover image, never a tool |
| **Gooey button** | A button stretches toward the finger | Shape morphing with `androidx.graphics:graphics-shapes` | The one main action, never keys or settings |
| **Spiral gallery** | Images turn past on a curve | A `HorizontalPager` with `rotationY` and `cameraDistance` set in `graphicsLayer` | Portfolios, collections, covers |
| **Particle portrait** | Thousands of dots form an image and scatter | Sample the bitmap once, then `drawPoints` on a `Canvas` | A splash or an about screen |
| **Image accordion** | Narrow strips, and the tapped one widens | A `Row` with an animated `weight`. This one does animate width, so keep the strips few and their contents simple | Choosing between a few modes or projects |
| **ASCII animation** | A picture drawn as moving characters | Text in a mono font on a `Canvas`, on a coarse grid | Developer tools, title and loading screens |
| **Dither burst** | A dotted image breaks apart and settles | An ordered-dither pattern with `drawPoints` | Title screens, revealing a result |

## Cost and care

- Move things with `graphicsLayer`, and read the animated value inside its lambda. The layer
  then redraws without recomposing the screen.
- Make bitmaps, paths and point lists once and keep them with `remember`. Anything allocated on
  every frame turns into stutter.
- Stop when nobody can see it. A sensor or a frame loop that runs behind another app drains the
  battery.
- Compose's own animations follow the system's animation setting. A frame loop you write
  yourself, with `withFrameNanos` or a `Choreographer`, does not, so check
  `ValueAnimator.areAnimatorsEnabled()` and draw one still frame instead.
- Text over an effect meets its contrast floor against the worst frame, not the average one.
- Check the licence of every model, font and image, and credit it.

---

Written by Animesh Dali for this Android version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
