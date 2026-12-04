package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jm4 implements dd9 {
    public final boolean a;
    public final boolean b;
    public final dd9 c;
    public final vl4 d;
    public final cb6 e;
    public int f;
    public boolean g;

    public jm4(dd9 dd9Var, boolean z, boolean z2, cb6 cb6Var, vl4 vl4Var) {
        n4f.d(dd9Var, "Argument must not be null");
        this.c = dd9Var;
        this.a = z;
        this.b = z2;
        this.e = cb6Var;
        n4f.d(vl4Var, "Argument must not be null");
        this.d = vl4Var;
    }

    @Override // defpackage.dd9
    public final int a() {
        return this.c.a();
    }

    public final synchronized void b() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    @Override // defpackage.dd9
    public final synchronized void c() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.c();
        }
    }

    public final void d() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.e(this.e, this);
        }
    }

    @Override // defpackage.dd9
    public final Class e() {
        return this.c.e();
    }

    @Override // defpackage.dd9
    public final Object get() {
        return this.c.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }
}
