package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class g0c {
    public static final g0c a;
    public static final g0c b;
    public static final g0c c;
    public static final g0c d;
    public static final g0c e;
    public static final g0c f;
    public static final /* synthetic */ g0c[] g;

    static {
        g0c g0cVar = new g0c("IMAGE_CAPTURE", 0);
        a = g0cVar;
        g0c g0cVar2 = new g0c("PREVIEW", 1);
        b = g0cVar2;
        g0c g0cVar3 = new g0c("IMAGE_ANALYSIS", 2);
        c = g0cVar3;
        g0c g0cVar4 = new g0c("VIDEO_CAPTURE", 3);
        d = g0cVar4;
        g0c g0cVar5 = new g0c("STREAM_SHARING", 4);
        e = g0cVar5;
        g0c g0cVar6 = new g0c("METERING_REPEATING", 5);
        f = g0cVar6;
        g = new g0c[]{g0cVar, g0cVar2, g0cVar3, g0cVar4, g0cVar5, g0cVar6};
    }

    public static g0c valueOf(String str) {
        return (g0c) Enum.valueOf(g0c.class, str);
    }

    public static g0c[] values() {
        return (g0c[]) g.clone();
    }
}
