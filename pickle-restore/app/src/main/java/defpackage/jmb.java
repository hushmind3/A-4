package defpackage;

import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jmb {
    public final kotlinx.coroutines.CoroutineScope a;
    public final kotlinx.coroutines.CoroutineScope b;
    public final pe3 c;
    public final pe3 d;
    public final Executor e;
    public final pe3 f;
    public final kab g;
    public final kab h;

    public jmb(kotlinx.coroutines.CoroutineScope ye3Var, kotlinx.coroutines.CoroutineScope ye3Var2, Executor executor, pe3 pe3Var, Executor executor2, pe3 pe3Var2, Executor executor3, pe3 pe3Var3, kotlin.jvm.functions.Function0<Object> b75Var, uha uhaVar) {
        ye3Var.getClass();
        ye3Var2.getClass();
        this.a = ye3Var;
        this.b = ye3Var2;
        this.c = pe3Var;
        this.d = pe3Var2;
        this.e = executor3;
        this.f = pe3Var3;
        this.g = new kab(new zv8(4, b75Var));
        this.h = new kab(new o1a(uhaVar, 18));
    }

    public final Handler a() {
        return (Handler) this.g.getValue();
    }

    public final Object b(long j, Function1 function1) {
        try {
            return tce.d(this.c, new se0(this, function1, j, (kotlin.coroutines.Continuation<Object>) null, 8));
        } catch (InterruptedException e) {
            Log.i("CXCP", "runBlockingCheckedOrNull cancelled by thread interruption", e);
            return null;
        }
    }
}
