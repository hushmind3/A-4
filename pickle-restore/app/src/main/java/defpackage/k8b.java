package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.DeferrableSurface.SurfaceClosedException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class k8b {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final cj0 g;
    public int h;
    public int i;
    public x8b k;
    public j8b l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public k8b(int i, int i2, cj0 cj0Var, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = cj0Var;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new j8b(i2, cj0Var.a);
    }

    public final void a() {
        u4f.e("Edge is already closed.", !this.n);
    }

    public final void b() {
        aoe.h();
        this.l.a();
        this.n = true;
        this.o.clear();
        this.m.clear();
    }

    public final x8b c(fe1 fe1Var, boolean z) {
        aoe.h();
        a();
        cj0 cj0Var = this.g;
        Size size = cj0Var.a;
        ic4 ic4Var = cj0Var.c;
        int i = 0;
        x8b x8bVar = new x8b(size, fe1Var, z, ic4Var, new f8b(this, i));
        try {
            ir5 ir5Var = x8bVar.k;
            j8b j8bVar = this.l;
            if (j8bVar.g(ir5Var, new g8b(j8bVar, i))) {
                bhe.g(j8bVar.e).a(new h8b(ir5Var, i), h44.a());
            }
            this.k = x8bVar;
            e();
            return x8bVar;
        } catch (DeferrableSurface$SurfaceClosedException e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            x8bVar.c();
            throw e2;
        }
    }

    public final void d() {
        boolean z;
        aoe.h();
        a();
        j8b j8bVar = this.l;
        aoe.h();
        if (j8bVar.p == null) {
            synchronized (j8bVar.a) {
                z = j8bVar.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new j8b(this.a, this.g.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        w8b w8bVar;
        Executor executor;
        aoe.h();
        gj0 gj0Var = new gj0(this.d, this.i, this.h, this.c, this.b, this.e);
        x8b x8bVar = this.k;
        int i = 0;
        if (x8bVar != null) {
            synchronized (x8bVar.a) {
                x8bVar.l = gj0Var;
                w8bVar = x8bVar.m;
                executor = x8bVar.n;
            }
            if (w8bVar != null && executor != null) {
                executor.execute(new u8b(w8bVar, gj0Var, i));
            }
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oa3) obj).accept(gj0Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SurfaceEdge{targets=");
        sb.append(this.f);
        sb.append(", format=");
        sb.append(this.a);
        sb.append(", resolution=");
        sb.append(this.g.a);
        sb.append(", cropRect=");
        sb.append(this.d);
        sb.append(", rotationDegrees=");
        sb.append(this.i);
        sb.append(", mirroring=");
        sb.append(this.e);
        sb.append(", sensorToBufferTransform= ");
        Matrix matrix = this.b;
        sb.append(matrix);
        sb.append(", rotationInTransform= ");
        sb.append(mrb.b(matrix));
        sb.append(", isMirrorInTransform= ");
        sb.append(mrb.e(matrix));
        sb.append(", isClosed=");
        return by8.o(sb, this.n, '}');
    }
}
