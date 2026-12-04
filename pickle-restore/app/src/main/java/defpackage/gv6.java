package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public enum gv6 implements cx5 {
    UNKNOWN(0),
    CAMERA(1),
    MICROPHONE(2),
    SCREEN_SHARE(3),
    SCREEN_SHARE_AUDIO(4),
    UNRECOGNIZED(-1);

    public final int a;

    gv6(int i) {
        this.a = i;
    }

    public static gv6 b(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return CAMERA;
        }
        if (i == 2) {
            return MICROPHONE;
        }
        if (i == 3) {
            return SCREEN_SHARE;
        }
        if (i != 4) {
            return null;
        }
        return SCREEN_SHARE_AUDIO;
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
