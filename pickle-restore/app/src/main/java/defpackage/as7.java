package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class as7 implements nh1, vac {
    public final oh1 a;
    public final /* synthetic */ bs7 b;

    public as7(bs7 bs7Var, oh1 oh1Var) {
        this.b = bs7Var;
        this.a = oh1Var;
    }

    @Override // defpackage.vac
    public final void a(y8a y8aVar, int i) {
        this.a.a(y8aVar, i);
    }

    @Override // defpackage.nh1
    public final bf e(Object obj, Function3 function3) {
        bs7 bs7Var = this.b;
        k11 k11Var = new k11(bs7Var, this);
        bf bfVarF = this.a.F((kxb) obj, k11Var);
        if (bfVarF != null) {
            bs7.i.set(bs7Var, null);
        }
        return bfVarF;
    }

    @Override // defpackage.nh1
    public final void g(Function1 function1, Object obj) {
        this.a.g(function1, (kxb) obj);
    }

    @Override // defpackage.lc3
    public final kotlin.coroutines.CoroutineContext getContext() {
        return this.a.e;
    }

    @Override // defpackage.nh1
    public final boolean isActive() {
        return this.a.t() instanceof c08;
    }

    @Override // defpackage.nh1
    public final void k(Object obj, Function3 function3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = bs7.i;
        bs7 bs7Var = this.b;
        atomicReferenceFieldUpdater.set(bs7Var, null);
        im7 im7Var = new im7(2, bs7Var, this);
        this.a.g(im7Var, (kxb) obj);
    }

    @Override // defpackage.nh1
    public final boolean n(Throwable th) {
        return this.a.n(th);
    }

    @Override // defpackage.nh1
    public final void r(Object obj) {
        this.a.r(obj);
    }

    @Override // defpackage.lc3
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
