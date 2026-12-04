package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends y0 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(int i, Class cls) {
        super(0, cls);
        this.c = i;
    }

    @Override // defpackage.y0
    public q0 c(t0 t0Var) {
        switch (this.c) {
            case 0:
                return t0Var.A();
            case 1:
            case 2:
            case 3:
            default:
                return super.c(t0Var);
            case 4:
                return t0Var.B();
            case 5:
                return t0Var;
            case 6:
                return t0Var.C();
        }
    }

    @Override // defpackage.y0
    public q0 d(nj3 nj3Var) {
        switch (this.c) {
            case 0:
                return x.v(nj3Var.a);
            case 1:
                return new ij3(nj3Var.a);
            case 2:
                return new g0(nj3Var.a);
            case 3:
                byte[] bArr = nj3Var.a;
                int length = bArr.length;
                m0.w(length);
                return m0.x(length, false, bArr);
            case 4:
                return nj3Var;
            default:
                return super.d(nj3Var);
        }
    }
}
