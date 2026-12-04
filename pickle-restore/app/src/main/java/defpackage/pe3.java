package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pe3 extends g2 implements le3 {
    public static final oe3 b = new oe3(ag4.c, new bi2(25));

    public pe3() {
        super(ag4.c);
    }

    public abstract void f(kotlin.coroutines.CoroutineContext ne3Var, Runnable runnable);

    @Override // defpackage.g2, defpackage.ne3
    public final le3 get(me3 me3Var) {
        le3 le3Var;
        me3Var.getClass();
        if (me3Var instanceof oe3) {
            oe3 oe3Var = (oe3) me3Var;
            me3 me3Var2 = this.a;
            me3Var2.getClass();
            if ((me3Var2 == oe3Var || oe3Var.b == me3Var2) && (le3Var = (le3) oe3Var.a.invoke(this)) != null) {
                return le3Var;
            }
        } else if (ag4.c == me3Var) {
            return this;
        }
        return null;
    }

    public void h(kotlin.coroutines.CoroutineContext ne3Var, Runnable runnable) {
        pce.e(this, ne3Var, runnable);
    }

    @Override // defpackage.g2, defpackage.ne3
    public final kotlin.coroutines.CoroutineContext minusKey(me3 me3Var) {
        me3Var.getClass();
        if (me3Var instanceof oe3) {
            oe3 oe3Var = (oe3) me3Var;
            me3 me3Var2 = this.a;
            me3Var2.getClass();
            if ((me3Var2 != oe3Var && oe3Var.b != me3Var2) || ((le3) oe3Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (ag4.c != me3Var) {
            return this;
        }
        return tj4.a;
    }

    public boolean s(kotlin.coroutines.CoroutineContext ne3Var) {
        return !(this instanceof bxb);
    }

    public pe3 t(int i) {
        vke.h(i);
        return new ho6(this, i);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + fn3.h(this);
    }
}
