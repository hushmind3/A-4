package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class lv8 {
    public static final lv8 a;
    public static final lv8 b;
    public static final /* synthetic */ lv8[] c;

    static {
        lv8 lv8Var = new lv8("CAMERA", 0);
        a = lv8Var;
        lv8 lv8Var2 = new lv8("LIBRARY", 1);
        b = lv8Var2;
        c = new lv8[]{lv8Var, lv8Var2};
    }

    public static lv8 valueOf(String str) {
        return (lv8) Enum.valueOf(lv8.class, str);
    }

    public static lv8[] values() {
        return (lv8[]) c.clone();
    }
}
