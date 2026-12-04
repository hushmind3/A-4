package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c78 {
    public static final wn6 e = new wn6(4);
    public final Object a;
    public final b78 b;
    public final String c;
    public volatile byte[] d;

    public c78(String str, Object obj, b78 b78Var) {
        if (TextUtils.isEmpty(str)) {
            in3.n("Must not be null or empty");
            throw null;
        }
        this.c = str;
        this.a = obj;
        this.b = b78Var;
    }

    public static c78 a(Object obj, String str) {
        return new c78(str, obj, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c78) {
            return this.c.equals(((c78) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return ig0.l(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
