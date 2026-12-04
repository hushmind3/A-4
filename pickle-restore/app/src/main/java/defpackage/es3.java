package defpackage;

import androidx.compose.runtime.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class es3 implements a2a {
    public final Function1 a;
    public final ds3 b = new ds3(this);
    public final xr7 c = new xr7();
    public final androidx.compose.runtime.MutableState<Object> d;
    public final androidx.compose.runtime.MutableState<Object> e;
    public final androidx.compose.runtime.MutableState<Object> f;

    public es3(Function1 function1) {
        this.a = function1;
        Boolean bool = Boolean.FALSE;
        this.d = j.f(bool);
        this.e = j.f(bool);
        this.f = j.f(bool);
    }

    @Override // defpackage.a2a
    public final boolean a() {
        return ((Boolean) ((jra) this.d).getValue()).booleanValue();
    }

    @Override // defpackage.a2a
    public final Object c(sr7 sr7Var, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, mc3 mc3Var) {
        Object objE = zye.e(new rm3(this, sr7Var, q75Var, (kotlin.coroutines.Continuation<Object>) null, 3), mc3Var);
        return objE == af3.a ? objE : kxb.a;
    }

    @Override // defpackage.a2a
    public final float e(float f) {
        return ((Number) this.a.invoke(Float.valueOf(f))).floatValue();
    }
}
