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
//   val speaker = Speaker(context)
//   speaker.play(Struck(Material.WOOD))                                 // a button going down
//   speaker.play(Struck(Material.WOOD, pitch = 2.2, level = 0.15))      // and coming back up
//   speaker.close()
//
// From unslop-apps by Animesh Dali, https://github.com/AnimeshDali/unslop-apps, CC BY 4.0.
package your.app.ui

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

// What is struck. Each note is a pitch and the seconds it takes to die away to about a third, and
// scratch is how much noise there is at the front.
enum class Material(val scratch: Double, vararg val notes: Pair<Double, Double>) {
    WOOD(0.30, 235.0 to 0.016, 690.0 to 0.010, 1_350.0 to 0.005),
    PAPER(0.90, 320.0 to 0.006, 1_900.0 to 0.004),
    FELT(0.12, 190.0 to 0.030, 410.0 to 0.014),
    CLAY(0.20, 410.0 to 0.030, 980.0 to 0.018, 1_720.0 to 0.009),
    GLASS(0.08, 1_180.0 to 0.090, 2_790.0 to 0.060, 4_630.0 to 0.030),
    METAL(0.25, 910.0 to 0.060, 2_130.0 to 0.045, 3_370.0 to 0.030, 5_210.0 to 0.016),
    WATER(0.03, 520.0 to 0.028, 1_060.0 to 0.020),
}

// One sound. pitch makes the thing smaller above 1 and bigger below it. level is the loudest moment,
// as a share of the most there is, and a button stays well under half.
data class Struck(val material: Material, val pitch: Double = 1.0, val level: Double = 0.28)

object Noises {

    // Function that makes one sound.
    // Variables:
    // struck is which one, and rate how many samples there are to a second.
    // Returns the samples, silent at both ends so that it never pops.
    fun samples(struck: Struck, rate: Int): ShortArray {
        val notes = struck.material.notes
        val seconds = notes.maxOf { it.second } * 6.0 + 0.01
        val count = (seconds * rate).toInt()
        val wave = DoubleArray(count) { i ->
            val t = i / rate.toDouble()
            val rise = min(1.0, t / 0.0009)
            var sum = 0.0
            notes.forEachIndexed { k, (pitch, dies) ->
                // A drop of water slides up as it closes. Everything else keeps its pitch.
                val slide = if (struck.material == Material.WATER) 1.0 + 9.0 * t else 1.0
                sum += sin(2.0 * PI * pitch * struck.pitch * slide * t) * exp(-t / dies) / (1.0 + 0.5 * k)
            }
            sum += struck.material.scratch * (Living.scatter(i) * 2.0 - 1.0) * exp(-t / 0.003)
            sum * rise * min(1.0, (count - 1 - i) / (0.004 * rate))
        }
        val loudest = wave.maxOf { abs(it) }
        return ShortArray(count) { (wave[it] / loudest * struck.level * Short.MAX_VALUE).toInt().toShort() }
    }
}

// Plays them. Make one for a screen and close it with the screen.
class Speaker(context: Context) {

    // Whether the user has sounds switched on in the app.
    var on = true

    private val audio = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val tracks = HashMap<Struck, AudioTrack>()

    fun play(struck: Struck) {
        if (!on || audio.ringerMode != AudioManager.RINGER_MODE_NORMAL) return
        try {
            val track = tracks.getOrPut(struck) { load(struck) }
            if (track.state != AudioTrack.STATE_INITIALIZED) return
            if (track.playState != AudioTrack.PLAYSTATE_STOPPED) track.stop()
            track.reloadStaticData()
            // Never quite the same twice.
            track.playbackRate = (RATE * (0.97 + 0.06 * Random.nextDouble())).toInt()
            track.play()
        } catch (e: IllegalStateException) {
            // A noise is never worth stopping the app for.
        } catch (e: UnsupportedOperationException) {
            // This phone has no sound at all, which comes to the same thing.
        }
    }

    fun close() {
        tracks.values.forEach { it.release() }
        tracks.clear()
    }

    private fun load(struck: Struck): AudioTrack {
        val samples = Noises.samples(struck, RATE)
        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build(),
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(RATE)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build(),
            )
            .setTransferMode(AudioTrack.MODE_STATIC)
            .setBufferSizeInBytes(samples.size * 2)
            .build()
        track.write(samples, 0, samples.size)
        return track
    }

    private companion object {
        const val RATE = 44_100
    }
}
