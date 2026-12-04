package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ye1 {
    public static final ye1 a;
    public static final ye1 b;
    public static final ye1 c;
    public static final /* synthetic */ ye1[] d;

    static {
        ye1 ye1Var = new ye1("CAMERA", 0);
        a = ye1Var;
        ye1 ye1Var2 = new ye1("SCOPE", 1);
        b = ye1Var2;
        ye1 ye1Var3 = new ye1("THREAD", 2);
        c = ye1Var3;
        d = new ye1[]{ye1Var, ye1Var2, ye1Var3};
    }

    public static ye1 valueOf(String str) {
        return (ye1) Enum.valueOf(ye1.class, str);
    }

    public static ye1[] values() {
        return (ye1[]) d.clone();
    }
}
