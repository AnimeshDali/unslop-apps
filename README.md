# Unslop Apps

## About

Unslop Apps makes an iPhone, iPad or Android app look designed instead of AI-generated. It lists what
gives the screen away, sets a direction taken from what the app does, and then fixes the screen in
nine passes. It works with SwiftUI, UIKit, Jetpack Compose and Android Views, inside
[Claude Code](https://code.claude.com), [Codex](https://developers.openai.com/codex) and
[Google Antigravity](https://antigravity.google).

It is a version for apps of [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), which does the same for websites.

**Built by Animesh Dali**

## Made with it: Danfe Watch

[Danfe Watch](https://github.com/AnimeshDali/Danfe-Watch) puts a daily and a weekly time limit on
the apps you choose. This is its first version, and the app today.

| Before | After |
|---|---|
| ![The first version: grey cards stacked on Material's stock purple theme](plugins/unslop-apps/pictures/before-screen.png) | ![Danfe Watch today: a danphe on a post above the time left, and a large Lock button](plugins/unslop-apps/pictures/after-screen.png) |
| ![The first blocking screen: plain text and a grey button](plugins/unslop-apps/pictures/before-blocked.png) | ![The blocking screen today: the danphe staring, above the same message](plugins/unslop-apps/pictures/after-blocked.png) |

The skill did the redesign in between, and the bird came later.
[See what each step changed](examples/danfe-watch).

## Learned from a game: Under the Eaves

[Under the Eaves](https://github.com/AnimeshDali/Under-the-Eaves-Public-Repo) is a small street builder by
Mai Le and Animesh Dali. The skill didn't make it. What went wrong along the way became the guides to
scenes, sound, widgets and store pages.
[See the first drafts beside what replaced them](examples/under-the-eaves).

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

## Use

Open your app's project and ask in your own words, like "make this app look less AI-generated". Or
call it by name:

| In | Type |
|---|---|
| Claude Code | `/unslop-apps:unslop-apps the settings screen` |
| Codex | `$unslop-apps the settings screen` |
| Antigravity | `/unslop-apps the settings screen` |

It shows you the audit and the direction, and waits for your answer before it edits anything.

- **Audit.** Every sign of slop, with the file and line it is on.
- **Direction.** The app's character, its world, the one or two moments that matter, one signature
  detail, and at most one effect.
- **Passes.** Spacing, color, icons, copy, type, layout, details, visuals and motion, in that order.
- **More, when the app has it.** Game worlds and 3D, sound, home screen widgets, store pictures and trailers
  each have a guide of their own.
- **Check.** Light and dark, small and large screens, the largest font size, contrast, touch targets,
  and animations turned off.

It changes how the app looks, not what it does. The [plugin](plugins/unslop-apps) is written instructions only. It has no
scripts, hooks or servers of its own, and it sends nothing anywhere.

An app on both platforms gets one direction, with each platform's own controls. Danfe Watch is an
Android app, and there is no iPhone example here yet. Mac, Watch and TV apps are not covered.

## License

[CC BY 4.0](LICENSE), the same as the original. You can use, change and share it, including
commercially, if you credit Damir Sokolovsky for unslop and Animesh Dali for this version. The pictures of
Under the Eaves are not part of that. They belong to Mai Le and Animesh Dali.

What is different from the original:

- Every value and method is now the phone's own: Material 3 on Android, and Apple's
  [Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines) on iPhone
  and iPad.
- There are guides to seeing an app's screen, using screenshot tests or a simulator.
- The working rules and the effects library are new.
- So are the guides to scenes, sound, widgets and store pages.
