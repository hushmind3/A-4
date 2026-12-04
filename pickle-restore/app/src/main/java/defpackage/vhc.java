package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vhc extends i0 {
    public final nj3 a;
    public final jd4 b;
    public be4 c;

    public vhc(be4 be4Var) {
        this.c = be4Var.l();
        this.a = new nj3(be4Var.e());
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return this.a;
    }

    public final synchronized be4 l() {
        be4 be4VarL;
        be4VarL = this.c;
        if (be4VarL == null) {
            be4VarL = this.b.g(this.a.a).l();
            this.c = be4VarL;
        }
        return be4VarL;
    }

    public vhc(jd4 jd4Var, byte[] bArr) {
        this.b = jd4Var;
        this.a = new nj3(o2d.d(bArr));
    }
}
