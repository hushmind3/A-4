package defpackage;

import androidx.datastore.preferences.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class s95 implements ci7 {
    public static final s95 b = new s95(0);
    public final /* synthetic */ int a;

    public /* synthetic */ s95(int i) {
        this.a = i;
    }

    @Override // defpackage.ci7
    public final z49 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!f.class.isAssignableFrom(cls)) {
                    in3.n("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (z49) f.d(cls.asSubclass(f.class)).c(3);
                } catch (Exception e) {
                    aw7.p("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.ci7
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return f.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
