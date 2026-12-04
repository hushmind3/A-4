package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public enum hv6 implements cx5 {
    AUDIO(0),
    VIDEO(1),
    DATA(2),
    UNRECOGNIZED(-1);

    public final int a;

    hv6(int i) {
        this.a = i;
    }

    @Override // defpackage.cx5
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.a;
        }
        in3.n("Can't get the number of an unknown enum value.");
        return 0;
    }
}
