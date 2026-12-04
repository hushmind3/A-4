package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class d8b {
    public static final d8b a;
    public static final d8b b;
    public static final d8b c;
    public static final d8b d;
    public static final d8b e;
    public static final /* synthetic */ d8b[] f;

    static {
        d8b d8bVar = new d8b("PRIV", 0);
        a = d8bVar;
        d8b d8bVar2 = new d8b("YUV", 1);
        b = d8bVar2;
        d8b d8bVar3 = new d8b("JPEG", 2);
        c = d8bVar3;
        d8b d8bVar4 = new d8b("JPEG_R", 3);
        d = d8bVar4;
        d8b d8bVar5 = new d8b("RAW", 4);
        e = d8bVar5;
        f = new d8b[]{d8bVar, d8bVar2, d8bVar3, d8bVar4, d8bVar5};
    }

    public static d8b valueOf(String str) {
        return (d8b) Enum.valueOf(d8b.class, str);
    }

    public static d8b[] values() {
        return (d8b[]) f.clone();
    }
}
