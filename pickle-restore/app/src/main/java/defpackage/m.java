package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final m d = new m("aimer128f", 128);
    public static final m e = new m("aimer192f", 192);
    public static final m f = new m("aimer256f", 256);
    public static final m g = new m("aimer128s", 128);
    public static final m h = new m("aimer192s", 192);
    public static final m i = new m("aimer256s", 256);
    public final String a;
    public final int b;
    public final int c;

    public m(String str, int i2) {
        this.a = str;
        int i3 = i2 / 8;
        int i4 = i3 * 2;
        this.b = i4;
        this.c = i4 + i3;
        if (i2 == 128 || i2 == 192 || i2 == 256) {
            return;
        }
        in3.n(by8.j(i2, "unknown security bits: "));
        throw null;
    }
}
