package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class im4 implements cb6 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final cb6 g;
    public final m51 h;
    public final g78 i;
    public int j;

    public im4(Object obj, cb6 cb6Var, int i, int i2, m51 m51Var, Class cls, Class cls2, g78 g78Var) {
        n4f.d(obj, "Argument must not be null");
        this.b = obj;
        this.g = cb6Var;
        this.c = i;
        this.d = i2;
        this.h = m51Var;
        this.e = cls;
        n4f.d(cls2, "Transcode class must not be null");
        this.f = cls2;
        this.i = g78Var;
    }

    @Override // defpackage.cb6
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.cb6
    public final boolean equals(Object obj) {
        if (!(obj instanceof im4)) {
            return false;
        }
        im4 im4Var = (im4) obj;
        return this.b.equals(im4Var.b) && this.g.equals(im4Var.g) && this.d == im4Var.d && this.c == im4Var.c && this.h.equals(im4Var.h) && this.e.equals(im4Var.e) && this.f.equals(im4Var.f) && this.i.equals(im4Var.i);
    }

    @Override // defpackage.cb6
    public final int hashCode() {
        int i = this.j;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.j = iHashCode;
        int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
        this.j = iHashCode2;
        int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
        this.j = iHashCode3;
        int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
        this.j = iHashCode4;
        int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
        this.j = iHashCode5;
        int iHashCode6 = this.i.b.hashCode() + (iHashCode5 * 31);
        this.j = iHashCode6;
        return iHashCode6;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
