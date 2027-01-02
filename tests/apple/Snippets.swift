// Uses every SwiftUI and UIKit name the Apple guide recommends, so that the compiler can say
// whether each one is real and takes the arguments the guide gives it. It is never run.
// Usage: see .github/workflows/check-apple.yml
import AVFAudio
import CoreMotion
import RealityKit
import SwiftUI
import WidgetKit

struct Guide: View {
    @Environment(\.accessibilityReduceMotion) private var reduceMotion
    @Environment(\.accessibilityReduceTransparency) private var reduceTransparency
    @Environment(\.dynamicTypeSize) private var typeSize
    @Environment(\.horizontalSizeClass) private var width
    @ScaledMetric(relativeTo: .body) private var mark = 24.0
    @FocusState private var focused: Bool
    @State private var on = false
    @State private var minutes = 30.0
    @State private var count = 1
    @State private var date = Date()
    @State private var color = Color.accentColor

    var body: some View {
        NavigationStack {
            Form {
                Section("Limits") {
                    Slider(value: $minutes, in: 0...120, step: 5)
                    Stepper("Count", value: $count)
                    Toggle("On", isOn: $on)
                    Picker("Which", selection: $count) { Text("One").tag(1) }.pickerStyle(.segmented)
                    DatePicker("When", selection: $date, displayedComponents: .hourAndMinute)
                    ColorPicker("Color", selection: $color)
                    TextField("Name", text: .constant("")).focused($focused)
                }
                colors
                type
                details
                motion
            }
            .navigationTitle("Today")
            .toolbar { Button("Add", systemImage: "plus") {} }
            .safeAreaInset(edge: .bottom) { Button("Save") {}.buttonStyle(.borderedProminent) }
            .sheet(isPresented: $on) { Text("Sheet").presentationDetents([.medium, .large]) }
        }
    }

    private var colors: some View {
        VStack(alignment: .leading, spacing: 12) {
            Text("a").foregroundStyle(.secondary).background(Color(.secondarySystemBackground))
            Text("b").foregroundStyle(Color(.tertiaryLabel)).background(Color(.systemGroupedBackground))
            Text(verbatim: "c").background(Color(.tertiarySystemBackground), in: .rect(cornerRadius: 16, style: .continuous))
            Rectangle().fill(Color(.separator)).frame(height: 1)
        }
        .padding()
        .scenePadding()
        .background { Color(.systemBackground).ignoresSafeArea() }
    }

    private var type: some View {
        ViewThatFits {
            Text("30").font(.custom("Georgia", size: 34, relativeTo: .largeTitle)).monospacedDigit()
            Text("30").font(.title2).fontDesign(.serif).fontWeight(.semibold)
            Text("30").font(.caption2).fontDesign(.rounded).lineLimit(typeSize.isAccessibilitySize ? nil : 2)
        }
    }

    private var details: some View {
        Group {
            Label("Locked", systemImage: "lock").labelStyle(.iconOnly).imageScale(.large)
                .symbolRenderingMode(.hierarchical)
                .frame(minWidth: 44, minHeight: 44).contentShape(.rect)
            Image(decorative: "picture").resizable().frame(width: mark, height: mark)
            Image(systemName: "circle").accessibilityHidden(true).symbolEffect(.bounce, value: on)
            Button("Hold") {}.buttonStyle(Pressed()).disabled(!on).hoverEffect().sensoryFeedback(.success, trigger: on)
            ContentUnavailableView("No apps yet", systemImage: "square.dashed", description: Text("Choose one to limit"))
            Text("Loading").redacted(reason: .placeholder)
            Text("30 min").accessibilityRepresentation { Slider(value: $minutes, in: 0...120) }
        }
    }

    private var motion: some View {
        Group {
            Text("\(count)").contentTransition(.numericText())
                .animation(reduceMotion ? nil : .smooth(duration: 0.3), value: count)
                .animation(.snappy(duration: 0.2), value: on)
            Color.clear.visualEffect { content, proxy in
                content.offset(y: proxy.frame(in: .scrollView).minY * 0.3)
            }
            ScrollView(.horizontal) {
                Text("x").scrollTransition { content, phase in
                    content.rotation3DEffect(.degrees(phase.value * 40), axis: (x: 0, y: 1, z: 0))
                }
            }
            TimelineView(.animation(paused: reduceMotion)) { _ in
                Canvas { context, size in
                    context.addFilter(.alphaThreshold(min: 0.5))
                    context.addFilter(.blur(radius: 8))
                    context.fill(Path(ellipseIn: CGRect(origin: .zero, size: size)), with: .color(.accentColor))
                    context.draw(context.resolve(Text("a").font(.body.monospaced())), at: .zero)
                }
            }
            Text("after").mask(alignment: .leading) { Rectangle().frame(width: 40) }
            Text("shader")
                .distortionEffect(ShaderLibrary.ripple(.float(1)), maxSampleOffset: .zero)
                .colorEffect(ShaderLibrary.dither(.float(1)))
            if #available(iOS 18.0, *) { RealityView { _ in } }
        }
    }
}

struct Pressed: ButtonStyle {
    @Environment(\.isEnabled) private var isEnabled
    func makeBody(configuration: Configuration) -> some View {
        configuration.label.opacity(!isEnabled ? 0.4 : configuration.isPressed ? 0.7 : 1)
    }
}

@available(iOS 26.0, *)
struct Glass: View {
    var body: some View {
        GlassEffectContainer(spacing: 20) {
            Text("a").glassEffect()
            ConcentricRectangle()
        }
    }
}

@available(iOS 16.0, *)
@MainActor func picture() -> UIImage? { ImageRenderer(content: Text("a")).uiImage }

let tilt = CMMotionManager()

struct Touch: View {
    @SceneStorage("angle") private var angle = 0.0
    @State private var from = UnitPoint.center

    var body: some View {
        Text("a").rotationEffect(.degrees(angle)).offset(x: 20)
            .gesture(MagnifyGesture().onChanged { from = $0.startAnchor })
    }
}

struct OnTheHomeScreen: View {
    @Environment(\.widgetRenderingMode) private var mode

    var body: some View {
        Text(mode == .fullColor ? "a" : "b").containerBackground(for: .widget) { Color.accentColor }
    }
}

func quiet() throws { try AVAudioSession.sharedInstance().setCategory(.ambient) }
