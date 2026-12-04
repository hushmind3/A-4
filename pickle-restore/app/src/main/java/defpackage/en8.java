package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class en8 {
    public final Context a;
    public final kotlinx.coroutines.CoroutineScope b;
    public final iz c;
    public final iz d;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> e;
    public final kotlinx.coroutines.flow.StateFlow<Object> f;
    public im8 g;
    public im8 h;
    public List i;
    public List j;
    public List k;
    public boolean l;
    public boolean m;
    public boolean n;
    public Set o;
    public String p;
    public p43 q;
    public kotlin.jvm.functions.Function0<Object> r;
    public yy2 s;
    public kotlinx.coroutines.Job t;
    public yy2 u;
    public boolean v;
    public final qr0 w;
    public vb8 x;

    public en8(Context context, kotlinx.coroutines.CoroutineScope ec3Var, iz izVar, iz izVar2) {
        qr0 h0eVar;
        this.a = context;
        this.b = ec3Var;
        this.c = izVar;
        this.d = izVar2;
        kotlinx.coroutines.flow.MutableStateFlow<Object> a = m1f.a(0L);
        this.e = a;
        this.f = xn0.b(a);
        vj4 vj4Var = vj4.a;
        this.g = new im8(vj4Var, vj4Var);
        this.h = new im8(vj4Var, vj4Var);
        this.i = vj4Var;
        this.j = vj4Var;
        this.k = vj4Var;
        this.o = zj4.a;
        this.r = new b07(28);
        m65 m65Var = new m65(this, 18);
        pr0 pr0Var = new pr0(context);
        pr0Var.c = m65Var;
        pr0Var.a = new ub6(5);
        pr0Var.d = true;
        if (pr0Var.c == null) {
            in3.n("Please provide a valid listener for purchases updates.");
            throw null;
        }
        if (pr0Var.a == null) {
            in3.n("Pending purchases for one-time products must be supported.");
            throw null;
        }
        pr0Var.a.getClass();
        m65 m65Var2 = pr0Var.c;
        ub6 ub6Var = pr0Var.a;
        if (m65Var2 != null) {
            m65 m65Var3 = pr0Var.c;
            h0eVar = pr0Var.a() ? new h0e(ub6Var, context, m65Var3, pr0Var) : new qr0(ub6Var, context, m65Var3, pr0Var);
        } else {
            h0eVar = pr0Var.a() ? new h0e(ub6Var, context, pr0Var) : new qr0(ub6Var, context, pr0Var);
        }
        this.w = h0eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        if (r9 == r6) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(n09 n09Var, mc3 mc3Var) {
        nm8 nm8Var;
        Object obj;
        int i;
        if (mc3Var instanceof nm8) {
            nm8Var = (nm8) mc3Var;
            int i2 = nm8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nm8Var.d = i2 - Integer.MIN_VALUE;
                obj = nm8Var.b;
                i = nm8Var.d;
                kxb kxbVar = kxb.a;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    if (!n09Var.c.optBoolean("acknowledged", true) && n09Var.a() == 1) {
                        nm8Var.a = n09Var;
                        nm8Var.d = 1;
                        obj = f(nm8Var);
                    }
                    return kxbVar;
                }
                if (i != 1) {
                    if (i == 2) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n09Var = nm8Var.a;
                ac5.d(obj);
                if (((Boolean) obj).booleanValue()) {
                    String b = n09Var.b();
                    if (b == null) {
                        in3.n("Purchase token must be set");
                        return null;
                    }
                    ee eeVar = new ee();
                    eeVar.b = b;
                    nm8Var.a = null;
                    nm8Var.d = 2;
                    oh1 oh1Var = new oh1(1, pia.c(nm8Var));
                    oh1Var.u();
                    this.w.a(eeVar, new kj(oh1Var, 6));
                    if (oh1Var.s() == obj2) {
                        return obj2;
                    }
                }
                return kxbVar;
            }
        }
        nm8Var = new nm8(this, mc3Var);
        obj = nm8Var.b;
        i = nm8Var.d;
        kxb kxbVar2 = kxb.a;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return kxbVar2;
    }

    public final void b() {
        im8 im8Var = this.h;
        if (im8Var.a.isEmpty() && im8Var.b.isEmpty()) {
            return;
        }
        List list = this.h.a;
        ArrayList arrayList = new ArrayList(at2.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d4b.i0((String) it.next(), ':'));
        }
        Set set = this.o;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : set) {
            if (!arrayList.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        im8 im8Var2 = new im8(zs2.X(this.h.a, zs2.e0(arrayList2)), this.h.b);
        if (im8Var2.equals(this.g)) {
            return;
        }
        this.g = im8Var2;
        this.l = false;
        this.m = false;
        vj4 vj4Var = vj4.a;
        this.j = vj4Var;
        this.k = vj4Var;
        c();
        kotlinx.coroutines.Job wzaVar = this.t;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.t = qce.f(this.b, null, null, new em6(this, im8Var2, lc3Var, 21), 3);
    }

    public final void c() {
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.e;
        Long valueOf = Long.valueOf(((Number) v0bVar.getValue()).longValue() + 1);
        v0bVar.getClass();
        v0bVar.k(null, valueOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004b, code lost:
    
        if (r9 == r6) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(n09 n09Var, mc3 mc3Var) {
        om8 om8Var;
        Object obj;
        int i;
        if (mc3Var instanceof om8) {
            om8Var = (om8) mc3Var;
            int i2 = om8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                om8Var.d = i2 - Integer.MIN_VALUE;
                obj = om8Var.b;
                i = om8Var.d;
                kxb kxbVar = kxb.a;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    if (n09Var.a() == 1) {
                        om8Var.a = n09Var;
                        om8Var.d = 1;
                        obj = f(om8Var);
                    }
                    return kxbVar;
                }
                if (i != 1) {
                    if (i == 2) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n09Var = om8Var.a;
                ac5.d(obj);
                if (((Boolean) obj).booleanValue()) {
                    String b = n09Var.b();
                    if (b == null) {
                        in3.n("Purchase token must be set");
                        return null;
                    }
                    nf nfVar = new nf(5);
                    nfVar.b = b;
                    om8Var.a = null;
                    om8Var.d = 2;
                    oh1 oh1Var = new oh1(1, pia.c(om8Var));
                    oh1Var.u();
                    this.w.b(nfVar, new fw1(oh1Var));
                    if (oh1Var.s() == obj2) {
                        return obj2;
                    }
                }
                return kxbVar;
            }
        }
        om8Var = new om8(this, mc3Var);
        obj = om8Var.b;
        i = om8Var.d;
        kxb kxbVar2 = kxb.a;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return kxbVar2;
    }

    public final String e(n09 n09Var) {
        Object obj;
        String str = (String) zs2.J(n09Var.c());
        if (str == null) {
            str = "";
        }
        Iterator it = this.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (x16.d(((fm8) obj).a.c, str)) {
                break;
            }
        }
        fm8 fm8Var = (fm8) obj;
        return fm8Var != null ? fm8Var.c() : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(mc3 mc3Var) {
        pm8 pm8Var;
        int i;
        yy2 yy2Var;
        if (mc3Var instanceof pm8) {
            pm8Var = (pm8) mc3Var;
            int i2 = pm8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pm8Var.d = i2 - Integer.MIN_VALUE;
                Object obj = pm8Var.b;
                i = pm8Var.d;
                kotlin.coroutines.Continuation<Object> lc3Var = null;
                af3 af3Var = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    qr0 qr0Var = this.w;
                    if (qr0Var.A ? true : qr0Var.H()) {
                        return Boolean.TRUE;
                    }
                    yy2 yy2Var2 = this.u;
                    if (yy2Var2 != null) {
                        pm8Var.a = null;
                        pm8Var.d = 1;
                        Object w = yy2Var2.w(pm8Var);
                        if (w != af3Var) {
                            return w;
                        }
                    } else {
                        yy2 b = n.b();
                        this.u = b;
                        as3 as3Var = j54.a;
                        mh5 mh5Var = z77.a.f;
                        aw3 aw3Var = new aw3(this, b, lc3Var, 18);
                        pm8Var.a = b;
                        pm8Var.d = 2;
                        if (qce.g(mh5Var, aw3Var, pm8Var) != af3Var) {
                            yy2Var = b;
                        }
                    }
                }
                if (i == 1) {
                    ac5.d(obj);
                    return obj;
                }
                if (i != 2) {
                    if (i == 3) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy2Var = pm8Var.a;
                ac5.d(obj);
                pm8Var.a = null;
                pm8Var.d = 3;
                Object w2 = yy2Var.w(pm8Var);
                return w2 != af3Var ? af3Var : w2;
            }
        }
        pm8Var = new pm8(this, mc3Var);
        Object obj2 = pm8Var.b;
        i = pm8Var.d;
        kotlin.coroutines.Continuation<Object> lc3Var2 = null;
        af3 af3Var2 = af3.a;
        if (i != 0) {
        }
        pm8Var.a = null;
        pm8Var.d = 3;
        Object w22 = yy2Var.w(pm8Var);
        if (w22 != af3Var2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0097, code lost:
    
        if (r14 == r6) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0040, code lost:
    
        if (r14 == r6) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(mc3 mc3Var) {
        qm8 qm8Var;
        Object obj;
        int i;
        if (mc3Var instanceof qm8) {
            qm8Var = (qm8) mc3Var;
            int i2 = qm8Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qm8Var.c = i2 - Integer.MIN_VALUE;
                obj = qm8Var.a;
                i = qm8Var.c;
                kxb kxbVar = kxb.a;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    qm8Var.c = 1;
                    obj = f(qm8Var);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        fb7.a((String) obj);
                        return kxbVar;
                    }
                    ac5.d(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    fb7.a(null);
                    return kxbVar;
                }
                qm8Var.c = 2;
                oh1 oh1Var = new oh1(1, pia.c(qm8Var));
                oh1Var.u();
                k6 k6Var = new k6(oh1Var, 3);
                qr0 qr0Var = this.w;
                qr0Var.getClass();
                if (qr0.g(new m07(4, qr0Var, k6Var), 30000L, new j85(18, qr0Var, k6Var), qr0Var.h(), qr0Var.f()) == null) {
                    tr0 k = qr0Var.k();
                    qr0Var.t(25, 13, k);
                    k6Var.a(k);
                }
                obj = oh1Var.s();
            }
        }
        qm8Var = new qm8(this, mc3Var);
        obj = qm8Var.a;
        i = qm8Var.c;
        kxb kxbVar2 = kxb.a;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(gm8 gm8Var, tr0 tr0Var, mc3 mc3Var) {
        rm8 rm8Var;
        int i;
        int i2;
        String str;
        if (mc3Var instanceof rm8) {
            rm8Var = (rm8) mc3Var;
            int i3 = rm8Var.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rm8Var.d = i3 - Integer.MIN_VALUE;
                Object obj = rm8Var.b;
                i = rm8Var.d;
                if (i != 0) {
                    ac5.d(obj);
                    if ((gm8Var instanceof em8) && tr0Var.a == 7) {
                        rm8Var.a = tr0Var;
                        rm8Var.d = 1;
                        Object s = s(rm8Var);
                        Object obj2 = af3.a;
                        if (s == obj2) {
                            return obj2;
                        }
                    }
                } else {
                    if (i != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tr0 tr0Var2 = rm8Var.a;
                    ac5.d(obj);
                    tr0Var = tr0Var2;
                }
                tr0Var.getClass();
                i2 = tr0Var.a;
                if (i2 == -2) {
                    str = "network";
                    if (i2 != -1 && i2 != 2) {
                        if (i2 == 3) {
                            str = "billing_unavailable";
                        } else if (i2 == 4) {
                            str = "product_unavailable";
                        } else if (i2 == 5) {
                            str = "developer_error";
                        } else if (i2 == 7) {
                            str = "already_owned";
                        } else if (i2 != 12) {
                            str = "unknown";
                        }
                    }
                } else {
                    str = "purchase_not_allowed";
                }
                return new jm8("failed", str, "");
            }
        }
        rm8Var = new rm8(this, mc3Var);
        Object obj3 = rm8Var.b;
        i = rm8Var.d;
        if (i != 0) {
        }
        tr0Var.getClass();
        i2 = tr0Var.a;
        if (i2 == -2) {
        }
        return new jm8("failed", str, "");
    }

    public final boolean i() {
        List list = this.h.a;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this.o.contains(d4b.i0((String) it.next(), ':'))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (r1 == r12) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x02fa, code lost:
    
        if (defpackage.k1f.c(1000, r2) == r12) goto L152;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x02fa -> B:12:0x02fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0300 -> B:12:0x02fd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(im8 im8Var, mc3 mc3Var) {
        sm8 sm8Var;
        int i;
        im8 im8Var2;
        List o0;
        int i2;
        im8 im8Var3;
        List list;
        int i3;
        im8 im8Var4;
        List list2;
        List list3;
        Object obj;
        ArrayList arrayList;
        Object obj2;
        em8 em8Var;
        Object obj3;
        List list4;
        Iterator it;
        Object obj4;
        int i4;
        Object obj5;
        int i5;
        if (mc3Var instanceof sm8) {
            sm8Var = (sm8) mc3Var;
            int i6 = sm8Var.g;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                sm8Var.g = i6 - Integer.MIN_VALUE;
                Object obj6 = sm8Var.e;
                i = sm8Var.g;
                char c = ':';
                int i7 = 10;
                kxb kxbVar = kxb.a;
                int i8 = 2;
                List list5 = null;
                int i9 = 1;
                Object obj7 = af3.a;
                if (i != 0) {
                    ac5.d(obj6);
                    im8Var2 = im8Var;
                    List list6 = im8Var2.a;
                    ArrayList arrayList2 = new ArrayList(at2.e(list6, 10));
                    Iterator it2 = list6.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(d4b.i0((String) it2.next(), ':'));
                    }
                    o0 = zs2.o0(zs2.s0(arrayList2));
                    i2 = 0;
                    im8 im8Var5 = this.g;
                    if (i2 >= i8) {
                    }
                    return kxbVar;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        i3 = sm8Var.d;
                        list = sm8Var.b;
                        im8Var3 = sm8Var.a;
                        ac5.d(obj6);
                        List list7 = null;
                        im8Var2 = im8Var3;
                        List list8 = list;
                        i2 = i3 + 1;
                        o0 = list8;
                        list5 = list7;
                        i9 = 1;
                        c = ':';
                        i7 = 10;
                        i8 = 2;
                        im8 im8Var52 = this.g;
                        if (i2 >= i8) {
                            boolean z = i9;
                            if (x16.d(im8Var2, im8Var52)) {
                                this.m = z;
                                c();
                                return kxbVar;
                            }
                        } else if (x16.d(im8Var2, im8Var52)) {
                            sm8Var.a = im8Var2;
                            sm8Var.b = o0;
                            sm8Var.c = list5;
                            sm8Var.d = i2;
                            sm8Var.g = i9;
                            Object m = m(sm8Var, "subs", o0);
                            if (m != obj7) {
                                im8Var4 = im8Var2;
                                obj6 = m;
                                list2 = o0;
                                i3 = i2;
                                list3 = (List) obj6;
                                if (list3 == null) {
                                    List list9 = im8Var4.b;
                                    sm8Var.a = im8Var4;
                                    sm8Var.b = list2;
                                    sm8Var.c = list3;
                                    sm8Var.d = i3;
                                    sm8Var.g = i8;
                                    obj6 = m(sm8Var, "inapp", list9);
                                } else {
                                    list = list2;
                                    im8Var3 = im8Var4;
                                    if (i3 != 0) {
                                        sm8Var.a = im8Var3;
                                        sm8Var.b = list;
                                        list7 = null;
                                        sm8Var.c = null;
                                        sm8Var.d = i3;
                                        sm8Var.g = 3;
                                    } else {
                                        list7 = null;
                                    }
                                    im8Var2 = im8Var3;
                                    List list82 = list;
                                    i2 = i3 + 1;
                                    o0 = list82;
                                    list5 = list7;
                                    i9 = 1;
                                    c = ':';
                                    i7 = 10;
                                    i8 = 2;
                                    im8 im8Var522 = this.g;
                                    if (i2 >= i8) {
                                    }
                                }
                            }
                            return obj7;
                        }
                        return kxbVar;
                    }
                    i3 = sm8Var.d;
                    list3 = sm8Var.c;
                    list2 = sm8Var.b;
                    im8Var4 = sm8Var.a;
                    ac5.d(obj6);
                    List list10 = (List) obj6;
                    vj4 vj4Var = vj4.a;
                    if (list10 == null) {
                        list10 = vj4Var;
                    }
                    if (x16.d(im8Var4, this.g)) {
                        if (!list3.isEmpty() || !list10.isEmpty()) {
                            List list11 = im8Var4.a;
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it3 = list11.iterator();
                            while (it3.hasNext()) {
                                String str = (String) it3.next();
                                String i0 = d4b.i0(str, c);
                                String f0 = d4b.f0(c, str, "");
                                Iterator it4 = list3.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        obj3 = list5;
                                        break;
                                    }
                                    obj3 = it4.next();
                                    if (x16.d(((uu8) obj3).c, i0)) {
                                        break;
                                    }
                                }
                                uu8 uu8Var = (uu8) obj3;
                                if (uu8Var == null) {
                                    c = ':';
                                } else {
                                    List list12 = uu8Var.j;
                                    if (list12 == null) {
                                        list12 = vj4Var;
                                    }
                                    ArrayList arrayList4 = new ArrayList(at2.e(list12, i7));
                                    Iterator it5 = list12.iterator();
                                    while (it5.hasNext()) {
                                        arrayList4.add(((tu8) it5.next()).a);
                                    }
                                    List o02 = zs2.o0(zs2.s0(arrayList4));
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj8 : o02) {
                                        String str2 = (String) obj8;
                                        if (f0.length() == 0 || x16.d(str2, f0)) {
                                            arrayList5.add(obj8);
                                        }
                                    }
                                    int size = arrayList5.size();
                                    int i10 = 0;
                                    while (i10 < size) {
                                        Object obj9 = arrayList5.get(i10);
                                        i10++;
                                        obj9.getClass();
                                        String str3 = (String) obj9;
                                        Iterator it6 = list12.iterator();
                                        while (true) {
                                            if (!it6.hasNext()) {
                                                list4 = list10;
                                                it = it3;
                                                obj4 = null;
                                                break;
                                            }
                                            obj4 = it6.next();
                                            list4 = list10;
                                            tu8 tu8Var = (tu8) obj4;
                                            it = it3;
                                            if (x16.d(tu8Var.a, str3) && tu8Var.b == null) {
                                                break;
                                            }
                                            list10 = list4;
                                            it3 = it;
                                        }
                                        tu8 tu8Var2 = (tu8) obj4;
                                        if (tu8Var2 == null) {
                                            list10 = list4;
                                            it3 = it;
                                        } else {
                                            Iterator it7 = list12.iterator();
                                            while (true) {
                                                if (!it7.hasNext()) {
                                                    i4 = size;
                                                    obj5 = null;
                                                    break;
                                                }
                                                obj5 = it7.next();
                                                Iterator it8 = it7;
                                                tu8 tu8Var3 = (tu8) obj5;
                                                i4 = size;
                                                if (x16.d(tu8Var3.a, str3) && tu8Var3.b != null) {
                                                    break;
                                                }
                                                it7 = it8;
                                                size = i4;
                                            }
                                            tu8 tu8Var4 = (tu8) obj5;
                                            if (!arrayList3.isEmpty()) {
                                                int size2 = arrayList3.size();
                                                int i11 = 0;
                                                while (i11 < size2) {
                                                    Object obj10 = arrayList3.get(i11);
                                                    int i12 = i11 + 1;
                                                    int i13 = size2;
                                                    String c2 = ((fm8) obj10).c();
                                                    StringBuilder sb = new StringBuilder(i0);
                                                    i5 = i10;
                                                    sb.append(":");
                                                    sb.append(str3);
                                                    if (c2.equals(sb.toString())) {
                                                        break;
                                                    }
                                                    i11 = i12;
                                                    size2 = i13;
                                                    i10 = i5;
                                                }
                                            }
                                            i5 = i10;
                                            arrayList3.add(new fm8(uu8Var, str3, tu8Var2, tu8Var4));
                                            list10 = list4;
                                            it3 = it;
                                            size = i4;
                                            i10 = i5;
                                        }
                                    }
                                    c = ':';
                                    i7 = 10;
                                    list5 = null;
                                }
                            }
                            List list13 = list10;
                            this.j = arrayList3;
                            List<String> list14 = im8Var4.b;
                            ArrayList arrayList6 = new ArrayList();
                            for (String str4 : list14) {
                                Iterator it9 = list13.iterator();
                                while (true) {
                                    if (!it9.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    obj = it9.next();
                                    if (x16.d(((uu8) obj).c, str4)) {
                                        break;
                                    }
                                }
                                uu8 uu8Var2 = (uu8) obj;
                                if (uu8Var2 != null && (arrayList = uu8Var2.k) != null) {
                                    int size3 = arrayList.size();
                                    int i14 = 0;
                                    while (true) {
                                        if (i14 >= size3) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = arrayList.get(i14);
                                        i14++;
                                        if (((ru8) obj2).e == null) {
                                            break;
                                        }
                                    }
                                    ru8 ru8Var = (ru8) obj2;
                                    if (ru8Var != null || (ru8Var = (ru8) zs2.J(arrayList)) != null) {
                                        em8Var = new em8(uu8Var2, ru8Var);
                                        if (em8Var == null) {
                                            arrayList6.add(em8Var);
                                        }
                                    }
                                }
                                em8Var = null;
                                if (em8Var == null) {
                                }
                            }
                            this.k = arrayList6;
                            this.l = true;
                            this.m = false;
                            c();
                            return kxbVar;
                        }
                        list = list2;
                        im8Var3 = im8Var4;
                        if (i3 != 0) {
                        }
                        im8Var2 = im8Var3;
                        List list822 = list;
                        i2 = i3 + 1;
                        o0 = list822;
                        list5 = list7;
                        i9 = 1;
                        c = ':';
                        i7 = 10;
                        i8 = 2;
                        im8 im8Var5222 = this.g;
                        if (i2 >= i8) {
                        }
                    }
                    return kxbVar;
                }
                i3 = sm8Var.d;
                List list15 = sm8Var.b;
                im8 im8Var6 = sm8Var.a;
                ac5.d(obj6);
                im8Var4 = im8Var6;
                list2 = list15;
                list3 = (List) obj6;
                if (list3 == null) {
                }
            }
        }
        sm8Var = new sm8(this, mc3Var);
        Object obj62 = sm8Var.e;
        i = sm8Var.g;
        char c3 = ':';
        int i72 = 10;
        kxb kxbVar2 = kxb.a;
        int i82 = 2;
        List list52 = null;
        int i92 = 1;
        Object obj72 = af3.a;
        if (i != 0) {
        }
    }

    public final boolean k(Uri uri) {
        Object ce9Var;
        try {
            this.a.startActivity(new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
            ce9Var = kxb.a;
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        return !(ce9Var instanceof ce9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0271, code lost:
    
        if (r2 == r12) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0038 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x027b A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0288 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0058 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019f A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b2 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #0 {all -> 0x003d, blocks: (B:13:0x0038, B:14:0x01e6, B:17:0x0040, B:18:0x0274, B:19:0x0277, B:21:0x027b, B:22:0x0288, B:24:0x028c, B:25:0x0299, B:26:0x029e, B:28:0x0047, B:29:0x004c, B:30:0x024b, B:35:0x0053, B:36:0x01c4, B:39:0x01d4, B:42:0x01ea, B:44:0x01f5, B:45:0x01f9, B:47:0x01ff, B:51:0x0218, B:54:0x021e, B:56:0x0224, B:59:0x0231, B:61:0x0235, B:64:0x0260, B:66:0x0264, B:68:0x029f, B:69:0x02a4, B:73:0x02a5, B:74:0x0058, B:76:0x0061, B:78:0x0196, B:80:0x019f, B:83:0x01b2, B:88:0x006b, B:90:0x00f2, B:92:0x00fa, B:93:0x0107, B:95:0x0128, B:97:0x0137, B:98:0x0139, B:100:0x013f, B:102:0x0145, B:103:0x0148, B:104:0x014f, B:105:0x0150, B:107:0x0158, B:109:0x016c, B:110:0x016e, B:114:0x02ae, B:115:0x02b3, B:146:0x00e4), top: B:8:0x002e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, mc3 mc3Var) {
        tm8 tm8Var;
        int i;
        Object obj;
        gm8 gm8Var;
        Activity activity;
        Object obj2;
        Object obj3;
        gm8 gm8Var2;
        yy2 yy2Var;
        tr0 tr0Var;
        gm8 gm8Var3;
        int i2;
        Object obj4;
        mm8 mm8Var;
        try {
            if (mc3Var instanceof tm8) {
                tm8Var = (tm8) mc3Var;
                int i3 = tm8Var.g;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    tm8Var.g = i3 - Integer.MIN_VALUE;
                    tm8 tm8Var2 = tm8Var;
                    Object obj5 = tm8Var2.e;
                    i = tm8Var2.g;
                    kotlin.coroutines.Continuation<Object> lc3Var = null;
                    Object obj6 = af3.a;
                    switch (i) {
                        case 0:
                            ac5.d(obj5);
                            if (this.n) {
                                return new jm8("failed", "busy", "");
                            }
                            Iterator it = this.j.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj = it.next();
                                    if (((fm8) obj).c().equals(str)) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            gm8Var = (fm8) obj;
                            if (gm8Var == null) {
                                Iterator it2 = this.k.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj2 = it2.next();
                                        String str2 = ((em8) obj2).a.c;
                                        str2.getClass();
                                        if (str2.equals(str)) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                gm8Var = (em8) obj2;
                                if (gm8Var == null) {
                                    return new jm8("failed", "product_unavailable", "");
                                }
                            }
                            activity = (Activity) this.r.invoke();
                            if (activity == null) {
                                return new jm8("failed", "no_scene", "");
                            }
                            this.n = true;
                            c();
                            tm8Var2.a = gm8Var;
                            tm8Var2.b = activity;
                            tm8Var2.g = 1;
                            obj5 = f(tm8Var2);
                            if (obj5 == obj6) {
                                return obj6;
                            }
                            obj3 = obj5;
                            Activity activity2 = activity;
                            gm8Var2 = gm8Var;
                            if (((Boolean) obj3).booleanValue()) {
                                obj5 = new jm8("failed", "billing_unavailable", "");
                                this.n = false;
                                c();
                                return obj5;
                            }
                            t10 t10Var = new t10();
                            vs5 vs5Var = new vs5(1);
                            vs5Var.b = true;
                            t10Var.c = vs5Var;
                            tu5 tu5Var = new tu5(25);
                            uu8 a = gm8Var2.a();
                            tu5Var.b = a;
                            if (a.a() != null) {
                                a.a().getClass();
                                String str3 = a.a().d;
                                if (str3 != null) {
                                    tu5Var.c = str3;
                                }
                            }
                            String b = gm8Var2.b();
                            if (b != null) {
                                if (TextUtils.isEmpty(b)) {
                                    throw new IllegalArgumentException("offerToken can not be empty");
                                }
                                tu5Var.c = b;
                            }
                            if (((uu8) tu5Var.b) == null) {
                                throw new NullPointerException("ProductDetails is required for constructing ProductDetailsParams.");
                            }
                            t10Var.b = new ArrayList(at2.j(new sr0(tu5Var)));
                            String str4 = this.p;
                            if (str4 != null) {
                                t10Var.a = str4;
                            }
                            vp o = t10Var.o();
                            yy2 b2 = n.b();
                            this.s = b2;
                            as3 as3Var = j54.a;
                            mh5 mh5Var = z77.a.f;
                            s8 s8Var = new s8(this, activity2, o, lc3Var, 26);
                            tm8Var2.a = gm8Var2;
                            tm8Var2.b = null;
                            tm8Var2.c = b2;
                            tm8Var2.g = 2;
                            obj5 = qce.g(mh5Var, s8Var, tm8Var2);
                            if (obj5 == obj6) {
                                return obj6;
                            }
                            yy2Var = b2;
                            obj5.getClass();
                            tr0Var = (tr0) obj5;
                            if (tr0Var.a == 0) {
                                this.s = null;
                                tm8Var2.a = null;
                                tm8Var2.b = null;
                                tm8Var2.c = null;
                                tm8Var2.g = 3;
                                obj5 = h(gm8Var2, tr0Var, tm8Var2);
                                if (obj5 == obj6) {
                                }
                                this.n = false;
                                c();
                                return obj5;
                            }
                            tm8Var2.a = gm8Var2;
                            tm8Var2.b = null;
                            tm8Var2.c = null;
                            tm8Var2.g = 4;
                            obj5 = yy2Var.w(tm8Var2);
                            if (obj5 != obj6) {
                                gm8Var3 = gm8Var2;
                                vb8 vb8Var = (vb8) obj5;
                                tr0 tr0Var2 = (tr0) vb8Var.a;
                                List list = (List) vb8Var.b;
                                i2 = tr0Var2.a;
                                if (i2 == 0) {
                                    if (i2 == 1) {
                                        obj5 = new jm8("cancelled", "", "");
                                        this.n = false;
                                        c();
                                        return obj5;
                                    }
                                    tm8Var2.a = null;
                                    tm8Var2.b = null;
                                    tm8Var2.c = null;
                                    tm8Var2.g = 8;
                                    obj5 = h(gm8Var3, tr0Var2, tm8Var2);
                                    if (obj5 == obj6) {
                                    }
                                    obj5 = (jm8) obj5;
                                    this.n = false;
                                    c();
                                    return obj5;
                                }
                                if (list != null) {
                                    Iterator it3 = list.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            obj4 = it3.next();
                                            if (((n09) obj4).c().contains(gm8Var3.a().c)) {
                                            }
                                        } else {
                                            obj4 = null;
                                        }
                                    }
                                    n09 n09Var = (n09) obj4;
                                    if (n09Var != null) {
                                        if (n09Var.a() == 2) {
                                            jm8 jm8Var = new jm8("pending", "", "");
                                            this.n = false;
                                            c();
                                            return jm8Var;
                                        }
                                        if (gm8Var3 instanceof fm8) {
                                            String c = ((fm8) gm8Var3).c();
                                            tm8Var2.a = null;
                                            tm8Var2.b = null;
                                            tm8Var2.c = null;
                                            tm8Var2.g = 5;
                                            obj5 = r(n09Var, c, tm8Var2);
                                            if (obj5 == obj6) {
                                            }
                                            mm8Var = (mm8) obj5;
                                            tm8Var2.a = null;
                                            tm8Var2.b = null;
                                            tm8Var2.c = null;
                                            tm8Var2.d = mm8Var;
                                            tm8Var2.g = 6;
                                            if (o(tm8Var2) == obj6) {
                                            }
                                            if (!(mm8Var instanceof km8)) {
                                                obj5 = new jm8("purchased", "", ((km8) mm8Var).a);
                                            } else {
                                                if (!(mm8Var instanceof lm8)) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                obj5 = new jm8("unreported", ((lm8) mm8Var).a, "");
                                            }
                                            this.n = false;
                                            c();
                                            return obj5;
                                        }
                                        if (!(gm8Var3 instanceof em8)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        tm8Var2.a = null;
                                        tm8Var2.b = null;
                                        tm8Var2.c = null;
                                        tm8Var2.g = 7;
                                        obj5 = p(n09Var, tm8Var2);
                                        break;
                                    }
                                }
                                obj5 = new jm8("failed", "unknown", "");
                                this.n = false;
                                c();
                                return obj5;
                            }
                            return obj6;
                        case 1:
                            activity = tm8Var2.b;
                            gm8Var = tm8Var2.a;
                            ac5.d(obj5);
                            obj3 = obj5;
                            Activity activity22 = activity;
                            gm8Var2 = gm8Var;
                            if (((Boolean) obj3).booleanValue()) {
                            }
                            break;
                        case 2:
                            yy2Var = tm8Var2.c;
                            gm8 gm8Var4 = tm8Var2.a;
                            ac5.d(obj5);
                            gm8Var2 = gm8Var4;
                            obj5.getClass();
                            tr0Var = (tr0) obj5;
                            if (tr0Var.a == 0) {
                            }
                            return obj6;
                        case 3:
                            ac5.d(obj5);
                            this.n = false;
                            c();
                            return obj5;
                        case 4:
                            gm8Var3 = tm8Var2.a;
                            ac5.d(obj5);
                            vb8 vb8Var2 = (vb8) obj5;
                            tr0 tr0Var22 = (tr0) vb8Var2.a;
                            List list2 = (List) vb8Var2.b;
                            i2 = tr0Var22.a;
                            if (i2 == 0) {
                            }
                            break;
                        case 5:
                            ac5.d(obj5);
                            mm8Var = (mm8) obj5;
                            tm8Var2.a = null;
                            tm8Var2.b = null;
                            tm8Var2.c = null;
                            tm8Var2.d = mm8Var;
                            tm8Var2.g = 6;
                            if (o(tm8Var2) == obj6) {
                            }
                            if (!(mm8Var instanceof km8)) {
                            }
                            this.n = false;
                            c();
                            return obj5;
                        case 6:
                            mm8Var = tm8Var2.d;
                            ac5.d(obj5);
                            if (!(mm8Var instanceof km8)) {
                            }
                            this.n = false;
                            c();
                            return obj5;
                        case 7:
                            ac5.d(obj5);
                            mm8Var = (mm8) obj5;
                            if (!(mm8Var instanceof km8)) {
                            }
                            this.n = false;
                            c();
                            return obj5;
                        case 8:
                            ac5.d(obj5);
                            obj5 = (jm8) obj5;
                            this.n = false;
                            c();
                            return obj5;
                        default:
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                }
            }
            switch (i) {
            }
        } catch (Throwable th) {
            this.n = false;
            c();
            throw th;
        }
        tm8Var = new tm8(this, mc3Var);
        tm8 tm8Var22 = tm8Var;
        Object obj52 = tm8Var22.e;
        i = tm8Var22.g;
        kotlin.coroutines.Continuation<Object> lc3Var2 = null;
        Object obj62 = af3.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004f, code lost:
    
        if (r11 == r5) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(mc3 mc3Var, String str, List list) {
        um8 um8Var;
        Object obj;
        int i;
        if (mc3Var instanceof um8) {
            um8Var = (um8) mc3Var;
            int i2 = um8Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                um8Var.e = i2 - Integer.MIN_VALUE;
                obj = um8Var.c;
                i = um8Var.e;
                int i3 = 1;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    if (list.isEmpty()) {
                        return vj4.a;
                    }
                    um8Var.a = list;
                    um8Var.b = str;
                    um8Var.e = 1;
                    obj = f(um8Var);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ac5.d(obj);
                            return obj;
                        }
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = um8Var.b;
                    list = um8Var.a;
                    ac5.d(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                int i4 = 0;
                cv5 cv5Var = new cv5((char) (0 == true ? 1 : 0), 14);
                ArrayList arrayList = new ArrayList(at2.e(list, 10));
                for (String str2 : list) {
                    hd5 hd5Var = new hd5();
                    hd5Var.a = str2;
                    hd5Var.b = str;
                    if ("first_party".equals(str)) {
                        in3.n("Serialized doc id must be provided for first party products.");
                        return null;
                    }
                    if (hd5Var.a == null) {
                        in3.n("Product id must be provided.");
                        return null;
                    }
                    if (str == null) {
                        in3.n("Product type must be provided.");
                        return null;
                    }
                    arrayList.add(new p19(hd5Var));
                }
                if (arrayList.isEmpty()) {
                    in3.n("Product list cannot be empty.");
                    return null;
                }
                HashSet hashSet = new HashSet();
                int size = arrayList.size();
                while (i4 < size) {
                    Object obj3 = arrayList.get(i4);
                    i4++;
                    p19 p19Var = (p19) obj3;
                    if (!"play_pass_subs".equals(p19Var.b)) {
                        hashSet.add(p19Var.b);
                    }
                }
                if (hashSet.size() > 1) {
                    in3.n("All products should be of the same product type.");
                    return null;
                }
                bjd o = bjd.o(arrayList);
                cv5Var.b = o;
                if (o == null) {
                    in3.n("Product list must be set to a non empty list.");
                    return null;
                }
                z76 z76Var = new z76(cv5Var);
                um8Var.a = null;
                um8Var.b = null;
                um8Var.e = 2;
                oh1 oh1Var = new oh1(1, pia.c(um8Var));
                oh1Var.u();
                this.w.d(z76Var, new b27(oh1Var, i3));
                Object s = oh1Var.s();
                return s == obj2 ? obj2 : s;
            }
        }
        um8Var = new um8(this, mc3Var);
        obj = um8Var.c;
        i = um8Var.e;
        int i32 = 1;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0042, code lost:
    
        if (r14 == r5) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(String str, mc3 mc3Var) {
        vm8 vm8Var;
        Object obj;
        int i;
        if (mc3Var instanceof vm8) {
            vm8Var = (vm8) mc3Var;
            int i2 = vm8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vm8Var.d = i2 - Integer.MIN_VALUE;
                obj = vm8Var.b;
                i = vm8Var.d;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    vm8Var.a = str;
                    vm8Var.d = 1;
                    obj = f(vm8Var);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ac5.d(obj);
                            return obj;
                        }
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    str = vm8Var.a;
                    ac5.d(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                nf nfVar = new nf(6);
                nfVar.b = str;
                if (str == null) {
                    in3.n("Product type must be set");
                    return null;
                }
                wf wfVar = new wf(nfVar);
                vm8Var.a = null;
                vm8Var.d = 2;
                oh1 oh1Var = new oh1(1, pia.c(vm8Var));
                oh1Var.u();
                uf3 uf3Var = new uf3(oh1Var);
                qr0 qr0Var = this.w;
                qr0Var.getClass();
                if (qr0.g(new pg8(qr0Var, uf3Var, wfVar.b), 30000L, new q0e(11, qr0Var, uf3Var), qr0Var.h(), qr0Var.f()) == null) {
                    tr0 k = qr0Var.k();
                    qr0Var.t(25, 9, k);
                    rgd rgdVar = bjd.b;
                    uf3Var.b(k, eqd.e);
                }
                Object s = oh1Var.s();
                return s == obj2 ? obj2 : s;
            }
        }
        vm8Var = new vm8(this, mc3Var);
        obj = vm8Var.b;
        i = vm8Var.d;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(mc3 mc3Var) {
        wm8 wm8Var;
        int i;
        List list;
        if (mc3Var instanceof wm8) {
            wm8Var = (wm8) mc3Var;
            int i2 = wm8Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wm8Var.c = i2 - Integer.MIN_VALUE;
                Object obj = wm8Var.a;
                i = wm8Var.c;
                if (i != 0) {
                    ac5.d(obj);
                    wm8Var.c = 1;
                    obj = n("subs", wm8Var);
                    Object obj2 = af3.a;
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                list = (List) obj;
                kxb kxbVar = kxb.a;
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list) {
                        if (((n09) obj3).a() == 1) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        et2.v(arrayList2, ((n09) obj4).c());
                    }
                    Set t0 = zs2.t0(arrayList2);
                    if (!t0.equals(this.o)) {
                        this.o = t0;
                        c();
                        b();
                    }
                }
                return kxbVar;
            }
        }
        wm8Var = new wm8(this, mc3Var);
        Object obj5 = wm8Var.a;
        i = wm8Var.c;
        if (i != 0) {
        }
        list = (List) obj5;
        kxb kxbVar2 = kxb.a;
        if (list != null) {
        }
        return kxbVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
    
        if (d(r10, r0) == r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
    
        if (d(r10, r0) == r7) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        if (r11 == r7) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(n09 n09Var, mc3 mc3Var) {
        xm8 xm8Var;
        int i;
        r09 r09Var;
        if (mc3Var instanceof xm8) {
            xm8Var = (xm8) mc3Var;
            int i2 = xm8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xm8Var.d = i2 - Integer.MIN_VALUE;
                Object obj = xm8Var.b;
                i = xm8Var.d;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    String b = n09Var.b();
                    b.getClass();
                    String str = (String) zs2.J(n09Var.c());
                    if (str == null) {
                        str = "";
                    }
                    gea geaVar = new gea(b, str);
                    xm8Var.a = n09Var;
                    xm8Var.d = 1;
                    obj = this.d.invoke(geaVar, xm8Var);
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ac5.d(obj);
                            return new km8("");
                        }
                        if (i == 3) {
                            ac5.d(obj);
                            return new lm8("rejected");
                        }
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n09Var = xm8Var.a;
                    ac5.d(obj);
                }
                r09Var = (r09) obj;
                if (!(r09Var instanceof o09)) {
                    xm8Var.a = null;
                    xm8Var.d = 2;
                } else {
                    if (!(r09Var instanceof p09)) {
                        if (x16.d(r09Var, q09.a)) {
                            return new lm8("transport_failure");
                        }
                        d21.g();
                        return null;
                    }
                    xm8Var.a = null;
                    xm8Var.d = 3;
                }
                return obj2;
            }
        }
        xm8Var = new xm8(this, mc3Var);
        Object obj3 = xm8Var.b;
        i = xm8Var.d;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        r09Var = (r09) obj3;
        if (!(r09Var instanceof o09)) {
        }
        return obj22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x012a, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d8, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0069, code lost:
    
        if (r12 != r7) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x005d, code lost:
    
        if (s(r0) == r7) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c2 A[LOOP:3: B:62:0x00bc->B:64:0x00c2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(mc3 mc3Var) {
        ym8 ym8Var;
        int i;
        Iterator it;
        List list;
        Iterator it2;
        List list2;
        Iterator it3;
        if (mc3Var instanceof ym8) {
            ym8Var = (ym8) mc3Var;
            int i2 = ym8Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ym8Var.f = i2 - Integer.MIN_VALUE;
                Object obj = ym8Var.d;
                i = ym8Var.f;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    ym8Var.f = 1;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            ac5.d(obj);
                            List list3 = (List) obj;
                            if (list3 != null) {
                                it = list3.iterator();
                                list = list3;
                                while (it.hasNext()) {
                                }
                                List list4 = this.g.a;
                                ArrayList arrayList = new ArrayList(at2.e(list4, 10));
                                it2 = list4.iterator();
                                while (it2.hasNext()) {
                                }
                                list2 = arrayList;
                                it3 = list.iterator();
                                while (it3.hasNext()) {
                                }
                            }
                            return kxb.a;
                        }
                        if (i == 3) {
                            it = (Iterator) ym8Var.b;
                            list = ym8Var.a;
                            ac5.d(obj);
                            while (it.hasNext()) {
                                n09 n09Var = (n09) it.next();
                                if (n09Var.a() == 1 && !n09Var.c.optBoolean("acknowledged", true)) {
                                    String e = e(n09Var);
                                    ym8Var.a = list;
                                    ym8Var.b = it;
                                    ym8Var.c = null;
                                    ym8Var.f = 3;
                                    if (r(n09Var, e, ym8Var) == obj2) {
                                        break;
                                    }
                                }
                            }
                            List list42 = this.g.a;
                            ArrayList arrayList2 = new ArrayList(at2.e(list42, 10));
                            it2 = list42.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(d4b.i0((String) it2.next(), ':'));
                            }
                            list2 = arrayList2;
                            it3 = list.iterator();
                            while (it3.hasNext()) {
                            }
                            return kxb.a;
                        }
                        if (i != 4) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it3 = ym8Var.c;
                        list2 = (List) ym8Var.b;
                        ac5.d(obj);
                        while (it3.hasNext()) {
                            n09 n09Var2 = (n09) it3.next();
                            if (n09Var2.a() == 1) {
                                ArrayList c = n09Var2.c();
                                if (c.isEmpty()) {
                                    continue;
                                } else {
                                    int size = c.size();
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 < size) {
                                            Object obj3 = c.get(i3);
                                            i3++;
                                            if (list2.contains((String) obj3)) {
                                                String b = n09Var2.b();
                                                b.getClass();
                                                gea geaVar = new gea(b, e(n09Var2));
                                                ym8Var.a = null;
                                                ym8Var.b = list2;
                                                ym8Var.c = it3;
                                                ym8Var.f = 4;
                                                if (this.c.invoke(geaVar, ym8Var) == obj2) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return kxb.a;
                    }
                    ac5.d(obj);
                }
                ym8Var.f = 2;
                obj = n("subs", ym8Var);
            }
        }
        ym8Var = new ym8(this, mc3Var);
        Object obj4 = ym8Var.d;
        i = ym8Var.f;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        ym8Var.f = 2;
        obj4 = n("subs", ym8Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        if (a(r8, r0) == r6) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x005a, code lost:
    
        if (r10 == r6) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(n09 n09Var, String str, mc3 mc3Var) {
        zm8 zm8Var;
        int i;
        frb frbVar;
        frb frbVar2;
        p43 p43Var;
        if (mc3Var instanceof zm8) {
            zm8Var = (zm8) mc3Var;
            int i2 = zm8Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zm8Var.e = i2 - Integer.MIN_VALUE;
                Object obj = zm8Var.c;
                i = zm8Var.e;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    String b = n09Var.b();
                    b.getClass();
                    gea geaVar = new gea(b, str);
                    zm8Var.a = n09Var;
                    zm8Var.e = 1;
                    obj = this.c.invoke(geaVar, zm8Var);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                ac5.d(obj);
                                return new lm8("rejected");
                            }
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        frbVar2 = zm8Var.b;
                        ac5.d(obj);
                        p43Var = this.q;
                        if (p43Var != null) {
                            crb crbVar = (crb) frbVar2;
                            p43Var.invoke(crbVar.a, new Integer(crbVar.b));
                        }
                        return new km8(((crb) frbVar2).a);
                    }
                    n09Var = zm8Var.a;
                    ac5.d(obj);
                }
                frbVar = (frb) obj;
                if (!(frbVar instanceof crb)) {
                    zm8Var.a = null;
                    zm8Var.b = (crb) frbVar;
                    zm8Var.e = 2;
                    if (a(n09Var, zm8Var) != obj2) {
                        frbVar2 = frbVar;
                        p43Var = this.q;
                        if (p43Var != null) {
                        }
                        return new km8(((crb) frbVar2).a);
                    }
                } else {
                    if (!(frbVar instanceof drb)) {
                        if (x16.d(frbVar, erb.a)) {
                            return new lm8("transport_failure");
                        }
                        d21.g();
                        return null;
                    }
                    zm8Var.a = null;
                    zm8Var.b = null;
                    zm8Var.e = 3;
                }
                return obj2;
            }
        }
        zm8Var = new zm8(this, mc3Var);
        Object obj3 = zm8Var.c;
        i = zm8Var.e;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        frbVar = (frb) obj3;
        if (!(frbVar instanceof crb)) {
        }
        return obj22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0042, code lost:
    
        if (r7 == r4) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(mc3 mc3Var) {
        an8 an8Var;
        int i;
        List list;
        Iterator it;
        if (mc3Var instanceof an8) {
            an8Var = (an8) mc3Var;
            int i2 = an8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                an8Var.d = i2 - Integer.MIN_VALUE;
                Object obj = an8Var.b;
                i = an8Var.d;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    an8Var.d = 1;
                    obj = n("inapp", an8Var);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = an8Var.a;
                        ac5.d(obj);
                        while (it.hasNext()) {
                            n09 n09Var = (n09) it.next();
                            if (n09Var.a() == 1) {
                                an8Var.a = it;
                                an8Var.d = 2;
                                if (p(n09Var, an8Var) == obj2) {
                                    return obj2;
                                }
                            }
                        }
                        return kxb.a;
                    }
                    ac5.d(obj);
                }
                list = (List) obj;
                if (list != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                }
                return kxb.a;
            }
        }
        an8Var = new an8(this, mc3Var);
        Object obj3 = an8Var.b;
        i = an8Var.d;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        list = (List) obj3;
        if (list != null) {
        }
        return kxb.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x005e, code lost:
    
        if (r10 != r7) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0053, code lost:
    
        if (s(r0) == r7) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(mc3 mc3Var) {
        bn8 bn8Var;
        int i;
        Iterator it;
        if (mc3Var instanceof bn8) {
            bn8Var = (bn8) mc3Var;
            int i2 = bn8Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bn8Var.d = i2 - Integer.MIN_VALUE;
                Object obj = bn8Var.b;
                i = bn8Var.d;
                Object obj2 = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    if (!this.n) {
                        bn8Var.d = 1;
                    }
                    return kxb.a;
                }
                if (i != 1) {
                    if (i == 2) {
                        ac5.d(obj);
                        List list = (List) obj;
                        if (list != null) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                }
                            }
                            return obj2;
                        }
                        return kxb.a;
                    }
                    if (i != 3) {
                        if (i == 4) {
                            ac5.d(obj);
                            return obj;
                        }
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = bn8Var.a;
                    ac5.d(obj);
                    while (true) {
                        if (it.hasNext()) {
                            bn8Var.a = null;
                            bn8Var.d = 4;
                            Object o = o(bn8Var);
                            if (o == obj2) {
                                break;
                            }
                            return o;
                        }
                        n09 n09Var = (n09) it.next();
                        if (n09Var.a() == 1 && !n09Var.c.optBoolean("acknowledged", true)) {
                            String e = e(n09Var);
                            bn8Var.a = it;
                            bn8Var.d = 3;
                            if (r(n09Var, e, bn8Var) == obj2) {
                                break;
                            }
                        }
                    }
                    return obj2;
                }
                ac5.d(obj);
                bn8Var.d = 2;
                obj = n("subs", bn8Var);
            }
        }
        bn8Var = new bn8(this, mc3Var);
        Object obj3 = bn8Var.b;
        i = bn8Var.d;
        Object obj22 = af3.a;
        if (i != 0) {
        }
        bn8Var.d = 2;
        obj3 = n("subs", bn8Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (o(r0) != r5) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(mc3 mc3Var) {
        cn8 cn8Var;
        int i;
        try {
            if (mc3Var instanceof cn8) {
                cn8Var = (cn8) mc3Var;
                int i2 = cn8Var.c;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    cn8Var.c = i2 - Integer.MIN_VALUE;
                    Object obj = cn8Var.a;
                    i = cn8Var.c;
                    Object obj2 = af3.a;
                    if (i != 0) {
                        ac5.d(obj);
                        if (this.n) {
                            return Boolean.FALSE;
                        }
                        this.n = true;
                        c();
                        cn8Var.c = 1;
                        if (q(cn8Var) == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            if (i == 2) {
                                ac5.d(obj);
                                return Boolean.valueOf(i());
                            }
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                    }
                    cn8Var.c = 2;
                }
            }
            if (i != 0) {
            }
            cn8Var.c = 2;
        } finally {
            this.n = false;
            c();
        }
        cn8Var = new cn8(this, mc3Var);
        Object obj3 = cn8Var.a;
        i = cn8Var.c;
        Object obj22 = af3.a;
    }
}
