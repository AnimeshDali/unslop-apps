// Small sounds made of arithmetic, so there is no recording to license and no file to ship.
// Input  is what is struck, how hard, and how high it rings.
// Output is the sound, unless the user has switched sounds off or the phone is silent.
//
// Choose the material that the app's theme is made of. A few notes start together and die away, each
// at its own speed, with a little scratch at the front. That is most of what tells wood from glass.
//
// Nobody has listened to what you make here until a person has. Ask the user to.
//
// Usage:
//   let speaker = Speaker()
//   speaker.play(Struck(.wood))                              // a button going down
//   speaker.play(Struck(.wood, pitch: 2.2, level: 0.15))     // and coming back up
//
// From unslop-apps by Animesh Dali, https://github.com/AnimeshDali/unslop-apps, CC BY 4.0.
import AVFAudio

// What is struck. Each note is a pitch and the seconds it takes to die away to about a third, and
// scratch is how much noise there is at the front.
enum Material: Hashable {
    case wood, paper, felt, clay, glass, metal, water

    var scratch: Double {
        switch self {
        case .wood: 0.30
        case .paper: 0.90
        case .felt: 0.12
        case .clay: 0.20
        case .glass: 0.08
        case .metal: 0.25
        case .water: 0.03
        }
    }

    var notes: [(pitch: Double, dies: Double)] {
        switch self {
        case .wood: [(235, 0.016), (690, 0.010), (1_350, 0.005)]
        case .paper: [(320, 0.006), (1_900, 0.004)]
        case .felt: [(190, 0.030), (410, 0.014)]
        case .clay: [(410, 0.030), (980, 0.018), (1_720, 0.009)]
        case .glass: [(1_180, 0.090), (2_790, 0.060), (4_630, 0.030)]
        case .metal: [(910, 0.060), (2_130, 0.045), (3_370, 0.030), (5_210, 0.016)]
        case .water: [(520, 0.028), (1_060, 0.020)]
        }
    }
}

// One sound. pitch makes the thing smaller above 1 and bigger below it. level is the loudest moment,
// as a share of the most there is, and a button stays well under half.
struct Struck: Hashable {
    var material: Material
    var pitch: Double
    var level: Double

    init(_ material: Material, pitch: Double = 1, level: Double = 0.28) {
        self.material = material
        self.pitch = pitch
        self.level = level
    }
}

enum Noises {

    // Function that makes one sound.
    // Variables:
    // struck is which one, and rate how many samples there are to a second.
    // Returns the samples, silent at both ends so that it never pops.
    static func samples(_ struck: Struck, rate: Double) -> [Float] {
        let notes = struck.material.notes
        let seconds = (notes.map(\.dies).max() ?? 0) * 6 + 0.01
        let count = Int(seconds * rate)
        var wave = [Double](repeating: 0, count: count)
        for i in wave.indices {
            let t = Double(i) / rate
            // A drop of water slides up as it closes. Everything else keeps its pitch.
            let slide = struck.material == .water ? 1 + 9 * t : 1
            var sum = struck.material.scratch * (Living.scatter(i) * 2 - 1) * exp(-t / 0.003)
            for (k, note) in notes.enumerated() {
                let ring = sin(2 * .pi * note.pitch * struck.pitch * slide * t)
                sum += ring * exp(-t / note.dies) / (1 + 0.5 * Double(k))
            }
            wave[i] = sum * min(1, t / 0.0009) * min(1, Double(count - 1 - i) / (0.004 * rate))
        }
        let loudest = wave.map(abs).max() ?? 1
        return wave.map { Float($0 / loudest * struck.level) }
    }
}

// Plays them. Keep one for the whole app.
@MainActor
final class Speaker {

    // Whether the user has sounds switched on in the app.
    var on = true

    private let engine = AVAudioEngine()
    private let player = AVAudioPlayerNode()
    private let speed = AVAudioUnitVarispeed()
    private let format = AVAudioFormat(standardFormatWithSampleRate: 44_100, channels: 1)
    private var ready: [Struck: AVAudioPCMBuffer] = [:]

    init() {
        engine.attach(player)
        engine.attach(speed)
        engine.connect(player, to: speed, format: format)
        engine.connect(speed, to: engine.mainMixerNode, format: format)
    }

    func play(_ struck: Struck) {
        guard on, let sound = ready[struck] ?? load(struck) else { return }
        ready[struck] = sound
        do {
            if !engine.isRunning {
                // Ambient keeps quiet when the phone is silent, and never stops the user's music.
                try AVAudioSession.sharedInstance().setCategory(.ambient)
                try engine.start()
            }
        } catch {
            // A noise is never worth stopping the app for.
            return
        }
        // Never quite the same twice.
        speed.rate = Float.random(in: 0.97...1.03)
        player.scheduleBuffer(sound, at: nil, options: .interrupts)
        player.play()
    }

    private func load(_ struck: Struck) -> AVAudioPCMBuffer? {
        guard let format else { return nil }
        let samples = Noises.samples(struck, rate: format.sampleRate)
        guard let buffer = AVAudioPCMBuffer(pcmFormat: format, frameCapacity: AVAudioFrameCount(samples.count)),
              let channel = buffer.floatChannelData?[0] else { return nil }
        buffer.frameLength = AVAudioFrameCount(samples.count)
        for (i, sample) in samples.enumerated() { channel[i] = sample }
        return buffer
    }
}
