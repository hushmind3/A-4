package defpackage;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f8c {
    private final g8c impl = new g8c();

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        str.getClass();
        autoCloseable.getClass();
        g8c g8cVar = this.impl;
        if (g8cVar != null) {
            if (g8cVar.d) {
                g8c.a(autoCloseable);
                return;
            }
            synchronized (g8cVar.a) {
                autoCloseable2 = (AutoCloseable) g8cVar.b.put(str, autoCloseable);
            }
            g8c.a(autoCloseable2);
        }
    }

    public final void clear$lifecycle_viewmodel() {
        g8c g8cVar = this.impl;
        if (g8cVar != null && !g8cVar.d) {
            g8cVar.d = true;
            synchronized (g8cVar.a) {
                try {
                    Iterator it = g8cVar.b.values().iterator();
                    while (it.hasNext()) {
                        g8c.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = g8cVar.c.iterator();
                    while (it2.hasNext()) {
                        g8c.a((AutoCloseable) it2.next());
                    }
                    g8cVar.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        T t;
        str.getClass();
        g8c g8cVar = this.impl;
        if (g8cVar == null) {
            return null;
        }
        synchronized (g8cVar.a) {
            t = (T) g8cVar.b.get(str);
        }
        return t;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        autoCloseable.getClass();
        g8c g8cVar = this.impl;
        if (g8cVar != null) {
            if (g8cVar.d) {
                g8c.a(autoCloseable);
                return;
            }
            synchronized (g8cVar.a) {
                g8cVar.c.add(autoCloseable);
            }
        }
    }

    @sz3
    public void addCloseable(Closeable closeable) {
        closeable.getClass();
        g8c g8cVar = this.impl;
        if (g8cVar != null) {
            if (g8cVar.d) {
                g8c.a(closeable);
                return;
            }
            synchronized (g8cVar.a) {
                g8cVar.c.add(closeable);
            }
        }
    }
}
