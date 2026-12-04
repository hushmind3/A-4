package defpackage

import java.util.ArrayList
import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.mutableIntStateOf

/**
 * Original: src/sources/defpackage/mk4.java (classes.dex).
 *
 * R8 merged an event listener registry (a/b) with the app's slot-notification
 * list (c/d/e). Only the app-facing constructor and `c` have active callers
 * (hr1); the library registry members are not ported.
 */
class mk4(i: Int) {
    @JvmField
    val a: ArrayList<Any?> = when (i) {
        1 -> ArrayList(1)
        else -> ArrayList()
    }

    /** Original mk4.c: notify every registered slot listener by name. */
    fun c(str: String) {
        val iterator = a.iterator()
        while (iterator.hasNext()) {
            val next = iterator.next()
            val map = (next as wm2).a
            val value = map[str]
            if (value != null) {
                (value as MutableIntState).let { it.intValue += 1 }
            }
        }
    }

    /** Original mk4.a: register a listener once. */
    fun a(listener: wm2) {
        if (!a.contains(listener)) a.add(listener)
    }

    /** Original mk4.d: observe the named slot, allocating its counter on first read. */
    fun d(str: String) {
        for (listener in a) {
            val map = (listener as wm2).a
            var state = map[str]
            if (state == null) {
                state = mutableIntStateOf(0)
                map[str] = state
            }
            (state as MutableIntState).intValue
        }
    }

    /** Original mk4.e: increment every observed slot. */
    fun e() {
        for (listener in a) {
            for (state in (listener as wm2).a.values) {
                (state as MutableIntState).let { it.intValue += 1 }
            }
        }
    }
}
