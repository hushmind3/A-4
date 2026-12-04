package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ig6 {
    public static final ig6 a;
    public static final ig6 b;
    public static final /* synthetic */ ig6[] c;

    static {
        ig6 ig6Var = new ig6("Ltr", 0);
        a = ig6Var;
        ig6 ig6Var2 = new ig6("Rtl", 1);
        b = ig6Var2;
        c = new ig6[]{ig6Var, ig6Var2};
    }

    public static ig6 valueOf(String str) {
        return (ig6) Enum.valueOf(ig6.class, str);
    }

    public static ig6[] values() {
        return (ig6[]) c.clone();
    }
}
