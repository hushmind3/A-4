package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tb1 {
    public static final tb1 a;
    public static final tb1 b;
    public static final tb1 c;
    public static final tb1 d;
    public static final tb1 e;
    public static final /* synthetic */ tb1[] f;

    static {
        tb1 tb1Var = new tb1("UNKNOWN", 0);
        a = tb1Var;
        tb1 tb1Var2 = new tb1("INACTIVE", 1);
        b = tb1Var2;
        tb1 tb1Var3 = new tb1("METERING", 2);
        c = tb1Var3;
        tb1 tb1Var4 = new tb1("CONVERGED", 3);
        d = tb1Var4;
        tb1 tb1Var5 = new tb1("LOCKED", 4);
        e = tb1Var5;
        f = new tb1[]{tb1Var, tb1Var2, tb1Var3, tb1Var4, tb1Var5};
    }

    public static tb1 valueOf(String str) {
        return (tb1) Enum.valueOf(tb1.class, str);
    }

    public static tb1[] values() {
        return (tb1[]) f.clone();
    }
}
