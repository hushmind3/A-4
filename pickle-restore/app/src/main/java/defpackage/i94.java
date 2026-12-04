package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface i94 extends jz3 {
    static void D0(i94 i94Var, long j, long j2, long j3, long j4, j94 j94Var, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        i94Var.j0(j, j5, (i & 4) != 0 ? W(i94Var.f(), j5) : j3, j4, (i & 16) != 0 ? iw4.a : j94Var);
    }

    static void E(i94 i94Var, bn bnVar, long j, long j2, float f, cu0 cu0Var, int i, int i2) {
        i94Var.x0(bnVar, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, cu0Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void F0(i94 i94Var, m01 m01Var, long j, long j2, float f, j94 j94Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        i94Var.Z(m01Var, j3, (i2 & 4) != 0 ? W(i94Var.f(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? iw4.a : j94Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void L(i94 i94Var, long j, float f, float f2, long j2, long j3, float f3, j94 j94Var, int i) {
        long j4 = (i & 16) != 0 ? 0L : j2;
        i94Var.y(j, f, f2, j4, (i & 32) != 0 ? W(i94Var.f(), j4) : j3, (i & 64) != 0 ? 1.0f : f3, j94Var);
    }

    static void N0(i94 i94Var, go goVar, long j, float f, j94 j94Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            j94Var = iw4.a;
        }
        i94Var.i(goVar, j, f2, j94Var);
    }

    static long W(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void a0(i94 i94Var, long j, float f, long j2, float f2, j94 j94Var, int i) {
        i94Var.X(j, f, (i & 4) != 0 ? i94Var.B0() : j2, (i & 8) != 0 ? 1.0f : f2, (i & 16) != 0 ? iw4.a : j94Var, (i & 64) != 0 ? 3 : 0);
    }

    static void g0(i94 i94Var, go goVar, m01 m01Var, float f, l4b l4bVar, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        j94 j94Var = l4bVar;
        if ((i & 8) != 0) {
            j94Var = iw4.a;
        }
        i94Var.h(goVar, m01Var, f2, j94Var, (i & 32) != 0 ? 3 : 0);
    }

    static void m0(i94 i94Var, long j, long j2, long j3, float f, int i) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long j4 = j2;
        i94Var.K0(j, j4, (i & 4) != 0 ? W(i94Var.f(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 64) != 0 ? 3 : 0);
    }

    static void q0(ah6 ah6Var, m01 m01Var, long j, long j2, long j3, j94 j94Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        ah6Var.h0(m01Var, j4, (i & 4) != 0 ? W(ah6Var.a.f(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? iw4.a : j94Var);
    }

    static void t0(ah6 ah6Var, bn bnVar, cu0 cu0Var) {
        xh1 xh1Var = ah6Var.a;
        xh1Var.a.c.t(bnVar, xh1Var.b(null, iw4.a, 1.0f, cu0Var, 3, 1));
    }

    static void y0(i94 i94Var, df5 df5Var, Function1 function1) {
        long jF = i94Var.f();
        i94Var.q((((long) ((int) Float.intBitsToFloat((int) (jF >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (jF & 4294967295L)))) & 4294967295L), df5Var, function1);
    }

    default long B0() {
        return mbe.c(p0().L());
    }

    void K(long j, long j2, long j3, float f);

    void K0(long j, long j2, long j3, float f, int i);

    void X(long j, float f, long j2, float f2, j94 j94Var, int i);

    void Z(m01 m01Var, long j, long j2, float f, j94 j94Var, int i);

    void c0(v9b v9bVar, float f, long j, j94 j94Var);

    default long f() {
        return p0().L();
    }

    ig6 getLayoutDirection();

    void h(go goVar, m01 m01Var, float f, j94 j94Var, int i);

    void h0(m01 m01Var, long j, long j2, long j3, float f, j94 j94Var);

    void i(go goVar, long j, float f, j94 j94Var);

    void j0(long j, long j2, long j3, long j4, j94 j94Var);

    t10 p0();

    default void q(long j, df5 df5Var, Function1 function1) {
        df5Var.f(this, getLayoutDirection(), j, new no(10, this, function1));
    }

    void x0(bn bnVar, long j, long j2, long j3, float f, cu0 cu0Var, int i);

    void y(long j, float f, float f2, long j2, long j3, float f3, j94 j94Var);
}
