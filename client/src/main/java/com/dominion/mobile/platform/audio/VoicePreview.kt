package com.dominion.mobile.platform.audio

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.dominion.mobile.DominionApplication
import com.dominion.mobile.data.model.Lang
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/** Preview uses the same operator preset binding and synthesis model as calls. */
@Composable
fun rememberVoicePreview(lang:Lang):(String,()->Unit)->Unit {
    val context=LocalContext.current.applicationContext
    val container=remember(context){(context as DominionApplication).container}
    val scope=rememberCoroutineScope()
    var playback by remember { mutableStateOf<Job?>(null) }
    DisposableEffect(context){onDispose{playback?.cancel()}}
    return {preset,onFailure->
        playback?.cancel()
        playback=scope.launch {
            try{
                check(container.repository.state.value.call==null)
                val audio=container.cloudAccount.previewVoice(preset,if(lang==Lang.KO)"ko" else "en")
                check(container.repository.state.value.call==null)
                CloudVoicePlayback.play(context,audio)
            }catch(cancelled:CancellationException){throw cancelled}
            catch(_:Exception){onFailure()}
        }
    }
}
