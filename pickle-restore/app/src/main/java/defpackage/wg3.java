package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wg3 {
    public static final wg3 a;
    public static final wg3 b;
    public static final wg3 c;
    public static final /* synthetic */ wg3[] d;

    static {
        wg3 wg3Var = new wg3("CROSSED", 0);
        a = wg3Var;
        wg3 wg3Var2 = new wg3("NOT_CROSSED", 1);
        b = wg3Var2;
        wg3 wg3Var3 = new wg3("COLLAPSED", 2);
        c = wg3Var3;
        d = new wg3[]{wg3Var, wg3Var2, wg3Var3};
    }

    public static wg3 valueOf(String str) {
        return (wg3) Enum.valueOf(wg3.class, str);
    }

    public static wg3[] values() {
        return (wg3[]) d.clone();
    }
}
