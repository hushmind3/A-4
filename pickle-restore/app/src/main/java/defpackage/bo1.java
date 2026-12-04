package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bo1 implements e85 {
    public final kotlin.coroutines.CoroutineContext a;
    public final int b;
    public final j11 c;

    public bo1(kotlin.coroutines.CoroutineContext ne3Var, int i, j11 j11Var) {
        this.a = ne3Var;
        this.b = i;
        this.c = j11Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.e85
    public final jz4 b(kotlin.coroutines.CoroutineContext ne3Var, int i, j11 j11Var) {
        kotlin.coroutines.CoroutineContext ne3Var2 = this.a;
        kotlin.coroutines.CoroutineContext ne3VarPlus = ne3Var.plus(ne3Var2);
        j11 j11Var2 = j11.a;
        j11 j11Var3 = this.c;
        int i2 = this.b;
        if (j11Var == j11Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            j11Var = j11Var3;
        }
        return (x16.d(ne3VarPlus, ne3Var2) && i == i2 && j11Var == j11Var3) ? this : i(ne3VarPlus, i, j11Var);
    }

    @Override // defpackage.jz4
    public Object collect(mz4 mz4Var, kotlin.coroutines.Continuation<Object> lc3Var) {
        Object objE = zye.e(new r1(mz4Var, this, null, 26), lc3Var);
        return objE == af3.a ? objE : kxb.a;
    }

    public String g() {
        return null;
    }

    public abstract Object h(qu8 qu8Var, kotlin.coroutines.Continuation<Object> lc3Var);

    public abstract bo1 i(kotlin.coroutines.CoroutineContext ne3Var, int i, j11 j11Var);

    public jz4 j() {
        return null;
    }

    public yn1 k(kotlinx.coroutines.CoroutineScope ye3Var) {
        int i = this.b;
        if (i == -3) {
            i = -2;
        }
        kotlin.jvm.functions.Function2<Object, Object, Object> lj1Var = new lj1(this, null, 2);
        qu8 qu8Var = new qu8(oye.e(ye3Var, this.a), uhe.a(i, this.c, null, 4));
        qu8Var.i0(cf3.c, qu8Var, lj1Var);
        return qu8Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strG = g();
        if (strG != null) {
            arrayList.add(strG);
        }
        tj4 tj4Var = tj4.a;
        kotlin.coroutines.CoroutineContext ne3Var = this.a;
        if (ne3Var != tj4Var) {
            arrayList.add("context=" + ne3Var);
        }
        int i = this.b;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        j11 j11Var = j11.a;
        j11 j11Var2 = this.c;
        if (j11Var2 != j11Var) {
            arrayList.add("onBufferOverflow=" + j11Var2);
        }
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append('[');
        return qz3.l(sb, zs2.P(arrayList, ", ", null, null, null, 62), ']');
    }
}
