package defpackage

import kotlinx.serialization.json.JsonPrimitive

import android.content.Context
import android.view.inputmethod.InputMethodManager
import java.util.ArrayList
import kotlin.Function1
/** Original src/sources/defpackage/m21.java. */
class m21 : b75 {
    @JvmField val X: Any?
    @JvmField val a: Int
    @JvmField val b: Any?
    @JvmField val c: Any?
    @JvmField val d: Any?
    @JvmField val e: Any?
    @JvmField val f: Any?
    @JvmField val g: Any?

    constructor(node: n03, text: String, layout: yw2, state: lr7, engine: js0, handler: hz5, context: eo4) {
        a = 3
        b = node
        c = text
        d = layout
        X = state
        g = engine
        f = handler
        e = context
    }
    constructor(
        first: Any?, second: Any?, third: Any?, fourth: Any?,
        fifth: Any?, sixth: Any?, seventh: Any?, kind: Int
    ) {
        a = kind
        b = first
        c = second
        d = third
        e = fourth
        f = fifth
        g = sixth
        X = seventh
    }
    constructor(action: Function1<*, *>, item: gi0, found: ArrayList<*>, callback: b75,
        dispatcher: q75, state: lr7, enabled: lr7) {
        a = 2
        b = action
        c = item
        d = found
        e = callback
        f = dispatcher
        X = state
        g = enabled
    }

    override fun invoke(): Any? {
        val unit = Unit
        val pE = e
        val pF = f
        val pG = g
        val pX = X
        val pD = d
        val pC = c
        val pB = b
        when (a) {
            0 -> {
                val holder = pC as xb5?
                val screen = pD as yw2
                val params = pE as eo4
                val controller = pF as hz5
                val store = pG as ci5
                val state = pX as lr7
                val node = (pB as ph0).k as x21?
                if (node != null) store.b(node.a)
                if (holder != null) holder.a()
                q21.c(screen, params, controller) { state.value = it }
            }
            1 -> {
                val context = pB as Context
                @Suppress("UNCHECKED_CAST")
                val callback = pC as Function1<Any?, Any?>
                val text = pD as String
                val scope = pE as ye3
                val editor = pF as o14
                @Suppress("UNCHECKED_CAST")
                val listener = pG as Function1<Any?, Any?>
                val done = pX as b75
                val service = context.getSystemService("input_method")
                val keyboard = service as? InputMethodManager
                val current = keyboard?.currentInputMethodSubtype
                val languageTag: String? = if (current == null) null else {
                    var language = current.languageTag
                    if (language.isEmpty()) {
                        var locale = current.locale
                        if (locale.isEmpty()) locale = ""
                        if (locale.isNotEmpty()) language = locale.replace('_', '-')
                        else language = ""
                    }
                    language.ifEmpty { null }
                }
                callback.invoke(false)
                qce.f(scope, null, null, ln(editor, languageTag, listener, text, done, null, 7), 3)
            }
            2 -> {
                @Suppress("UNCHECKED_CAST")
                val load = pB as Function1<Any?, Any?>
                val model = pC as gi0
                val inputList = pD as ArrayList<*>
                val callback = pE as b75
                val deliver = pF as q75
                val state = pX as lr7
                val normalized = (state.value as String).replace(',', ' ').trim()
                state.value = ""
                (pG as lr7).value = false
                if (normalized.isNotEmpty()) {
                    val firstKey = model.i as String
                    val secondKey = model.a as String
                    @Suppress("UNCHECKED_CAST")
                    val firstList = ArrayList(load.invoke(firstKey) as Collection<Any?>)
                    var selected: Any? = null
                    var position = 0
                    while (position < inputList.size) {
                        val item = inputList[position++]
                        if ((item as String).equals(normalized, ignoreCase = true)) {
                            selected = item
                            val chosen = selected as String?
                            if (chosen != null) {
                                @Suppress("UNCHECKED_CAST")
                                val secondList = ArrayList(load.invoke(secondKey) as Collection<Any?>)
                                if (secondList.isEmpty()) {
                                    val size = secondList.size
                                    var i = 0
                                    while (i < size) {
                                        val current = secondList[i++]
                                        if ((current as String).equals(normalized, ignoreCase = true)) break
                                    }
                                }
                                secondList.add(normalized)
                                firstList.add(normalized)
                                callback.invoke()
                                deliver.invoke(secondKey, secondList)
                                deliver.invoke(firstKey, firstList)
                            } else if (!firstList.contains(chosen)) {
                                firstList.add(chosen)
                                callback.invoke()
                                deliver.invoke(firstKey, firstList)
                            }
                            break
                        }
                    }
                    val chosen = selected as String?
                    if (chosen != null) {
                        @Suppress("UNCHECKED_CAST")
                        val secondList = ArrayList(load.invoke(secondKey) as Collection<Any?>)
                        if (secondList.isEmpty()) {
                            var index = 0
                            val size = secondList.size
                            while (index < size) {
                                val current = secondList[index++]
                                if ((current as String).equals(normalized, ignoreCase = true)) break
                            }
                        }
                        secondList.add(normalized)
                        firstList.add(normalized)
                        callback.invoke()
                        deliver.invoke(secondKey, secondList)
                        deliver.invoke(firstKey, firstList)
                    } else if (!firstList.contains(chosen)) {
                        firstList.add(chosen)
                        callback.invoke()
                        deliver.invoke(firstKey, firstList)
                    }
                }
            }
            else -> {
                val message = pC as String?
                val layout = pD as yw2
                val state = pX as lr7
                val interpreter = pG as js0
                val controller = pF as hz5
                val params = pE as eo4
                val key = (pB as n03).d as String?
                val value = state.value as Boolean
                if (key != null) interpreter.h(key, JsonPrimitive(value), null)
                val finished = layout.i["finished"] as List<*>?
                if (state.value as Boolean && message != null && finished != null)
                    controller.b.i(finished, params)
            }
        }
        return unit
    }
}
