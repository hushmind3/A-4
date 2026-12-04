package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class r95 implements bi7 {
    public static final r95 b = new r95(0);
    public final /* synthetic */ int a;

    public /* synthetic */ r95(int i) {
        this.a = i;
    }

    @Override // defpackage.bi7
    public final y49 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!e.class.isAssignableFrom(cls)) {
                    in3.n("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (y49) e.g(cls.asSubclass(e.class)).f(3);
                } catch (Exception e) {
                    aw7.p("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.bi7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return e.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
