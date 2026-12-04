package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class h26 {
    public static final h26 a;
    public static final h26 b;
    public static final h26 c;
    public static final h26 d;
    public static final /* synthetic */ h26[] e;

    static {
        h26 h26Var = new h26("IGNORED", 0);
        a = h26Var;
        h26 h26Var2 = new h26("SCHEDULED", 1);
        b = h26Var2;
        h26 h26Var3 = new h26("DEFERRED", 2);
        c = h26Var3;
        h26 h26Var4 = new h26("IMMINENT", 3);
        d = h26Var4;
        e = new h26[]{h26Var, h26Var2, h26Var3, h26Var4};
    }

    public static h26 valueOf(String str) {
        return (h26) Enum.valueOf(h26.class, str);
    }

    public static h26[] values() {
        return (h26[]) e.clone();
    }
}
