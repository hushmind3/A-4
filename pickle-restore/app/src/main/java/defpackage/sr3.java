package defpackage;

import androidx.compose.runtime.j;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes.dex */
public final class sr3 extends nb8 {
    public static final ss9 I = fle.f(new l83(10), new bi2(27));
    public final androidx.compose.runtime.MutableState<Object> H;

    public sr3(int i, float f, kotlin.jvm.functions.Function0<Object> b75Var) {
        super(i, f);
        this.H = j.f(b75Var);
    }

    @Override // defpackage.nb8
    public final int m() {
        return ((Number) ((kotlin.jvm.functions.Function0<Object>) ((jra) this.H).getValue()).invoke()).intValue();
    }
}
