package defpackage;

import android.os.Handler;
import android.view.ViewGroup;
import androidx.compose.runtime.j;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mh6 implements p13 {
    public final qr7 A1;
    public int B1;
    public int C1;
    public final String D1;
    public final gh6 X;
    public final dh6 Y;
    public final dr7 Z;
    public final yg6 a;
    public l33 b;
    public h6b c;
    public int d;
    public int e;
    public final dr7 f;
    public final dr7 g;
    public final g6b y1;
    public final dr7 z1;

    public mh6(yg6 yg6Var, h6b h6bVar) {
        this.a = yg6Var;
        this.c = h6bVar;
        long[] jArr = kt9.a;
        this.f = new dr7();
        this.g = new dr7();
        this.X = new gh6(this);
        this.Y = new dh6(this);
        this.Z = new dr7();
        this.y1 = new g6b();
        this.z1 = new dr7();
        this.A1 = new qr7(new Object[16]);
        this.D1 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void d(eh6 eh6Var) {
        er7 er7Var;
        bg8 bg8Var = eh6Var.f;
        if (bg8Var != null) {
            bg8Var.h.set(dg8.b);
            yk3 yk3Var = bg8Var.k;
            if (((er7) yk3Var.d).h()) {
                er7Var = (er7) yk3Var.d;
                er7 er7Var2 = nt9.a;
                yk3Var.d = new er7();
                ((qr7) yk3Var.c).h();
            } else {
                er7Var = null;
            }
            yk3Var.c();
            q33 q33Var = bg8Var.a;
            q33Var.E1 = null;
            if (er7Var != null) {
                q33Var.I1.k = er7Var;
                q33Var.K1 = 2;
            }
            eh6Var.f = null;
            q33 q33Var2 = eh6Var.c;
            if (q33Var2 != null) {
                q33Var2.a();
            }
            eh6Var.c = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // defpackage.p13
    public final void a() {
        q33 q33Var;
        yg6 yg6Var = this.a;
        yg6Var.E1 = true;
        dr7 dr7Var = this.f;
        Object[] objArr = dr7Var.c;
        long[] jArr = dr7Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (q33Var = ((eh6) objArr[(i << 3) + i3]).c) != null) {
                            q33Var.a();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        yg6Var.Q();
        yg6Var.E1 = false;
        dr7Var.a();
        this.g.a();
        this.C1 = 0;
        this.B1 = 0;
        this.Z.a();
        h();
    }

    @Override // defpackage.p13
    public final void b() {
        j(true);
    }

    public final void c(eh6 eh6Var, boolean z) {
        bg8 bg8Var = eh6Var.f;
        if (bg8Var != null) {
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            try {
                yg6 yg6Var = this.a;
                yg6Var.E1 = true;
                if (z) {
                    while (!bg8Var.c()) {
                        try {
                            bg8Var.e(new mn5(11));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                bg8Var.a();
                eh6Var.f = null;
                yg6Var.E1 = false;
                mce.h(rqaVarD, rqaVarF, function1E);
            } catch (Throwable th2) {
                mce.h(rqaVarD, rqaVarF, function1E);
                throw th2;
            }
        }
    }

    public final c6b e(Object obj) {
        return !this.a.I() ? new jh6() : new kh6(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.B1 = 0;
        List listP = this.a.p();
        rq7 rq7Var = (rq7) listP;
        int i2 = (((qr7) rq7Var.b).c - this.C1) - 1;
        if (i <= i2) {
            this.y1.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.f.g((yg6) rq7Var.get(i3));
                    objG.getClass();
                    ((vq7) this.y1.b).a(((eh6) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.c.c(this.y1);
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            z = false;
            while (i2 >= i) {
                try {
                    yg6 yg6Var = (yg6) ((rq7) listP).get(i2);
                    Object objG2 = this.f.g(yg6Var);
                    objG2.getClass();
                    eh6 eh6Var = (eh6) objG2;
                    Object obj = eh6Var.a;
                    if (((vq7) this.y1.b).c(obj)) {
                        this.B1++;
                        if (((Boolean) ((jra) eh6Var.g).getValue()).booleanValue()) {
                            ch6 ch6Var = yg6Var.U1;
                            ad7 ad7Var = ch6Var.p;
                            wg6 wg6Var = wg6.c;
                            ad7Var.z1 = wg6Var;
                            l67 l67Var = ch6Var.q;
                            if (l67Var != null) {
                                l67Var.Z = wg6Var;
                            }
                            m(eh6Var, false);
                            if (eh6Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        yg6 yg6Var2 = this.a;
                        yg6Var2.E1 = true;
                        this.f.k(yg6Var);
                        q33 q33Var = eh6Var.c;
                        if (q33Var != null) {
                            q33Var.a();
                        }
                        this.a.R(i2, 1);
                        yg6Var2.E1 = false;
                    }
                    this.g.k(obj);
                    i2--;
                } catch (Throwable th) {
                    mce.h(rqaVarD, rqaVarF, function1E);
                    throw th;
                }
            }
            mce.h(rqaVarD, rqaVarF, function1E);
        } else {
            z = false;
        }
        if (z) {
            synchronized (xqa.c) {
                er7 er7Var = xqa.j.h;
                if (er7Var != null && er7Var.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                xqa.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        yg6 yg6Var = (yg6) this.Z.k(obj);
        yg6 yg6Var2 = this.a;
        if (yg6Var != null) {
            if (this.C1 <= 0) {
                gu5.b("No pre-composed items to dispose");
            }
            int iJ = ((qr7) ((rq7) yg6Var2.p()).b).j(yg6Var);
            if (iJ < ((qr7) ((rq7) yg6Var2.p()).b).c - this.C1) {
                gu5.b("Item is not in pre-composed item range");
            }
            this.B1++;
            this.C1--;
            eh6 eh6Var = (eh6) this.f.g(yg6Var);
            if (eh6Var != null) {
                d(eh6Var);
            }
            int i = (((qr7) ((rq7) yg6Var2.p()).b).c - this.C1) - this.B1;
            k(iJ, i);
            f(i);
        }
        if (this.A1.i(obj)) {
            yg6.W(yg6Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((qr7) ((rq7) this.a.p()).b).c;
        dr7 dr7Var = this.f;
        if (dr7Var.e != i) {
            gu5.a("Inconsistency between the count of nodes tracked by the state (" + dr7Var.e + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i - this.B1) - this.C1 < 0) {
            StringBuilder sbM = qz3.m(i, "Incorrect state. Total children ", ". Reusable children ");
            sbM.append(this.B1);
            sbM.append(". Precomposed children ");
            sbM.append(this.C1);
            gu5.a(sbM.toString());
        }
        dr7 dr7Var2 = this.Z;
        if (dr7Var2.e == this.C1) {
            return;
        }
        gu5.a("Incorrect state. Precomposed children " + this.C1 + ". Map size " + dr7Var2.e);
    }

    @Override // defpackage.p13
    public final void i() {
        j(false);
    }

    public final void j(boolean z) {
        this.C1 = 0;
        this.Z.a();
        List listP = this.a.p();
        int i = ((qr7) ((rq7) listP).b).c;
        if (this.B1 != i) {
            this.B1 = i;
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    yg6 yg6Var = (yg6) ((rq7) listP).get(i2);
                    eh6 eh6Var = (eh6) this.f.g(yg6Var);
                    if (eh6Var != null && ((Boolean) ((jra) eh6Var.g).getValue()).booleanValue()) {
                        ch6 ch6Var = yg6Var.U1;
                        ad7 ad7Var = ch6Var.p;
                        wg6 wg6Var = wg6.c;
                        ad7Var.z1 = wg6Var;
                        l67 l67Var = ch6Var.q;
                        if (l67Var != null) {
                            l67Var.Z = wg6Var;
                        }
                        m(eh6Var, z);
                        eh6Var.a = p1f.a;
                    }
                } catch (Throwable th) {
                    mce.h(rqaVarD, rqaVarF, function1E);
                    throw th;
                }
            }
            mce.h(rqaVarD, rqaVarF, function1E);
            this.g.a();
        }
        h();
    }

    public final void k(int i, int i2) {
        yg6 yg6Var = this.a;
        yg6Var.E1 = true;
        yg6Var.M(i, i2, 1);
        yg6Var.E1 = false;
    }

    public final void l(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, boolean z) {
        yg6 yg6Var = this.a;
        if (yg6Var.I()) {
            h();
            if (this.g.c(obj)) {
                return;
            }
            this.z1.k(obj);
            dr7 dr7Var = this.Z;
            Object objG = dr7Var.g(obj);
            if (objG == null) {
                objG = o(obj);
                if (objG != null) {
                    k(((qr7) ((rq7) yg6Var.p()).b).j(objG), ((qr7) ((rq7) yg6Var.p()).b).c);
                    this.C1++;
                } else {
                    int i = ((qr7) ((rq7) yg6Var.p()).b).c;
                    yg6 yg6Var2 = new yg6(2);
                    yg6Var.E1 = true;
                    yg6Var.C(i, yg6Var2);
                    yg6Var.E1 = false;
                    this.C1++;
                    objG = yg6Var2;
                }
                dr7Var.m(obj, objG);
            }
            n((yg6) objG, obj, z, q75Var);
        }
    }

    public final void m(eh6 eh6Var, boolean z) {
        q33 q33Var;
        if (z || !eh6Var.h) {
            eh6Var.g = j.f(Boolean.FALSE);
        } else {
            ((jra) eh6Var.g).setValue(Boolean.FALSE);
        }
        if (eh6Var.f != null) {
            d(eh6Var);
            return;
        }
        if (z) {
            q33 q33Var2 = eh6Var.c;
            if (q33Var2 != null) {
                q33Var2.m();
                return;
            }
            return;
        }
        u78 outOfFrameExecutor = ((vk) bh6.a(this.a)).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (eh6Var.h || (q33Var = eh6Var.c) == null) {
                return;
            }
            q33Var.m();
            return;
        }
        mo moVar = new mo(eh6Var, 17);
        vk vkVar = (vk) outOfFrameExecutor;
        o30 o30Var = vkVar.z1;
        boolean zIsEmpty = o30Var.isEmpty();
        o30Var.addLast(moVar);
        if (zIsEmpty) {
            Handler handler = vkVar.getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(vkVar.A1);
            } else {
                in3.n("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d4, B:66:0x00d8, B:72:0x010c, B:67:0x00e5, B:68:0x00f0, B:70:0x00f4, B:71:0x0109, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:75:0x0116, B:76:0x0120), top: B:79:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d4, B:66:0x00d8, B:72:0x010c, B:67:0x00e5, B:68:0x00f0, B:70:0x00f4, B:71:0x0109, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:75:0x0116, B:76:0x0120), top: B:79:0x0076 }] */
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
    public final void n(yg6 yg6Var, Object obj, boolean z, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        boolean z2;
        q33 q33Var;
        dr7 dr7Var = this.f;
        Object objG = dr7Var.g(yg6Var);
        Object obj2 = objG;
        if (objG == null) {
            p03 p03Var = d13.a;
            eh6 eh6Var = new eh6();
            eh6Var.a = obj;
            eh6Var.b = p03Var;
            eh6Var.c = null;
            eh6Var.g = j.f(Boolean.TRUE);
            dr7Var.m(yg6Var, eh6Var);
            obj2 = eh6Var;
        }
        eh6 eh6Var2 = (eh6) obj2;
        boolean z3 = eh6Var2.b != q75Var;
        if (eh6Var2.f != null) {
            if (z3) {
                d(eh6Var2);
            } else if (z) {
                return;
            } else {
                c(eh6Var2, true);
            }
        }
        q33 q33Var2 = eh6Var2.c;
        if (q33Var2 != null) {
            synchronized (q33Var2.d) {
                z2 = q33Var2.B1.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || eh6Var2.d) {
            eh6Var2.b = q75Var;
            if (eh6Var2.f != null) {
                gu5.a("new subcompose call while paused composition is still active");
            }
            rqa rqaVarD = mce.d();
            Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
            rqa rqaVarF = mce.f(rqaVarD);
            try {
                yg6 yg6Var2 = this.a;
                yg6Var2.E1 = true;
                q33 q33Var3 = eh6Var2.c;
                l33 l33Var = this.b;
                if (l33Var == null) {
                    gu5.c("parent composition reference not set");
                    throw new KotlinNothingValueException();
                }
                if (q33Var3 == null) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = ahc.a;
                        q33Var = new q33(l33Var, new jwb(yg6Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = ahc.a;
                        q33Var = new q33(l33Var, new jwb(yg6Var));
                    }
                    q33Var3 = q33Var;
                } else {
                    if (q33Var3.K1 == 3) {
                        if (z) {
                            ViewGroup.LayoutParams layoutParams3 = ahc.a;
                            q33Var = new q33(l33Var, new jwb(yg6Var));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = ahc.a;
                            q33Var = new q33(l33Var, new jwb(yg6Var));
                        }
                        q33Var3 = q33Var;
                    }
                }
                eh6Var2.c = q33Var3;
                kotlin.jvm.functions.Function2<Object, Object, Object> p03Var2 = eh6Var2.b;
                if (((vk) bh6.a(this.a)).getOutOfFrameExecutor() != null) {
                    eh6Var2.h = false;
                } else {
                    eh6Var2.h = true;
                    p03Var2 = new p03(new pl(5, eh6Var2, p03Var2), true, 1524156494);
                }
                if (z) {
                    if (eh6Var2.e) {
                        q33Var3.j();
                        q33Var3.q();
                        eh6Var2.f = q33Var3.l(true, p03Var2);
                    } else {
                        eh6Var2.f = q33Var3.l(q33Var3.j(), p03Var2);
                    }
                } else if (eh6Var2.e) {
                    q33Var3.j();
                    q33Var3.q();
                    f95 f95Var = q33Var3.J1;
                    f95Var.z = 0;
                    f95Var.y = true;
                    q33Var3.a.a(q33Var3, p03Var2);
                    f95Var.v();
                } else {
                    q33Var3.A(p03Var2);
                }
                eh6Var2.e = false;
                yg6Var2.E1 = false;
                mce.h(rqaVarD, rqaVarF, function1E);
                eh6Var2.d = false;
            } catch (Throwable th) {
                mce.h(rqaVarD, rqaVarF, function1E);
                throw th;
            }
        }
    }

    public final yg6 o(Object obj) {
        dr7 dr7Var;
        int i;
        if (this.B1 == 0) {
            return null;
        }
        rq7 rq7Var = (rq7) this.a.p();
        int i2 = ((qr7) rq7Var.b).c - this.C1;
        int i3 = i2 - this.B1;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            dr7Var = this.f;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = dr7Var.g((yg6) rq7Var.get(i5));
            objG.getClass();
            if (x16.d(((eh6) objG).a, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = dr7Var.g((yg6) rq7Var.get(i4));
                objG2.getClass();
                eh6 eh6Var = (eh6) objG2;
                Object obj2 = eh6Var.a;
                if (obj2 == p1f.a || this.c.d(obj, obj2)) {
                    eh6Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            k(i5, i3);
        }
        this.B1--;
        yg6 yg6Var = (yg6) rq7Var.get(i3);
        Object objG3 = dr7Var.g(yg6Var);
        objG3.getClass();
        eh6 eh6Var2 = (eh6) objG3;
        eh6Var2.g = j.f(Boolean.TRUE);
        eh6Var2.e = true;
        eh6Var2.d = true;
        return yg6Var;
    }
}
