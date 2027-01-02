# Android rules for the nine passes

Read this beside [the nine passes](../passes.md). It holds what is particular to Android, for Jetpack
Compose and for XML Views. Starting values are in [tokens.md](tokens.md).

## What is different here

- **Material 3 already ships a neutral ramp.** `surfaceContainerLowest` through
  `surfaceContainerHighest` is that ramp. The job is to tint it and use its steps, not to invent one.
- **Android has accessibility floors, not just taste.** A 48dp touch target and 4.5:1 text contrast
  are requirements.
- **The system can overrule your palette.** Dynamic color takes the scheme from the user's wallpaper.
  In the direction's *System look* line, decide, and say why. A product whose character lives in its
  own palette turns it off and ships a fixed scheme. A utility that should disappear into the phone
  turns it on and accepts that its colors change. Shipping `dynamicDarkColorScheme()` without deciding
  is how an app ends up with no identity.

## 1. Spacing

- **Screen edges are 16dp** on a phone, 24dp on a tablet. A card's own padding is 16 or 20.
- **Set gaps with `Arrangement.spacedBy()`** on the parent rather than a `Spacer` between each pair.
- **List rows follow the Material spec**: 56dp for one line, 72dp for two, 88dp for three. Set them with
  `heightIn(min = …)` so they still grow at large font scales instead of clipping.
- **Touch targets are at least 48dp.** An icon button is 24dp of icon inside a 48dp box. In Compose,
  `Modifier.minimumInteractiveComponentSize()` or `sizeIn(minWidth = 48.dp, minHeight = 48.dp)`.

## 2. Color

- **Never ship a bare `darkColorScheme()` or `lightColorScheme()`.** With no arguments those return
  Material's stock baseline, the purple every unstyled Android app has. Pass a full scheme.
- **Use Material 3's roles.** Tint `surface` and the `surfaceContainer` steps toward the world, keeping
  saturation very low, so a surface never reads as a color on its own.
- **Three text roles.** `onSurface` for primary, `onSurfaceVariant` for secondary, and
  `onSurfaceVariant` at reduced alpha for muted. Not ten slightly different greys.
- **Borders are hairlines.** `outlineVariant` is already that.
- **Depth comes from surface steps, not shadows.** Prefer a `surfaceContainer` step over a
  `shadowElevation`.
- **Text on `primary` reaches 4.5:1.** On dark themes an off-white primary button with dark text often
  reads as more deliberate than a colored one, and leaves the accent for a smaller place.
- **No pure black or white surfaces.** A black theme offered on purpose for OLED screens is the
  exception.
- **Define the scheme once** in a `Theme.kt`, for light and dark, and read it through
  `MaterialTheme.colorScheme`.

## 3. Icons

- **Material Symbols** by default, outlined (`androidx.compose.material.icons`).
- **24dp everywhere**, 20dp in dense rows, 18dp only inside small controls.
- **Icons take the color of their text role**, usually `onSurfaceVariant`.
- **Every icon carries a `contentDescription`**, or `null` when a label beside it already says it.

## 4. Copy

- **Strings live in `strings.xml`**, not in the Kotlin.
- **Plurals go through `plurals`**, not `"(s)"`.
- **Sentence case everywhere**, buttons included.

## 5. Type

- **Define a `Typography` and use its roles.** A screen inventing its own `fontSize` on every `Text`
  has no system.
- **Weights 400 and 500**, 600 at most for rare emphasis. The theme's display face may be bolder, in the
  large figure and the headings only.
- **Text meant for reading is 16sp**, `bodyLarge`, with a line height near 1.5. On a tablet, cap its
  width so that a line stays under about 75 characters.
- **Font files go in `res/font/`** and into one `FontFamily` applied through the `Typography`.
- **Text sizes in `sp`, everything else in `dp`.** An `sp` padding grows with the font setting and tears
  the layout apart. A `dp` text size ignores the user's choice entirely.
- **Tabular figures** come from `TextStyle(fontFeatureSettings = "tnum")`.

## 6. Layout

- **Use a `Scaffold`** with a real top app bar rather than a `Text` at the top of a column.
- **A long screen is a `LazyColumn`**, not a `Column` with `verticalScroll`.
- **Handle insets.** `enableEdgeToEdge()` plus the `Scaffold`'s padding, or content ends up under the
  status bar and the gesture bar.
- **Adapt by window size class.** Bottom navigation on compact, a navigation rail on medium, a drawer
  on expanded.

## 7. Details

- **Define a `Shapes`** and use its steps. Controls 8 to 12dp, cards 12 to 16dp, sheets 16 to 28dp. Not
  everything is a pill.
- **The ripple stays**, unless the control draws its own press, as `Pressable` in the
  [starter files](../making.md) does. A custom `indication` is fine. None at all is not.
- **People using a keyboard, a D-pad or Switch Access** have only the focus indicator to follow.
- **The adaptive launcher icon respects its safe zone.** The foreground is 108dp with only the middle
  66dp guaranteed visible, because the launcher masks and animates the rest.

## 8. Visuals

- **Images carry a `contentDescription`** or are explicitly decorative.
- **A `VectorDrawable`** scales to every density from one file.

## 9. Motion

- **Animate opacity and transform**, never width, height, padding or large blurs. Prefer
  `animateFloatAsState` and `AnimatedVisibility` over `animateContentSize` on a large subtree.
- **One ease-out curve** for pages, sheets and lists. A spring belongs to the app's own drawn buttons and to the
  living thing, and only where the theme's material would give.
- **Compose's own animations follow the system setting.** A frame loop you write yourself does not, so
  check `ValueAnimator.areAnimatorsEnabled()`.

## Checklist

- [ ] `darkColorScheme()` and `lightColorScheme()` are both given a full scheme
- [ ] No `Color(0xFF…)` inside a screen file
- [ ] The dynamic color decision was made on purpose and written in the direction
- [ ] Every tappable thing is at least 48dp
- [ ] No hardcoded `sp` outside the `Typography`, and no `sp` used for spacing
- [ ] Every icon has a considered `contentDescription`
- [ ] Every string is in `strings.xml`, and counts use `plurals`
- [ ] Content clears the status bar and the gesture bar
- [ ] The launcher icon survives its mask

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
