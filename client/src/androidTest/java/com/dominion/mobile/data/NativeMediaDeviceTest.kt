package com.dominion.mobile.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.dominion.mobile.platform.audio.EngineVoiceAudio
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NativeMediaDeviceTest {
    /** Exercise real Android MediaPlayer, not just the WAV parser. */
    @Test fun wavPlaybackCompletesAndReportsActualPosition() {
        val context=ApplicationProvider.getApplicationContext<Context>()
        val samples=ShortArray(WaveAudio.SAMPLE_RATE){i->
            (kotlin.math.sin(2.0*Math.PI*440*i/WaveAudio.SAMPLE_RATE)*2000).toInt().toShort()
        }
        val positions=mutableListOf<Int>()
        val levels=mutableListOf<Float>()
        runBlocking {
            withTimeout(15000L){
                EngineVoiceAudio.play(context,WaveAudio.mono16(samples),communication=true,
                    existingCallFocus=true,onPositionMs={positions.add(it)},onSpeechLevel={levels.add(it)})
            }
        }
        assertTrue(positions.any{it>=100})
        assertEquals(-1,positions.last())
        assertTrue(levels.any{it>0f})
        assertEquals(0f,levels.last(),0f)
    }

}
