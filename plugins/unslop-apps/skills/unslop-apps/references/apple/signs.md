# Signs of slop on iPhone and iPad

Go through every group and note each sign you find, with the file and line it lives on. Each line
pairs the sign with its fix.

Signs marked **[A]** are accessibility faults as well as design ones. Fix those whatever the direction
says.

## Theme and color

- A purple-to-blue `LinearGradient` on a header, a card or a button → one color from the direction. This is the loudest sign on an iPhone
- System blue on everything because no `AccentColor` was set → choose an accent, or keep blue on purpose and use it once or twice
- `Color(red:green:blue:)` or a `Color(hex:)` helper inside views → named colors in the asset catalog
- `Color.white` and `Color.black` as surfaces → `Color(.systemBackground)` or your own named surface
- `.preferredColorScheme(.dark)` hiding a light mode that was never designed → design both
- A colored `.shadow` or a glow → no shadow, or a system background one step up
- `Color.gray` or `.opacity(0.5)` for secondary text → `.secondary`
- `.ultraThinMaterial` or `.glassEffect` on cards, rows or backgrounds → a solid surface
- **[A]** Text on the accent below the contrast floor → darken the accent or change the text color
- **[A]** An error, a selection or a status shown by color alone → add a word, a symbol or a shape

## Spacing and size

- More than about six distinct spacing values on one screen → a scale of 4, 8, 12, 16, 20, 24, 32
- `Spacer().frame(height: 13)` between children → `VStack(spacing:)`
- Different `.padding` on sibling cards → one value
- `.frame(height:)` on anything holding text → `minHeight`, so it grows with the text
- `.frame(width: 390)` or `UIScreen.main.bounds` → let it fill, and use size classes
- **[A]** A tappable thing under 44×44 points → a larger frame with `.contentShape`

## Type

- **[A]** `.font(.system(size: 14))` on text people read → a text style
- **[A]** `.custom("Name", size: 20)` with no `relativeTo:` → tie it to a text style
- `.fontWeight(.heavy)` or `.black` on headings → semibold, and let size and color do the rest
- `.rounded` on everything, chosen by nobody → pick the design from the character
- **[A]** `.lineLimit(1)` with `.minimumScaleFactor(0.5)` → let it wrap
- Digits that shift as a timer runs → `.monospacedDigit()`
- `.textCase(.uppercase)` or typed capitals on labels → the platform's case for that element

## Icons

- Emoji as an icon, a status or label decoration → an SF Symbol
- A symbol sized with `.resizable().frame(…)` → `.font` and `.imageScale`
- A symbol in a tinted circle on every row → plain symbols, or none
- A different color for every row's icon with no meaning behind it → one role
- `sparkles` or `wand.and.stars` for anything to do with AI → a symbol for what it does
- **[A]** `Button { } label: { Image(systemName: "plus") }` with no label → `Label` with `.iconOnly`, or `.accessibilityLabel`

## Copy

- `"\(count) day(s)"` → a plural variation in the String Catalog
- `Welcome back, Alex! 👋` as a title → the name of the screen
- Exclamation marks in interface text → a plain statement
- `Oops! Something went wrong` → what happened and what to do
- Hype words: supercharge, seamless, unlock, magic, revolutionize → what it actually does
- Title case on one button and sentence case on the next → one style for each kind of element
- `No data` → `ContentUnavailableView` with the next step

## Components and layout

- A `ScrollView` of rounded cards holding settings or rows → a `List` or `Form`
- A `Text` in an `HStack` standing in for a navigation bar → `NavigationStack` with a title and toolbar
- A hand-built floating tab bar → `TabView`
- A floating round `+` button carried over from Android → a toolbar button
- A `Stepper` or `+` and `−` buttons for a wide range → a `Slider`
- A hamburger menu on an iPhone → a tab bar for the main sections, or a toolbar menu for the rest
- Several filled buttons of equal weight → one `.borderedProminent`
- `.toolbarBackground` or an opaque color behind a bar on iOS 26 → remove it
- `.ignoresSafeArea()` on content → on the background only
- `.buttonStyle(.plain)` on a button that then shows no press → a style that reads `isPressed`
- A `ProgressView` alone in the middle of an empty screen → keep the layout, and redact it with `.redacted(reason: .placeholder)`

## Visuals

- An app icon with a gradient, a gloss and a white glyph, on every app → one idea from the product
- An icon with rounded corners or a shadow drawn in → square layers in Icon Composer
- Glossy blobs, `MeshGradient` backdrops, stock robots → remove, or make one of them the chosen moment
- A widget that still uses the default template → the app's own palette and type
- **[A]** An `Image` with neither a label nor a decorative marking → one or the other

## Touch

- A card or object that stays highlighted after the finger has gone → clear it when the finger lifts or the gesture is cancelled. Hover styles are for a mouse, which ends them by moving on
- A menu that opens and closes again with the same tap → it listens only after that finger has lifted
- A pinch that zooms toward the middle of the view → toward the fingers. `MagnifyGesture` gives its `startAnchor`
- **[A]** Zoom, size or turning by gesture only → buttons that do the same
- A panel drawn for a wide screen and cut off on an upright phone → draw it for the narrow screen first, and let it scroll
- An angle, a size or a place that the user set and the app forgets → `@SceneStorage` keeps small things like these. It is a fault in behaviour, so name it in the report first
- No visible way to close a full screen, or a way home that sits inside a menu → one clear button, at the edge

## Motion

- `.repeatForever` on something that is not live → static
- `.spring(bounce: 0.4)` or `.bouncy` on ordinary UI → `.smooth` or `.snappy`
- `.scaleEffect` on every press → the system's button styles, or one press drawn in the theme's medium
- `.onAppear` flying each card in on its own delay → one short fade, or nothing
- Two or more things moving at once → one, and the rest still. The living thing counts as the one
- `.symbolEffect` looping on several icons → once, when something happens
- **[A]** Motion that ignores `accessibilityReduceMotion` → a still version

## Template look

Not slop, but what a cleaned-up screen falls back to when nobody decided anything.

- Every setting standard, correct and characterless → let the direction move the accent, the display
  type and the one moment
- A screen that would fit another app if you swapped the name → its own nouns in the copy

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
Sizes and contrast figures marked HIG are from Apple's
[Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines).
