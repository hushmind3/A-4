package defpackage

// App-owned m81.a/c/d and cw2; Telecom branch excluded. Real compiler callbacks are required.
class m81(private val screenDefinition: (String) -> Any?, private val componentProps: (String) -> Collection<Boolean>?,
    private val compileScreen: (String, Any) -> Any, private val compileComponent: (String) -> Any,
    internal val containsDefinition: (String) -> Boolean) {
    @JvmField var a = 0
    @JvmField var b = false
    @JvmField val d = Any()
    @JvmField val e = HashMap<String, Lazy<gw2>>()
    @JvmField val f = HashMap<String, Lazy<gw2>>()
    @JvmField var g: ((String, String) -> Unit)? = null
    @JvmField val h = HashSet<String>()

    fun a(key: en4) = synchronized(d) {
        when (key) {
            is dn4 -> e.getOrPut(key.a) { lazy {
                try {
                    val definition = screenDefinition(key.a)
                    if (definition == null) dw2.a else {
                        synchronized(d) { a++ }
                        ew2(compileScreen(key.a, definition))
                    }
                } catch (ex: Exception) { fw2(ex.message ?: ex.toString()) }
            } }
            is cn4 -> f.getOrPut(key.a) { lazy {
                try {
                    val props = componentProps(key.a)
                    if (props == null || !props.all { it }) dw2.a else {
                        synchronized(d) { a++ }
                        ew2(compileComponent(key.a))
                    }
                } catch (ex: Exception) { fw2(ex.message ?: ex.toString()) }
            } }
            else -> throw NoWhenBranchMatchedException()
        }
        Unit
    }

    private fun entry(key: en4): Lazy<gw2>? = when (key) {
        is dn4 -> e[key.a]
        is cn4 -> f[key.a]
        else -> throw NoWhenBranchMatchedException()
    }

    fun c(key: en4): Boolean = synchronized(d) { b || entry(key)?.isInitialized() == true }

    fun d(key: en4, message: String) {
        val callback = synchronized(d) { g?.takeIf { h.add(key.getId()) } }
        callback?.invoke(key.getId(), message)
    }

    internal fun cached(key: en4): Any? {
        val value = synchronized(d) { entry(key) }?.takeIf { it.isInitialized() }?.value
        return when (value) {
            is ew2 -> value.a
            is fw2 -> { d(key, value.a); null }
            null, dw2.a -> null
            else -> throw NoWhenBranchMatchedException()
        }
    }
}
