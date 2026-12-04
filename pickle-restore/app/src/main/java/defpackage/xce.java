package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xce {
    public static t66 a() {
        return new t66(null);
    }

    public static final kotlinx.serialization.KSerializer b(KSerializer kSerializer, KSerializer kSerializer2) {
        kSerializer.getClass();
        kSerializer2.getClass();
        return kotlinx.serialization.builtins.BuiltinSerializersKt.MapSerializer(kSerializer, kSerializer2);
    }

    public static final void c(kotlin.coroutines.CoroutineContext ne3Var, CancellationException cancellationException) {
        s66 s66Var = (s66) ne3Var.get(iue.f);
        if (s66Var != null) {
            s66Var.cancel(cancellationException);
        }
    }

    public static final Object d(s66 s66Var, h9b h9bVar) {
        s66Var.cancel(null);
        Object objJoin = s66Var.join(h9bVar);
        return objJoin == af3.a ? objJoin : kotlin.Unit.INSTANCE;
    }

    public static final androidx.compose.runtime.MutableState<Object> e(jz4 jz4Var, Object obj, Composer composer, int i, int i2) {
        f95 f95Var = (f95) composer;
        tj4 tj4Var = tj4.a;
        boolean zI = f95Var.i(tj4Var) | f95Var.i(jz4Var);
        Object objS = f95Var.S();
        kotlin.coroutines.Continuation lc3Var = null;
        aj5 aj5Var = h23.a;
        if (zI || objS == aj5Var) {
            objS = new v09(tj4Var, jz4Var, lc3Var, 16);
            f95Var.o0(objS);
        }
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = (kotlin.jvm.functions.Function2<Object, Object, Object>) objS;
        Object objS2 = f95Var.S();
        if (objS2 == aj5Var) {
            objS2 = j.f(obj);
            f95Var.o0(objS2);
        }
        androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) objS2;
        boolean zI2 = f95Var.i(q75Var);
        Object objS3 = f95Var.S();
        if (zI2 || objS3 == aj5Var) {
            objS3 = new mra(q75Var, lr7Var, lc3Var, 2);
            f95Var.o0(objS3);
        }
        jee.f(jz4Var, tj4Var, (kotlin.jvm.functions.Function2<Object, Object, Object>) objS3, f95Var);
        return lr7Var;
    }

    public static final androidx.compose.runtime.MutableState<Object> f(s0b s0bVar, Composer composer, int i) {
        return e(s0bVar, s0bVar.getValue(), composer, ((i << 3) & 896) | (i & 14), 0);
    }

    public static final Modifier g(Modifier modifier, Function1 function1, ni2 ni2Var) {
        return modifier.e(new kb4(function1, ni2Var));
    }

    public static final void h(kotlin.coroutines.CoroutineContext ne3Var) {
        s66 s66Var = (s66) ne3Var.get(iue.f);
        if (s66Var != null && !s66Var.isActive()) {
            throw s66Var.getCancellationException();
        }
    }

    public static final s66 i(kotlin.coroutines.CoroutineContext ne3Var) {
        s66 s66Var = (s66) ne3Var.get(iue.f);
        if (s66Var != null) {
            return s66Var;
        }
        lo3.f(ne3Var, "Current context doesn't contain Job in it: ");
        return null;
    }

    public static final KSerializer j(KSerializer kSerializer) {
        kSerializer.getClass();
        return kSerializer.getDescriptor().d() ? kSerializer : new c18(kSerializer);
    }

    public static final w54 k(s66 s66Var, boolean z, u66 u66Var) {
        if (s66Var instanceof e76) {
            return ((e76) s66Var).P(z, u66Var);
        }
        return s66Var.invokeOnCompletion(u66Var.l(), z, new q1(1, u66Var, u66.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 17));
    }

    public static final boolean l(kotlin.coroutines.CoroutineContext ne3Var) {
        s66 s66Var = (s66) ne3Var.get(iue.f);
        if (s66Var != null) {
            return s66Var.isActive();
        }
        return true;
    }

    public static final qm3 m(kotlin.jvm.functions.Function0<Object> b75Var) {
        return new qm3(new ln(b75Var, null, 29), 4);
    }
}
