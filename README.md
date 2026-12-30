# Unslop Apps

## About

Unslop Apps is a plugin for [Claude Code](https://code.claude.com) that turns a generated-looking
Android app into a designed one. It lists what makes the screen look generated, sets a direction
taken from what the app does, and then fixes the screen in nine passes. It works in Jetpack Compose
and in XML Views, on phones and tablets. It covers Android only.

It is an Android version of [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), which does the same for websites.

**Built by Animesh Dali**

## Made with it: Danfe Watch

[Danfe Watch](https://github.com/AnimeshDali/Danfe-Watch) puts a daily and a weekly time limit on
the apps you choose. This is its first version, and the app today.

| Before | After |
|---|---|
| ![The first version: grey cards stacked on Material's stock purple theme](examples/danfe-watch/pictures/before-screen.png) | ![Danfe Watch today: a danphe on a post above the time left, and a large Lock button](examples/danfe-watch/pictures/after-screen.png) |
| ![The first blocking screen: plain text and a grey button](examples/danfe-watch/pictures/before-blocked.png) | ![The blocking screen today: the danphe staring, above the same message](examples/danfe-watch/pictures/after-blocked.png) |

The skill did the redesign in between, and the bird came later.
[See what each step changed](examples/danfe-watch).

## Install

In a terminal:

```bash
claude plugin install unslop-apps --marketplace AnimeshDali/unslop-apps
```

On an older Claude Code without `--marketplace`:

```bash
claude plugin marketplace add AnimeshDali/unslop-apps
claude plugin install unslop-apps@unslop-apps-marketplace
```

Then start a new session, or run `/reload-plugins` in an open one.

## Use

Open your app's project and ask in your own words, or type the command:

```text
/unslop-apps:unslop-apps the settings screen
```

It shows you the audit and the direction, and waits for your answer before it edits anything.

- **Audit.** Every sign of slop, with the file and line it is on.
- **Direction.** The app's character, its world, the one or two moments that matter, one signature
  detail, and at most one effect.
- **Passes.** Spacing, color, icons, copy, type, layout, details, visuals and motion, in that order.
- **Check.** Light and dark, small and large screens, the largest font size, contrast, touch targets,
  and animations turned off.

It changes how the app looks, not what it does.

## License

[CC BY 4.0](LICENSE), the same as the original. You can use, change and share it, including
commercially, if you credit Damir Sokolovsky for unslop and Animesh Dali for this version.

What is different from the original:

- Every value and method is now Android's: `dp` and `sp`, Material 3 roles, touch targets, insets,
  dynamic color and launcher icons.
- There is a guide to seeing an Android screen without a phone, using screenshot tests.
- The working rules and the effects library are new.
