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

## From this to this: Danfe Watch

[Danfe Watch](https://github.com/AnimeshDali/Danfe-Watch) puts a daily and a weekly time limit on the apps you choose.

| Before, 0.1.0 | After, 0.9.0 |
|---|---|
| ![The first version: grey cards stacked on Material's stock purple theme](pictures/before-screen.png) | ![Danfe Watch today: a danphe on a post above the time left, and a large Lock button](pictures/after-screen.png) |
| ![The first blocking screen: plain text and a grey button](pictures/before-blocked.png) | ![The blocking screen today: the danphe staring, above the same message](pictures/after-blocked.png) |

That took nine releases. The skill now has their design steps in one run.
[See what each step changed](https://github.com/AnimeshDali/unslop-apps/tree/main/examples/danfe-watch).

**Yours will not look like that one.** The bird belongs to Danfe Watch. The same plain first version, taken through
the stages again with another theme, became
[a canal lock printed like a linocut](https://github.com/AnimeshDali/unslop-apps/tree/main/examples/canal-lock).

## Install

In Claude Code:

```text
/plugin install unslop-apps --marketplace AnimeshDali/unslop-apps
```

It also works in Codex and Google Antigravity. The
[project page](https://github.com/AnimeshDali/unslop-apps#install) says how to install it there.

## Use it

Open your app's project and paste this.

```text
Use unslop-apps to give this app a look of its own. Do the full run.
Ask me about the theme once, then go all the way to the end.
```

It asks for a thing, a place or a creature you would love to see in it, and offers three themes of its own. Answer with
a word, a number, or "you choose".

Smaller jobs work too.

- "Check the main screen for signs of slop, but don't change anything."
- "Redesign the settings screen so it matches the rest of the app."
- "Make it quieter." Or bolder, denser, warmer, more playful.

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

It changes how the app looks, and not what it does. Every stage is its own commit on its own branch, and it leaves a
`DESIGN.md` in your project.

The plugin is written instructions and a few starter files that get copied into your app. It has no scripts, hooks or
servers of its own, and it sends nothing anywhere.

No iPhone app has been through a run yet. Mac, Watch and TV apps are not covered.

## License

[CC BY 4.0](LICENSE), the same as the original. You can use, change and share it, including
commercially, if you credit Damir Sokolovsky for unslop and Animesh Dali for this version. The
[project page](https://github.com/AnimeshDali/unslop-apps#license) lists what is different from the original, and the
sources of some of the rules.
