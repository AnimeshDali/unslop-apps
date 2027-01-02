# Finding a theme

Read this in stage 2 of a full run. A theme is one thing from the real world that does what the app does.
It decides the art style, the palette, the living thing at the top of the screen, the sounds and the
icon, so a run asks about it once and about nothing else.

A good theme is a mix. The user brings something only they would think of, and you bring how it could
work. Neither half is enough. Left alone, you will offer what every other app is offered. Left alone,
the user names a thing they like and it ends up as a mascot in a corner.

## Before you ask

Answer these from the code, not from the app's name.

- **The verb.** What the app does to the user's day, in one word: counts, warns, waits, sorts, collects,
  compares, hides, hands over, runs out.
- **What changes.** The one value the user opens the app to see, its range, and who or what moves it.
- **The states.** List them from the code: fresh, partly used, nearly out, out, switched off, outside its
  hours, locked, no permission yet, nothing recorded yet. A theme has to show most of them.
- **When it is seen.** Ten times a day for a second, or once a week for ten minutes. In a good mood, or a bad
  one.
- **What is fixed.** A real brand, a name people know, a logo. Build the theme around those.

## The one question

Ask about the person and offer three themes in the same message, so that they can answer with a word, a
number or both. If your tool can ask with buttons, make the three themes the choices and keep the open
question as free text.

```text
Before I change how this looks, it needs a theme that is yours.

Is there a thing, a place or a creature you would love to see in it? An animal from where you
grew up, a tool you use, a food, an instrument, somewhere you have been. One word is enough, and I
will work out how it fits.

Or take one of these, which I picked because they behave like the app does:

1. <Theme>. <What it is, and what it does in life that is like the app's verb.>
   It shows <state>, <state> and <state> by <how it changes>.
   Drawn as <medium> in <three or four inks>. Touching it sounds like <material>.
2. ...
3. ...

My pick is <n>, because <one reason from this app>. Say "you choose" and I will go with it.
```

- **Three different worlds**, such as one machine, one place and one living thing. Three animals is one idea
  offered three times.
- **Three different media** too, from [styles.md](styles.md).
- **Nothing that is shown in this skill's own examples** or pictures. No danphe, no canal lock, and none of
  their palettes. They belong to the apps they were made for.
- **Ask once.** When the answer comes, go to the end of the run. Ask again only about culture, religion or
  something you would have to invent.
- **"You choose", "just do it", or nobody there to answer** means take your own pick, say why in one line
  and go on.

## Thinking of them

1. **Write twelve candidates**, each from a different field: a hand tool, a vehicle, a building, a kitchen
   thing, an instrument, an animal, a plant, a game, a craft, a piece of street furniture, the weather or the
   sky, the theatre.
2. **Start from the verb**, not from the subject. An app about money does not have to show money. Ask what
   else in the world runs out, waits, sorts or hands over, and how people can see it happening from across
   a room.
3. **Cross out the first three.** They came first because everybody gets them.
4. **Cross out the worn ones**: an owl for learning, a lotus or a moon for calm, a piggy bank or a coin for
   money, a rocket for starting, a flame for a streak, a growing plant for a habit, an hourglass for time, a
   brain or a robot for AI, a shield for safety, a mountain for a goal, and a cute blob for anything.
5. **Put the rest through the tests** below and offer the three best.

## Mixing in their word

The user has said a word. Do not draw it yet. Ask what that thing does in life that is like the app's
verb, and let that be the theme.

- **Look for its behaviour.** What does it do when there is plenty, when it is nearly over, and when it is
  done? What does it do when nobody needs it? An animal looks, sleeps, turns away or leaves. A tool is
  hung up, worn down or put back. A place opens, fills and empties.
- **Look for its material**, which gives the art style and the sounds.
- **If nothing fits**, say so, and offer the nearest thing from the same world that does. A harbour may not
  count anything, and a tide gauge does.
- **Keep what makes it theirs.** The particular bird, boat or dish from that place, and not the general one.
  Ask for a photo when it is real, and look up how it is built. Memory gives the average of every country.

This is how the app in the README got its bird. The user's half was a danphe. Claude's half was that the app
watches what you do on your phone, so the bird watches you, and its mood is the time you have left. Neither half
would have been much without the other.

## Testing one

Keep a theme when every answer is yes.

- [ ] **Verb.** Take the words off the screen. Would somebody still guess what the app does?
- [ ] **States.** Could you tell at least four of them apart as black shapes, with no color and no text?
- [ ] **Swap.** Would it look wrong on a different app?
- [ ] **One line.** Can you say it in one sentence that needs no second one?
- [ ] **Code.** Can you draw it with paths in an afternoon, without a photo or a downloaded model?
- [ ] **Hundredth time.** Is it still welcome when it is opened for the hundredth time, on a bad day?
- [ ] **Small.** Does one part of it work as an icon, 48 points wide?
- [ ] **Respect.** Nobody's god, flag, grief or illness is used as decoration. Where it is somebody's
      culture, the user is from it or has been asked.

## How loud

Not every app should have a creature in it. Choose the level from when the app is seen.

| Level | What the theme gives | Suits |
|---|---|---|
| **A living thing** | A character or a mechanism with its own stage, drawn in every state | Habits, limits, games, hobbies, timers, anything opened in a good mood |
| **An object** | One physical thing that shows the value, and nothing alive | Money, travel, home, work that has a rhythm |
| **A material** | The palette, the type, the edges, the press and the sound, and no picture | Health, grief, emergencies, law, tools that people hurry through |

A material is still a theme. A form for a hospital can feel like good paper without a single drawing.

## Write it down

Copy [`assets/DESIGN.md`](../assets/DESIGN.md) into the project and fill it in before stage 3. It holds the
theme, the states, the medium, the palette, the type, the sounds and the list of stages. A long run can be
picked up from it in a new session, and the next person who adds a screen will know what it is made of.

**A name is only a suggestion.** If the theme gives the app a better one, put it in the report. Renaming an
app, its package or its store page is the user's own decision.

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
