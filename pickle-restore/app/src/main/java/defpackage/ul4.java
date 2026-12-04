package defpackage;

import android.os.Looper;
import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ul4 implements hc5 {
    public volatile Object a;
    public final Object b;

    public ul4(Looper looper, r17 r17Var, String str) {
        this.b = new rj5(looper);
        p4f.e(str);
        this.a = new ir6(r17Var, str);
    }

    public t44 a() {
        if (((t44) this.a) == null) {
            synchronized (this) {
                try {
                    if (((t44) this.a) == null) {
                        File cacheDir = ((tm) ((fo5) this.b).a).b.getCacheDir();
                        pda pdaVar = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            pdaVar = new pda(file);
                        }
                        this.a = pdaVar;
                    }
                    if (((t44) this.a) == null) {
                        this.a = new gr2(23);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (t44) this.a;
    }

    public void b(jr6 jr6Var) {
        ((Executor) this.b).execute(new q0e(10, this, jr6Var));
    }

    @Override // defpackage.hc5
    public Object get() {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        Object obj = ((hc5) this.b).get();
                        n4f.d(obj, "Argument must not be null");
                        this.a = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    public /* synthetic */ ul4(Object obj) {
        this.b = obj;
    }

    public ul4(z0e z0eVar) {
        this.b = v5e.a;
        p4f.e("GetCurrentLocation");
        this.a = new ir6(z0eVar, "GetCurrentLocation");
    }
}
