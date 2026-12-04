package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qkd {
    public static final qkd a;
    public static final qkd b;
    public static final /* synthetic */ qkd[] c;

    static {
        qkd qkdVar = new qkd("UNARY", 0);
        a = qkdVar;
        qkd qkdVar2 = new qkd("CLIENT_STREAMING", 1);
        qkd qkdVar3 = new qkd("SERVER_STREAMING", 2);
        b = qkdVar3;
        c = new qkd[]{qkdVar, qkdVar2, qkdVar3, new qkd("BIDI_STREAMING", 3), new qkd("UNKNOWN", 4)};
    }

    public static qkd[] values() {
        return (qkd[]) c.clone();
    }
}
