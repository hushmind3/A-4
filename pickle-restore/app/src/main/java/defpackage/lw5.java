package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class lw5 extends jw5 {
    public static final lw5 d = new lw5(1, 0, 1);

    @Override // defpackage.jw5
    public final boolean equals(Object obj) {
        if (!(obj instanceof lw5)) {
            return false;
        }
        if (isEmpty() && ((lw5) obj).isEmpty()) {
            return true;
        }
        lw5 lw5Var = (lw5) obj;
        return this.a == lw5Var.a && this.b == lw5Var.b;
    }

    @Override // defpackage.jw5
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    @Override // defpackage.jw5
    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // defpackage.jw5
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
