package defpackage;

import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h41 implements Iterable, Serializable {
    public static final e41 b = new e41(kx5.b);
    public static final b41 c;
    public int a;

    static {
        c = gj.a() ? new m7f(16) : new zyd();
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

    public static e41 f(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        return new e41(c.b(bArr, i, i2));
    }

    public abstract byte a(int i);

    public abstract void h(byte[] bArr, int i);

    public final int hashCode() {
        int i = this.a;
        if (i != 0) {
            return i;
        }
        int size = size();
        e41 e41Var = (e41) this;
        int iJ = e41Var.j();
        int i2 = size;
        for (int i3 = iJ; i3 < iJ + size; i3++) {
            i2 = (i2 * 31) + e41Var.d[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.a = i2;
        return i2;
    }

    public final byte[] i() {
        int size = size();
        if (size == 0) {
            return kx5.b;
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
            strConcat = wle.b(this);
        } else {
            e41 e41Var = (e41) this;
            int iC = c(0, 47, e41Var.size());
            strConcat = wle.b(iC == 0 ? b : new y31(e41Var.d, e41Var.j(), iC)).concat("...");
        }
        return ig0.l(ig0.m(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
