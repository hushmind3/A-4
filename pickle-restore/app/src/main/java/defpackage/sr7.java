package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class sr7 {
    public static final sr7 a;
    public static final sr7 b;
    public static final sr7 c;
    public static final /* synthetic */ sr7[] d;

    static {
        sr7 sr7Var = new sr7("Default", 0);
        a = sr7Var;
        sr7 sr7Var2 = new sr7("UserInput", 1);
        b = sr7Var2;
        sr7 sr7Var3 = new sr7("PreventUserInput", 2);
        c = sr7Var3;
        d = new sr7[]{sr7Var, sr7Var2, sr7Var3};
    }

    public static sr7 valueOf(String str) {
        return (sr7) Enum.valueOf(sr7.class, str);
    }

    public static sr7[] values() {
        return (sr7[]) d.clone();
    }
}
