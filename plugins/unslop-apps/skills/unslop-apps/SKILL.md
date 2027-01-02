---
name: unslop-apps
description: Makes an iPhone, iPad or Android app look designed instead of AI-generated. Finds a direction from the product itself, then fixes spacing, color, icons, copy, type, layout, details, visuals and motion in that order, in SwiftUI, UIKit, Jetpack Compose or Android Views. Use when the user says a mobile app or screen looks AI-generated, vibecoded, generic, like a template or like every other app, or asks to unslop, polish, restyle, clean up or redesign one. Also use for the usual tells, such as a stock purple or blue theme, gradient cards, everything in identical cards, emoji in labels, plus and minus buttons doing a slider's job, spacing that follows no scale, text that ignores the system font size, or tap targets that are too small. Covers games and illustrated apps, widgets, sound and store pages too. For websites, use a web design skill instead.
license: CC-BY-4.0
metadata:
  adapted-from: unslop by Damir Sokolovsky
  adapted-for: iOS, iPadOS and Android
---

# Unslop Apps

This is an adaptation for phone and tablet apps of **unslop**, created by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), who started the Unslopping series on X. It is licensed under
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), so keep this credit in any copy or
adaptation. The original works on websites. The direction, the nine passes and their order are his.
Animesh Dali adapted it for apps. What changed is every value and mechanism, because an app is not a
web page, plus the working rules and the effects library, which are new.

## Pick the platform first

Look at the project, then read the files for its platform. Every pass below has platform rules there,
and **where the two disagree, the platform file wins**.

| The project has | Platform | Read |
|---|---|---|
| `.xcodeproj`, `Package.swift`, `.swift` files | iPhone and iPad | [apple/passes.md](references/apple/passes.md), then [signs](references/apple/signs.md), [tokens](references/apple/tokens.md) and [seeing](references/apple/seeing.md) |
| `build.gradle`, `AndroidManifest.xml`, `.kt` files | Android | [android/passes.md](references/android/passes.md), then [signs](references/android/signs.md), [tokens](references/android/tokens.md) and [seeing](references/android/seeing.md) |

- **An app on both platforms** shares one direction: the same character, palette, signature and
  words. The controls, navigation, icons and text sizes stay native to each. An iPhone screen with
  Android's buttons looks as generated as one with none.
- **Flutter, React Native and Compose Multiplatform** follow the values and platform habits of the
  phone they run on. The API names in these files will not match, so use the framework's own.
- **Godot, Unity and other game engines** do the same for their menus and buttons. Sizes, contrast and
  touch count there too, and the scene itself has its own file below.
- **Mac, Watch, TV and headset apps are not covered.** Say so if asked, rather than stretching these
  numbers to fit.

## Read more when the app has it

| The app has | Read |
|---|---|
| A game world, an illustration, a 3D object, a place to walk through | [scenes.md](references/scenes.md) |
| Anything that moves, beyond feedback | [effects.md](references/effects.md) |
| Music, voices, places or clicks that can be heard | [sound.md](references/sound.md) |
| A widget, a floating window or a Live Activity | [widgets.md](references/widgets.md) |
| Store pictures, an icon or a trailer to make | [store.md](references/store.md) |

## Run it

1. **See the screen.** Follow the platform's `seeing.md` and get an actual image if you can.
   Reasoning from source alone is the last resort. When you do it, say so in the report rather than
   implying you looked.
2. **Audit.** Go through the platform's `signs.md`, and the signs in each file you picked from the table
   above. List every sign you find, one line each, with the file and the line it lives on. Then run the
   checklist at the end of this file and the one in `passes.md`, and write down how many lines pass. That
   is the score before.
3. **Decide how much to change.**
   - **Heavy slop**, many signs across color, type, icons and copy. Run the full process.
   - **Light slop**, a screen that is mostly designed with a few signs left. Fix only what the audit
     found, and keep the palette, type and layout. Bigger ideas go in the report as suggestions.
   - **No slop.** Say so plainly, suggest two or three refinements with exact values, and stop. Never
     change a good screen to make it different.
4. **Set the direction and stop.** Write the direction lines below, show the audit and the direction,
   and wait. Changing the direction later means redoing every pass. Skip the wait only when the user
   has said to just get on with it. Where one decision shapes everything after it, like the palette
   or the navigation, show two or three options with what each costs, unless the user asked you to
   choose.
5. **Fix in nine passes, in order.** Finish a pass across the whole screen before starting the next.
   Spacing comes first because everything reads differently once the rhythm is right. Copy comes
   before type and layout because the length of a label decides its size and where it sits. Visuals
   and motion come last because they should fit a screen that already works without them. On an app
   with several screens, take the main one through all nine first and get it approved.
6. **Check it.** Look at the screen again and run both checklists. Check light and dark, the largest
   system text size, a small phone, a large one, landscape, and a tablet if the app runs on one. Run
   it once with animations turned off. Give the score again, beside the one from before.

## Working rules

