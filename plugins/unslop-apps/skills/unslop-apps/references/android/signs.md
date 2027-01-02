# Signs of slop on Android

Go through every group and note each sign you find, with the file and line it lives on.
Each line pairs the sign with its fix.

Signs marked **[A]** are accessibility faults as well as design ones. Fix those whatever
the direction says.

## Theme and color

- `darkColorScheme()` or `lightColorScheme()` called with no arguments → a full scheme built from the direction. This is the loudest sign on Android and usually the first thing to fix
- `Color(0xFF…)` written inside a screen file → a role from `MaterialTheme.colorScheme`
- A dark theme with no light theme, or a light one with no dark → both, defined together in `Theme.kt`
- `dynamicDarkColorScheme()` shipped without a decision → decide, and write the reason in the direction
- Hardcoded `Color.White` and `Color.Black` → `onSurface`, `surface` and their variants, so they follow the theme
- Surfaces separated by `shadowElevation` on a dark theme → tonal steps, `surfaceContainerLow` through `surfaceContainerHighest`
- Many near-identical greys for text → three roles: `onSurface`, `onSurfaceVariant`, and `onSurfaceVariant` at reduced alpha
- Everything tinted with the accent, so nothing leads → `primary` once or twice per screen
- Hue gradients on surfaces, gradient text, colored glows → one neutral surface, depth from steps and hairlines
- A status bar or navigation bar colour that does not match the screen behind it → `enableEdgeToEdge()` and let the content show through
- `#000000` or `#FFFFFF` as a surface nobody chose → a neutral tinted toward the world
- **[A]** An error, a selection or a status shown by color alone → add a word, an icon or a shape
- **[A]** Text on `primary` below 4.5:1 → darken the accent or put dark text on it

## Spacing and size

- More than about six distinct dp values on one screen → a scale of 4, 8, 12, 16, 20, 24, 32
- Odd values among multiples of 4, like 6, 10, 13, 18 → the nearest step
- `Spacer(Modifier.height(…))` between every pair of children → `Arrangement.spacedBy()` on the parent
- Rows in one list with different heights → one height from the Material spec, 56, 72 or 88dp
- Uneven padding inside sibling cards → one value
- Screen padding of 24 to 32dp copied from a web design → 16dp on a phone, 24dp on a tablet
- A section label as far from its own items as from the section above → closer to its own, like 24dp above and 8dp below
- Fixed `height()` on anything holding text → `heightIn(min = …)`, so it grows at large font scales
- **[A]** A tappable thing under 48dp → `minimumInteractiveComponentSize()` or a 48dp minimum box

## Type

- `fontSize = 14.sp` written on a `Text` → a role from the `Typography`
- Three of Material's fifteen type roles used across a whole app → a chosen handful with real hierarchy
- `fontWeight = FontWeight.Bold` as the only hierarchy → size and color first, weight 400 and 500
- Weights 700 to 900 on headings → 500, and a larger size, unless it is the theme's display face
- `FontFamily` named on individual `Text` calls → one family in the `Typography`
- A size in `dp`, or a padding in `sp` → `sp` for text only, `dp` for everything else
- Figures in a column aligned left → right-aligned, with tabular figures
- Long text in 12 or 14sp → 16sp, with a line height near 1.5
- Figures in mixed formats, `48,210` beside `124,860.40` → one format, and `fontFeatureSettings = "tnum"`
- Negative letter spacing on small text → zero or slightly positive
- `ALL CAPS` labels, or `Title Case` → sentence case
- Italic for emphasis → color or weight

## Icons

- Emoji as an icon, a status or label decoration → one line icon set, usually Material Symbols outlined
- Emoji inside counts and pills, like `3 👤` → a plain number
- Icons in several sizes on one screen → 24dp, 20dp in dense rows
- Icons given their own colors → the color of their text role
- Icons nudged out of the column → the same icon box width in every row
- A sparkle for anything to do with AI → remove
- **[A]** `contentDescription` left at a default, or a description on a decorative icon that repeats its label → describe what it does, or `null` when the label already says it
- No icons at all on a screen of many rows → one per row where it distinguishes, none where it would just decorate

