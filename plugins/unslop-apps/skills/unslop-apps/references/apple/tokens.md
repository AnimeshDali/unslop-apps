# Tokens for iPhone and iPad

Starting values for each pass, in points. When the project already has a good system, keep its values
and fix only how they are used.

## Spacing scale

4, 8, 12, 16, 20, 24, 32, 40, 48, 64

- Between an icon and its label: 8 to 12
- Between a label and its group: 8
- Between groups and cards: 12 to 24
- Between sections: 24 to 32
- Screen edge: the system margin, usually 16 on an iPhone
- Card padding: 16 to 20

## Sizes with a floor

| Thing | Value | From |
|---|---|---|
| Tap target | 44×44 by default, 28×28 at the very least | HIG |
| Around a control with a shape | About 12 | HIG |
| Around a control without one | About 24 | HIG |
| Text | 17 by default, 11 at the very least | HIG |
| Contrast up to 17 points | 4.5:1 | HIG |
| Contrast from 18 points, or in bold | 3:1 | HIG |

## Text styles at the default size

| Style | Size / line height | Weight | Typical use |
|---|---|---|---|
| `.largeTitle` | 34 / 41 | Regular | A top-level screen's title |
| `.title` | 28 / 34 | Regular | One large figure or heading |
| `.title2` | 22 / 28 | Regular | A section on a busy screen |
| `.title3` | 20 / 25 | Regular | A card's heading |
| `.headline` | 17 / 22 | Semibold | A row's title when it needs weight |
| `.body` | 17 / 22 | Regular | Reading, and most rows |
| `.callout` | 16 / 21 | Regular | Supporting text |
| `.subheadline` | 15 / 20 | Regular | A row's second line |
| `.footnote` | 13 / 18 | Regular | Section footers |
| `.caption` | 12 / 16 | Regular | Meta |
| `.caption2` | 11 / 13 | Regular | The floor |

These grow and shrink with the user's setting. Use the names, not the numbers.

## Color

| Role | Use it for |
|---|---|
| `Color(.systemBackground)` | The page |
| `Color(.secondarySystemBackground)` | A group or card on the page |
| `Color(.tertiarySystemBackground)` | Something inside that group |
| `Color(.systemGroupedBackground)` and its steps | The same three jobs behind a grouped list |
| `.primary` | Primary text |
| `.secondary` | Secondary text and most icons |
| `Color(.tertiaryLabel)` | Placeholder-like text only, never information |
| `Color(.separator)` | Hairlines |
| `Color.accentColor` | The one accent |
| `.red`, `.green`, `.orange` | Meaning only |

If the direction calls for its own surfaces, define the same three steps in the asset catalog under
names from the product, and use them the same way.

## Corners

- Controls 10 to 12, cards 16 to 20, always `.continuous`
- An inner radius equals the outer one minus the padding between them
- Sheets and bars keep the system's own

## Motion

| Kind | Start with |
|---|---|
| State feedback | `.snappy(duration: 0.2)` |
| Something entering or leaving | `.smooth(duration: 0.3)` |
| Reduced motion | No movement, or a short fade |

## Which control for which data

| The data | The control |
|---|---|
| A number in a range | `Slider`, with the value shown |
| A small count | `Stepper` |
| On or off | `Toggle` |
| One of two to five | `Picker` with `.segmented` |
| One of many | `Picker` in a `Form`, or a menu |
| Many of several | A `List` with selection |
| A time or a date | `DatePicker` |
| A color | `ColorPicker` |

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
Sizes and contrast figures marked HIG are from Apple's
[Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines).
