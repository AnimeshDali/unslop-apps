# Seeing the screen on Android

The original unslop opens the page in a browser and screenshots it. Android has no
equivalent, and this is the hardest part of the job. Work down this list and stop at the
first one available.

## 1. A screenshot test, no device needed

The best option for an agent, because it runs on the JVM in CI or on any machine with a
JDK, with no emulator and no phone.

**Roborazzi** (Robolectric-based) or **Paparazzi** (Square) render a composable straight to
a PNG. Add one, write a test per screen, and the images land in the build folder where you
can open them.

```kotlin
// Roborazzi
@Test
fun budgetScreen() {
    captureRoboImage("src/test/screenshots/budget_screen.png") {
        AppTheme { BudgetScreen(/* fake state */) }
    }
}
```

Two things to get right, or the image lies to you.

- **Render it at more than one configuration.** Light and dark, the default font scale and
  the largest one, a small phone and a large one. Most of the faults this skill hunts show
  up only in one of those.
- **Feed it real-looking state.** A screen rendered with empty lists and zeroes hides every
  spacing and alignment problem. Use plausible data, the way the copy pass asks.

Paparazzi does not run Compose previews that touch Android framework classes directly;
Roborazzi does, through Robolectric, at the cost of being slower. Prefer Roborazzi when the
screen reads system state.

## 2. A device or emulator over adb

If a phone is plugged in or an emulator is running:

```
adb devices
adb exec-out screencap -p > screen.png
```

For a specific screen, drive to it first with `adb shell am start`, or by hand. For a
screen that only appears in a state you cannot easily reach, such as a blocking overlay,
add a debug-only way to trigger it rather than contorting the app.

`adb shell wm size` and `adb shell wm density` let you check it at another screen size
without another device. Put them back afterwards with `adb shell wm size reset`.

To check the two configurations that break layouts most:

```
adb shell settings put system font_scale 1.3
adb shell "cmd uimode night yes"
```

### An emulator in the cloud

With no phone and no emulator at hand, one of GitHub's Linux runners can run the real app. Ask before
adding it to a private repository, because its minutes cost money there. This starts a virtual phone
that was made with the name `phone`.

```bash
# Let the emulator use the processor directly, or it takes far too long
echo 'KERNEL=="kvm", GROUP="kvm", MODE="0666", OPTIONS+="static_node=kvm"' | sudo tee /etc/udev/rules.d/99-kvm4all.rules
sudo udevadm control --reload-rules && sudo udevadm trigger --name-match=kvm
"$ANDROID_HOME/emulator/emulator" -avd phone -no-window -no-audio -no-boot-anim -no-snapshot -gpu swiftshader_indirect &
```

- **It has no graphics chip.** An ordinary screen is fine. A game can take minutes for its first picture,
  so wait for a line in the log instead of a number of seconds, and keep each finger down until a
  picture shows it: `adb shell input motionevent DOWN x y`, then `MOVE` and `UP`.
- **Find things by their words.** `adb shell uiautomator dump` lists everything on the screen with its
  edges, in the app, in the phone's own dialogs and on the home screen.
- **A check that fails may be wrong itself.** Look at its pictures before changing the app.
- **It says nothing about smoothness, warmth, battery or sound.** Put those on a short list for the user
  to try on a real phone.

## 3. Android Studio previews

`@Preview` composables render in the IDE. Good for a person, useless to an agent with no
IDE, and they do not prove the real screen works, because a preview is given hand-written
state. Worth adding anyway, because they make the screenshot tests in option 1 almost free.

## 4. Reasoning from the source

The last resort. It finds a real share of the signs, because many are literal: a bare
`darkColorScheme()`, an emoji in a string, a `Color(0xFF…)` in a screen file, a tappable
box under 48dp, a count of distinct dp values.

What it cannot find is everything about proportion, balance, rhythm and whether the screen
reads at a glance. So:

- Say plainly in the report that you read the code and did not see the screen.
- Keep the changes to the ones the source proves, and put the rest in the report as
  suggestions.
- Do not describe how the screen looks. You do not know.

## Counting signs from the source

These greps find the literal signs quickly. They are a start, not the audit.

```bash
# The loudest sign: a stock Material scheme
grep -rn "darkColorScheme()\|lightColorScheme()" --include=*.kt

# Colors written into a screen instead of the theme
grep -rn "Color(0xFF" --include=*.kt app/src/main/java | grep -v -i "theme\|color"

# Every distinct spacing value, to see whether there is a grid
grep -rho "[0-9]\+\.dp" --include=*.kt app/src/main | sort -u -V

# Text sizes outside the Typography
grep -rn "fontSize\s*=\|\.sp\b" --include=*.kt app/src/main | grep -v Typography

# Hardcoded strings in Compose, which cannot be translated
grep -rn 'Text("' --include=*.kt app/src/main

# Emoji in strings and layouts. Plain `grep -P` fails outside a UTF-8 locale, which is
# the default in Git Bash on Windows, so use ripgrep or set the locale.
rg -n "[\x{1F300}-\x{1FAFF}\x{2600}-\x{27BF}]" -g '*.kt' -g '*.xml' app/src/main
LC_ALL=C.UTF-8 grep -rnP "[\x{1F300}-\x{1FAFF}\x{2600}-\x{27BF}]" --include=*.kt --include=*.xml app/src/main
```

Every command above was run against a real Compose app before being written down.

A screen with more than about six distinct dp values, or with any bare colour scheme, has
slop whatever the screenshot shows.

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
