package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.p;
import com.google.android.libraries.places.api.model.t;
import com.google.android.libraries.places.internal.zzgb;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fu6 implements fx5, gf3, ql8, sf3, xk7, me3, skd, com.google.common.util.concurrent.FutureCallback<Object>, Continuation, SuccessContinuation, z99 {
    public static fu6 b;
    public static final /* synthetic */ fu6 c = new fu6(21);
    public final /* synthetic */ int a;

    public static final CharSequence b(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // defpackage.z99
    public void accept(Object obj, Object obj2) {
        o5f o5fVar = new o5f(3, (TaskCompletionSource) obj2);
        o9e o9eVar = (o9e) ((g6e) obj).h();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        int i = hid.a;
        parcelObtain.writeStrongBinder(o5fVar);
        o9eVar.b(parcelObtain, 11);
    }

    @Override // defpackage.fx5
    public Object d(Object obj) {
        ju6 ju6Var;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue == 0) {
            ju6Var = ju6.CLOUD_AGENT;
        } else if (iIntValue == 1) {
            ju6Var = ju6.FORWARDED;
        } else if (iIntValue == 2) {
            ju6Var = ju6.CONNECTOR_WHATSAPP;
        } else if (iIntValue != 3) {
            ju6Var = iIntValue != 4 ? null : ju6.BRIDGE_RTSP;
        } else {
            ju6Var = ju6.CONNECTOR_TWILIO;
        }
        return ju6Var == null ? ju6.UNRECOGNIZED : ju6Var;
    }

    @Override // defpackage.f85
    public void onFailure(Throwable th) {
        th.getClass();
        if (th instanceof zzgb) {
            return;
        }
        Log.w("ZwiebackCookieClient", "Failed to update Zwieback cookie", th);
    }

    @Override // defpackage.f85
    public /* synthetic */ void onSuccess(Object obj) {
        ((ffd) obj).getClass();
    }

    @Override // defpackage.xk7
    public wk7 q(t10 t10Var) {
        switch (this.a) {
            case 10:
                return new u3b(t10Var.q(Uri.class, ParcelFileDescriptor.class), 0);
            default:
                return new azb(t10Var.q(ic5.class, InputStream.class));
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        List<hbd> listP = ((ibd) obj).p();
        ArrayList arrayList = new ArrayList();
        for (hbd hbdVar : listP) {
            p pVar = new p();
            if (!hbdVar.r().isEmpty()) {
                jdd jddVarR = hbdVar.r();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = jddVarR.iterator();
                while (it.hasNext()) {
                    arrayList2.add(v4f.e((k6d) it.next()));
                }
                pVar.b = tr5.q(arrayList2);
            }
            if (hbdVar.p()) {
                nad nadVarQ = hbdVar.q();
                t tVar = new t();
                String strP = nadVarQ.p();
                if (strP == null) {
                    mn5.u("Null reviewPostResourceName");
                    return null;
                }
                tVar.a = strP;
                if (nadVarQ.q()) {
                    tVar.i = a5f.d(nadVarQ.r());
                }
                int iS = nadVarQ.s();
                tVar.j = iS != 0 ? Integer.valueOf(iS) : null;
                if (nadVarQ.t()) {
                    tVar.b = n3f.j(nadVarQ.u().p());
                    tVar.c = n3f.j(nadVarQ.u().q());
                }
                if (nadVarQ.v()) {
                    tVar.d = n3f.j(nadVarQ.w().p());
                    tVar.e = n3f.j(nadVarQ.w().q());
                }
                if (nadVarQ.x()) {
                    tVar.f = n3f.j(nadVarQ.y().p());
                    tVar.g = n3f.j(nadVarQ.y().q());
                }
                tVar.k = n3f.j(nadVarQ.z());
                tVar.l = n3f.j(nadVarQ.A());
                if (nadVarQ.B() && nadVarQ.C().p() > 0 && nadVarQ.C().q() > 0) {
                    tVar.h = LocalDate.e(nadVarQ.C().p(), nadVarQ.C().q(), 1);
                }
                pVar.a = tVar.c();
            }
            arrayList.add(pVar.e());
        }
        taskCompletionSource.setResult(new f7f(tr5.q(arrayList)));
        return taskCompletionSource.getTask();
    }

    public /* synthetic */ fu6(int i) {
        this.a = i;
    }

    @Override // defpackage.gf3
    public Object f(CorruptionException corruptionException) throws CorruptionException {
        throw corruptionException;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        return yee.a(task);
    }
}
