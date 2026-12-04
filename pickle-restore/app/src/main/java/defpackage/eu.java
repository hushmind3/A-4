package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class eu extends iu {
    public float a;

    public eu(float f) {
        this.a = f;
    }

    @Override // defpackage.iu
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // defpackage.iu
    public final int b() {
        return 1;
    }

    @Override // defpackage.iu
    public final iu c() {
        return new eu(0.0f);
    }

    @Override // defpackage.iu
    public final void d() {
        this.a = 0.0f;
    }

    @Override // defpackage.iu
    public final void e(int i, float f) {
        if (i == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof eu) && ((eu) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
