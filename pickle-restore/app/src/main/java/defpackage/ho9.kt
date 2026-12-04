package defpackage

/** Exact cursor/statement interface from src/sources/defpackage/ho9.java. */
interface ho9 : AutoCloseable {
    fun Q(value: ByteArray, index: Int)
    fun S(index: Int): String?
    fun X(index: Int)
    fun getColumnCount(): Int
    fun getColumnName(index: Int): String?
    fun getDouble(index: Int): Double
    fun getLong(index: Int): Long
    fun isNull(index: Int): Boolean
    fun j0()
    fun m(index: Int, value: Double)
    fun p0(): Boolean
    fun reset()
    fun v(index: Int, value: String?)
    fun y(index: Int, value: Long)
}
