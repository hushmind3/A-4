package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class a72 {
    public static final a72 a;
    public static final a72 b;
    public static final a72 c;
    public static final /* synthetic */ a72[] d;

    static {
        a72 a72Var = new a72("TOP", 0);
        a = a72Var;
        a72 a72Var2 = new a72("CENTER", 1);
        b = a72Var2;
        a72 a72Var3 = new a72("BOUNDS_BOTTOM", 2);
        c = a72Var3;
        d = new a72[]{a72Var, a72Var2, a72Var3};
    }

    public static a72 valueOf(String str) {
        return (a72) Enum.valueOf(a72.class, str);
    }

    public static a72[] values() {
        return (a72[]) d.clone();
    }
}
