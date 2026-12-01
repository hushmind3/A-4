package com.dominion.mobile.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

/** Shared lifecycle guard for mobile sessions. */
@Composable
internal fun StopOnBackground(onStop: () -> Unit) {
    val owner=LocalLifecycleOwner.current
    val latest=rememberUpdatedState(onStop)
    DisposableEffect(owner){
        val observer=LifecycleEventObserver { _,event ->
            if(event==Lifecycle.Event.ON_STOP)latest.value()
        }
        owner.lifecycle.addObserver(observer)
        onDispose{owner.lifecycle.removeObserver(observer)}
    }
}
