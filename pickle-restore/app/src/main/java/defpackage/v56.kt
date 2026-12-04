package defpackage

import android.content.res.AssetManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.opengl.EGL14
import android.opengl.EGLConfig
import android.opengl.EGLContext
import android.opengl.EGLDisplay
import android.opengl.EGLSurface
import android.opengl.GLES20
import android.opengl.GLES30
import android.os.Handler
import android.os.HandlerThread
import android.util.Log
import java.io.IOException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.Collections
import java.util.HashMap
import java.util.HashSet
import java.util.LinkedHashMap
import java.util.concurrent.ConcurrentHashMap
import kotlin.Function1
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

/**
 * Original src/sources/defpackage/v56.java (classes2.dex).
 *
 * JAUM OpenGL renderer controller. It owns the jaum-render HandlerThread, the
 * EGL context/pbuffer, the texture caches and the 5,792-byte uniform block.
 * The asset readers for i56/p46/p36 are installed by l9e.o before construction.
 */
class v56(assetManager: AssetManager) {
    @JvmField
    val a: AssetManager = assetManager

    @JvmField
    val b: Handler = Handler(HandlerThread("jaum-render").apply { start() }.looper)

    @JvmField
    val c: ec3 = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    @JvmField
    var d: EGLDisplay? = null

    @JvmField
    var e: EGLConfig? = null

    @JvmField
    var f: EGLContext? = null

    @JvmField
    var g: EGLSurface? = null

    @JvmField
    var h: Int = 0

    @JvmField
    var i: Int = 0

    @JvmField
    var j: Int = 0

    @JvmField
    var k: Int = 0

    @JvmField
    var l: Int = 0

    @JvmField
    val m: ByteBuffer = ByteBuffer.allocateDirect(5792).order(ByteOrder.nativeOrder())

    @JvmField
    val n: HashMap<a56, Int> = HashMap()

    @JvmField
    val o: HashMap<a56, s46> = HashMap()

    @JvmField
    val p: HashMap<c56, Int> = HashMap()

    @JvmField
    val q: LinkedHashMap<String, s56> = LinkedHashMap()

    @JvmField
    val r: HashSet<String> = HashSet()

    @JvmField
    val s: HashMap<String, Int> = HashMap()

    @JvmField
    val t: HashSet<String> = HashSet()

    @JvmField
    val u: MutableSet<a56> = Collections.synchronizedSet(HashSet())

    @JvmField
    val v: MutableSet<c56> = Collections.synchronizedSet(HashSet())

    @JvmField
    val w: MutableSet<String> = Collections.synchronizedSet(HashSet())

    @JvmField
    val x: MutableSet<String> = Collections.synchronizedSet(HashSet())

    @Volatile
    @JvmField
    var y: Boolean = false

    @Volatile
    @JvmField
    var z: Boolean = false

    @JvmField
    val A: ConcurrentHashMap<a56, Deferred<s46>> = ConcurrentHashMap()

    init {
        b.post {
            var initialized = false
            try {
                b()
                initialized = true
            } catch (error: IOException) {
                Log.e("JaumRenderer", "셰이더 자원 읽기 실패: ${error.message}")
            } catch (error: IllegalStateException) {
                Log.e("JaumRenderer", "GL 준비 실패: ${error.message}")
            }
            z = initialized
        }
    }

