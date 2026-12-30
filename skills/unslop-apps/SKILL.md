---
name: unslop-apps
description: Turns a generated-looking Android app into a designed one. Finds a direction from the product itself, then fixes spacing, color, icons, copy, type, layout, details, visuals and motion in that order, in Jetpack Compose or Views. Use when the user asks to unslop, polish, clean up or redesign an Android screen, or when an app shows the usual tells like a bare darkColorScheme(), every card identical, emoji in labels, stepper buttons doing a slider's job, no icons, dp values that follow no grid, or touch targets under 48dp. Works on Compose and on XML layouts, for phone and tablet apps.
license: CC-BY-4.0
metadata:
  adapted-from: unslop by Damir Sokolovsky
  adapted-for: Android, Jetpack Compose and Views
---

# Unslop Apps

This is an Android adaptation of **unslop**, created by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), who started the Unslopping series on X. It is
licensed under [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), so keep this credit in
any copy or adaptation. The original works on React, Tailwind, HTML and CSS. The direction, the
nine passes and their order are his. Animesh Dali adapted it for Android. What changes here is
every value and mechanism, because Android is not a browser, plus the working rules and the
effects library, which are new.

**Read the original's `SKILL.md` too when it is installed** (`unslop@heydamir`). It carries
the reasoning behind each pass at more length than is repeated here.

## What is different on Android, and why a separate skill

Five things make a straight copy wrong.

- **There is no browser.** You cannot open the screen and screenshot it. Seeing the screen
  at all is the hardest part of the job, so it has its own reference:
  [references/seeing.md](references/seeing.md). Read it first.
- **Material 3 already ships a neutral ramp.** The original tells you to build one. On
  Android `surfaceContainerLowest` through `surfaceContainerHighest` *is* that ramp, and
  the job is to tint it and use its steps, not to invent one.
- **Android has accessibility floors, not just taste.** A 48dp touch target and a 4.5:1
  contrast ratio are requirements. They are not negotiable against a design direction.
- **The system can overrule your palette.** Dynamic color takes the scheme from the user's
  wallpaper. A product with a character has to decide about that on purpose.
- **Sizes differ.** Web icons are 16 to 18px; Android's are 24dp. Web page padding is 24 to
  32; Android screen padding is 16. Copying the original's numbers gives a screen that
  looks like a website shrunk onto a phone.

## Run it

1. **See the screen.** Read [references/seeing.md](references/seeing.md) and get an actual
   image if you can. Reasoning from source alone is the last resort, and when you do it,
   say so in the report rather than implying you looked.
2. **Audit.** Go through [references/signs.md](references/signs.md) and list every sign you
   find, one line each, with the file and the line it lives on. Then run the checklist at the
   end of this file and write down how many lines pass. That is the score before.
3. **Decide how much to change.**
   - **Heavy slop**, many signs across color, type, icons and copy. Run the full process.
   - **Light slop**, a screen that is mostly designed with a few signs left. Polish mode:
     fix only what the audit found, take the direction from what is already there, and keep
     the palette, type and layout. Bigger ideas go in the report as suggestions.
   - **No slop.** Say so plainly, suggest two or three refinements with exact values, and
     stop. Never change a good screen to make it different.
4. **Set the direction and stop.** Write the direction lines below, show the audit and the
   direction, and wait. Changing the direction later means redoing every pass. Skip the
   wait only when the user has said to just get on with it.
   Where one decision shapes everything after it, like the palette or the navigation, show two
   or three options with what each costs, unless the user asked you to choose.
   Starting values for every pass, in Android units, are in
   [references/tokens.md](references/tokens.md). Read it before the first pass.
5. **Fix in nine passes, in order.** Finish a pass across the whole screen before starting
   the next. Spacing comes first because everything reads differently once the rhythm is
   right. Copy comes before type and layout because the length of a label decides its size
   and where it sits. Visuals and motion come last because they should fit a screen that
   already works without them.
   On an app with several screens, take the main one through all nine first and get it
   approved. The rest then follow a settled pattern.
6. **Check it.** Run the checklist at the end, and look at the screen again. On Android,
   also check it in light and dark, at the largest font scale, and with a long app name in
   another language if the app is translated. Check a small phone (320dp wide), a large one
   (about 411dp), landscape, and a tablet (600dp and up) if the app runs on one. Run it once
   with animations turned off. Give the checklist score again, beside the one from before.

