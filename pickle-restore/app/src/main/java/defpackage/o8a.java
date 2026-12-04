package defpackage;

import androidx.compose.runtime.j;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class o8a extends gp0 {
    public static final eu G1 = new eu(0.0f);
    public static final eu H1 = new eu(1.0f);
    public long A1;
    public final tq7 B1;
    public i8a C1;
    public final h8a D1;
    public float E1;
    public final h8a F1;
    public rra X;
    public final cra Y;
    public oh1 Z;
    public final androidx.compose.runtime.MutableState<Object> b;
    public final androidx.compose.runtime.MutableState<Object> c;
    public Object d;
    public isb e;
    public long f;
    public final o1a g;
    public final bs7 y1;
    public final yr7 z1;

    /* JADX WARN: Type inference failed for: r3v7, types: [h8a] */
    /* JADX WARN: Type inference failed for: r3v8, types: [h8a] */
    public o8a(cu7 cu7Var) {
        super(12);
        this.b = j.f(cu7Var);
        this.c = j.f(cu7Var);
        this.d = cu7Var;
        this.g = new o1a(this, 2);
        this.Y = j.b(0.0f);
        this.y1 = new bs7();
        this.z1 = new yr7();
        this.A1 = Long.MIN_VALUE;
        this.B1 = new tq7();
        final int i = 0;
        this.D1 = new Function1(this) { // from class: h8a
            public final /* synthetic */ o8a b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = i;
                kxb kxbVar = kxb.a;
                o8a o8aVar = this.b;
                long jLongValue = ((Long) obj).longValue();
                switch (i2) {
                    case 0:
                        o8aVar.A1 = jLongValue;
                        break;
                    default:
                        long j = jLongValue - o8aVar.A1;
                        o8aVar.A1 = jLongValue;
                        long j2 = ic7.j(j / ((double) o8aVar.E1));
                        tq7 tq7Var = o8aVar.B1;
                        if (tq7Var.i()) {
                            Object[] objArr = tq7Var.a;
                            int i3 = tq7Var.b;
                            int i4 = 0;
                            for (int i5 = 0; i5 < i3; i5++) {
                                i8a i8aVar = (i8a) objArr[i5];
                                o8a.D0(i8aVar, j2);
                                i8aVar.c = true;
                            }
                            isb isbVar = o8aVar.e;
                            if (isbVar != null) {
                                isbVar.o();
                            }
                            int i6 = tq7Var.b;
                            Object[] objArr2 = tq7Var.a;
                            lw5 lw5VarH = h6f.h(0, i6);
                            int i7 = lw5VarH.a;
                            int i8 = lw5VarH.b;
                            if (i7 <= i8) {
                                while (true) {
                                    objArr2[i7 - i4] = objArr2[i7];
                                    if (((i8a) objArr2[i7]).c) {
                                        i4++;
                                    }
                                    if (i7 != i8) {
                                        i7++;
                                    }
                                }
                            }
                            g40.x(i6 - i4, i6, null, objArr2);
                            tq7Var.b -= i4;
                        }
                        i8a i8aVar2 = o8aVar.C1;
                        if (i8aVar2 != null) {
                            i8aVar2.g = o8aVar.f;
                            o8a.D0(i8aVar2, j2);
                            o8aVar.H0(i8aVar2.d);
                            if (i8aVar2.d == 1.0f) {
                                o8aVar.C1 = null;
                            }
                            o8aVar.G0();
                        }
                        break;
                }
                return kxbVar;
            }
        };
        final int i2 = 1;
        this.F1 = new Function1(this) { // from class: h8a
            public final /* synthetic */ o8a b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                kxb kxbVar = kxb.a;
                o8a o8aVar = this.b;
                long jLongValue = ((Long) obj).longValue();
                switch (i3) {
                    case 0:
                        o8aVar.A1 = jLongValue;
                        break;
                    default:
                        long j = jLongValue - o8aVar.A1;
                        o8aVar.A1 = jLongValue;
                        long j2 = ic7.j(j / ((double) o8aVar.E1));
                        tq7 tq7Var = o8aVar.B1;
                        if (tq7Var.i()) {
                            Object[] objArr = tq7Var.a;
                            int i4 = tq7Var.b;
                            int i5 = 0;
                            for (int i6 = 0; i6 < i4; i6++) {
                                i8a i8aVar = (i8a) objArr[i6];
                                o8a.D0(i8aVar, j2);
                                i8aVar.c = true;
                            }
                            isb isbVar = o8aVar.e;
                            if (isbVar != null) {
                                isbVar.o();
                            }
                            int i7 = tq7Var.b;
                            Object[] objArr2 = tq7Var.a;
                            lw5 lw5VarH = h6f.h(0, i7);
                            int i8 = lw5VarH.a;
                            int i9 = lw5VarH.b;
                            if (i8 <= i9) {
                                while (true) {
                                    objArr2[i8 - i5] = objArr2[i8];
                                    if (((i8a) objArr2[i8]).c) {
                                        i5++;
                                    }
                                    if (i8 != i9) {
                                        i8++;
                                    }
                                }
                            }
                            g40.x(i7 - i5, i7, null, objArr2);
                            tq7Var.b -= i5;
                        }
                        i8a i8aVar2 = o8aVar.C1;
                        if (i8aVar2 != null) {
                            i8aVar2.g = o8aVar.f;
                            o8a.D0(i8aVar2, j2);
                            o8aVar.H0(i8aVar2.d);
                            if (i8aVar2.d == 1.0f) {
                                o8aVar.C1 = null;
                            }
                            o8aVar.G0();
                        }
                        break;
                }
                return kxbVar;
            }
        };
    }

    public static void D0(i8a i8aVar, long j) {
        long j2 = i8aVar.a + j;
        i8aVar.a = j2;
        long j3 = i8aVar.h;
        if (j2 >= j3) {
            i8aVar.d = 1.0f;
            return;
        }
        t3c t3cVar = i8aVar.b;
        eu euVar = i8aVar.e;
        if (t3cVar == null) {
            float f = j2 / j3;
            i8aVar.d = (f * 1.0f) + ((1.0f - f) * euVar.a(0));
            return;
        }
        eu euVar2 = i8aVar.f;
        if (euVar2 == null) {
            euVar2 = G1;
        }
        i8aVar.d = h6f.b(((eu) t3cVar.r(j2, euVar, H1, euVar2)).a(0), 0.0f, 1.0f);
    }

    public final Object A0(mc3 mc3Var) {
        float fH = bie.h(mc3Var.getContext());
        kxb kxbVar = kxb.a;
        if (fH <= 0.0f) {
            B0();
            return kxbVar;
        }
        this.E1 = fH;
        Object objA = tre.d(mc3Var.getContext()).a(this.F1, mc3Var);
        return objA == af3.a ? objA : kxbVar;
    }

    public final void B0() {
        isb isbVar = this.e;
        if (isbVar != null) {
            isbVar.c();
        }
        this.B1.d();
        if (this.C1 != null) {
            this.C1 = null;
            H0(1.0f);
            G0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    public final void C0() {
        isb isbVar = this.e;
        if (isbVar == null) {
            return;
        }
        i8a i8aVar = this.C1;
        if (i8aVar == null) {
            if (this.f > 0) {
                cra craVar = this.Y;
                if (craVar.k() == 1.0f || x16.d(((jra) this.c).getValue(), ((jra) this.b).getValue())) {
                    i8aVar = null;
                } else {
                    i8a i8aVar2 = new i8a();
                    i8aVar2.d = craVar.k();
                    long j = this.f;
                    i8aVar2.g = j;
                    i8aVar2.h = ic7.j((1.0d - ((double) craVar.k())) * j);
                    i8aVar2.e.e(0, craVar.k());
                    i8aVar = i8aVar2;
                }
            } else {
                i8aVar = null;
            }
        }
        if (i8aVar != null) {
            i8aVar.g = this.f;
            this.B1.a(i8aVar);
            isbVar.m(i8aVar);
        }
        this.C1 = null;
    }

    @Override // defpackage.gp0
    public final Object D() {
        return ((jra) this.b).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E0(mc3 mc3Var) {
        k8a k8aVar;
        if (mc3Var instanceof k8a) {
            k8aVar = (k8a) mc3Var;
            int i = k8aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k8aVar.c = i - Integer.MIN_VALUE;
            } else {
                k8aVar = new k8a(this, mc3Var);
            }
        } else {
            k8aVar = new k8a(this, mc3Var);
        }
        Object obj = k8aVar.a;
        int i2 = k8aVar.c;
        tq7 tq7Var = this.B1;
        kxb kxbVar = kxb.a;
        Object obj2 = af3.a;
        if (i2 == 0) {
            ac5.d(obj);
            if (tq7Var.h() && this.C1 == null) {
                return kxbVar;
            }
            if (bie.h(k8aVar.getContext()) == 0.0f) {
                B0();
                this.A1 = Long.MIN_VALUE;
                return kxbVar;
            }
            if (this.A1 == Long.MIN_VALUE) {
                k8aVar.c = 1;
                if (tre.d(k8aVar.getContext()).a(this.D1, k8aVar) != obj2) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        do {
            if (!tq7Var.i() && this.C1 == null) {
                this.A1 = Long.MIN_VALUE;
                return kxbVar;
            }
            k8aVar.c = 2;
        } while (A0(k8aVar) != obj2);
        return obj2;
    }

    public final Object F0(float f, Object obj, h9b h9bVar) {
        if (0.0f > f || f > 1.0f) {
            mq8.a("Expecting fraction between 0 and 1. Got " + f);
        }
        isb isbVar = this.e;
        if (isbVar != null) {
            Object objA = yr7.a(this.z1, new l8a(obj, ((jra) this.b).getValue(), this, isbVar, f, null), h9bVar);
            if (objA == af3.a) {
                return objA;
            }
        }
        return kxb.a;
    }

    public final void G0() {
        isb isbVar = this.e;
        if (isbVar == null) {
            return;
        }
        isbVar.l(ic7.j(((double) this.Y.k()) * ((Number) isbVar.l.getValue()).longValue()));
    }

    public final void H0(float f) {
        this.Y.m(f);
    }

    public final void I0(rra rraVar) {
        m65 m65Var;
        if (x16.d(this.X, rraVar)) {
            return;
        }
        rra rraVar2 = this.X;
        if (rraVar2 != null) {
            rraVar2.b(this);
        }
        rra rraVar3 = this.X;
        if (rraVar3 != null && (m65Var = rraVar3.h) != null) {
            m65Var.d();
        }
        this.X = rraVar;
        if (rraVar != null) {
            rraVar.e();
        }
        rra rraVar4 = this.X;
        if (rraVar4 != null) {
            rraVar4.d(this, i2f.a, this.g);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J0(mc3 mc3Var) {
        m8a m8aVar;
        Object value;
        Object obj;
        if (mc3Var instanceof m8a) {
            m8aVar = (m8a) mc3Var;
            int i = m8aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m8aVar.d = i - Integer.MIN_VALUE;
            } else {
                m8aVar = new m8a(this, mc3Var);
            }
        } else {
            m8aVar = new m8a(this, mc3Var);
        }
        Object obj2 = m8aVar.b;
        int i2 = m8aVar.d;
        bs7 bs7Var = this.y1;
        af3 af3Var = af3.a;
        if (i2 == 0) {
            ac5.d(obj2);
            value = ((jra) this.b).getValue();
            m8aVar.a = value;
            m8aVar.d = 1;
            if (bs7Var.f(m8aVar) != af3Var) {
            }
            return af3Var;
        }
        if (i2 == 1) {
            Object obj3 = m8aVar.a;
            ac5.d(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = m8aVar.a;
            ac5.d(obj2);
        }
        if (x16.d(obj2, obj)) {
            return kxb.a;
        }
        this.A1 = Long.MIN_VALUE;
        throw new CancellationException("targetState while waiting for composition");
        m8aVar.a = value;
        m8aVar.d = 2;
        oh1 oh1Var = new oh1(1, pia.c(m8aVar));
        oh1Var.u();
        this.Z = oh1Var;
        bs7Var.h(null);
        Object objS = oh1Var.s();
        if (objS != af3Var) {
            obj = value;
            obj2 = objS;
            if (x16.d(obj2, obj)) {
                return kxb.a;
            }
            this.A1 = Long.MIN_VALUE;
            throw new CancellationException("targetState while waiting for composition");
        }
        return af3Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0086, please report this as an issue */
    public final Object K0(mc3 mc3Var) {
        n8a n8aVar;
        Object value;
        Object obj;
        if (mc3Var instanceof n8a) {
            n8aVar = (n8a) mc3Var;
            int i = n8aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                n8aVar.d = i - Integer.MIN_VALUE;
            } else {
                n8aVar = new n8a(this, mc3Var);
            }
        } else {
            n8aVar = new n8a(this, mc3Var);
        }
        Object obj2 = n8aVar.b;
        int i2 = n8aVar.d;
        bs7 bs7Var = this.y1;
        af3 af3Var = af3.a;
        if (i2 == 0) {
            ac5.d(obj2);
            value = ((jra) this.b).getValue();
            n8aVar.a = value;
            n8aVar.d = 1;
            if (bs7Var.f(n8aVar) != af3Var) {
            }
            return af3Var;
        }
        if (i2 == 1) {
            Object obj3 = n8aVar.a;
            ac5.d(obj2);
            value = obj3;
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = n8aVar.a;
            ac5.d(obj2);
        }
        if (!x16.d(obj2, obj)) {
            this.A1 = Long.MIN_VALUE;
            throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
        }
        return kxb.a;
        if (!x16.d(value, this.d)) {
            n8aVar.a = value;
            n8aVar.d = 2;
            oh1 oh1Var = new oh1(1, pia.c(n8aVar));
            oh1Var.u();
            this.Z = oh1Var;
            bs7Var.h(null);
            Object objS = oh1Var.s();
            if (objS != af3Var) {
                obj = value;
                obj2 = objS;
                if (!x16.d(obj2, obj)) {
                    this.A1 = Long.MIN_VALUE;
                    throw new CancellationException("snapTo() was canceled because state was changed to " + obj2 + " instead of " + obj);
                }
            }
            return af3Var;
        }
        bs7Var.h(null);
        return kxb.a;
    }

    @Override // defpackage.gp0
    public final void Y(Object obj) {
        ((jra) this.c).setValue(obj);
    }

    @Override // defpackage.gp0
    public final void a0(isb isbVar) {
        isb isbVar2 = this.e;
        if (isbVar2 != null && isbVar != isbVar2) {
            mq8.b("An instance of SeekableTransitionState has been used in different Transitions. Previous instance: " + this.e + ", new instance: " + isbVar);
        }
        this.e = isbVar;
    }

    @Override // defpackage.gp0
    public final void b0() {
        this.e = null;
        rra rraVar = this.X;
        if (rraVar != null) {
            rraVar.b(this);
        }
    }

    @Override // defpackage.gp0
    public final Object u() {
        return ((jra) this.c).getValue();
    }
}
