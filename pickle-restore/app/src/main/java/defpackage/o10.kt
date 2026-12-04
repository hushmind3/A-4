package defpackage

import androidx.compose.runtime.internal.ComposableLambda as p03

import android.app.Application
import android.app.NotificationManager
import java.io.File
import java.util.LinkedHashMap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import okhttp3.HttpUrl
import okhttp3.Request

/**
 * Original src/sources/defpackage/o10.java, app-owned part only.
 *
 * o10 is a 70,967-line R8-merged class. This file restores only members that
 * active app sources reach, plus the constructor assignments those members
 * require. Library-merged fields, library cases and the remaining app wiring
 * are intentionally absent.
 */
@OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
class o10(
    application: Application,
    b20Var: b20,
    xr2Var: xr2,
    gc5Var: gc5,
) {
    @JvmField
    val B0: jva

    @JvmField
    val C: v0b

    @JvmField
    val D0: fd

    @JvmField
    val E: v0b

    @JvmField
    val E0: pv8

    @JvmField
    var J: wz2? = null

    @JvmField
    val K0: fi7

    @JvmField
    val N: q7

    @JvmField
    val L: e6

    @JvmField
    val J0: qq9

    @JvmField
    val n: HttpUrl

    @JvmField
    val T: nea

    @JvmField
    val r: com.pickle.client.app.auth.m

    @JvmField
    val S: gua

    @JvmField
    val M0: en8

    @JvmField
    val N0: oc0

    @JvmField
    val O0: ej

    @JvmField
    val P0: np1

    @JvmField
    val Q: vp

    @JvmField
    val Q0: e96

    @JvmField
    val R0: hl5

    @JvmField
    val S0: v7

    @JvmField
    val V0: v0b

    @JvmField
    val a: Application

    @JvmField
    val a1: Boolean

    @JvmField
    val b: gc5

    @JvmField
    val c: ec3

    @JvmField
    val d: v8

    @JvmField
    val e: t10

    @JvmField
    var e1: Int = 0

    @JvmField
    val f: v20

    @JvmField
    val g: ft7

    @JvmField
    val h: n03

    @JvmField
    val i: oa9

    @JvmField
    val j: dh1

    @JvmField
    val k0: ywb

    @JvmField
    val l0: iw3

    @JvmField
    var n1: o43? = null

    @JvmField
    val n0: zk7

    @JvmField
    val o0: wz9

    @JvmField
    val p0: vp

    @JvmField
    val r0: a82

    @JvmField
    var r1: b75? = null

    @JvmField
    val s0: g12

    @JvmField
    val u: fg1

    // Original constructor enables b1/k1; l1 and m1 retain JVM field defaults.
    @JvmField var b1 = true
    @JvmField var k1 = true
    @JvmField var l1 = false
    @JvmField var m1: Function1<Any?, Any?>? = null
    @JvmField val u1 = k00()

    init {
        b20Var.javaClass
        xr2Var.javaClass
        gc5Var.javaClass

        this.a = application
        this.b = gc5Var

        val k7bVar = SupervisorJob()
        val as3Var = j54.a
        val ec3Var = zye.a(k7bVar + Dispatchers.Main.immediate)
        this.c = ec3Var

        val v8Var = b20Var.a
        this.d = v8Var
        this.e = xr2Var.a!!
        this.n = xr2Var.d!!
        this.f = b20Var.b
        val ft7Var = ft7(application, 14)
        this.g = ft7Var

        val n03Var = n03()
        n03Var.a = application
        n03Var.b = ec3Var
        n03Var.c = b20Var
        n03Var.d = ft7Var
        val kz6Var = b20Var.c
        n03Var.e =
            if (kz6Var == null || (kz6Var.a == "jaum" && (kz6Var.f == null || kz6Var.g == null || kz6Var.h == null))) {
                null
            } else {
                kz6Var.b
            }
        n03Var.g = zye.a(SupervisorJob() + Dispatchers.IO.limitedParallelism(1))
        this.h = n03Var

        val fo5Var = fo5(File(application.cacheDir, "remote-images"))
        v6.a.javaClass
        this.i = oa9(fo5Var, u6.a(), ec3Var)

        val dh1Var = dh1()
        dh1Var.c = Any()
        dh1Var.d = kotlin.collections.ArrayDeque<Any?>()
        dh1Var.e = { System.nanoTime() / 1.0E9 }
        this.j = dh1Var

        val counterC = MutableStateFlow<Any?>(0L)
        this.C = counterC

        val counterE = MutableStateFlow<Any?>(0L)
        this.E = counterE

        val vpVar = vp()
        vpVar.e = application
        vpVar.b = application.getSystemService(NotificationManager::class.java)
        this.Q = vpVar

        val uyVar = uy(this, 0)
        val vpVar2 = vp()
        vpVar2.e = application
        vpVar2.b = uyVar
        this.n0 = zk7(12)
        val stateFlowP0 = MutableStateFlow<Any?>(null)
        vpVar2.c = stateFlowP0
        vpVar2.d = stateFlowP0.asStateFlow()
        this.p0 = vpVar2

        this.B0 = jva(jc5(this, 8), ec3Var, sy(14))

        this.D0 = fd(application)
        this.E0 = pv8(application, ec3Var)

        this.K0 = fi7(application)
        this.N0 = oc0(ec3Var, uy(this, 19), uy(this, 22))
        this.O0 = ej()

        val jzVar = jz(this)
        this.P0 = np1(jzVar)
        this.Q0 = e96(jzVar, 11)
        this.R0 = hl5(application, ec3Var, this.i, uy(this, 23))

        this.S0 = v7(application, v8Var.d, uy(this, 24), uy(this, 25))

        val counterV0 = MutableStateFlow<Any?>(0L)
        this.V0 = counterV0

        this.u = fg1(this.a, vz(this))

        val httpUrl = xr2Var.d!!
        val environment = xr2Var.c!!
        val a47Var = a47(httpUrl)
        val authBVar = com.pickle.client.app.auth.b(a47Var, application, environment)
        a47Var.e = authBVar
        val hl6Var = hl6(v8Var.d)
        val loginSessionFile = File(
            application.filesDir,
            "login_session." + environment.a + ".bin",
        )
        val izVar = iz(this, null, 2)
        val u47Var = u47(a47Var, hl6Var, loginSessionFile, xr2Var.e!!, izVar, u6.a(), environment)
        u47Var.j = this.j
        u47Var.j()
        this.r = com.pickle.client.app.auth.m(u47Var, a47Var)

        val callState = m80()
        val e6Var = e6(httpUrl, u47Var)
        this.L = e6Var
        this.T = nea(e6Var)
        this.N = q7(e6Var, callState)
        this.S = gua(e6Var)
        this.J0 = qq9(e6Var, vz(this), uy(this, 1))
        this.M0 = en8(application, this.c, iz(this, null, 14), iz(this, null, 15))

        val a82Var = a82(this.j, ri9(this, 8), this.c)
        this.r0 = a82Var
        this.s0 = g12(httpUrl, u47Var, callState, wy(a82Var, 0))
        a82Var.s = this.s0

        this.a1 = xr2Var.g
        this.k0 = xr2Var.f!!

        val ywbVar = this.k0
        val t6Var: () -> Any? = { y10.c.a }
        val iw3Var = iw3(ywbVar, t6Var, this.c, xr2Var.i!!, xr2Var.h!!, uy(this, 14))
        this.l0 = iw3Var
        this.o0 = wz9(iw3Var)
    }

    /** Original o10.a(): publish the locale, then start the app-owned sync jobs. */
    fun a() {
        val dk8Var = dk8.a
        y10.b.javaClass
        dk8.b.value = y10.c.a

        val ec3Var = this.c
        val as3Var = j54.a
        qce.f(ec3Var, Dispatchers.IO, null, { _: Any?, _: Any? -> pze.b(a, y10.c); Unit }, 2)
        qce.f(this.c, null, null, iz(this, null, 7), 3)
    }

    /** Original o10.e: download a character voice sample WAV. */
    fun e(str: String?, str2: String?, i: Int, continuation: lc3<*>): Any? {
        val frame = if (continuation is r00) {
            val f = continuation
            val state = f.d
            if (state and Int.MIN_VALUE != 0) {
                f.d = state - Int.MIN_VALUE
                f
            } else {
                r00(this, continuation as mc3?)
            }
        } else {
            r00(this, continuation as mc3?)
        }
        var index = i
        var result = frame.b
        when (frame.d) {
            0 -> {
                CoroutineResultAbi.throwOnFailure(result)
                val builder = n.newBuilder()
                builder.addPathSegment("api/character/voice-samples")
                builder.addPathSegment(str!!)
                builder.addPathSegment(str2!!)
                builder.addPathSegment("$index.wav")
                val request = Request.Builder().url(builder.build()).build()
                val call = u6.a().newCall(request)
                frame.a = index
                frame.d = 1
                result = s6.b(call, frame)
                if (result === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) return result
            }
            1 -> {
                index = frame.a
                CoroutineResultAbi.throwOnFailure(result)
            }
            else -> {
                if (frame.d != 2) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                }
                CoroutineResultAbi.throwOnFailure(result)
                return result
            }
        }
        frame.a = index
        frame.d = 2
        val parsed = s6.c(result as okhttp3.Response, { value ->
            val response = value as okhttp3.Response
            if (response.isSuccessful) response.body?.bytes() else null
        }, frame)
        return if (parsed === kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED) parsed else parsed
    }

    /** Original o10.m(): v0b.k(null, value + 1) on field C. */
    fun m() {
        C.value = (C.value as Number).toLong() + 1L
    }

    /** Original o10.b(): v0b.k(null, value + 1) on field V0. */
    fun b() {
        V0.value = (V0.value as Number).toLong() + 1L
    }

    /** Original o10.u(String): secure state publish. */
    fun u(str: String) {
        o10_support.u(this, str)
    }

    /** Original o10.t(String, mc3): permission state lookup. */
    fun t(str: String, continuation: lc3<*>): Any? =
        o10_support.t(this, str, continuation as mc3)

    /** Original o10.y(String, Map, mc3): secure procedure run. */
    fun y(str: String?, map: Map<*, *>?, continuation: mc3): Any? =
        o10_support.y(this, str, map, continuation)

    companion object {
        @JvmStatic
        fun s(host: o10, str: String?, str2: String?, str3: String?, z: Boolean,
              continuation: h9b, mask: Int): Any? =
            o10_support.s(host, str, str2, str3, z, continuation, mask)

        @JvmField
        // Original lf2.a / s8e.b,c,d: the three chat screen entries.
        val X1: LinkedHashMap<e80, p03> = LinkedHashMap<e80, p03>(linkedMapOf(
            e80.ChatRoom to androidx.compose.runtime.internal.composableLambdaInstance(-1633734666, false, s03(17)),
            e80.ChatSearchCalendar to androidx.compose.runtime.internal.composableLambdaInstance(1727878293, false, s03(18)),
            e80.ChatAppReference to androidx.compose.runtime.internal.composableLambdaInstance(794523956, false, s03(19)),
        )).apply {
            putAll(
                linkedMapOf(
                    e80.AgentPage to m7e.a,
                    e80.BubblesCalendar to m7e.b,
                    e80.EnergyGauge to m7e.c,
                    e80.CameraTile to m7e.d,
                    e80.RadiusMap to m7e.e,
                    e80.PlaceSearch to m7e.f,
                    e80.WidgetExecutor to m7e.g,
                    e80.BrowserLiveView to m7e.h,
                )
            )
        }

        @JvmField
        var Y1: String = ""

        @JvmField
        val a2: List<Double> = listOf(0.8, 0.9, 1.0, 1.1, 1.2, 1.3, 1.4, 1.5)
    }
}
