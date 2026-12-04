package defpackage

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector1D
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.MutableLongState

// Original lr7: MutableState (r0b getter, setter and component1/2).
// Original lq7: primitive long snapshot state, including boxed State<Long> access.
// Original ur: the official Float Animatable used for surface fade animation.
// Use the SDK's actual snapshot state implementations, not synthetic substitutes.
typealias lr7 = MutableState<Any?>
typealias lq7 = MutableLongState
typealias ur = Animatable<Float, AnimationVector1D>
