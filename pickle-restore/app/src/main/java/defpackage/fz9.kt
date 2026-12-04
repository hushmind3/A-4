package defpackage

import java.util.LinkedHashMap
import kotlin.Function3
import kotlinx.serialization.json.JsonElement

/**
 * Direct Kotlin transcription of src/sources/defpackage/fz9.java.
 * Every branch body was checked against apktool/smali_classes2/fz9.smali.
 * The smali state machine resumes into the same post-processing label for
 * synchronous and suspended completions, so branch 7 and 13 keep one shared
 * result path.
 */
class fz9(
    arity: Int,
    completion: lc3<*>?,
    @JvmField val a: Int
) : h9b(arity, completion), Function3<Any?, Any?, Any?, Any?> {

    @JvmField var b: Int = 0
    @JvmField var c: aia? = null
    @JvmField var d: Map<*, *>? = null

    override fun invoke(first: Any?, second: Any?, third: Any?): Any? {
        val branch = a
        val state = first as aia
        val values = second as Map<*, *>
        val continuation = third as lc3<*>
        val child = fz9(3, continuation, if (branch in 0..28) branch else 29)
        child.c = state
        child.d = values
        return child.invokeSuspend(Unit)
    }

    override fun invokeSuspend(result: Any?): Any? {
        val suspended = kotlin.coroutines.intrinsics.COROUTINE_SUSPENDED
        return when (a) {
            0 -> {
                if (b != 0) {
                    if (b == 1 || b == 2) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val payload = LinkedHashMap<String, Any?>()
                for (key in listOf("name", "relation_label", "notes")) {
                    val value = nz9.k(key, values)
                    if (value != null) payload[key] = u96(value)
                }
                var disclosure = nz9.k("disclosure", values)
                if (disclosure != null) {
                    if (disclosure.length <= 0) disclosure = null
                    if (disclosure != null) payload["disclosure"] = u96(disclosure)
                }
                val gua = state.a.S
                val contactId = nz9.k("contact_id", values)?.takeIf { it.isNotEmpty() }
                if (contactId != null) {
                    var addGroupId = nz9.k("add_group_id", values)
                    if (addGroupId != null) {
                        if (addGroupId.length <= 0) addGroupId = null
                        if (addGroupId != null) {
                            payload["add_group_ids"] = o96(listOf(u96(addGroupId)))
                        }
                    }
                    var removeGroupId = nz9.k("remove_group_id", values)
                    if (removeGroupId != null) {
                        if (removeGroupId.length <= 0) removeGroupId = null
                        if (removeGroupId != null) {
                            payload["remove_group_ids"] = o96(listOf(u96(removeGroupId)))
                        }
                    }
                    if (payload.isEmpty()) return nz9.b
                    c = null
                    d = null
                    b = 1
                    val response = nz9.c(ez9(gua, contactId, payload, null, 0), this)
                    if (response === suspended) return suspended
                    return response
                } else {
                    val userId = nz9.k("user_id", values)?.takeIf { it.isNotEmpty() }
                    val phone = nz9.k("phone", values)?.takeIf { it.isNotEmpty() }
                    if (userId == null && phone == null) return nz9.b
                    if (userId != null) payload["user_id"] = u96(userId)
                    if (phone != null) {
                        payload["phone"] = u96(phone)
                        var region = nz9.k("region", values)
                        if (region == null) {
                            region = ys6.h()
                        } else {
                            if (region.length <= 0) region = null
                            if (region == null) region = ys6.h()
                        }
                        payload["region"] = u96(region)
                    }
                    val groupIds = nz9.l("group_ids", values)
                    if (groupIds != null) {
                        val items = ArrayList<v96>(groupIds.size)
                        for (id in groupIds) items.add(u96(id))
                        payload["group_ids"] = o96(items)
                    }
                    var source = nz9.k("source", values)
                    if (source != null) {
                        val sourceValue = if (source.length > 0) source else null
                        if (sourceValue != null) payload["source"] = u96(sourceValue)
                    }
                    c = null
                    d = null
                    b = 2
                    val response = nz9.c(dz9(gua, payload, null, 0), this)
                    if (response === suspended) return suspended
                    return response
                }
            }
            1 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var contactId = nz9.k("contact_id", values)
                if (contactId != null) {
                    if (contactId.length <= 0) contactId = null
                    if (contactId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = nz9.c(gz9(state, contactId, null, 0), this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
            }
            2 -> {
                if (b != 0) {
                    if (b == 1 || b == 2) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var name = nz9.k("name", values)
                val gua = state.a.S
                var groupId = nz9.k("group_id", values)
                if (groupId != null && groupId.length <= 0) groupId = null
                if (groupId != null) {
                    val payload = LinkedHashMap<String, Any?>()
                    if (name != null) payload["name"] = u96(name)
                    val addContactIds = h("add_contact_ids", values)
                    if (addContactIds != null) payload["add_contact_ids"] = addContactIds
                    val removeContactIds = h("remove_contact_ids", values)
                    if (removeContactIds != null) payload["remove_contact_ids"] = removeContactIds
                    if (payload.isEmpty()) return nz9.b
                    c = null
                    d = null
                    b = 1
                    val response = nz9.c(ez9(gua, groupId, payload, null, 1), this)
                    if (response === suspended) return suspended
                    return response
                } else {
                    if (name == null || name.length == 0) return nz9.b
                    val payload = linkedMapOf<String, Any?>("name" to u96(name))
                    val contactIds = h("contact_ids", values)
                    if (contactIds != null) payload["contact_ids"] = contactIds
                    c = null
                    d = null
                    b = 2
                    val response = nz9.c(dz9(gua, payload, null, 1), this)
                    if (response === suspended) return suspended
                    return response
                }
            }
            3 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var groupId = nz9.k("group_id", values)
                if (groupId != null) {
                    if (groupId.length <= 0) groupId = null
                    if (groupId != null) {
                        c = null
                        d = null
                        b = 1
                        val response = nz9.c(gz9(state, groupId, null, 1), this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
            }
            4 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var groupId = nz9.k("group_id", values)
                if (groupId != null) {
                    if (groupId.length <= 0) groupId = null
                    if (groupId != null) {
                        val direction = nz9.k("direction", values)
                        if (direction != null) {
                            val allowed = if (nz9.g.contains(direction)) direction else null
                            if (allowed != null) {
                                c = null
                                d = null
                                b = 1
                                val response = nz9.c(y9(state, groupId, allowed, null, 8), this)
                                return if (response === suspended) suspended else response
                            }
                        }
                        return nz9.b
                    }
                }
                return nz9.b
            }
            5 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val state = c!!
                    val values = d!!
                    val handle = nz9.k("handle", values) ?: return nz9.b
                    val jva = state.a.B0
                    c = null
                    d = null
                    b = 1
                    val response = jva.L(handle, this)
                    if (response === suspended) return suspended
                    return nz9.j(response as ova)
                }
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                return nz9.j(result as ova)
            }
            6 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val state = c!!
                    val values = d!!
                    val query = nz9.k("query", values) ?: return nz9.b
                    val jva = state.a.B0
                    c = null
                    d = null
                    b = 1
                    val response = jva.u(query, this)
                    if (response === suspended) return suspended
                    return nz9.j(response as ova)
                }
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                return nz9.j(result as ova)
            }
            7 -> {
                if (b != 0) {
                    if (b != 1) {
                        throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                        return null
                    }
                    CoroutineResultAbi.throwOnFailure(result)
                    return nz9.i(result as String?)
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var userId = nz9.k("user_id", values)
                if (userId != null) {
                    if (userId.length <= 0) userId = null
                    if (userId != null) {
                        val jva = state.a.B0
                        val relationLabel = nz9.k("relation_label", values)
                        val speechStyle = nz9.k("speech_style", values)
                        c = null
                        d = null
                        b = 1
                        val response = jva.K(userId, relationLabel, speechStyle, this)
                        if (response === suspended) return suspended
                        return nz9.i(response as String?)
                    }
                }
                return nz9.b
            }
            8 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var catalogId = nz9.k("catalog_id", values)
                if (catalogId == null || catalogId.length <= 0) catalogId = null
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, yab(catalogId), null, this)
                return if (response === suspended) suspended else response
            }
            9 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                var description = nz9.k("description", values)
                if (description != null) {
                    if (description.length <= 0) description = null
                    if (description != null) {
                        var category = nz9.k("category", values)
                        if (category == null || category.length <= 0) category = null
                        c = null
                        d = null
                        b = 1
                        val response = r83.i(state.d, description, category, this)
                        return if (response === suspended) suspended else response
                    }
                }
                return nz9.b
            }
            10 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val on = nz9.e("on", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, xab(on), null, this)
                return if (response === suspended) suspended else response
            }
            11 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val request = wab(
                    nz9.k("auto_use_order", values),
                    nz9.k("ticket_order", values),
                    nz9.e("credit_auto_use", values),
                    nz9.e("ticket_auto_use", values)
                )
                if ((request.b() as y87).isEmpty()) return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, request, null, this)
                return if (response === suspended) suspended else response
            }
            12 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, wbb(name), null, this)
                return if (response === suspended) suspended else response
            }
            13 -> {
                if (b == 0) {
                    CoroutineResultAbi.throwOnFailure(result)
                    val state = c!!
                    val values = d!!
                    val voice = nz9.k("voice", values) ?: return nz9.b
                    val service = state.d.B
                    c = null
                    d = null
                    b = 1
                    val response = service.A(voice, this)
                    if (response === suspended) return suspended
                    return if (response as Boolean) zx5.e else e2f.n("sample_unavailable")
                }
                if (b != 1) {
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                return if (result as Boolean) zx5.e else e2f.n("sample_unavailable")
            }
            14 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val path = nz9.k("path", values) ?: return nz9.b
                val title = nz9.k("title", values) ?: return nz9.b
                val content = nz9.k("content", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, bbb(path, title, content), null, this)
                return if (response === suspended) suspended else response
            }
            15 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val path = nz9.k("path", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, zab(path), null, this)
                return if (response === suspended) suspended else response
            }
            16 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val filtered = LinkedHashMap<Any?, Any?>()
                for (entry in values.entries) {
                    val allowed = setOf("display_name", "handle", "bio", "birthday")
                    if (allowed.contains(entry.key as String)) {
                        filtered[entry.key] = entry.value
                    }
                }
                val converted = LinkedHashMap<Any?, v96>()
                for (entry in filtered.entries) {
                    converted[entry.key] = q96.a(entry.value as JsonElement)
                }
                if (converted.isEmpty()) return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, tbb(converted), null, this)
                return if (response === suspended) suspended else response
            }
            17 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val kind = nz9.k("kind", values) ?: return nz9.b
                val value = nz9.k("value", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, obb(kind, value), null, this)
                return if (response === suspended) suspended else response
            }
            18 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val phone = nz9.k("phone", values) ?: return nz9.b
                val carrier = nz9.k("carrier", values) ?: ""
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, qbb(phone, carrier), null, this)
                return if (response === suspended) suspended else response
            }
            19 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val code = nz9.k("code", values) ?: return nz9.b
                val phone = nz9.k("phone", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, rbb(code, phone), null, this)
                return if (response === suspended) suspended else response
            }
            20 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, rab(name), null, this)
                return if (response === suspended) suspended else response
            }
            21 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val phone = nz9.k("phone", values) ?: return nz9.b
                val region = nz9.k("region", values) ?: ""
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, vbb(phone, region), null, this)
                return if (response === suspended) suspended else response
            }
            22 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val code = nz9.k("code", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, fbb(code), null, this)
                return if (response === suspended) suspended else response
            }
            23 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val callId = nz9.k("call_id", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, cbb(callId), null, this)
                return if (response === suspended) suspended else response
            }
            24 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                val username = nz9.k("username", values) ?: return nz9.b
                val password = nz9.k("password", values) ?: ""
                val totp = nz9.k("totp", values) ?: ""
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, fcb(name, username, password, totp), null, this)
                return if (response === suspended) suspended else response
            }
            25 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, bcb(name), null, this)
                return if (response === suspended) suspended else response
            }
            26 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val label = nz9.k("label", values) ?: return nz9.b
                val name = nz9.k("name", values) ?: ""
                val recipient = nz9.k("recipient", values) ?: ""
                val line1 = nz9.k("line1", values) ?: ""
                val line2 = nz9.k("line2", values) ?: ""
                val city = nz9.k("city", values) ?: ""
                val stateName = nz9.k("state", values) ?: ""
                val postalCode = nz9.k("postal_code", values) ?: ""
                val country = nz9.k("country", values) ?: ""
                c = null
                d = null
                b = 1
                val response = k83.r(
                    state.d,
                    ecb(name, label, recipient, line1, line2, city, stateName, postalCode, country),
                    null,
                    this
                )
                return if (response === suspended) suspended else response
            }
            27 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, acb(name), null, this)
                return if (response === suspended) suspended else response
            }
            28 -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val label = nz9.k("label", values) ?: return nz9.b
                val number = nz9.k("number", values) ?: return nz9.b
                val name = nz9.k("name", values) ?: ""
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, hcb(name, label, number), null, this)
                return if (response === suspended) suspended else response
            }
            else -> {
                if (b != 0) {
                    if (b == 1) {
                        CoroutineResultAbi.throwOnFailure(result)
                        return result
                    }
                    throw IllegalStateException("call to 'resume' before 'invoke' with coroutine")
                    return null
                }
                CoroutineResultAbi.throwOnFailure(result)
                val state = c!!
                val values = d!!
                val name = nz9.k("name", values) ?: return nz9.b
                c = null
                d = null
                b = 1
                val response = k83.r(state.d, dcb(name), null, this)
                return if (response === suspended) suspended else response
            }
        }
    }

    private fun h(key: String, values: Map<*, *>): o96? {
        val source = nz9.l(key, values) ?: return null
        val items = ArrayList<v96>(source.size)
        for (value in source) items.add(u96(value))
        return o96(items)
    }
}
