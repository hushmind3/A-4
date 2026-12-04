package defpackage;

import com.pickle.client.mirror.ChatMirrorStoreError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class q92 {
    public final vp a;
    public final boolean b;
    public final ap4 c;
    public final pe3 d;
    public final kotlinx.coroutines.CoroutineScope e;
    public final CopyOnWriteArrayList f;
    public volatile boolean g;
    public volatile boolean h;

    public q92(vp vpVar, boolean z, pe3 pe3Var) {
        this.a = vpVar;
        this.b = z;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new r82(0));
        executorServiceNewSingleThreadExecutor.getClass();
        this.c = new ap4(executorServiceNewSingleThreadExecutor);
        as3 as3Var = j54.a;
        this.d = pq3.c.t(4);
        this.e = zye.a(nye.C(uhe.b(), pe3Var));
        this.f = new CopyOnWriteArrayList();
    }

    public static List C(bo9 bo9Var, List list) {
        qd2 qd2Var;
        Map linkedHashMap;
        List<v96> listB;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cz1 cz1Var = (cz1) it.next();
            qd2 qd2Var2 = cz1Var.g;
            List listL = at2.l(qd2Var2 != null ? qd2Var2.a : null);
            Collection collectionValues = cz1Var.s.values();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                et2.v(arrayList2, ar1.c((v96) it2.next()));
            }
            ArrayList arrayList3 = new ArrayList(at2.e(arrayList2, 10));
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList3.add(((qd2) obj).a);
            }
            et2.v(arrayList, zs2.X(listL, arrayList3));
        }
        Map mapU = u(bo9Var, arrayList);
        if (mapU.isEmpty()) {
            return list;
        }
        ArrayList arrayList4 = new ArrayList(at2.e(list, 10));
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            cz1 cz1Var2 = (cz1) it3.next();
            qd2 qd2Var3 = cz1Var2.g;
            if (qd2Var3 == null || (qd2Var = (qd2) mapU.get(qd2Var3.a)) == null) {
                qd2Var = cz1Var2.g;
            }
            qd2 qd2Var4 = qd2Var;
            List list2 = ar1.a;
            Map map = cz1Var2.s;
            map.getClass();
            if (mapU.isEmpty()) {
                linkedHashMap = map;
            } else {
                linkedHashMap = new LinkedHashMap(cb7.d(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    v96 t96Var = (v96) entry.getValue();
                    Map mapD = t96Var.d();
                    if (mapD != null) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(mapD);
                        for (String str : ar1.a) {
                            t96 t96VarD = ar1.d((v96) linkedHashMap2.get(str), mapU);
                            if (t96VarD != null) {
                                linkedHashMap2.put(str, t96VarD);
                            }
                        }
                        v96 v96Var = (v96) linkedHashMap2.get("members");
                        if (v96Var != null && (listB = v96Var.b()) != null) {
                            ArrayList arrayList5 = new ArrayList(at2.e(listB, 10));
                            for (v96 v96Var2 : listB) {
                                t96 t96VarD2 = ar1.d(v96Var2, mapU);
                                if (t96VarD2 != null) {
                                    v96Var2 = t96VarD2;
                                }
                                arrayList5.add(v96Var2);
                            }
                            linkedHashMap2.put("members", new o96(arrayList5));
                        }
                        t96Var = new t96(linkedHashMap2);
                    }
                    linkedHashMap.put(key, t96Var);
                }
            }
            arrayList4.add(cz1.a(cz1Var2, qd2Var4, linkedHashMap, null, null, null, null, null, null, null, null, null, null, -262209, 63));
        }
        return arrayList4;
    }

    public static j72 E(th3 th3Var) {
        String strF = th3Var.f("room_id");
        if (strF == null) {
            strF = "";
        }
        String strF2 = th3Var.f("kind");
        if (strF2 == null) {
            strF2 = "";
        }
        String strF3 = th3Var.f("title");
        if (strF3 == null) {
            strF3 = "";
        }
        qd2 qd2Var = (qd2) s92.b(th3Var.f("peer"), qd2.Companion.serializer());
        Integer numD = th3Var.d("member_count");
        int iIntValue = numD != null ? numD.intValue() : 0;
        Integer numD2 = th3Var.d("last_seq");
        int iIntValue2 = numD2 != null ? numD2.intValue() : 0;
        String strF4 = th3Var.f("role");
        if (strF4 == null) {
            strF4 = "";
        }
        Double dB = th3Var.b("last_event_at");
        boolean zA = th3Var.a("observer");
        boolean zA2 = th3Var.a("muted");
        Double dB2 = th3Var.b("pinned_at");
        String strF5 = th3Var.f("request_id");
        if (strF5 == null) {
            strF5 = "";
        }
        String strF6 = th3Var.f("request_role");
        return new j72(strF, strF2, strF3, qd2Var, iIntValue, iIntValue2, strF4, dB, zA, zA2, dB2, strF5, strF6 != null ? strF6 : "", th3Var.b("peer_joined_at"), th3Var.a("extra_conversation_unread"));
    }

    public static int M(f72 f72Var) {
        cz1 cz1VarD = fle.d(f72Var.e);
        if (cz1VarD != null) {
            return cz1VarD.c();
        }
        return 0;
    }

    public static void b(brb brbVar, String str, en2 en2Var, xn2 xn2Var) {
        Integer num;
        double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
        for (sm2 sm2Var : en2Var.a) {
            c(brbVar, str, sm2Var, xn2Var);
            r(brbVar, sm2Var.y, dCurrentTimeMillis);
            r(brbVar, sm2Var.actor, dCurrentTimeMillis);
            r(brbVar, sm2Var.target, dCurrentTimeMillis);
            Map map = sm2Var.t;
            if (map == null) {
                map = wj4.a;
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ar1.c((v96) it.next()).iterator();
                while (it2.hasNext()) {
                    r(brbVar, (qd2) it2.next(), sm2Var.d);
                }
            }
        }
        for (ao2 ao2Var : en2Var.b) {
            String str2 = ao2Var.b;
            int i = ao2Var.c;
            Integer numValueOf = Integer.valueOf(i);
            String str3 = ao2Var.d;
            String str4 = ao2Var.e;
            Double dValueOf = Double.valueOf(ao2Var.f);
            int i2 = ao2Var.a;
            brbVar.a("reactions", str, "INSERT INTO reactions (room_id, target_id, part, actor, emoji, at, seq)\nVALUES (?, ?, ?, ?, ?, ?, ?)\nON CONFLICT (room_id, target_id, part, actor) DO UPDATE SET\n    emoji = excluded.emoji, at = excluded.at, seq = excluded.seq\nWHERE excluded.seq > reactions.seq", str, str2, numValueOf, str3, str4, dValueOf, Integer.valueOf(i2));
            brbVar.a("reaction_overlay", str, "DELETE FROM reaction_overlay\nWHERE room_id = ? AND target_id = ? AND part = ?\n    AND actor = ? AND emoji = ?\n    AND EXISTS (\n        SELECT 1 FROM reactions\n        WHERE room_id = ? AND target_id = ? AND part = ?\n            AND actor = ? AND seq = ?\n    )", str, ao2Var.b, Integer.valueOf(i), ao2Var.d, ao2Var.e, str, ao2Var.b, Integer.valueOf(i), ao2Var.d, Integer.valueOf(i2));
        }
        for (hn2 hn2Var : en2Var.c) {
            String strJ = e4b.j("\n            INSERT INTO card_states (room_id, id, state, option_id, option_ids, screenshot, seq)\n            VALUES (?, ?, ?, ?, ?, ?, ?)\n            ON CONFLICT (room_id, id) DO UPDATE SET\n                state = excluded.state, option_id = excluded.option_id, option_ids = excluded.option_ids,\n                screenshot = excluded.screenshot, seq = excluded.seq\n            WHERE " + e4b.j("\n        (CASE excluded.state WHEN 'answered' THEN 3 WHEN 'dismissed' THEN 3\n            WHEN 'superseded' THEN 2 WHEN 'expired' THEN 1 ELSE 0 END)\n        ") + " >= " + e4b.j("\n        (CASE card_states.state WHEN 'answered' THEN 3 WHEN 'dismissed' THEN 3\n            WHEN 'superseded' THEN 2 WHEN 'expired' THEN 1 ELSE 0 END)\n        ") + "\n            ");
            String str5 = hn2Var.b;
            int i3 = hn2Var.a;
            brbVar.a("card_states", str, strJ, str, str5, hn2Var.c, hn2Var.d, s92.d(kotlinx.serialization.builtins.BuiltinSerializersKt.ListSerializer(w3b.a), hn2Var.f), hn2Var.e, Integer.valueOf(i3));
            brbVar.a("card_answer_overlay", str, "DELETE FROM card_answer_overlay WHERE room_id = ? AND id = ?", str, hn2Var.b);
            sm2 sm2Var2 = hn2Var.g;
            if (sm2Var2 != null && (num = sm2Var2.e) != null && num.intValue() == i3 && x16.d(sm2Var2.a, "user")) {
                c(brbVar, str, sm2Var2, xn2Var);
            }
        }
    }

    public static void c(brb brbVar, String str, sm2 sm2Var, xn2 xn2Var) {
        String str2;
        Long lValueOf;
        String strD;
        Integer num = sm2Var.e;
        if (num != null) {
            int iOrdinal = xn2Var.ordinal();
            if (iOrdinal == 0) {
                str2 = "ON CONFLICT (room_id, id) DO UPDATE SET\n    seq = excluded.seq, send_state = NULL, channel = excluded.channel,\n    text = excluded.text, at = excluded.at,\n    parts = excluded.parts, reply_to = excluded.reply_to,\n    attachments = excluded.attachments, files = excluded.files,\n    pages = excluded.pages,\n    inline_images = excluded.inline_images, inline_files = excluded.inline_files,\n    inline_pages = excluded.inline_pages, app_references = excluded.app_references,\n    app_reference_cards = excluded.app_reference_cards,\n    image_meta = excluded.image_meta,\n    file_meta = excluded.file_meta, video_meta = excluded.video_meta, outbox = NULL,\n    mine = excluded.mine, sender = excluded.sender,\n    input_context = excluded.input_context, notice = excluded.notice,\n    disclosure = excluded.disclosure\nWHERE messages.seq IS NULL\n    OR (messages.origin = 'send' AND messages.seq = excluded.seq)";
            } else {
                if (iOrdinal != 1) {
                    d21.g();
                    return;
                }
                str2 = "ON CONFLICT (room_id, id) DO UPDATE SET\n    seq = excluded.seq, send_state = NULL, kind = excluded.kind,\n    channel = excluded.channel, text = excluded.text, at = excluded.at,\n    parts = excluded.parts, reply_to = excluded.reply_to,\n    attachments = excluded.attachments, files = excluded.files,\n    pages = excluded.pages,\n    duration_s = excluded.duration_s, request = excluded.request,\n    path = excluded.path, title = excluded.title,\n    inline_images = excluded.inline_images, inline_files = excluded.inline_files,\n    inline_pages = excluded.inline_pages, app_references = excluded.app_references,\n    app_reference_cards = excluded.app_reference_cards,\n    image_meta = excluded.image_meta,\n    file_meta = excluded.file_meta, video_meta = excluded.video_meta, outbox = NULL,\n    mine = excluded.mine, sender = excluded.sender, system = excluded.system,\n    input_context = excluded.input_context, notice = excluded.notice,\n    disclosure = excluded.disclosure\nWHERE messages.seq IS NULL OR excluded.seq >= messages.seq";
            }
            String strConcat = "INSERT INTO messages (room_id, id, seq, origin, send_state, kind, channel, text, at,\n    parts, reply_to, attachments, files, pages, duration_s, request, path, title,\n    inline_images, inline_files, inline_pages, app_references, app_reference_cards,\n    image_meta, file_meta, video_meta, mine, sender, system, input_context,\n    notice, disclosure)\nVALUES (?, ?, ?, ?, NULL, ?, ?, ?, ?,\n    ?, ?, ?, ?, ?, ?, ?, ?,\n    ?, ?, ?, ?, ?,\n    ?, ?, ?, ?, ?, ?,\n    ?, ?, ?, ?)\n".concat(str2);
            String str3 = sm2Var.b;
            String str4 = (xn2Var == xn2.a ? g72.LIVE : g72.SYNC).a;
            String str5 = sm2Var.a;
            String str6 = sm2Var.f;
            String str7 = sm2Var.c;
            if (str7 == null) {
                str7 = "";
            }
            Double dValueOf = Double.valueOf(sm2Var.d);
            ow5 ow5Var = ow5.a;
            String strD2 = s92.d(new t30(ow5Var, 0), sm2Var.j);
            String strD3 = s92.d(gf2.Companion.serializer(), sm2Var.k);
            w3b w3bVar = w3b.a;
            String strD4 = s92.d(new t30(w3bVar, 0), sm2Var.g);
            String strD5 = s92.d(new t30(w3bVar, 0), sm2Var.h);
            ca2 ca2Var = da2.Companion;
            KSerializer kSerializerSerializer = ca2Var.serializer();
            kSerializerSerializer.getClass();
            String strD6 = s92.d(new t30(kSerializerSerializer, 0), sm2Var.i);
            Integer num2 = sm2Var.l;
            Double dValueOf2 = num2 != null ? Double.valueOf(num2.intValue()) : null;
            String strD7 = s92.d(bh.Companion.serializer(), sm2Var.m);
            String str8 = sm2Var.n;
            String str9 = sm2Var.o;
            kotlinx.serialization.KSerializer ki5Var = s92.a;
            Double d = dValueOf2;
            String strD8 = s92.d(ki5Var, sm2Var.p);
            String strD9 = s92.d(ki5Var, sm2Var.q);
            String strD10 = s92.d(xce.b(w3bVar, ca2Var.serializer()), sm2Var.r);
            String strD11 = s92.d(ki5Var, sm2Var.s);
            Map map = sm2Var.t;
            String strI = map != null ? new t96(map).i() : null;
            String strD12 = s92.d(xce.b(w3bVar, j12.Companion.serializer()), sm2Var.u);
            String strD13 = s92.d(xce.b(w3bVar, vz1.Companion.serializer()), sm2Var.v);
            String strD14 = s92.d(xce.b(w3bVar, io2.Companion.serializer()), sm2Var.w);
            Boolean bool = sm2Var.x;
            if (bool != null) {
                lValueOf = Long.valueOf(bool.booleanValue() ? 1L : 0L);
            } else {
                lValueOf = null;
            }
            pd2 pd2Var = qd2.Companion;
            String strD15 = s92.d(pd2Var.serializer(), sm2Var.y);
            String str10 = sm2Var.z;
            if (str10 != null) {
                l86 l86Var = ko2.a;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                qd2 qd2Var = sm2Var.actor;
                if (qd2Var != null) {
                }
                qd2 qd2Var2 = sm2Var.target;
                if (qd2Var2 != null) {
                }
                String str11 = sm2Var.o;
                if (str11 != null) {
                }
                List list = sm2Var.inputSeqs;
                if (list != null) {
                }
                String str12 = sm2Var.reason;
                if (str12 != null) {
                }
                strD = l86Var.d(b.Companion.serializer(), new c(linkedHashMap));
            } else {
                str6 = str6;
                strD = null;
            }
            brbVar.a("messages", str, strConcat, str, str3, num, str4, str5, str6, str7, dValueOf, strD2, strD3, strD4, strD5, strD6, d, strD7, str8, str9, strD8, strD9, strD10, strD11, strI, strD12, strD13, strD14, lValueOf, strD15, strD, s92.d(tl2.Companion.serializer(), sm2Var.context), s92.d(fo2.Companion.serializer(), sm2Var.notice), s92.d(ki5Var, sm2Var.disclosure));
        }
    }

    public static final String i(String str, String str2, kotlinx.serialization.KSerializer ki5Var, String str3) {
        Map map = (Map) s92.b(str3, ki5Var);
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        Object objRemove = linkedHashMap.remove(str);
        if (objRemove != null) {
            linkedHashMap.put(str2, objRemove);
        }
        return s92.d(ki5Var, linkedHashMap.isEmpty() ? null : linkedHashMap);
    }

    public static final String j(String str, String str2, String str3) {
        ArrayList arrayList;
        w3b w3bVar = w3b.a;
        t30 t30Var = new t30(w3bVar, 0);
        List<String> list = (List) s92.b(str3, new t30(w3bVar, 0));
        if (list != null) {
            arrayList = new ArrayList(at2.e(list, 10));
            for (String str4 : list) {
                if (x16.d(str4, str)) {
                    str4 = str2;
                }
                arrayList.add(str4);
            }
        } else {
            arrayList = null;
        }
        return s92.d(t30Var, arrayList);
    }

    public static void l(brb brbVar, String str) {
        brbVar.a("messages", str, "DELETE FROM messages WHERE room_id = ?", str);
        brbVar.a("reactions", str, "DELETE FROM reactions WHERE room_id = ?", str);
        brbVar.a("reaction_overlay", str, "DELETE FROM reaction_overlay WHERE room_id = ?", str);
        brbVar.a("card_states", str, "DELETE FROM card_states WHERE room_id = ?", str);
        brbVar.a("card_answer_overlay", str, "DELETE FROM card_answer_overlay WHERE room_id = ?", str);
        brbVar.a("pushed_messages", str, "DELETE FROM pushed_messages WHERE room_id = ?", str);
        brbVar.a("hidden_parts", str, "DELETE FROM hidden_parts WHERE room_id = ?", str);
        brbVar.a("rooms", str, "DELETE FROM rooms WHERE room_id = ?", str);
    }

    public static void n(brb brbVar, String str) {
        brbVar.a("rooms", str, "INSERT OR IGNORE INTO rooms (room_id) VALUES (?)", str);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02e8  */
    public static List o(bo9 bo9Var, String str, List list) {
        Object next;
        cz1 cz1VarA;
        bo9 bo9Var2 = bo9Var;
        if (list.isEmpty()) {
            return vj4.a;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList = new ArrayList(at2.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((f72) it.next()).e.b);
        }
        ArrayList arrayListU0 = zs2.u0(500, 500, arrayList);
        int size = arrayListU0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListU0.get(i2);
            i2++;
            List list2 = (List) obj;
            String strP = zs2.P(list2, ", ", null, null, new q82(15), 30);
            u32 u32Var = new u32(2);
            ArrayList arrayList2 = u32Var.a;
            arrayList2.add(str);
            u32Var.a(list2.toArray(new String[i]));
            Object[] array = arrayList2.toArray(new Object[arrayList2.size()]);
            Iterator it2 = at2.k("reactions", "reaction_overlay").iterator();
            while (it2.hasNext()) {
                s92.h(bo9Var2, qz3.j("SELECT target_id, part, actor, emoji, at FROM ", (String) it2.next(), " WHERE room_id = ? AND target_id IN (", strP, ")"), Arrays.copyOf(array, array.length), new t82(map, 0));
            }
            s92.h(bo9Var2, by8.m("SELECT id, state, option_id, option_ids, screenshot, seq FROM card_states WHERE room_id = ? AND id IN (", strP, ")"), Arrays.copyOf(array, array.length), new t82(map2, 1));
            s92.h(bo9Var2, ig0.l(new StringBuilder("SELECT id, state, option_id, option_ids FROM card_answer_overlay WHERE room_id = ? AND id IN ("), strP, ")"), Arrays.copyOf(array, array.length), new t82(map3, 2));
            i = 0;
        }
        b92 b92Var = (b92) s92.h(bo9Var2, "SELECT kind, cursor_seq, backfill_seq, backfill_done, projection_version FROM rooms WHERE room_id = ? AND listed = 1", new Object[]{str}, new q82(16));
        String str2 = b92Var != null ? b92Var.a : null;
        int i3 = b92Var != null ? b92Var.b : 0;
        Integer num = b92Var != null ? b92Var.d : false ? 0 : b92Var != null ? b92Var.c : null;
        boolean z = (b92Var != null ? b92Var.e : null) != null && (x16.d(str2, "character") || x16.d(str2, "character_direct"));
        z79 z79Var = new z79();
        z79 z79Var2 = new z79();
        Iterator it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (((f72) next).e.e == null);
        f72 f72Var = (f72) next;
        Integer num2 = f72Var != null ? f72Var.e.e : null;
        if (z && num2 != null) {
            s92.h(bo9Var2, "SELECT id, seq FROM messages WHERE room_id = ? AND kind = 'user' AND channel = 'chat' AND seq < ? ORDER BY seq DESC LIMIT 1", new Object[]{str, num2}, new lx1(6, z79Var, z79Var2));
        }
        Map map4 = (Map) s92.h(bo9Var2, "SELECT message_id, part FROM hidden_parts WHERE room_id = ?", new Object[]{str}, new q82(14));
        Integer numI = s92.i(bo9Var2, "SELECT hidden_seq FROM rooms WHERE room_id = ?", str);
        int iIntValue = numI != null ? numI.intValue() : 0;
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            f72 f72Var2 = (f72) it4.next();
            sm2 sm2Var = f72Var2.e;
            Integer num3 = sm2Var.e;
            boolean z2 = z;
            String str3 = sm2Var.b;
            Iterator it5 = it4;
            Integer num4 = num;
            if (num3 != null && x16.d(sm2Var.a, "user") && x16.d(sm2Var.f, "chat")) {
                z79Var.a = str3;
                z79Var2.a = num3;
            }
            Map map5 = (HashMap) map.get(str3);
            if (map5 == null) {
                map5 = wj4.a;
            }
            Collection collectionValues = map5.values();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : collectionValues) {
                String str4 = ((vd2) obj2).a;
                if (str4 != null && str4.length() != 0) {
                    arrayList4.add(obj2);
                }
            }
            List listF0 = zs2.f0(arrayList4, new xc0(new e25(11), 1));
            hn2 hn2Var = (hn2) map2.get(str3);
            d72 d72Var = (d72) map3.get(str3);
            Set set = (Set) map4.get(str3);
            if (set == null) {
                set = zj4.a;
            }
            cz1 cz1VarC = fle.c(f72Var2, listF0, hn2Var, d72Var, set);
            if (cz1VarC == null) {
                cz1VarA = null;
            } else {
                Integer num5 = cz1VarC.i;
                cz1 cz1VarA2 = (num5 == null || num5.intValue() > iIntValue) ? cz1VarC : cz1.a(cz1VarC, null, null, null, null, null, null, null, null, null, null, null, null, -134217729, 63);
                Integer num6 = (Integer) z79Var2.a;
                if (!z2 || num5 == null || num5.intValue() > i3 || num6 == null || num4 == null || num6.intValue() < num4.intValue() || num6.intValue() >= num5.intValue() || cz1VarA2.b != bz1.ASSISTANT || !x16.d(cz1VarA2.j, "chat")) {
                    cz1VarA = cz1VarA2;
                } else {
                    gf2 gf2Var = cz1VarA2.v;
                    if ((gf2Var != null ? gf2Var.a : null) == null) {
                        cz1VarA = cz1VarA2;
                    } else if (x16.d(gf2Var != null ? gf2Var.a : null, z79Var.a)) {
                        cz1VarA = cz1.a(cz1VarA2, null, null, null, null, null, null, null, null, null, null, null, null, -8388609, 63);
                    } else {
                        cz1VarA = cz1VarA2;
                    }
                }
            }
            if (cz1VarA != null) {
                arrayList3.add(cz1VarA);
            }
            bo9Var2 = bo9Var;
            it4 = it5;
            z = z2;
            num = num4;
        }
        return C(bo9Var2, arrayList3);
    }

    public static List q(bo9 bo9Var, String str, Integer num, int i, boolean z) {
        String str2 = num == null ? "seq IS NOT NULL" : "seq > ?2";
        String str3 = z ? "AND (kind IN ('call', 'agent_request') OR channel = 'chat')" : "";
        StringBuilder sbO = ig0.o("\n            SELECT *, seq AS feed_order, 0 AS provisional_order FROM messages\n            WHERE room_id = ?1 AND ", str2, " ", str3, "\n            UNION ALL\n            SELECT *, send_after_seq AS feed_order, 1 AS provisional_order FROM messages\n            WHERE room_id = ?1 AND seq IS NULL ");
        sbO.append(str3);
        sbO.append("\n            ORDER BY feed_order DESC, provisional_order DESC, local_order DESC LIMIT ?3\n            ");
        String strJ = e4b.j(sbO.toString());
        Object[] objArr = {str, num, Integer.valueOf(i)};
        ho9 ho9VarT0 = bo9Var.t0(strJ);
        try {
            s92.a(ho9VarT0, objArr);
            ArrayList arrayListF = s92.f(new th3(ho9VarT0));
            iad.i(ho9VarT0, null);
            return arrayListF;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                iad.i(ho9VarT0, th);
                throw th2;
            }
        }
    }

    public static void r(brb brbVar, qd2 qd2Var, double d) {
        if (qd2Var == null || qd2Var.a.length() == 0) {
            return;
        }
        brbVar.a("profiles", null, "INSERT INTO profiles (user_id, handle, display_name, avatar_url, character_avatar_url,\n    character_name, seen_at)\nVALUES (?, ?, ?, ?, ?, ?, ?)\nON CONFLICT (user_id) DO UPDATE SET\n    handle = excluded.handle, display_name = excluded.display_name,\n    avatar_url = excluded.avatar_url,\n    character_avatar_url = excluded.character_avatar_url,\n    character_name = excluded.character_name, seen_at = excluded.seen_at\nWHERE excluded.seen_at >= profiles.seen_at\n    AND (profiles.handle IS NOT excluded.handle\n        OR profiles.display_name IS NOT excluded.display_name\n        OR profiles.avatar_url IS NOT excluded.avatar_url\n        OR profiles.character_avatar_url IS NOT excluded.character_avatar_url\n        OR profiles.character_name IS NOT excluded.character_name)", qd2Var.a, qd2Var.b, qd2Var.c, qd2Var.d, qd2Var.e, qd2Var.f, Double.valueOf(d));
    }

    public static Map u(bo9 bo9Var, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listO0 = zs2.o0(zs2.t0(arrayList2));
        if (listO0.isEmpty()) {
            return wj4.a;
        }
        HashMap map = new HashMap();
        ArrayList arrayListU0 = zs2.u0(500, 500, listO0);
        int size2 = arrayListU0.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayListU0.get(i2);
            i2++;
            List list = (List) obj2;
            String strM = by8.m("SELECT * FROM profiles WHERE user_id IN (", zs2.P(list, ", ", null, null, new q82(17), 30), ")");
            String[] strArr = (String[]) list.toArray(new String[0]);
            s92.h(bo9Var, strM, Arrays.copyOf(strArr, strArr.length), new t82(map, 3));
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(String str, om2 om2Var, boolean z, mc3 mc3Var) {
        i92 i92Var;
        if (mc3Var instanceof i92) {
            i92Var = (i92) mc3Var;
            int i = i92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                i92Var.c = i - Integer.MIN_VALUE;
            } else {
                i92Var = new i92(this, mc3Var);
            }
        } else {
            i92Var = new i92(this, mc3Var);
        }
        Object obj = i92Var.a;
        int i2 = i92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 ppVar = new pp(this, str, z, om2Var, 2);
            i92Var.c = 1;
            Object objP = P(ppVar, i92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object B(tm2 tm2Var, List list, h9b h9bVar) {
        Object objP = P(new uj0(tm2Var, list, this, System.currentTimeMillis() / 1000.0d), h9bVar);
        return objP == af3.a ? objP : kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(String str, String str2, double d, mc3 mc3Var) {
        j92 j92Var;
        if (mc3Var instanceof j92) {
            j92Var = (j92) mc3Var;
            int i = j92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                j92Var.c = i - Integer.MIN_VALUE;
            } else {
                j92Var = new j92(this, mc3Var);
            }
        } else {
            j92Var = new j92(this, mc3Var);
        }
        Object obj = j92Var.a;
        int i2 = j92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 uj0Var = new uj0(str, d, str2);
            j92Var.c = 1;
            Object objP = P(uj0Var, j92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object F(String str, un2 un2Var) {
        return x(new ty(this, str, 17), un2Var);
    }

    public final void G(brb brbVar, String str, om2 om2Var) {
        n(brbVar, str);
        List list = om2Var.c;
        List list2 = om2Var.d;
        List list3 = vj4.a;
        if (list2 == null) {
            list2 = list3;
        }
        List list4 = om2Var.e;
        if (list4 != null) {
            list3 = list4;
        }
        b(brbVar, str, new en2(list, list2, list3), xn2.b);
        List list5 = om2Var.c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list5.iterator();
        while (it.hasNext()) {
            Integer num = ((sm2) it.next()).e;
            if (num != null) {
                arrayList.add(num);
            }
        }
        Integer num2 = om2Var.f;
        int iIntValue = (num2 == null && (num2 = (Integer) zs2.S(arrayList)) == null) ? 0 : num2.intValue();
        Integer num3 = om2Var.b;
        int iIntValue2 = num3 != null ? num3.intValue() : 0;
        String str2 = om2Var.g;
        Integer num4 = om2Var.h;
        Integer numValueOf = Integer.valueOf(num4 != null ? num4.intValue() : 0);
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        Integer num5 = (Integer) zs2.U(arrayList);
        brbVar.a("rooms", str, "UPDATE rooms SET log_epoch = ?, projection_version = ?,\n    cursor_seq = ?, backfill_seq = ?, backfill_done = 0,\n    read_seq = max(read_seq, ?),\n    read_acked_seq = max(read_acked_seq, ?)\nWHERE room_id = ?", str2, numValueOf, numValueOf2, Integer.valueOf(num5 != null ? num5.intValue() : iIntValue + 1), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue2), str);
        z(brbVar, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(final String str, final String str2, final String str3, final String str4, final List list, final double d, kotlin.coroutines.Continuation<Object> mc3Var) {
        k92 k92Var;
        if (mc3Var instanceof k92) {
            k92Var = (k92) mc3Var;
            int i = k92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k92Var.c = i - Integer.MIN_VALUE;
            } else {
                k92Var = new k92(this, mc3Var);
            }
        } else {
            k92Var = new k92(this, mc3Var);
        }
        Object obj = k92Var.a;
        int i2 = k92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 function1 = new Function1() { // from class: f82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    brb brbVar = (brb) obj2;
                    brbVar.getClass();
                    String strD = s92.d(kotlinx.serialization.builtins.BuiltinSerializersKt.ListSerializer(w3b.a), list);
                    Double dValueOf = Double.valueOf(d);
                    String str5 = str;
                    return Integer.valueOf(brbVar.a("card_answer_overlay", str5, "INSERT INTO card_answer_overlay (room_id, id, state, option_id, option_ids, created_at)\nVALUES (?, ?, ?, ?, ?, ?)\nON CONFLICT (room_id, id) DO UPDATE SET\n    state = excluded.state, option_id = excluded.option_id, option_ids = excluded.option_ids,\n    created_at = excluded.created_at", str5, str2, str3, str4, strD, dValueOf));
                }
            };
            k92Var.c = 1;
            Object objP = P(function1, k92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(String str, jx1 jx1Var, mc3 mc3Var) {
        l92 l92Var;
        if (mc3Var instanceof l92) {
            l92Var = (l92) mc3Var;
            int i = l92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                l92Var.c = i - Integer.MIN_VALUE;
            } else {
                l92Var = new l92(this, mc3Var);
            }
        } else {
            l92Var = new l92(this, mc3Var);
        }
        Object obj = l92Var.a;
        int i2 = l92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            String str2 = jx1Var.a;
            String str3 = jx1Var.a;
            df2 df2Var = jx1Var.b;
            Function1 fzVar = new fz(this, str, (d4b.P(str2) && df2Var == null) ? "" : str3, (d4b.P(str3) && df2Var == null) ? null : s92.d(df2.Companion.serializer(), df2Var));
            l92Var.c = 1;
            Object objP = P(fzVar, l92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(kotlin.coroutines.Continuation<Object> mc3Var, String str, boolean z) {
        m92 m92Var;
        if (mc3Var instanceof m92) {
            m92Var = (m92) mc3Var;
            int i = m92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                m92Var.c = i - Integer.MIN_VALUE;
            } else {
                m92Var = new m92(this, mc3Var);
            }
        } else {
            m92Var = new m92(this, mc3Var);
        }
        Object obj = m92Var.a;
        int i2 = m92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 k82Var = new k82(str, 0, z);
            m92Var.c = 1;
            Object objP = P(k82Var, m92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(kotlin.coroutines.Continuation<Object> mc3Var, final String str, final boolean z) {
        n92 n92Var;
        if (mc3Var instanceof n92) {
            n92Var = (n92) mc3Var;
            int i = n92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                n92Var.c = i - Integer.MIN_VALUE;
            } else {
                n92Var = new n92(this, mc3Var);
            }
        } else {
            n92Var = new n92(this, mc3Var);
        }
        Object obj = n92Var.a;
        int i2 = n92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            final double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
            Function1 function1 = new Function1() { // from class: o82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    brb brbVar = (brb) obj2;
                    brbVar.getClass();
                    boolean z2 = z;
                    Double dValueOf = z2 ? Double.valueOf(dCurrentTimeMillis) : null;
                    Long lValueOf = Long.valueOf(z2 ? 1L : 0L);
                    String str2 = str;
                    return Integer.valueOf(brbVar.a("rooms", str2, "UPDATE rooms SET pinned_at = ? WHERE room_id = ? AND (pinned_at IS NOT NULL) <> ?", dValueOf, str2, lValueOf));
                }
            };
            n92Var.c = 1;
            Object objP = P(function1, n92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L(final String str, final String str2, final int i, final String str3, final double d, mc3 mc3Var) {
        o92 o92Var;
        if (mc3Var instanceof o92) {
            o92Var = (o92) mc3Var;
            int i2 = o92Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o92Var.c = i2 - Integer.MIN_VALUE;
            } else {
                o92Var = new o92(this, mc3Var);
            }
        } else {
            o92Var = new o92(this, mc3Var);
        }
        Object obj = o92Var.a;
        int i3 = o92Var.c;
        if (i3 == 0) {
            ac5.d(obj);
            Function1 function1 = new Function1() { // from class: m82
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    brb brbVar = (brb) obj2;
                    brbVar.getClass();
                    Integer numI = s92.i(brbVar.a, "SELECT coalesce(max(local_stamp), 0) + 1 FROM reaction_overlay", new Object[0]);
                    int iIntValue = numI != null ? numI.intValue() : 1;
                    Integer numValueOf = Integer.valueOf(i);
                    double d2 = d;
                    Double dValueOf = Double.valueOf(d2);
                    Integer numValueOf2 = Integer.valueOf(iIntValue);
                    Double dValueOf2 = Double.valueOf(d2);
                    String str4 = str;
                    return Integer.valueOf(brbVar.a("reaction_overlay", str4, "INSERT INTO reaction_overlay\n    (room_id, target_id, part, actor, emoji, at, local_stamp, created_at)\nVALUES (?, ?, ?, 'user', ?, ?, ?, ?)\nON CONFLICT (room_id, target_id, part, actor) DO UPDATE SET\n    emoji = excluded.emoji, at = excluded.at, local_stamp = excluded.local_stamp,\n    created_at = excluded.created_at", str4, str2, numValueOf, str3, dValueOf, numValueOf2, dValueOf2));
                }
            };
            o92Var.c = 1;
            Object objP = P(function1, o92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(String str, String str2, String str3, String str4, mc3 mc3Var) {
        p92 p92Var;
        if (mc3Var instanceof p92) {
            p92Var = (p92) mc3Var;
            int i = p92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                p92Var.c = i - Integer.MIN_VALUE;
            } else {
                p92Var = new p92(this, mc3Var);
            }
        } else {
            p92Var = new p92(this, mc3Var);
        }
        Object obj = p92Var.a;
        int i2 = p92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 d82Var = new d82(str, str3, str4, str2, 1);
            p92Var.c = 1;
            Object objP = P(d82Var, p92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void O(brb brbVar, hl2 hl2Var, double d) {
        bo9 bo9Var = brbVar.a;
        qd2 qd2Var = hl2Var.d;
        int i = hl2Var.f;
        Integer num = hl2Var.m;
        int i2 = hl2Var.g;
        r(brbVar, qd2Var, d);
        String str = hl2Var.a;
        vb8 vb8Var = (vb8) s92.h(bo9Var, "SELECT read_seq, unread FROM rooms WHERE room_id = ?", new Object[]{str}, new q82(4));
        int iIntValue = vb8Var != null ? ((Number) vb8Var.a).intValue() : 0;
        int iIntValue2 = vb8Var != null ? ((Number) vb8Var.b).intValue() : 0;
        boolean z = num != null && i2 < iIntValue;
        if (!z) {
            Set set = c72.a;
            str.getClass();
            if (s92.k(bo9Var, "DELETE FROM pushed_messages WHERE room_id = ? AND seq <= ?", str, Long.valueOf(i)) > 0) {
                brbVar.b("pushed_messages", str);
            }
        }
        if (!z) {
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                Object[] objArr = {str, Integer.valueOf(Math.max(iIntValue, i2))};
                ho9 ho9VarT0 = bo9Var.t0("SELECT * FROM messages\nWHERE room_id = ? AND origin != 'send' AND seq > ?\n    AND (kind IN ('call', 'agent_request') OR channel = 'chat') AND (kind IN ('assistant', 'agent_request') OR (kind = 'user' AND mine = 0))");
                try {
                    s92.a(ho9VarT0, objArr);
                    th3 th3Var = new th3(ho9VarT0);
                    iIntValue2 = 0;
                    while (th3Var.a.p0()) {
                        iIntValue2 += M(s92.e(th3Var));
                    }
                    iad.i(ho9VarT0, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        iad.i(ho9VarT0, th);
                        throw th2;
                    }
                }
            }
        }
        String str2 = hl2Var.a;
        String str3 = hl2Var.b;
        String str4 = hl2Var.c;
        String strD = s92.d(qd2.Companion.serializer(), hl2Var.d);
        Integer numValueOf = Integer.valueOf(hl2Var.e);
        Integer numValueOf2 = Integer.valueOf(i);
        String str5 = hl2Var.h;
        String str6 = hl2Var.i;
        Double dG = str6 != null ? s92.g(str6) : null;
        Integer numValueOf3 = Integer.valueOf(i2);
        Integer numValueOf4 = Integer.valueOf(i2);
        Boolean bool = hl2Var.l;
        Long lValueOf = Long.valueOf(bool != null ? bool.booleanValue() : false ? 1L : 0L);
        Integer numValueOf5 = Integer.valueOf(iIntValue2);
        Boolean bool2 = hl2Var.n;
        Long lValueOf2 = Long.valueOf(bool2 != null ? bool2.booleanValue() : false ? 1L : 0L);
        String str7 = hl2Var.o;
        Double dG2 = str7 != null ? s92.g(str7) : null;
        Integer num2 = hl2Var.p;
        Integer numValueOf6 = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        String str8 = hl2Var.q;
        Double dG3 = str8 != null ? s92.g(str8) : null;
        String str9 = hl2Var.r;
        String str10 = str9 == null ? "" : str9;
        String str11 = hl2Var.s;
        String str12 = str11 == null ? "" : str11;
        String str13 = hl2Var.t;
        Double dG4 = str13 != null ? s92.g(str13) : null;
        Boolean bool3 = hl2Var.u;
        brbVar.a("rooms", str2, "INSERT INTO rooms (room_id, kind, title, peer, member_count, last_seq, role,\n    last_event_at, listed, read_seq, read_acked_seq, observer, unread, muted,\n    pinned_at, peer_read_seq, peer_read_at, request_id, request_role,\n    peer_joined_at, extra_conversation_unread)\nVALUES (?, ?, ?, ?, ?, ?, ?, ?, 1, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)\nON CONFLICT (room_id) DO UPDATE SET\n    kind = excluded.kind, title = excluded.title, peer = excluded.peer,\n    member_count = excluded.member_count, last_seq = excluded.last_seq,\n    role = excluded.role, last_event_at = excluded.last_event_at, listed = 1,\n    read_seq = max(rooms.read_seq, excluded.read_seq),\n    read_acked_seq = max(rooms.read_acked_seq, excluded.read_acked_seq),\n    observer = excluded.observer, unread = excluded.unread, muted = excluded.muted,\n    pinned_at = excluded.pinned_at,\n    peer_read_seq = max(rooms.peer_read_seq, excluded.peer_read_seq),\n    peer_read_at = CASE WHEN excluded.peer_read_seq >= rooms.peer_read_seq\n        THEN excluded.peer_read_at ELSE rooms.peer_read_at END,\n    request_id = excluded.request_id, request_role = excluded.request_role,\n    peer_joined_at = excluded.peer_joined_at,\n    extra_conversation_unread = excluded.extra_conversation_unread\nWHERE rooms.kind IS NOT excluded.kind OR rooms.title IS NOT excluded.title\n    OR rooms.peer IS NOT excluded.peer\n    OR rooms.member_count IS NOT excluded.member_count\n    OR rooms.last_seq IS NOT excluded.last_seq OR rooms.role IS NOT excluded.role\n    OR rooms.last_event_at IS NOT excluded.last_event_at OR rooms.listed IS NOT 1\n    OR rooms.read_seq < excluded.read_seq\n    OR rooms.read_acked_seq < excluded.read_acked_seq\n    OR rooms.observer IS NOT excluded.observer\n    OR rooms.unread IS NOT excluded.unread OR rooms.muted IS NOT excluded.muted\n    OR rooms.pinned_at IS NOT excluded.pinned_at\n    OR rooms.peer_read_seq < excluded.peer_read_seq\n    OR (excluded.peer_read_seq >= rooms.peer_read_seq\n        AND rooms.peer_read_at IS NOT excluded.peer_read_at)\n    OR rooms.request_id IS NOT excluded.request_id\n    OR rooms.request_role IS NOT excluded.request_role\n    OR rooms.peer_joined_at IS NOT excluded.peer_joined_at\n    OR rooms.extra_conversation_unread IS NOT excluded.extra_conversation_unread", str2, str3, str4, strD, numValueOf, numValueOf2, str5, dG, numValueOf3, numValueOf4, lValueOf, numValueOf5, lValueOf2, dG2, numValueOf6, dG3, str10, str12, dG4, Long.valueOf(bool3 != null ? bool3.booleanValue() : false ? 1L : 0L));
    }

    public final Object P(Function1 function1, kotlin.coroutines.Continuation<Object> lc3Var) {
        return qce.g(this.c, new h92(this, function1, null, 1), lc3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, i72 i72Var, mc3 mc3Var) {
        v82 v82Var;
        if (mc3Var instanceof v82) {
            v82Var = (v82) mc3Var;
            int i = v82Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                v82Var.c = i - Integer.MIN_VALUE;
            } else {
                v82Var = new v82(this, mc3Var);
            }
        } else {
            v82Var = new v82(this, mc3Var);
        }
        Object obj = v82Var.a;
        int i2 = v82Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 lx1Var = new lx1(5, str, i72Var);
            v82Var.c = 1;
            Object objP = P(lx1Var, v82Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object d(String str, ln2 ln2Var, Integer num, rn2 rn2Var) {
        en2 en2Var;
        List list = null;
        if (ln2Var instanceof jn2) {
            en2Var = new en2(at2.j(((jn2) ln2Var).a), list, list, 6);
        } else if (ln2Var instanceof kn2) {
            en2Var = new en2(list, at2.j(((kn2) ln2Var).a), list, 5);
        } else {
            if (!(ln2Var instanceof in2)) {
                d21.g();
                return null;
            }
            en2Var = new en2(list, list, at2.j(((in2) ln2Var).a), 3);
        }
        Object objP = P(new or(this, str, en2Var, num, 4), rn2Var);
        return objP == af3.a ? objP : kotlin.Unit.INSTANCE;
    }

    public final Object e(String str, om2 om2Var, un2 un2Var) {
        Object objP = P(new fz(12, this, str, om2Var), un2Var);
        return objP == af3.a ? objP : kotlin.Unit.INSTANCE;
    }

    public final void f() throws ChatMirrorStoreError {
        if (this.h) {
            throw new ChatMirrorStoreError(r92.c);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, String str2, mc3 mc3Var) {
        w82 w82Var;
        if (mc3Var instanceof w82) {
            w82Var = (w82) mc3Var;
            int i = w82Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                w82Var.c = i - Integer.MIN_VALUE;
            } else {
                w82Var = new w82(this, mc3Var);
            }
        } else {
            w82Var = new w82(this, mc3Var);
        }
        Object obj = w82Var.a;
        int i2 = w82Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 k42Var = new k42(str, str2, 3);
            w82Var.c = 1;
            Object objP = P(k42Var, w82Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, String str2, int i, mc3 mc3Var) {
        x82 x82Var;
        if (mc3Var instanceof x82) {
            x82Var = (x82) mc3Var;
            int i2 = x82Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x82Var.c = i2 - Integer.MIN_VALUE;
            } else {
                x82Var = new x82(this, mc3Var);
            }
        } else {
            x82Var = new x82(this, mc3Var);
        }
        Object obj = x82Var.a;
        int i3 = x82Var.c;
        if (i3 == 0) {
            ac5.d(obj);
            Function1 p82Var = new p82(str, i, 1, str2);
            x82Var.c = 1;
            Object objP = P(p82Var, x82Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, String str2, int i, String str3, mc3 mc3Var) {
        z82 z82Var;
        if (mc3Var instanceof z82) {
            z82Var = (z82) mc3Var;
            int i2 = z82Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z82Var.c = i2 - Integer.MIN_VALUE;
            } else {
                z82Var = new z82(this, mc3Var);
            }
        } else {
            z82Var = new z82(this, mc3Var);
        }
        Object obj = z82Var.a;
        int i3 = z82Var.c;
        if (i3 == 0) {
            ac5.d(obj);
            Function1 uhVar = new uh(str, i, str3, str2);
            z82Var.c = 1;
            Object objP = P(uhVar, z82Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, String str2, mc3 mc3Var) {
        a92 a92Var;
        if (mc3Var instanceof a92) {
            a92Var = (a92) mc3Var;
            int i = a92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                a92Var.c = i - Integer.MIN_VALUE;
            } else {
                a92Var = new a92(this, mc3Var);
            }
        } else {
            a92Var = new a92(this, mc3Var);
        }
        Object obj = a92Var.a;
        int i2 = a92Var.c;
        int i3 = 1;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 k42Var = new k42(str, str2, i3);
            a92Var.c = 1;
            Object objP = P(k42Var, a92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, String str2, int i, mc3 mc3Var) {
        e92 e92Var;
        if (mc3Var instanceof e92) {
            e92Var = (e92) mc3Var;
            int i2 = e92Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e92Var.c = i2 - Integer.MIN_VALUE;
            } else {
                e92Var = new e92(this, mc3Var);
            }
        } else {
            e92Var = new e92(this, mc3Var);
        }
        Object obj = e92Var.a;
        int i3 = e92Var.c;
        if (i3 == 0) {
            ac5.d(obj);
            Function1 p82Var = new p82(str, i, 0, str2);
            e92Var.c = 1;
            Object objP = P(p82Var, e92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(String str, int i, mc3 mc3Var) {
        f92 f92Var;
        if (mc3Var instanceof f92) {
            f92Var = (f92) mc3Var;
            int i2 = f92Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f92Var.c = i2 - Integer.MIN_VALUE;
            } else {
                f92Var = new f92(this, mc3Var);
            }
        } else {
            f92Var = new f92(this, mc3Var);
        }
        Object obj = f92Var.a;
        int i3 = f92Var.c;
        if (i3 == 0) {
            ac5.d(obj);
            Function1 l82Var = new l82(this, str, i);
            f92Var.c = 1;
            Object objP = P(l82Var, f92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final ie3 t(zk7 zk7Var, e72 e72Var, Function1 function1, Function1 function2) throws ChatMirrorStoreError {
        f();
        u18 u18Var = new u18(zk7Var, new kotlin.jvm.functions.Function1<u18, Object>() {
            @Override public Object invoke(u18 listener) {
                listener.getClass();
                q92.this.f.remove(listener);
                return kotlin.Unit.INSTANCE;
            }
        });
        this.f.add(u18Var);
        if (e72Var == e72.a) {
            function2.invoke(y(function1));
        } else {
            // Original trySend result was ignored. Java's public offer API throws
            // on a closed channel; retain the original ignored-closed result.
            try { u18Var.c.offer(kotlin.Unit.INSTANCE); }
            catch (Exception failure) { if (!u18Var.c.isClosedForSend()) throw failure; }
        }
        u18Var.d = qce.f(this.e, null, null, new ln(u18Var, this, function1, function2, (kotlin.coroutines.Continuation<Object>) null), 3);
        return new ie3(u18Var, 11);
    }

    public final void v(Set set) {
        String str;
        String str2;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = this.f.iterator();
        it.getClass();
        while (it.hasNext()) {
            u18 u18Var = (u18) it.next();
            Set<qj7> set2 = set;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                for (qj7 qj7Var : set2) {
                    zk7 zk7Var = u18Var.a;
                    qj7Var.getClass();
                    if (((Set) zk7Var.b).contains(qj7Var.a) && ((str = (String) zk7Var.c) == null || (str2 = qj7Var.b) == null || str2.equals(str))) {
                        // Original trySend result was ignored. Java's public offer API throws
            // on a closed channel; retain the original ignored-closed result.
            try { u18Var.c.offer(kotlin.Unit.INSTANCE); }
            catch (Exception failure) { if (!u18Var.c.isClosedForSend()) throw failure; }
                        break;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(double d, mc3 mc3Var) {
        g92 g92Var;
        if (mc3Var instanceof g92) {
            g92Var = (g92) mc3Var;
            int i = g92Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                g92Var.c = i - Integer.MIN_VALUE;
            } else {
                g92Var = new g92(this, mc3Var);
            }
        } else {
            g92Var = new g92(this, mc3Var);
        }
        Object obj = g92Var.a;
        int i2 = g92Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            Function1 j82Var = new j82(0, d);
            g92Var.c = 1;
            Object objP = P(j82Var, g92Var);
            Object obj2 = af3.a;
            if (objP == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object x(Function1 function1, kotlin.coroutines.Continuation<Object> lc3Var) {
        return qce.g(this.d, new h92(this, function1, null, 0), lc3Var);
    }

    public final Object y(Function1 function1) throws ChatMirrorStoreError, InterruptedException {
        f();
        vp vpVar = this.a;
        ArrayBlockingQueue arrayBlockingQueue = (ArrayBlockingQueue) vpVar.e;
        if (vpVar.a) {
            bo9 bo9Var = (bo9) arrayBlockingQueue.take();
            try {
                bo9Var.getClass();
                return function1.invoke(bo9Var);
            } finally {
                arrayBlockingQueue.put(bo9Var);
            }
        }
        ReentrantLock reentrantLock = (ReentrantLock) vpVar.d;
        reentrantLock.lock();
        try {
            return function1.invoke((m1b) vpVar.c);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void z(brb brbVar, String str) {
        bo9 bo9Var = brbVar.a;
        Set set = c72.a;
        bo9Var.getClass();
        str.getClass();
        if (s92.k(bo9Var, "DELETE FROM pushed_messages WHERE room_id = ? AND (\n    seq <= (SELECT read_seq FROM rooms WHERE room_id = ?)\n    OR seq <= (SELECT cursor_seq FROM rooms WHERE room_id = ?)\n    OR seq <= (SELECT COALESCE(MAX(seq), 0) FROM messages\n        WHERE room_id = ? AND origin != 'send'))", str, str, str, str) > 0) {
            brbVar.b("pushed_messages", str);
        }
        k72 k72Var = (k72) s92.h(bo9Var, "SELECT log_epoch, projection_version, cursor_seq, backfill_seq, backfill_done,\n    read_seq\nFROM rooms WHERE room_id = ?", new Object[]{str}, new q82(12));
        if (k72Var == null) {
            return;
        }
        int i = k72Var.f;
        if (k72Var.b != null) {
            Integer num = k72Var.d;
            if (num == null || num.intValue() <= i + 1) {
                if (x16.d(s92.j(bo9Var, "SELECT request_role FROM rooms WHERE room_id = ?", str), "target")) {
                    brbVar.a("rooms", str, "UPDATE rooms SET unread = 0 WHERE room_id = ? AND unread <> 0 AND last_seq <= read_seq", str);
                    return;
                }
                Integer numI = s92.i(bo9Var, "SELECT last_seq FROM rooms WHERE room_id = ?", str);
                int iM = 0;
                if (k72Var.c < (numI != null ? numI.intValue() : 0)) {
                    return;
                }
                Object[] objArr = {str, Integer.valueOf(i)};
                ho9 ho9VarT0 = bo9Var.t0("SELECT * FROM messages\nWHERE room_id = ? AND origin != 'send' AND seq > ?\n    AND (kind IN ('call', 'agent_request') OR channel = 'chat') AND (kind IN ('assistant', 'agent_request') OR (kind = 'user' AND mine = 0))");
                try {
                    s92.a(ho9VarT0, objArr);
                    th3 th3Var = new th3(ho9VarT0);
                    while (th3Var.a.p0()) {
                        iM += M(s92.e(th3Var));
                    }
                    iad.i(ho9VarT0, null);
                    brbVar.a("rooms", str, "UPDATE rooms SET unread = ? WHERE room_id = ? AND unread <> ?", Integer.valueOf(iM), str, Integer.valueOf(iM));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        iad.i(ho9VarT0, th);
                        throw th2;
                    }
                }
            }
        }
    }
}
