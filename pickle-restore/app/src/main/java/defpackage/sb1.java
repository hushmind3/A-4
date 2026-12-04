package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class sb1 {
    public static final /* synthetic */ sb1[] X;
    public static final sb1 a;
    public static final sb1 b;
    public static final sb1 c;
    public static final sb1 d;
    public static final sb1 e;
    public static final sb1 f;
    public static final sb1 g;

    static {
        sb1 sb1Var = new sb1("UNKNOWN", 0);
        a = sb1Var;
        sb1 sb1Var2 = new sb1("INACTIVE", 1);
        b = sb1Var2;
        sb1 sb1Var3 = new sb1("SCANNING", 2);
        c = sb1Var3;
        sb1 sb1Var4 = new sb1("PASSIVE_FOCUSED", 3);
        d = sb1Var4;
        sb1 sb1Var5 = new sb1("PASSIVE_NOT_FOCUSED", 4);
        e = sb1Var5;
        sb1 sb1Var6 = new sb1("LOCKED_FOCUSED", 5);
        f = sb1Var6;
        sb1 sb1Var7 = new sb1("LOCKED_NOT_FOCUSED", 6);
        g = sb1Var7;
        X = new sb1[]{sb1Var, sb1Var2, sb1Var3, sb1Var4, sb1Var5, sb1Var6, sb1Var7};
    }

    public static sb1 valueOf(String str) {
        return (sb1) Enum.valueOf(sb1.class, str);
    }

    public static sb1[] values() {
        return (sb1[]) X.clone();
    }
}
