package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.a;
import androidx.camera.core.impl.DeferrableSurface.SurfaceUnavailableException;
import androidx.concurrent.futures.b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class x8b {
    public final Object a = new Object();
    public final Size b;
    public final ic4 c;
    public final fe1 d;
    public final boolean e;
    public final v81 f;
    public final b g;
    public final v81 h;
    public final b i;
    public final b j;
    public final ir5 k;
    public gj0 l;
    public w8b m;
    public Executor n;

    static {
        Range range = cj0.h;
    }

    public x8b(Size size, fe1 fe1Var, boolean z, ic4 ic4Var, f8b f8bVar) {
        this.b = size;
        this.d = fe1Var;
        this.e = z;
        u4f.a("SurfaceRequest's DynamicRange must always be fully specified.", ic4Var.b());
        this.c = ic4Var;
        String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        AtomicReference atomicReference = new AtomicReference(null);
        b bVar = new b();
        bVar.c = new xc9();
        v81 v81Var = new v81(bVar);
        bVar.b = v81Var;
        bVar.a = je3.class;
        try {
            atomicReference.set(bVar);
            bVar.a = str.concat("-cancellation");
        } catch (Exception e) {
            v81Var.c(e);
        }
        b bVar2 = (b) atomicReference.get();
        bVar2.getClass();
        this.j = bVar2;
        AtomicReference atomicReference2 = new AtomicReference(null);
        b bVar3 = new b();
        bVar3.c = new xc9();
        v81 v81Var2 = new v81(bVar3);
        bVar3.b = v81Var2;
        bVar3.a = je3.class;
        try {
            atomicReference2.set(bVar3);
            bVar3.a = str.concat("-status");
        } catch (Exception e2) {
            v81Var2.c(e2);
        }
        this.h = v81Var2;
        int i = 0;
        v81Var2.a(new j85(i, v81Var2, new a(i, bVar2, v81Var)), h44.a());
        b bVar4 = (b) atomicReference2.get();
        bVar4.getClass();
        AtomicReference atomicReference3 = new AtomicReference(null);
        b bVar5 = new b();
        bVar5.c = new xc9();
        v81 v81Var3 = new v81(bVar5);
        bVar5.b = v81Var3;
        bVar5.a = je3.class;
        try {
            atomicReference3.set(bVar5);
            bVar5.a = str.concat("-Surface");
        } catch (Exception e3) {
            v81Var3.c(e3);
        }
        this.f = v81Var3;
        b bVar6 = (b) atomicReference3.get();
        bVar6.getClass();
        this.g = bVar6;
        ir5 ir5Var = new ir5(this, size);
        this.k = ir5Var;
        gr6 gr6VarG = bhe.g(ir5Var.e);
        v81Var3.a(new j85(i, v81Var3, new androidx.camera.core.b(gr6VarG, bVar4, str)), h44.a());
        gr6VarG.a(new qs3(this, 1), h44.a());
        h44 h44VarA = h44.a();
        AtomicReference atomicReference4 = new AtomicReference(null);
        v81 v81VarB = fee.b(new l00(18, this, atomicReference4));
        v81VarB.a(new j85(i, v81VarB, new r87(f8bVar, 19)), h44VarA);
        b bVar7 = (b) atomicReference4.get();
        bVar7.getClass();
        this.i = bVar7;
    }

    public final void a(final Surface surface, Executor executor, final oa3 oa3Var) {
        final int i = 0;
        if (!surface.isValid()) {
            executor.execute(new Runnable() { // from class: v8b
                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    Surface surface2 = surface;
                    oa3 oa3Var2 = oa3Var;
                    switch (i2) {
                        case 0:
                            oa3Var2.accept(new fj0(2, surface2));
                            break;
                        case 1:
                            oa3Var2.accept(new fj0(3, surface2));
                            break;
                        default:
                            oa3Var2.accept(new fj0(4, surface2));
                            break;
                    }
                }
            });
            return;
        }
        final int i2 = 1;
        if (!this.g.a(surface)) {
            v81 v81Var = this.f;
            if (!v81Var.isCancelled()) {
                u4f.e(null, v81Var.b.isDone());
                try {
                    v81Var.get();
                    executor.execute(new Runnable() { // from class: v8b
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3 = i2;
                            Surface surface2 = surface;
                            oa3 oa3Var2 = oa3Var;
                            switch (i3) {
                                case 0:
                                    oa3Var2.accept(new fj0(2, surface2));
                                    break;
                                case 1:
                                    oa3Var2.accept(new fj0(3, surface2));
                                    break;
                                default:
                                    oa3Var2.accept(new fj0(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i3 = 2;
                    executor.execute(new Runnable() { // from class: v8b
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i4 = i3;
                            Surface surface2 = surface;
                            oa3 oa3Var2 = oa3Var;
                            switch (i4) {
                                case 0:
                                    oa3Var2.accept(new fj0(2, surface2));
                                    break;
                                case 1:
                                    oa3Var2.accept(new fj0(3, surface2));
                                    break;
                                default:
                                    oa3Var2.accept(new fj0(4, surface2));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        a aVar = new a(i2, oa3Var, surface);
        v81 v81Var2 = this.h;
        v81Var2.a(new j85(i, v81Var2, aVar), executor);
    }

    public final void b(Executor executor, w8b w8bVar) {
        gj0 gj0Var;
        synchronized (this.a) {
            this.m = w8bVar;
            this.n = executor;
            gj0Var = this.l;
        }
        if (gj0Var != null) {
            executor.execute(new u8b(w8bVar, gj0Var, 1));
        }
    }

    public final boolean c() {
        return this.g.c(new DeferrableSurface$SurfaceUnavailableException("Surface request will not complete."));
    }
}
