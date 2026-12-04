package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class cd9 {
    public static final cd9 a;
    public static final cd9 b;
    public static final /* synthetic */ cd9[] c;

    static {
        cd9 cd9Var = new cd9("Ltr", 0);
        a = cd9Var;
        cd9 cd9Var2 = new cd9("Rtl", 1);
        b = cd9Var2;
        c = new cd9[]{cd9Var, cd9Var2};
    }

    public static cd9 valueOf(String str) {
        return (cd9) Enum.valueOf(cd9.class, str);
    }

    public static cd9[] values() {
        return (cd9[]) c.clone();
    }
}
