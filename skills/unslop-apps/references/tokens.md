# Tokens

Starting values for each pass, in Android units. When the project already has a good
system, keep its values and fix only how they are used. These are starting points, not a
house style, so let the direction move them.

## Spacing scale, in dp

4, 8, 12, 16, 20, 24, 32, 40, 48, 64

- Inside a control: 4 to 12
- Between related items, such as rows in a list: 0 to 8
- Between a label and its group: 8
- Between groups and cards: 12 to 24
- Between sections: 24 to 32
- Screen edge padding: 16 on a phone, 24 on a tablet
- Card padding: 16 to 20

## Sizes with a floor

| Thing | Value | Why |
|---|---|---|
| Touch target | 48dp minimum | Accessibility requirement, not a preference |
| Icon | 24dp, 20dp dense | Material's standard, unlike the web's 16 to 18px |
| List row | 56 / 72 / 88dp | One, two and three lines, from the Material spec |
| Top app bar | 64dp small | Larger variants are taller by design |
| Text contrast | 4.5:1 | Against the surface it actually sits on |
| Icon-only button | 24dp icon in 48dp box | The icon is not the target |

Set heights that contain text with `heightIn(min = …)`, never a fixed `height()`, so they
still grow when the user raises the font size.

## Color

Material 3's scheme already is the neutral ramp. Tint it toward the world from the
direction, keeping saturation very low, so no surface reads as a color on its own.

| Role | Use it for |
|---|---|
| `surface` | The page |
| `surfaceContainerLowest` … `surfaceContainerHighest` | The five steps of the ramp. Depth comes from these, not from shadows |
| `onSurface` | Primary text |
| `onSurfaceVariant` | Secondary text, and every icon |
| `onSurfaceVariant` at 0.6 alpha | Muted text |
| `outlineVariant` | Hairline borders |
| `primary` / `onPrimary` | The one accent. The primary action, the selection, or the number that matters |
| `error` / `tertiary` | Meaning only, toned down to sit in the palette |

Two rules that catch most mistakes. Define the scheme once in `Theme.kt`, for light and
dark. Read it everywhere through `MaterialTheme.colorScheme`, never as a literal.

On a dark theme, an off-white primary button with dark text often reads as more deliberate
than a colored one, and leaves the accent free for something smaller and more meaningful.

## Type

Material 3 has fifteen roles. Pick a handful and keep to them.

| Role | Typical use |
|---|---|
| `headlineSmall` / `headlineMedium` | The screen title |
| `titleMedium` | A section header |
| `bodyLarge` | Body text and list row titles |
| `bodyMedium` | Supporting text |
| `labelLarge` | Buttons |
| `labelSmall` | Captions and meta |

- Weights 400 and 500. 600 at most, rarely.
- Hierarchy from size and color, not weight.
- Figures get `fontFeatureSettings = "tnum"` so columns line up and a changing number does
  not shift the layout.
- Font files in `res/font/`, one `FontFamily`, applied through the `Typography`.

## Shapes

| Step | Radius | Use |
|---|---|---|
| `extraSmall` | 4dp | Chips, small marks |
| `small` | 8dp | Buttons, text fields |
| `medium` | 12dp | Cards |
| `large` | 16dp | Large cards, dialogs |
| `extraLarge` | 28dp | Bottom sheets |

Nested radius: an inner radius equals the outer minus the padding between them, never below
4dp. A 16dp card with 12dp padding holds a 4dp inner shape.

## Motion

| Kind | Duration | Curve |
|---|---|---|
| State feedback | 100ms | Linear or ease-out |
| Small enter or exit | 200 to 250ms | Ease-out entering, ease-in leaving |
| Container transform | 300 to 400ms | Emphasised easing |

One curve and a few durations across the screen. Animate opacity and transform only. At
most one entrance on load.

## Which control for which data

The commonest Android design fault is a control that does not match what it sets.

| The data | The control |
|---|---|
| A number in a range | `Slider` |
| On or off | `Switch` |
| One of several | `RadioButton` group, or a segmented button for two or three |
| Many of several | `Checkbox` list |
| A time of day | A time picker, not a stepper |
| A date | A date picker |
| One of many, from a long list | A dropdown or a search field |

Two buttons that add and subtract are almost never the answer.

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
Android version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
