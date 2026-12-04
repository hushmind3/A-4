package defpackage;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.j0;
import com.google.android.libraries.places.internal.zzccy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yee implements il8 {
    public final cue a;
    public final ume b;

    public yee(cue cueVar, ume umeVar, abe abeVar) {
        this.a = cueVar;
        this.b = umeVar;
        z8e z8eVar = abeVar.b;
        int i = 0;
        l4 l4VarP = m4.p(z8eVar.c, new j8e(0), z8eVar.b);
        int i2 = 1;
        dae daeVar = new dae(new hae(abeVar, i2), i);
        nl7 nl7Var = abeVar.c;
        k4 k4VarQ = m4.q(m4.q(l4VarP, daeVar, nl7Var), new dae(new hae(abeVar, i), i2), nl7Var);
        k4VarQ.a(new q0e(3, k4VarQ, new fu6(20)), nl7Var);
    }

    public static Task a(Task task) {
        ApiException apiExceptionU;
        Exception exception = task.getException();
        if (exception == null) {
            return task;
        }
        if (exception instanceof ApiException) {
            apiExceptionU = (ApiException) exception;
        } else if (exception instanceof zzccy) {
            apiExceptionU = q4f.u((zzccy) exception);
        } else {
            apiExceptionU = ((exception instanceof ExecutionException) && (exception.getCause() instanceof zzccy)) ? q4f.u((zzccy) exception.getCause()) : new ApiException(new Status(13, exception.toString(), null, null));
        }
        return Tasks.forException(apiExceptionU);
    }

    public final Task b(vh0 vh0Var, int i) {
        try {
            return this.b.d(vh0Var, i).continueWith(new fn(this, vh0Var, i, new qbe(), 26)).continueWithTask(z86.c);
        } catch (Error | RuntimeException e) {
            hve.b(e);
            throw e;
        }
    }

    public final Task c(a3e a3eVar, int i) {
        try {
            return this.b.g(a3eVar, i).continueWith(new kwd(this, a3eVar, i, new qbe())).continueWithTask(g76.b);
        } catch (Error | RuntimeException e) {
            hve.b(e);
            throw e;
        }
    }

    public final Task d(n1d n1dVar, int i) {
        try {
            return this.b.f(n1dVar, i).continueWith(new fn(this, n1dVar, i, new qbe(), 25)).continueWithTask(h76.d);
        } catch (Error | RuntimeException e) {
            hve.b(e);
            throw e;
        }
    }

    public final Task e(mje mjeVar) {
        List listAsList;
        try {
            Place place = mjeVar.a;
            String strN = mjeVar.b;
            long j = mjeVar.c;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            Place.Field field = Place.Field.D2;
            Place.Field field2 = Place.Field.W1;
            Place.Field field3 = Place.Field.Z;
            Place.Field field4 = Place.Field.f;
            if (place == null) {
                wr5 wr5Var = j0.a;
                listAsList = Arrays.asList(field4, field3, field2, field);
            } else {
                wr5 wr5Var2 = j0.a;
                ArrayList arrayList = new ArrayList();
                Place.BusinessStatus businessStatusJ = place.j();
                if (businessStatusJ == null || businessStatusJ == Place.BusinessStatus.a) {
                    if (businessStatusJ == null) {
                        arrayList.add(field4);
                    }
                    if (place.n() == null) {
                        arrayList.add(field3);
                    }
                    if (place.U() == null) {
                        arrayList.add(field2);
                    }
                    if (place.E0() == null) {
                        arrayList.add(field);
                    }
                }
                listAsList = arrayList;
            }
            if (listAsList.isEmpty()) {
                place.getClass();
                taskCompletionSource.setResult(new cne(j0.a(place, j)));
                return taskCompletionSource.getTask();
            }
            if (place != null) {
                strN = place.N();
            }
            strN.getClass();
            foc focVarA = ku4.a(strN, listAsList);
            focVarA.d = mjeVar.d;
            n1d n1dVarA = focVarA.a();
            Task taskContinueWith = this.b.f(n1dVarA, 3).continueWith(new f2e(this, n1dVarA, new qbe(), 7));
            xd0 xd0Var = new xd0();
            xd0Var.b = place;
            xd0Var.a = j;
            xd0Var.c = taskCompletionSource;
            return taskContinueWith.onSuccessTask(xd0Var).continueWithTask(z86.d);
        } catch (Error | RuntimeException e) {
            hve.b(e);
            throw e;
        }
    }

    public final Task f(zve zveVar) {
        try {
            return this.b.e(zveVar).continueWith(new f2e(this, zveVar, new qbe(), 5)).continueWithTask(wn6.c);
        } catch (Error | RuntimeException e) {
            hve.b(e);
            throw e;
        }
    }

    public final Task g(i5f i5fVar) {
        try {
            return this.b.i(i5fVar).continueWith(new f2e(this, i5fVar, new qbe(), 6)).continueWithTask(fu6.c);
        } catch (Error | RuntimeException e) {
            hve.b(e);
            throw e;
        }
    }
}
