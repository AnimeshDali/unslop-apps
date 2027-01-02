// A press that can be seen, heard and felt, with nothing drawn yet.
// Input  is a view that draws the button at any moment of the press.
// Output is a button style that works with a finger, a keyboard, VoiceOver and Switch Control, because
// the button underneath is an ordinary SwiftUI Button.
//
// This file has no style on purpose. `paint` draws the button in the app's own art style: a block
// that sinks, a stamp that lines up, a key that tilts, a page corner that lifts. Write that part new
// for every app.
//
// Usage:
//   Button("Lock") { lock() }
//       .buttonStyle(Pressable(
//           travel: { down in CGSize(width: 0, height: down * 6) },   // what is written goes with it
//           onDown: { speaker.play(...) }, onUp: { speaker.play(...) }
//       ) { down in MyBlock(down: down) })        // down: 0 at rest, 1 pressed, a little below 0 as it springs
//
// From unslop-apps by Animesh Dali, https://github.com/AnimeshDali/unslop-apps, CC BY 4.0.
import SwiftUI

struct Pressable<Paint: View>: ButtonStyle {
    var travel: (Double) -> CGSize = { _ in .zero }
    var onDown: () -> Void = {}
    var onUp: () -> Void = {}
    @ViewBuilder var paint: (Double) -> Paint

    func makeBody(configuration: Configuration) -> some View {
        Pressed(style: self, configuration: configuration)
    }

    // The button while it is being pressed. It is a view of its own so that it can remember.
    private struct Pressed: View {
        let style: Pressable
        let configuration: Configuration

        // The shortest a press is shown for. A quick tap is over before the eye has seen it go down.
        private static var leastDown: Duration { .milliseconds(75) }

        @Environment(\.accessibilityReduceMotion) private var reduceMotion
        @Environment(\.isEnabled) private var isEnabled
        @State private var down = 0.0
        @State private var since = ContinuousClock.now

        var body: some View {
            // One that cannot be pressed is drawn as already down. Say why beside it.
            Drawn(down: isEnabled ? down : 1, travel: style.travel, paint: style.paint, label: configuration.label)
                .frame(minWidth: 44, minHeight: 44)
                .contentShape(.rect)
                .sensoryFeedback(trigger: configuration.isPressed) { _, pressed in
                    pressed ? .impact(weight: .light) : .selection
                }
                .onChange(of: configuration.isPressed) { _, pressed in
                    if pressed { press() } else { letGo() }
                }
        }

        private func press() {
            since = .now
            style.onDown()
            withAnimation(.easeOut(duration: 0.045)) { down = 1 }
        }

        private func letGo() {
            let left = Self.leastDown - (ContinuousClock.now - since)
            Task { @MainActor in
                if left > .zero { try? await Task.sleep(for: left) }
                // Pressed again in the meantime, so it stays down.
                guard !configuration.isPressed else { return }
                style.onUp()
                // With Reduce Motion on it goes back without the spring.
                withAnimation(reduceMotion ? nil : .spring(response: 0.28, dampingFraction: 0.45)) { down = 0 }
            }
        }
    }

    // Draws every step between up and down, so that the art can change shape and not only move.
    private struct Drawn: View, Animatable {
        var down: Double
        let travel: (Double) -> CGSize
        let paint: (Double) -> Paint
        let label: ButtonStyleConfiguration.Label

        var animatableData: Double {
            get { down }
            set { down = newValue }
        }

        var body: some View {
            label
                .offset(travel(down))
                .background { paint(down) }
        }
    }
}
