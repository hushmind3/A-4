package defpackage;

import android.content.res.TypedArray;
import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class m8b implements AutoCloseable {
    public boolean X;
    public boolean Y;
    public final u2b a;
    public final my8 b;
    public final sg1 c;
    public final Map d;
    public final Object e;
    public final LinkedHashMap f;
    public final LinkedHashMap g;

    public m8b(u2b u2bVar, ny3 ny3Var, sg1 sg1Var, Map map) {
        ny3Var.getClass();
        map.getClass();
        this.a = u2bVar;
        this.b = ny3Var;
        this.c = sg1Var;
        this.d = map;
        this.e = new Object();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ((cq5) entry.getValue()).getClass();
            linkedHashMap.put(key, null);
        }
        this.f = linkedHashMap;
        this.g = new LinkedHashMap();
        this.X = true;
    }

    public final void a() {
        Map linkedHashMap;
        synchronized (this.e) {
            linkedHashMap = new LinkedHashMap();
            loop0: for (s2b s2bVar : this.a.c) {
                ArrayList arrayList = s2bVar.l;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    og1 og1Var = (og1) obj;
                    Surface surface = (Surface) this.f.get(new v2b(og1Var.a));
                    if (surface == null) {
                        if (!(s2bVar.f != null)) {
                            linkedHashMap = wj4.a;
                            break loop0;
                        }
                    } else {
                        linkedHashMap.put(new v2b(og1Var.a), surface);
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        x91 x91Var = (x91) this.b.get();
        x91Var.getClass();
        synchronized (x91Var.q) {
            if (x91Var.c()) {
                return;
            }
            x91Var.A = linkedHashMap;
            yj1 yj1Var = x91Var.z;
            if (yj1Var != null) {
                yj1Var.d(linkedHashMap);
            }
        }
    }

    public final void c() {
        synchronized (this.e) {
            try {
                if (this.Y) {
                    throw new IllegalStateException("Check failed.");
                }
                for (Surface surface : this.f.values()) {
                    this.g.put(surface, this.c.a(surface));
                }
                this.X = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        boolean zIsTerminated;
        synchronized (this.e) {
            if (this.Y) {
                return;
            }
            this.Y = true;
            this.f.clear();
            List<AutoCloseable> listO0 = zs2.o0(this.g.values());
            this.g.clear();
            for (AutoCloseable autoCloseable : listO0) {
                if (autoCloseable instanceof AutoCloseable) {
                    autoCloseable.close();
                } else if (autoCloseable instanceof ExecutorService) {
                    ExecutorService executorService = (ExecutorService) autoCloseable;
                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                        executorService.shutdown();
                        boolean z = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z) {
                                    executorService.shutdownNow();
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else {
                    if (!(autoCloseable instanceof TypedArray)) {
                        zq9.b();
                        return;
                    }
                    ((TypedArray) autoCloseable).recycle();
                }
            }
        }
    }

    public final void f() throws Exception {
        List<AutoCloseable> listO0;
        boolean zIsTerminated;
        synchronized (this.e) {
            this.X = false;
            listO0 = zs2.o0(this.g.values());
            this.g.clear();
        }
        for (AutoCloseable autoCloseable : listO0) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else if (autoCloseable instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else {
                if (!(autoCloseable instanceof TypedArray)) {
                    zq9.b();
                    return;
                }
                ((TypedArray) autoCloseable).recycle();
            }
        }
    }
}
