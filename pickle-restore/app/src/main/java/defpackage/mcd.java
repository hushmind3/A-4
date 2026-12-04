package defpackage;

import com.google.android.libraries.places.internal.zzbtc;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mcd implements Iterable, Serializable {
    public static final lcd b = new lcd(kdd.a);
    public int a = 0;

    static {
        int i = gcd.a;
    }

    public static lcd n(byte[] bArr, int i, int i2) {
        try {
            return o(bArr, i, i2);
        } catch (zzbtc e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static lcd o(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return b;
        }
        p(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new lcd(bArr2);
    }

    public static int p(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean q(int i, int i2, int i3, byte[] bArr, byte[] bArr2) {
        int i4 = i + i3;
        p(i, i4, bArr.length);
        p(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte a(int i);

    public abstract int c();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mcd)) {
            return false;
        }
        mcd mcdVar = (mcd) obj;
        int iC = c();
        if (iC != mcdVar.c()) {
            return false;
        }
        if (iC == 0) {
            return true;
        }
        int i = this.a;
        int i2 = mcdVar.a;
        if (i == 0 || i2 == 0 || i == i2) {
            return j(mcdVar);
        }
        return false;
    }

    public abstract kcd f(int i, int i2);

    public abstract void h(byte[] bArr, int i);

    public final int hashCode() {
        int iL = this.a;
        if (iL == 0) {
            int iC = c();
            iL = l(iC, iC);
            if (iL == 0) {
                iL = 1;
            }
            this.a = iL;
        }
        return iL;
    }

    public abstract void i(gp0 gp0Var);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new x31(this);
    }

    public abstract boolean j(mcd mcdVar);

    public abstract int l(int i, int i2);

    public final String toString() {
        byte[] bArr;
        String strConcat;
        byte[] bArr2;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iC = c();
        if (c() <= 50) {
            String[] strArr = ied.a;
            int iC2 = c();
            if (iC2 == 0) {
                bArr2 = kdd.a;
            } else {
                byte[] bArr3 = new byte[iC2];
                h(bArr3, iC2);
                bArr2 = bArr3;
            }
            strConcat = ied.a(bArr2);
        } else {
            kcd kcdVarF = f(0, 47);
            String[] strArr2 = ied.a;
            int iC3 = kcdVarF.c();
            if (iC3 == 0) {
                bArr = kdd.a;
            } else {
                byte[] bArr4 = new byte[iC3];
                kcdVarF.h(bArr4, iC3);
                bArr = bArr4;
            }
            strConcat = ied.a(bArr).concat("...");
        }
        return ig0.l(ig0.m(iC, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
