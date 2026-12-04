package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ym6 {
    public static final ym6 a;
    public static final ym6 b;
    public static final ym6 c;
    public static final ym6 d;
    public static final ym6 e;
    public static final /* synthetic */ ym6[] f;

    static {
        ym6 ym6Var = new ym6("DESTROYED", 0);
        a = ym6Var;
        ym6 ym6Var2 = new ym6("INITIALIZED", 1);
        b = ym6Var2;
        ym6 ym6Var3 = new ym6("CREATED", 2);
        c = ym6Var3;
        ym6 ym6Var4 = new ym6("STARTED", 3);
        d = ym6Var4;
        ym6 ym6Var5 = new ym6("RESUMED", 4);
        e = ym6Var5;
        f = new ym6[]{ym6Var, ym6Var2, ym6Var3, ym6Var4, ym6Var5};
    }

    public static ym6 valueOf(String str) {
        return (ym6) Enum.valueOf(ym6.class, str);
    }

    public static ym6[] values() {
        return (ym6[]) f.clone();
    }

    public final boolean a(ym6 ym6Var) {
        return compareTo(ym6Var) >= 0;
    }
}
