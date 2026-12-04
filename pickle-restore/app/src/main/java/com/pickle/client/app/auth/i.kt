package com.pickle.client.app.auth

import android.content.Context
import android.util.Log
import com.kakao.sdk.common.KakaoSdk
import defpackage.a47
import defpackage.mda
import defpackage.u47

// Source: src/sources/com/pickle/client/app/auth/i.java
// PARTIAL: identity sign-in coroutine a(Activity, mc3) is missing in JADX.
class i(context: Context, environment: mda, @JvmField val a: u47, @JvmField val b: a47) {
    companion object {
        @Volatile @JvmField var d: String? = null

        init {
            a47.f
        }
    }

    @JvmField val c: Boolean

    init {
        val key = h.a(environment)
        if (key == null) {
            c = false
        } else {
            val appContext = context.applicationContext
            if (d != key) {
                KakaoSdk.init(appContext, key, "kakao" + key)
                d = key
                Log.i("KakaoSignInFlow", "kakao_sdk_init")
            }
            c = true
        }
    }
}
