package defpackage;

import android.os.Trace;
import androidx.compose.runtime.j;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class el6 implements a2a {
    public static final ss9 x = fle.f(new l83(15), new ui6(4));
    public final xq3 a;
    public boolean b;
    public zk6 c;
    public boolean d;
    public final ri6 e;
    public final androidx.compose.runtime.MutableState<Object> f;
    public final fq7 g;
    public float h;
    public final es3 i;
    public final boolean j;
    public yg6 k;
    public final vi6 l;
    public final rk0 m;
    public final vj6 n;
    public final cv5 o;
    public final jk6 p;
    public final z76 q;
    public final gk6 r;
    public final androidx.compose.runtime.MutableState<Object> s;
    public final androidx.compose.runtime.MutableState<Object> t;
    public final androidx.compose.runtime.MutableState<Object> u;
    public final androidx.compose.runtime.MutableState<Object> v;
    public final q45 w;

    public el6(int i, int i2) {
        xq3 xq3Var = new xq3();
        xq3Var.a = -1;
        xq3Var.c = -1;
        this.a = xq3Var;
        this.e = new ri6(i, i2, 1);
        this.f = j.e(gl6.a, m7f.X);
        this.g = new fq7();
        this.i = new es3(new cg4(this, 19));
        this.j = true;
        this.l = new vi6(this, 1);
        this.m = new rk0();
        this.n = new vj6();
        this.o = new cv5(4, (byte) 0);
        this.p = new jk6(new cg2(this, i));
        this.q = new z76(this, 1);
        this.r = new gk6();
        this.s = tn1.a();
        Boolean bool = Boolean.FALSE;
        this.t = j.f(bool);
        this.u = j.f(bool);
        this.v = tn1.a();
        this.w = new q45(17);
    }

    public static Object j(el6 el6Var, int i, h9b h9bVar) {
        el6Var.getClass();
        Object objC = el6Var.c(sr7.a, new cl6(el6Var, i, null), h9bVar);
        return objC == af3.a ? objC : kxb.a;
    }

    @Override // defpackage.a2a
    public final boolean a() {
        return this.i.a();
    }

    @Override // defpackage.a2a
    public final boolean b() {
        return ((Boolean) ((jra) this.u).getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
    
        if (r6.i.c(r7, r8, r0) == r5) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.a2a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.sr7 r7, defpackage.q75 r8, defpackage.mc3 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.dl6
            if (r0 == 0) goto L13
            r0 = r9
            dl6 r0 = (defpackage.dl6) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            dl6 r0 = new dl6
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.c
            int r1 = r0.e
            r2 = 0
            r3 = 2
            r4 = 1
            af3 r5 = defpackage.af3.a
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.ac5.d(r9)
            goto L6c
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.in3.j(r6)
            return r2
        L31:
            h9b r7 = r0.b
            r8 = r7
            kotlin.jvm.functions.Function2<Object, Object, Object> r8 = (defpackage.q75) r8
            sr7 r7 = r0.a
            defpackage.ac5.d(r9)
            goto L5d
        L3c:
            defpackage.ac5.d(r9)
            androidx.compose.runtime.MutableState<Object> r9 = r6.f
            jra r9 = (defpackage.jra) r9
            java.lang.Object r9 = r9.getValue()
            zk6 r1 = defpackage.gl6.a
            if (r9 != r1) goto L5d
            r0.a = r7
            r9 = r8
            h9b r9 = (defpackage.h9b) r9
            r0.b = r9
            r0.e = r4
            rk0 r9 = r6.m
            java.lang.Object r9 = r9.i(r0)
            if (r9 != r5) goto L5d
            goto L6b
        L5d:
            r0.a = r2
            r0.b = r2
            r0.e = r3
            es3 r6 = r6.i
            java.lang.Object r6 = r6.c(r7, r8, r0)
            if (r6 != r5) goto L6c
        L6b:
            return r5
        L6c:
            kxb r6 = defpackage.kxb.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el6.c(sr7, q75, mc3):java.lang.Object");
    }

    @Override // defpackage.a2a
    public final boolean d() {
        return ((Boolean) ((jra) this.t).getValue()).booleanValue();
    }

    @Override // defpackage.a2a
    public final float e(float f) {
        return this.i.e(f);
    }

    public final void f(zk6 zk6Var, boolean z, boolean z2) {
        List list = zk6Var.k;
        int i = zk6Var.n;
        int i2 = zk6Var.b;
        al6 al6Var = zk6Var.a;
        this.p.e = list.size();
        q45 q45Var = this.w;
        ri6 ri6Var = this.e;
        if (!z && this.b) {
            this.c = zk6Var;
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            try {
                if (!(((Number) ((jra) ((cu) q45Var.c).b).getValue()).floatValue() == 0.0f) && al6Var != null && al6Var.a == ri6Var.a() && i2 == ri6Var.b()) {
                    q45Var.J();
                }
                return;
            } finally {
                mce.h(rqaVarD, rqaVarF, function1E);
            }
        }
        if (z) {
            this.b = true;
        }
        ((jra) this.u).setValue(Boolean.valueOf(((al6Var != null ? al6Var.a : 0) == 0 && i2 == 0) ? false : true));
        ((jra) this.t).setValue(Boolean.valueOf(zk6Var.c));
        this.h -= zk6Var.d;
        ((jra) this.f).setValue(zk6Var);
        if (z2) {
            ri6Var.getClass();
            if (i2 < 0.0f) {
                ju5.c("scrollOffset should be non-negative");
            }
            ((era) ri6Var.c).m(i2);
        } else {
            al6 al6Var2 = (al6) zs2.J(list);
            al6 al6Var3 = (al6) zs2.R(list);
            Trace.setCounter("firstVisibleItem:index", al6Var2 != null ? al6Var2.a : -1L);
            Trace.setCounter("lastVisibleItem:index", al6Var3 != null ? al6Var3.a : -1L);
            ri6Var.getClass();
            ri6Var.e = al6Var != null ? al6Var.l : null;
            if (ri6Var.d || i > 0) {
                ri6Var.d = true;
                if (i2 < r6) {
                    ju5.c("scrollOffset should be non-negative");
                }
                ri6Var.c(al6Var != null ? al6Var.a : 0, i2);
            }
            if (this.j) {
                xq3 xq3Var = this.a;
                int i3 = xq3Var.a;
                boolean z3 = xq3Var.b;
                if (i3 != -1 && !list.isEmpty() && i3 != xq3.a(zk6Var, z3)) {
                    xq3Var.a = -1;
                    ik6 ik6Var = (ik6) xq3Var.e;
                    if (ik6Var != null) {
                        ik6Var.cancel();
                    }
                    xq3Var.e = null;
                }
                int i4 = xq3Var.c;
                if (i4 != -1 && xq3Var.d != r6 && i4 != i && !list.isEmpty()) {
                    int iA = xq3.a(zk6Var, xq3Var.d < 0);
                    if (iA >= 0 && iA < i) {
                        xq3Var.a = iA;
                        xq3Var.e = z76.w(this.q, iA);
                    }
                }
                xq3Var.c = i;
            }
        }
        if (z) {
            q45Var.K(zk6Var.f, zk6Var.i, zk6Var.h);
        }
    }

    public final zk6 g() {
        return (zk6) ((jra) this.f).getValue();
    }

    public final void h(float f, zk6 zk6Var) {
        ik6 ik6Var;
        ik6 ik6Var2;
        if (this.j) {
            boolean zIsEmpty = zk6Var.k.isEmpty();
            xq3 xq3Var = this.a;
            if (!zIsEmpty) {
                boolean z = f < 0.0f;
                int iA = xq3.a(zk6Var, z);
                if (iA >= 0 && iA < zk6Var.n) {
                    if (iA != xq3Var.a) {
                        if (xq3Var.b != z) {
                            xq3Var.a = -1;
                            ik6 ik6Var3 = (ik6) xq3Var.e;
                            if (ik6Var3 != null) {
                                ik6Var3.cancel();
                            }
                            xq3Var.e = null;
                        }
                        xq3Var.b = z;
                        xq3Var.a = iA;
                        xq3Var.e = z76.w(this.q, iA);
                    }
                    List list = zk6Var.k;
                    if (z) {
                        al6 al6Var = (al6) zs2.Q(list);
                        if (((al6Var.p + al6Var.q) + zk6Var.r) - zk6Var.m < (-f) && (ik6Var2 = (ik6) xq3Var.e) != null) {
                            ik6Var2.a();
                        }
                    } else if (zk6Var.l - ((al6) zs2.H(list)).p < f && (ik6Var = (ik6) xq3Var.e) != null) {
                        ik6Var.a();
                    }
                }
            }
            xq3Var.d = f;
        }
    }

    public final void i(int i, int i2) {
        if (this.i.a()) {
            qce.f(((zk6) ((jra) this.f).getValue()).h, null, null, new cl6(this, null), 3);
        }
        k(i, i2, false);
    }

    public final void k(int i, int i2, boolean z) {
        ri6 ri6Var = this.e;
        if (ri6Var.a() != i || ri6Var.b() != i2) {
            vj6 vj6Var = this.n;
            vj6Var.e();
            vj6Var.b = null;
            vj6Var.c = -1;
        }
        ri6Var.c(i, i2);
        ri6Var.e = null;
        if (!z) {
            this.s.setValue(kxb.a);
            return;
        }
        yg6 yg6Var = this.k;
        if (yg6Var != null) {
            yg6Var.l();
        }
    }
}
