package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kd5 {
    public final Context a;
    public final String b;
    public final jc5 c;
    public final tu5 d;
    public final uu e;
    public final nv f;
    public final Looper g;
    public final int h;
    public final wlc i;
    public final uk7 j;
    public final pd5 k;

    public kd5(Context context, HiddenActivity hiddenActivity, tu5 tu5Var, uu uuVar, jd5 jd5Var) {
        p4f.i(context, "Null context is not permitted.");
        p4f.i(tu5Var, "Api must not be null.");
        p4f.i(jd5Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        p4f.i(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        String strC = (i < 30 || i < 30) ? null : j5.c(context);
        this.b = strC;
        this.c = i >= 31 ? new jc5(context.getAttributionSource(), 10) : null;
        this.d = tu5Var;
        this.e = uuVar;
        this.g = jd5Var.b;
        nv nvVar = new nv(tu5Var, uuVar, strC);
        this.f = nvVar;
        this.i = new wlc(this);
        pd5 pd5VarE = pd5.e(applicationContext);
        this.k = pd5VarE;
        this.h = pd5VarE.X.getAndIncrement();
        this.j = jd5Var.a;
        if (hiddenActivity != null && Looper.myLooper() == Looper.getMainLooper()) {
            nn6 fragment = cn6.getFragment((Activity) hiddenActivity);
            qlc qlcVar = (qlc) fragment.b(qlc.class, "ConnectionlessLifecycleHelper");
            if (qlcVar == null) {
                Object obj = ld5.d;
                qlcVar = new qlc(fragment, pd5VarE);
            }
            qlcVar.e.add(nvVar);
            pd5VarE.f(qlcVar);
        }
        cl7 cl7Var = pd5VarE.B1;
        cl7Var.sendMessage(cl7Var.obtainMessage(7, this));
    }

    public final qp2 a() {
        qp2 qp2Var = new qp2(1, false);
        Set set = Collections.EMPTY_SET;
        c40 c40Var = (c40) qp2Var.b;
        if (c40Var == null) {
            c40Var = new c40(0);
            qp2Var.b = c40Var;
        }
        c40Var.addAll(set);
        Context context = this.a;
        qp2Var.d = context.getClass().getName();
        qp2Var.c = context.getPackageName();
        return qp2Var;
    }

    public final Task b(ir6 ir6Var, int i) {
        p4f.i(ir6Var, "Listener key cannot be null.");
        pd5 pd5Var = this.k;
        pd5Var.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pd5Var.c(taskCompletionSource, i, this);
        dmc dmcVar = new dmc(new omc(ir6Var, taskCompletionSource), pd5Var.Y.get(), this);
        cl7 cl7Var = pd5Var.B1;
        cl7Var.sendMessage(cl7Var.obtainMessage(13, dmcVar));
        return taskCompletionSource.getTask();
    }

    public final Task c(int i, j jVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        pd5 pd5Var = this.k;
        pd5Var.getClass();
        pd5Var.c(taskCompletionSource, jVar.b, this);
        dmc dmcVar = new dmc(new qmc(i, jVar, taskCompletionSource, this.j), pd5Var.Y.get(), this);
        cl7 cl7Var = pd5Var.B1;
        cl7Var.sendMessage(cl7Var.obtainMessage(4, dmcVar));
        return taskCompletionSource.getTask();
    }
}
