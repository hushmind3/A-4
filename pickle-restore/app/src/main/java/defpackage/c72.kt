package defpackage

import java.util.Collections

// Direct transcription of src/sources/defpackage/c72.java and vx1 case 25.
abstract class c72 {
    companion object {
        @JvmField val a: Set<String> = Collections.singleton("character")
        init {
            val unused = a.sorted().joinToString(", ") { "'$it'" }
        }
    }
}
