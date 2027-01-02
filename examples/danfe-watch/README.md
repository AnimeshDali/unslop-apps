# Danfe Watch, before and after

[Danfe Watch](https://github.com/AnimeshDali/Danfe-Watch) covers the apps you choose when their time
runs out. It began as App Budget, a working app with no design. Getting from the first picture to the last
took nine releases. Version 2 of the skill has their design steps in one run. It adds no features, so the side menu
and the record of saved time would still be yours to ask for.

| 0.1.0 | 0.3.0 | 0.6.0 | 0.7.0 | 0.9.0 |
|---|---|---|---|---|
| ![Grey cards on stock purple](../../plugins/unslop-apps/pictures/before-screen.png) | ![One palette, a large serif figure and sliders](pictures/skill-screen.png) | ![A rooster standing on the card](pictures/creature-screen.png) | ![Large buttons that look like blocks](pictures/touch-screen.png) | ![The danphe, and the app's new name](../../plugins/unslop-apps/pictures/after-screen.png) |
| It works, and nobody chose anything | The skill, version 1: palette, type, layout, sliders | One living thing, and its mood is the state of the app | Buttons that can be seen, heard and felt | The bird from home, a menu, and its own name |
| | Now stages 1, 3 and 4 | Now stage 5 | Now stage 6 | Now stages 2 and 7 |

The theme came last here, and that was the slow way. It was a mix. The danphe was Animesh's idea, and a
bird that watches you, because that is what the app does, was Claude's. By then a ring of dots and a whole rooster
had been drawn and given up. So the skill now asks for the theme first.

The screen that covers an app went the same way.

| 0.1.0 | 0.3.0 | 0.9.0 |
|---|---|---|
| ![](../../plugins/unslop-apps/pictures/before-blocked.png) | ![](pictures/skill-blocked.png) | ![](../../plugins/unslop-apps/pictures/after-blocked.png) |

[The same first version with another theme](../canal-lock) shows that the bird belongs to this app and not to the
skill.

## What the audit found in 0.1.0

[The whole first page](pictures/before-page.png) shows most of it.

| Sign | In the first version |
|---|---|
| Stock theme | A bare `darkColorScheme()`, so Material's default purple |
| Everything a card | 9 identical cards in one scroll |
| No main action | 14 outlined buttons on the page |
| Wrong control | `−5` and `+5` buttons for a range of minutes |
| No spacing scale | 7 spacing values, with 6 and 10 among them |
| No icons | None on the page |
| Copy | Every string in the Kotlin, and `2 day(s)` |
| Two products | The blocking screen had its own colors, and the main screen ignored them |

## What the skill changed in 0.3.0

- **One moment.** The time left today, in a large serif figure beside an arc. It sits at the top, on
  the page's only card.
- **One palette**, in light and dark, shared by the page and the blocking screen.
- **Sliders** where there were buttons for adding and subtracting minutes.
- **Quiet section labels** on the plain background where there were cards.
- **Strings** moved to `strings.xml`, with real plurals.

## What came after

| Release | What was added |
|---|---|
| 0.4.0 and 0.5.0 | A ring of dots, later dropped. Sliders that snap, with "no limit" at the end. A question before locking |
| 0.6.0 | A rooster on its own stage, whose mood comes from the time left, on the blocking screen too |
| 0.7.0 | Ink buttons with a knock, a tick and a vibration |
| 0.8.0 | A side menu, the danphe, and the new name |
| 0.9.0 | The time you saved, asked for, drawn as a graph and kept |

## About the pictures

Each one is drawn from the app's own code at that version, with the same phone size and the same
sample settings: 30 minutes a day, 3 hours a week, all day long. They are not photographs of a phone.
To draw them again, run **Render Danfe Watch** from a fork's Actions tab. The test is in
[`render`](render).

Danfe Watch is by Animesh Dali, under the MIT license. Its serif figures are set in
[Instrument Serif](https://github.com/Instrument/instrument-serif), under the SIL Open Font License.
