# Scenes: games, illustrations and 3D

Read this when the app draws a world: a game, an illustrated opening, a 3D object, a place people build
or walk through. An ordinary screen of text and controls does not need it. The nine passes still cover
the buttons, menus and words on top. This file covers the picture behind them.

Most of it was learned on one game, [Under the Eaves](https://github.com/AnimeshDali/Under-the-Eaves-Public-Repo).
Numbers marked "ours" were measured there. Use them as starting points and measure your own.

## Before drawing

- **Finish one corner first.** One building, one light, one weather, at the quality you mean to hold to.
  Show it and wait. A whole world of plain boxes with a filter on top gets thrown away whole.
- **Offer pictures, not adjectives.** Draw two or three options in the real scene and lay them side by
  side. Rugged, warm and clean mean something different to everybody.
- **A look that was turned down gets new options, not more polish.** Keep every round, because an
  earlier one often wins in the end.
- **Draw real things from photos.** Ask the user for one. Drawn from memory, a thing comes out as the
  average of every country. A bánh mì stall turned into a hot dog cart.
- **Somebody from the place checks it.** Names, signs, clothes, instruments, gods and rituals each get a
  source, and a mark that says whether a person who knows has seen them. Ask about taste and belief
  instead of deciding.

## Signs

Signs marked **[A]** are accessibility faults as well. Fix those whatever the direction says.

### The picture

- Plain boxes under a paper or grain filter → many small parts that break the outline: tiles past the
  edge of the roof, uneven bricks, stones of different sizes
- A purple dusk, a big moon and layers of misty hills that nobody asked for → the scene on the app's own
  plain page, or a real place
- Everything lit from all sides → one main light from one side, and every shadow agrees with it
- No shadow under the whole object → one soft shadow that holds it to the page, and stays still while the
  object turns
- A night that is the day made darker → cold all over, with a few warm pools where people are
- Lamps that pulse together → each a little different, about 5% up and down (ours)
- Rain as a layer of streaks and nothing else → wet stone turns darker and mirrors the lamps, umbrellas
  open, people move on
- Weather that switches → a change over two or three seconds, and its traces leave at their own speed
- The same tree ten times → turn, size and color differ a little, and stay the same on every visit
- Crisp letters on a rough world → a title made of the same stuff. White with a dark side stays readable
  on any background
- Made-up letters on signs → real words, read by somebody who speaks the language

### Standing up

- Things that float, sink or lean on nothing → each rests on something. Check cushions, signs, lamps and
  feet
- Walls or roofs that vanish from behind → if the view can turn, close every side. A thin sheet has a
  back only when you give it one
- Small gaps at tips and corners → look at the largest size the app allows. Rounding wider than the tip
  folds the surface over itself
- A backdrop that ends on a wide screen → draw it past the widest one you support
- People who walk through posts, or a gate nobody can use → clear paths, and test them
- Visitors or objects from one place turning up in another → each place lists its own

### The camera

- Zoom that pulls toward the middle → toward the fingers or the pointer. What is under them stays there
- Turning that stops for no reason → all the way round, or a stop the scene explains
- Two openings with the title and the camera in different spots → the same spots, so that only the world
  changes
- Zooming in and out during a turn, or a bounce at the end → one move at a time, on one smooth curve
- The view goes back to its start by itself → it stays how the user left it

### Going somewhere else

- A far place that slides in like a page → a short journey. Ours is a train ride of about six seconds,
  and a tap skips it
- A near place with a long journey → a soft fade, under a second
- Loading, or a swap that can be seen → hide it behind something in the story, like a tunnel, a passing
  train or fog. If loading takes longer, the tunnel is longer
- Somebody appears before the thing in front has passed → wait until the view is clear

### Controls on top of a scene

- A line that explains what the picture already shows → remove it, and watch somebody try. Keep the
  spoken label for screen readers
- A button for every kind of export or view → one button that does it with what is on the screen
- **[A]** Size only by pinching → two buttons as well.
  [WCAG 2.5.1](https://www.w3.org/WAI/WCAG22/Understanding/pointer-gestures.html) asks for a way with one
  finger
- Dozens of small cards in one strip → a few groups, larger cards, and only what belongs to this place.
  The rest sits behind one button
- A menu drawn for a wide screen → draw it for an upright phone first
- Nothing leads out → a visible way to close, and a way back to the start that is not inside a menu
- No way back after a mistake → undo for every step, and a second tap does not place a thing twice
- **[A]** Lightning or other flashes → at most
  [three in one second](https://www.w3.org/WAI/WCAG22/Understanding/three-flashes-or-below-threshold.html)

## Start light

- **The first scene is the lightest one.** Heavy rain during the main task looks lovely on a strong phone
  and stops a weak one. Let people choose it later.
- **Measure on weak graphics.** A new phone or a strong PC hides everything below.
- **Textures need smaller copies for distance** (mipmaps). Adding them made our whole street four times
  faster on weak graphics.
- **Hundreds of strokes drawn on every frame** are slow, above all in a browser. Draw them once and keep
  the picture.
- **Rest when nobody touches it.** 15 pictures a second were enough for small people who walk. At 10 they
  seemed to hop (ours). When nobody can see the app, draw nothing.
- **Put slow work where nobody waits**, such as inside a fade or a tunnel.

Movement itself is covered in [effects.md](effects.md), under cost and care and in "Seeing it move".

## Look at it

- Turn it all the way round and take a picture every 45 degrees.
- Smallest and largest size of every object, and one on top of another.
- Each weather and time of day, in an upright phone, a wide phone and a tablet.
- The same moment before and after a change, side by side.
- Every place, not only the one you worked on.

## Checklist

- [ ] One finished corner was approved before the rest was built
- [ ] Real things were drawn from photos, and it says who has checked them
- [ ] One main light, one shadow under the whole, and nothing floats
- [ ] It holds up from every side and at the largest size
- [ ] Zoom follows the fingers, and the view stays how it was left
- [ ] Everything a pinch does, a button does too
- [ ] Every change of place hides its swap, and a tap skips it
- [ ] The first scene runs smoothly on the weakest phone you support

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
