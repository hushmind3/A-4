package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.os.OperationCanceledException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import livekit.org.webrtc.PeerConnectionFactory;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class w44 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w44(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[Catch: Exception -> 0x0156, TryCatch #7 {Exception -> 0x0156, blocks: (B:72:0x0142, B:74:0x014f, B:79:0x0162, B:82:0x0172, B:86:0x0179, B:88:0x017d, B:90:0x0188, B:92:0x0195, B:96:0x01a6, B:97:0x01bf, B:94:0x019d, B:98:0x01c2, B:100:0x01cb, B:101:0x01d4, B:80:0x016e, B:77:0x015a), top: B:163:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01da  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e3  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        zwc zwcVar;
        int i;
        int i2 = 3;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                synchronized (((c54) this.b)) {
                    try {
                        c54 c54Var = (c54) this.b;
                        if (c54Var.Y != null) {
                            c54Var.D();
                            if (((c54) this.b).p()) {
                                ((c54) this.b).B();
                                ((c54) this.b).y1 = 0;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 1:
                q70 q70Var = (q70) this.b;
                AtomicBoolean atomicBoolean = q70Var.d;
                q70Var.e.set(true);
                try {
                    Process.setThreadPriority(10);
                    try {
                        q70Var.g.b();
                        break;
                    } catch (OperationCanceledException e) {
                        if (!atomicBoolean.get()) {
                            throw e;
                        }
                    }
                    Binder.flushPendingCommands();
                    q70Var.a(null);
                    return null;
                } catch (Throwable th2) {
                    try {
                        atomicBoolean.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        q70Var.a(null);
                        throw th3;
                    }
                }
            case 2:
                if (!d49.a) {
                    d49.a = true;
                    PeerConnectionFactory.k(new fn((Context) this.b, new af6(i2)));
                }
                return kxb.a;
            case 3:
                phd phdVar = (phd) this.b;
                qr0 qr0Var = phdVar.e;
                synchronized (qr0Var.a) {
                    try {
                        if (qr0Var.b != 3) {
                            boolean z = qr0Var.b == 1;
                            if (TextUtils.isEmpty(null)) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("accountName", null);
                                pid.b(bundle, qr0Var.d, qr0Var.E.longValue());
                            }
                            synchronized (qr0Var.a) {
                                zwcVar = qr0Var.i;
                                break;
                            }
                            qr0 qr0Var2 = phdVar.e;
                            if (zwcVar == null) {
                                qr0Var2.D(0);
                                int i5 = phdVar.d;
                                tr0 tr0Var = b1e.j;
                                qr0Var2.C(107, i5, tr0Var);
                                phdVar.d(tr0Var);
                            } else {
                                String packageName = qr0Var2.g.getPackageName();
                                try {
                                    uvc uvcVar = (uvc) zwcVar;
                                    if (uvcVar.o(25, packageName, "inapp") == 0) {
                                        qr0 qr0Var3 = phdVar.e;
                                        synchronized (i5e.class) {
                                        }
                                        synchronized (i5e.class) {
                                        }
                                        synchronized (i5e.class) {
                                        }
                                        synchronized (i5e.class) {
                                        }
                                        long jMin = 100;
                                        Exception e2 = null;
                                        while (true) {
                                            long j = i4;
                                            if (j <= 3) {
                                                try {
                                                    Boolean boolValueOf = Boolean.valueOf(z);
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putString("callingPackage", qr0Var3.g.getPackageName());
                                                    pid.b(bundle2, qr0Var3.d, qr0Var3.E.longValue());
                                                    if (qr0Var3.z != null) {
                                                        bundle2.putBoolean("enablePendingPurchases", true);
                                                    }
                                                    uvcVar.y(qr0Var3.g.getPackageName(), bundle2, new god(qr0Var3, phdVar, boolValueOf, i4));
                                                } catch (SecurityException e3) {
                                                    phdVar.e(e3, z, i4);
                                                } catch (Exception e4) {
                                                    e2 = e4;
                                                    if (j != 3) {
                                                        pid.i("BillingClient", xf6.g(jMin, "Transient error during initialize(), retrying in ", "ms"), e2);
                                                        try {
                                                            Thread.sleep(jMin);
                                                            jMin = (long) Math.min(jMin * 2.0d, 60000.0d);
                                                            i4++;
                                                        } catch (InterruptedException e5) {
                                                            Thread.currentThread().interrupt();
                                                            phdVar.e(e5, z, i4);
                                                        }
                                                    } else {
                                                        phdVar.e(e2, z, i4);
                                                    }
                                                }
                                            }
                                        }
                                        phdVar.e(e2, z, i4);
                                    } else {
                                        int iO = 3;
                                        int i6 = 29;
                                        while (true) {
                                            if (i6 >= 3) {
                                                try {
                                                    pid.g("BillingClient", by8.j(i6, "trying subs apiVersion: "));
                                                    iO = bundle == null ? uvcVar.o(i6, packageName, "subs") : uvcVar.p(i6, packageName, "subs", bundle);
                                                    if (iO == 0) {
                                                        pid.g("BillingClient", by8.j(i6, "highestLevelSupportedForSubs: "));
                                                    } else {
                                                        i6--;
                                                    }
                                                } catch (Exception e6) {
                                                    phdVar.f(e6, z);
                                                }
                                            } else {
                                                i6 = 0;
                                            }
                                        }
                                        qr0 qr0Var4 = phdVar.e;
                                        qr0Var4.k = i6 >= 3;
                                        if (i6 < 3) {
                                            pid.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                            i3 = 9;
                                        }
                                        for (int i7 = 29; i7 >= 3; i7--) {
                                            pid.g("BillingClient", by8.j(i7, "trying inapp apiVersion: "));
                                            iO = bundle == null ? uvcVar.o(i7, packageName, "inapp") : uvcVar.p(i7, packageName, "inapp", bundle);
                                            if (iO == 0) {
                                                qr0Var4.l = i7;
                                                pid.g("BillingClient", "mHighestLevelSupportedForInApp: " + i7);
                                                qr0.p(qr0Var4, qr0Var4.l);
                                                if (qr0Var4.l < 3) {
                                                    pid.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                                    i3 = 36;
                                                }
                                                i = i3;
                                                qr0.q(qr0Var4, iO);
                                                if (iO == 0) {
                                                    phdVar.c(0, z);
                                                    phdVar.d(b1e.i);
                                                } else {
                                                    tr0 tr0Var2 = b1e.b;
                                                    phdVar.b(tr0Var2, i, null, z, 0);
                                                    phdVar.d(tr0Var2);
                                                }
                                            }
                                        }
                                        qr0.p(qr0Var4, qr0Var4.l);
                                        if (qr0Var4.l < 3) {
                                            pid.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                            i3 = 36;
                                        }
                                        i = i3;
                                        qr0.q(qr0Var4, iO);
                                        if (iO == 0) {
                                            phdVar.c(0, z);
                                            phdVar.d(b1e.i);
                                        } else {
                                            tr0 tr0Var3 = b1e.b;
                                            phdVar.b(tr0Var3, i, null, z, 0);
                                            phdVar.d(tr0Var3);
                                        }
                                    }
                                } catch (Exception e7) {
                                    phdVar.f(e7, z);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return null;
            case 4:
                return ((z8e) this.b).a.getSharedPreferences("com.google.geo_sdk.PREFERENCES_FILE", 0);
            case 5:
                return ((yoe) this.b).b();
            case 6:
                return um6.c.a(((lte) this.b).g);
            case 7:
                return um6.c.a(((i1f) this.b).a);
            default:
                return um6.c.a(((z6f) this.b).g);
        }
    }
}
