package defpackage;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ou4 extends kd5 implements z59 {
    public static final tu5 l = new tu5("Fido.FIDO2_API", new plc(13), new aj5(13));
    public static final tu5 m = new tu5("ClientNotification.API", new plc(3), new aj5(13));
    public static final tu5 n = new tu5("ClientTelemetry.API", new plc(4), new aj5(13));
    public static final tu5 o = new tu5("ModuleInstall.API", new plc(2), new aj5(13));
    public static final tu5 p = new tu5("Blockstore.API", new plc(14), new aj5(13));
    public static final tu5 q = new tu5("SmsRetriever.API", new plc(9), new aj5(13));
    public static final tu5 r = new tu5("LocationServices.API", new plc(10), new aj5(13));
    public static final tu5 s = new tu5("RecaptchaBase.API", new plc(12), new aj5(13));
    public static final tu5 t = new tu5("CloudMessaging.API", new plc(11), new aj5(13));
    public static int u = 1;

    public Task d(d78... d78VarArr) {
        int i = 1;
        p4f.a("Please provide at least one OptionalModuleApi.", d78VarArr.length > 0);
        for (d78 d78Var : d78VarArr) {
            p4f.i(d78Var, "Requested API must not be null.");
        }
        ApiFeatureRequest apiFeatureRequestA = ApiFeatureRequest.a(Arrays.asList(d78VarArr), false);
        if (apiFeatureRequestA.a.isEmpty()) {
            return Tasks.forResult(new ModuleAvailabilityResponse(true, 0));
        }
        j jVarB = j.b();
        jVarB.e = new Feature[]{r3f.a};
        jVarB.b = 27301;
        jVarB.c = false;
        jVarB.d = new zmc(this, apiFeatureRequestA, i);
        return c(0, jVarB.a());
    }

    public Task e(CurrentLocationRequest currentLocationRequest, CancellationToken cancellationToken) {
        if (cancellationToken != null) {
            p4f.a("cancellationToken may not be already canceled", !cancellationToken.isCancellationRequested());
        }
        j jVarB = j.b();
        jVarB.d = new dxb(18, currentLocationRequest, cancellationToken);
        jVarB.b = 2415;
        Task taskC = c(0, jVarB.a());
        if (cancellationToken == null) {
            return taskC;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationToken);
        taskC.continueWith(new sac(taskCompletionSource, 5));
        return taskCompletionSource.getTask();
    }

    public Task f(TelemetryData telemetryData) {
        j jVarB = j.b();
        jVarB.e = new Feature[]{q3f.a};
        jVarB.c = false;
        jVarB.d = new anc(telemetryData, 0);
        return c(2, jVarB.a());
    }

    public Task g(LocationRequest locationRequest, r17 r17Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            p4f.i(looper, "invalid null looper");
        }
        ul4 ul4Var = new ul4(looper, r17Var, r17.class.getSimpleName());
        jna jnaVar = new jna(this, ul4Var);
        dxb dxbVar = new dxb(19, jnaVar, locationRequest);
        my7 my7Var = new my7();
        my7Var.a = true;
        my7Var.c = dxbVar;
        my7Var.d = jnaVar;
        my7Var.e = ul4Var;
        my7Var.b = 2436;
        p4f.a("Must set unregister function", ((jna) my7Var.d) != null);
        p4f.a("Must set holder", ((ul4) my7Var.e) != null);
        ir6 ir6Var = (ir6) ((ul4) my7Var.e).a;
        p4f.i(ir6Var, "Key must not be null");
        ul4 ul4Var2 = (ul4) my7Var.e;
        boolean z = my7Var.a;
        int i = my7Var.b;
        j jVar = new j(my7Var, ul4Var2, z, i);
        r87 r87Var = new r87(29, my7Var, ir6Var);
        p4f.i((ir6) ul4Var2.a, "Listener has already been released.");
        pd5 pd5Var = this.k;
        pd5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pd5Var.c(taskCompletionSource, i, this);
        dmc dmcVar = new dmc(new omc(new emc(jVar, r87Var), taskCompletionSource), pd5Var.Y.get(), this);
        cl7 cl7Var = pd5Var.B1;
        cl7Var.sendMessage(cl7Var.obtainMessage(8, dmcVar));
        return taskCompletionSource.getTask();
    }

    public synchronized int h() {
        int i;
        try {
            i = u;
            if (i == 1) {
                Context context = this.a;
                ld5 ld5Var = ld5.e;
                int iC = ld5Var.c(context, 12451000);
                if (iC == 0) {
                    i = 4;
                    u = 4;
                } else if (ld5Var.a(iC, context, null) != null || rc4.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                    i = 2;
                    u = 2;
                } else {
                    i = 3;
                    u = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }
}
