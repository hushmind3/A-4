package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class cna implements rb9 {
    public static final boolean B = Log.isLoggable("GlideRequest", 2);
    public int A;
    public final String a;
    public final r9 b;
    public final Object c;
    public final ac9 d;
    public final cc5 e;
    public final Object f;
    public final Class g;
    public final lp0 h;
    public final int i;
    public final int j;
    public final vt8 k;
    public final peb l;
    public final List m;
    public final h76 n;
    public final h44 o;
    public dd9 p;
    public qp2 q;
    public long r;
    public volatile vl4 s;
    public Drawable t;
    public Drawable u;
    public Drawable v;
    public int w;
    public int x;
    public boolean y;
    public final RuntimeException z;

    public cna(Context context, cc5 cc5Var, Object obj, Object obj2, Class cls, lp0 lp0Var, int i, int i2, vt8 vt8Var, peb pebVar, ArrayList arrayList, ac9 ac9Var, vl4 vl4Var) {
        h76 h76Var = zy7.a;
        h44 h44Var = xee.a;
        this.a = B ? String.valueOf(hashCode()) : null;
        this.b = new r9();
        this.c = obj;
        this.e = cc5Var;
        this.f = obj2;
        this.g = cls;
        this.h = lp0Var;
        this.i = i;
        this.j = i2;
        this.k = vt8Var;
        this.l = pebVar;
        this.m = arrayList;
        this.d = ac9Var;
        this.s = vl4Var;
        this.n = h76Var;
        this.o = h44Var;
        this.A = 1;
        if (this.z == null && ((Map) cc5Var.g.b).containsKey(bc5.class)) {
            this.z = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // defpackage.rb9
    public final boolean a() {
        boolean z;
        synchronized (this.c) {
            z = this.A == 4;
        }
        return z;
    }

    public final void b() {
        if (this.y) {
            in3.j("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            return;
        }
        this.b.a();
        this.l.c(this);
        qp2 qp2Var = this.q;
        if (qp2Var != null) {
            synchronized (((vl4) qp2Var.d)) {
                ((hm4) qp2Var.b).g((cna) qp2Var.c);
            }
            this.q = null;
        }
    }

    public final Drawable c() {
        Drawable drawable = this.u;
        if (drawable != null) {
            return drawable;
        }
        this.h.getClass();
        this.u = null;
        return null;
    }

    @Override // defpackage.rb9
    public final void clear() {
        synchronized (this.c) {
            try {
                if (this.y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                if (this.A == 6) {
                    return;
                }
                b();
                dd9 dd9Var = this.p;
                if (dd9Var != null) {
                    this.p = null;
                } else {
                    dd9Var = null;
                }
                ac9 ac9Var = this.d;
                if (ac9Var == null || ac9Var.d(this)) {
                    this.l.j(c());
                }
                this.A = 6;
                if (dd9Var != null) {
                    this.s.getClass();
                    vl4.f(dd9Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(String str) {
        StringBuilder sbL = mg1.l(str, " this: ");
        sbL.append(this.a);
        Log.v("GlideRequest", sbL.toString());
    }

    @Override // defpackage.rb9
    public final void e() {
        synchronized (this.c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rb9
    public final boolean f(rb9 rb9Var) {
        int i;
        int i2;
        Object obj;
        Class cls;
        lp0 lp0Var;
        vt8 vt8Var;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        lp0 lp0Var2;
        vt8 vt8Var2;
        int size2;
        boolean zEquals;
        boolean zH;
        if (!(rb9Var instanceof cna)) {
            return false;
        }
        synchronized (this.c) {
            try {
                i = this.i;
                i2 = this.j;
                obj = this.f;
                cls = this.g;
                lp0Var = this.h;
                vt8Var = this.k;
                List list = this.m;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        cna cnaVar = (cna) rb9Var;
        synchronized (cnaVar.c) {
            try {
                i3 = cnaVar.i;
                i4 = cnaVar.j;
                obj2 = cnaVar.f;
                cls2 = cnaVar.g;
                lp0Var2 = cnaVar.h;
                vt8Var2 = cnaVar.k;
                List list2 = cnaVar.m;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i == i3 && i2 == i4) {
            if (obj == null) {
                zEquals = obj2 == null;
            } else {
                zEquals = obj.equals(obj2);
            }
            if (zEquals && cls.equals(cls2)) {
                if (lp0Var == null) {
                    zH = lp0Var2 == null;
                } else {
                    zH = lp0Var.h(lp0Var2);
                }
                if (zH && vt8Var == vt8Var2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void g(GlideException glideException, int i) {
        Drawable drawableC;
        this.b.a();
        synchronized (this.c) {
            try {
                glideException.getClass();
                this.e.getClass();
                if (4 <= i) {
                    Log.w("Glide", "Load failed for [" + this.f + "] with dimensions [" + this.w + "x" + this.x + "]", glideException);
                    glideException.d();
                }
                Drawable drawable = null;
                this.q = null;
                this.A = 5;
                ac9 ac9Var = this.d;
                if (ac9Var != null) {
                    ac9Var.i(this);
                }
                boolean z = true;
                this.y = true;
                try {
                    List<l4f> list = this.m;
                    if (list != null) {
                        for (l4f l4fVar : list) {
                            ac9 ac9Var2 = this.d;
                            if (ac9Var2 != null) {
                                ac9Var2.getRoot().a();
                            }
                            oh1 oh1Var = l4fVar.a;
                            if (oh1Var.t() instanceof c08) {
                                oh1Var.resumeWith(kxb.a);
                            }
                        }
                    }
                    ac9 ac9Var3 = this.d;
                    if (ac9Var3 != null && !ac9Var3.b(this)) {
                        z = false;
                    }
                    if (z) {
                        if (this.f != null) {
                            drawableC = null;
                        } else {
                            drawableC = this.v;
                            if (drawableC == null) {
                                this.h.getClass();
                                this.v = null;
                                drawableC = null;
                            }
                        }
                        if (drawableC == null) {
                            Drawable drawable2 = this.t;
                            if (drawable2 == null) {
                                this.h.getClass();
                                this.t = null;
                            } else {
                                drawable = drawable2;
                            }
                            drawableC = drawable;
                        }
                        if (drawableC == null) {
                            drawableC = c();
                        }
                        this.l.h(drawableC);
                    }
                    this.y = false;
                } catch (Throwable th) {
                    this.y = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.rb9
    public final boolean h() {
        boolean z;
        synchronized (this.c) {
            z = this.A == 6;
        }
        return z;
    }

    public final void i(dd9 dd9Var, int i) {
        this.b.a();
        dd9 dd9Var2 = null;
        try {
            synchronized (this.c) {
                try {
                    this.q = null;
                    if (dd9Var == null) {
                        g(new GlideException("Expected to receive a Resource<R> with an object of " + this.g + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = dd9Var.get();
                    try {
                        if (obj == null || !this.g.isAssignableFrom(obj.getClass())) {
                            this.p = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.g);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(dd9Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            g(new GlideException(sb.toString()), 5);
                        } else {
                            ac9 ac9Var = this.d;
                            if (ac9Var == null || ac9Var.c(this)) {
                                l(dd9Var, obj, i);
                                return;
                            } else {
                                this.p = null;
                                this.A = 4;
                            }
                        }
                        this.s.getClass();
                        vl4.f(dd9Var);
                    } catch (Throwable th) {
                        dd9Var2 = dd9Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (dd9Var2 != null) {
                this.s.getClass();
                vl4.f(dd9Var2);
            }
            throw th3;
        }
    }

    @Override // defpackage.rb9
    public final boolean isRunning() {
        boolean z;
        synchronized (this.c) {
            int i = this.A;
            z = i == 2 || i == 3;
        }
        return z;
    }

    @Override // defpackage.rb9
    public final void j() {
        synchronized (this.c) {
            try {
                if (this.y) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                int i = z27.b;
                this.r = SystemClock.elapsedRealtimeNanos();
                if (this.f == null) {
                    if (i1c.k(this.i, this.j)) {
                        this.w = this.i;
                        this.x = this.j;
                    }
                    Drawable drawable = this.v;
                    if (drawable == null) {
                        this.h.getClass();
                        drawable = null;
                        this.v = null;
                    }
                    g(new GlideException("Received null model"), drawable == null ? 5 : 3);
                    return;
                }
                int i2 = this.A;
                if (i2 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i2 == 4) {
                    i(this.p, 5);
                    return;
                }
                List<l4f> list = this.m;
                if (list != null) {
                    for (l4f l4fVar : list) {
                    }
                }
                this.A = 3;
                if (i1c.k(this.i, this.j)) {
                    m(this.i, this.j);
                } else {
                    this.l.d(this);
                }
                int i3 = this.A;
                if (i3 == 2 || i3 == 3) {
                    ac9 ac9Var = this.d;
                    if (ac9Var == null || ac9Var.b(this)) {
                        this.l.i(c());
                    }
                }
                if (B) {
                    d("finished run method in " + z27.a(this.r));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rb9
    public final boolean k() {
        boolean z;
        synchronized (this.c) {
            z = this.A == 4;
        }
        return z;
    }

    public final void l(dd9 dd9Var, Object obj, int i) {
        ac9 ac9Var = this.d;
        if (ac9Var != null) {
            ac9Var.getRoot().a();
        }
        this.A = 4;
        this.p = dd9Var;
        this.e.getClass();
        if (ac9Var != null) {
            ac9Var.g(this);
        }
        this.y = true;
        try {
            List<l4f> list = this.m;
            if (list != null) {
                for (l4f l4fVar : list) {
                    l4fVar.getClass();
                    oh1 oh1Var = l4fVar.a;
                    if (oh1Var.t() instanceof c08) {
                        oh1Var.resumeWith(kxb.a);
                    }
                }
            }
            this.n.getClass();
            this.l.g(obj);
        } finally {
            this.y = false;
        }
    }

    public final void m(int i, int i2) throws Throwable {
        Object obj;
        int iRound = i;
        this.b.a();
        Object obj2 = this.c;
        synchronized (obj2) {
            try {
                try {
                    boolean z = B;
                    if (z) {
                        d("Got onSizeReady in " + z27.a(this.r));
                    }
                    if (this.A != 3) {
                        return;
                    }
                    this.A = 2;
                    this.h.getClass();
                    if (iRound != Integer.MIN_VALUE) {
                        iRound = Math.round(iRound * 1.0f);
                    }
                    this.w = iRound;
                    this.x = i2 == Integer.MIN_VALUE ? i2 : Math.round(1.0f * i2);
                    if (z) {
                        d("finished setup for calling load in " + z27.a(this.r));
                    }
                    vl4 vl4Var = this.s;
                    cc5 cc5Var = this.e;
                    Object obj3 = this.f;
                    lp0 lp0Var = this.h;
                    try {
                        try {
                            try {
                                try {
                                    this.q = vl4Var.a(cc5Var, obj3, lp0Var.g, this.w, this.x, lp0Var.y1, this.g, this.k, lp0Var.b, lp0Var.Z, lp0Var.X, lp0Var.C1, lp0Var.Y, lp0Var.d, lp0Var.D1, this, this.o);
                                    if (this.A != 2) {
                                        this.q = null;
                                    }
                                    if (z) {
                                        d("finished onSizeReady in " + z27.a(this.r));
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    obj = obj2;
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                obj = obj2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            obj = obj2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        obj = obj2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.c) {
            obj = this.f;
            cls = this.g;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
