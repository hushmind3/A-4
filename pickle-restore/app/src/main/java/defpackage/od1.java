package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class od1 {
    public static final od1 a;
    public static final /* synthetic */ od1[] b;

    static {
        od1 od1Var = new od1("AT_LEAST", 0);
        a = od1Var;
        b = new od1[]{od1Var, new od1("EXACT", 1)};
    }

    public static od1 valueOf(String str) {
        return (od1) Enum.valueOf(od1.class, str);
    }

    public static od1[] values() {
        return (od1[]) b.clone();
    }
}
