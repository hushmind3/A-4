package defpackage;

import androidx.concurrent.futures.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ps8 implements s18 {
    public final de1 a;
    public final gq7 b;
    public ts8 c;
    public final vs8 d;
    public h85 e;
    public boolean f = false;

    public ps8(de1 de1Var, gq7 gq7Var, vs8 vs8Var) {
        this.a = de1Var;
        this.b = gq7Var;
        this.d = vs8Var;
        synchronized (this) {
            this.c = (ts8) gq7Var.d();
        }
    }

    @Override // defpackage.s18
    public final void a(Object obj) {
        ee1 ee1Var = (ee1) obj;
        ee1 ee1Var2 = ee1.e;
        ts8 ts8Var = ts8.a;
        if (ee1Var == ee1Var2 || ee1Var == ee1.c || ee1Var == ee1.b || ee1Var == ee1.a) {
            b(ts8Var);
            if (this.f) {
                this.f = false;
                h85 h85Var = this.e;
                if (h85Var != null) {
                    h85Var.cancel(false);
                    this.e = null;
                    return;
                }
                return;
            }
            return;
        }
        if ((ee1Var == ee1.f || ee1Var == ee1.g || ee1Var == ee1.d) && !this.f) {
            de1 de1Var = this.a;
            b(ts8Var);
            ArrayList arrayList = new ArrayList();
            b bVar = new b();
            bVar.c = new xc9();
            v81 v81Var = new v81(bVar);
            bVar.b = v81Var;
            bVar.a = je3.class;
            try {
                os8 os8Var = new os8(bVar, de1Var);
                arrayList.add(os8Var);
                de1Var.x(h44.a(), os8Var);
                bVar.a = "waitForCaptureResult";
            } catch (Exception e) {
                v81Var.c(e);
            }
            rn1 rn1VarI = bhe.i(new h85(v81Var), new ns8(this), h44.a());
            ns8 ns8Var = new ns8(this);
            rn1 rn1VarI2 = bhe.i(rn1VarI, new wnc(ns8Var, 23), h44.a());
            this.e = rn1VarI2;
            aq5 aq5Var = new aq5(this, arrayList, de1Var);
            rn1VarI2.a(new j85(0, rn1VarI2, aq5Var), h44.a());
            this.f = true;
        }
    }

    public final void b(ts8 ts8Var) {
        synchronized (this) {
            try {
                if (this.c.equals(ts8Var)) {
                    return;
                }
                this.c = ts8Var;
                sme.d("StreamStateObserver", "Update Preview stream state to " + ts8Var);
                this.b.k(ts8Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.s18
    public final void onError(Throwable th) {
        h85 h85Var = this.e;
        if (h85Var != null) {
            h85Var.cancel(false);
            this.e = null;
        }
        b(ts8.a);
    }
}
