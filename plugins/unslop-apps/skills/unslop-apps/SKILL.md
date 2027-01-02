---
name: unslop-apps
description: Gives an iPhone, iPad or Android app a look of its own in one run. Takes a plain or AI-generated app, asks for or suggests a theme that only this app could have, then carries it through palette, type, layout, controls, a living illustration of the app's state, touch, sound, icon and every other screen, in SwiftUI, UIKit, Jetpack Compose or Android Views. Use when the user wants an app redesigned, restyled, themed, polished, given character or made to stand out, or says it looks AI-generated, vibecoded, generic or like a template. Also use to audit or touch up one screen, and for the usual tells, such as a stock purple theme, everything in identical cards, emoji in labels, buttons doing a slider's job, spacing that follows no scale, or text that ignores the system font size. Covers games, widgets, sound and store pages too. For websites, use a web design skill instead.
license: CC-BY-4.0
metadata:
  adapted-from: unslop by Damir Sokolovsky
  adapted-for: iOS, iPadOS and Android
---

# Unslop Apps

This skill takes an app that works and has no look, and gives it one of its own. It finds out what the app is
really about, settles on a theme with the user, and then makes everything out of that one idea. The app keeps
doing exactly what it did.

It is an adaptation for phone and tablet apps of **unslop**, created by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), who started the Unslopping series on X. It is licensed under
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), so keep this credit in any copy or adaptation. The
original works on websites. The direction, the nine passes and their order are his. Animesh Dali adapted it for
apps, and added the full run, the themes, the art styles, the living thing and the starter files.

## Choose how to work

| The user says | The app | Do |
|---|---|---|
| "Redesign this", "give it a theme", "make it look designed", or very little | Plain, generated or stock. Many signs of slop | **A full run**, all eight stages |
| "Polish", "fix this screen", "make it match", "it's a bit off" | Already has a look, with a few things wrong | **A touch-up** of what is wrong |
| "Check it", "what's wrong with it?" | Any | **An audit**, and no changes |

When in doubt about a plain app, do the full run. Cleaning a plain app up gives a clean plain app, which is not
what people mean by designed.

## Pick the platform

| The project has | Platform | Read |
|---|---|---|
| `.xcodeproj`, `Package.swift`, `.swift` files | iPhone and iPad | [apple/seeing.md](references/apple/seeing.md), [signs](references/apple/signs.md), [passes](references/apple/passes.md), [tokens](references/apple/tokens.md) |
| `build.gradle`, `AndroidManifest.xml`, `.kt` files | Android | [android/seeing.md](references/android/seeing.md), [signs](references/android/signs.md), [passes](references/android/passes.md), [tokens](references/android/tokens.md) |

- **Where a guide says "the direction"**, it means the theme and the rest of `DESIGN.md` in a full run, and the few
  lines you wrote in a touch-up.
- **An app on both platforms** shares one theme, medium, palette and set of words. Navigation, icons, pickers and
  text sizes stay native to each.
- **Flutter, React Native and Compose Multiplatform** follow the values and habits of the phone they run on. Use
  the framework's own names for what these files call by Android's or Apple's.
- **Game engines** do the same for their menus and buttons. The world itself has [scenes.md](references/scenes.md).
- **Mac, Watch, TV and headset apps are not covered.** Say so if asked.

## The full run

One prompt, one question, and then all the way through. The user answers the theme in stage 2. After that, don't
stop to ask whether to go on. Make the choice, write it in `DESIGN.md`, and let them change it at the end.

Every stage ends the same way: the app builds and its tests pass, you have looked at a new picture of it, and
the stage has its own commit on a branch made for this run. Where there is no git, offer to start it, and
otherwise keep the old files. Never push or publish.

If the run is too long for one session, `DESIGN.md` says which stages are done. Start at the next one.

### 1. See it and audit it

