package defpackage;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dd4 extends jd4 {
    /* JADX WARN: Code duplicated, block: B:18:0x0033  */
    /* JADX WARN: Illegal instructions before constructor call */
    public dd4(BigInteger bigInteger) {
        ct8 ct8Var;
        ct8 ct8Var2 = yw4.a;
        int iBitLength = bigInteger.bitLength();
        if (bigInteger.signum() <= 0 || iBitLength < 2) {
            in3.n("'characteristic' must be >= 2");
            throw null;
        }
        if (iBitLength < 3) {
            BigInteger bigInteger2 = or0.a;
            if (bigInteger.bitLength() > 31) {
                throw new ArithmeticException("BigInteger out of int range");
            }
            int iIntValue = bigInteger.intValue();
            if (iIntValue == 2) {
                ct8Var = yw4.a;
            } else if (iIntValue != 3) {
                ct8Var = new ct8(bigInteger);
            } else {
                ct8Var = yw4.b;
            }
        } else {
            ct8Var = new ct8(bigInteger);
        }
        super(ct8Var);
    }

    @Override // defpackage.jd4
    public final be4 h(int i, BigInteger bigInteger) {
        l3f l3fVarJ = j(bigInteger);
        l3f l3fVarL = l3fVarJ.M().a(this.b).B(l3fVarJ).a(this.c).L();
        if (l3fVarL == null) {
            in3.n("Invalid point compression");
            return null;
        }
        if (l3fVarL.R() != (i == 1)) {
            l3fVarL = l3fVarL.E();
        }
        return e(l3fVarJ, l3fVarL);
    }

    @Override // defpackage.jd4
    public final boolean o(BigInteger bigInteger) {
        return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(u()) < 0;
    }

    @Override // defpackage.jd4
    public l3f r(SecureRandom secureRandom) {
        BigInteger bigIntegerA;
        BigInteger bigIntegerU = u();
        while (true) {
            bigIntegerA = or0.a(bigIntegerU.bitLength(), secureRandom);
            if (bigIntegerA.signum() > 0 && bigIntegerA.compareTo(bigIntegerU) < 0) {
                break;
            }
        }
        l3f l3fVarJ = j(bigIntegerA);
        while (true) {
            BigInteger bigIntegerA2 = or0.a(bigIntegerU.bitLength(), secureRandom);
            if (bigIntegerA2.signum() > 0 && bigIntegerA2.compareTo(bigIntegerU) < 0) {
                return l3fVarJ.B(j(bigIntegerA2));
            }
        }
    }

    public abstract BigInteger u();
}