## Working rules

- **The look changes, the logic does not.** A fault in behaviour goes in the report.
- **Diagnose first.** Fix what the audit found and the user agreed to. Leave working parts alone.
- **One kind of change at a time.** One pass, one commit, so any pass can be undone by itself.
- **Never invent a number, a source or a result.** Sample data belongs in tests and previews.
  Where a picture made from it is shown to anyone, say that it is sample data.
- **Use known libraries by name** instead of writing your own, and check each licence. Credit
  every font, icon, image and model.
- **Take a reference's qualities, not its content.** If the user gives one, name what you are
  taking, like its contrast or its spacing. Never copy its branding, artwork or code.
- **Say what you could not check.** A rendered picture says nothing about smoothness, sound,
  vibration or battery. Those need a real phone.

## Direction

Before touching anything, write five short lines, derived from what the app does and who it
is for. Never from what is trending.

- **Product.** What it does and for whom, in one plain sentence.
- **Character.** Two or three concrete words, like `calm, exact, a little warm`. Clean,
  modern, sleek, minimal and premium are not allowed, because they describe every template.
- **World.** The place or material the product belongs to. This sets the tint of the
  neutrals, the accent and any imagery.
- **Moments.** One or two places where the screen gets rich color, material and detail,
  chosen from what the product already shows.
- **Signature.** One small detail only this product would have, used consistently. One, not
  five.

Two more lines are worth writing, one for motion and one because Android asks the question:

- **Effect.** One from [references/effects.md](references/effects.md) that suits this product, where it
  goes and why, or none and why not.
- **Dynamic color.** Decide, and say why. A product whose character lives in its own palette
  turns it off and ships a fixed scheme. A utility that should disappear into the user's
  phone turns it on and accepts that its colors change. Shipping
  `dynamicDarkColorScheme()` without deciding is how an app ends up with no identity.

If the app already has a real brand, keep it and build around it. A violet-to-blue gradient
and a sparkle are slop even inside a logo, so they do not count as brand unless the user
says they do.

## 1. Spacing

- **Everything sits on a 4dp grid.** Margins, paddings, gaps and fixed heights are multiples
  of 4. A 2dp nudge inside a small control is fine, and an odd value that exactly centers
  something stays.
- **Screen edges are 16dp** on a phone, 24dp on a tablet. Not the web's 24 to 32. A card's
  own padding is 16 or 20.
- **Same thing, same size.** All rows in a list share one height and one gap. All cards in a
  column share one padding. Use `Arrangement.spacedBy()` on the parent rather than a
  `Spacer` between each pair, so one value governs the rhythm and cannot drift.
- **Space shows grouping.** Space inside a group is smaller than space between groups, so a
  list reads as one block and sections read as separate ones. A section label sits closer to
  its own items than to the section above it, for example 24dp above and 8dp below.
- **List rows follow the Material spec**, not a value you picked: 56dp for one line, 72dp for
  two, 88dp for three. Set them with `heightIn(min = …)` so they still grow at large font
  scales instead of clipping.
- **Touch targets are at least 48dp**, however small the thing looks. An icon button is
  24dp of icon inside a 48dp box. This is an accessibility floor, not a preference, so it
  wins over any direction. In Compose, `Modifier.minimumInteractiveComponentSize()` or a
  `sizeIn(minWidth = 48.dp, minHeight = 48.dp)`.
- **Remove one-off values** that break the rhythm, like a lone 6dp or 10dp or 13dp among
  multiples of 4 or 8, and replace them with steps from the scale.
- **Count your distinct spacing values after the pass.** More than about six on one screen
  means no rhythm was chosen. This is the fastest objective check in the whole skill.

## 2. Color

- **Never ship a bare `darkColorScheme()` or `lightColorScheme()`.** With no arguments those
  return Material's stock baseline, the purple every unstyled Android app has. It is the
  single loudest sign that nobody chose anything. Pass a full scheme.
- **Use Material 3's roles rather than raw colors.** `surface` and
  `surfaceContainerLowest` through `surfaceContainerHighest` are the neutral ramp the
  original tells you to build, already there in five steps. Tint them toward the world,
  keeping saturation very low, so a surface never reads as a color on its own.
