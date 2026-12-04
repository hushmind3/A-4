package defpackage;

import com.squareup.moshi.JsonDataException;
import java.io.Closeable;
import java.io.Flushable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ba6 implements Closeable, Flushable {
    public boolean X;
    public String e;
    public boolean f;
    public boolean g;
    public int a = 0;
    public int[] b = new int[32];
    public String[] c = new String[32];
    public int[] d = new int[32];
    public int Y = -1;

    public abstract ba6 B(double d);

    public abstract ba6 C(long j);

    public abstract ba6 D(Float f);

    public abstract ba6 J(String str);

    public abstract ba6 K(boolean z);

    public abstract ba6 a();

    public abstract ba6 c();

    public final void f() {
        int i = this.a;
        int[] iArr = this.b;
        if (i != iArr.length) {
            return;
        }
        if (i == 256) {
            throw new JsonDataException("Nesting too deep at " + l() + ": circular reference?");
        }
        this.b = Arrays.copyOf(iArr, iArr.length * 2);
        String[] strArr = this.c;
        this.c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        int[] iArr2 = this.d;
        this.d = Arrays.copyOf(iArr2, iArr2.length * 2);
        if (this instanceof aa6) {
            aa6 aa6Var = (aa6) this;
            Object[] objArr = aa6Var.Z;
            aa6Var.Z = Arrays.copyOf(objArr, objArr.length * 2);
        }
    }

    public abstract ba6 h();

    public abstract ba6 i();

    public final String l() {
        return pde.d(this.a, this.b, this.c, this.d);
    }

    public abstract ba6 p(String str);

    public abstract ba6 s();

    public final int t() {
        int i = this.a;
        if (i != 0) {
            return this.b[i - 1];
        }
        in3.j("JsonWriter is closed.");
        return 0;
    }

    public final void u(int i) {
        int[] iArr = this.b;
        int i2 = this.a;
        this.a = i2 + 1;
        iArr[i2] = i;
    }

    public void z(String str) {
        if (str.isEmpty()) {
            str = null;
        }
        this.e = str;
    }
}
