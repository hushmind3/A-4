package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class aia {
    public final o10 a;
    public final boolean b;
    public final v7 c;
    public final c53 d;
    public final p9 e;
    public final String f;
    public final iy5 g;
    public final LinkedHashMap h;
    public boolean i;
    public boolean j;
    public final ArrayList k;

    public aia(o10 o10Var, g8 g8Var, boolean z, v7 v7Var) {
        g8Var.getClass();
        this.a = o10Var;
        this.b = z;
        this.c = v7Var;
        this.f = g8Var.a;
        final int i = 0;
        int i2 = 2;
        aq5 aq5Var = new aq5(3, new qha(this, i), new pz(this, null, i2), o10Var.I);
        Map mapSingletonMap = Collections.singletonMap("map", new ga7(new ti9(this, 1)));
        mapSingletonMap.getClass();
        gy5 gy5Var = new gy5(null, null, new qha(this, i2), null, mapSingletonMap, aq5Var, null, null, null, new androidx.compose.runtime.internal.ComposableLambdaImpl(1594528144, true, new eo(this, 4)), 459);
        i9 i9Var = new i9(0);
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        final int i3 = 1;
        ((qq9) i9Var.d).a = new pz(this, lc3Var, i3);
        qq9 qq9Var = (qq9) i9Var.d;
        qq9Var.e = new Function3(this) { // from class: rha
            public final /* synthetic */ aia b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i4 = i;
                aia aiaVar = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        String str2 = (String) obj2;
                        str.getClass();
                        str2.getClass();
                        k83.H(aiaVar.d, str, str2, (String) obj3, null);
                        return kotlin.Unit.INSTANCE;
                    default:
                        String str3 = (String) obj;
                        String str4 = (String) obj2;
                        Map map = (Map) obj3;
                        str3.getClass();
                        str4.getClass();
                        map.getClass();
                        c53 c53Var = aiaVar.d;
                        tl2.Companion.getClass();
                        tl2 tl2VarA = sl2.a(map);
                        Map map2 = c73.a;
                        c53Var.getClass();
                        return c73.M(c53Var, str3, null, str4.length() == 0 ? hm2.a : new jm2(str4), tl2VarA, 18);
                }
            }
        };
        qq9Var.f = new wha(this, lc3Var, i3);
        int i4 = 2;
        ((n03) i9Var.h).d = new wha(this, lc3Var, i4);
        n03 n03Var = (n03) i9Var.h;
        n03Var.e = (kotlin.jvm.functions.Function0<Object>) v7Var.c;
        n03Var.f = (kotlin.jvm.functions.Function0<Object>) v7Var.d;
        n03Var.g = new ti9(this, 2);
        ((fo5) i9Var.k).a = new mz9(this, lc3Var, i3);
        ((zk7) i9Var.f).b = new xha(this, lc3Var, 3);
        final en8 en8Var = o10Var.M0;
        ((l2b) i9Var.e).a = new p59(en8Var, lc3Var, 18);
        int i5 = 9;
        ((l2b) i9Var.e).b = new fa(en8Var, null, 9);
        l2b l2bVar = (l2b) i9Var.e;
        l2bVar.c = new kotlin.jvm.functions.Function0<Object>() { // from class: tha
            /* JADX WARN: Code duplicated, block: B:21:0x0099  */
            @Override // defpackage.kotlin.jvm.functions.Function0<Object>
            public final Object invoke() {
                Object obj;
                String str;
                Uri.Builder builderBuildUpon;
                int i6 = i;
                kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
                en8 en8Var2 = en8Var;
                switch (i6) {
                    case 0:
                        List list = en8Var2.g.a;
                        ArrayList arrayList = new ArrayList(at2.e(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(d4b.i0((String) it.next(), ':'));
                        }
                        int size = arrayList.size();
                        int i7 = 0;
                        do {
                            if (i7 < size) {
                                obj = arrayList.get(i7);
                                i7++;
                            } else {
                                obj = null;
                            }
                            str = (String) obj;
                            builderBuildUpon = Uri.parse("https://play.google.com/store/account/subscriptions").buildUpon();
                            if (str != null) {
                                builderBuildUpon.appendQueryParameter("sku", str);
                            }
                            builderBuildUpon.appendQueryParameter("package", en8Var2.a.getPackageName());
                            Uri uriBuild = builderBuildUpon.build();
                            uriBuild.getClass();
                            en8Var2.k(uriBuild);
                            break;
                        } while (!en8Var2.o.contains((String) obj));
                        str = (String) obj;
                        builderBuildUpon = Uri.parse("https://play.google.com/store/account/subscriptions").buildUpon();
                        if (str != null) {
                            builderBuildUpon.appendQueryParameter("sku", str);
                        }
                        builderBuildUpon.appendQueryParameter("package", en8Var2.a.getPackageName());
                        Uri uriBuild2 = builderBuildUpon.build();
                        uriBuild2.getClass();
                        en8Var2.k(uriBuild2);
                        break;
                    default:
                        Context context = en8Var2.a;
                        Uri uri = Uri.parse("market://details?id=" + context.getPackageName());
                        uri.getClass();
                        if (!en8Var2.k(uri)) {
                            Uri uri2 = Uri.parse("https://play.google.com/store/apps/details?id=" + context.getPackageName());
                            uri2.getClass();
                            en8Var2.k(uri2);
                        }
                        break;
                }
                return kxbVar;
            }
        };
        int i6 = 4;
        l2bVar.d = new rr(en8Var, lc3Var, i6);
        ((l2b) i9Var.e).e = new kotlin.jvm.functions.Function0<Object>() { // from class: tha
            /* JADX WARN: Code duplicated, block: B:21:0x0099  */
            @Override // defpackage.kotlin.jvm.functions.Function0<Object>
            public final Object invoke() {
                Object obj;
                String str;
                Uri.Builder builderBuildUpon;
                int i7 = i3;
                kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
                en8 en8Var2 = en8Var;
                switch (i7) {
                    case 0:
                        List list = en8Var2.g.a;
                        ArrayList arrayList = new ArrayList(at2.e(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(d4b.i0((String) it.next(), ':'));
                        }
                        int size = arrayList.size();
                        int i8 = 0;
                        do {
                            if (i8 < size) {
                                obj = arrayList.get(i8);
                                i8++;
                            } else {
                                obj = null;
                            }
                            str = (String) obj;
                            builderBuildUpon = Uri.parse("https://play.google.com/store/account/subscriptions").buildUpon();
                            if (str != null) {
                                builderBuildUpon.appendQueryParameter("sku", str);
                            }
                            builderBuildUpon.appendQueryParameter("package", en8Var2.a.getPackageName());
                            Uri uriBuild2 = builderBuildUpon.build();
                            uriBuild2.getClass();
                            en8Var2.k(uriBuild2);
                            break;
                        } while (!en8Var2.o.contains((String) obj));
                        str = (String) obj;
                        builderBuildUpon = Uri.parse("https://play.google.com/store/account/subscriptions").buildUpon();
                        if (str != null) {
                            builderBuildUpon.appendQueryParameter("sku", str);
                        }
                        builderBuildUpon.appendQueryParameter("package", en8Var2.a.getPackageName());
                        Uri uriBuild3 = builderBuildUpon.build();
                        uriBuild3.getClass();
                        en8Var2.k(uriBuild3);
                        break;
                    default:
                        Context context = en8Var2.a;
                        Uri uri = Uri.parse("market://details?id=" + context.getPackageName());
                        uri.getClass();
                        if (!en8Var2.k(uri)) {
                            Uri uri2 = Uri.parse("https://play.google.com/store/apps/details?id=" + context.getPackageName());
                            uri2.getClass();
                            en8Var2.k(uri2);
                        }
                        break;
                }
                return kxbVar;
            }
        };
        ((qq9) i9Var.g).a = new oq1(this, lc3Var, i4);
        ((qq9) i9Var.g).e = new xha(this, lc3Var, i);
        ((qq9) i9Var.g).f = new xha(this, lc3Var, i3);
        p87 p87Var = new p87(o10Var.L);
        f8 f8Var = new f8(i4, lc3Var, i6);
        ((qq9) i9Var.g).b = new qz(p87Var, lc3Var, 7);
        ((qq9) i9Var.g).c = new c05(f8Var, p87Var, (kotlin.coroutines.Continuation<Object>) null);
        int i7 = 15;
        ((qq9) i9Var.g).d = new v09(f8Var, p87Var, lc3Var, i7);
        ((zk7) i9Var.f).c = new xha(this, lc3Var, i4);
        ej ejVar = (ej) i9Var.j;
        ejVar.l = new u53(this, i4);
        ejVar.j = new sha(this, i3);
        ejVar.k = new sha(this, i);
        qq9 qq9Var2 = (qq9) i9Var.d;
        qq9Var2.b = new Function3(this) { // from class: rha
            public final /* synthetic */ aia b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i8 = i3;
                aia aiaVar = this.b;
                switch (i8) {
                    case 0:
                        String str = (String) obj;
                        String str2 = (String) obj2;
                        str.getClass();
                        str2.getClass();
                        k83.H(aiaVar.d, str, str2, (String) obj3, null);
                        return kotlin.Unit.INSTANCE;
                    default:
                        String str3 = (String) obj;
                        String str4 = (String) obj2;
                        Map map = (Map) obj3;
                        str3.getClass();
                        str4.getClass();
                        map.getClass();
                        c53 c53Var = aiaVar.d;
                        tl2.Companion.getClass();
                        tl2 tl2VarA = sl2.a(map);
                        Map map2 = c73.a;
                        c53Var.getClass();
                        return c73.M(c53Var, str3, null, str4.length() == 0 ? hm2.a : new jm2(str4), tl2VarA, 18);
                }
            }
        };
        qq9Var2.d = new sha(this, i4);
        final wz9 wz9Var = o10Var.o0;
        final ti9 ti9Var = new ti9(this, 7);
        v7 v7Var2 = (v7) i9Var.b;
        v7Var2.b = new kotlin.jvm.functions.Function4<Object, Object, Object, Object, Object>() { // from class: vha
            /* JADX WARN: Code duplicated, block: B:22:0x0073  */
            @Override // defpackage.kotlin.jvm.functions.Function4<Object, Object, Object, Object, Object>
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                qd2 qd2Var;
                Boolean boolB;
                Integer numA;
                aia aiaVar = this;
                o10 o10Var2 = aiaVar.a;
                c53 c53Var = aiaVar.d;
                String str = (String) obj;
                Map map = (Map) obj2;
                t09 t09Var = (t09) obj3;
                Function1 function1 = (Function1) obj4;
                str.getClass();
                map.getClass();
                t09Var.getClass();
                ex9 ex9Var = ry9.a;
                sv2 sv2Var = (sv2) ti9Var.invoke();
                ex9Var.getClass();
                ry9 ry9VarB = ex9.b(str, map, sv2Var);
                boolean zBooleanValue = false;
                if (ry9VarB != null) {
                    qd2 qd2Var2 = null;
                    if (ry9VarB instanceof cx9) {
                        String str2 = ((cx9) ry9VarB).b;
                        String strB = bia.b("draft", map);
                        String str3 = strB == null ? "" : strB;
                        Object obj5 = map.get("reveal_unread");
                        d dVar = obj5 instanceof d ? (d) obj5 : null;
                        if (dVar == null) {
                            boolB = null;
                        } else {
                            if (dVar.c()) {
                                dVar = null;
                            }
                            if (dVar != null) {
                                SerialDescriptor inlineClassDescriptor = f86.a;
                                boolB = v3b.b(dVar.a());
                            } else {
                                boolB = null;
                            }
                        }
                        zBooleanValue = boolB != null ? boolB.booleanValue() : false;
                        String strB2 = bia.b("seq", map);
                        Integer num = (strB2 == null || (numA = k4b.A(10, strB2)) == null || numA.intValue() <= 0) ? null : numA;
                        c53Var.getClass();
                        c73.y(c53Var, str2, str3, zBooleanValue, num, t09Var, null);
                    } else if (ry9VarB instanceof bx9) {
                        bx9 bx9Var = (bx9) ry9VarB;
                        String str4 = bx9Var.b;
                        String str5 = bx9Var.c;
                        Map map2 = c73.a;
                        c53Var.getClass();
                        String strG = c73.G(c53Var, str5);
                        if (strG.length() != 0) {
                            c73.B(c53Var, strG);
                            wz9.K(c53Var.a.o0, new bx9(str4, strG), t09Var, function1, 8);
                        }
                    } else {
                        wz9 wz9Var2 = wz9Var;
                        if (wz9Var2.b(ry9VarB)) {
                            jva jvaVar = o10Var2.B0;
                            if (ry9VarB instanceof my9) {
                                String strB3 = bia.b("display_name", map);
                                String str6 = strB3 == null ? "" : strB3;
                                if (str6.length() != 0) {
                                    String str7 = ((my9) ry9VarB).b;
                                    String strB4 = bia.b("avatar_path", map);
                                    String str8 = strB4 == null ? "" : strB4;
                                    String strB5 = bia.b("character_avatar_path", map);
                                    String str9 = strB5 == null ? "" : strB5;
                                    String strB6 = bia.b("character_name", map);
                                    qd2Var2 = new qd2(str7, null, str6, str8, str9, strB6 == null ? "" : strB6, 0, null, 962);
                                }
                                jvaVar.x(((my9) ry9VarB).b, qd2Var2);
                            } else if (ry9VarB instanceof tx9) {
                                String str10 = ((tx9) ry9VarB).b;
                                ys6 ys6Var = jva.a0;
                                jvaVar.x(str10, null);
                            } else if (ry9VarB instanceof cy9) {
                                j72 j72VarG = c73.g(c53Var, ((cy9) ry9VarB).b);
                                if (j72VarG != null && (qd2Var = j72VarG.d) != null) {
                                    qd2Var2 = qd2Var.a.length() > 0 ? qd2Var : null;
                                    if (qd2Var2 != null) {
                                        jvaVar.x(qd2Var2.a, qd2Var2);
                                    }
                                }
                            } else if (ry9VarB instanceof ny9) {
                                String str11 = ((ny9) ry9VarB).b;
                                ys6 ys6Var2 = jva.a0;
                                jvaVar.x(str11, null);
                            } else if (ry9VarB.equals(ox9.b)) {
                                o10Var2.A0.d();
                            }
                            wz9.K(wz9Var2, ry9VarB, t09Var, function1, 8);
                        }
                    }
                    zBooleanValue = true;
                }
                return Boolean.valueOf(zBooleanValue);
            }
        };
        int i8 = 5;
        v7Var2.c = new aa4(wz9Var, i8);
        v7Var2.d = new t53(wz9Var, 7);
        int i9 = 29;
        v7Var2.e = new ig(i9, ti9Var, this, wz9Var);
        v7Var2.f = new aa4(wz9Var, 6);
        zk7 zk7Var = (zk7) i9Var.c;
        zk7Var.b = new ud5(25, this, wz9Var);
        zk7Var.c = new ej9(wz9Var, this);
        this.g = new iy5(i9Var, new mz9(this, lc3Var, i4), gy5Var, new qha(this, i3), (hw9) null, 48);
        y87 y87Var = o10.f2;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(y87Var.Y));
        for (Map.Entry entry : y87Var.entrySet()) {
            linkedHashMap.put(entry.getKey(), (g16) ((Function1) entry.getValue()).invoke(this));
        }
        this.h = linkedHashMap;
        this.k = new ArrayList();
        o10 o10Var2 = this.a;
        p9 p9Var = new p9(o10Var2.N, o10Var2.c);
        this.e = p9Var;
        c53 c53Var = new c53(this.a, p9Var, this.f, this.b);
        c53Var.f = new yh9(g8Var, i3);
        c53Var.i = new jl6(i9, this, g8Var);
        c53Var.h = new o1a(g8Var, i8);
        this.d = c53Var;
        i9 i9Var2 = this.g.a;
        i9Var2.getClass();
        ej ejVar2 = (ej) i9Var2.j;
        ejVar2.c = new p43(c53Var, i4);
        ejVar2.d = new o43(c53Var, i7);
        ejVar2.e = new o43(c53Var, 16);
        ejVar2.f = new o43(c53Var, 17);
        ejVar2.g = new o43(c53Var, 18);
        ejVar2.h = new o43(c53Var, 19);
        ejVar2.a = new rs1(c53Var, i5);
        ejVar2.b = new f53(c53Var, lc3Var, i);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, mc3 mc3Var) throws Throwable {
        zha zhaVar;
        gh8 gh8Var;
        String str2;
        gh8 gh8Var2;
        if (mc3Var instanceof zha) {
            zhaVar = (zha) mc3Var;
            int i = zhaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zhaVar.e = i - Integer.MIN_VALUE;
            } else {
                zhaVar = new zha(this, mc3Var);
            }
        } else {
            zhaVar = new zha(this, mc3Var);
        }
        Object obj = zhaVar.c;
        int i2 = zhaVar.e;
        o10 o10Var = this.a;
        if (i2 == 0) {
            ac5.d(obj);
            if (x16.d(str, "location")) {
                gh8Var = gh8.d;
            } else {
                if (!x16.d(str, "notifications")) {
                    return Boolean.FALSE;
                }
                gh8Var = gh8.c;
            }
            fg1 fg1Var = o10Var.u;
            zhaVar.a = str;
            zhaVar.b = gh8Var;
            zhaVar.e = 1;
            Object objJ = fg1Var.j(gh8Var, zhaVar);
            af3 af3Var = af3.a;
            if (objJ == af3Var) {
                return af3Var;
            }
            str2 = str;
            gh8Var2 = gh8Var;
            obj = objJ;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gh8Var2 = zhaVar.b;
            str2 = zhaVar.a;
            ac5.d(obj);
        }
        kh8 kh8Var = (kh8) obj;
        if (gh8Var2 == gh8.c) {
            yk3 yk3Var = o10Var.y;
            ((MutableStateFlow<Object>) yk3Var.f).setValue(((fg1) yk3Var.c).i());
            ((MutableStateFlow<Object>) yk3Var.g).setValue(Boolean.TRUE);
            o10Var.J0.h0();
        }
        o10Var.j.i("permission_outcome", bb7.j(new vb8("source", new xfb(str2)), new vb8("state", new xfb(kh8Var.a ? "granted" : "denied")), new vb8("prompted", new ufb(kh8Var.b)), new vb8("context", new xfb("session"))));
        return Boolean.valueOf(kh8Var.a);
    }
}
