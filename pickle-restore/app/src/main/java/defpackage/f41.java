package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class f41 extends i41 {
    public final byte[] d;

    public f41(byte[] bArr) {
        this.a = 0;
        bArr.getClass();
        this.d = bArr;
    }

    @Override // defpackage.i41
    public byte a(int i) {
        return this.d[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof i41) && size() == ((i41) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f41)) {
                return obj.equals(this);
            }
            f41 f41Var = (f41) obj;
            int i = this.a;
            int i2 = f41Var.a;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > f41Var.size()) {
                    o1c.e(size, size());
                    return false;
                }
                if (size > f41Var.size()) {
                    d21.i(f41Var.size(), qz3.m(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = f41Var.d;
                int iL = l() + size;
                int iL2 = l();
                int iL3 = f41Var.l();
                while (iL2 < iL) {
                    if (this.d[iL2] == bArr[iL3]) {
                        iL2++;
                        iL3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.i41
    public void h(byte[] bArr, int i) {
        System.arraycopy(this.d, 0, bArr, 0, i);
    }

    @Override // defpackage.i41
    public byte i(int i) {
        return this.d[i];
    }

    public int l() {
        return 0;
    }

    @Override // defpackage.i41
    public int size() {
        return this.d.length;
    }
}
