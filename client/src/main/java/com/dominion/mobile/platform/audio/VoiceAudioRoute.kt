package com.dominion.mobile.platform.audio

import android.content.Context
import android.media.AudioDeviceInfo
import android.media.AudioManager

/** A foreground voice conversation owns this route; LiveKit owns its own route.
 * Never change the global music volume. Release the communication-device request
 * when the screen stops so subsequent calls retain their normal routing. */
internal class VoiceAudioRoute(context: Context) : AutoCloseable {
    private val manager=context.getSystemService(AudioManager::class.java)
    private val previousMode=manager.mode
    private var owned=false
    private var requested:AudioDeviceInfo?=null
    val speaker get()=manager.communicationDevice?.type==AudioDeviceInfo.TYPE_BUILTIN_SPEAKER
    fun selectSpeaker(enable:Boolean):Boolean {
        manager.mode=AudioManager.MODE_IN_COMMUNICATION
        owned=true
        val devices=manager.availableCommunicationDevices
        val target=if(enable)devices.firstOrNull{it.type==AudioDeviceInfo.TYPE_BUILTIN_SPEAKER}
            else devices.firstOrNull{it.type==AudioDeviceInfo.TYPE_BUILTIN_EARPIECE}
                ?:devices.firstOrNull{it.type in setOf(AudioDeviceInfo.TYPE_BLUETOOTH_SCO,
                    AudioDeviceInfo.TYPE_BLE_HEADSET,AudioDeviceInfo.TYPE_WIRED_HEADSET,AudioDeviceInfo.TYPE_USB_HEADSET)}
        if(target==null)return false
        return manager.setCommunicationDevice(target).also{if(it)requested=target}
    }
    override fun close(){
        if(!owned)return
        if(manager.communicationDevice?.id==requested?.id)manager.clearCommunicationDevice()
        if(manager.mode==AudioManager.MODE_IN_COMMUNICATION)manager.mode=previousMode
        requested=null;owned=false
    }
}
