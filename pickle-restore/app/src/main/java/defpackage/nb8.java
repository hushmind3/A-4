package defpackage;

import androidx.compose.runtime.j;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes.dex */
public abstract class nb8 implements a2a {
    public final gk6 A;
    public final androidx.compose.runtime.MutableState<Object> B;
    public final androidx.compose.runtime.MutableState<Object> C;
    public final androidx.compose.runtime.MutableState<Object> D;
    public final androidx.compose.runtime.MutableState<Object> E;
    public final androidx.compose.runtime.MutableState<Object> F;
    public final androidx.compose.runtime.MutableState<Object> G;
    public boolean a;
    public fb8 b;
    public final androidx.compose.runtime.MutableState<Object> c;
    public final e71 d;
    public int e;
    public int f;
    public long g;
    public long h;
    public float i;
    public float j;
    public final es3 k;
    public final boolean l;
    public final androidx.compose.runtime.MutableState<Object> m;
    public jz3 n;
    public int o;
    public final fq7 p;
    public final dq7 q;
    public final dq7 r;
    public final xz3 s;
    public final xz3 t;
    public final jk6 u;
    public final xa8 v;
    public final cv5 w;
    public final rk0 x;
    public final androidx.compose.runtime.MutableState<Object> y;
    public final vi6 z;

