package defpackage;

import com.google.crypto.tink.shaded.protobuf.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class g8 {
    public static final List t = at2.k(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(5.0d), Double.valueOf(15.0d), Double.valueOf(30.0d));
    public static final Set u = g40.T(new z8[]{z8.e, z8.f, z8.g});
    public final String a;
    public final ri9 b;
    public final kotlinx.coroutines.CoroutineScope c;
    public final qz d;
    public final p1 e;
    public final List f;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> g;
    public final kotlinx.coroutines.flow.StateFlow<Object> h;
    public q19 i;
    public ci6 j;
    public im7 k;
    public final d6 l;
    public final Object m;
    public final ArrayList n;
    public final HashMap o;
    public ru3 p;
    public kotlinx.coroutines.Job q;
    public final ArrayList r;
    public final HashMap s;

    public g8(String str, List list, ri9 ri9Var, kotlinx.coroutines.CoroutineScope ye3Var, qz qzVar, p1 p1Var) {
        Object ce9Var;
        List list2;
        Object value;
        x7 x7Var;
        str.getClass();
        ri9Var.getClass();
        ye3Var.getClass();
        List list3 = t;
        list3.getClass();
        this.a = str;
        this.b = ri9Var;
        this.c = ye3Var;
        this.d = qzVar;
        this.e = p1Var;
        this.f = list3;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = m1f.a(new x7(null, null, null, new u38((String) null, false, (String) null, (String) null, false, false, (String) null, (String) null, (String) null, false, (String) null, (String) null, false, false, false, false, false, false, false, (String) null, (ArrayList) null, 4194303), null, null, false, vj4.a, null, null, null, false));
        this.g = v0bVarA;
        this.h = xn0.b(v0bVarA);
        this.l = new d6(2, false ? 1 : 0, 1);
        this.m = new Object();
        this.n = new ArrayList(list);
        this.o = new HashMap();
        this.r = new ArrayList();
        this.s = new HashMap();
        k8 k8VarB = gd5.b(str, ri9Var);
        String strD = ((v8) ri9Var.b).d.d(i());
        if (strD != null) {
            try {
                v96.Companion.getClass();
                l86 l86Var = q96.b;
                KSerializer kSerializerSerializer = a9.Companion.serializer();
                kSerializerSerializer.getClass();
                ce9Var = (List) l86Var.b(strD, new t30(kSerializerSerializer, 0));
            } catch (Throwable th) {
                ce9Var = new ce9(th);
            }
            list2 = (List) (ce9Var instanceof ce9 ? null : ce9Var);
        } else {
            list2 = null;
        }
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.g;
        do {
            value = v0bVar.getValue();
            x7 x7VarA = (x7) value;
            if (k8VarB != null) {
                Integer numValueOf = Integer.valueOf(k8VarB.c);
                Long l = k8VarB.b;
                u7 u7Var = k8VarB.d;
                u38 u38Var = k8VarB.e;
                String str2 = k8VarB.f;
                String str3 = k8VarB.g;
                x7VarA = x7.a(x7VarA, numValueOf, l, u7Var, u38Var, str2, str3.length() == 0 ? null : str3, false, null, null, null, null, 4032);
            }
            x7Var = x7VarA;
        } while (!v0bVar.a(value, list2 != null ? x7.a(x7Var, null, null, null, null, null, null, false, list2, null, null, null, 3967) : x7Var));
        j();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:4:0x000a, B:6:0x0018, B:8:0x0022, B:24:0x004f, B:25:0x0051, B:27:0x005c, B:31:0x0062, B:33:0x006c, B:34:0x006e, B:37:0x0077, B:39:0x008d, B:11:0x0029, B:14:0x002f, B:16:0x0035, B:22:0x0047), top: B:49:0x000a }] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r19.c > r3.intValue()) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.k8 r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g8.a(k8):void");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(z8 z8Var, mc3 mc3Var) {
        y7 y7Var;
        yy2 yy2VarB;
        r6b r6bVar;
        List listH;
        if (mc3Var instanceof y7) {
            y7Var = (y7) mc3Var;
            int i = y7Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                y7Var.d = i - Integer.MIN_VALUE;
            } else {
                y7Var = new y7(this, mc3Var);
            }
        } else {
            y7Var = new y7(this, mc3Var);
        }
        Object obj = y7Var.b;
        af3 af3Var = af3.a;
        int i2 = y7Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            List listH2 = h();
            if (listH2 == null || !listH2.isEmpty()) {
                Iterator it = listH2.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((a9) it.next()).a != z8Var);
            }
            return o6b.a;
        }
        if (i2 != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z8Var = y7Var.a;
        ac5.d(obj);
        do {
            synchronized (this.m) {
                try {
                    if (!e() && ((listH = h()) == null || !listH.isEmpty())) {
                        Iterator it2 = listH.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                yy2VarB = null;
                                break;
                            }
                            if (((a9) it2.next()).a == z8Var) {
                                yy2VarB = n.b();
                                this.r.add(yy2VarB);
                                break;
                            }
                        }
                    } else {
                        yy2VarB = null;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (yy2VarB == null) {
                if (e()) {
                    return p6b.a;
                }
                synchronized (this.m) {
                    r6bVar = (r6b) this.s.get(z8Var);
                }
                return r6bVar == null ? o6b.a : r6bVar;
            }
            y7Var.a = z8Var;
            y7Var.d = 1;
        } while (yy2VarB.w(y7Var) != af3Var);
        return af3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(r7 r7Var, mc3 mc3Var) {
        z7 z7Var;
        Object value;
        Iterator it;
        r7 r7Var2;
        if (mc3Var instanceof z7) {
            z7Var = (z7) mc3Var;
            int i = z7Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z7Var.e = i - Integer.MIN_VALUE;
            } else {
                z7Var = new z7(this, mc3Var);
            }
        } else {
            z7Var = new z7(this, mc3Var);
        }
        Object obj = z7Var.c;
        af3 af3Var = af3.a;
        int i2 = z7Var.e;
        if (i2 == 0) {
            ac5.d(obj);
            synchronized (this.m) {
                if (e()) {
                    return kxb.a;
                }
                kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.g;
                do {
                    value = v0bVar.getValue();
                } while (!v0bVar.a(value, x7.a((x7) value, null, null, null, null, null, null, false, vj4.a, null, null, null, 1919)));
                Collection collectionValues = this.o.values();
                collectionValues.getClass();
                List listO0 = zs2.o0(collectionValues);
                this.o.clear();
                ru3 ru3Var = this.p;
                this.p = null;
                this.q = null;
                ((v8) this.b.b).d.f(i(), null);
                ((v8) this.b.b).d.f("account.state." + this.a, null);
                List listO1 = zs2.o0(this.n);
                for (Object obj2 : listO0) {
                    obj2.getClass();
                    ((s66) obj2).cancel(null);
                }
                if (ru3Var != null) {
                    ru3Var.cancel(null);
                }
                o();
                it = listO1.iterator();
                r7Var2 = r7Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Iterator it2 = z7Var.b;
            r7 r7Var3 = z7Var.a;
            ac5.d(obj);
            it = it2;
            r7Var2 = r7Var3;
        }
        while (it.hasNext()) {
            l8 l8Var = (l8) it.next();
            z7Var.a = r7Var2;
            z7Var.b = it;
            z7Var.e = 1;
            if (l8Var.a(r7Var2, z7Var) == af3Var) {
                return af3Var;
            }
        }
        return kxb.a;
    }

    public final String d() {
        Object objPrevious;
        String str;
        List listH = h();
        ListIterator listIterator = listH.listIterator(listH.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((a9) objPrevious).a != z8.g);
        a9 a9Var = (a9) objPrevious;
        if (a9Var != null && (str = a9Var.b) != null) {
            return str;
        }
        String str2 = ((x7) this.h.a.getValue()).k;
        return str2 == null ? g().g : str2;
    }

    public final boolean e() {
        return ((x7) this.h.a.getValue()).l;
    }

    public final u7 f() {
        return ((x7) this.h.a.getValue()).c;
    }

    public final u38 g() {
        return ((x7) this.h.a.getValue()).d;
    }

    public final List h() {
        return ((x7) this.h.a.getValue()).h;
    }

    public final String i() {
        return ig0.i("account.submissions.", this.a);
    }

    public final void j() {
        synchronized (this.m) {
            if (this.q == null && !h().isEmpty()) {
                this.q = r(new p1(this, null, 2));
            }
        }
    }

    public final void k() {
        List listH = h();
        boolean zIsEmpty = listH.isEmpty();
        ri9 ri9Var = this.b;
        if (zIsEmpty) {
            ((v8) ri9Var.b).d.f(i(), null);
            return;
        }
        String strI = i();
        v96.Companion.getClass();
        l86 l86Var = q96.b;
        KSerializer kSerializerSerializer = a9.Companion.serializer();
        kSerializerSerializer.getClass();
        ((v8) ri9Var.b).d.f(strI, l86Var.d(new t30(kSerializerSerializer, 0), listH));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(mc3 mc3Var) {
        b8 b8Var;
        if (mc3Var instanceof b8) {
            b8Var = (b8) mc3Var;
            int i = b8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b8Var.c = i - Integer.MIN_VALUE;
            } else {
                b8Var = new b8(this, mc3Var);
            }
        } else {
            b8Var = new b8(this, mc3Var);
        }
        Object objInvoke = b8Var.a;
        af3 af3Var = af3.a;
        int i2 = b8Var.c;
        if (i2 == 0) {
            ac5.d(objInvoke);
            x10 x10Var = y10.b;
            String strD = ((v8) this.b.b).d.d("language.reported");
            x10Var.getClass();
            y10 y10VarA = x10.a(strD);
            String strD2 = ((v8) this.b.b).d.d("language.reported_choice");
            if (strD2 == null) {
                strD2 = "";
            }
            boolean z = x10.a(strD2) != null;
            wo7 wo7Var = z10.b;
            y10 y10Var = y10.d;
            wo7Var.getClass();
            z10 z10Var = (y10Var != null || z) ? z10.APP_SETTING : z10.DEVICE_LANGUAGE;
            qz qzVar = this.d;
            b8Var.c = 1;
            objInvoke = qzVar.invoke(y10VarA, z10Var, b8Var);
            if (objInvoke == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objInvoke);
        }
        k8 k8Var = (k8) objInvoke;
        if (k8Var != null) {
            ri9 ri9Var = this.b;
            y10.b.getClass();
            ((v8) ri9Var.b).d.f("language.reported", y10.c.a);
            ri9 ri9Var2 = this.b;
            y10 y10Var2 = y10.d;
            ((v8) ri9Var2.b).d.f("language.reported_choice", y10Var2 != null ? y10Var2.a : "");
        }
        return k8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(mc3 mc3Var) {
        c8 c8Var;
        ru3 ru3VarA;
        qu3 qu3Var;
        k8 k8Var;
        if (mc3Var instanceof c8) {
            c8Var = (c8) mc3Var;
            int i = c8Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8Var.d = i - Integer.MIN_VALUE;
            } else {
                c8Var = new c8(this, mc3Var);
            }
        } else {
            c8Var = new c8(this, mc3Var);
        }
        Object objW = c8Var.b;
        af3 af3Var = af3.a;
        int i2 = c8Var.d;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (i2 == 0) {
            ac5.d(objW);
            synchronized (this.m) {
                ru3VarA = this.p;
                if (ru3VarA == null) {
                    ru3VarA = qce.a(this.c, null, null, new d8(this, lc3Var, 0), 3);
                    this.p = ru3VarA;
                }
            }
            try {
                c8Var.a = ru3VarA;
                c8Var.d = 1;
                objW = ru3VarA.w(c8Var);
                if (objW == af3Var) {
                    return af3Var;
                }
                qu3Var = ru3VarA;
            } catch (CancellationException e) {
                e = e;
                qu3Var = ru3VarA;
                if (!zye.h(this.c) && !e()) {
                    throw e;
                }
                k8Var = null;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            qu3Var = c8Var.a;
            try {
                ac5.d(objW);
            } catch (CancellationException e2) {
                e = e2;
                if (!zye.h(this.c)) {
                }
                k8Var = null;
            }
        }
        k8Var = (k8) objW;
        synchronized (this.m) {
            if (this.p == qu3Var) {
                this.p = null;
            }
        }
        if (e() || k8Var == null) {
            return null;
        }
        a(k8Var);
        return k8Var;
    }

    public final void n(r6b r6bVar) {
        Object value;
        x7 x7Var;
        synchronized (this.m) {
            a9 a9Var = (a9) zs2.J(h());
            if (a9Var == null) {
                return;
            }
            this.s.put(a9Var.a, r6bVar);
            kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.g;
            do {
                value = v0bVar.getValue();
                x7Var = (x7) value;
            } while (!v0bVar.a(value, x7.a(x7Var, null, null, null, null, null, null, false, zs2.E(x7Var.h, 1), null, null, null, 3967)));
            k();
            o();
            im7 im7Var = this.k;
            if (im7Var != null) {
                im7Var.invoke(this);
            }
        }
    }

    public final void o() {
        List listO0;
        synchronized (this.m) {
            listO0 = zs2.o0(this.r);
            this.r.clear();
        }
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            ((yy2) ((xy2) it.next())).S(kxb.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0043 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01c1 -> B:18:0x0044). Please report as a decompilation issue!!! */
    public final Object p(mc3 mc3Var) throws Throwable {
        e8 e8Var;
        int i;
        a9 a9Var;
        Object value;
        Object value2;
        Object value3;
        if (mc3Var instanceof e8) {
            e8Var = (e8) mc3Var;
            int i2 = e8Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e8Var.e = i2 - Integer.MIN_VALUE;
            } else {
                e8Var = new e8(this, mc3Var);
            }
        } else {
            e8Var = new e8(this, mc3Var);
        }
        Object objInvoke = e8Var.c;
        af3 af3Var = af3.a;
        int i3 = e8Var.e;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        int i4 = 0;
        int i5 = 2;
        if (i3 == 0) {
            ac5.d(objInvoke);
            i = 0;
        } else if (i3 == 1) {
            i = e8Var.a;
            a9Var = e8Var.b;
            ac5.d(objInvoke);
            n6b n6bVar = (n6b) objInvoke;
            if (!e() || !x16.d(zs2.J(h()), a9Var)) {
                return kxb.a;
            }
            if (n6bVar instanceof k6b) {
                k8 k8Var = ((k6b) n6bVar).a;
                if (k8Var != null) {
                    a(k8Var);
                }
                synchronized (this.m) {
                    try {
                        int iOrdinal = a9Var.a.ordinal();
                        if (iOrdinal == 0) {
                            kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.g;
                            do {
                                value = v0bVar.getValue();
                            } while (!v0bVar.a(value, x7.a((x7) value, null, null, null, null, null, null, false, null, a9Var.b, null, null, 3839)));
                        } else if (iOrdinal == 1) {
                            kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar2 = this.g;
                            do {
                                value2 = v0bVar2.getValue();
                            } while (!v0bVar2.a(value2, x7.a((x7) value2, null, null, null, null, null, null, false, null, null, a9Var.b, null, 3583)));
                        } else if (iOrdinal != 2 && iOrdinal != 3) {
                            if (iOrdinal != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar3 = this.g;
                            do {
                                value3 = v0bVar3.getValue();
                            } while (!v0bVar3.a(value3, x7.a((x7) value3, null, null, null, null, null, null, false, null, null, null, a9Var.b, 3071)));
                            throw th;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n(o6b.a);
            } else {
                if (!(n6bVar instanceof l6b)) {
                    if (!x16.d(n6bVar, m6b.a)) {
                        d21.g();
                        return null;
                    }
                    if (u.contains(a9Var.a)) {
                        n(new q6b("transport"));
                        ci6 ci6Var = this.j;
                        if (ci6Var != null) {
                            ci6Var.invoke(a9Var, "transport");
                        }
                    } else {
                        List list = this.f;
                        double dC = ((r49.a.c() * 0.4d) + 0.8d) * ((Number) list.get(Math.min(i, list.size() - 1))).doubleValue();
                        i++;
                        d6 d6Var = this.l;
                        Double d = new Double(dC);
                        e8Var.b = null;
                        e8Var.a = i;
                        e8Var.e = 2;
                        if (d6Var.invoke(d, e8Var) != af3Var) {
                        }
                    }
                    return af3Var;
                }
                l6b l6bVar = (l6b) n6bVar;
                n(new q6b(l6bVar.a));
                ci6 ci6Var2 = this.j;
                if (ci6Var2 != null) {
                    ci6Var2.invoke(a9Var, l6bVar.a);
                }
                if (x16.d(l6bVar.a, "account_suspended")) {
                    r(new f8(i5, lc3Var, i4));
                }
            }
            i = 0;
        } else {
            if (i3 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = e8Var.a;
            ac5.d(objInvoke);
        }
        if (e()) {
            return kxb.a;
        }
        a9Var = (a9) zs2.J(h());
        if (a9Var == null) {
            return kxb.a;
        }
        p1 p1Var = this.e;
        e8Var.b = a9Var;
        e8Var.a = i;
        e8Var.e = 1;
        objInvoke = p1Var.invoke(a9Var, e8Var);
        if (objInvoke != af3Var) {
            n6b n6bVar2 = (n6b) objInvoke;
            if (!e()) {
            }
            return kxb.a;
        }
        return af3Var;
    }

    public final void q(a9 a9Var) {
        Object value;
        x7 x7Var;
        synchronized (this.m) {
            if (e()) {
                return;
            }
            kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.g;
            do {
                value = v0bVar.getValue();
                x7Var = (x7) value;
            } while (!v0bVar.a(value, x7.a(x7Var, null, null, null, null, null, null, false, zs2.Y(x7Var.h, a9Var), null, null, null, 3967)));
            k();
            j();
        }
    }

    public final kotlinx.coroutines.Job r(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        UUID uuidRandomUUID = UUID.randomUUID();
        kotlinx.coroutines.Job wzaVarF = qce.f(this.c, null, null, new r1(this, q75Var, uuidRandomUUID, null, 1), 3);
        synchronized (this.m) {
            if (!wzaVarF.Q()) {
                this.o.put(uuidRandomUUID, wzaVarF);
            }
        }
        return wzaVarF;
    }
}
