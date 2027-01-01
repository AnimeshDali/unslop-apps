# Seeing the screen on iPhone and iPad

You cannot fix what you have not seen. Work down this list and stop at the first one available.

## 1. The Simulator

On a Mac with Xcode, this shows the real app.

```bash
xcrun simctl list devices available
xcrun simctl boot "<device name>"
xcodebuild -scheme <scheme> -destination 'platform=iOS Simulator,name=<device name>' -derivedDataPath build build
xcrun simctl install booted build/Build/Products/Debug-iphonesimulator/<App>.app
xcrun simctl launch booted <bundle id>
xcrun simctl io booted screenshot screen.png
```

Then look at it in the states that break designs:

```bash
xcrun simctl ui booted appearance dark
xcrun simctl ui booted content_size accessibility-extra-extra-extra-large
xcrun simctl ui booted increase_contrast enabled
xcrun simctl status_bar booted override --time 9:41
```

Put them back afterwards with `appearance light`, `content_size large`, `increase_contrast disabled`
and `status_bar booted clear`.

For a screen that is hard to reach, add a debug-only launch argument that opens it, rather than
contorting the app.

## 2. A snapshot test

[swift-snapshot-testing](https://github.com/pointfreeco/swift-snapshot-testing) (MIT) renders a view to a
PNG inside a normal test, and keeps it for comparison. Render each screen in light and dark, at the
default and the largest text size, on a small and a large phone. Feed it plausible sample data, because
an empty list hides every spacing problem.

`ImageRenderer` (iOS 16 and up) is quicker for one small view. It leaves out anything drawn by UIKit,
so it is wrong for a screen with a `List` or a `ScrollView`.

## 3. No Mac

A macOS runner on GitHub Actions can do either of the above and attach the pictures to the run. Its
minutes are free for public repositories and cost more than Linux ones for private repositories, so ask
before adding it to a private one.

Failing that, ask the user for a screenshot from their phone, in light and in dark. For anything that
moves, ask for a screen recording. It often shows a fault that nobody thought to describe.

## 4. Reasoning from the source

The last resort. It finds the literal signs and nothing about proportion, rhythm or balance.

- Say plainly in the report that you read the code and did not see the screen.
- Keep the changes to the ones the source proves, and put the rest in the report as suggestions.
- Do not describe how the screen looks. You do not know.

## Counting signs from the source

These find the literal signs quickly. They are a start, not the audit.

```bash
# Gradients, the loudest sign
grep -rnE "LinearGradient|RadialGradient|AngularGradient|MeshGradient" --include=*.swift .

# Colors written into views instead of the asset catalog
grep -rnE "Color\((red|hex|hue)|UIColor\(red" --include=*.swift .

# Text that ignores the user's text size
grep -rnE "\.system\(size:|UIFont\.systemFont|\.custom\(" --include=*.swift . | grep -v "relativeTo"

# Every distinct number used for spacing
grep -rhoE "(spacing: |\.padding\((\.[a-z]+, )?)[0-9]+" --include=*.swift . | grep -oE "[0-9]+$" | sort -n | uniq -c

# Motion that loops, and whether anything checks the setting
grep -rnE "repeatForever|TimelineView\(\.animation" --include=*.swift .
grep -rn "accessibilityReduceMotion" --include=*.swift .

# Emoji. Plain `grep -P` fails outside a UTF-8 locale and is missing on a Mac, so use ripgrep
rg -n "[\x{1F300}-\x{1FAFF}\x{2600}-\x{27BF}]" -g '*.swift' -g '*.xcstrings' .
```

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
Sizes and contrast figures marked HIG are from Apple's
[Human Interface Guidelines](https://developer.apple.com/design/human-interface-guidelines).
