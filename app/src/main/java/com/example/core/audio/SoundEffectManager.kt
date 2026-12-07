package com.example.core.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

interface GameAudioPlayer {
    var isEnabled: Boolean
    fun playTap()
    fun playGentleWrong()
    fun playUnlock()
    fun playVictory()
}

class SoundEffectManager : GameAudioPlayer {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @Volatile
    override var isEnabled: Boolean = true

    override fun playTap() = playChord(listOf(620.0), durationMs = 65, volume = 0.22f)

    override fun playGentleWrong() = playSequence(listOf(320.0 to 70, 260.0 to 90), volume = 0.22f)

    override fun playUnlock() = playSequence(listOf(523.25 to 70, 659.25 to 70, 783.99 to 120), volume = 0.28f)

    override fun playVictory() = playSequence(
        listOf(523.25 to 85, 659.25 to 85, 783.99 to 85, 1046.5 to 230),
        volume = 0.34f
    )

    private fun playChord(frequencies: List<Double>, durationMs: Int, volume: Float) {
        if (!isEnabled) return
        scope.launch {
            runCatching {
                val sampleRate = 22050
                val count = (sampleRate * durationMs) / 1000
                val samples = ShortArray(count)
                for (i in 0 until count) {
                    val t = i.toDouble() / sampleRate
                    val env = exp(-4.5 * i.toDouble() / count)
                    var sum = 0.0
                    for (f in frequencies) {
                        sum += sin(2.0 * PI * f * t)
                    }
                    val normalized = (sum / frequencies.size) * env * volume
                    samples[i] = (normalized * Short.MAX_VALUE).toInt().coerceIn(
                        Short.MIN_VALUE.toInt(),
                        Short.MAX_VALUE.toInt()
                    ).toShort()
                }
                emitPcm(samples, sampleRate)
            }
        }
    }

    private fun playSequence(notes: List<Pair<Double, Int>>, volume: Float) {
        if (!isEnabled) return
        scope.launch {
            runCatching {
                val sampleRate = 22050
                val totalSamples = notes.sumOf { (sampleRate * it.second) / 1000 }
                val samples = ShortArray(totalSamples)
                var offset = 0
                for ((freq, ms) in notes) {
                    val count = (sampleRate * ms) / 1000
                    for (i in 0 until count) {
                        val t = i.toDouble() / sampleRate
                        val env = exp(-4.0 * i.toDouble() / count)
                        val v = sin(2.0 * PI * freq * t) * env * volume
                        samples[offset + i] = (v * Short.MAX_VALUE).toInt().coerceIn(
                            Short.MIN_VALUE.toInt(),
                            Short.MAX_VALUE.toInt()
                        ).toShort()
                    }
                    offset += count
                }
                emitPcm(samples, sampleRate)
            }
        }
    }

    private fun emitPcm(samples: ShortArray, sampleRate: Int) {
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        val bufferBytes = maxOf(minBuf, samples.size * 2)
        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setTransferMode(AudioTrack.MODE_STATIC)
            .setBufferSizeInBytes(bufferBytes)
            .build()
        try {
            track.write(samples, 0, samples.size)
            track.play()
            val sleepMs = (samples.size * 1000L / sampleRate) + 40L
            Thread.sleep(sleepMs)
        } finally {
            runCatching {
                track.stop()
                track.release()
            }
        }
    }
}
