package defpackage

import androidx.compose.runtime.MutableState

/**
 * Original jra/g1b/hra are the R8-renamed Compose runtime snapshot-state
 * implementation classes (rg.smali package). The app only uses the
 * MutableState contract: getValue/setValue via `.value`. lr7 is already mapped
 * to MutableState<Any?> in ComposeSdkTypes.kt, so jra is the same official
 * library contract and must not be re-declared as an app class.
 */
typealias jra = MutableState<Any?>