- **The look changes, the logic does not.** A fault in behaviour goes in the report.
- **Diagnose first.** Fix what the audit found and the user agreed to. Leave working parts alone.
- **One kind of change at a time.** One pass, one commit, so any pass can be undone by itself.
- **Never invent a number, a source or a result.** Sample data belongs in tests and previews. Where a
  picture made from it is shown to anyone, say that it is sample data.
- **Use known libraries by name** instead of writing your own, and check each licence. Credit every
  font, icon, image and model.
- **Take a reference's qualities, not its content.** If the user gives one, name what you are taking,
  like its contrast or its spacing. Never copy its branding, artwork or code.
- **A design that was turned down gets new options**, drawn and side by side, not another round of polish
  on the same one. Keep the earlier ones, because people go back to them.
- **Ask for a photo of anything real** before drawing it: a building, a dish, a dress, an instrument.
  Memory gives the average of every country. Somebody from the place has the last word.
- **The user's feedback covers more than the spot it points at.** Look for the same fault on every other
  screen, and name what you find.
- **Say what you could not check.** A rendered picture says nothing about smoothness, sound,
  vibration or battery. Those need a real phone.

## Direction

Before touching anything, write these lines, derived from what the app does and who it is for. Never
from what is trending.

- **Product.** What it does and for whom, in one plain sentence.
- **Character.** Two or three concrete words, like `calm, exact, a little warm`. Clean, modern, sleek,
  minimal and premium are not allowed, because they describe every template.
- **World.** The place or material the product belongs to. This sets the tint of the neutrals, the
  accent and any imagery.
- **Moments.** One or two places where the screen gets rich color, material and detail, chosen from
  what the product already shows.
- **Signature.** One small detail only this product would have, used consistently. One, not five.
- **Effect.** One from [references/effects.md](references/effects.md) that suits this product, where it
  goes and why, or none and why not.
- **System look.** How far the app follows the phone's own look and where it leaves it, and why. The
  platform file says what is at stake.

If the app already has a real brand, keep it and build around it. A violet-to-blue gradient and a
sparkle are slop even inside a logo, so they do not count as brand unless the user says they do.

## 1. Spacing

- **Everything sits on a grid of 4.** Margins, paddings, gaps and fixed heights are multiples of 4. An
  odd value that exactly centers something stays.
- **Same thing, same size.** All rows in a list share one height and one gap. All cards in a column
  share one padding. Set the gap once on the parent, not between each pair.
- **Space shows grouping.** Space inside a group is smaller than space between groups. A section label
  sits closer to its own items than to the section above it, for example 24 above and 8 below.
- **Remove one-off values** that break the rhythm, like a lone 6, 10 or 13.
- **Count the distinct values after the pass.** More than about six on one screen means no rhythm was
  chosen. This is the fastest objective check in the whole skill.
- **Tap targets have a floor**, given in the platform file. It wins over any direction.

## 2. Color

- **Never ship the untouched stock theme** by accident. It is the loudest sign that nobody chose
  anything.
- **Use named roles, defined once, for light and dark.** A literal color inside a screen will not
  follow the theme and will be wrong in one of the two.
- **One accent, used rarely.** It marks the main action, the selection, or the one number that
  matters. If almost everything is tinted, nothing is.
- **Keep the palette small.** One neutral ramp, one accent in a few shades, and semantic colors.
  Roughly 60% surface, 30% raised surface and text, 10% accent is a good starting balance.
- **Tint custom surfaces toward the world**, very slightly, rather than using pure black or white.
- **Never show a state by color alone.** Pair it with a word, an icon or a shape.
- **Contrast is a floor.** Small text reaches 4.5:1 against the surface it actually sits on. Measure
  the pair you ship.
- **Semantic colors only carry meaning**, toned down to sit inside the palette.
- **Remove** hue gradients on surfaces, gradient text, colored glows, colored shadows and radial washes
  behind content. A small tone shift inside one color is allowed.
- **Match the other surfaces.** The notification, widget, overlay and app icon are part of the same
  product.

## 3. Icons

- **Every emoji used as an icon or as decoration becomes a real icon** from one set. The platform's own
  set is the default.
- **One size in one kind of place**, in the color of its text role, never its own color.
- **The icon box is the same width in every row**, with a fixed gap, so labels align down one column.
- **An icon-only control has a spoken label.** A decorative icon is hidden from the screen reader, or
  it says everything twice.
- **Drop icons that add nothing**, like one in every card title. No sparkle for anything to do with AI.

## 4. Copy

- **No exclamation marks**, and no greeting titles like `Welcome back! 👋`. The title names the screen
  or the period.
- **Sentence case**, unless the platform's habit for that element is different. Never all capitals.
- **Short labels.** `Search`, not `Search anything…`. A button says what it does.
- **Take out words the design already says**, like `Tap to start` under the only thing there is to tap.
  Keep the spoken label.
- **No trailing periods** on titles, labels, buttons and captions.
- **No hype words**: supercharge, seamless, unlock, magic, revolutionize, and no `AI-powered` on
  everything.
