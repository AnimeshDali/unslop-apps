// What the one living thing in an app needs, whatever it is: a clock, small idle movements, and
// something that follows a value and settles.
// Input  is a function that draws the thing at one moment.
// Output is that drawing, moving while the app is in front, and still when Reduce Motion is on.
//
// The thing itself is not here on purpose. Draw it new for every app, as a function of its pose, and
// let the pose come from what the app knows.
//
// Usage:
//   LivingCanvas { context, size, seconds in myThing.draw(&context, size, pose, seconds) }
//       .frame(height: 300)
//       .accessibilityElement().accessibilityLabel("18 minutes left")
//
// From unslop-apps by Animesh Dali, https://github.com/AnimeshDali/unslop-apps, CC BY 4.0.
import SwiftUI

enum Living {

    // Function that gives a slow swell, for breathing, floating and glowing.
    // Variables:
    // seconds is the clock, and period how long one swell takes. 3 to 5 is calm.
    // Returns -1 to 1.
    static func breath(_ seconds: Double, period: Double = 4) -> Double {
        sin(seconds / period * 2 * .pi)
    }

    // Function that gives something short that happens now and then: a blink, a glance, a flicker, a drip.
    // Variables:
    // seconds is the clock. every is about how often, and lasts how long one takes.
    // seed tells two things apart, so that they never happen together.
    // Returns 0 most of the time, rising to 1 and back while it happens.
    static func nowAndThen(_ seconds: Double, every: Double = 4, lasts: Double = 0.16, seed: Int = 0) -> Double {
        let turn = (seconds / every).rounded(.down)
        let starts = scatter(Int(turn) * 31 + seed) * (every - lasts)
        let at = (seconds - turn * every - starts) / lasts
        return at <= 0 || at >= 1 ? 0 : sin(at * .pi)
    }

    // Function that gives a scattered value that is the same every time for the same number. Use it
    // for every small difference between leaves, bricks or feathers, so that they stay put.
    // Returns 0 to 1.
    static func scatter(_ n: Int) -> Double {
        var h = UInt32(truncatingIfNeeded: n) &* 374_761_393 &+ 668_265_263
        h = (h ^ (h >> 13)) &* 1_274_126_177
        return Double((h ^ (h >> 16)) & 0xFFFF) / 65_535
    }
}

// Something that follows a value the way a real thing would, and settles on it without swinging past.
// Usage: var level = Follower(value: 1); on every frame: level.move(toward: target, step: step)
struct Follower {
    var value: Double
    var quickness = 9.0
    private var speed = 0.0

    init(value: Double, quickness: Double = 9) {
        self.value = value
        self.quickness = quickness
    }

    // A frame that took longer than a twentieth of a second counts as that long, so nothing jumps
    // after a hitch.
    mutating func move(toward target: Double, step: Double) {
        let step = min(max(step, 0), 0.05)
        speed += (quickness * quickness * (target - value) - 2 * quickness * speed) * step
        value += speed * step
    }
}

// Draws the living thing. It stops while the app is not in front, and never starts when the user has
// asked for less movement.
struct LivingCanvas: View {
    let paint: (inout GraphicsContext, CGSize, Double) -> Void

    @Environment(\.accessibilityReduceMotion) private var reduceMotion
    @Environment(\.scenePhase) private var phase
    @State private var born = Date.now

    init(paint: @escaping (inout GraphicsContext, CGSize, Double) -> Void) {
        self.paint = paint
    }

    var body: some View {
        TimelineView(.animation(paused: reduceMotion || phase != .active)) { timeline in
            Canvas { context, size in
                paint(&context, size, reduceMotion ? 0 : timeline.date.timeIntervalSince(born))
            }
        }
    }
}
