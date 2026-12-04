package defpackage;

import androidx.compose.runtime.Composer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i5e {
    public static final Object a = new Object();

    public static final int b(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final androidx.compose.runtime.internal.ComposableLambda c(Composer composer, int i, wf6 wf6Var) {
        androidx.compose.runtime.internal.ComposableLambda p03Var;
        f95 f95Var = (f95) composer;
        f95Var.c0(Integer.rotateLeft(i, 1), a);
        Object objS = f95Var.S();
        if (objS == h23.a) {
            p03Var = new androidx.compose.runtime.internal.ComposableLambdaImpl(i, true, wf6Var);
            f95Var.o0(p03Var);
        } else {
            objS.getClass();
            p03Var = (androidx.compose.runtime.internal.ComposableLambda) objS;
            ((androidx.compose.runtime.internal.ComposableLambdaImpl) p03Var).update(wf6Var);
        }
        f95Var.q(false);
        return p03Var;
    }

    public static final androidx.compose.runtime.internal.ComposableLambda d(eo eoVar) {
        return new androidx.compose.runtime.internal.ComposableLambdaImpl(960600693, true, eoVar);
    }

    public static final Object e(fba fbaVar, sba sbaVar) {
        Object objG = fbaVar.a.g(sbaVar);
        if (objG == null) {
            return null;
        }
        return objG;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final androidx.compose.runtime.internal.ComposableLambda g(int i, kotlin.Function<?> r75Var, Composer composer) {
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        if (objS == h23.a) {
            objS = new androidx.compose.runtime.internal.ComposableLambdaImpl(i, true, r75Var);
            f95Var.o0(objS);
        }
        androidx.compose.runtime.internal.ComposableLambda p03Var = (androidx.compose.runtime.internal.ComposableLambda) objS;
        ((androidx.compose.runtime.internal.ComposableLambdaImpl) p03Var).update(r75Var);
        return p03Var;
    }
}
