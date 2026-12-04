package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c8b {
    public static final c8b a;
    public static final c8b b;
    public static final /* synthetic */ c8b[] c;

    static {
        c8b c8bVar = new c8b("FEATURE_COMBINATION_TABLE", 0);
        a = c8bVar;
        c8b c8bVar2 = new c8b("CAPTURE_SESSION_TABLES", 1);
        b = c8bVar2;
        c = new c8b[]{c8bVar, c8bVar2};
    }

    public static c8b valueOf(String str) {
        return (c8b) Enum.valueOf(c8b.class, str);
    }

    public static c8b[] values() {
        return (c8b[]) c.clone();
    }
}