- **Three text roles.** `onSurface` for primary, `onSurfaceVariant` for secondary, and
  `onSurfaceVariant` at reduced alpha for muted. Not ten slightly different greys. Let the
  component take its color from the scheme instead of being told one.
- **One accent, used rarely.** `primary` marks the primary action, the selection, or the one
  number that matters. If almost everything on the screen is tinted, nothing is.
- **Keep the palette small.** One neutral ramp, one accent in a few shades, and semantic colors.
  Roughly 60% surface, 30% raised surface and text, 10% accent is a good starting balance.
- **No pure black or pure white surfaces.** Tint them slightly toward the world. A black theme
  offered on purpose for OLED screens is the exception.
- **Never show a state by color alone.** Pair it with a word, an icon or a shape, so it survives
  color blindness and a grey screen.
- **Borders are hairlines.** `outlineVariant` is already that. A 1dp line of
  `onSurface` at 6 to 10% alpha where no role fits.
- **Depth comes from surface steps, not shadows.** Material 3 on dark does this with tonal
  elevation, which tints a surface rather than casting a shadow. Prefer a
  `surfaceContainer` step over a `shadowElevation`.
- **Contrast is a floor.** Text on `primary` reaches 4.5:1 against it. Check the pair you
  actually ship, not the role name. On dark themes an off-white primary button with dark
  text often reads as more deliberate than a colored one, and leaves the accent for a
  smaller, more meaningful place.
- **Semantic colors only carry meaning**, green for a good change, red for an error, toned
  down to sit inside the palette. They are not decoration.
- **Remove** hue gradients on surfaces, gradient text, colored glows, colored shadows, and
  radial washes behind content. A gradient is allowed only as a small tone shift inside one
  neutral, never from one hue to another.
- **Define the scheme once**, in a `Theme.kt`, for light and dark, and read it everywhere
  through `MaterialTheme.colorScheme`. A `Color(0xFF…)` written inside a screen is a value
  that will not follow the theme and will be wrong in the other mode.
- **Match the other surfaces.** An app's notification, its overlay windows and its launcher
  icon are part of the same product. A settings screen on the stock palette next to an
  overlay with a hand-picked palette is two products.

## 3. Icons

- **Every emoji used as an icon or as decoration in a label becomes a line icon** from one
  set. Use the set the project has, otherwise Material Symbols
  (`androidx.compose.material.icons`, the outlined set).
- **One size everywhere: 24dp.** 20dp for dense rows, 18dp only inside small controls. Not
  the web's 16 to 18.
- **Icons take the color of their text role**, usually `onSurfaceVariant`. They never get
  their own colors.
- **The icon box is the same width in every row** and the gap to the label is fixed, 12 or
  16dp, so labels align down one column.
- **Every icon carries a `contentDescription`**, or `null` when a label beside it already
  says the same thing. A decorative icon with a description makes a screen reader say
  everything twice.
- **Drop icons that add nothing**, like one in every card title. A category that needs
  marking gets a small status dot, not an emoji.

## 4. Copy

- **Strings live in `strings.xml`**, not in the Kotlin. A hardcoded string cannot be
  translated and cannot be reviewed as copy.
- **Sentence case.** `Apps to limit`, not `APPS TO LIMIT` or `Apps To Limit`.
- **No exclamation marks** in interface text, and never `!!`.
- **No greeting titles** like `Welcome back! 👋`. The title names the context: the screen, or
  the period, like `October 2026`.
- **Short labels.** `Search`, not `Search anything…`.
- **A change says what it compares to**, like `+12% vs last month`.
- **No trailing periods** on titles, labels, buttons and captions. Only a paragraph of
  several sentences keeps them.
- **No hype words**: supercharge, seamless, unlock, magic, revolutionize, game-changing, and
  no `AI-powered` on everything.
- **Mock data looks real.** Plausible numbers and names, never `[X]` or `123,456`.
- **Plurals go through `plurals`**, not `"(s)"`. `1 day(s)` is a sign nobody read the copy.
- **Empty states say what to do**, not `No data`.
- Write the notification and the error text with the same care. They are read more often
  than the screen.

## 5. Type

