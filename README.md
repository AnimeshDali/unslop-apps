# Unslop Apps

**One prompt takes an app that works but looks generated, and gives it a look of its own.**

It works out what your app is really about, asks you for one thing you love, and turns the two into a theme that no
other app could have. Then it carries that theme all the way through: palette, type, layout, controls, one living
picture of what the app is doing, touch, sound, the icon and every other screen.

For iPhone, iPad and Android, in SwiftUI, UIKit, Jetpack Compose and Android Views. It runs inside
[Claude Code](https://code.claude.com), [Codex](https://developers.openai.com/codex) and
[Google Antigravity](https://antigravity.google).

**Built by Animesh Dali**, from [unslop](https://github.com/heydamir/unslop) for websites by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)).

**[Install](#install)** · **[The prompt](#use-it)** · **[What one run does](#what-one-run-does)** · **[Examples](examples)**

## From this to this: Danfe Watch

[Danfe Watch](https://github.com/AnimeshDali/Danfe-Watch) puts a daily and a weekly time limit on the apps you choose.

| Before, 0.1.0 | After, 0.9.0 |
|---|---|
| ![The first version: grey cards stacked on Material's stock purple theme](plugins/unslop-apps/pictures/before-screen.png) | ![Danfe Watch today: a danphe on a post above the time left, and a large Lock button](plugins/unslop-apps/pictures/after-screen.png) |
| ![The first blocking screen: plain text and a grey button](plugins/unslop-apps/pictures/before-blocked.png) | ![The blocking screen today: the danphe staring, above the same message](plugins/unslop-apps/pictures/after-blocked.png) |

That took nine releases. The skill now has their design steps in one run.

| 1. It works | 2. A palette, type and order | 3. One living thing | 4. Buttons worth pressing | 5. Its own theme |
|---|---|---|---|---|
| ![Grey cards on stock purple](plugins/unslop-apps/pictures/before-screen.png) | ![One palette, a large serif figure and sliders](examples/danfe-watch/pictures/skill-screen.png) | ![A rooster standing on the card](examples/danfe-watch/pictures/creature-screen.png) | ![Large buttons that look like blocks](examples/danfe-watch/pictures/touch-screen.png) | ![The danphe, and the app's new name](plugins/unslop-apps/pictures/after-screen.png) |

The bird was a mix. The danphe was Animesh's idea, and a bird that watches you was Claude's.
[See what each step changed](examples/danfe-watch).

## Yours will not look like that one

The bird belongs to Danfe Watch. Here is the same plain first version, taken through the skill's stages again with
another theme: your time is the water in a canal lock, printed like a linocut.

| The page | Out of time | By night |
|---|---|---|
| ![A canal lock cut like a linoprint above the words 18 min left today and a red button](examples/canal-lock/pictures/screen.png) | ![The lock drained to the bottom, with the words Instagram is out of time](examples/canal-lock/pictures/blocked.png) | ![The same page printed on dark green](examples/canal-lock/pictures/screen-night.png) |

Claude made this one alone as a test, in the same session that wrote the guides, and nobody has used it on a phone
yet. [See all its states and the record of the run](examples/canal-lock).

## Use it

Open your app's project and paste this.

```text
Use unslop-apps to give this app a look of its own. Do the full run.
Ask me about the theme once, then go all the way to the end.
```

It asks something like this, with themes worked out from your app:

> Is there a thing, a place or a creature you would love to see in it? One word is enough, and I will work out how it
> fits. Or take one of these three. Or say "you choose".

**If you already know what you want**, say more and it asks less.

```text
Use unslop-apps. Do the full run on this app.
Who it is for, and when they open it: ...
I would love to see in it: <a place, an animal, a tool, or "you choose">
Keep as it is: ...
Test on: <phone, tablet, the oldest version you support>
```

**Smaller jobs** work too.

- "Check the main screen for signs of slop, but don't change anything."
- "Redesign the settings screen so it matches the rest of the app."
- "Make it quieter." Or bolder, denser, warmer, more playful.

To call it by name, type `/unslop-apps:unslop-apps` in Claude Code, `$unslop-apps` in Codex, or `/unslop-apps` in
Antigravity.

## What one run does

| Stage | You get |
|---|---|
| 1. See and audit | Pictures of every screen, every sign of slop with its file and line, and a score |
| 2. Theme | The one question. Your idea mixed with what the app does, and an art style that fits |
| 3. Foundation | Palette, type, shapes and spacing in light and dark, with the contrast tested |
| 4. Layout and controls | What people came for at the top, and the right control for each value |
| 5. One living thing | A picture that shows the app's state before anybody reads a word |
| 6. Touch and sound | Presses you can see, hear and feel, and a still version for people who turn animations off |
| 7. Everywhere else | Alerts, questions, empty pages, notifications, widgets and the icon |
| 8. Check and show | Light, dark, small, large and tablet, the score again, and what still needs a real phone |

- **It changes how the app looks, and not what it does.** What the app stores, counts and decides stays as it was.
  Faults it finds are reported, and new features are only suggested.
- **Every stage is its own commit** on its own branch, so any of them can be undone.
- **It leaves a `DESIGN.md`** in your project, so that the next screen is made of the same stuff.
- **What it cannot do** is hear, or feel how smooth a phone is. It tells you what to try yourself.

## Also learned from a game: Under the Eaves

[Under the Eaves](https://github.com/AnimeshDali/Under-the-Eaves-Public-Repo) is a small street builder by Mai Le and
Animesh Dali. The skill did not make it. What was learned on the way became its guides to scenes, sound, widgets and
store pages.

| First | Now |
|---|---|
| ![A street in plain gray boxes](examples/under-the-eaves/pictures/street-before.jpg) | ![The same street in brick, wood and stone, with a shop sign, a stall, a temple and people](examples/under-the-eaves/pictures/street-after.jpg) |
| ![A cart with a striped parasol and big wheels](examples/under-the-eaves/pictures/stall-before.jpg) | ![A tall red glass stall with a menu and bread behind the glass](examples/under-the-eaves/pictures/stall-after.jpg) |
| ![The title in clean white letters](examples/under-the-eaves/pictures/title-before.jpg) | ![The same title, chipped and uneven](examples/under-the-eaves/pictures/title-after.jpg) |
| ![A temple under a purple dusk with a large moon and misty hills](examples/under-the-eaves/pictures/banner-before.jpg) | ![The whole street on a plain cream page](examples/under-the-eaves/pictures/banner-after.jpg) |

- **Street:** settle the shapes, the sizes and the camera in gray first. Then paint.
- **Stall:** draw real things from a photo. The first one came from memory and was a hot dog cart.
- **Title:** make the letters out of the same stuff as the world.
- **Store banner:** show the product on its own page. Nothing in the game has that purple sky.

[See what else went wrong, and the rule each fault became](examples/under-the-eaves).

## Install

**Claude Code**

```bash
claude plugin install unslop-apps --marketplace AnimeshDali/unslop-apps
```

On an older version without `--marketplace`, run
`claude plugin marketplace add AnimeshDali/unslop-apps` first, then
`claude plugin install unslop-apps@unslop-apps-marketplace`.

**Codex**

```bash
codex plugin marketplace add AnimeshDali/unslop-apps
codex plugin add unslop-apps@unslop-apps-marketplace
```

**Google Antigravity**

```bash
agy plugin install https://github.com/AnimeshDali/unslop-apps
```

Then start a new session.

The [plugin](plugins/unslop-apps) is written instructions and a few
[starter files](plugins/unslop-apps/skills/unslop-apps/assets) that get copied into your app. It has no scripts, hooks
or servers of its own, and it sends nothing anywhere.

Both examples of a whole app are for Android. The iPhone starter files are checked by Apple's compiler, but no iPhone
app has been through a run yet. Mac, Watch and TV apps are not covered.

## License

[CC BY 4.0](LICENSE), the same as the original. You can use, change and share it, including commercially, if you credit
Damir Sokolovsky for unslop and Animesh Dali for this version.

- **The pictures of Under the Eaves are not part of that.** They belong to Mai Le and Animesh Dali.
- **The canal lock** is built on Danfe Watch 0.1.0, which is under the MIT license.

What is different from the original:

- The full run, the themes, the art styles, the living thing and the starter files are new.
- Every value and method is the phone's own: Material 3 on Android, and Apple's
  [Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines) on iPhone and iPad.
- So are the guides to seeing an app's screen, effects, scenes, sound, widgets and store pages.

Some of the rules on spacing, type and hierarchy come from
[notes on Refactoring UI](https://rjseymour66.github.io/webdev/refactoring-ui/) and
[10 principles for typography usage in UI design](https://uxdesign.cc/10-principles-for-typography-usage-in-ui-design-a8f038f43ffd).
Some of the working rules come from Joanna Stoffregen's "23 tools to build websites that aren't AI slop".
