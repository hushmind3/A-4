package defpackage;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ulc implements nd5, od5 {
    public final a b;
    public final nv c;
    public final dxb d;
    public final int i;
    public final fmc j;
    public boolean k;
    public final /* synthetic */ pd5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public ConnectionResult m = null;
    public int n = 0;

    public ulc(pd5 pd5Var, kd5 kd5Var) {
        this.o = pd5Var;
        Looper looper = pd5Var.B1.getLooper();
        qp2 qp2VarA = kd5Var.a();
        n03 n03Var = new n03((String) qp2VarA.c, (String) qp2VarA.d, (c40) qp2VarA.b);
        a aVarB = ((plc) kd5Var.d.b).b(kd5Var.a, looper, n03Var, kd5Var.e, this, this);
        jc5 jc5Var = kd5Var.c;
        if (jc5Var == null || !(aVarB instanceof a)) {
            String str = kd5Var.b;
            if (str != null && (aVarB instanceof a)) {
                aVarB.r = str;
            }
        } else {
            aVarB.s = jc5Var;
        }
        this.b = aVarB;
        this.c = kd5Var.f;
        this.d = new dxb(13);
        this.i = kd5Var.h;
        if (!aVarB.o()) {
            this.j = null;
            return;
        }
        Context context = pd5Var.e;
        cl7 cl7Var = pd5Var.B1;
        qp2 qp2VarA2 = kd5Var.a();
        this.j = new fmc(context, cl7Var, new n03((String) qp2VarA2.c, (String) qp2VarA2.d, (c40) qp2VarA2.b));
    }

    public final void a() {
        a aVar = this.b;
        pd5 pd5Var = this.o;
        p4f.d(pd5Var.B1);
        this.m = null;
        l(ConnectionResult.f);
        if (this.k) {
            cl7 cl7Var = pd5Var.B1;
            nv nvVar = this.c;
            cl7Var.removeMessages(11, nvVar);
            pd5Var.B1.removeMessages(9, nvVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            j jVar = ((emc) it.next()).a;
            try {
                ((dxb) ((my7) jVar.e).c).accept(aVar, new TaskCompletionSource());
            } catch (DeadObjectException unused) {
                b(3);
                aVar.c("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException | RuntimeException e) {
                Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                it.remove();
            }
        }
        g();
        k();
    }

    @Override // defpackage.nd5
    public final void b(int i) {
        pd5 pd5Var = this.o;
        if (Looper.myLooper() == pd5Var.B1.getLooper()) {
            e(i);
        } else {
            pd5Var.B1.post(new w81(this, i, 2));
        }
    }

    @Override // defpackage.nd5
    public final void c() {
        pd5 pd5Var = this.o;
        if (Looper.myLooper() == pd5Var.B1.getLooper()) {
            a();
        } else {
            pd5Var.B1.post(new i6(this, 27));
        }
    }

    @Override // defpackage.od5
    public final void d(ConnectionResult connectionResult) {
        n(connectionResult, null);
    }

    public final void e(int i) {
        p4f.d(this.o.B1);
        this.m = null;
        this.k = true;
        String str = this.b.a;
        dxb dxbVar = this.d;
        dxbVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        dxbVar.x(true, new Status(20, sb.toString(), null, null));
        nv nvVar = this.c;
        pd5 pd5Var = this.o;
        cl7 cl7Var = pd5Var.B1;
        cl7Var.sendMessageDelayed(Message.obtain(cl7Var, 9, nvVar), 5000L);
        cl7 cl7Var2 = pd5Var.B1;
        cl7Var2.sendMessageDelayed(Message.obtain(cl7Var2, 11, nvVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) pd5Var.g.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((emc) it.next()).getClass();
        }
    }

    public final boolean f(ConnectionResult connectionResult) {
        synchronized (pd5.F1) {
            try {
                pd5 pd5Var = this.o;
                if (pd5Var.y1 == null || !pd5Var.z1.contains(this.c)) {
                    return false;
                }
                qlc qlcVar = pd5Var.y1;
                int i = this.i;
                qlcVar.getClass();
                ymc ymcVar = new ymc(connectionResult, i);
                AtomicReference atomicReference = qlcVar.b;
                do {
                    if (atomicReference.compareAndSet(null, ymcVar)) {
                        qlcVar.c.post(new j85(qlcVar, ymcVar));
                        break;
                    }
                } while (atomicReference.get() == null);
                pd5Var.f.h(pd5Var.e, connectionResult, true);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            smc smcVar = (smc) arrayList.get(i);
            if (!this.b.l()) {
                return;
            }
            if (h(smcVar)) {
                linkedList.remove(smcVar);
            }
        }
    }

    public final boolean h(smc smcVar) {
        if (!(smcVar instanceof zlc)) {
            dxb dxbVar = this.d;
            a aVar = this.b;
            smcVar.c(dxbVar, aVar.o());
            try {
                smcVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                b(1);
                aVar.c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        zlc zlcVar = (zlc) smcVar;
        Feature[] featureArrF = zlcVar.f(this);
        Feature feature = null;
        if (featureArrF != null && featureArrF.length != 0) {
            zzj zzjVar = this.b.v;
            Feature[] featureArr = zzjVar == null ? null : zzjVar.b;
            if (featureArr == null) {
                featureArr = new Feature[0];
            }
            z30 z30Var = new z30(featureArr.length);
            for (Feature feature2 : featureArr) {
                z30Var.put(feature2.a, Long.valueOf(feature2.a()));
            }
            for (Feature feature3 : featureArrF) {
                Long l = (Long) z30Var.get(feature3.a);
                if (l == null || l.longValue() < feature3.a()) {
                    feature = feature3;
                    break;
                }
            }
        }
        if (feature == null) {
            dxb dxbVar2 = this.d;
            a aVar2 = this.b;
            smcVar.c(dxbVar2, aVar2.o());
            try {
                smcVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                b(1);
                aVar2.c("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = feature.a;
        long jA = feature.a();
        StringBuilder sb = new StringBuilder(name.length() + 53 + String.valueOf(str).length() + 2 + String.valueOf(jA).length() + 2);
        xf6.o(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(jA);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        pd5 pd5Var = this.o;
        if (!pd5Var.C1 || !zlcVar.g(this)) {
            zlcVar.b(new UnsupportedApiCallException(feature));
            return true;
        }
        int iH = zlcVar.h(this);
        vlc vlcVar = new vlc(this.c, feature);
        ArrayList arrayList = this.l;
        int iIndexOf = arrayList.indexOf(vlcVar);
        if (iIndexOf >= 0) {
            vlc vlcVar2 = (vlc) arrayList.get(iIndexOf);
            pd5Var.B1.removeMessages(15, vlcVar2);
            pd5Var.B1.sendMessageDelayed(Message.obtain(pd5Var.B1, 15, vlcVar2), 5000L);
        } else {
            arrayList.add(vlcVar);
            pd5Var.B1.sendMessageDelayed(Message.obtain(pd5Var.B1, 15, vlcVar), 5000L);
            pd5Var.B1.sendMessageDelayed(Message.obtain(pd5Var.B1, 16, vlcVar), 120000L);
            ConnectionResult connectionResult = new ConnectionResult(1, 2, null, null, Integer.valueOf(iH));
            if (f(connectionResult)) {
                String str2 = feature.a;
                long jA2 = feature.a();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(jA2).length());
                je3.A(sb2, "A dialog should be displayed for missing feature: ", str2, ", version: ");
                sb2.append(jA2);
                Log.w("GoogleApiManager", sb2.toString());
            } else if (pd5Var.h(connectionResult, this.i)) {
                String str3 = feature.a;
                long jA3 = feature.a();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(jA3).length());
                je3.A(sb3, "Notification displayed for missing feature: ", str3, ", version: ");
                sb3.append(jA3);
                Log.w("GoogleApiManager", sb3.toString());
            }
        }
        return false;
    }

    public final void i(Status status, Exception exc, boolean z) {
        p4f.d(this.o.B1);
        if ((status == null) == (exc == null)) {
            in3.n("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            smc smcVar = (smc) it.next();
            if (!z || smcVar.a == 2) {
                if (status != null) {
                    smcVar.a(status);
                } else {
                    smcVar.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void j(Status status) {
        p4f.d(this.o.B1);
        i(status, null, false);
    }

    public final void k() {
        pd5 pd5Var = this.o;
        cl7 cl7Var = pd5Var.B1;
        nv nvVar = this.c;
        cl7Var.removeMessages(12, nvVar);
        cl7 cl7Var2 = pd5Var.B1;
        cl7Var2.sendMessageDelayed(cl7Var2.obtainMessage(12, nvVar), pd5Var.a);
    }

    public final void l(ConnectionResult connectionResult) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            aw7.a();
            return;
        }
        if (f0f.b(connectionResult, ConnectionResult.f)) {
            a aVar = this.b;
            if (!aVar.l() || aVar.b == null) {
                cp4.h("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final void m(ConnectionResult connectionResult) {
        p4f.d(this.o.B1);
        a aVar = this.b;
        String name = aVar.getClass().getName();
        String strValueOf = String.valueOf(connectionResult);
        aVar.c(xf6.j(new StringBuilder(name.length() + 25 + strValueOf.length()), "onSignInFailed for ", name, " with ", strValueOf));
        n(connectionResult, null);
    }

    public final void n(ConnectionResult connectionResult, RuntimeException runtimeException) {
        wla wlaVar;
        pd5 pd5Var = this.o;
        p4f.d(pd5Var.B1);
        fmc fmcVar = this.j;
        if (fmcVar != null && (wlaVar = fmcVar.i) != null) {
            wlaVar.b();
        }
        p4f.d(this.o.B1);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) pd5Var.g.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        l(connectionResult);
        if ((this.b instanceof cnc) && connectionResult.b != 24) {
            pd5Var.b = true;
            cl7 cl7Var = pd5Var.B1;
            cl7Var.sendMessageDelayed(cl7Var.obtainMessage(19), 300000L);
        }
        int i = connectionResult.b;
        if (i == 4) {
            j(pd5.E1);
            return;
        }
        if (i == 25) {
            j(pd5.d(this.c, connectionResult));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = connectionResult;
            return;
        }
        if (runtimeException != null) {
            p4f.d(pd5Var.B1);
            i(null, runtimeException, false);
            return;
        }
        boolean z = pd5Var.C1;
        nv nvVar = this.c;
        if (!z) {
            j(pd5.d(nvVar, connectionResult));
            return;
        }
        i(pd5.d(nvVar, connectionResult), null, true);
        if (linkedList.isEmpty() || f(connectionResult) || pd5Var.h(connectionResult, this.i)) {
            return;
        }
        if (connectionResult.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            j(pd5.d(nvVar, connectionResult));
        } else {
            cl7 cl7Var2 = pd5Var.B1;
            cl7Var2.sendMessageDelayed(Message.obtain(cl7Var2, 9, nvVar), 5000L);
        }
    }

    public final void o(smc smcVar) {
        p4f.d(this.o.B1);
        boolean zL = this.b.l();
        LinkedList linkedList = this.a;
        if (zL) {
            if (h(smcVar)) {
                k();
                return;
            } else {
                linkedList.add(smcVar);
                return;
            }
        }
        linkedList.add(smcVar);
        ConnectionResult connectionResult = this.m;
        if (connectionResult == null || connectionResult.b == 0 || connectionResult.c == null) {
            q();
        } else {
            n(connectionResult, null);
        }
    }

    public final void p() {
        pd5 pd5Var = this.o;
        p4f.d(pd5Var.B1);
        Status status = pd5.D1;
        j(status);
        this.d.x(false, status);
        for (ir6 ir6Var : (ir6[]) this.f.keySet().toArray(new ir6[0])) {
            o(new omc(ir6Var, new TaskCompletionSource()));
        }
        l(new ConnectionResult(4, null, null));
        if (this.b.l()) {
            pd5Var.B1.post(new i6(new x8c(this, 3), 28));
        }
    }

    public final void q() {
        pd5 pd5Var = this.o;
        p4f.d(pd5Var.B1);
        a aVar = this.b;
        if (aVar.l() || aVar.m()) {
            return;
        }
        try {
            int iY = pd5Var.g.y(pd5Var.e, aVar);
            if (iY != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iY, null, null);
                String name = aVar.getClass().getName();
                String string = connectionResult.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                n(connectionResult, null);
                return;
            }
            e71 e71Var = new e71(pd5Var, aVar, this.c);
            if (aVar.o()) {
                fmc fmcVar = this.j;
                p4f.h(fmcVar);
                wla wlaVar = fmcVar.i;
                if (wlaVar != null) {
                    wlaVar.b();
                }
                n03 n03Var = fmcVar.f;
                n03Var.g = Integer.valueOf(System.identityHashCode(fmcVar));
                plc plcVar = fmcVar.d;
                Context context = fmcVar.b;
                Handler handler = fmcVar.c;
                fmcVar.i = (wla) plcVar.b(context, handler.getLooper(), n03Var, (xla) n03Var.f, fmcVar, fmcVar);
                fmcVar.j = e71Var;
                Set set = fmcVar.e;
                if (set == null || set.isEmpty()) {
                    handler.post(new i6(fmcVar));
                } else {
                    wla wlaVar2 = fmcVar.i;
                    wlaVar2.getClass();
                    wlaVar2.i = new p87(wlaVar2);
                    wlaVar2.r(2, null);
                }
            }
            try {
                aVar.i = e71Var;
                aVar.r(2, null);
            } catch (SecurityException e) {
                n(new ConnectionResult(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            n(new ConnectionResult(10, null, null), e2);
        }
    }
}
