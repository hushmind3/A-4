package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface f7b {
    default y6b d(byte[] bArr, int i, int i2) {
        pr5 pr5VarO = tr5.o();
        l(bArr, 0, i2, e7b.c, new m65(pr5VarO, 26));
        return new sh3(pr5VarO.g());
    }

    void l(byte[] bArr, int i, int i2, e7b e7bVar, na3 na3Var);

    default void reset() {
    }
}
