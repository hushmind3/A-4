package defpackage

abstract class qw2 {
    fun a(result: LinkedHashSet<String>) {
        when (this) {
            is nw2, is pw2 -> Unit
            is ow2 -> a.a(result)
            is hw2 -> { result.add(a); b.a(result); c.a(result) }
            is iw2 -> { a.a(result); b.a(result); c.a(result) }
            is jw2 -> for (part in a) if (part is kw2) part.a.a(result)
            else -> throw NoWhenBranchMatchedException()
        }
    }

    fun b(result: LinkedHashSet<List<wf8>>) {
        when (this) {
            is nw2 -> Unit
            is pw2 -> {
                val prefix = ArrayList<wf8>()
                for (part in a) {
                    if (part is qf8) { part.a.b(result); break }
                    prefix.add(part)
                }
                if (prefix.isNotEmpty()) result.add(prefix)
            }
            is ow2 -> a.b(result)
            is hw2 -> { b.b(result); c.b(result) }
            is iw2 -> { a.b(result); b.b(result); c.b(result) }
            is jw2 -> for (part in a) if (part is kw2) part.a.b(result)
            else -> throw NoWhenBranchMatchedException()
        }
    }
}
