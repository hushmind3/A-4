package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class g43 {
    public static final g43 a;
    public static final g43 b;
    public static final g43 c;
    public static final g43 d;
    public static final /* synthetic */ g43[] e;

    static {
        g43 g43Var = new g43("ALWAYS_OVERRIDE", 0);
        a = g43Var;
        g43 g43Var2 = new g43("HIGH_PRIORITY_REQUIRED", 1);
        b = g43Var2;
        g43 g43Var3 = new g43("REQUIRED", 2);
        c = g43Var3;
        g43 g43Var4 = new g43("OPTIONAL", 3);
        d = g43Var4;
        e = new g43[]{g43Var, g43Var2, g43Var3, g43Var4};
    }

    public static g43 valueOf(String str) {
        return (g43) Enum.valueOf(g43.class, str);
    }

    public static g43[] values() {
        return (g43[]) e.clone();
    }
}
