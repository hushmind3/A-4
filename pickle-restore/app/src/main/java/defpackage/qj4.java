package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class qj4 implements ts5 {
    public final boolean a;

    public qj4(boolean z) {
        this.a = z;
    }

    @Override // defpackage.ts5
    public final mz7 c() {
        return null;
    }

    @Override // defpackage.ts5
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        return qz3.l(new StringBuilder("Empty{"), this.a ? "Active" : "New", '}');
    }
}
