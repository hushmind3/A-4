package defpackage;

import android.content.Context;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yoe {
    public final Context a;
    public final xed b;
    public final ScheduledExecutorService c = Executors.newSingleThreadScheduledExecutor();
    public Long d;
    public ked e;
    public String f;

    public yoe(Context context, gkd gkdVar) {
        this.a = context;
        this.b = new xed(gkdVar, kgd.h.a(hyd.b, gyd.a));
    }

    public final gr6 a() {
        ked kedVar = this.e;
        if (kedVar == null || kedVar.p() < Instant.now().getEpochSecond()) {
            return m4.p(b(), new q8e(this, 2), g44.a);
        }
        String str = this.f;
        if (str != null) {
            return ab7.e(str);
        }
        in3.j("Signature not generated.");
        return null;
    }

    public final fyd b() {
        Context context = this.a;
        zed zedVarP = afd.p();
        String packageName = context.getPackageName();
        zedVarP.i();
        ((afd) zedVarP.b).r(packageName);
        afd afdVar = (afd) zedVarP.d();
        xed xedVar = this.b;
        lgd lgdVar = (lgd) xedVar.a;
        e71 e71VarA = yed.a;
        if (e71VarA == null) {
            synchronized (yed.class) {
                try {
                    e71VarA = yed.a;
                    if (e71VarA == null) {
                        pkd pkdVarH = e71.h();
                        pkdVarH.c = qkd.a;
                        pkdVarH.d = e71.g("google.internal.maps.gmpsdksbackend.v1.GmpSdksBackendService", "InitMapsJwt");
                        pkdVarH.e = true;
                        afd afdVarQ = afd.q();
                        tcd tcdVar = ayd.a;
                        pkdVarH.a = new zxd(afdVarQ);
                        pkdVarH.b = new zxd(bfd.r());
                        e71VarA = pkdVarH.a();
                        yed.a = e71VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        fyd fydVarA = hyd.a(lgdVar.d(e71VarA, (kgd) xedVar.b), afdVar);
        anc ancVar = new anc(this, 9);
        fydVarA.a(new q0e(3, fydVarA, ancVar), g44.a);
        return fydVarA;
    }
}
