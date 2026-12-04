package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class kmb {
    public final int a;
    public final fl7 b;
    public final Function1 c;
    public kmb d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ qy6 h;

    public kmb(qy6 qy6Var, int i, fl7 fl7Var, Function1 function1) {
        this.h = qy6Var;
        this.a = i;
        this.b = fl7Var;
        this.c = function1;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        s99 s99Var;
        s99 s99Var2;
        long j5 = this.h.d;
        fl7 fl7Var = this.b;
        kz7 kz7VarG = m1f.g(fl7Var, 2);
        yg6 yg6VarI = m1f.i(fl7Var);
        boolean zJ = yg6VarI.J();
        i9 i9Var = yg6VarI.T1;
        if (zJ) {
            if (((kz7) i9Var.e) != kz7VarG) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
                long j6 = kz7VarG.c;
                kz7 kz7Var = (kz7) i9Var.e;
                kz7Var.getClass();
                long jG = pca.g(kz7Var.J(kz7VarG, jFloatToRawIntBits));
                s99Var = new s99(jG, (4294967295L & ((long) (((int) (jG & 4294967295L)) + ((int) (j6 & 4294967295L))))) | (((long) (((int) (jG >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, fl7Var);
            } else {
                s99Var = new s99(j, j2, j3, j4, j5, fArr, fl7Var);
            }
            s99Var2 = s99Var;
        } else {
            s99Var2 = null;
        }
        if (s99Var2 == null) {
            return;
        }
        this.c.invoke(s99Var2);
    }

    public final void b() {
        qy6 qy6Var = this.h;
        bq7 bq7Var = (bq7) qy6Var.e;
        int i = this.a;
        kmb kmbVar = (kmb) bq7Var.g(i);
        if (kmbVar != null) {
            if (kmbVar == this) {
                kmb kmbVar2 = this.d;
                this.d = null;
                if (kmbVar2 == null) {
                    yg6 yg6VarI = m1f.i(this.b.a);
                    if (yg6VarI.g) {
                        ((vk) bh6.a(yg6VarI)).getRectManager().b.I(yg6VarI.b, false);
                        return;
                    }
                    return;
                }
                int iD = bq7Var.d(i);
                Object[] objArr = bq7Var.c;
                Object obj = objArr[iD];
                bq7Var.b[iD] = i;
                objArr[iD] = kmbVar2;
                return;
            }
            int iD2 = bq7Var.d(i);
            Object[] objArr2 = bq7Var.c;
            Object obj2 = objArr2[iD2];
            bq7Var.b[iD2] = i;
            objArr2[iD2] = kmbVar;
            while (true) {
                kmb kmbVar3 = kmbVar.d;
                if (kmbVar3 == null) {
                    break;
                }
                if (kmbVar3 == this) {
                    kmbVar.d = this.d;
                    this.d = null;
                    return;
                }
                kmbVar = kmbVar3;
            }
        }
        kmb kmbVar4 = (kmb) qy6Var.f;
        if (kmbVar4 == this) {
            qy6Var.f = kmbVar4.d;
            this.d = null;
            return;
        }
        kmb kmbVar5 = kmbVar4 != null ? kmbVar4.d : null;
        while (true) {
            kmb kmbVar6 = kmbVar4;
            kmbVar4 = kmbVar5;
            if (kmbVar4 == null) {
                return;
            }
            if (kmbVar4 == this) {
                if (kmbVar6 != null) {
                    kmbVar6.d = kmbVar4.d;
                }
                this.d = null;
                return;
            }
            kmbVar5 = kmbVar4.d;
        }
    }
}
