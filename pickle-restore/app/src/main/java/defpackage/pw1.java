package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.pickle.client.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pw1 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pw1(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        kotlinx.coroutines.flow.MutableSharedFlow<Object> ir7VarI;
        Window window;
        fze gfcVar;
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        Object obj = this.c;
        boolean z = this.b;
        switch (i) {
            case 0:
                return Boolean.valueOf(!z || ((hx1) obj).b());
            case 1:
                ((androidx.compose.runtime.MutableState<Object>) ((androidx.compose.runtime.MutableState<Object>) ((oc0) obj).f)).setValue(Boolean.valueOf(!z));
                return kxbVar;
            case 2:
                bl2 bl2Var = (bl2) obj;
                if (z && bl2Var.w) {
                    bl2Var.o += 150;
                    bl2Var.i();
                }
                return kxbVar;
            case 3:
                ((ti2) obj).H = z;
                return kxbVar;
            case 4:
                nn nnVar = (nn) obj;
                if (z && (ir7VarI = nnVar.i()) != null) {
                    ((zja) ir7VarI).d(kxbVar);
                }
                return kxbVar;
            case 5:
                hz5 hz5Var = (hz5) obj;
                if (hz5Var.x != z) {
                    hz5Var.x = z;
                    if (z) {
                        hz5Var.a();
                    }
                }
                return kxbVar;
            case 6:
                ViewParent parent = ((View) obj).getParent();
                g14 g14Var = parent instanceof g14 ? (g14) parent : null;
                if (g14Var != null && (window = g14Var.getWindow()) != null) {
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 35) {
                        gfcVar = new hfc(window);
                    } else {
                        gfcVar = i2 >= 30 ? new gfc(window) : new ffc(window);
                    }
                    gfcVar.k(z);
                    gfcVar.j(z);
                }
                return kxbVar;
            case 7:
                MainActivity mainActivity = (MainActivity) obj;
                int i3 = MainActivity.f;
                Boolean bool = (Boolean) ((androidx.compose.runtime.MutableState<Object>) mainActivity.e).getValue();
                int i4 = 18;
                int i5 = 19;
                uf4.a(mainActivity, z ? new ocb(0, 0, 2, new j5b(i5)) : new ocb(0, 0, 1, new j5b(i4)), bool != null ? bool.booleanValue() : z ? new ocb(0, 0, 2, new j5b(i5)) : new ocb(0, 0, 1, new j5b(i4)));
                return kxbVar;
            case 8:
                oh8 oh8Var = (oh8) obj;
                if (z) {
                    ((androidx.compose.runtime.MutableState<Object>) oh8Var.b).setValue(null);
                }
                return kxbVar;
            case 9:
                qza qzaVar = (qza) obj;
                qzaVar.d = z;
                qzaVar.f(z || qzaVar.e);
                return kxbVar;
            case 10:
                qka qkaVar = (qka) obj;
                if (qkaVar.Y != z) {
                    qkaVar.Y = z;
                    qkaVar.S();
                }
                return kxbVar;
            default:
                cwa cwaVar = (cwa) obj;
                if (z && cwaVar != null) {
                    ((xy3) cwaVar).a();
                }
                return kxbVar;
        }
    }

    public /* synthetic */ pw1(boolean z, Object obj, int i) {
        this.a = i;
        this.b = z;
        this.c = obj;
    }
}
