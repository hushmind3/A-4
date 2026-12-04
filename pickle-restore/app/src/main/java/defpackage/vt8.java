package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class vt8 {
    public static final vt8 a;
    public static final vt8 b;
    public static final vt8 c;
    public static final vt8 d;
    public static final /* synthetic */ vt8[] e;

    static {
        vt8 vt8Var = new vt8("IMMEDIATE", 0);
        a = vt8Var;
        vt8 vt8Var2 = new vt8("HIGH", 1);
        b = vt8Var2;
        vt8 vt8Var3 = new vt8("NORMAL", 2);
        c = vt8Var3;
        vt8 vt8Var4 = new vt8("LOW", 3);
        d = vt8Var4;
        e = new vt8[]{vt8Var, vt8Var2, vt8Var3, vt8Var4};
    }

    public static vt8 valueOf(String str) {
        return (vt8) Enum.valueOf(vt8.class, str);
    }

    public static vt8[] values() {
        return (vt8[]) e.clone();
    }
}