- **A change says what it compares to**, like `+12% vs last month`.
- **Real plurals**, never `1 day(s)`, and every string where a translator can reach it.
- **Empty states say what to do**, not `No data`.
- **Notifications and errors get the same care.** They are read more often than the screen.

## 5. Type

- **Use the platform's text styles.** Pick a handful and stay with them. They follow the text size the
  user chose, and a hardcoded size does not.
- **Try color and one weight step before a bigger size.** No 700 to 900 headings by default, and no
  thin weights on small text.
- **A display face is for a few large words or figures.** Everything else stays in one readable face.
- **Figures that change or sit in columns are tabular**, right-aligned in a column, and in one format.
- **No negative letter spacing on small text, and no italic for emphasis.**
- **Check the largest text size** before calling the pass done. Look for clipping, truncation and
  buttons that wrap badly.

## 6. Layout

- **Keep the sections and their order**, unless the audit found the order itself at fault.
- **Put what the user came for at the top.** Anything set once sits below everything checked daily.
- **Not everything is a card.** Group related rows under a quiet label on the plain background, and
  keep cards for the one or two things that really are separate objects.
- **One primary action per screen**, and at most one secondary beside it.
- **What two screens share stays in the same spot on both**, such as a title or a main button.
- **Use the platform's own structure** for navigation, lists, sheets and safe areas. It brings
  behaviour that a hand-built copy will miss.
- **Adapt by the platform's size classes**, not by a guessed width.

## 7. Details

- **Pick the control that matches the data.** A range is a slider, an on-or-off is a switch, a time is
  a time picker. Buttons that add and subtract are almost never the answer for a wide range.
- **Design every state**: default, pressed, focused, selected, disabled, loading and error, and hover
  where a pointer is likely. Never remove the focus indicator.
- **A disabled control says why**, right beside it.
- **Keep press feedback.** Never strip it, and never replace it with a bounce. It ends when the finger
  lifts.
- **No action works by gesture only.** What a pinch makes bigger, a button makes bigger too.
- **One radius for each kind of thing, and few borders.** An inner radius equals the outer one minus
  the padding between them. Two surfaces that already differ in tone need no line between them.
- **Counts and meta are quiet text**, not glowing pills.
- **The signature appears where it belongs and nowhere else.**

## 8. Visuals

- **App screens almost never need generated images.** Their moments come from the product: figures set
  beautifully, a chart drawn with care, a status that feels alive.
- **Decorative filler goes.** Glossy blobs, orbs, nebulas, floating cubes and stock robots say nothing
  about the product.
- **A physical thing the product deals with is usually better built in code** than generated.
- **Vectors over bitmaps** for anything flat.
- **The blocking, locking or alert surface is a screen too.** It is often the one the user sees most.

## 9. Motion

- **At most one moving moment per screen**, the effect chosen in the direction. Any other motion is
  feedback. A screen without one is fine.
- **Remove motion that loops for no reason**: pulsing things that are not live, shimmer on headings,
  breathing glows, floating elements.
- **Keep motion that explains something.** A press is a small state change, a sheet rises from where it
  opens, a changed number counts.
- **Short for feedback, a little longer for things that enter.** At most one entrance on load. Nobody
  waits for an animation before they can act.
- **Nothing jumps or stutters on the slowest phone you support.** Give a heavy effect a lighter version.
- **Look at it as a sheet of frames**, not as one picture. `effects.md` says how.
- **Respect the system's reduced-motion setting**, and check that your own code really does.

## Checklist

Run this with the screen in front of you, together with the one in the platform's `passes.md`.

- [ ] The palette was chosen, is defined once for light and dark, and no screen holds a literal color
- [ ] The accent marks one or two things
- [ ] Six or fewer distinct spacing values, all multiples of 4
- [ ] Every small text and surface pair reaches 4.5:1, measured
- [ ] No state is shown by color alone, and the focus indicator is still there
- [ ] No emoji in any label, and every icon comes from one set
- [ ] No trailing periods on labels, no exclamation marks, real plurals
- [ ] Every text size follows the system setting, and nothing clips at the largest one
- [ ] Figures that change or line up are tabular
- [ ] What the user came for is at the top, and not everything is a card
- [ ] One primary action
- [ ] Nothing stays highlighted after a touch, and no action works by gesture only
- [ ] Each control suits its data, and a disabled one says why
- [ ] At most one moving moment, with a still version when motion is reduced
- [ ] Notifications, widgets, overlays and the icon share the palette and type
- [ ] Every font, icon and image has a licence that allows it, and its credit
- [ ] Template check. Swap the product name for another product's. Would the screen still fit? If yes,
      push the direction harder

## Do not

- Do not carry web values over. An app's margins, icons and text sizes come from its platform.
- Do not put one platform's controls on the other.
- Do not break a tap target or a contrast floor for the sake of a direction.
- Do not claim you looked at the screen when you read the source. Say which it was.
- Do not say a sound is good. You measured it, and somebody else has to listen.
- Do not add a hero image to an app screen. That idea is for landing pages.
- Do not change behaviour during a design pass. If a pass needs a logic change, name it in the report
  and do it separately.

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
