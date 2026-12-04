package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yda implements zda {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final zda b;

    public yda(zda zdaVar) {
        this.b = zdaVar;
    }

    @Override // defpackage.zda
    public final void a(bea beaVar) {
        if (this.a.get()) {
            return;
        }
        this.b.a(beaVar);
    }

    public final void b() {
        this.a.set(true);
    }
}
