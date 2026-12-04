package defpackage;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
public final class v85 {
    public final q45 a;
    public final fo5 b;

    public v85(dd4 dd4Var, q45 q45Var) {
        this.a = q45Var;
        this.b = new fo5(dd4Var.j((BigInteger) q45Var.b));
    }

    public final BigInteger[] a(BigInteger bigInteger) {
        zs9 zs9Var = (zs9) this.a.c;
        int i = zs9Var.a;
        BigInteger bigIntegerA = j4f.a(bigInteger, (BigInteger) zs9Var.f, i);
        BigInteger bigIntegerA2 = j4f.a(bigInteger, (BigInteger) zs9Var.g, i);
        return new BigInteger[]{bigInteger.subtract(bigIntegerA.multiply((BigInteger) zs9Var.b).add(bigIntegerA2.multiply((BigInteger) zs9Var.d))), bigIntegerA.multiply((BigInteger) zs9Var.c).add(bigIntegerA2.multiply((BigInteger) zs9Var.e)).negate()};
    }
}
