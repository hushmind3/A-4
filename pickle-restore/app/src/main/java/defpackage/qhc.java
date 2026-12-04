package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qhc extends i0 {
    public jd4 a;
    public byte[] b;
    public m0 c;

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        byte[] bArr;
        int iS;
        byte[] byteArray;
        byte[] bArr2;
        nj3 nj3Var;
        byte[] bArr3;
        byte[] bArr4;
        int iS2;
        byte[] byteArray2;
        byte[] bArr5;
        jd4 jd4Var = this.a;
        b0 b0Var = new b0(3);
        int i = 0;
        if (!this.c.r(zhc.T0)) {
            if (this.c.r(zhc.U0)) {
                l3f l3fVar = jd4Var.b;
                int iS3 = l3fVar.s();
                byte[] byteArray3 = l3fVar.S().toByteArray();
                if (iS3 < byteArray3.length) {
                    bArr = new byte[iS3];
                    System.arraycopy(byteArray3, byteArray3.length - iS3, bArr, 0, iS3);
                } else {
                    if (iS3 > byteArray3.length) {
                        bArr = new byte[iS3];
                        System.arraycopy(byteArray3, 0, bArr, iS3 - byteArray3.length, byteArray3.length);
                    }
                    b0Var.d(new nj3(byteArray3));
                    l3f l3fVar2 = jd4Var.c;
                    iS = l3fVar2.s();
                    byteArray = l3fVar2.S().toByteArray();
                    if (iS < byteArray.length) {
                        bArr2 = new byte[iS];
                        System.arraycopy(byteArray, byteArray.length - iS, bArr2, 0, iS);
                    } else {
                        if (iS > byteArray.length) {
                            bArr2 = new byte[iS];
                            System.arraycopy(byteArray, 0, bArr2, iS - byteArray.length, byteArray.length);
                        }
                        nj3Var = new nj3(byteArray);
                    }
                    byteArray = bArr2;
                    nj3Var = new nj3(byteArray);
                }
                byteArray3 = bArr;
                b0Var.d(new nj3(byteArray3));
                l3f l3fVar3 = jd4Var.c;
                iS = l3fVar3.s();
                byteArray = l3fVar3.S().toByteArray();
                if (iS < byteArray.length) {
                    bArr2 = new byte[iS];
                    System.arraycopy(byteArray, byteArray.length - iS, bArr2, 0, iS);
                } else {
                    if (iS > byteArray.length) {
                        bArr2 = new byte[iS];
                        System.arraycopy(byteArray, 0, bArr2, iS - byteArray.length, byteArray.length);
                    }
                    nj3Var = new nj3(byteArray);
                }
                byteArray = bArr2;
                nj3Var = new nj3(byteArray);
            }
            bArr3 = this.b;
            if (bArr3 != null) {
                b0Var.d(new ej3(bArr3, 0));
            }
            sj3 sj3Var = new sj3(b0Var, i);
            sj3Var.d = -1;
            return sj3Var;
        }
        l3f l3fVar4 = jd4Var.b;
        int iS4 = l3fVar4.s();
        byte[] byteArray4 = l3fVar4.S().toByteArray();
        if (iS4 < byteArray4.length) {
            bArr4 = new byte[iS4];
            System.arraycopy(byteArray4, byteArray4.length - iS4, bArr4, 0, iS4);
        } else {
            if (iS4 > byteArray4.length) {
                bArr4 = new byte[iS4];
                System.arraycopy(byteArray4, 0, bArr4, iS4 - byteArray4.length, byteArray4.length);
            }
            b0Var.d(new nj3(byteArray4));
            l3f l3fVar5 = jd4Var.c;
            iS2 = l3fVar5.s();
            byteArray2 = l3fVar5.S().toByteArray();
            if (iS2 < byteArray2.length) {
                bArr5 = new byte[iS2];
                System.arraycopy(byteArray2, byteArray2.length - iS2, bArr5, 0, iS2);
            } else {
                if (iS2 > byteArray2.length) {
                    bArr5 = new byte[iS2];
                    System.arraycopy(byteArray2, 0, bArr5, iS2 - byteArray2.length, byteArray2.length);
                }
                nj3Var = new nj3(byteArray2);
            }
            byteArray2 = bArr5;
            nj3Var = new nj3(byteArray2);
        }
        byteArray4 = bArr4;
        b0Var.d(new nj3(byteArray4));
        l3f l3fVar6 = jd4Var.c;
        iS2 = l3fVar6.s();
        byteArray2 = l3fVar6.S().toByteArray();
        if (iS2 < byteArray2.length) {
            bArr5 = new byte[iS2];
            System.arraycopy(byteArray2, byteArray2.length - iS2, bArr5, 0, iS2);
        } else {
            if (iS2 > byteArray2.length) {
                bArr5 = new byte[iS2];
                System.arraycopy(byteArray2, 0, bArr5, iS2 - byteArray2.length, byteArray2.length);
            }
            nj3Var = new nj3(byteArray2);
        }
        byteArray2 = bArr5;
        nj3Var = new nj3(byteArray2);
        b0Var.d(nj3Var);
        bArr3 = this.b;
        if (bArr3 != null) {
            b0Var.d(new ej3(bArr3, 0));
        }
        sj3 sj3Var2 = new sj3(b0Var, i);
        sj3Var2.d = -1;
        return sj3Var2;
    }
}