    @Throws(IOException::class)
    fun b() {
        val display = EGL14.eglGetDisplay(0)!!
        d = display
        if (display == EGL14.EGL_NO_DISPLAY) {
            throw IllegalStateException("EGL 디스플레이가 없다")
        }
        val version = IntArray(2)
        if (!EGL14.eglInitialize(display, version, 0, version, 1)) {
            throw IllegalStateException("EGL 초기화 실패")
        }
        val attributes = intArrayOf(
            12352, 64, 12339, 5, 12324, 8, 12323, 8, 12322, 8, 12321, 8,
            12325, 0, 12326, 0, 12344,
        )
        val configs = arrayOfNulls<EGLConfig>(1)
        val configCount = IntArray(1)
        if (!EGL14.eglChooseConfig(display, attributes, 0, configs, 0, 1, configCount, 0) ||
            configCount[0] <= 0
        ) {
            throw IllegalStateException("EGL 구성이 없다")
        }
        val config = configs[0]!!
        e = config
        val context = EGL14.eglCreateContext(
            display,
            config,
            EGL14.EGL_NO_CONTEXT,
            intArrayOf(12440, 3, 12344),
            0,
        )!!
        f = context
        if (context == EGL14.EGL_NO_CONTEXT) {
            throw IllegalStateException("EGL ES 3.0 컨텍스트를 만들지 못했다")
        }
        val surface = EGL14.eglCreatePbufferSurface(
            display,
            config,
            intArrayOf(12375, 1, 12374, 1, 12344),
            0,
        )!!
        g = surface
        if (surface == EGL14.EGL_NO_SURFACE) {
            throw IllegalStateException("EGL pbuffer 표면을 만들지 못했다")
        }
        i(surface)
        val vertex = h(this, 35633, "jaum.vert")
        val fragment = h(this, 35632, "jaum.frag")
        val program = GLES20.glCreateProgram()
        GLES20.glAttachShader(program, vertex)
        GLES20.glAttachShader(program, fragment)
        GLES20.glLinkProgram(program)
        val status = IntArray(1)
        GLES20.glGetProgramiv(program, 35714, status, 0)
        if (status[0] == 0) {
            throw IllegalStateException(
                "jaum 프로그램 링크 실패: ${GLES20.glGetProgramInfoLog(program)}"
            )
        }
        GLES20.glDeleteShader(vertex)
        GLES20.glDeleteShader(fragment)
        h = program
        GLES20.glUseProgram(h)
        listOf(
            "fieldTexture",
            "matcapTexture",
            "cellTexture",
            "relightTexture",
            "haloTexture",
            "propTexture0",
            "propTexture1",
        ).forEachIndexed { index, name ->
            GLES20.glUniform1i(GLES20.glGetUniformLocation(h, name), index)
        }
        GLES30.glUniformBlockBinding(h, GLES30.glGetUniformBlockIndex(h, "JaumUniforms"), 0)
        GLES20.glGenBuffers(1, status, 0)
        i = status[0]
        GLES20.glBindBuffer(35345, i)
        GLES20.glBufferData(35345, 5792, null, 35048)
        GLES30.glBindBufferBase(35345, 0, i)
        GLES30.glGenVertexArrays(1, status, 0)
        j = status[0]
        GLES20.glGenFramebuffers(1, status, 0)
        k = status[0]
        GLES20.glGenTextures(1, status, 0)
        l = status[0]
        GLES20.glBindTexture(3553, l)
        val fallback = ByteBuffer.allocateDirect(4).put(byteArrayOf(0, 0, 0, -1))
        fallback.position(0)
        GLES20.glTexImage2D(3553, 0, 32856, 1, 1, 0, 6408, 5121, fallback)
        m(false)
    }

    fun c(name: String): t56? {
        val options = BitmapFactory.Options()
        options.inPremultiplied = false
        options.inScaled = false
        options.inPreferredConfig = Bitmap.Config.ARGB_8888
        val bitmap = try {
            a.open("pickle/jaum/$name").use { BitmapFactory.decodeStream(it, null, options) }
        } catch (unused: IOException) {
            null
        }
        if (bitmap == null) {
            Log.w("JaumRenderer", "자원을 읽지 못했다: pickle/jaum/$name")
            return null
        }
        val buffer = ByteBuffer.allocateDirect(bitmap.height * bitmap.width * 4)
            .order(ByteOrder.nativeOrder())
        bitmap.copyPixelsToBuffer(buffer)
        buffer.position(0)
        val texture = t56(bitmap.width, bitmap.height, buffer)
        bitmap.recycle()
        return texture
    }

    fun d(glyph: a56, material: c56): t56? {
        if (p46.e.value.a(glyph, material).g == null) {
            return null
        }
        return c("cells/jaum-cell-${material.a}-${glyph.a}-halo.png")
    }

    fun e(surface: EGLSurface) {
        if (EGL14.eglGetCurrentSurface(12377) == surface) {
            i(g ?: throw IllegalStateException("pbuffer"))
        }
        EGL14.eglDestroySurface(d ?: throw IllegalStateException("display"), surface)
    }

