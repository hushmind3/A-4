package defpackage

import com.pickle.client.secure.SecureBridgeError
import kotlin.Function3
/**
 * Direct Kotlin transcription of src/sources/defpackage/a91.java.
 * Original branch selection, result values, exceptions and call sequence are preserved.
 */
class a91(
    arity: Int,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val unit = Unit
        val three = 3
        val continuation = third as lc3<*>
        return when (a) {
            0 -> {
                a91(three, continuation, 0).invokeSuspend(unit)
                unit
            }
            1 -> {
                (second as b28).a
                a91(three, continuation, 1).invokeSuspend(unit)
                unit
            }
            2 -> {
                (second as Number).toFloat()
                a91(three, continuation, 2).invokeSuspend(unit)
                unit
            }
            3 -> {
                a91(three, continuation, three).invokeSuspend(unit)
                throw NullPointerException()
            }
            4 -> a91(three, continuation, 4).invokeSuspend(unit)
            5 -> a91(three, continuation, 5).invokeSuspend(unit)
            6 -> a91(three, continuation, 6).invokeSuspend(unit)
            7 -> a91(three, continuation, 7).invokeSuspend(unit)
            8 -> a91(three, continuation, 8).invokeSuspend(unit)
            9 -> a91(three, continuation, 9).invokeSuspend(unit)
            10 -> a91(three, continuation, 10).invokeSuspend(unit)
            11 -> a91(three, continuation, 11).invokeSuspend(unit)
            12 -> a91(three, continuation, 12).invokeSuspend(unit)
            else -> {
                (second as b28).a
                a91(three, continuation, 13).invokeSuspend(unit)
                unit
            }
        }
    }

    override fun invokeSuspend(result: Any?): Any? {
        val unit = Unit
        return when (a) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                unit
            }
            1 -> {
                CoroutineResultAbi.throwOnFailure(result)
                unit
            }
            2 -> {
                CoroutineResultAbi.throwOnFailure(result)
                unit
            }
            3 -> {
                CoroutineResultAbi.throwOnFailure(result)
                throw IllegalStateException("not_available: 마운트 문맥에 화면 데이터 조회가 없다")
            }
            4 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            5 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            6 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            7 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            8 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            9 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            10 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            11 -> {
                CoroutineResultAbi.throwOnFailure(result)
                nz9.c
            }
            12 -> {
                CoroutineResultAbi.throwOnFailure(result)
                Result.failure<Any?>(SecureBridgeError("cancelled", ""))
            }
            else -> {
                CoroutineResultAbi.throwOnFailure(result)
                unit
            }
        }
    }
}
