package defpackage;

import com.stytch.sdk.ui.b2b.components.ResendableOTPKt;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u23 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ androidx.compose.runtime.MutableState<Object> b;

    public /* synthetic */ u23(androidx.compose.runtime.MutableState<Object> lr7Var, int i) {
        this.a = i;
        this.b = lr7Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    @Override // defpackage.b75
    public final Object invoke() {
        double dDoubleValue;
        int i = this.a;
        kxb kxbVar = kxb.a;
        androidx.compose.runtime.MutableState<Object> lr7Var = this.b;
        switch (i) {
            case 0:
                lr7Var.setValue(Boolean.FALSE);
                return kxbVar;
            case 1:
                Boolean bool = (Boolean) lr7Var.getValue();
                bool.booleanValue();
                return bool;
            case 2:
                return new ei6((Function1) lr7Var.getValue());
            case 3:
                return (yj6) ((kotlin.jvm.functions.Function0<Object>) lr7Var.getValue()).invoke();
            case 4:
                return new uk6((Function1) lr7Var.getValue());
            case 5:
                lr7Var.setValue(Boolean.FALSE);
                return kxbVar;
            case 6:
                hg6 hg6Var = (hg6) lr7Var.getValue();
                if (hg6Var != null) {
                    return hg6Var;
                }
                ju5.d("Required value was null.");
                lo3.c();
                return null;
            case 7:
                return ResendableOTPKt.ResendableOTP$lambda$16$lambda$15$lambda$14(lr7Var);
            case 8:
                return ResendableOTPKt.ResendableOTP$lambda$18$lambda$17(lr7Var);
            case 9:
                return ResendableOTPKt.ResendableOTP$lambda$20$lambda$19(lr7Var);
            case 10:
                Boolean bool2 = (Boolean) lr7Var.getValue();
                bool2.getClass();
                return bool2;
            case 11:
                return (jz3) lr7Var.getValue();
            case 12:
                lr7Var.setValue(Boolean.FALSE);
                return kxbVar;
            case 13:
                lr7Var.setValue(Boolean.FALSE);
                return kxbVar;
            case 14:
                lr7Var.setValue(Boolean.TRUE);
                return kxbVar;
            case 15:
                return (hg6) lr7Var.getValue();
            default:
                g16 g16Var = (g16) ((Map) lr7Var.getValue()).get("device.safe_area_top");
                b bVar = g16Var != null ? (b) g16Var.a.invoke() : null;
                d dVar = bVar instanceof d ? (d) bVar : null;
                if (dVar != null) {
                    InlineClassDescriptor inlineClassDescriptor = f86.a;
                    Double dM = j4b.m(dVar.a());
                    if (dM != null) {
                        dDoubleValue = dM.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                } else {
                    dDoubleValue = 0.0d;
                }
                return Double.valueOf(dDoubleValue);
        }
    }
}
