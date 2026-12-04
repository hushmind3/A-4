package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends cv {
    public final Object b;

    public l(boolean z, kd4 kd4Var) {
        super(z);
        if (kd4Var != null) {
            this.b = kd4Var;
        } else {
            mn5.u("'parameters' cannot be null");
            throw null;
        }
    }

    public /* synthetic */ l(Object obj, boolean z) {
        super(z);
        this.b = obj;
    }

    public l(zg5 zg5Var) {
        super(true);
        this.b = zg5Var;
    }
}
