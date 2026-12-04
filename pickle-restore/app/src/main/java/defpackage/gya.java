package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class gya implements uw4 {
    public final float a;
    public final float b;
    public final Object c;

    public /* synthetic */ gya(Object obj, int i) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gya) {
            gya gyaVar = (gya) obj;
            if (gyaVar.a == this.a && gyaVar.b == this.b && x16.d(gyaVar.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bu
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final z76 a(ztb ztbVar) {
        Object obj = this.c;
        return new z76(this.a, this.b, obj == null ? null : (iu) ztbVar.a.invoke(obj));
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + x7b.f((obj != null ? obj.hashCode() : 0) * 31, this.a, 31);
    }

    public gya(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }
}
