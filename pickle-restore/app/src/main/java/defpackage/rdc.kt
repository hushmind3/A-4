package defpackage

import androidx.compose.runtime.mutableStateOf

// Source: src/sources/defpackage/rdc.java — Compose night-mode state.
abstract class rdc {
    companion object {
        @JvmField val a: lr7 = mutableStateOf<Any?>(false)

        @JvmStatic fun a(): Boolean = a.value as Boolean

        @JvmStatic fun b(light: Long, dark: Long): Long =
            if (a()) dark else light
    }
}
