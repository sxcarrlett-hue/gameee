package com.example.ui.components

import android.media.AudioManager
import android.media.ToneGenerator

object SoundEffects {
    private var toneGenerator: ToneGenerator? = null

    init {
        try {
            toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 80)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playCorrect() {
        try {
            // Play a pleasant double high tone
            toneGenerator?.startTone(ToneGenerator.TONE_PROP_ACK, 200)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playIncorrect() {
        try {
            // Play a low beep tone
            toneGenerator?.startTone(ToneGenerator.TONE_CDMA_LOW_L, 300)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
