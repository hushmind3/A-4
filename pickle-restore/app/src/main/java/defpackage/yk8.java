package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yk8 implements jz3 {
    public boolean a;

    public static void l(yk8 yk8Var, zk8 zk8Var, long j) {
        yk8Var.g(zk8Var);
        zk8Var.e0(iw5.e(j, zk8Var.e), 0.0f, null);
    }

    public static void m(yk8 yk8Var, zk8 zk8Var, int i, int i2) {
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (yk8Var.d() == ig6.a || yk8Var.e() == 0) {
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e(j, zk8Var.e), 0.0f, null);
        } else {
            int iE = (yk8Var.e() - zk8Var.a) - ((int) (j >> 32));
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), zk8Var.e), 0.0f, null);
        }
    }

    public static void n(yk8 yk8Var, zk8 zk8Var, long j) {
        if (yk8Var.d() == ig6.a || yk8Var.e() == 0) {
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e(j, zk8Var.e), 0.0f, null);
        } else {
            int iE = (yk8Var.e() - zk8Var.a) - ((int) (j >> 32));
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iE) << 32), zk8Var.e), 0.0f, null);
        }
    }

    public static void o(yk8 yk8Var, zk8 zk8Var, int i, int i2) {
        int i3 = al8.b;
        z98 z98Var = z98.X;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (yk8Var.d() == ig6.a || yk8Var.e() == 0) {
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e(j, zk8Var.e), 0.0f, z98Var);
        } else {
            int iE = (yk8Var.e() - zk8Var.a) - ((int) (j >> 32));
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e((((long) iE) << 32) | (((long) ((int) (j & 4294967295L))) & 4294967295L), zk8Var.e), 0.0f, z98Var);
        }
    }

    public static void r(yk8 yk8Var, zk8 zk8Var, long j) {
        int i = al8.b;
        z98 z98Var = z98.X;
        if (yk8Var.d() == ig6.a || yk8Var.e() == 0) {
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e(j, zk8Var.e), 0.0f, z98Var);
        } else {
            int iE = (yk8Var.e() - zk8Var.a) - ((int) (j >> 32));
            yk8Var.g(zk8Var);
            zk8Var.e0(iw5.e((((long) ((int) (j & 4294967295L))) & 4294967295L) | (((long) iE) << 32), zk8Var.e), 0.0f, z98Var);
        }
    }

    public static void u(yk8 yk8Var, zk8 zk8Var, int i, int i2, Function1 function1, int i3) {
        if ((i3 & 8) != 0) {
            int i4 = al8.b;
            function1 = z98.X;
        }
        yk8Var.g(zk8Var);
        zk8Var.e0(iw5.e((((long) i2) & 4294967295L) | (((long) i) << 32), zk8Var.e), 0.0f, function1);
    }

    public static void v(yk8 yk8Var, zk8 zk8Var, long j, Function1 function1, int i) {
        if ((i & 4) != 0) {
            int i2 = al8.b;
            function1 = z98.X;
        }
        yk8Var.g(zk8Var);
        zk8Var.e0(iw5.e(j, zk8Var.e), 0.0f, function1);
    }

    public float a(pl5 pl5Var) {
        return Float.NaN;
    }

    public abstract hg6 b();

    public abstract ig6 d();

    public abstract int e();

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(zk8 zk8Var) {
        if (zk8Var instanceof zm7) {
            ((zm7) zk8Var).F(this.a);
        }
    }

    public final void j(float f, int i, int i2, zk8 zk8Var) {
        g(zk8Var);
        zk8Var.e0(iw5.e((((long) i2) & 4294967295L) | (((long) i) << 32), zk8Var.e), f, null);
    }
}
