package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zm implements af5 {
    public final vk a;
    public final Object b = new Object();
    public boolean c;
    public final xm d;

    public zm(vk vkVar) {
        this.a = vkVar;
        xm xmVar = new xm();
        this.d = xmVar;
        if (vkVar.isAttachedToWindow()) {
            Context context = vkVar.getContext();
            if (!this.c) {
                context.getApplicationContext().registerComponentCallbacks(xmVar);
                this.c = true;
            }
        }
        vkVar.addOnAttachStateChangeListener(new ym(this, 0));
    }

    @Override // defpackage.af5
    public final void a(df5 df5Var) {
        synchronized (this.b) {
            if (!df5Var.s) {
                df5Var.s = true;
                df5Var.b();
            }
        }
    }

    @Override // defpackage.af5
    public final df5 b() {
        df5 df5Var;
        synchronized (this.b) {
            this.a.getUniqueDrawingId();
            df5Var = new df5(new hf5());
        }
        return df5Var;
    }
}
