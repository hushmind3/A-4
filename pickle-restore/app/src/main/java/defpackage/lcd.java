package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lcd extends kcd {
    public final byte[] c;

    public lcd(byte[] bArr) {
        bArr.getClass();
        this.c = bArr;
    }

    @Override // defpackage.mcd
    public final byte a(int i) {
        return this.c[i];
    }

    @Override // defpackage.mcd
    public final int c() {
        return this.c.length;
    }

    @Override // defpackage.mcd
    public final kcd f(int i, int i2) {
        byte[] bArr = this.c;
        int iP = mcd.p(0, i2, bArr.length);
        return iP == 0 ? mcd.b : new jcd(bArr, 0, iP);
    }

    @Override // defpackage.mcd
    public final void h(byte[] bArr, int i) {
        System.arraycopy(this.c, 0, bArr, 0, i);
    }

    @Override // defpackage.mcd
    public final void i(gp0 gp0Var) {
        byte[] bArr = this.c;
        gp0Var.d0(bArr, 0, bArr.length);
    }

    @Override // defpackage.mcd
    public final boolean j(mcd mcdVar) {
        boolean z = mcdVar instanceof lcd;
        byte[] bArr = this.c;
        if (z) {
            return Arrays.equals(bArr, ((lcd) mcdVar).c);
        }
        boolean z2 = mcdVar instanceof jcd;
        if (!z2) {
            return mcdVar.j(this);
        }
        jcd jcdVar = (jcd) mcdVar;
        int i = jcdVar.e;
        int length = bArr.length;
        if (length > i) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i) {
            if (z) {
                return mcd.q(0, 0, length, bArr, ((lcd) mcdVar).c);
            }
            if (!z2) {
                return mcdVar.f(0, length).equals(f(0, length));
            }
            return mcd.q(0, jcdVar.d, length, bArr, jcdVar.c);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // defpackage.mcd
    public final int l(int i, int i2) {
        return kdd.b(i, this.c, 0, i2);
    }
}
