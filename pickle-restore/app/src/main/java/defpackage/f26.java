package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class f26 {
    public static final f26 a;
    public static final f26 b;
    public static final f26 c;
    public static final f26 d;
    public static final /* synthetic */ f26[] e;

    static {
        f26 f26Var = new f26("LookaheadMeasurement", 0);
        a = f26Var;
        f26 f26Var2 = new f26("LookaheadPlacement", 1);
        b = f26Var2;
        f26 f26Var3 = new f26("Measurement", 2);
        c = f26Var3;
        f26 f26Var4 = new f26("Placement", 3);
        d = f26Var4;
        e = new f26[]{f26Var, f26Var2, f26Var3, f26Var4};
    }

    public static f26 valueOf(String str) {
        return (f26) Enum.valueOf(f26.class, str);
    }

    public static f26[] values() {
        return (f26[]) e.clone();
    }
}
