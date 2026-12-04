package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bf implements gh3 {
    public static final bf c;
    public static final bf d;
    public static final bf e;
    public static final bf f;
    public static final bf g;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i = 0;
        c = new bf("TINK", i);
        d = new bf("CRUNCHY", i);
        e = new bf("NO_PREFIX", i);
        int i2 = 1;
        f = new bf("FLAT", i2);
        g = new bf("HALF_OPENED", i2);
    }

    public bf(String str) {
        this.a = 2;
        str.getClass();
        this.b = str;
    }

    @Override // defpackage.gh3
    public String a() {
        return this.b;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 5:
                return qz3.l(new StringBuilder("<"), this.b, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ bf(String str, int i) {
        this.a = i;
        this.b = str;
    }
}