## Copy

- `Text("Save")` with the string in the Kotlin → `stringResource(R.string.save)`
- `"5 day(s)"` built from a number and a word → a `plurals` resource
- A greeting title → the screen or the period as the title
- Exclamation marks in interface text → a plain statement
- Trailing periods on labels, titles and buttons → none
- `Search anything…` → `Search`
- Hype words: supercharge, seamless, unlock, magic, revolutionize → what it actually does
- `+12%` with nothing to compare against → `+12% vs last month`
- Placeholder data like `$123,456` or `[X]` → plausible figures
- An empty state that says `No data` → what to do about it
- A notification or an error written more carelessly than the screen → the same care; they are read more often

## Components and layout

- Ten identical cards stacked in one scroll → section headers on the plain background, cards only for things that really are separate objects
- Stepper buttons `+5` and `−5` for a numeric range → a `Slider`
- A `Column` with `verticalScroll` holding a long list → a `LazyColumn`
- A `Text` at the top of a column standing in for a title bar → a `Scaffold` with a top app bar
- A disabled control with no reason given → say why beside it
- The ripple removed, or replaced with a scale bounce → keep the press feedback, or draw a press that can be seen, heard and felt
- Configuration above the state the user opened the app to check → state first
- A dp breakpoint guessed for tablets → window size classes
- Content under the status bar or the gesture bar → `enableEdgeToEdge()` and the `Scaffold` insets
- Every corner a pill → radius by size, with the nested-radius rule
- A border around a surface that already differs in tone → drop the border
- **[A]** The focus indicator removed or invisible → put it back
- Glowing pills for counts or status → quiet muted text
- Several buttons of equal weight → one primary, at most one secondary

## Touch

- A card or object that stays highlighted after the finger has gone → clear it when the finger lifts or the gesture is cancelled. Hover styles are for a mouse, which ends them by moving on
- A menu that opens and closes again with the same tap → it listens only after that finger has lifted
- A pinch that zooms toward the middle of the view → toward the fingers. `detectTransformGestures` gives their `centroid`
- **[A]** Zoom, size or turning by gesture only → buttons that do the same
- A panel drawn for a wide screen and cut off on an upright phone → draw it for the narrow screen first, and let it scroll
- An angle, a size or a place that the user set and the app forgets → a fault in behaviour, so name it in the report
- No visible way to close a full screen, or a way home that sits inside a menu → one clear button, at the edge

## Visuals

- A generated hero image on an app screen → app screens rarely need one; the moment comes from the content
- Glossy blobs, orbs, nebulas, stock robots or glowing brains → remove
- A PNG shipped at one density → a `VectorDrawable`
- A launcher icon drawn to the full 108dp → artwork inside the middle 66dp safe zone, since launchers mask and animate the rest
- An overlay, lock screen or full-screen alert on a different palette from the app → the same palette, type and spacing
- **[A]** An `Image` with no `contentDescription` and no decorative marking → one or the other

## Motion

- Two or more things moving at once → one, and the rest still. The living thing counts as the one
- Pulsing or breathing on something that is not live → static
- Bouncy springs on pages, sheets and lists → one ease-out curve
- `animateContentSize()` on a large subtree → animate opacity and transform instead
- Animating width, height or padding → transform and opacity
- Every card entering from a different direction → one short fade and rise with a small stagger
- **[A]** Animation that ignores the system "remove animations" setting → honour it

## Template look

Not slop, but what a cleaned-up screen falls back to when nobody decided anything. Watch
for these after the passes.

- A grey surface, the default font, white text, and one accent button, on a product whose
  world is warm or bright → a ramp tinted toward the world, and an accent from it
- A screen that would fit another app if you swapped the name → its own nouns in the copy
- Material 3 defaults everywhere, correct and characterless → let the direction move the
  palette, the type and the shapes
- Dynamic color left on, so the app has whatever palette the wallpaper gives it → decide

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
