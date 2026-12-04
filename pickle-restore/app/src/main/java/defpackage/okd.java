package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class okd {
    public static final Logger c = Logger.getLogger(okd.class.getName());
    public static final ikd d = new ikd();
    public static final bp0 e;
    public Object[] a;
    public int b;

    static {
        bp0 bp0Var = cp0.d;
        if (bp0Var.b != null) {
            bp0Var = new bp0(bp0Var.a, (Character) null);
        }
        e = bp0Var;
    }

    public final Object a(lkd lkdVar) {
        int i;
        int i2 = this.b;
        do {
            i2--;
            if (i2 < 0) {
                return null;
            }
            i = i2 + i2;
        } while (!Arrays.equals(lkdVar.b, (byte[]) this.a[i]));
        Object obj = this.a[i + 1];
        if (obj instanceof byte[]) {
            return lkdVar.b((byte[]) obj);
        }
        throw ig0.d(obj);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public final void b(lkd lkdVar, Object obj) {
        q4f.l(lkdVar, "key");
        q4f.l(obj, "value");
        int i = this.b;
        int i2 = i + i;
        if (i2 == 0) {
            e(Math.max(i2 + i2, 8));
        } else {
            Object[] objArr = this.a;
            if (i2 == (objArr != null ? objArr.length : 0)) {
                e(Math.max(i2 + i2, 8));
            }
        }
        int i3 = this.b;
        int i4 = i3 + i3;
        this.a[i4] = lkdVar.b;
        this.a[i4 + 1] = lkdVar.a(obj);
        this.b++;
    }

    public final void c(lkd lkdVar) {
        if (this.b == 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = this.b;
            if (i >= i3) {
                Arrays.fill(this.a, i2 + i2, i3 + i3, (Object) null);
                this.b = i2;
                return;
            }
            int i4 = i + i;
            if (!Arrays.equals(lkdVar.b, (byte[]) this.a[i4])) {
                int i5 = i2 + i2;
                Object[] objArr = this.a;
                objArr[i5] = (byte[]) objArr[i4];
                Object obj = objArr[i4 + 1];
                if (objArr instanceof byte[][]) {
                    e(objArr != null ? objArr.length : 0);
                }
                this.a[i5 + 1] = obj;
                i2++;
            }
            i++;
        }
    }

    public final void d(okd okdVar) {
        int i = okdVar.b;
        if (i == 0) {
            return;
        }
        Object[] objArr = this.a;
        int length = objArr != null ? objArr.length : 0;
        int i2 = this.b;
        int i3 = i2 + i2;
        int i4 = length - i3;
        if (i2 == 0 || i4 < i + i) {
            e(i + i + i3);
        }
        Object[] objArr2 = okdVar.a;
        Object[] objArr3 = this.a;
        int i5 = this.b;
        int i6 = okdVar.b;
        System.arraycopy(objArr2, 0, objArr3, i5 + i5, i6 + i6);
        this.b += okdVar.b;
    }

    public final void e(int i) {
        Object[] objArr = new Object[i];
        int i2 = this.b;
        if (i2 != 0) {
            System.arraycopy(this.a, 0, objArr, 0, i2 + i2);
        }
        this.a = objArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.b; i++) {
            if (i != 0) {
                sb.append(',');
            }
            int i2 = i + i;
            byte[] bArr = (byte[]) this.a[i2];
            Charset charset = StandardCharsets.US_ASCII;
            String str = new String(bArr, charset);
            sb.append(str);
            sb.append('=');
            boolean zEndsWith = str.endsWith("-bin");
            Object[] objArr = this.a;
            if (zEndsWith) {
                Object obj = objArr[i2 + 1];
                if (!(obj instanceof byte[])) {
                    throw ig0.d(obj);
                }
                byte[] bArr2 = (byte[]) obj;
                bp0 bp0Var = e;
                bp0Var.getClass();
                sb.append(bp0Var.c(bArr2, bArr2.length));
            } else {
                Object obj2 = objArr[i2 + 1];
                if (!(obj2 instanceof byte[])) {
                    throw ig0.d(obj2);
                }
                sb.append(new String((byte[]) obj2, charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
