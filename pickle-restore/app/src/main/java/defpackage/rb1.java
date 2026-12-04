package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class rb1 {
    public static final rb1 a;
    public static final rb1 b;
    public static final rb1 c;
    public static final rb1 d;
    public static final rb1 e;
    public static final rb1 f;
    public static final /* synthetic */ rb1[] g;

    static {
        rb1 rb1Var = new rb1("UNKNOWN", 0);
        a = rb1Var;
        rb1 rb1Var2 = new rb1("INACTIVE", 1);
        b = rb1Var2;
        rb1 rb1Var3 = new rb1("SEARCHING", 2);
        c = rb1Var3;
        rb1 rb1Var4 = new rb1("FLASH_REQUIRED", 3);
        d = rb1Var4;
        rb1 rb1Var5 = new rb1("CONVERGED", 4);
        e = rb1Var5;
        rb1 rb1Var6 = new rb1("LOCKED", 5);
        f = rb1Var6;
        g = new rb1[]{rb1Var, rb1Var2, rb1Var3, rb1Var4, rb1Var5, rb1Var6};
    }

    public static rb1 valueOf(String str) {
        return (rb1) Enum.valueOf(rb1.class, str);
    }

    public static rb1[] values() {
        return (rb1[]) g.clone();
    }
}