- **Define a `Typography` and use its roles.** Material 3 gives fifteen, display through
  label, each in three sizes. Pick a handful and stay with them. A screen using three of the
  fifteen has no hierarchy; a screen inventing its own `fontSize` on every `Text` has no
  system.
- **Hierarchy comes from size and color, not weight.** Weights 400 and 500, 600 at most for
  rare emphasis. No 700 to 900 headings, no gradient text.
- **Try color and one weight step before a bigger size.** Secondary text in `onSurfaceVariant` is
  often all the hierarchy a row needs.
- **Text meant for reading is 16sp**, `bodyLarge`, with a line height near 1.5. On a tablet, cap
  its width so that a line stays under about 75 characters.
- **Font files go in `res/font/`** and into one `FontFamily` applied through the
  `Typography`, not named on individual `Text` calls.
- **Never hardcode `sp` sizes outside the `Typography`.** They stop following the type scale
  and are the thing that breaks at large font settings.
- **Text sizes in `sp`, everything else in `dp`.** An `sp` padding grows with the font
  setting and tears the layout apart; a `dp` text size ignores the user's accessibility
  choice entirely.
- **Numbers use tabular figures** and one format across the screen. In Compose,
  `TextStyle(fontFeatureSettings = "tnum")` on the style that shows figures. If one is
  `48,210`, the next is not `124,860.40`.
- **Figures in a column are right-aligned**, so their digits line up and can be compared.
- **No negative letter spacing on small text.** Readability at small sizes means bigger, a
  little bolder, or slightly looser. Tight tracking is for large display text only.
- **No italic for emphasis.** Use color or weight.
- **Check the largest font scale** before calling the pass done. Set the system font size to
  its maximum and look for clipping, two-line buttons and truncated labels.

## 6. Layout

- **Keep the sections and their order.** Inside a section, alignment and proportions may
  change when that makes the screen clearer.
- **Use a `Scaffold`** with a real top app bar rather than a `Text` at the top of a column.
  It gets the insets, the scroll behaviour and the title treatment right for free.
- **A long screen is a `LazyColumn`**, not a `Column` with `verticalScroll`. The scrolling
  one composes every child whether or not it is on screen.
- **Not everything is a card.** Ten identical cards in one scroll is a list wearing a
  costume. Group related settings under a quiet section header on the plain background, and
  keep cards for the one or two things that really are separate objects. This is the
  Android form of the original's "equal cards side by side read as a template".
- **Put the thing the user came for at the top.** On a settings screen, that is usually the
  current state, not the configuration. Everything set once sits below everything checked
  daily.
- **Handle insets.** `enableEdgeToEdge()` plus `Scaffold`'s padding, or content ends up
  under the status bar and the gesture bar.
- **Adapt by window size class**, not by a guessed dp breakpoint. Bottom navigation on
  compact, a navigation rail on medium, a drawer on expanded. There is no sidebar on a
  phone, so ignore the original's sidebar rules entirely.
- **One primary action per screen**, and at most one secondary beside it.

## 7. Details

- **Define a `Shapes`** and use its steps. Nested radius: an inner radius equals the outer
  minus the padding between them, never below 4dp. Controls 8 to 12dp, cards 12 to 16dp,
  sheets 16 to 28dp. Not everything is a pill.
- **Pick the control that matches the data.** A range is a `Slider`, not two buttons that
  add and subtract. An on-or-off is a `Switch`. One of several is a `RadioButton` group.
  Many of several is a `Checkbox` list. Stepper buttons for a 0-to-120 minute value is the
  clearest sign a control was never chosen.
- **A disabled control says why.** A greyed switch with no explanation reads as broken.
  Put the reason next to it.
- **Design every state**: default, pressed, focused, selected, disabled, loading and error, and
  hover where a mouse is likely. Never remove the focus indicator. People using a keyboard, a
  D-pad or Switch Access have nothing else to follow.
- **One radius for each kind of thing, and few borders.** If two surfaces already differ in tone,
  they do not need a line between them as well.
- **Press feedback stays.** Do not strip the ripple, and do not replace it with a scale
  bounce. A custom `indication` is fine; none at all is not.
