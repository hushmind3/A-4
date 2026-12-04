package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public final short a;
    public final byte[] b;
    public final byte[] c;
    public long d = 0;
    public final h e;

    public g(short s, byte[] bArr, byte[] bArr2) {
        this.b = bArr;
        this.c = bArr2;
        this.a = s;
        if (s != 1 && s != 2) {
            if (s != 3) {
                return;
            }
            this.e = new bn1();
        } else {
            j jVarH = j.h();
            k85 k85Var = new k85();
            kr9 kr9Var = new kr9(23, false);
            k85Var.a = jVarH;
            k85Var.b = kr9Var;
            this.e = k85Var;
        }
    }

    public final byte[] a(int i, boolean z, byte[] bArr, byte[] bArr2) {
        short s = this.a;
        if (s != 1 && s != 2 && s != 3) {
            in3.j("Export only mode, cannot be used to seal/open");
            return null;
        }
        byte[] bArr3 = this.b;
        vb6 vb6Var = new vb6(bArr3, bArr3.length);
        byte[] bArr4 = new byte[8];
        r1f.h(this.d, 0, bArr4);
        byte[] bArrD = o2d.d(this.c);
        int length = bArrD.length - 8;
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = length + i2;
            bArrD[i3] = (byte) (bArrD[i3] ^ bArr4[i2]);
        }
        rc8 rc8Var = new rc8(vb6Var, bArrD);
        h hVar = this.e;
        hVar.c(z, rc8Var);
        hVar.d(bArr, bArr.length);
        int iE = hVar.e(i);
        byte[] bArr5 = new byte[iE];
        int iB = hVar.b(i, bArr2, bArr5);
        if (hVar.a(bArr5, iB) + iB != iE) {
            zq9.o();
            return null;
        }
        long j = this.d;
        if (j != -1) {
            this.d = j + 1;
            return bArr5;
        }
        in3.j("HPKE message limit reached");
        return null;
    }
}
