package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ze4 {
    public final qp2 a;
    public final long[] b;

    public ze4(int i) {
        switch (i) {
            case 1:
                this.a = new qp2(21);
                this.b = new long[10];
                break;
            default:
                ze4 ze4Var = cee.b;
                this.a = new qp2(ze4Var.a);
                this.b = Arrays.copyOf(ze4Var.b, 10);
                break;
        }
    }

    public static void a(ze4 ze4Var, ze4 ze4Var2) {
        qp2 qp2Var = ze4Var.a;
        long[] jArr = (long[]) qp2Var.b;
        qp2 qp2Var2 = ze4Var2.a;
        long[] jArr2 = (long[]) qp2Var2.b;
        long[] jArr3 = ze4Var2.b;
        ofe.i(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) qp2Var.c;
        long[] jArr5 = (long[]) qp2Var2.c;
        long[] jArr6 = (long[]) qp2Var2.d;
        ofe.i(jArr4, jArr5, jArr6);
        ofe.i((long[]) qp2Var.d, jArr6, jArr3);
        ofe.i(ze4Var.b, (long[]) qp2Var2.b, jArr5);
    }

    public ze4(qp2 qp2Var, long[] jArr) {
        this.a = qp2Var;
        this.b = jArr;
    }
}
