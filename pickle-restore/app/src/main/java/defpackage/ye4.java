package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ye4 {
    public final long[] a;
    public final long[] b;
    public final long[] c;

    public ye4() {
        ye4 ye4Var = cee.a;
        this.a = Arrays.copyOf(ye4Var.a, 10);
        this.b = Arrays.copyOf(ye4Var.b, 10);
        this.c = Arrays.copyOf(ye4Var.c, 10);
    }

    public final void a(ye4 ye4Var, int i) {
        oze.b(i, this.a, ye4Var.a);
        oze.b(i, this.b, ye4Var.b);
        oze.b(i, this.c, ye4Var.c);
    }

    public ye4(long[] jArr, long[] jArr2, long[] jArr3) {
        this.a = jArr;
        this.b = jArr2;
        this.c = jArr3;
    }
}
