package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Trace;
import android.os.UserManager;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class cx4 {
    public static final Object j = new Object();
    public static final z30 k = new z30(0);
    public final Context a;
    public final String b;
    public final lx4 c;
    public final n03 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final sh6 g;
    public final ky8 h;
    public final CopyOnWriteArrayList i;

    public cx4(Context context, String str, lx4 lx4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        new CopyOnWriteArrayList();
        this.a = context;
        p4f.e(str);
        this.b = str;
        this.c = lx4Var;
        aj0 aj0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayListC = new wy0(16, context, new p87(ComponentDiscoveryService.class, 13)).c();
        Trace.endSection();
        Trace.beginSection("Runtime");
        lwb lwbVar = lwb.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(arrayListC);
        int i = 1;
        arrayList.add(new d03(new FirebaseCommonRegistrar(), i));
        arrayList.add(new d03(new ExecutorsRegistrar(), i));
        arrayList2.add(jz2.c(context, Context.class, new Class[0]));
        arrayList2.add(jz2.c(this, cx4.class, new Class[0]));
        arrayList2.add(jz2.c(lx4Var, lx4.class, new Class[0]));
        ag4 ag4Var = new ag4();
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.b.get()) {
            arrayList2.add(jz2.c(aj0Var, aj0.class, new Class[0]));
        }
        n03 n03Var = new n03(lwbVar, arrayList, arrayList2, ag4Var);
        this.d = n03Var;
        Trace.endSection();
        this.g = new sh6(new m03(2, this, context));
        this.h = n03Var.e(gq3.class);
        zw4 zw4Var = new zw4(this);
        a();
        if (atomicBoolean.get()) {
            vn0.e.a.get();
        }
        copyOnWriteArrayList.add(zw4Var);
        Trace.endSection();
    }

    public static cx4 b() {
        cx4 cx4Var;
        synchronized (j) {
            try {
                cx4Var = (cx4) k.get("[DEFAULT]");
                if (cx4Var == null) {
                    StringBuilder sb = new StringBuilder("Default FirebaseApp is not initialized in this process ");
                    String processName = t5f.a;
                    if (processName == null) {
                        processName = Application.getProcessName();
                        t5f.a = processName;
                    }
                    sb.append(processName);
                    sb.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
                    throw new IllegalStateException(sb.toString());
                }
                ((gq3) cx4Var.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return cx4Var;
    }

    public static cx4 e(Context context) {
        synchronized (j) {
            try {
                if (k.containsKey("[DEFAULT]")) {
                    return b();
                }
                lx4 lx4VarA = lx4.a(context);
                if (lx4VarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return f(context, lx4VarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static cx4 f(Context context, lx4 lx4Var) {
        cx4 cx4Var;
        AtomicReference atomicReference = ax4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ax4.a;
            if (atomicReference2.get() == null) {
                ax4 ax4Var = new ax4();
                do {
                    if (atomicReference2.compareAndSet(null, ax4Var)) {
                        vn0.a(application);
                        vn0 vn0Var = vn0.e;
                        vn0Var.getClass();
                        synchronized (vn0Var) {
                            vn0Var.c.add(ax4Var);
                        }
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (j) {
            z30 z30Var = k;
            p4f.j("FirebaseApp name [DEFAULT] already exists!", !z30Var.containsKey("[DEFAULT]"));
            p4f.i(context, "Application context cannot be null.");
            cx4Var = new cx4(context, "[DEFAULT]", lx4Var);
            z30Var.put("[DEFAULT]", cx4Var);
        }
        cx4Var.d();
        return cx4Var;
    }

    public final void a() {
        p4f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(dkd.c(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(dkd.c(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void d() {
        Context context = this.a;
        boolean zIsUserUnlocked = ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        String str = this.b;
        if (zIsUserUnlocked) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.q("[DEFAULT]".equals(str));
            ((gq3) this.h.get()).b();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = bx4.b;
        if (atomicReference.get() == null) {
            bx4 bx4Var = new bx4(context);
            while (!atomicReference.compareAndSet(null, bx4Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(bx4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cx4)) {
            return false;
        }
        cx4 cx4Var = (cx4) obj;
        cx4Var.a();
        return this.b.equals(cx4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        ms5 ms5Var = new ms5(this);
        ms5Var.d(this.b, "name");
        ms5Var.d(this.c, "options");
        return ms5Var.toString();
    }
}
