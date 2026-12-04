package defpackage

/**
 * Kotlin restoration of the phone transcript line merger.
 * Source and branch18 snapshot SHA: aa72ed98c7c83994f9ecc522db9ac7c939b26bde.
 */
class dj8 {
    @JvmField val a: HashMap<Any?, Any?> = HashMap()
    @JvmField val b: ArrayList<zi8> = ArrayList()
    @JvmField val c: HashMap<Any?, Any?> = HashMap()
    @JvmField var d: Int = 0

    fun a(arrayList: ArrayList<*>, z: Boolean): ArrayList<aj8> {
        val merged = ArrayList<bj8>()
        var index = 0
        while (index < arrayList.size) {
            val line = arrayList[index] as yi8
            val id = (c[index] as String?) ?: index.toString()
            merged.add(bj8(id, line, cj8.a, index))
            index++
        }

        if (z) {
            val missingIndices = ArrayList<Int>()
            for (key in a.keys) {
                val missingIndex = key as Int
                if (missingIndex >= arrayList.size) missingIndices.add(missingIndex)
            }
            missingIndices.sort()
            for (missingIndex in missingIndices) {
                val id = (c[missingIndex] as String?) ?: missingIndex.toString()
                val line = a.getValue(missingIndex) as yi8
                merged.add(bj8(id, line, cj8.b, missingIndex))
            }

            for (liveLine in b) {
                merged.add(
                    bj8(
                        liveLine.b!!,
                        yi8(liveLine.a!!.equals("me"), liveLine.c, ""),
                        cj8.c,
                        null,
                    ),
                )
            }
        }

        val result = ArrayList<aj8>(merged.size)
        for (index in merged.indices) {
            val item = merged[index]
            val line = item.b
            val joinsPrevious = index > 0 && merged[index - 1].b.a == line.a
            val joinsNext = index < merged.size - 1 && merged[index + 1].b.a == line.a
            val transcriptLine = na2(item.a, line.a, line.b, line.c, joinsPrevious, joinsNext)
            result.add(aj8(transcriptLine, item.c, item.d))
        }
        return result
    }
}
