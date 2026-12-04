package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bw1 {
    public static final bw1 a;
    public static final bw1 b;
    public static final bw1 c;
    public static final bw1 d;
    public static final /* synthetic */ bw1[] e;

    static {
        bw1 bw1Var = new bw1("IDLE", 0);
        a = bw1Var;
        bw1 bw1Var2 = new bw1("RUNNING", 1);
        b = bw1Var2;
        bw1 bw1Var3 = new bw1("DENIED", 2);
        c = bw1Var3;
        bw1 bw1Var4 = new bw1("UNAVAILABLE", 3);
        d = bw1Var4;
        e = new bw1[]{bw1Var, bw1Var2, bw1Var3, bw1Var4};
    }

    public static bw1 valueOf(String str) {
        return (bw1) Enum.valueOf(bw1.class, str);
    }

    public static bw1[] values() {
        return (bw1[]) e.clone();
    }
}
