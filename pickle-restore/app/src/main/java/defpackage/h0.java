package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {
    public abstract p0 a();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            return a().equals(((h0) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }
}
