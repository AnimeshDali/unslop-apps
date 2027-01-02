# iPhone and iPad rules for the nine passes

Read this beside [the nine passes](../passes.md). It holds what is particular to iOS and iPadOS, for SwiftUI
and UIKit. Starting values are in [tokens.md](tokens.md). Sizes are in points.

## What is different here

- **The system look is already designed.** A plain `List` in a `NavigationStack` is not slop. What looks
  generated on an iPhone is a screen that throws it away for gradient cards, custom bars and emoji.
- **The system palette is pure black and white on purpose.** `systemBackground` is white in light and
  black in dark. Keep it if you keep the system palette. If you choose your own, tint it.
- **Liquid Glass belongs to bars and controls.** From iOS 26, standard bars, tab bars and sheets have it
  already. It does not go in the content layer.
- **Text follows Dynamic Type**, up to accessibility sizes several times larger than the default.
- In the direction's *System look* line, say which parts stay standard, usually navigation, lists and
  sheets, and where the app's own character shows.

## 1. Spacing

- **Use the system's margins.** `.padding()` with no number, `.scenePadding()`, and the insets of `List`
  and `Form` line up with everything else on the phone. 16 is the usual edge on an iPhone.
- **Set gaps once**, in `VStack(spacing:)`, not with a `Spacer().frame(height:)` between each pair.
- **Tap targets are 44×44 points**, and never under 28×28 (HIG). Grow the area, not the picture:
  `.frame(minWidth: 44, minHeight: 44)` with `.contentShape(.rect)`.
- **Leave room between controls.** About 12 points around ones with a visible shape, 24 around ones
  without (HIG).

## 2. Color

- **Set an accent.** The untouched system blue is this platform's stock theme. Define `AccentColor` in
  the asset catalog, and leave the navigation to pick it up.
- **Custom colors live in the asset catalog**, each with a light, a dark and an increased-contrast
  variant. `Color(red:green:blue:)` in a view has none of them.
- **Use the semantic colors for everything else**: `Color(.systemBackground)`,
  `Color(.secondarySystemBackground)`, `.primary`, `.secondary`, `Color(.separator)`. Never copy their
  values, which change between releases, and never use one for another's job.
- **Grouped backgrounds go with grouped lists.** Do not mix the two families on one screen.
- **Contrast** is 4.5:1 up to 17 points and 3:1 from 18 points or in bold (HIG). For custom colors on
  small text, aim for 7:1.
- **Depth in dark mode comes from the system's raised backgrounds**, not from shadows.
- **Color goes on the background of the main button**, not on every symbol in a toolbar.
- **Do not add an appearance setting** to the app. People already chose one for the phone.

## 3. Icons

- **SF Symbols** by default. They match the text beside them in size and weight, so size them with
  `.font` and `.imageScale`, not with `.resizable().frame`.
- **One rendering mode across the screen**, usually monochrome or hierarchical.
- **`Label("Name", systemImage: "…")`** keeps the text, the icon and the spoken label together. Use
  `.labelStyle(.iconOnly)` when only the icon shows, and the label is still read aloud.
- **Hide decoration** with `Image(decorative:)` or `.accessibilityHidden(true)`.
- **SF Symbols may not be used in an app icon or a logo**, and are for Apple platforms only.

## 4. Copy

- **Strings live in a String Catalog.** `Text("Save")` is already localizable, so it is not a fault
  here. Joining strings with `+`, or `Text(verbatim:)` on real copy, is.
- **Plurals come from the catalog's plural variations**, never `"\(count) day(s)"`.
- **Title case is normal on Apple's buttons and menus**, and sentence case is normal elsewhere. Pick one
  for each kind of element and hold to it across the app.

## 5. Type

- **Use the text styles**: `.largeTitle` to `.caption2`. `.font(.system(size: 14))` does not grow with the
  user's setting.
- **Body is 17 points, and nothing goes under 11** (HIG).
- **A custom font keeps growing** when it is tied to a style: `.custom("Name", size: 34, relativeTo:
  .largeTitle)`. Give fixed sizes that sit beside text an `@ScaledMetric`.
