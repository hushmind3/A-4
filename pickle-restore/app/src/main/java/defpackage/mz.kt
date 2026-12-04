package defpackage

import com.pickle.client.protocol.session.a as SessionApi
import kotlin.jvm.internal.FunctionReferenceImpl

/** Original mz.java and o10.smali allocation: bound authorizeRoom reference. */
class mz(arity: Int, flags: Int, owner: Class<*>, receiver: Any?, name: String, signature: String) :
    FunctionReferenceImpl(arity, receiver, owner, name, signature, flags),
    Function5<Any?, Any?, Any?, Any?, Any?, Any?> {
    override fun invoke(first: Any?, second: Any?, third: Any?, fourth: Any?, fifth: Any?): Any? =
        (boundReceiver as SessionApi).a(first as String?, second as String?, third as String?,
            (fourth as Number).toLong(), fifth as lc3<*>)
}
