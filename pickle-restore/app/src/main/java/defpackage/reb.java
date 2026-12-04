package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class reb implements wt {
    public final p3c a;
    public final ztb b;
    public Object c;
    public Object d;
    public iu e;
    public iu f;
    public final iu g;
    public long h;
    public iu i;

    public reb(bu buVar, ztb ztbVar, Object obj, Object obj2, iu iuVar) {
        this.a = buVar.a(ztbVar);
        this.b = ztbVar;
        this.c = obj2;
        this.d = obj;
        this.e = (iu) ztbVar.a.invoke(obj);
        Function1 function1 = ztbVar.a;
        this.f = (iu) function1.invoke(obj2);
        this.g = iuVar != null ? xpc.a(iuVar) : ((iu) function1.invoke(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.wt
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.wt
    public final long b() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long jB = this.a.b(this.e, this.f, this.g);
        this.h = jB;
        return jB;
    }

    @Override // defpackage.wt
    public final ztb c() {
        return this.b;
    }

    @Override // defpackage.wt
    public final iu d(long j) {
        if (!e(j)) {
            return this.a.i(j, this.e, this.f, this.g);
        }
        iu iuVar = this.i;
        if (iuVar != null) {
            return iuVar;
        }
        iu iuVarT = this.a.t(this.e, this.f, this.g);
        this.i = iuVarT;
        return iuVarT;
    }

    @Override // defpackage.wt
    public final Object f(long j) {
        if (e(j)) {
            return this.c;
        }
        iu iuVarR = this.a.r(j, this.e, this.f, this.g);
        int iB = iuVarR.b();
        for (int i = 0; i < iB; i++) {
            if (Float.isNaN(iuVarR.a(i))) {
                mq8.b("AnimationVector cannot contain a NaN. " + iuVarR + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.invoke(iuVarR);
    }

    @Override // defpackage.wt
    public final Object g() {
        return this.c;
    }

    public final void h(Object obj) {
        if (x16.d(obj, this.d)) {
            return;
        }
        this.d = obj;
        this.e = (iu) this.b.a.invoke(obj);
        this.i = null;
        this.h = -1L;
    }

    public final void i(Object obj) {
        if (x16.d(this.c, obj)) {
            return;
        }
        this.c = obj;
        this.f = (iu) this.b.a.invoke(obj);
        this.i = null;
        this.h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (b() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
