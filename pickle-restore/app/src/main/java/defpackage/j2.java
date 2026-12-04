package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class j2 {
    public static final j2 d = new j2();
    public final Runnable a;
    public final Executor b;
    public j2 c;

    public j2() {
        this.a = null;
        this.b = null;
    }

    public j2(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}