- **Counts and meta become quiet text**, often mono and muted, not glowing pills.
- **The adaptive launcher icon respects its safe zone.** The foreground is 108dp with only
  the middle 66dp guaranteed visible, because the launcher masks and animates the rest.
  Artwork drawn to the full 108 gets its edges cut off on some launchers.
- **The signature detail from the direction appears where it belongs and nowhere else.**

## 8. Visuals

- **App screens almost never need generated images.** Their moments come from the product:
  figures set beautifully, a chart drawn with care, real content, a status that feels alive.
  Generate images only for empty states, onboarding and store listings, or when asked.
- **Decorative filler goes.** Glossy blobs, orbs, nebulas, floating cubes, glowing grids and
  stock robots say nothing about the product.
- **A physical thing the product deals with is usually better built in code** than
  generated, with real materials, a soft neutral gradient and a real number on it.
- **Images carry a `contentDescription`** or are explicitly decorative.
- **Vectors over bitmaps.** A `VectorDrawable` scales to every density from one file. A PNG
  needs five and is wrong on the sixth.
- **The blocking, locking or alert surface is a screen too.** If the app draws an overlay or
  a full-screen intent, it gets the same palette, type and spacing as everything else. It is
  often the screen the user sees most.

## 9. Motion

- **Remove motion that loops for no reason**: pulsing things that are not live, shimmer on
  headings, breathing glows, floating elements.
- **Remove bouncy springs and overshoot on simple UI.** One ease-out curve and a few
  durations across the screen. Short for feedback, a little longer for things that enter.
- **Keep motion that explains something.** A press is a small state change, a sheet rises
  from where it opens, a changed number tweens.
- **Animate opacity and transform**, never width, height, padding or large blurs. In
  Compose, `animateFloatAsState` and `AnimatedVisibility` over `animateContentSize` on a
  large subtree.
- **At most one entrance on load**, a short fade and rise for the main content with a small
  stagger. Not every card flying in from a different side.
- **At most one moving moment per screen**, the effect chosen in the direction, built as
  [references/effects.md](references/effects.md) says. Any other motion is feedback. A screen without
  one is fine.
- **Nothing jumps or stutters on the slowest phone you support.** Give a heavy effect a lighter
  version for older phones.
- **Respect the system setting.** When the user has turned animations off, honour it rather
  than animating anyway.

## Checklist

Run this after the passes, with the screen in front of you.

- [ ] `darkColorScheme()` and `lightColorScheme()` are both given a full scheme, not called bare
- [ ] No `Color(0xFF…)` inside a screen file; colors come from `MaterialTheme.colorScheme`
- [ ] The dynamic-color decision was made on purpose and written in the direction
- [ ] Six or fewer distinct spacing values on the screen, all multiples of 4
- [ ] Every tappable thing is at least 48dp
- [ ] No hardcoded `sp` outside the `Typography`; no `sp` used for spacing
- [ ] Every icon is one size from one set, in a text-role color, with a considered `contentDescription`
- [ ] No emoji in any label
- [ ] Every string is in `strings.xml`; plurals use `plurals`
- [ ] Sentence case, no trailing periods on labels and buttons, no exclamation marks
- [ ] Each control suits its data; no stepper buttons standing in for a slider
- [ ] Not everything is a card; the state the user came for is above the settings
- [ ] Radius follows the nested-radius rule and not everything is a pill
- [ ] Readable in light and dark, and at the largest font scale, without clipping
- [ ] No state is shown by color alone, and the focus indicator is still there
- [ ] At most one moving moment, with a still version when animations are off
- [ ] Every font, icon and image has a licence that allows it, and its credit
- [ ] The notification, any overlay and the launcher icon share the screen's palette and type
- [ ] Template check. Swap the product name for another product's. Would the screen still fit? If yes, push the direction harder.

## Do not

- Do not copy the original unslop's pixel values. 16px web padding is not 16dp Android
  padding, and a 16px web icon is not a 24dp Android icon.
- Do not break a 48dp target or a 4.5:1 contrast ratio for the sake of a direction.
- Do not claim you looked at the screen when you read the source. Say which it was.
- Do not add a hero image to an app screen because the original mentions heroes. That rule
  is for landing pages.
- Do not change behaviour during a design pass. If a pass needs a logic change, name it in
  the report and do it separately.

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
Android version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
