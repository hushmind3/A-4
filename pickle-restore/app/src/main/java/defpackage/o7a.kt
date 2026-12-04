package defpackage

// Direct transcription of src/sources/defpackage/o7a.java.
class o7a {
    @JvmField var a: Int = 0
    @JvmField var b: Long = 0L
    @JvmField var c: Int = 0
    @JvmField var d: Any? = null
    @JvmField var e: Any? = null

    companion object {
        @JvmStatic
        fun a(i: Int, i2: Int, b: Byte, str: String?, str2: String?): String {
            val builder = StringBuilder(i2.toString().length + b + i.toString().length)
            builder.append(str)
            builder.append(i2)
            builder.append(str2)
            builder.append(i)
            return builder.toString()
        }
    }
}
