package defpackage;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutinesInternalError;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g54 extends veb {
    public int c;

    public g54(int i) {
        super(0L, false);
        this.c = i;
    }

    public abstract kotlin.coroutines.Continuation<Object> c();

    public Throwable d(Object obj) {
        ez2 ez2Var = obj instanceof ez2 ? (ez2) obj : null;
        if (ez2Var != null) {
            return ez2Var.a;
        }
        return null;
    }

    public final void h(Throwable th) {
        xye.d(c().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            kotlin.coroutines.Continuation<Object> lc3VarC = c();
            lc3VarC.getClass();
            e54 e54Var = (e54) lc3VarC;
            mc3 mc3Var = e54Var.e;
            Object obj = e54Var.g;
            kotlin.coroutines.CoroutineContext context = mc3Var.getContext();
            Object objE = g2f.e(context, obj);
            s66 s66Var = null;
            cxb cxbVarK = objE != g2f.a ? oye.k(mc3Var, context, objE) : null;
            try {
                kotlin.coroutines.CoroutineContext context2 = mc3Var.getContext();
                Object objI = i();
                Throwable thD = d(objI);
                if (thD == null) {
                    int i = this.c;
                    boolean z = true;
                    if (i != 1 && i != 2) {
                        z = false;
                    }
                    if (z) {
                        s66Var = (s66) context2.get(iue.f);
                    }
                }
                if (s66Var != null && !s66Var.isActive()) {
                    CancellationException cancellationException = s66Var.getCancellationException();
                    b(cancellationException);
                    mc3Var.resumeWith(ac5.b(cancellationException));
                } else if (thD != null) {
                    mc3Var.resumeWith(new ce9(thD));
                } else {
                    mc3Var.resumeWith(f(objI));
                }
            } finally {
                if (cxbVarK == null || cxbVarK.k0()) {
                    g2f.c(context, objE);
                }
            }
        } catch (DispatchException e) {
            xye.d(c().getContext(), e.a);
        } catch (Throwable th) {
            h(th);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object f(Object obj) {
        return obj;
    }
}
