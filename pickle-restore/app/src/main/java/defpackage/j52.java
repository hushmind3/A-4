package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class j52 {
    public static final j52 a;
    public static final j52 b;
    public static final j52 c;
    public static final /* synthetic */ j52[] d;

    static {
        j52 j52Var = new j52("BUBBLE", 0);
        a = j52Var;
        j52 j52Var2 = new j52("DOCUMENT", 1);
        b = j52Var2;
        j52 j52Var3 = new j52("CARD", 2);
        c = j52Var3;
        d = new j52[]{j52Var, j52Var2, j52Var3};
    }

    public static j52 valueOf(String str) {
        return (j52) Enum.valueOf(j52.class, str);
    }

    public static j52[] values() {
        return (j52[]) d.clone();
    }
}
