# Danfe Watch, before and after

[Danfe Watch](https://github.com/AnimeshDali/Danfe-Watch) covers the apps you choose when their time
runs out. It began as App Budget, a working app with no design.

| 0.1.0, before | 0.3.0, after the skill | 0.9.0, today |
|---|---|---|
| ![](../../plugins/unslop-apps/pictures/before-screen.png) | ![](pictures/skill-screen.png) | ![](../../plugins/unslop-apps/pictures/after-screen.png) |
| ![](../../plugins/unslop-apps/pictures/before-blocked.png) | ![](pictures/skill-blocked.png) | ![](../../plugins/unslop-apps/pictures/after-blocked.png) |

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

The skill gave the app a system to build on. The danphe, the slate and orange palette, the large
buttons, the side menu and the new name were added in later versions, up to 0.9.0.

## About the pictures

Each one is drawn from the app's own code at that version, with the same phone size and the same
sample settings: 30 minutes a day, 3 hours a week, all day long. They are not photographs of a phone.
To draw them again, run **Render Danfe Watch** from a fork's Actions tab. The test is in
[`render`](render).

Danfe Watch is by Animesh Dali, under the MIT license. Its serif figures are set in
[Instrument Serif](https://github.com/Instrument/instrument-serif), under the SIL Open Font License.