- **The system has more than one voice.** `.fontDesign(.serif)` is New York, and `.rounded` and
  `.monospaced` are there too, at no cost and with no licence to check.
- **Regular, medium, semibold and bold.** Avoid ultralight, thin and light (HIG).
- **`.monospacedDigit()`** for figures that change or line up.
- **`.minimumScaleFactor` is not a fix for text that does not fit.** Let it wrap, or change the layout at
  accessibility sizes with `ViewThatFits` or `dynamicTypeSize.isAccessibilitySize`.

## 6. Layout

- **`NavigationStack` with a real title and toolbar**, not a `Text` in an `HStack` at the top.
  `NavigationSplitView` on iPad.
- **`List` or `Form` for rows and settings**, not a `ScrollView` of rounded rectangles. They bring
  swipe actions, separators, selection and the right row height.
- **A tab bar moves between sections.** It does not hold actions, and it stays visible.
- **A short task opens in a sheet** with `.presentationDetents`.
- **Respect the safe area.** Only backgrounds use `.ignoresSafeArea()`. Pin a bottom button with
  `.safeAreaInset(edge: .bottom)`.
- **Adapt by size class**, never by device name or `UIScreen.main.bounds`.
- **Empty screens use `ContentUnavailableView`** (iOS 17 and up), with what to do next.

## 7. Details

- **Start from the system's button styles.** `.borderedProminent` for the one main action, `.bordered` or
  plain for the rest. In a full run, the main action may be drawn in the theme's medium. A custom `ButtonStyle` must show `configuration.isPressed` and the disabled state.
- **Tell actions apart by style, not size** (HIG).
- **Corners are continuous and concentric.** `.rect(cornerRadius: 16, style: .continuous)`, and
  `ConcentricRectangle` from iOS 26.
- **Remove custom backgrounds behind bars and tab bars**, so the system's own material can work.
- **Use glass sparingly on your own controls**, only on the most important floating ones, and never on
  cards, rows or backgrounds.
- **Haptics are feedback too.** `.sensoryFeedback` on something that locks, finishes or fails. Not on
  every tap. A button the app draws itself may have a light one, as `Pressable` in the
  [starter files](../making.md) does.
- **On iPad, a pointer and a keyboard are likely.** Check hover, focus and shortcuts.
- **The app icon is made in layers with Icon Composer.** Square, with no rounded corners, gloss or shadow
  drawn in, because the system adds them. Check it in light, dark, clear and tinted.

## 8. Visuals

- **SwiftUI shapes, `Canvas` and Swift Charts** draw most of what an app needs, sharp at any size.
- **Flat artwork goes in as SVG or PDF** with Preserve Vector Data on.
- **Widgets, Live Activities and the launch screen** share the palette and type. A widget must also read
  in one tint, with its background removed.

## 9. Motion

- **Read `accessibilityReduceMotion`** and give the still version. SwiftUI does not stop your own
  animations for you.
- **Respect `accessibilityReduceTransparency`** wherever you use a material of your own.
- **`.smooth` or `.snappy`**, not `.bouncy`, on pages, sheets and lists. A spring belongs to the app's own drawn
  buttons and to the living thing. Always `.animation(_:value:)` with a value.
- **A changing number uses `.contentTransition(.numericText())`.**
- **No `.repeatForever` on anything that is not live.**
- **Zoom and matched transitions** suit a thing that opens into its own detail, and nothing else.

## Checklist

- [ ] The accent was chosen, and system blue is there only on purpose
- [ ] Custom colors are in the asset catalog, with light, dark and increased-contrast variants
- [ ] Every tap target is at least 44×44 points
- [ ] No fixed `.system(size:)` on text people read
- [ ] The screen works at the largest accessibility text size
- [ ] SF Symbols are sized by font, and icon-only buttons have a spoken label
- [ ] Navigation, lists and sheets are the system's own, and nothing blocks the bars' material
- [ ] No glass in the content layer
- [ ] Reduce Motion and Reduce Transparency both have a sensible result
- [ ] The icon has no baked-in corners, gloss or shadow

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
Sizes and contrast figures marked HIG are from Apple's
[Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines).
