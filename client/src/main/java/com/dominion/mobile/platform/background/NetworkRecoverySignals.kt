package com.dominion.mobile.platform.background

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.conflate

fun networkRecoverySignals(context:Context)=callbackFlow<Unit>{
    val manager=context.applicationContext.getSystemService(ConnectivityManager::class.java)
    val callback=object:ConnectivityManager.NetworkCallback(){
        override fun onAvailable(network:Network){trySend(Unit)}
        override fun onCapabilitiesChanged(network:Network,caps:NetworkCapabilities){
            if(caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED))trySend(Unit)
        }
    }
    try{manager.registerDefaultNetworkCallback(callback)}
    catch(_:Exception){close();return@callbackFlow}
    awaitClose{runCatching{manager.unregisterNetworkCallback(callback)}}
}.conflate()
