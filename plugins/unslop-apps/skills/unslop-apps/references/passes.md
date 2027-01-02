# The nine passes

Read this in stages 3 and 4 of a full run, and all through a touch-up. The order matters. Spacing comes first
because everything reads differently once the rhythm is right. Copy comes before type and layout because the
length of a label decides its size and where it sits. Visuals and motion come last because they should fit a
screen that already works without them.

Finish a pass across the whole screen before starting the next. Each one has platform rules too, in
[android/passes.md](android/passes.md) and [apple/passes.md](apple/passes.md), and **where the two disagree,
the platform file wins**.

## 1. Spacing

- **Everything sits on a grid of 4.** Margins, paddings, gaps and fixed heights are multiples of 4. An
  odd value that exactly centers something stays.
- **Same thing, same size.** All rows in a list share one height and one gap. All cards in a column
  share one padding. Set the gap once on the parent, not between each pair.
- **Space shows grouping.** Space inside a group is smaller than space between groups. A section label
  sits closer to its own items than to the section above it, for example 24 above and 8 below.
- **Remove one-off values** that break the rhythm, like a lone 6, 10 or 13.
- **Steps are far enough apart to see.** Two neighbours on the scale differ by at least a quarter, such as
  8, 12, 16, 24, 32, 48.
- **Count the distinct values after the pass.** More than about six on one screen means no rhythm was
  chosen. This is the fastest objective check in the whole skill.
- **Tap targets have a floor**, given in the platform file. It wins over any direction.

## 2. Color

- **Never ship the untouched stock theme** by accident. It is the loudest sign that nobody chose
  anything.
- **Use named roles, defined once, for light and dark.** A literal color inside a screen will not
  follow the theme and will be wrong in one of the two.
- **One accent, used rarely.** It marks the main action, the selection, or the one number that
  matters. If almost everything is tinted, nothing is.
- **Keep the palette small.** One neutral ramp, one accent in a few shades, and semantic colors.
  Roughly 60% surface, 30% raised surface and text, 10% accent is a good starting balance.
- **Tint custom surfaces toward the world**, very slightly, rather than using pure black or white.
- **Never show a state by color alone.** Pair it with a word, an icon or a shape. In a chart, give each
  series a marker or a label as well, in colors that color-blind people can tell apart.
- **Contrast is a floor.** Small text reaches 4.5:1 against the surface it actually sits on. Measure
  the pair you ship.
- **Semantic colors only carry meaning**, toned down to sit inside the palette.
- **Remove** hue gradients on surfaces, gradient text, colored glows, colored shadows and radial washes
  behind content. A small tone shift inside one color is allowed.
- **Match the other surfaces.** The notification, widget, overlay and app icon are part of the same
  product.

## 3. Icons

- **Every emoji used as an icon or as decoration becomes a real icon** from one set. The platform's own
  set is the default.
- **One size in one kind of place**, in the color of its text role, never its own color.
- **The icon box is the same width in every row**, with a fixed gap, so labels align down one column.
- **An icon-only control has a spoken label.** A decorative icon is hidden from the screen reader, or
  it says everything twice.
- **Drop icons that add nothing**, like one in every card title. No sparkle for anything to do with AI.

## 4. Copy

- **No exclamation marks**, and no greeting titles like `Welcome back! 👋`. The title names the screen
  or the period.
- **Sentence case**, unless the platform's habit for that element is different. Never all capitals.
- **Short labels.** `Search`, not `Search anything…`. A button says what it does.
- **Plain sentences**, with few dashes, colons and semicolons.
- **Take out words the design already says**, like `Tap to start` under the only thing there is to tap.
  Keep the spoken label.
- **No trailing periods** on titles, labels, buttons and captions.
- **No hype words**: supercharge, seamless, unlock, magic, revolutionize, and no `AI-powered` on
  everything.
- **A change says what it compares to**, like `+12% vs last month`.
- **Real plurals**, never `1 day(s)`, and every string where a translator can reach it.
- **Empty states say what to do**, not `No data`.
- **Notifications and errors get the same care.** They are read more often than the screen.

