package defpackage;

import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import com.pickle.client.app.auth.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class q1 implements Function1 {
    public final Object receiver;
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(Object obj) {
        this.receiver = obj;
        this.a = 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:? A[LOOP:3: B:78:0x0168->B:121:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019f A[EDGE_INSN: B:91:0x019f->B:92:0x019f BREAK  A[LOOP:3: B:78:0x0168->B:121:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object e(Object obj) {
        boolean z;
        Object obj2;
        tc6 tc6Var;
        String b;
        String b2;
        String str;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar;
        Object value;
        uc6 uc6Var;
        String str2;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar2;
        Object value2;
        Map map = (Map) obj;
        map.getClass();
        c7a c7aVar = (c7a) this.receiver;
        Set set = c7a.v;
        c7aVar.getClass();
        Object obj3 = map.get("runtime");
        c cVar = obj3 instanceof c ? (c) obj3 : null;
        if (cVar != null && cVar.containsKey("transfer_code")) {
            b bVar = (b) cVar.get("transfer_code");
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar != null) {
                if (!dVar.c()) {
                    dVar = null;
                }
                if (dVar != null) {
                    str2 = dVar.a();
                    v0bVar2 = c7aVar.m;
                    do {
                        value2 = v0bVar2.getValue();
                    } while (!v0bVar2.a(value2, uc6.a((uc6) value2, str2, false, null, 13)));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : cVar.a.entrySet()) {
                        if (!x16.d((String) entry.getKey(), "transfer_code")) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    c cVar2 = new c(linkedHashMap);
                    if (map.isEmpty()) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                        linkedHashMap2.put("runtime", cVar2);
                        map = linkedHashMap2;
                    } else {
                        map = Collections.singletonMap("runtime", cVar2);
                        map.getClass();
                    }
                }
            }
            str2 = null;
            v0bVar2 = c7aVar.m;
            do {
                value2 = v0bVar2.getValue();
            } while (!v0bVar2.a(value2, uc6.a((uc6) value2, str2, false, null, 13)));
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            while (r0.hasNext()) {
            }
            c cVar22 = new c(linkedHashMap3);
            if (map.isEmpty()) {
            }
        }
        u6a u6aVar = c7aVar.l;
        u6aVar.getClass();
        synchronized (u6aVar.b) {
            try {
                Set set2 = u6a.l;
                Map g = l7d.g(u6aVar.d, (b) map.get("state"));
                Map g2 = l7d.g(u6aVar.e, (b) map.get("runtime"));
                boolean z2 = true;
                if (x16.d(g, u6aVar.d)) {
                    z = false;
                } else {
                    String d = k76.d.d(b.Companion.serializer(), new c(g));
                    byte[] bytes = d.getBytes(rp1.a);
                    bytes.getClass();
                    if (bytes.length <= 262144) {
                        u6aVar.d = g;
                        String str3 = u6aVar.c;
                        if (str3 != null) {
                            ((t8) ((ri9) u6aVar.a.invoke(str3)).b).f("secure.state", d);
                        }
                        z = true;
                    }
                }
                if (x16.d(g2, u6aVar.e)) {
                    z2 = z;
                } else {
                    u6aVar.e = g2;
                }
                if (z2) {
                    u6aVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        b e = c7aVar.l.e("state");
        c cVar3 = e instanceof c ? (c) e : null;
        b bVar2 = cVar3 != null ? (b) cVar3.get("transfer") : null;
        c cVar4 = bVar2 instanceof c ? (c) bVar2 : null;
        if (cVar4 != null) {
            Iterator it = sc6.d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                String str4 = ((sc6) obj2).a;
                Object obj4 = cVar4.get("role");
                d dVar2 = obj4 instanceof d ? (d) obj4 : null;
                if (dVar2 != null) {
                    if (!dVar2.c()) {
                        dVar2 = null;
                    }
                    if (dVar2 != null) {
                        str = dVar2.a();
                        if (!str4.equals(str)) {
                            break;
                        }
                    }
                }
                str = null;
                if (!str4.equals(str)) {
                }
            }
            sc6 sc6Var = (sc6) obj2;
            if (sc6Var != null) {
                String b3 = bfe.b(cVar4, "phase");
                String str5 = b3 == null ? "" : b3;
                String b4 = bfe.b(cVar4, "request_id");
                String str6 = b4 == null ? "" : b4;
                Object obj5 = cVar4.get("device");
                c cVar5 = obj5 instanceof c ? (c) obj5 : null;
                String str7 = (cVar5 == null || (b2 = bfe.b(cVar5, "model")) == null) ? "" : b2;
                Object obj6 = cVar4.get("approver");
                c cVar6 = obj6 instanceof c ? (c) obj6 : null;
                tc6Var = new tc6(sc6Var, str5, str6, str7, (cVar6 == null || (b = bfe.b(cVar6, "model")) == null) ? "" : b, bfe.b(cVar4, "failure"));
                v0bVar = c7aVar.m;
                do {
                    value = v0bVar.getValue();
                    uc6Var = (uc6) value;
                } while (!v0bVar.a(value, new uc6(tc6Var, tc6Var != null ? null : uc6Var.b, tc6Var != null ? false : uc6Var.c, x16.d(tc6Var, uc6Var.a) ? null : uc6Var.d)));
                return kxb.a;
            }
        }
        tc6Var = null;
        v0bVar = c7aVar.m;
        do {
            value = v0bVar.getValue();
            uc6Var = (uc6) value;
        } while (!v0bVar.a(value, new uc6(tc6Var, tc6Var != null ? null : uc6Var.b, tc6Var != null ? false : uc6Var.c, x16.d(tc6Var, uc6Var.a) ? null : uc6Var.d)));
        return kxb.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x087c  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0a4e  */
    /* JADX WARN: Type inference failed for: r12v2, types: [vj4] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r1v140, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v81, types: [b34] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        zr8 zr8Var;
        String m;
        es2 es2Var;
        ds2 ds2Var;
        fs2 fs2Var;
        c g;
        String m2;
        eg k;
        ds2 ds2Var2;
        es2 es2Var2;
        Object pgVar;
        zu4 zu4Var;
        c g2;
        String m3;
        eg k2;
        zu4 zu4Var2;
        n67 n67Var;
        Object obj2;
        String m4;
        c g3;
        String m5;
        eg k3;
        tp1 tp1Var;
        Object obj3;
        ArrayList n;
        tp1 tp1Var2;
        c g4;
        String m6;
        eg k4;
        String m7;
        qdb qdbVar;
        ArrayList n2;
        y81 y81Var;
        x81 x81Var;
        x81 x81Var2;
        String m8;
        ts2 ts2Var;
        ss2 ss2Var;
        oc3 oc3Var;
        c g5;
        eg k5;
        c g6;
        String m9;
        Object obj4;
        uc3 sc3Var;
        Object obj5;
        Object obj6;
        String m10;
        eg k6;
        String m11;
        Integer h;
        int i;
        Integer valueOf;
        boolean z;
        Object value;
        vz9 vz9Var;
        ru2 ru2Var;
        eb6 k7;
        Integer valueOf2;
        int i2 = this.a;
        int i3 = 2;
        boolean z2 = true;
        int r13 = 1;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        kxb kxbVar = kxb.a;
        switch (i2) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                x1 x1Var = (x1) this.receiver;
                jq7 jq7Var = x1Var.S1;
                if (booleanValue) {
                    x1Var.l1();
                } else {
                    if (x1Var.E1 != null) {
                        Object[] objArr = jq7Var.c;
                        long[] jArr = jq7Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                                    long j2 = j;
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((255 & j2) < 128) {
                                            qce.f(x1Var.O0(), null, null, new v1(x1Var, (zr8) objArr[(i4 << 3) + i6], null, 0), 3);
                                        }
                                        j2 >>= 8;
                                    }
                                    if (i5 != 8) {
                                    }
                                }
                                if (i4 != length) {
                                    i4++;
                                }
                            }
                        }
                        zr8 zr8Var2 = x1Var.U1;
                        if (zr8Var2 != null) {
                            zr8Var = null;
                            qce.f(x1Var.O0(), null, null, new v1(x1Var, zr8Var2, 0 == true ? 1 : 0, 1), 3);
                            jq7Var.a();
                            x1Var.U1 = zr8Var;
                            x1Var.m1();
                        }
                    }
                    zr8Var = null;
                    jq7Var.a();
                    x1Var.U1 = zr8Var;
                    x1Var.m1();
                }
                return kxbVar;
            case 1:
                b bVar = (b) obj;
                bVar.getClass();
                ((og) this.receiver).getClass();
                c g7 = f93.g(bVar);
                if (g7 != null && (m = f93.m(g7, "type")) != null) {
                    int hashCode = m.hashCode();
                    ArrayList r12 = new ArrayList();
                    switch (hashCode) {
                        case -1741312354:
                            if (m.equals("collection")) {
                                List<us2> i7 = f93.i((b) g7.get("items"), new q1(1, us2.t, rs2.class, "parse", "parse(Lkotlinx/serialization/json/JsonElement;)Lcom/pickle/client/hosts/content/CollectionItem;", 0, 11));
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                ArrayList arrayList = new ArrayList(i7.size());
                                for (us2 us2Var : i7) {
                                    String str = us2Var.a;
                                    if (us2Var.q == null || (str != null && !linkedHashSet.contains(str))) {
                                        if (str != null) {
                                            if (linkedHashSet.contains(str)) {
                                                arrayList.add(us2.a(us2Var, null, 524286));
                                            } else {
                                                linkedHashSet.add(str);
                                            }
                                        }
                                        arrayList.add(us2Var);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    fs2Var = null;
                                } else {
                                    String m12 = f93.m(g7, "layout");
                                    if (m12 != null) {
                                        Iterator it = es2.d.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                es2Var2 = it.next();
                                                if (((es2) es2Var2).a.equals(m12)) {
                                                }
                                            } else {
                                                es2Var2 = 0;
                                            }
                                        }
                                        es2Var = es2Var2;
                                    } else {
                                        es2Var = null;
                                    }
                                    String m13 = f93.m(g7, "density");
                                    if (m13 != null) {
                                        Iterator it2 = ds2.d.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                ds2Var2 = it2.next();
                                                if (((ds2) ds2Var2).a.equals(m13)) {
                                                }
                                            } else {
                                                ds2Var2 = 0;
                                            }
                                        }
                                        ds2Var = ds2Var2;
                                    } else {
                                        ds2Var = null;
                                    }
                                    String m14 = f93.m(g7, "title");
                                    String m15 = f93.m(g7, "aside");
                                    b bVar2 = (b) g7.get("action");
                                    fs2Var = new fs2(es2Var, ds2Var, m14, m15, (bVar2 == null || (g = f93.g(bVar2)) == null || (m2 = f93.m(g, "label")) == null || (k = f93.k(g, m2)) == null) ? null : new du0(m2, k), arrayList);
                                }
                                if (fs2Var != null) {
                                    return new ng(fs2Var);
                                }
                            }
                            break;
                        case -1274639644:
                            if (m.equals("figure")) {
                                List i8 = f93.i((b) g7.get("stats"), new q1(1, l0b.e, k0b.class, "parse", "parse(Lkotlinx/serialization/json/JsonElement;)Lcom/pickle/client/hosts/content/StatEntry;", 0, 15));
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj7 : i8) {
                                    l0b l0bVar = (l0b) obj7;
                                    if (l0bVar.b != null || l0bVar.d != null) {
                                        arrayList2.add(obj7);
                                    }
                                }
                                List g0 = zs2.g0(arrayList2, 4);
                                String m16 = f93.m(g7, "media");
                                String str2 = (m16 == null || m16.length() <= 0) ? null : m16;
                                String m17 = f93.m(g7, "caption");
                                String m18 = f93.m(g7, "emphasis");
                                if (m18 != null) {
                                    Iterator it3 = zu4.d.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            zu4Var2 = it3.next();
                                            if (((zu4) zu4Var2).a.equals(m18)) {
                                            }
                                        } else {
                                            zu4Var2 = 0;
                                        }
                                    }
                                    zu4Var = zu4Var2;
                                } else {
                                    zu4Var = null;
                                }
                                String m19 = f93.m(g7, "title");
                                String m20 = f93.m(g7, "subtitle");
                                String m21 = f93.m(g7, "badge");
                                List list = g0.isEmpty() ? null : g0;
                                b bVar3 = (b) g7.get("action");
                                pgVar = new pg(new av4(str2, m17, zu4Var, m19, m20, m21, list, (bVar3 == null || (g2 = f93.g(bVar3)) == null || (m3 = f93.m(g2, "label")) == null || (k2 = f93.k(g2, m3)) == null) ? null : new du0(m3, k2)));
                                return pgVar;
                            }
                            break;
                        case -1097094790:
                            if (m.equals("lookup")) {
                                String m22 = f93.m(g7, "source");
                                if (m22 != null) {
                                    Iterator it4 = m67.c.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            obj2 = it4.next();
                                            if (((m67) obj2).a.equals(m22)) {
                                            }
                                        } else {
                                            obj2 = null;
                                        }
                                    }
                                    m67 m67Var = (m67) obj2;
                                    if (m67Var != null && (m4 = f93.m(g7, "query")) != null) {
                                        String str3 = m4.length() > 0 ? m4 : null;
                                        if (str3 != null) {
                                            Integer h2 = f93.h(g7, "limit");
                                            String m23 = f93.m(g7, "title");
                                            String m24 = f93.m(g7, "aside");
                                            b bVar4 = (b) g7.get("action");
                                            n67Var = new n67(m67Var, str3, h2, m23, m24, (bVar4 == null || (g3 = f93.g(bVar4)) == null || (m5 = f93.m(g3, "label")) == null || (k3 = f93.k(g3, m5)) == null) ? null : new du0(m5, k3));
                                            if (n67Var != null) {
                                                return new qg(n67Var);
                                            }
                                        }
                                    }
                                }
                                n67Var = null;
                                if (n67Var != null) {
                                }
                            }
                            break;
                        case 94623710:
                            if (m.equals("chart")) {
                                String m25 = f93.m(g7, "form");
                                if (m25 != null) {
                                    Iterator it5 = sp1.d.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            obj3 = it5.next();
                                            if (((sp1) obj3).a.equals(m25)) {
                                            }
                                        } else {
                                            obj3 = null;
                                        }
                                    }
                                    sp1 sp1Var = (sp1) obj3;
                                    if (sp1Var != null) {
                                        String m26 = f93.m(g7, "title");
                                        String m27 = f93.m(g7, "aside");
                                        b bVar5 = (b) g7.get("action");
                                        du0 du0Var = (bVar5 == null || (g4 = f93.g(bVar5)) == null || (m6 = f93.m(g4, "label")) == null || (k4 = f93.k(g4, m6)) == null) ? null : new du0(m6, k4);
                                        if (sp1Var == sp1.b) {
                                            List i9 = f93.i((b) g7.get("points"), new q1(1, mt9.d, lt9.class, "parse", "parse(Lkotlinx/serialization/json/JsonElement;)Lcom/pickle/client/hosts/content/ScatterPoint;", 0, 4));
                                            if (!i9.isEmpty()) {
                                                tp1Var2 = new tp1(sp1Var, m26, m27, du0Var, null, null, null, i9, f93.m(g7, "x_label"), f93.m(g7, "y_label"));
                                                tp1Var = tp1Var2;
                                            }
                                        } else {
                                            b bVar6 = (b) g7.get("labels");
                                            if (bVar6 != null && (n = f93.n(bVar6)) != null) {
                                                b bVar7 = (b) g7.get("values");
                                                if (bVar7 != null) {
                                                    a aVar = bVar7 instanceof a ? (a) bVar7 : null;
                                                    if (aVar != null) {
                                                        r12 = new ArrayList();
                                                        for (b bVar8 : aVar.a) {
                                                            bVar8.getClass();
                                                            Double f = f93.f(bVar8);
                                                            if (f != null) {
                                                                r12.add(f);
                                                            }
                                                        }
                                                    }
                                                }
                                                List list2 = r12;
                                                if (list2.size() == n.size() && list2.size() >= 2) {
                                                    tp1Var2 = new tp1(sp1Var, m26, m27, du0Var, n, list2, f93.m(g7, "unit"), null, null, null);
                                                    tp1Var = tp1Var2;
                                                }
                                            }
                                        }
                                        if (tp1Var != null) {
                                            return new mg(tp1Var);
                                        }
                                    }
                                }
                                tp1Var = null;
                                if (tp1Var != null) {
                                }
                            }
                            break;
                        case 106940863:
                            if (m.equals("prose") && (m7 = f93.m(g7, "markdown")) != null) {
                                pgVar = new rg(new ex8(m7));
                                return pgVar;
                            }
                            break;
                        case 110115790:
                            if (m.equals("table")) {
                                b bVar9 = (b) g7.get("headers");
                                if (bVar9 != null && (n2 = f93.n(bVar9)) != null) {
                                    if (n2.isEmpty()) {
                                        n2 = null;
                                    }
                                    if (n2 != null) {
                                        b bVar10 = (b) g7.get("rows");
                                        if (bVar10 != null) {
                                            a aVar2 = bVar10 instanceof a ? (a) bVar10 : null;
                                            if (aVar2 != null) {
                                                r12 = new ArrayList();
                                                for (b bVar11 : aVar2.a) {
                                                    bVar11.getClass();
                                                    ArrayList n3 = f93.n(bVar11);
                                                    if (n3 != null) {
                                                        r12.add(n3);
                                                    }
                                                }
                                            }
                                        }
                                        if (!r12.isEmpty()) {
                                            qdbVar = new qdb(f93.m(g7, "title"), f93.m(g7, "aside"), n2, r12);
                                            if (qdbVar != null) {
                                                return new sg(qdbVar);
                                            }
                                        }
                                    }
                                }
                                qdbVar = null;
                                if (qdbVar != null) {
                                }
                            }
                            break;
                        case 548646960:
                            if (m.equals("callout")) {
                                String m28 = f93.m(g7, "text");
                                if (m28 != null) {
                                    if (m28.length() <= 0) {
                                        m28 = null;
                                    }
                                    if (m28 != null) {
                                        String m29 = f93.m(g7, "label");
                                        String m30 = f93.m(g7, "tone");
                                        if (m30 != null) {
                                            Iterator it6 = x81.d.iterator();
                                            while (true) {
                                                if (it6.hasNext()) {
                                                    x81Var2 = it6.next();
                                                    if (((x81) x81Var2).a.equals(m30)) {
                                                    }
                                                } else {
                                                    x81Var2 = 0;
                                                }
                                            }
                                            x81Var = x81Var2;
                                        } else {
                                            x81Var = null;
                                        }
                                        y81Var = new y81(m28, m29, x81Var);
                                        if (y81Var != null) {
                                            return new lg(y81Var);
                                        }
                                    }
                                }
                                y81Var = null;
                                if (y81Var != null) {
                                }
                            }
                            break;
                    }
                }
                return null;
            case 2:
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                return ((k) this.receiver).f(bArr);
            case 3:
                ((a81) this.receiver).h(((Boolean) obj).booleanValue());
                return kxbVar;
            case 4:
                b bVar12 = (b) obj;
                bVar12.getClass();
                ((lt9) this.receiver).getClass();
                c g8 = f93.g(bVar12);
                if (g8 == null || (m8 = f93.m(g8, "label")) == null) {
                    return null;
                }
                b bVar13 = (b) g8.get("x");
                Double f2 = bVar13 != null ? f93.f(bVar13) : null;
                if (f2 == null) {
                    return null;
                }
                double doubleValue = f2.doubleValue();
                b bVar14 = (b) g8.get("y");
                Double f3 = bVar14 != null ? f93.f(bVar14) : null;
                if (f3 != null) {
                    return new mt9(doubleValue, f3.doubleValue(), m8);
                }
                return null;
            case 5:
                pa2 pa2Var = (pa2) obj;
                pa2Var.getClass();
                return ((k90) this.receiver).b(pa2Var);
            case 6:
                gf2 gf2Var = (gf2) obj;
                gf2Var.getClass();
                ((xj2) this.receiver).l(gf2Var);
                return kxbVar;
            case 7:
                gf2 gf2Var2 = (gf2) obj;
                gf2Var2.getClass();
                ((xj2) this.receiver).l(gf2Var2);
                return kxbVar;
            case 8:
                gf2 gf2Var3 = (gf2) obj;
                gf2Var3.getClass();
                ((xj2) this.receiver).l(gf2Var3);
                return kxbVar;
            case 9:
                l12 l12Var = (l12) obj;
                l12Var.getClass();
                ti2 ti2Var = ((xj2) this.receiver).b;
                if (x16.d(ti2Var.f(), l12Var)) {
                    ti2Var.p(null);
                }
                return kxbVar;
            case 10:
                sv2 sv2Var = (sv2) obj;
                sv2Var.getClass();
                ((wr2) this.receiver).getClass();
                return wr2.a(sv2Var);
            case 11:
                b bVar15 = (b) obj;
                bVar15.getClass();
                ((rs2) this.receiver).getClass();
                c g9 = f93.g(bVar15);
                if (g9 == null) {
                    return null;
                }
                int i10 = 0;
                int i11 = 1;
                List i12 = f93.i((b) g9.get("scales"), new q1(i11, gt9.c, ft9.class, "parse", "parse(Lkotlinx/serialization/json/JsonElement;)Lcom/pickle/client/hosts/content/ScaleEntry;", i10, 13));
                List g02 = zs2.g0(f93.i((b) g9.get("buttons"), new q1(i11, u26.c, t26.class, "parse", "parse(Lkotlinx/serialization/json/JsonElement;)Lcom/pickle/client/hosts/content/ItemButton;", i10, 12)), 2);
                String m31 = f93.m(g9, "id");
                String m32 = f93.m(g9, "media");
                String str4 = (m32 == null || m32.length() <= 0) ? null : m32;
                String m33 = f93.m(g9, "icon");
                String m34 = f93.m(g9, "overline");
                String m35 = f93.m(g9, "title");
                String m36 = f93.m(g9, "subtitle");
                String m37 = f93.m(g9, "text");
                v89 v89Var = gs0.a;
                gs0 g10 = aae.g((b) g9.get("value"));
                String m38 = f93.m(g9, "unit");
                String m39 = f93.m(g9, "meta");
                String m40 = f93.m(g9, "badge");
                Integer h3 = f93.h(g9, "rank");
                String m41 = f93.m(g9, "status");
                if (m41 != null) {
                    Iterator it7 = ts2.e.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            obj6 = it7.next();
                            if (((ts2) obj6).a.equals(m41)) {
                            }
                        } else {
                            obj6 = null;
                        }
                    }
                    ts2Var = (ts2) obj6;
                } else {
                    ts2Var = null;
                }
                v89 v89Var2 = gs0.a;
                gs0 g11 = aae.g((b) g9.get("percent"));
                List list3 = i12.isEmpty() ? null : i12;
                String m42 = f93.m(g9, "emphasis");
                if (m42 != null) {
                    Iterator it8 = ss2.d.iterator();
                    while (true) {
                        if (it8.hasNext()) {
                            obj5 = it8.next();
                            if (((ss2) obj5).a.equals(m42)) {
                            }
                        } else {
                            obj5 = null;
                        }
                    }
                    ss2Var = (ss2) obj5;
                } else {
                    ss2Var = null;
                }
                b bVar16 = (b) g9.get("control");
                if (bVar16 != null && (g6 = f93.g(bVar16)) != null && (m9 = f93.m(g6, "kind")) != null) {
                    nc3.b.getClass();
                    Iterator it9 = nc3.d.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            obj4 = it9.next();
                            if (((nc3) obj4).a.equals(m9)) {
                            }
                        } else {
                            obj4 = null;
                        }
                    }
                    nc3 nc3Var = (nc3) obj4;
                    if (nc3Var != null) {
                        b bVar17 = (b) g6.get("value");
                        d dVar = bVar17 instanceof d ? (d) bVar17 : null;
                        if (dVar != null && !(dVar instanceof JsonNull)) {
                            if (dVar.c()) {
                                sc3Var = new tc3(dVar.a());
                            } else {
                                InlineClassDescriptor inlineClassDescriptor = f86.a;
                                Boolean b = v3b.b(dVar.a());
                                if (b != null) {
                                    sc3Var = new rc3(b.booleanValue());
                                } else {
                                    Double m43 = j4b.m(dVar.a());
                                    if (m43 != null) {
                                        if (Math.abs(m43.doubleValue()) > Double.MAX_VALUE) {
                                            m43 = null;
                                        }
                                        if (m43 != null) {
                                            sc3Var = new sc3(m43.doubleValue());
                                        }
                                    }
                                }
                            }
                            if (sc3Var != null) {
                                b bVar18 = (b) g6.get("options");
                                oc3Var = new oc3(nc3Var, sc3Var, bVar18 != null ? f93.n(bVar18) : null);
                                b bVar19 = (b) g9.get("tap");
                                return new us2(m31, str4, m33, m34, m35, m36, m37, g10, m38, m39, m40, h3, ts2Var, g11, list3, ss2Var, oc3Var, (bVar19 != null || (g5 = f93.g(bVar19)) == null || (k5 = f93.k(g5, null)) == null) ? null : new beb(k5), !g02.isEmpty() ? null : g02);
                            }
                        }
                        sc3Var = null;
                        if (sc3Var != null) {
                        }
                    }
                }
                oc3Var = null;
                b bVar192 = (b) g9.get("tap");
                return new us2(m31, str4, m33, m34, m35, m36, m37, g10, m38, m39, m40, h3, ts2Var, g11, list3, ss2Var, oc3Var, (bVar192 != null || (g5 = f93.g(bVar192)) == null || (k5 = f93.k(g5, null)) == null) ? null : new beb(k5), !g02.isEmpty() ? null : g02);
            case 12:
                b bVar20 = (b) obj;
                bVar20.getClass();
                ((t26) this.receiver).getClass();
                c g12 = f93.g(bVar20);
                if (g12 == null || (m10 = f93.m(g12, "label")) == null || (k6 = f93.k(g12, m10)) == null) {
                    return null;
                }
                return new u26(m10, k6);
            case 13:
                b bVar21 = (b) obj;
                bVar21.getClass();
                ((ft9) this.receiver).getClass();
                c g13 = f93.g(bVar21);
                if (g13 == null || (m11 = f93.m(g13, "label")) == null || (h = f93.h(g13, "value")) == null) {
                    return null;
                }
                return new gt9(m11, h.intValue());
            case 14:
                String str5 = (String) obj;
                str5.getClass();
                return ((qx3) this.receiver).b(str5);
            case 15:
                b bVar22 = (b) obj;
                bVar22.getClass();
                ((k0b) this.receiver).getClass();
                c g14 = f93.g(bVar22);
                if (g14 == null) {
                    return null;
                }
                String m44 = f93.m(g14, "label");
                v89 v89Var3 = gs0.a;
                return new l0b(m44, aae.g((b) g14.get("value")), f93.m(g14, "unit"), aae.g((b) g14.get("percent")));
            case 16:
                List<ie5> list4 = (List) obj;
                list4.getClass();
                oe5 oe5Var = (oe5) this.receiver;
                oe5Var.getClass();
                for (ie5 ie5Var : list4) {
                    if (ie5Var instanceof ce5) {
                        oe5Var.a(((ce5) ie5Var).a);
                    } else if (ie5Var instanceof ge5) {
                        qce.f(oe5Var.e, null, cf3.d, new q25((ge5) ie5Var, lc3Var, i3), 1);
                    }
                }
                return kxbVar;
            case 17:
                ((u66) this.receiver).m((Throwable) obj);
                return kxbVar;
            case 18:
                byte[] bArr2 = (byte[]) obj;
                bArr2.getClass();
                return ((k) this.receiver).f(bArr2);
            case 19:
                ((gq7) this.receiver).j((String) obj);
                return kxbVar;
            case 20:
                ((gq7) this.receiver).j((String) obj);
                return kxbVar;
            case 21:
                List r1 = (List) obj;
                r1.getClass();
                ((fz8) this.receiver).getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj8 : r1) {
                    if (((sf1) obj8) instanceof xb9) {
                        arrayList3.add(obj8);
                    }
                }
                r1.removeAll(arrayList3);
                Iterator it10 = zs2.b0(arrayList3).iterator();
                while (it10.hasNext()) {
                    r1.add(0, (sf1) it10.next());
                }
                ListIterator listIterator = r1.listIterator(r1.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        i = -1;
                    } else if (((sf1) listIterator.previous()) instanceof yb9) {
                        i = listIterator.nextIndex();
                    }
                }
                if (i > 0) {
                    Object obj9 = r1.get(i);
                    obj9.getClass();
                    yb9 yb9Var = (yb9) obj9;
                    for (int i13 = 0; i13 < i; i13++) {
                        sf1 sf1Var = (sf1) r1.remove(0);
                        yy2 yy2Var = sf1Var instanceof zb9 ? ((zb9) sf1Var).b : sf1Var instanceof yb9 ? ((yb9) sf1Var).a : null;
                        if (yy2Var != null) {
                            yb9Var.a.invokeOnCompletion(new s9(r13 == true ? 1 : 0, yy2Var));
                        }
                        if (sf1Var instanceof mc9) {
                            ((mc9) sf1Var).a.a(null);
                        }
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int i14 = 0;
                for (sf1 sf1Var2 : r1) {
                    int i15 = i14 + 1;
                    if (sf1Var2 instanceof mc9) {
                        mc9 mc9Var = (mc9) sf1Var2;
                        String str6 = mc9Var.a.a;
                        Set t0 = zs2.t0(zs2.Y(mc9Var.b, new yd1(str6)));
                        int size = r1.size();
                        for (int i16 = i15; i16 < size; i16++) {
                            sf1 sf1Var3 = (sf1) r1.get(i16);
                            if (sf1Var3 instanceof zb9) {
                                z = t0.contains(new yd1(((zb9) sf1Var3).a));
                            } else {
                                if (sf1Var3 instanceof mc9) {
                                    mc9 mc9Var2 = (mc9) sf1Var3;
                                    String str7 = mc9Var2.a.a;
                                    Set t02 = zs2.t0(zs2.Y(mc9Var2.b, new yd1(str7)));
                                    if (x16.d(str6, str7) || !t0.equals(t02)) {
                                        z = true;
                                    }
                                }
                                z = false;
                            }
                            if (z) {
                                valueOf = Integer.valueOf(i16);
                            }
                        }
                        valueOf = null;
                    } else {
                        if (sf1Var2 instanceof zb9) {
                            int size2 = r1.size();
                            for (int i17 = i15; i17 < size2; i17++) {
                                sf1 sf1Var4 = (sf1) r1.get(i17);
                                if ((sf1Var4 instanceof zb9) && x16.d(((zb9) sf1Var4).a, ((zb9) sf1Var2).a)) {
                                    valueOf = Integer.valueOf(i17);
                                }
                            }
                        }
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        sf1 sf1Var5 = (sf1) r1.get(valueOf.intValue());
                        Log.d("CXCP", sf1Var2 + " is pruned by " + sf1Var5);
                        linkedHashSet2.add(Integer.valueOf(i14));
                        if ((sf1Var2 instanceof zb9) && (sf1Var5 instanceof zb9)) {
                            ((zb9) sf1Var5).b.invokeOnCompletion(new im7((zb9) sf1Var2, 13));
                        }
                    }
                    i14 = i15;
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it11 = zs2.e0(linkedHashSet2).iterator();
                while (it11.hasNext()) {
                    arrayList4.add(r1.remove(((Number) it11.next()).intValue() - arrayList4.size()));
                }
                int size3 = arrayList4.size();
                int i18 = 0;
                while (i18 < size3) {
                    Object obj10 = arrayList4.get(i18);
                    i18++;
                    sf1 sf1Var6 = (sf1) obj10;
                    if (sf1Var6 instanceof mc9) {
                        ((mc9) sf1Var6).a.a(null);
                    }
                }
                return kxbVar;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                v26 v26Var = (v26) obj;
                v26Var.getClass();
                wz9 wz9Var = (wz9) this.receiver;
                wz9Var.getClass();
                Map map = ((vz9) wz9Var.c.a.getValue()).l;
                String str8 = v26Var.a;
                if (x16.d(map.get(str8), v26Var)) {
                    kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = wz9Var.b;
                    do {
                        value = v0bVar.getValue();
                        vz9Var = (vz9) value;
                    } while (!v0bVar.a(value, vz9.a(vz9Var, null, null, null, false, 0.0d, 0.0d, null, false, null, null, false, bb7.k(str8, vz9Var.l), 2047)));
                }
                return kxbVar;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return e(obj);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                long j3 = ((b28) obj).a;
                bhb bhbVar = (bhb) this.receiver;
                bhbVar.getClass();
                fhb fhbVar = (fhb) uxe.d(bhbVar, ghb.a);
                if (fhbVar != null) {
                    qce.f(bhbVar.O0(), null, null, new s1(bhbVar, j3, fhbVar, new ahb(bhbVar, j3), (kotlin.coroutines.Continuation<Object>) null), 3);
                }
                return kxbVar;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((ugb) this.receiver).b.a((Function1) obj);
                return kxbVar;
            default:
                KeyEvent keyEvent = ((ib6) obj).a;
                dib dibVar = (dib) this.receiver;
                tkb tkbVar = dibVar.f;
                boolean z3 = dibVar.d;
                if (keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar())) {
                    dn3 dn3Var = dibVar.i;
                    dn3Var.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        dn3Var.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        valueOf2 = null;
                    } else {
                        Integer num = dn3Var.a;
                        if (num != null) {
                            dn3Var.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer valueOf3 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                valueOf3 = null;
                            }
                            if (valueOf3 != null) {
                                unicodeChar = valueOf3.intValue();
                            }
                            valueOf2 = Integer.valueOf(unicodeChar);
                        } else {
                            valueOf2 = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (valueOf2 != null) {
                        ru2Var = new ru2(new StringBuilder().appendCodePoint(valueOf2.intValue()).toString(), 1);
                        if (ru2Var == null) {
                            if (z3) {
                                dibVar.a(at2.j(ru2Var));
                                tkbVar.a = null;
                            }
                            z2 = false;
                        } else {
                            if (fee.d(keyEvent) == 2 && (k7 = fle.a.k(keyEvent)) != null && (!k7.a || z3)) {
                                u79 u79Var = new u79();
                                u79Var.a = true;
                                b34 b34Var = new b34(27, k7, dibVar, u79Var);
                                zib zibVar = dibVar.c;
                                gib gibVar = new gib(zibVar, dibVar.g, dibVar.a.d(), tkbVar);
                                b34Var.invoke(gibVar);
                                boolean b2 = ukb.b(gibVar.f, zibVar.b);
                                ou ouVar = gibVar.g;
                                if (!b2 || !x16.d(ouVar, zibVar.a)) {
                                    dibVar.j.invoke(zib.a(zibVar, ouVar, gibVar.f, 4));
                                }
                                dibVar.h.e = true;
                                z2 = u79Var.a;
                            }
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    }
                }
                ru2Var = null;
                if (ru2Var == null) {
                }
                return Boolean.valueOf(z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        this.receiver = obj;
        this.a = i3;
    }
}