Read `seeing.md` for the platform and get real pictures of every screen, in every state the code can be in.
Keep them as the "before". Then go through `signs.md`, list each sign with its file and line, run the
[checklist](#checklist), and write down how many lines pass. That is the score before.

Find out now whether you can build the app and draw its screens here. If you cannot, `seeing.md` has ways around
it. A run that nobody can look at is a guess, so say so before you start one.

Write down what must stay: what the app stores, counts, decides, asks permission for and shows, and its id.

*Done when* you have the pictures, the signs, the score, and the list of states.

### 2. Agree on a theme

Read [theme.md](references/theme.md) and [styles.md](references/styles.md). Show the audit in a few lines, ask for
something from the user's own life, and offer three themes you worked out from what the app does. Mix their
answer with a mechanism of your own. This is the only question of the run, so put everything else you need a yes
for in the same message, such as a library for drawing the screens in tests, or a font.

Copy [`DESIGN.md`](assets/DESIGN.md) into the project and fill it in: the theme, the states, the medium, the
palette in light and dark, the type and the sounds.

*Done when* the theme passes its tests and could not be moved to another app.

### 3. Lay the foundation

Put the palette, the type, the shapes and the spacing steps into the platform's own theme, in light and dark,
and the strings where a translator can reach them. Do passes 1 to 5 of [passes.md](references/passes.md). Write a
test for the contrast of every pair of text and surface.

*Done when* no screen holds a literal color, size or string, and the app already looks calm and whole.

### 4. Arrange it, and make the controls

Passes 6 and 7, with [making.md](references/making.md). What the user came for goes to the top, then the one main
action, then what is set once. Give every value the control that suits it, and draw the main button and the
slider in the medium.

*Done when* the page works without any picture on it, on a small phone and at the largest text size.

### 5. Bring one thing to life

Read [living.md](references/living.md). Draw the theme's one thing in every state the app can be in, on its own
stage, from the app's own data. If the theme is only a material, do pass 8 and go on.

*Done when* somebody can tell the states apart without reading, and the still versions are as good.

### 6. Make it answer

Pass 9, with [making.md](references/making.md) and the starter files: presses that can be seen, heard and felt, sounds
of the theme's material with a switch to turn them off, one entrance, and a still version for people who have
turned animations off.

*Done when* every control answers a finger at once, and nothing moves without a reason.

### 7. Carry it everywhere

Go through every other place the user meets the app, and give it the same paper, type and words.

- The screen that blocks, warns or finishes. It is often the one they see most, so the thing is at its strongest
  there
- Settings, pickers, questions, empty pages, errors, the first run
- Notifications and their icon, the widget ([widgets.md](references/widgets.md)), the launch screen
- The app icon, made from one part of the theme
- The store pictures, if the user wants them ([store.md](references/store.md))

*Done when* there is no screen left that could belong to the old app.

### 8. Check it and show it

Look at every screen and state again: light and dark, the largest text, a small phone, a large one, on its side, a
tablet if it runs on one, and with animations off. Run the checklist. Anything that fails gets fixed now.

Then hand it over in this order.

1. Before and after, side by side, in pictures.
2. The theme in one sentence, and what each state shows.
3. The score before and after.
4. What was not checked: smoothness, sound, vibration and battery need a real phone and a person.
5. Faults in behaviour that you found and left alone, and ideas for later, a better name among them.
6. Two or three words they can use to change it, from the table below.

## Changing it afterwards

People say a word, not a value. Turn it into one or two changes, and leave the rest.

| They say | Change |
|---|---|
| Quieter, calmer | Fewer inks on the page, less idle movement, lower sounds. The theme stays |
| Bolder, more | The living thing larger, its range of movement wider, more contrast between the inks |
| Denser, roomier | One step down or up the spacing scale, everywhere at once |
| Warmer, older, more playful | The inks, the corner or the edge, which are all in `DESIGN.md` |
| I don't like it | Two or three new themes, drawn side by side. Don't polish one that was turned down. Keep the old ones, because people go back to them |

## The touch-up

1. **See and audit**, as in stage 1.
2. **Write the direction** in a few lines: what the app is for, its character in two or three concrete words, the
   world it belongs to, one or two moments that get rich detail, one signature detail, and at most one effect
   from [effects.md](references/effects.md). `Clean`, `modern`, `sleek`, `minimal` and `premium` are not
   characters, because they describe every template.
3. **Show both and wait**, unless the user has said to get on with it.
4. **Fix only what the audit found**, in the order of [passes.md](references/passes.md). Keep the palette, the type
   and the layout that are there.
5. **Check it** as in stage 8, and give both scores.

If nothing is wrong, say so, suggest two or three refinements with exact values, and stop. A real brand stays. A
violet-to-blue gradient and a sparkle are slop even inside a logo, so they are not a brand unless the user says so.

## What a run may change

| It may | It may not |
|---|---|
| Change how anything looks, moves and sounds | Change what the app decides, counts, stores or sends |
| Swap a control for one that sets the same value better | Add, remove or rename a setting that is stored |
| Move things, group them, and reword them | Drop a warning, a limit, a permission or an explanation |
| Add a switch for sounds, and a question before something final | Add a feature. Suggest it at the end |
| Draw a new icon | Change the app's name, its id or its version |

- **Guards, checks and tests stay**, even when the code would be shorter without them.
- **A fault in behaviour goes in the report**, and is fixed separately if the user says so.

## Working rules

- **One kind of change at a time.** Look and logic never share a commit.
- **Diagnose first, and leave working parts alone.** A note about one thing is not permission to change three.
- **The user's feedback covers more than the spot it points at.** Look for the same fault on every other screen.
- **Never invent a number, a source or a result.** Sample data belongs in tests and previews, and is called that
  wherever somebody can see it. A figure about health, money or science needs its source.
- **Use known libraries by name** instead of writing your own, and ask before adding one. Check the licence of
  every font, icon, image, sound and model, and write it in `DESIGN.md`.
- **Take a reference's qualities, not its content.** Its contrast or its spacing, never its artwork or code.
- **Ask for a photo of anything real** before drawing it, and let somebody from the place have the last word.
- **Say what each drawing is for in its code.** At the top of the file, what goes in and what comes out. Then the
  steps, in plain words, so that the user can change it without you.
- **Say how you looked.** A picture you drew from the code, a simulator and a phone are three different things.

## Read more when the app has it

| The app has | Read |
|---|---|
| A game world, a 3D object, a place to walk through | [scenes.md](references/scenes.md) |
| Movement beyond feedback and the living thing | [effects.md](references/effects.md) |
| Music, voices, or places that can be heard | [sound.md](references/sound.md) |
| A widget, a floating window or a Live Activity | [widgets.md](references/widgets.md) |
| Store pictures, an icon or a trailer to make | [store.md](references/store.md) |

## Checklist

Run this with the pictures in front of you, together with the one in the platform's `passes.md`.

**Its own look**

- [ ] The theme comes from what the app does, and swapping the app's name for another would make it look wrong
- [ ] One medium: the drawing, the buttons, the slider and the icon could have come from the same hand
- [ ] Each state can be told from the others without reading and without color
- [ ] It does not look like an example from this skill, or like the last app you made
- [ ] Notifications, widgets, overlays, questions and the icon belong to it too

**Works for everybody**

- [ ] The palette is defined once for light and dark, and no screen holds a literal color
- [ ] Every small text and surface pair reaches 4.5:1, measured
- [ ] No state is shown by color alone, and the focus can be seen
- [ ] Every text size follows the system setting, and nothing clips at the largest one
- [ ] Nothing stays highlighted after a touch, and no action works by gesture only
- [ ] What the picture shows is also in words
- [ ] At most one moving moment, with a still version when motion is reduced
- [ ] Sounds are silent when the phone is, and can be switched off

**In order**

- [ ] What the user came for is at the top, with one primary action
- [ ] Six or fewer distinct spacing values, all multiples of 4
- [ ] The accent marks one or two things, and not everything is a card
- [ ] No emoji in any label, and every icon comes from one set
- [ ] No trailing periods on labels, no exclamation marks, real plurals
- [ ] Figures that change or line up are tabular
- [ ] Each control suits its data, and a disabled one says why
- [ ] Every font, icon, image and sound has a licence that allows it, and its credit
- [ ] The app's tests still pass, and it stores and decides what it did before

## Do not

- Do not give an app the danphe, the canal lock or anything else from this skill's pictures. They show what a run
  can reach, and they belong to those apps.
- Do not copy a living artist, a studio or another app.
- Do not carry web values over. An app's margins, icons and text sizes come from its platform.
- Do not put one platform's controls on the other.
- Do not break a tap target or a contrast floor for the sake of a theme.
- Do not claim you looked at the screen when you read the source, or that a sound is good when you measured it.

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
