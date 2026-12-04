package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qy6 {
    public long a;
    public long b;
    public long c;
    public long d;
    public final Object e;
    public Object f;
    public Object g;

    public qy6() {
        bq7 bq7Var = hw5.a;
        this.e = new bq7();
        this.a = -1L;
        this.b = 0L;
        this.c = 0L;
    }

    public void a(kmb kmbVar, long j, long j2, float[] fArr, long j3) {
        long j4 = kmbVar.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            kmbVar.g = j3;
            kmbVar.a(kmbVar.e, kmbVar.f, j, j2, fArr);
        }
    }

    public boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (iw5.c(j2, this.b)) {
            z = false;
        } else {
            this.b = j2;
            z = true;
        }
        if (!iw5.c(j, this.c)) {
            this.c = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.d) {
            return z;
        }
        this.d = j3;
        return true;
    }

    public qy6(long j, gm3 gm3Var, long j2) {
        this.a = j;
        this.e = gm3Var;
        this.f = gm3Var.a;
        this.b = j2;
        this.g = k99.g;
    }
}
