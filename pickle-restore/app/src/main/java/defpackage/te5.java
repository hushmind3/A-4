package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class te5 extends ye5 {
    public final int b;
    public final boolean c;

    public te5(int i, boolean z) {
        super("GRAPH_ERROR");
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.ye5
    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        sb.append("(cameraError=");
        sb.append((Object) fd1.a(this.b));
        sb.append(", willAttemptRetry=");
        return by8.o(sb, this.c, ')');
    }
}
