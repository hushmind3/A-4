package defpackage;

import androidx.compose.runtime.Composer;
import com.pickle.client.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sd3 implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sd3(rib ribVar, boolean z, int i) {
        this.c = ribVar;
        this.b = z;
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        Object obj3 = this.c;
        boolean z = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                jye.c((rib) obj3, z, (Composer) obj, j6f.c(1));
                break;
            default:
                androidx.compose.runtime.internal.ComposableLambda p03Var = (androidx.compose.runtime.internal.ComposableLambda) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i2 = MainActivity.f;
                f95 f95Var = (f95) composer;
                if (!f95Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    f95Var.Y();
                } else {
                    y77.a(z, p03Var, f95Var, 0);
                }
                break;
        }
        return kxbVar;
    }

    public /* synthetic */ sd3(boolean z, androidx.compose.runtime.internal.ComposableLambda p03Var) {
        this.b = z;
        this.c = p03Var;
    }
}