    public nb8(int i, float f) {
        double d = f;
        if (-0.5d > d || d > 0.5d) {
            ju5.a("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        this.c = j.f(new b28(0L));
        this.d = new e71(i, f, this);
        this.e = i;
        this.g = Long.MAX_VALUE;
        final int i2 = 0;
        this.k = new es3(new Function1(this) { // from class: jb8
            public final /* synthetic */ nb8 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                fb8 fb8Var;
                int i3 = i2;
                kxb kxbVar = kxb.a;
                fb8 fb8Var2 = null;
                nb8 nb8Var = this.b;
                switch (i3) {
                    case 0:
                        Float r15 = (Float) obj;
                        float floatValue = r15.floatValue();
                        long b = a2f.b(nb8Var);
                        float f2 = nb8Var.i + floatValue;
                        long j = ic7.j(f2);
                        nb8Var.i = f2 - j;
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j2 = b + j;
                            long d2 = h6f.d(j2, nb8Var.h, nb8Var.g);
                            boolean r0 = j2 != d2;
                            long j3 = d2 - b;
                            float f3 = j3;
                            nb8Var.j = f3;
                            if (Math.abs(j3) != 0) {
                                ((jra) nb8Var.F).setValue(Boolean.valueOf(f3 > 0.0f));
                                ((jra) nb8Var.G).setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i4 = (int) j3;
                            int i5 = -i4;
                            fb8 d3 = ((fb8) ((jra) nb8Var.m).getValue()).d(i5);
                            if (d3 != null && (fb8Var = nb8Var.b) != null) {
                                fb8 d4 = fb8Var.d(i5);
                                if (d4 != null) {
                                    nb8Var.b = d4;
                                }
                                if (fb8Var2 == null) {
                                    nb8Var.h(fb8Var2, nb8Var.a, true);
                                    nb8Var.B.setValue(kxbVar);
                                } else {
                                    e71 e71Var = nb8Var.d;
                                    nb8 nb8Var2 = (nb8) e71Var.c;
                                    cra craVar = (cra) e71Var.e;
                                    craVar.m(craVar.k() + (nb8Var2.o() != 0 ? i4 / nb8Var2.o() : 0.0f));
                                    yg6 yg6Var = (yg6) ((jra) nb8Var.y).getValue();
                                    if (yg6Var != null) {
                                        yg6Var.l();
                                    }
                                }
                                if (r0 != false) {
                                    r15 = Long.valueOf(j3);
                                }
                                floatValue = r15.floatValue();
                            }
                            fb8Var2 = d3;
                            if (fb8Var2 == null) {
                            }
                            if (r0 != false) {
                            }
                            floatValue = r15.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        hk6 hk6Var = (hk6) obj;
                        rqa d5 = mce.d();
                        Function1 e = d5 != null ? d5.e() : null;
                        rqa f4 = mce.f(d5);
                        try {
                            hk6Var.a(nb8Var.e);
                            return kxbVar;
                        } finally {
                            mce.h(d5, f4, e);
                        }
                }
            }
        });
        final int i3 = 1;
        this.l = true;
        this.m = j.e(pb8.b, m7f.X);
        this.n = pb8.a;
        this.p = new fq7();
        this.q = j.c(-1);
        this.r = j.c(i);
        gr2 gr2Var = gr2.E1;
        kl1 kl1Var = new kl1(this, 3);
        tz9 tz9Var = lra.a;
        this.s = new xz3(kl1Var, gr2Var);
        this.t = new xz3(new kl1(this, 4), gr2Var);
        jk6 jk6Var = new jk6(new Function1(this) { // from class: jb8
            public final /* synthetic */ nb8 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
            /* JADX WARN: Type inference failed for: r0v4 */
            /* JADX WARN: Type inference failed for: r0v5 */
            /* JADX WARN: Type inference failed for: r0v7 */
            /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Float] */
            /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number] */
            /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Long] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj) {
                fb8 fb8Var;
                int i32 = i3;
                kxb kxbVar = kxb.a;
                fb8 fb8Var2 = null;
                nb8 nb8Var = this.b;
                switch (i32) {
                    case 0:
                        Float r15 = (Float) obj;
                        float floatValue = r15.floatValue();
                        long b = a2f.b(nb8Var);
                        float f2 = nb8Var.i + floatValue;
                        long j = ic7.j(f2);
                        nb8Var.i = f2 - j;
                        if (Math.abs(floatValue) >= 1.0E-4f) {
                            long j2 = b + j;
                            long d2 = h6f.d(j2, nb8Var.h, nb8Var.g);
                            boolean r0 = j2 != d2;
                            long j3 = d2 - b;
                            float f3 = j3;
                            nb8Var.j = f3;
                            if (Math.abs(j3) != 0) {
                                ((jra) nb8Var.F).setValue(Boolean.valueOf(f3 > 0.0f));
                                ((jra) nb8Var.G).setValue(Boolean.valueOf(f3 < 0.0f));
                            }
                            int i4 = (int) j3;
                            int i5 = -i4;
                            fb8 d3 = ((fb8) ((jra) nb8Var.m).getValue()).d(i5);
                            if (d3 != null && (fb8Var = nb8Var.b) != null) {
                                fb8 d4 = fb8Var.d(i5);
                                if (d4 != null) {
                                    nb8Var.b = d4;
                                }
                                if (fb8Var2 == null) {
                                    nb8Var.h(fb8Var2, nb8Var.a, true);
                                    nb8Var.B.setValue(kxbVar);
                                } else {
                                    e71 e71Var = nb8Var.d;
                                    nb8 nb8Var2 = (nb8) e71Var.c;
                                    cra craVar = (cra) e71Var.e;
                                    craVar.m(craVar.k() + (nb8Var2.o() != 0 ? i4 / nb8Var2.o() : 0.0f));
                                    yg6 yg6Var = (yg6) ((jra) nb8Var.y).getValue();
                                    if (yg6Var != null) {
                                        yg6Var.l();
                                    }
                                }
                                if (r0 != false) {
                                    r15 = Long.valueOf(j3);
                                }
                                floatValue = r15.floatValue();
                            }
                            fb8Var2 = d3;
                            if (fb8Var2 == null) {
                            }
                            if (r0 != false) {
                            }
                            floatValue = r15.floatValue();
                        }
                        return Float.valueOf(floatValue);
                    default:
                        hk6 hk6Var = (hk6) obj;
                        rqa d5 = mce.d();
                        Function1 e = d5 != null ? d5.e() : null;
                        rqa f4 = mce.f(d5);
                        try {
                            hk6Var.a(nb8Var.e);
                            return kxbVar;
                        } finally {
                            mce.h(d5, f4, e);
                        }
                }
            }
        });
        this.u = jk6Var;
        this.v = new xa8(new z76(this, 6), jk6Var, new kl1(this, 5));
        this.w = new cv5(4, (byte) 0);
        this.x = new rk0();
        this.y = j.f(null);
        this.z = new vi6(this, 2);
        ha3.b(0, 0, 0, 0, 15);
        this.A = new gk6();
        this.B = tn1.a();
        this.C = tn1.a();
        Boolean bool = Boolean.FALSE;
        this.D = j.f(bool);
        this.E = j.f(bool);
        this.F = j.f(bool);
        this.G = j.f(bool);
    }

    public static void r(nb8 nb8Var, int i) {
        if (nb8Var.k.a()) {
            qce.f(((fb8) ((jra) nb8Var.m).getValue()).s, null, null, new bb8(nb8Var, null, 2), 3);
        }
        nb8Var.u(0.0f, i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r9.c(r7, r8, r0) != r5) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r6.i(r0) == r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object s(nb8 nb8Var, sr7 sr7Var, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, mc3 mc3Var) {
        mb8 mb8Var;
        int i;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var2;
        if (mc3Var instanceof mb8) {
            mb8Var = (mb8) mc3Var;
            int i2 = mb8Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mb8Var.f = i2 - Integer.MIN_VALUE;
                Object obj = mb8Var.d;
                i = mb8Var.f;
                af3 af3Var = af3.a;
                if (i != 0) {
                    ac5.d(obj);
                    mb8Var.a = nb8Var;
                    mb8Var.b = sr7Var;
                    mb8Var.c = (h9b) q75Var;
                    mb8Var.f = 1;
                    q75Var2 = q75Var;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        nb8Var = mb8Var.a;
                        ac5.d(obj);
                        ((era) nb8Var.q).m(-1);
                        return kxb.a;
                    }
                    kotlin.jvm.functions.Function2<Object, Object, Object> q75Var3 = (kotlin.jvm.functions.Function2<Object, Object, Object>) mb8Var.c;
                    sr7Var = mb8Var.b;
                    nb8Var = mb8Var.a;
                    ac5.d(obj);
                    q75Var2 = q75Var3;
                }
                if (!nb8Var.k.a()) {
                    ((era) nb8Var.r).m(nb8Var.d.c());
                }
                es3 es3Var = nb8Var.k;
                mb8Var.a = nb8Var;
                mb8Var.b = null;
                mb8Var.c = null;
                mb8Var.f = 2;
            }
        }
        mb8Var = new mb8(nb8Var, mc3Var);
        Object obj2 = mb8Var.d;
        i = mb8Var.f;
        af3 af3Var2 = af3.a;
        if (i != 0) {
        }
        if (!nb8Var.k.a()) {
        }
        es3 es3Var2 = nb8Var.k;
        mb8Var.a = nb8Var;
        mb8Var.b = null;
        mb8Var.c = null;
        mb8Var.f = 2;
    }

    public static Object t(nb8 nb8Var, int i, h9b h9bVar) {
        nb8Var.getClass();
        Object c = nb8Var.c(sr7.a, new b11(nb8Var, i, null, 11), h9bVar);
        return c == af3.a ? c : kxb.a;
    }

    @Override // defpackage.a2a
    public final boolean a() {
        return this.k.a();
    }

    @Override // defpackage.a2a
    public final boolean b() {
        return ((Boolean) ((jra) this.E).getValue()).booleanValue();
    }

    @Override // defpackage.a2a
    public final Object c(sr7 sr7Var, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, mc3 mc3Var) {
        return s(this, sr7Var, q75Var, mc3Var);
    }

    @Override // defpackage.a2a
    public final boolean d() {
        return ((Boolean) ((jra) this.D).getValue()).booleanValue();
    }

    @Override // defpackage.a2a
    public final float e(float f) {
        return this.k.e(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0089 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i, gya gyaVar, mc3 mc3Var) {
        kb8 kb8Var;
        int i2;
        int i3;
        float f;
        gya gyaVar2;
        if (mc3Var instanceof kb8) {
            kb8Var = (kb8) mc3Var;
            int i4 = kb8Var.e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kb8Var.e = i4 - Integer.MIN_VALUE;
                kb8 kb8Var2 = kb8Var;
                Object obj = kb8Var2.c;
                i2 = kb8Var2.e;
                kxb kxbVar = kxb.a;
                Object obj2 = af3.a;
                if (i2 != 0) {
                    ac5.d(obj);
                    if ((i != this.d.c() || k() != 0.0f) && m() != 0) {
                        kb8Var2.b = gyaVar;
                        kb8Var2.a = i;
                        kb8Var2.e = 1;
                        if (i(kb8Var2) != obj2) {
                            i3 = i;
                            f = 0.0f;
                            gyaVar2 = gyaVar;
                        }
                    }
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        ac5.d(obj);
                        return kxbVar;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = kb8Var2.a;
                gya gyaVar3 = kb8Var2.b;
                ac5.d(obj);
                f = 0.0f;
                gyaVar2 = gyaVar3;
                kotlin.jvm.functions.Function2<Object, Object, Object> lb8Var = new lb8(this, j(i3), o() * f, gyaVar2, null);
                kb8Var2.b = null;
                kb8Var2.e = 2;
                return c(sr7.a, lb8Var, kb8Var2) != obj2 ? obj2 : kxbVar;
            }
        }
        kb8Var = new kb8(this, mc3Var);
        kb8 kb8Var22 = kb8Var;
        Object obj3 = kb8Var22.c;
        i2 = kb8Var22.e;
        kxb kxbVar2 = kxb.a;
        Object obj22 = af3.a;
        if (i2 != 0) {
        }
        kotlin.jvm.functions.Function2<Object, Object, Object> lb8Var2 = new lb8(this, j(i3), o() * f, gyaVar2, null);
        kb8Var22.b = null;
        kb8Var22.e = 2;
        if (c(sr7.a, lb8Var2, kb8Var22) != obj22) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0344, code lost:
    
        if (q() == false) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b5  */
    /* JADX WARN: Type inference failed for: r5v23, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(fb8 fb8Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        n51 n51Var;
        List list;
        int r5;
        long c;
        long j;
        List list2 = fb8Var.a;
        int i = fb8Var.l;
        id7 id7Var = fb8Var.i;
        id7 id7Var2 = fb8Var.j;
        float f = fb8Var.k;
        this.u.e = list2.size();
        int i2 = fb8Var.b;
        this.o = fb8Var.c + i2;
        if (!z && this.a) {
            this.b = fb8Var;
            return;
        }
        boolean z9 = true;
        if (z) {
            this.a = true;
        }
        xa8 xa8Var = this.v;
        boolean z10 = this.l;
        e71 e71Var = this.d;
        if (z2) {
            ((cra) e71Var.e).m(f);
        } else {
            e71Var.getClass();
            e71Var.f = id7Var2 != null ? id7Var2.d : null;
            if (e71Var.b || !list2.isEmpty()) {
                e71Var.b = true;
                int i3 = id7Var2 != null ? id7Var2.a : 0;
                ((era) ((dq7) e71Var.d)).m(i3);
                ((dk6) e71Var.g).c(i3);
                ((cra) e71Var.e).m(f);
            }
            if (z10) {
                boolean z11 = z10;
                aq5 aq5Var = xa8Var.o;
                bq7 bq7Var = xa8Var.e;
                aq5Var.b = fb8Var;
                aq5Var.c = xa8Var.n;
                z76 z76Var = xa8Var.a;
                int i4 = xa8Var.g;
                int i5 = -1;
                float f2 = 0.0f;
                if (i4 != -1 && i4 != aq5Var.w()) {
                    xa8Var.l = true;
                    if (aq5Var.p()) {
                        int i6 = xa8Var.h;
                        if (i6 < 0) {
                            i6 = 0;
                        }
                        xa8Var.h = i6;
                        int w = aq5Var.r().a.isEmpty() ? -1 : aq5Var.w() - 1;
                        if (w != -1) {
                            int i7 = xa8Var.i;
                            if (i7 <= w) {
                                w = i7;
                            }
                            xa8Var.i = w;
                        }
                        if (xa8Var.f <= 0.0f) {
                            xa8Var.f(aq5Var.q(), xa8Var.m - 1);
                        } else {
                            xa8Var.f(0, aq5Var.o());
                        }
                    }
                }
                xa8Var.m = aq5Var.w();
                if (aq5Var.p()) {
                    int size = aq5Var.r().r.size() + aq5Var.r().a.size() + aq5Var.r().q.size();
                    int i8 = 0;
                    while (i8 < size) {
                        int size2 = aq5Var.r().q.size();
                        float f3 = f2;
                        int size3 = aq5Var.r().a.size();
                        int i9 = i8 < size2 ? ((id7) aq5Var.r().q.get(i8)).a : (i8 < size2 || i8 >= size2 + size3) ? i8 >= size2 + size3 ? ((id7) aq5Var.r().r.get((i8 - size2) - size3)).a : i5 : ((id7) aq5Var.r().a.get(i8 - size2)).a;
                        int size4 = aq5Var.r().q.size();
                        int size5 = aq5Var.r().a.size();
                        Object obj = i8 < size4 ? ((id7) aq5Var.r().q.get(i8)).d : (i8 < size4 || i8 >= size4 + size5) ? i8 >= size4 + size5 ? ((id7) aq5Var.r().r.get((i8 - size4) - size5)).d : n51.c : ((id7) aq5Var.r().a.get(i8 - size4)).d;
                        int i10 = aq5Var.r().b;
                        if (i9 != -1) {
                            if (bq7Var.a(i9)) {
                                Object b = bq7Var.b(i9);
                                b.getClass();
                                int i11 = ((n51) b).b;
                                Object b2 = bq7Var.b(i9);
                                b2.getClass();
                                z7 = z11;
                                Object obj2 = ((n51) b2).a;
                                if (i11 != i10 || !x16.d(obj2, obj)) {
                                    z8 = true;
                                    xa8Var.l = true;
                                    n51Var = (n51) bq7Var.b(i9);
                                    if (n51Var == null) {
                                        n51Var.b = i10;
                                        n51Var.a = obj;
                                    } else {
                                        n51Var = new n51();
                                        n51Var.a = obj;
                                        n51Var.b = i10;
                                    }
                                    bq7Var.i(i9, n51Var);
                                    xa8Var.h = Math.min(xa8Var.h, i9);
                                    xa8Var.i = Math.max(xa8Var.i, i9);
                                    list = (List) xa8Var.b.g(i9);
                                    if (list == null) {
                                        int size6 = list.size();
                                        for (int i12 = 0; i12 < size6; i12++) {
                                            ((ik6) list.get(i12)).cancel();
                                        }
                                    }
                                }
                            } else {
                                z7 = z11;
                            }
                            z8 = true;
                            n51Var = (n51) bq7Var.b(i9);
                            if (n51Var == null) {
                            }
                            bq7Var.i(i9, n51Var);
                            xa8Var.h = Math.min(xa8Var.h, i9);
                            xa8Var.i = Math.max(xa8Var.i, i9);
                            list = (List) xa8Var.b.g(i9);
                            if (list == null) {
                            }
                        } else {
                            z7 = z11;
                            z8 = true;
                        }
                        i8++;
                        f2 = f3;
                        z9 = z8;
                        z11 = z7;
                        i5 = -1;
                    }
                    z3 = z11;
                    z4 = z9;
                    float f4 = f2;
                    if (xa8Var.l) {
                        boolean z12 = xa8Var.f <= f4 ? z4 : false;
                        if (aq5Var.p()) {
                            u3d.a(aq5Var.r());
                            z6 = false;
                            xa8Var.d(aq5Var, aq5Var.o(), aq5Var.q(), aq5Var.r().t != null ? ((nb8) z76Var.b).o : 0, aq5Var.s(), aq5Var.t(), 0.0f, z12);
                        } else {
                            z6 = false;
                        }
                        xa8Var.l = z6;
                        z5 = z6;
                    } else {
                        z5 = false;
                    }
                } else {
                    z3 = z11;
                    z4 = true;
                    z5 = false;
                    xa8Var.g();
                }
                xa8Var.g = aq5Var.w();
                r5 = z5;
                ((jra) this.m).setValue(fb8Var);
                ((jra) this.D).setValue(Boolean.valueOf(fb8Var.m));
                ((jra) this.E).setValue(Boolean.valueOf(((id7Var == null ? id7Var.a : r5) == 0 || i != 0) ? z4 : r5));
                if (id7Var != null) {
                    this.e = id7Var.a;
                }
                this.f = i;
                rqa d = mce.d();
                Function1 e = d != null ? d.e() : null;
                rqa f5 = mce.f(d);
                if (z3) {
                    try {
                        if (fb8Var.h < m() && Math.abs(this.j) > 0.5f) {
                            float f6 = this.j;
                            if (l().e == n78.a) {
                                if (Math.signum(f6) == Math.signum(-Float.intBitsToFloat((int) (p() & 4294967295L)))) {
                                    xa8Var.e(this.j, fb8Var);
                                }
                            } else if (Math.signum(f6) == Math.signum(-Float.intBitsToFloat((int) (p() >> 32)))) {
                                xa8Var.e(this.j, fb8Var);
                            }
                        }
                    } finally {
                        mce.h(d, f5, e);
                    }
                }
                this.g = pb8.a(fb8Var, m());
                m();
                int e2 = (int) (fb8Var.e != n78.b ? fb8Var.e() >> 32 : fb8Var.e() & 4294967295L);
                c = h6f.c(fb8Var.n.u(e2, i2, -fb8Var.f, fb8Var.d), r5, e2);
                j = this.g;
                if (c > j) {
                    c = j;
                }
                this.h = c;
            }
        }
        z4 = true;
        z3 = z10;
        r5 = 0;
        ((jra) this.m).setValue(fb8Var);
        ((jra) this.D).setValue(Boolean.valueOf(fb8Var.m));
        ((jra) this.E).setValue(Boolean.valueOf(((id7Var == null ? id7Var.a : r5) == 0 || i != 0) ? z4 : r5));
        if (id7Var != null) {
        }
        this.f = i;
        rqa d2 = mce.d();
        Function1 e3 = d2 != null ? d2.e() : null;
        rqa f52 = mce.f(d2);
        if (z3) {
        }
        this.g = pb8.a(fb8Var, m());
        m();
        int e22 = (int) (fb8Var.e != n78.b ? fb8Var.e() >> 32 : fb8Var.e() & 4294967295L);
        c = h6f.c(fb8Var.n.u(e22, i2, -fb8Var.f, fb8Var.d), r5, e22);
        j = this.g;
        if (c > j) {
        }
        this.h = c;
    }

    public final Object i(mc3 mc3Var) {
        Object i;
        return (((jra) this.m).getValue() == pb8.b && (i = this.x.i(mc3Var)) == af3.a) ? i : kxb.a;
    }

    public final int j(int i) {
        if (m() > 0) {
            return h6f.c(i, 0, m() - 1);
        }
        return 0;
    }

    public final float k() {
        return ((cra) this.d.e).k();
    }

    public final fb8 l() {
        return (fb8) ((jra) this.m).getValue();
    }

    public abstract int m();

    public final int n() {
        return ((fb8) ((jra) this.m).getValue()).b;
    }

    public final int o() {
        return ((fb8) ((jra) this.m).getValue()).c + n();
    }

    public final long p() {
        return ((b28) ((jra) this.c).getValue()).a;
    }

    public final boolean q() {
        return ((int) Float.intBitsToFloat((int) (p() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (p() & 4294967295L))) == 0;
    }

    public final void u(float f, int i, boolean z) {
        e71 e71Var = this.d;
        int c = e71Var.c();
        cra craVar = (cra) e71Var.e;
        if (c != i || craVar.k() != f) {
            this.v.g();
        }
        ((era) ((dq7) e71Var.d)).m(i);
        ((dk6) e71Var.g).c(i);
        craVar.m(f);
        e71Var.f = null;
        if (!z) {
            this.C.setValue(kxb.a);
            return;
        }
        yg6 yg6Var = (yg6) ((jra) this.y).getValue();
        if (yg6Var != null) {
            yg6Var.l();
        }
    }
}
