package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class i2a {
    public static final i2a b;
    public final as5 a;

    static {
        z76 z76Var = new z76((char) 0, 14);
        z76Var.b = as5.s(1, 5);
        b = new i2a(z76Var);
    }

    public i2a(z76 z76Var) {
        this.a = (as5) z76Var.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof i2a) && this.a.equals(((i2a) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
