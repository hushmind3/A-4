package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public enum spb {
    AUDIO("audio"),
    VIDEO("video"),
    UNRECOGNIZED("unrecognized");

    public static final tb6 b = new tb6(13);
    public final String a;

    spb(String str) {
        this.a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
