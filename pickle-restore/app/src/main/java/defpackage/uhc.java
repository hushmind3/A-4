package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class uhc {
    public jd4 a;
    public shc b;

    public abstract jd4 a();

    public abstract shc b();

    public final synchronized jd4 c() {
        jd4 jd4VarA;
        jd4VarA = this.a;
        if (jd4VarA == null) {
            jd4VarA = a();
            this.a = jd4VarA;
        }
        return jd4VarA;
    }

    public final synchronized shc d() {
        shc shcVarB;
        shcVarB = this.b;
        if (shcVarB == null) {
            shcVarB = b();
            this.b = shcVarB;
        }
        return shcVarB;
    }
}
