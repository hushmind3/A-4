package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ps2 implements kotlin.jvm.functions.Function4<Object, Object, Object, Object, Object> {
    public final /* synthetic */ List a;
    public final /* synthetic */ wg b;

    public ps2(List list, wg wgVar) {
        this.a = list;
        this.b = wgVar;
    }

    @Override // defpackage.s75
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ej6 ej6Var = (ej6) obj;
        int iIntValue = ((Number) obj2).intValue();
        Composer composer = (Composer) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((f95) composer).g(ej6Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((f95) composer).e(iIntValue) ? 32 : 16;
        }
        f95 f95Var = (f95) composer;
        if (f95Var.V(i & 1, (i & 147) != 146)) {
            us2 us2Var = (us2) this.a.get(iIntValue);
            f95Var.e0(-514995730);
            kfd.m(us2Var, this.b, f95Var, 64);
            f95Var.q(false);
        } else {
            f95Var.Y();
        }
        return kxb.a;
    }
}
