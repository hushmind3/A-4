package defpackage;

import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonEncodingException;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c96 implements Closeable {
    public int a;
    public int[] b = new int[32];
    public String[] c = new String[32];
    public int[] d = new int[32];
    public boolean e;
    public boolean f;

    public abstract String B();

    public abstract b96 C();

    public abstract void D();

    public final void J(int i) {
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            if (i2 == 256) {
                throw new JsonDataException("Nesting too deep at ".concat(i()));
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.c;
            this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.d;
            this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i3 = this.a;
        this.a = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int K(a96 a96Var);

    public abstract int N(a96 a96Var);

    public abstract void a();

    public abstract void c();

    public abstract void c0();

    public abstract void f();

    public abstract void f0();

    public final void g0(String str) throws JsonEncodingException {
        StringBuilder sbL = mg1.l(str, " at path ");
        sbL.append(i());
        throw new JsonEncodingException(sbL.toString());
    }

    public abstract void h();

    public final String i() {
        return pde.d(this.a, this.b, this.c, this.d);
    }

    public abstract boolean l();

    public final JsonDataException n0(Object obj, Object obj2) {
        if (obj == null) {
            return new JsonDataException("Expected " + obj2 + " but was null at path " + i());
        }
        return new JsonDataException("Expected " + obj2 + " but was " + obj + ", a " + obj.getClass().getName() + ", at path " + i());
    }

    public abstract boolean p();

    public abstract double s();

    public abstract int t();

    public abstract long u();

    public abstract void z();
}
