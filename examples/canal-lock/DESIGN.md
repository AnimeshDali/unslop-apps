# Design

What this app is made of, and why. Read it before adding a screen. This is the
[template](../../plugins/unslop-apps/skills/unslop-apps/assets/DESIGN.md) as it was filled in for the canal
lock.

## Theme

- **The app:** gives the apps you choose a number of minutes a day and a week, and covers them when it is over
- **The verb:** runs out
- **The theme:** your time is the water in a canal lock, and it drains while you use it
- **Where it came from:** nobody gave a word, so it is Claude's pick. The app already says "lock", it has
  something that only goes down, and it ends with a gate that stays shut
- **Level:** an object, with a boat that somebody is aboard
- **It is not:** a bird, a battery, an hourglass, or anything that looks like a punishment

## States

| State in the app | What the lock does | What is written |
|---|---|---|
| All of it left | Full to the top mark. Lamps on, smoke from the chimney | The minutes, and "left today" |
| Some used | The water stands at that share, and the boat with it | The same |
| Nothing left | Empty. The boat sits at the bottom with its lamps out, behind shut gates | "0 min left today" |
| Before the hours begin | Full, with the lamps out | "Starts at 23:30" |
| Switched off | The gates stand open and there is no boat | "The gates are open", and a button to turn it on |
| Settings locked | A chain and a padlock hold the beam | "Locked until", and the date |
| No permission yet | The gates stand open and there is no boat | "No reading yet", why, and the button that fixes it |

## Medium

- **Made like:** a three-color linocut. Dark areas are left standing, and light is only ever cut out of them
- **Edge:** short straight runs that wander by about one point, from a fixed seed
- **Corner:** square, as cut
- **Light:** thin wedges, denser toward the sun or the moon
- **Fill:** flat ink
- **Moves like:** two inks that are slightly out of line and meet when a button is pressed. Water that takes its time
- **Sounds like:** wood. Low for a button going down, higher and quieter coming up, a tick for each step of a
  slider, and a knock when the boat is touched

## Inks

| Name | Job | Light | Dark | Contrast with its text |
|---|---|---|---|---|
| Paper | Page | `#F4EBD9` | `#131C17` | 12.5 and 13.8 |
| Quiet green | Quiet text on the page | `#4A5A4F` | `#AAB7A9` | 6.2 and 8.3 |
| Brick | The one main action | `#A83A26` | `#A83A26` | 5.4 |
| Bottle green | Water, other buttons, switches | `#1F4B3A` | `#9CC2A6` as text | 8.3 |
| Ochre | The second ink behind things, the sun, the lamps | `#E0A526` | `#E0A526` | Never behind text |

`ContrastTest` measures every pair.

## Type and space

- **Display face:** the phone's own serif, bold, with a hard ochre shade on the large figure. Nothing to license
- **Reading face:** the phone's own
- **Spacing steps:** 4, 8, 12, 16, 24, 32
- **Corner radius:** none

## Kept as it was

Everything in `usage/` and `data/`: what is counted, when it blocks, what may be changed while it is locked, and
what is stored. The app's id, its name and its permissions. All 47 tests the app came with
still pass. One thing is new in what it stores: whether its sounds are on.

## Stages

| Stage | Done | Notes |
|---|---|---|
| 1 See and audit | Yes | The signs are in [Danfe Watch, before and after](../danfe-watch#what-the-audit-found-in-010) |
| 2 Theme | Yes | No question was asked. Claude chose |
| 3 Foundation | Yes | Every string moved out of the code |
| 4 Layout and controls | Yes | The buttons for adding and subtracting became three sliders |
| 5 The living thing | Yes | Drafted in Python first, where a picture took seconds |
| 6 Touch and sound | Yes | |
| 7 Every other surface | Yes | The blocking screen, the question, the notification and the icon |
| 8 Check and show | Yes | The checklist found 8 spacing values, and words left in the notification's code. Both fixed |

## Not checked yet

Nobody has used this on a phone. Smoothness, battery, vibration and how the wood sounds are all open.

## Credits

Drawn in code for this example. It is built on Danfe Watch 0.1.0 by Animesh Dali, MIT.
