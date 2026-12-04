package defpackage

import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job

/**
 * Original zye.java coroutine-scope creation and active-state check.
 * Real CoroutineScope(context) inserts a Job only when no existing Job exists.
 */
object zye {
    @JvmStatic fun a(context: CoroutineContext): CoroutineScope = CoroutineScope(context)

    @JvmStatic fun h(scope: CoroutineScope): Boolean =
        scope.coroutineContext[Job]?.isActive ?: true
}
