package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i41 implements Iterable, Serializable {
    public static final f41 b = new f41(lx5.b);
    public static final c41 c;
    public int a;

    static {
        c = hj.a() ? new gr2(17) : new l9e();
    }

    public static int c(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            lo3.g(xf6.f(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            lo3.g(xf6.h("Beginning index larger than ending index: ", i, i2, ", "));
            return 0;
        }
        lo3.g(xf6.h("End index: ", i2, i3, " >= "));
        return 0;
    }

    public static f41 f(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new f41(c.b(bArr, i, i2));
    }

    public abstract byte a(int i);

    public abstract void h(byte[] bArr, int i);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        f41 f41Var = (f41) this;
        int iL = f41Var.l();
        int i2 = size;
        for (int i3 = iL; i3 < iL + size; i3++) {
            i2 = (i2 * 31) + f41Var.d[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public abstract byte i(int i);

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new x31(this);
    }

    public final byte[] j() {
        int size = size();
        if (size == 0) {
            return lx5.b;
        }
        byte[] bArr = new byte[size];
        h(bArr, size);
        return bArr;
    }

    public abstract int size();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = zle.b(this);
        } else {
            f41 f41Var = (f41) this;
            int iC = c(0, 47, f41Var.size());
            strConcat = zle.b(iC == 0 ? b : new z31(f41Var.d, f41Var.l(), iC)).concat("...");
        }
        return ig0.l(ig0.m(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