    fun f(
        appearance: v36,
        pose: j56,
        framing: t46,
        side: Int,
        callback: Function1<Any?, Any?>,
    ) {
        j()
        val ids = IntArray(1)
        GLES20.glGenTextures(1, ids, 0)
        val texture = ids[0]
        GLES20.glBindTexture(3553, texture)
        GLES20.glTexImage2D(3553, 0, 32856, side, side, 0, 6408, 5121, null)
        m(false)
        GLES20.glBindFramebuffer(36160, k)
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, texture, 0)
        val pixels: ByteBuffer?
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            GLES20.glViewport(0, 0, side, side)
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f)
            GLES20.glClear(16384)
            val size = side.toFloat()
            @Suppress("UNCHECKED_CAST")
            val props = pose.l!!.c as List<n56>
            g(ike.i(appearance, pose, uy4(size, size), framing, 0.0f), appearance, props)
            pixels = ByteBuffer.allocateDirect(side * side * 4).order(ByteOrder.nativeOrder())
            GLES20.glReadPixels(0, 0, side, side, 6408, 5121, pixels)
        } else {
            pixels = null
        }
        GLES20.glBindFramebuffer(36160, 0)
        GLES20.glDeleteTextures(1, intArrayOf(texture), 0)
        c.launch {
            val bitmap: Bitmap?
            if (pixels == null) {
                bitmap = null
            } else {
                val rowBytes = side * 4
                val flipped = ByteBuffer.allocateDirect(rowBytes * side)
                    .order(ByteOrder.nativeOrder())
                val row = ByteArray(rowBytes)
                for (y in 0 until side) {
                    pixels.position((side - 1 - y) * rowBytes)
                    pixels.get(row)
                    flipped.put(row)
                }
                flipped.position(0)
                bitmap = Bitmap.createBitmap(side, side, Bitmap.Config.ARGB_8888)
                bitmap.copyPixelsFromBuffer(flipped)
            }
            callback.invoke(bitmap)
        }
    }

    fun g(uniforms: d66, appearance: v36, props: List<n56>) {
        val matcaps = p
        val zero = uy4.c
        val buffer = m
        val material = appearance.b
        val glyph = appearance.a
        val fieldTexture = n[glyph] ?: p(glyph, wbe.f(glyph.a()))
        var matcapTexture = matcaps[material]
        if (matcapTexture == null) {
            val image = c("matcaps/jaum-matcap-${material.a}.png")
            if (image != null) {
                val id = r(image, false, false)
                matcaps[material] = id
                v.add(material)
                matcapTexture = id
            } else {
                matcapTexture = null
            }
        }
        if (matcapTexture != null) {
            val matcapId = matcapTexture
            val key = material.b(glyph)
            var cell = q[key]
            if (cell != null) {
                q.remove(key)
                q[key] = cell
            } else if (r.contains(key)) {
                cell = null
            } else {
                cell = o(
                    key,
                    c("cells/$key.png"),
                    c("cells/${material.a(glyph)}.png"),
                    d(glyph, material),
                )
            }
            var adjusted = uniforms
            if (cell == null) {
                adjusted = d66.a(adjusted, xy4.a(adjusted.l, 11), null, null, null, -2049, 1023)
            }
            if (cell?.c == null) {
                adjusted = d66.a(
                    adjusted,
                    null,
                    xy4.a(adjusted.E, 11),
                    null,
                    null,
                    -1073741825,
                    1023,
                )
            }
            val poses = props.take(2)
            val textures = ArrayList<Int?>(poses.size)
            for (pose in poses) {
                val definition = p36.f.value.b[pose.a]
                val texture = if (definition != null) {
                    val cached = s[definition.a]
                    if (cached != null) {
                        cached
                    } else if (t.contains(definition.a)) {
                        null
                    } else {
                        q(definition, c("props/${definition.b}.png"))
                    }
                } else {
                    null
                }
                textures.add(texture)
            }
            if (textures.isNotEmpty() && textures[0] == null) {
                adjusted = d66.a(adjusted, null, null, xy4.a(adjusted.K, 7), null, -1, 1007)
            }
            if (textures.size > 1 && textures[1] == null) {
                adjusted = d66.a(adjusted, null, null, null, xy4.a(adjusted.N, 7), -1, 895)
            }
            GLES20.glUseProgram(h)
            GLES20.glDisable(3042)
            GLES20.glDisable(2929)
            GLES20.glDisable(2884)
            buffer.clear()
            val values = listOf(
                adjusted.a, adjusted.b, adjusted.c, adjusted.d, adjusted.e, adjusted.f,
                adjusted.g, adjusted.h, adjusted.i, adjusted.j, adjusted.k, adjusted.l,
                adjusted.m, adjusted.n, adjusted.o, adjusted.p, adjusted.q, adjusted.r,
                adjusted.s, adjusted.t, adjusted.u, adjusted.v, adjusted.w, adjusted.x,
                adjusted.y, adjusted.z, adjusted.A, adjusted.B, adjusted.C, adjusted.D,
                adjusted.E, adjusted.F, adjusted.G, adjusted.H, adjusted.I, adjusted.J,
                adjusted.K, adjusted.L, adjusted.M, adjusted.N, adjusted.O, adjusted.P,
            )
            val packed = FloatArray(values.size * 4)
            for ((index, value) in values.withIndex()) {
                val offset = index * 4
                packed[offset] = value.a
                packed[offset + 1] = value.b
                packed[offset + 2] = value.c
                packed[offset + 3] = value.d
            }
            for (value in packed) {
                buffer.putFloat(value)
            }
            val outline = glyph.a().a
            for (index in 0 until 128) {
                val point = outline.getOrNull(index) ?: zero
                buffer.putFloat(point.a)
                buffer.putFloat(point.b)
                buffer.putFloat(0.0f)
                buffer.putFloat(0.0f)
            }
            val outlinePoses = props.take(2)
            val outlines = ArrayList<uy4>()
            for (pose in outlinePoses) {
                val definition = p36.f.value.b[pose.a]
                outlines.addAll(if (definition != null) definition.e else emptyList<uy4>())
            }
            for (index in 0 until 192) {
                val point = outlines.getOrNull(index) ?: zero
                buffer.putFloat(point.a)
                buffer.putFloat(point.b)
                buffer.putFloat(0.0f)
                buffer.putFloat(0.0f)
            }
            buffer.flip()
            GLES20.glBindBuffer(35345, i)
            GLES20.glBufferSubData(35345, 0, 5792, buffer)
            GLES30.glBindBufferBase(35345, 0, i)
            a(0, fieldTexture)
            a(1, matcapId)
            a(2, cell?.a ?: l)
            a(3, cell?.b ?: l)
            a(4, cell?.c ?: l)
            a(5, textures.getOrNull(0) ?: l)
            a(6, textures.getOrNull(1) ?: l)
            GLES30.glBindVertexArray(j)
            GLES20.glDrawArrays(4, 0, 3)
            GLES30.glBindVertexArray(0)
        }
    }

    fun i(surface: EGLSurface) {
        val display = d ?: throw IllegalStateException("display")
        val context = f ?: throw IllegalStateException("context")
        if (EGL14.eglMakeCurrent(display, surface, surface, context)) {
            return
        }
        throw IllegalStateException("eglMakeCurrent 실패")
    }

    fun j() {
        i(g ?: throw IllegalStateException("pbuffer"))
    }

    fun k(appearance: v36, done: b75) {
        c.launch {
            p46.e.value.a(appearance.a, appearance.b)
            val glyph = appearance.a
            val material = appearance.b
            val field = if (u.contains(glyph)) null else n(glyph).await()
            val matcap = if (v.contains(material)) {
                null
            } else {
                c("matcaps/jaum-matcap-${material.a}.png")
            }
            val key = material.b(glyph)
            val needsCell = !w.contains(key)
            val plain = if (needsCell) c("cells/$key.png") else null
            val relight = if (needsCell) c("cells/${material.a(glyph)}.png") else null
            val halo = if (needsCell) d(glyph, material) else null
            b.post {
                if (z) {
                    j()
                    if (field != null && !n.containsKey(glyph)) {
                        p(glyph, field)
                    }
                    if (matcap != null && !p.containsKey(material)) {
                        p[material] = r(matcap, false, false)
                        v.add(material)
                    }
                    if (q.containsKey(key) || r.contains(key)) {
                        done.invoke()
                    } else if (!needsCell) {
                        k(appearance, done)
                    } else {
                        o(key, plain, relight, halo)
                        done.invoke()
                    }
                }
            }
        }
    }

    fun l(
        appearance: v36,
        pose: j56,
        framing: t46,
        side: Int,
        text: String,
        callback: Function1<Any?, Any?>,
    ) {
        val size = Math.max(side, 1)
        b.post {
            if (!z) {
                c.launch {
                    callback.invoke(null)
                }
            } else if (text.length == 0) {
                k(appearance) {
                    f(appearance, pose, framing, size, callback)
                }
            } else {
                c.launch {
                    val pending = ArrayList<vb8>()
                    for (definition in p36.f.value.b.values) {
                        if (!x.contains(definition.a)) {
                            pending.add(vb8(definition, c("props/${definition.b}.png")))
                        }
                    }
                    b.post {
                        if (z) {
                            j()
                            for (entry in pending) {
                                val definition = entry.a as l56
                                if (!x.contains(definition.a)) {
                                    q(definition, entry.b as t56?)
                                }
                            }
                            y = true
                            val activity = if (text.length == 0) {
                                r36()
                            } else {
                                val builder = hw1()
                                builder.a = true
                                builder.d(text, false)
                                builder.c(0.0, appearance, pose)
                            }
                            k(appearance) {
                                f(
                                    appearance,
                                    j56.a(pose, null, activity, 2047),
                                    framing,
                                    size,
                                    callback,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    fun n(glyph: a56): Deferred<s46> {
        A[glyph]?.let { return it }
        val created = c.async { wbe.f(glyph.a()) }
        return A.putIfAbsent(glyph, created) ?: created
    }

    fun o(key: String, plain: t56?, relight: t56?, halo: t56?): s56? {
        w.add(key)
        if (plain == null || relight == null) {
            r.add(key)
            return null
        }
        val cell = s56(
            r(plain, true, true),
            r(relight, true, true),
            halo?.let { r(it, false, false) },
        )
        q[key] = cell
        while (q.size > 48) {
            val entry = q.entries.first()
            q.remove(entry.key)
            w.remove(entry.key)
            val ids = listOfNotNull(entry.value.a, entry.value.b, entry.value.c).toIntArray()
            GLES20.glDeleteTextures(ids.size, ids, 0)
        }
        return cell
    }

    fun p(glyph: a56, field: s46): Int {
        val ids = IntArray(1)
        GLES20.glGenTextures(1, ids, 0)
        GLES20.glBindTexture(3553, ids[0])
        val bytes = ByteBuffer.allocateDirect(131072).order(ByteOrder.nativeOrder())
        bytes.asShortBuffer().put(field.a)
        bytes.position(0)
        GLES20.glTexImage2D(3553, 0, 34842, 128, 128, 0, 6408, 5131, bytes)
        m(false)
        n[glyph] = ids[0]
        o[glyph] = field
        u.add(glyph)
        return ids[0]
    }

    fun q(prop: l56, texture: t56?): Int? {
        val key = prop.a
        x.add(key)
        if (texture == null) {
            t.add(key)
            return null
        }
        val id = r(texture, true, true)
        s[key] = id
        return id
    }

    companion object {
        @JvmField
        val B: l9e = l9e()

        @Volatile
        @JvmField
        var C: v56? = null

        @JvmStatic
        fun a(unit: Int, texture: Int) {
            GLES20.glActiveTexture(unit + 33984)
            GLES20.glBindTexture(3553, texture)
        }

        @JvmStatic
        @Throws(IOException::class)
        fun h(owner: v56, type: Int, name: String): Int {
            val source = owner.a.open("shaders/$name")
                .use { it.readBytes().toString(Charsets.UTF_8) }
            val shader = GLES20.glCreateShader(type)
            GLES20.glShaderSource(shader, source)
            GLES20.glCompileShader(shader)
            val status = IntArray(1)
            GLES20.glGetShaderiv(shader, 35713, status, 0)
            if (status[0] != 0) {
                return shader
            }
            throw IllegalStateException("$name 컴파일 실패: ${GLES20.glGetShaderInfoLog(shader)}")
        }

        @JvmStatic
        fun m(mipmaps: Boolean) {
            GLES20.glTexParameteri(3553, 10241, if (mipmaps) 9987 else 9729)
            GLES20.glTexParameteri(3553, 10240, 9729)
            GLES20.glTexParameteri(3553, 10242, 33071)
            GLES20.glTexParameteri(3553, 10243, 33071)
        }

        @JvmStatic
        fun r(texture: t56, srgb: Boolean, mipmaps: Boolean): Int {
            val ids = IntArray(1)
            GLES20.glGenTextures(1, ids, 0)
            GLES20.glBindTexture(3553, ids[0])
            texture.c.position(0)
            GLES20.glTexImage2D(
                3553,
                0,
                if (srgb) 35907 else 32856,
                texture.a,
                texture.b,
                0,
                6408,
                5121,
                texture.c,
            )
            if (mipmaps) {
                GLES20.glGenerateMipmap(3553)
            }
            m(mipmaps)
            return ids[0]
        }
    }
}
