package defpackage;

import android.util.Log;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface.SurfaceClosedException;
import androidx.concurrent.futures.b;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pu3 {
    public static final boolean k;
    public static final AtomicInteger l;
    public static final AtomicInteger m;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public b d;
    public final v81 e;
    public b f;
    public final v81 g;
    public final Size h;
    public final int i;
    public Class j;

    static {
        new Size(0, 0);
        k = sme.l(3, "DeferrableSurface");
        l = new AtomicInteger(0);
        m = new AtomicInteger(0);
    }

    public pu3(int i, Size size) {
        final int i2 = 0;
        this.h = size;
        this.i = i;
        v81 v81VarB = fee.b(new t81(this) { // from class: ou3
            public final /* synthetic */ pu3 b;

            {
                this.b = this;
            }

            @Override // defpackage.t81
            public final Object e(b bVar) {
                int i3 = i2;
                pu3 pu3Var = this.b;
                switch (i3) {
                    case 0:
                        synchronized (pu3Var.a) {
                            pu3Var.d = bVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + pu3Var + ")";
                    default:
                        synchronized (pu3Var.a) {
                            pu3Var.f = bVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + pu3Var + ")";
                }
            }
        });
        this.e = v81VarB;
        final int i3 = 1;
        this.g = fee.b(new t81(this) { // from class: ou3
            public final /* synthetic */ pu3 b;

            {
                this.b = this;
            }

            @Override // defpackage.t81
            public final Object e(b bVar) {
                int i4 = i3;
                pu3 pu3Var = this.b;
                switch (i4) {
                    case 0:
                        synchronized (pu3Var.a) {
                            pu3Var.d = bVar;
                            break;
                        }
                        return "DeferrableSurface-termination(" + pu3Var + ")";
                    default:
                        synchronized (pu3Var.a) {
                            pu3Var.f = bVar;
                            break;
                        }
                        return "DeferrableSurface-close(" + pu3Var + ")";
                }
            }
        });
        if (sme.l(3, "DeferrableSurface")) {
            e(m.incrementAndGet(), l.get(), "Surface created");
            v81VarB.b.a(new ps3(4, this, Log.getStackTraceString(new Exception())), h44.a());
        }
    }

    public void a() {
        b bVar;
        synchronized (this.a) {
            try {
                if (this.c) {
                    bVar = null;
                } else {
                    this.c = true;
                    this.f.a(null);
                    if (this.b == 0) {
                        bVar = this.d;
                        this.d = null;
                    } else {
                        bVar = null;
                    }
                    if (sme.l(3, "DeferrableSurface")) {
                        sme.d("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bVar != null) {
            bVar.a(null);
        }
    }

    public final void b() {
        b bVar;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    bVar = this.d;
                    this.d = null;
                } else {
                    bVar = null;
                }
                if (sme.l(3, "DeferrableSurface")) {
                    sme.d("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.c + " " + this);
                    if (this.b == 0) {
                        e(m.get(), l.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bVar != null) {
            bVar.a(null);
        }
    }

    public final gr6 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new gr5(new DeferrableSurface$SurfaceClosedException("DeferrableSurface already closed.", this), 1);
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new DeferrableSurface$SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (sme.l(3, "DeferrableSurface")) {
                    if (this.b == 1) {
                        e(m.get(), l.incrementAndGet(), "New surface in use");
                    }
                    sme.d("DeferrableSurface", "use count+1, useCount=" + this.b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i, int i2, String str) {
        if (!k && sme.l(3, "DeferrableSurface")) {
            sme.d("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        sme.d("DeferrableSurface", str + "[total_surfaces=" + i + ", used_surfaces=" + i2 + "](" + this + "}");
    }

    public abstract gr6 f();
}
