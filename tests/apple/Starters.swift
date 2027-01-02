// Uses the starter files for iPhone the way their comments say to, so that the compiler can say
// whether that works. It is never run.
// Usage: see .github/workflows/check-apple.yml
import SwiftUI

struct Starters: View {
    @State private var speaker = Speaker()
    @State private var level = Follower(value: 1)

    var body: some View {
        VStack {
            LivingCanvas { context, size, seconds in
                let lift = Living.breath(seconds) * 4 + Living.nowAndThen(seconds, every: 6, seed: 2)
                let box = CGRect(x: 0, y: lift, width: size.width * level.value, height: size.height)
                context.fill(Path(box), with: .color(.brown))
            }
            .frame(height: 300)
            .accessibilityElement()
            .accessibilityLabel("18 minutes left")
            Button("Lock") { level.move(toward: 0, step: 0.016) }
                .buttonStyle(Pressable(
                    travel: { down in CGSize(width: 0, height: down * 6) },
                    onDown: { speaker.play(Struck(.wood)) },
                    onUp: { speaker.play(Struck(.wood, pitch: 2.2, level: 0.15)) }
                ) { down in
                    Rectangle().fill(.brown).offset(y: down * 6)
                })
        }
    }
}
