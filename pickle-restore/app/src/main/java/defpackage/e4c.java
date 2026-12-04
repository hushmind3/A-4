package defpackage;

import io.jsonwebtoken.JwtParser;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class e4c implements Comparable {
    public static final e4c f;
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final kab e = new kab(new o1a(this, 22));

    static {
        new e4c(0, 0, 0, "");
        f = new e4c(0, 1, 0, "");
        new e4c(1, 0, 0, "");
    }

    public e4c(int i, int i2, int i3, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        e4c e4cVar = (e4c) obj;
        e4cVar.getClass();
        Object value = this.e.getValue();
        value.getClass();
        Object value2 = e4cVar.e.getValue();
        value2.getClass();
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e4c)) {
            return false;
        }
        e4c e4cVar = (e4c) obj;
        return this.a == e4cVar.a && this.b == e4cVar.b && this.c == e4cVar.c;
    }

    public final int hashCode() {
        return ((((527 + this.a) * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        String str = this.d;
        String strConcat = !d4b.P(str) ? "-".concat(str) : "";
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(JwtParser.SEPARATOR_CHAR);
        sb.append(this.b);
        sb.append(JwtParser.SEPARATOR_CHAR);
        return ig0.h(this.c, strConcat, sb);
    }
}
