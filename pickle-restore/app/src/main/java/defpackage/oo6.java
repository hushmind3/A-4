package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class oo6 {
    public static final oo6 a;
    public static final oo6 b;
    public static final oo6 c;
    public static final oo6 d;
    public static final oo6 e;
    public static final oo6 f;
    public static final /* synthetic */ oo6[] g;

    static {
        oo6 oo6Var = new oo6("SUCCESS", 0);
        a = oo6Var;
        oo6 oo6Var2 = new oo6("CANCEL", 1);
        b = oo6Var2;
        oo6 oo6Var3 = new oo6("NETWORK_ERROR", 2);
        c = oo6Var3;
        oo6 oo6Var4 = new oo6("SERVER_ERROR", 3);
        d = oo6Var4;
        oo6 oo6Var5 = new oo6("AUTHENTICATION_AGENT_ERROR", 4);
        e = oo6Var5;
        oo6 oo6Var6 = new oo6("INTERNAL_ERROR", 5);
        f = oo6Var6;
        g = new oo6[]{oo6Var, oo6Var2, oo6Var3, oo6Var4, oo6Var5, oo6Var6};
    }

    public static oo6 valueOf(String str) {
        return (oo6) Enum.valueOf(oo6.class, str);
    }

    public static oo6[] values() {
        return (oo6[]) g.clone();
    }
}
