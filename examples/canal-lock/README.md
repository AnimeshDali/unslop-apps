# The same app, another theme

Danfe Watch began as a plain app called App Budget. This is that same plain version, taken through the
skill's eight stages again with a different theme, to see whether it comes out as something else. It does.

| 0.1.0, before | After a full run |
|---|---|
| ![Grey cards stacked on Material's stock purple theme](../../plugins/unslop-apps/pictures/before-screen.png) | ![A canal lock cut like a linoprint above the words 18 min left today and a red button](pictures/screen.png) |
| ![The first blocking screen: plain text and a grey button](../../plugins/unslop-apps/pictures/before-blocked.png) | ![The lock drained to the bottom, with the words Instagram is out of time](pictures/blocked.png) |

**Your time is the water in a canal lock.** It drains while you use the apps you limited, and the boat goes down
with it. At zero the lamps go out and the gates stay shut.

## What it shows

Nobody has to read anything to know where they stand.

| All of it left | Some used | Nothing left |
|---|---|---|
| ![A full lock with the boat at the top](pictures/state-full.png) | ![The water a third of the way down](pictures/state-part.png) | ![An empty lock, the boat at the bottom with dark windows](pictures/state-empty.png) |
| **Before the hours begin** | **Switched off** | **Settings locked** |
| ![A full lock, the boat's windows dark](pictures/state-waiting.png) | ![Open gates and no boat](pictures/state-off.png) | ![A chain and a padlock on the gate's beam](pictures/state-locked.png) |

The night version is a second printing with its own inks, and the question before locking is made of the same
paper.

| By night | The question |
|---|---|
| ![The same page printed on dark green](pictures/screen-night.png) | ![Lock for how long, with four green buttons](pictures/question.png) |

## What changed, and what did not

- [**DESIGN.md**](DESIGN.md) is the record of the run: the theme, the states, the medium, the inks and the stages.
- **The app decides exactly what it did.** The files that count, block and guard the settings are not in
  [`app`](app), because none of them was touched. All 47 of the tests it came with still pass.
- **The skill's starter files** are used for the press, the movement and the sounds.

## How honest this is

- Claude made it by following the guides, in the same session that wrote them. Nobody has yet shown that one
  prompt in a fresh session reaches the same level.
- Claude chose the theme, because this was a test. In your app it asks you.
- The pictures are drawn from the app's own code with sample settings: 30 minutes a day, 3 hours a week. Nobody has
  used it on a phone, or listened to it.

To build it yourself, run **Build the canal lock** from a fork's Actions tab. It lays [`app`](app) over
Danfe Watch 0.1.0, runs the tests, draws the pictures and builds the app.

**Please don't use this theme for your own app.** It is here to show that a run ends somewhere new. Ask for your
own.

The app underneath is Danfe Watch by Animesh Dali, under the
[MIT license](https://github.com/AnimeshDali/Danfe-Watch/blob/v0.1.0/LICENSE). What is in this folder is under
CC BY 4.0, like the rest of the repository.
