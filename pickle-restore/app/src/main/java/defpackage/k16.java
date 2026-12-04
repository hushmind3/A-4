package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class k16 {
    public final int a;
    public final int b;
    public final nj6 c;

    public k16(int i, int i2, nj6 nj6Var) {
        this.a = i;
        this.b = i2;
        this.c = nj6Var;
        if (i < 0) {
            ju5.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        ju5.a("size should be > 0");
    }
}