## 5. Type

- **Use the platform's text styles.** Pick a handful and stay with them. They follow the text size the
  user chose, and a hardcoded size does not.
- **Try grey and one weight step before a bigger size.** Two weights are enough for everything that is read.
  No 700 to 900 headings by default outside the theme's own display face, and no thin weights on small text.
- **Text for reading is the platform's body size or larger**, with a line height near one and a half times
  the size and lines of at most 70 to 80 characters.
- **A display face is for a few large words or figures.** Everything else stays in one readable face.
- **Figures that change or sit in columns are tabular**, right-aligned in a column, and in one format.
- **No negative letter spacing on small text, and no italic for emphasis.**
- **Check the largest text size** before calling the pass done. Look for clipping, truncation and
  buttons that wrap badly.

## 6. Layout

- **Keep what every section does.** In a touch-up, keep their order too, unless the audit found it at fault.
- **Put what the user came for at the top.** Anything set once sits below everything checked daily.
- **Not everything is a card.** Group related rows under a quiet label on the plain background, and
  keep cards for the one or two things that really are separate objects.
- **One primary action per screen**, and at most one secondary beside it.
- **What two screens share stays in the same spot on both**, such as a title or a main button.
- **Use the platform's own structure** for navigation, lists, sheets and safe areas. It brings
  behaviour that a hand-built copy will miss.
- **Adapt by the platform's size classes**, not by a guessed width.

## 7. Details

- **Pick the control that matches the data.** A range is a slider, an on-or-off is a switch, a time is
  a time picker. Buttons that add and subtract are almost never the answer for a wide range.
- **Design every state**: default, pressed, focused, selected, disabled, loading and error, and hover
  where a pointer is likely. Never remove the focus indicator.
- **A disabled control says why**, right beside it.
- **Keep press feedback.** Never strip it. Replace it only with a press that can be seen, heard and felt, as
  [making.md](making.md) describes. It ends when the finger lifts.
- **No action works by gesture only.** What a pinch makes bigger, a button makes bigger too.
- **One radius for each kind of thing, and few borders.** Small ones look formal and large ones casual, so
  the theme decides. An inner radius equals the outer one minus the padding between them. Two surfaces that
  already differ in tone need no line between them.
- **Counts and meta are quiet text**, not glowing pills.
- **Two or three named shadow levels at most**, or none. Nothing invents its own.
- **The signature appears where it belongs and nowhere else.**

## 8. Visuals

- **App screens almost never need generated images.** Their moments come from the product: the living thing,
  figures set beautifully, a chart drawn with care.
- **A chart holds still.** It does not play itself when it appears, unless the movement is the data.
- **Decorative filler goes.** Glossy blobs, orbs, nebulas, floating cubes and stock robots say nothing
  about the product.
- **A physical thing the product deals with is usually better built in code** than generated.
- **Vectors over bitmaps** for anything flat.
- **The blocking, locking or alert surface is a screen too.** It is often the one the user sees most.

## 9. Motion

- **At most one moving moment per screen**: the living thing where there is one, or else the effect chosen
  in the direction. Any other motion is feedback. A screen without one is fine.
- **Remove motion that loops for no reason**: pulsing things that are not live, shimmer on headings,
  breathing glows, floating elements. The living thing's idle movement is not that, because it shows a state.
- **Keep motion that explains something.** A press is a small state change, a sheet rises from where it
  opens, a changed number counts.
- **Short for feedback, a little longer for things that enter.** At most one entrance on load. Nobody
  waits for an animation before they can act.
- **Nothing jumps or stutters on the slowest phone you support.** Give a heavy effect a lighter version.
- **Look at it as a sheet of frames**, not as one picture. [effects.md](effects.md) says how.
- **Respect the system's reduced-motion setting**, and check that your own code really does.

---

Adapted from [unslop](https://github.com/heydamir/unslop) by Damir Sokolovsky
([@heydamir](https://x.com/heydamir)), [CC BY 4.0](https://creativecommons.org/licenses/by/4.0/).
App version by Animesh Dali, under the same licence. Keep both credits in copies and adaptations.
