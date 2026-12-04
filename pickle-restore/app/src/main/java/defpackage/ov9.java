package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ov9 implements wu9 {
    public static final mv9 j = new mv9();
    public final kotlinx.coroutines.CoroutineScope a;
    public final hz5 b;
    public final wv9 c;
    public final LinkedHashMap d;
    public final Function3 e;
    public final LinkedHashMap f;
    public final ArrayList g;
    public boolean h;
    public Long i;

    public ov9(my2 my2Var, Map map, iy5 iy5Var, gi0 gi0Var, k21 k21Var, LinkedHashMap linkedHashMap, zk7 zk7Var, boolean z, boolean z2, boolean z3, tu9 tu9Var, b bVar, w75 w75Var) {
        hy2 hy2Var;
        yw2 yw2Var = my2Var.d;
        ny2 ny2Var = my2Var.a;
        map.getClass();
        iy5Var.getClass();
        w75Var.getClass();
        this.a = iz5.h();
        Function3 function3 = iy5Var.b;
        this.e = function3;
        LinkedHashMap linkedHashMap2 = my2Var.e;
        this.f = linkedHashMap2;
        Collection<yw2> collectionValues = linkedHashMap2.values();
        ArrayList arrayList = new ArrayList();
        for (yw2 yw2Var2 : collectionValues) {
            String str = yw2Var2.a;
            m7f m7fVar = e80.b;
            qv2 qv2VarD = (!x16.d(str, "system_cover") || (hy2Var = (hy2) yw2Var2.b.get("when")) == null) ? null : hy2Var.d();
            if (qv2VarD != null) {
                arrayList.add(qv2VarD);
            }
        }
        this.g = arrayList;
        js0 js0Var = new js0(my2Var.c, map, linkedHashMap, zk7Var, z, z2, z3, this.a);
        js0Var.o = true;
        ma maVar = new ma(js0Var, this.a);
        i9 i9Var = iy5Var.a;
        i9Var.getClass();
        maVar.c = i9Var;
        maVar.o = zk7Var;
        wv9 wv9Var = ny2Var != null ? new wv9() : null;
        this.c = wv9Var;
        js0Var.i = wv9Var;
        js0Var.j = bVar;
        js0Var.k = iy5Var.d;
        maVar.p = wv9Var;
        Map map2 = my2Var.b;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(cb7.d(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap3.put(entry.getKey(), new bw9((oy2) entry.getValue(), js0Var));
        }
        this.d = linkedHashMap3;
        js0Var.l = linkedHashMap3;
        kotlinx.coroutines.CoroutineScope ec3Var = this.a;
        LinkedHashSet linkedHashSet = my2Var.f;
        Set setKeySet = linkedHashMap2.keySet();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            LinkedHashMap linkedHashMap5 = linkedHashMap2;
            String str2 = ((yw2) entry2.getValue()).a;
            m7f m7fVar2 = e80.b;
            kotlinx.coroutines.CoroutineScope ec3Var2 = ec3Var;
            if (x16.d(str2, "system_sheet")) {
                linkedHashMap4.put(entry2.getKey(), entry2.getValue());
            }
            linkedHashMap2 = linkedHashMap5;
            ec3Var = ec3Var2;
        }
        LinkedHashMap linkedHashMap6 = linkedHashMap2;
        kotlinx.coroutines.CoroutineScope ec3Var3 = ec3Var;
        Set setKeySet2 = linkedHashMap4.keySet();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        for (Map.Entry entry3 : linkedHashMap6.entrySet()) {
            String str3 = ((yw2) entry3.getValue()).a;
            m7f m7fVar3 = e80.b;
            if (x16.d(str3, "system_cover")) {
                linkedHashMap7.put(entry3.getKey(), entry3.getValue());
            }
        }
        hz5 hz5Var = new hz5(js0Var, maVar, gi0Var, k21Var, w75Var, ec3Var3, linkedHashSet, setKeySet, setKeySet2, linkedHashMap7.keySet(), null, null, null, null, 15360);
        this.b = hz5Var;
        hz5Var.p = function3;
        Object obj = iy5Var.c;
        hz5Var.q = obj instanceof gy5 ? (gy5) obj : null;
        hz5Var.r = iy5Var.e;
        Map map3 = iy5Var.f;
        map3.getClass();
        hz5Var.s = map3;
        xw2 xw2Var = my2Var.g;
        if (xw2Var != null) {
            eo4 eo4Var = new eo4(js0Var, (Map) null, 6);
            if (pr4.e(pr4.b(xw2Var.a, eo4Var))) {
                String str4 = xw2Var.b;
                xx5 xx5Var = ja.a;
                LinkedHashMap linkedHashMapC = ja.c(xw2Var.c, eo4Var);
                q45 q45Var = hz5Var.h;
                SnapshotStateList snapshotStateList = (SnapshotStateList) q45Var.c;
                if (((Set) q45Var.b).contains(str4)) {
                    snapshotStateList.clear();
                    snapshotStateList.add(new qw7(str4, linkedHashMapC));
                }
            }
        }
        a16.C(yw2Var, hz5Var);
        if (ny2Var != null) {
            if (a16.q(ny2Var, js0Var, wv9Var, tu9Var)) {
                a(yw2Var);
            }
            hz5Var.o = new kv9(this, ny2Var, 0);
            maVar.q = new kv9(this, ny2Var, 1);
        }
        js0Var.l((en7) k21Var.a.get("skeleton-reveal"));
    }

    @Override // defpackage.wu9
    public final void a(yw2 yw2Var) {
        yw2Var.getClass();
        if (this.h) {
            return;
        }
        this.h = true;
        a16.B(yw2Var, this.b);
    }

    public final void b(ny2 ny2Var, boolean z) {
        b bVar;
        c cVarE;
        b bVar2;
        String strF;
        wv9 wv9Var = this.c;
        if (wv9Var == null) {
            return;
        }
        MutableStateFlow<Object> v0bVar = (MutableStateFlow<Object>) (MutableStateFlow<?>) wv9Var.b;
        if (((vv9) v0bVar.getValue()).d || (bVar = (b) wv9Var.e()) == null || (cVarE = iz5.e(bVar)) == null || (bVar2 = (b) cVarE.get("cursor")) == null || (strF = iz5.f(bVar2)) == null) {
            return;
        }
        if (z && ((vv9) v0bVar.getValue()).e) {
            if (ny2Var.d) {
                return;
            }
            Long l = this.i;
            if (l != null && (System.nanoTime() - l.longValue()) / 1.0E9d < 2.0d) {
                return;
            }
        }
        Function3 function3 = this.e;
        if (function3 == null) {
            return;
        }
        int i = ((vv9) v0bVar.getValue()).g;
        v0bVar.setValue(vv9.a((vv9) v0bVar.getValue(), null, false, 0, true, false, 0, 0, 103));
        LinkedHashMap linkedHashMap = new LinkedHashMap(a16.w(ny2Var, this.b.a));
        linkedHashMap.put("cursor", f86.c(strF));
        qce.f(this.a, null, null, new nv9(this, wv9Var, i, function3, ny2Var, linkedHashMap, null), 3);
    }

    @Override // defpackage.wu9
    public final hz5 getContext() {
        return this.b;
    }
}
