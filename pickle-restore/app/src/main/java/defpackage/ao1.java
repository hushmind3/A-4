package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ao1 extends bo1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(ao1.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final yn1 d;
    public final boolean e;

    public /* synthetic */ ao1(yn1 yn1Var, boolean z) {
        this(yn1Var, z, tj4.a, -3, j11.a);
    }

    @Override // defpackage.bo1, defpackage.jz4
    public final Object collect(kotlinx.coroutines.flow.FlowCollector<Object> mz4Var, kotlin.coroutines.Continuation lc3Var) {
        int i = this.b;
        af3 af3Var = af3.a;
        if (i == -3) {
            boolean z = this.e;
            if (z && f.getAndSet(this, 1) == 1) {
                in3.j("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objC = k7f.c(mz4Var, this.d, z, lc3Var);
            if (objC == af3Var) {
                return objC;
            }
        } else {
            Object objCollect = super.collect(mz4Var, lc3Var);
            if (objCollect == af3Var) {
                return objCollect;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    @Override // defpackage.bo1
    public final String g() {
        return "channel=" + this.d;
    }

    @Override // defpackage.bo1
    public final Object h(qu8 qu8Var, kotlin.coroutines.Continuation lc3Var) throws Throwable {
        Object objC = k7f.c(new fca(qu8Var), this.d, this.e, lc3Var);
        return objC == af3.a ? objC : kotlin.Unit.INSTANCE;
    }

    @Override // defpackage.bo1
    public final bo1 i(kotlin.coroutines.CoroutineContext ne3Var, int i, j11 j11Var) {
        return new ao1(this.d, this.e, ne3Var, i, j11Var);
    }

    @Override // defpackage.bo1
    public final jz4 j() {
        return new ao1(this.d, this.e);
    }

    @Override // defpackage.bo1
    public final yn1 k(kotlinx.coroutines.CoroutineScope ye3Var) {
        if (!this.e || f.getAndSet(this, 1) != 1) {
            return this.b == -3 ? this.d : super.k(ye3Var);
        }
        in3.j("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public ao1(yn1 yn1Var, boolean z, kotlin.coroutines.CoroutineContext ne3Var, int i, j11 j11Var) {
        super(ne3Var, i, j11Var);
        this.d = yn1Var;
        this.e = z;
    }
}
