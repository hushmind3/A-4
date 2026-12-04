package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mj7 {
    public final rk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final mj7 e;
    public final int f;

    public mj7(v20 v20Var, rk7 rk7Var, int i, int i2, int i3, mj7 mj7Var, d4c d4cVar) {
        this.a = rk7Var;
        this.b = i;
        rk7 rk7Var2 = rk7.BYTE;
        int i4 = (rk7Var == rk7Var2 || mj7Var == null) ? i2 : mj7Var.c;
        this.c = i4;
        this.d = i3;
        this.e = mj7Var;
        boolean z = false;
        int iA = mj7Var != null ? mj7Var.f : 0;
        if ((rk7Var == rk7Var2 && mj7Var == null && i4 != 0) || (mj7Var != null && i4 != mj7Var.c)) {
            z = true;
        }
        iA = (mj7Var == null || rk7Var != mj7Var.a || z) ? iA + rk7Var.a(d4cVar) + 4 : iA;
        int iOrdinal = rk7Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                iA += i3 != 1 ? 11 : 6;
            } else if (iOrdinal == 4) {
                iA += ((String) v20Var.c).substring(i, i3 + i).getBytes(((td4) v20Var.d).a[i2].charset()).length * 8;
                if (z) {
                    iA += 12;
                }
            } else if (iOrdinal == 6) {
                iA += 13;
            }
        } else {
            iA += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = iA;
    }
}
