package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class gt5 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof gt5) {
            return this.a == ((gt5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return x7b.m(')', this.a, "IndirectPointerEventPrimaryDirectionalMotionAxis(value=");
    }
}
