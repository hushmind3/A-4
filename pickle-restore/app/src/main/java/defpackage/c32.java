package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c32 {
    public static final c32 a;
    public static final c32 b;
    public static final c32 c;
    public static final /* synthetic */ c32[] d;

    static {
        c32 c32Var = new c32("PRESERVED", 0);
        a = c32Var;
        c32 c32Var2 = new c32("SOFT", 1);
        b = c32Var2;
        c32 c32Var3 = new c32("SEPARATE_BLOCKS", 2);
        c = c32Var3;
        d = new c32[]{c32Var, c32Var2, c32Var3};
    }

    public static c32 valueOf(String str) {
        return (c32) Enum.valueOf(c32.class, str);
    }

    public static c32[] values() {
        return (c32[]) d.clone();
    }
}
