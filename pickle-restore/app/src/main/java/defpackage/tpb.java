package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class tpb {
    public static final /* synthetic */ hn4 X;
    public static final ub6 a;
    public static final tpb b;
    public static final tpb c;
    public static final tpb d;
    public static final tpb e;
    public static final tpb f;
    public static final /* synthetic */ tpb[] g;

    static {
        tpb tpbVar = new tpb("UNKNOWN", 0);
        b = tpbVar;
        tpb tpbVar2 = new tpb("CAMERA", 1);
        c = tpbVar2;
        tpb tpbVar3 = new tpb("MICROPHONE", 2);
        d = tpbVar3;
        tpb tpbVar4 = new tpb("SCREEN_SHARE", 3);
        e = tpbVar4;
        tpb tpbVar5 = new tpb("SCREEN_SHARE_AUDIO", 4);
        f = tpbVar5;
        tpb[] tpbVarArr = {tpbVar, tpbVar2, tpbVar3, tpbVar4, tpbVar5};
        g = tpbVarArr;
        X = new hn4(tpbVarArr);
        a = new ub6(13);
    }

    public static tpb valueOf(String str) {
        return (tpb) Enum.valueOf(tpb.class, str);
    }

    public static tpb[] values() {
        return (tpb[]) g.clone();
    }

    public final gv6 a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return gv6.UNKNOWN;
        }
        if (iOrdinal == 1) {
            return gv6.CAMERA;
        }
        if (iOrdinal == 2) {
            return gv6.MICROPHONE;
        }
        if (iOrdinal == 3) {
            return gv6.SCREEN_SHARE;
        }
        if (iOrdinal == 4) {
            return gv6.SCREEN_SHARE_AUDIO;
        }
        d21.g();
        return null;
    }
}
