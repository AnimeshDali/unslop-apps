# Widgets, and anything that leaves the app

Read this when a part of the app lives outside it: a home screen widget, a window that floats, a Live
Activity. People look at it far more often than at the app, on a background you did not choose, among
things they arranged themselves. "Ours" means the game this was learned on,
[Under the Eaves](https://github.com/AnimeshDali/Under-the-Eaves-Public-Repo).

## What a widget can do

Design for these limits first. A widget drawn like an app screen has to be drawn again.

| | Android | iPhone and iPad |
|---|---|---|
| **Shows** | Views from a fixed list. [No custom views](https://developer.android.com/develop/ui/views/appwidgets), so a 3D scene or a chart arrives as a picture | SwiftUI views, prepared ahead as a [timeline](https://developer.apple.com/documentation/widgetkit/keeping-a-widget-up-to-date) |
| **Moves** | Little. A `ViewFlipper` can turn pictures into a short loop | Only when its content changes, for [two seconds at most](https://developer.apple.com/documentation/widgetkit/animating-data-updates-in-widgets-and-live-activities) |
| **Hears** | [A touch and a vertical swipe](https://developer.android.com/develop/ui/views/appwidgets/overview). Sideways belongs to the home screen | A tap, and from iOS 17 [buttons and toggles](https://developer.apple.com/documentation/widgetkit/adding-interactivity-to-widgets-and-live-activities) |
| **Updates** | Keep it rare, for the battery | About [40 to 70 times a day](https://developer.apple.com/documentation/widgetkit/keeping-a-widget-up-to-date) when people look at it often |
| **Limit** | All its pictures together may take the screen's width × height × 6 bytes. An app that targets Android 17 and goes over gets [an error](https://developer.android.com/about/versions/17/behavior-changes-17) | |
| **Is added** | By hand, or the app asks with `requestPinAppWidget`, if `isRequestPinAppWidgetSupported` says it can | By hand, from the gallery |

## Signs

- The stock template, or a shrunken screen → one thing, in the app's own palette and type
- Something that only makes sense when it moves, frozen → a still picture that works by itself, and a
  short loop on top where the phone allows it. Ours has 48 small pictures in 10 seconds
- The angle, size or page people chose goes back to the start → write it down the moment they let go, and
  read it back when the widget wakes
- It follows people into other apps → it stays where it was put. On a computer it lies under other
  windows, unless it was pinned on top
- The app drops people on an empty home screen while it still works → wait inside the app with visible
  progress, and leave when the widget is ready
- Nothing happens for a while after a tap → a small ring at once, in the same place
- Two or three kinds of export with names nobody knows → one button
- A bigger button that does nothing at the edge → say why. Only the home screen can give a widget more
  room, so tell people to press and hold it, then pull its edges
- Touches near it go nowhere → keep the area that hears them close to what can be seen
- A default preview in the list of widgets → a real picture of it, and one line that starts with a verb
- On an iPhone, a widget that only works in full color → check `widgetRenderingMode` and give it a
  `containerBackground(for: .widget)` that can be taken away

## When it has to be alive

A widget cannot be turned with a finger. If that is the point of the app, let a tap wake a live version in
the same place, and a tap beside it put it back.

- **It looks the same in both states.** The live one starts exactly where the picture was.
- **It sleeps by itself.** Ours goes back after 45 seconds without a touch.
- **Explain the permission just before asking for it.** On Android, drawing over other apps is a switch in
  the phone's settings, so show one card that says what it is for, then open the right page.
- **Google Play wants to see it.** A service that keeps such a window running has to be
  [declared, explained and shown in a video](https://support.google.com/googleplay/android-developer/answer/13392821?hl=en).
- **On an iPhone this is not possible.** Open the app at the right place instead.

## Check

- On a light and a dark wallpaper, and a busy one
- At the smallest and the largest size, and on the second page of the home screen
- After a restart of the phone, and after the system has closed the app
- With another app opened over it
- On Android, `adb shell dumpsys appwidget` shows how much memory its pictures take
- On a real phone, for warmth and battery. An emulator shows neither

---

Written by Animesh Dali for this app version of [unslop](https://github.com/heydamir/unslop).
[CC BY 4.0](https://creativecommons.org/licenses/by/4.0/), like the rest.
