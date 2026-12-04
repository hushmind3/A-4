package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class pd5 implements Handler.Callback {
    public static final Status D1 = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status E1 = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object F1 = new Object();
    public static pd5 G1;
    public final c40 A1;
    public final cl7 B1;
    public volatile boolean C1;
    public final AtomicInteger X;
    public final AtomicInteger Y;
    public final ConcurrentHashMap Z;
    public long a;
    public boolean b;
    public TelemetryData c;
    public ou4 d;
    public final Context e;
    public final ld5 f;
    public final z76 g;
    public qlc y1;
    public final c40 z1;

    public pd5(Context context, Looper looper) {
        ld5 ld5Var = ld5.e;
        this.a = 10000L;
        this.b = false;
        this.X = new AtomicInteger(1);
        this.Y = new AtomicInteger(0);
        this.Z = new ConcurrentHashMap(5, 0.75f, 1);
        this.y1 = null;
        this.z1 = new c40(0);
        this.A1 = new c40(0);
        this.C1 = true;
        this.e = context;
        cl7 cl7Var = new cl7(looper, this, 1);
        Looper.getMainLooper();
        this.B1 = cl7Var;
        this.f = ld5Var;
        this.g = new z76(26, (byte) 0);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = s1f.d;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            s1f.d = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.C1 = false;
        }
        cl7Var.sendMessage(cl7Var.obtainMessage(6));
    }

    public static void a() {
        synchronized (F1) {
            try {
                pd5 pd5Var = G1;
                if (pd5Var != null) {
                    pd5Var.Y.incrementAndGet();
                    cl7 cl7Var = pd5Var.B1;
                    cl7Var.sendMessageAtFrontOfQueue(cl7Var.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status d(nv nvVar, ConnectionResult connectionResult) {
        String str = (String) nvVar.b.c;
        String strValueOf = String.valueOf(connectionResult);
        return new Status(17, xf6.j(new StringBuilder(str.length() + 63 + strValueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", strValueOf), connectionResult.c, connectionResult);
    }

    public static pd5 e(Context context) {
        pd5 pd5Var;
        HandlerThread handlerThread;
        synchronized (F1) {
            pd5Var = G1;
            if (pd5Var == null) {
                synchronized (sye.g) {
                    try {
                        handlerThread = sye.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            sye.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = sye.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = ld5.d;
                pd5 pd5Var2 = new pd5(applicationContext, looper);
                G1 = pd5Var2;
                pd5Var = pd5Var2;
            }
        }
        return pd5Var;
    }

    public final ulc b(kd5 kd5Var) {
        nv nvVar = kd5Var.f;
        ConcurrentHashMap concurrentHashMap = this.Z;
        ulc ulcVar = (ulc) concurrentHashMap.get(nvVar);
        if (ulcVar == null) {
            ulcVar = new ulc(this, kd5Var);
            concurrentHashMap.put(nvVar, ulcVar);
        }
        if (ulcVar.b.o()) {
            this.A1.add(nvVar);
        }
        ulcVar.q();
        return ulcVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(TaskCompletionSource taskCompletionSource, int i, kd5 kd5Var) {
        xlc xlcVar;
        pd5 pd5Var;
        if (i != 0) {
            nv nvVar = kd5Var.f;
            if (g()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) ri9.P().b;
                boolean z = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.b) {
                        boolean z2 = rootTelemetryConfiguration.c;
                        ulc ulcVar = (ulc) this.Z.get(nvVar);
                        if (ulcVar != null) {
                            a aVar = ulcVar.b;
                            if (aVar instanceof a) {
                                if (aVar.v == null || aVar.m()) {
                                    z = z2;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationA = xlc.a(ulcVar, aVar, i);
                                    if (connectionTelemetryConfigurationA != null) {
                                        ulcVar.n++;
                                        z = connectionTelemetryConfigurationA.c;
                                    }
                                }
                            }
                        } else {
                            z = z2;
                        }
                    }
                    xlcVar = null;
                    pd5Var = this;
                }
                pd5Var = this;
                xlcVar = new xlc(pd5Var, i, nvVar, z ? System.currentTimeMillis() : 0L, z ? SystemClock.elapsedRealtime() : 0L);
            } else {
                xlcVar = null;
                pd5Var = this;
            }
            if (xlcVar != null) {
                Task task = taskCompletionSource.getTask();
                cl7 cl7Var = pd5Var.B1;
                Objects.requireNonNull(cl7Var);
                task.addOnCompleteListener(new o70(cl7Var, 4), xlcVar);
            }
        }
    }

    public final void f(qlc qlcVar) {
        synchronized (F1) {
            try {
                if (this.y1 != qlcVar) {
                    this.y1 = qlcVar;
                    this.z1.clear();
                }
                this.z1.addAll(qlcVar.e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g() {
        int i;
        if (this.b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = (RootTelemetryConfiguration) ri9.P().b;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.b) {
            return false;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.g.b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(203400000, -1);
        }
        return i == -1 || i == 0;
    }

    public final boolean h(ConnectionResult connectionResult, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        ld5 ld5Var = this.f;
        Context context = this.e;
        ld5Var.getClass();
        synchronized (vv5.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = vv5.a;
            if (context2 == null || (bool = vv5.b) == null || context2 != applicationContext) {
                vv5.b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                vv5.b = Boolean.valueOf(zIsInstantApp);
                vv5.a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i2 = connectionResult.b;
            if (i2 == 0 || (activity = connectionResult.c) == null) {
                Intent intentA = ld5Var.a(i2, context, null);
                activity = intentA != null ? PendingIntent.getActivity(context, 0, intentA, 201326592) : null;
            }
            if (activity != null) {
                int i3 = connectionResult.b;
                int i4 = GoogleApiActivity.b;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                ld5Var.g(context, i3, PendingIntent.getActivity(context, 0, intent, xmc.a | 134217728));
                ld5Var.h(context, connectionResult, false);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x033e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0344  */
    /* JADX WARN: Code duplicated, block: B:171:0x0376  */
    /* JADX WARN: Code duplicated, block: B:173:0x0380  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v7 ulc, still in use, count: 2, list:
          (r5v7 ulc) from 0x0336: IGET (r5v7 ulc) A[WRAPPED] (LINE:823) ulc.i int
          (r5v7 ulc) from 0x033c: PHI (r5 I:??) = (r5v4 ulc), (r5v7 ulc) binds: [B:165:0x033b, B:221:0x033c] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r19) {
        /*
            Method dump skipped, instruction units count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd5.handleMessage(android.os.Message):boolean");
    }

    public final void i(ConnectionResult connectionResult, int i) {
        if (h(connectionResult, i)) {
            return;
        }
        cl7 cl7Var = this.B1;
        cl7Var.sendMessage(cl7Var.obtainMessage(5, i, 0, connectionResult));
    }
}
