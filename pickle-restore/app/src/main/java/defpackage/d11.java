package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class d11 implements Closeable {
    public f11 a;
    public boolean b;
    public x8a c;
    public byte[] e;
    public long d = -1;
    public int f = -1;
    public int g = -1;

    public final void a(long j) {
        f11 f11Var = this.a;
        if (f11Var == null) {
            in3.j("not attached to a buffer");
            return;
        }
        if (!this.b) {
            in3.j("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = f11Var.b;
        if (j <= j2) {
            if (j < 0) {
                in3.m(qz3.h(j, "newSize < 0: "));
                return;
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                x8a x8aVar = f11Var.a;
                x8aVar.getClass();
                x8a x8aVar2 = x8aVar.g;
                x8aVar2.getClass();
                int i = x8aVar2.c;
                long j4 = i - x8aVar2.b;
                if (j4 > j3) {
                    x8aVar2.c = i - ((int) j3);
                    break;
                } else {
                    f11Var.a = x8aVar2.a();
                    c9a.a(x8aVar2);
                    j3 -= j4;
                }
            }
            this.c = null;
            this.d = j;
            this.e = null;
            this.f = -1;
            this.g = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                x8a x8aVarR0 = f11Var.r0(i2);
                int iMin = (int) Math.min(j5, 8192 - x8aVarR0.c);
                int i3 = x8aVarR0.c + iMin;
                x8aVarR0.c = i3;
                j5 -= (long) iMin;
                if (z) {
                    this.c = x8aVarR0;
                    this.d = j2;
                    this.e = x8aVarR0.a;
                    this.f = i3 - iMin;
                    this.g = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        f11Var.b = j;
    }

    public final int c(long j) {
        f11 f11Var = this.a;
        if (f11Var == null) {
            in3.j("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = f11Var.b;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.c = null;
                    this.d = j;
                    this.e = null;
                    this.f = -1;
                    this.g = -1;
                    return -1;
                }
                x8a x8aVar = f11Var.a;
                x8a x8aVar2 = this.c;
                long j3 = 0;
                if (x8aVar2 != null) {
                    long j4 = this.d - ((long) (this.f - x8aVar2.b));
                    if (j4 > j) {
                        x8aVar2 = x8aVar;
                        x8aVar = x8aVar2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    x8aVar2 = x8aVar;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        x8aVar2.getClass();
                        long j5 = ((long) (x8aVar2.c - x8aVar2.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        x8aVar2 = x8aVar2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        x8aVar.getClass();
                        x8aVar = x8aVar.g;
                        x8aVar.getClass();
                        j2 -= (long) (x8aVar.c - x8aVar.b);
                    }
                    x8aVar2 = x8aVar;
                    j3 = j2;
                }
                if (this.b) {
                    x8aVar2.getClass();
                    if (x8aVar2.d) {
                        byte[] bArr = x8aVar2.a;
                        x8a x8aVar3 = new x8a(Arrays.copyOf(bArr, bArr.length), x8aVar2.b, x8aVar2.c, false, true);
                        if (f11Var.a == x8aVar2) {
                            f11Var.a = x8aVar3;
                        }
                        x8aVar2.b(x8aVar3);
                        x8a x8aVar4 = x8aVar3.g;
                        x8aVar4.getClass();
                        x8aVar4.a();
                        x8aVar2 = x8aVar3;
                    }
                }
                this.c = x8aVar2;
                this.d = j;
                x8aVar2.getClass();
                this.e = x8aVar2.a;
                int i = x8aVar2.b + ((int) (j - j3));
                this.f = i;
                int i2 = x8aVar2.c;
                this.g = i2;
                return i2 - i;
            }
        }
        StringBuilder sbP = by8.p(j, "offset=", " > size=");
        sbP.append(f11Var.b);
        throw new ArrayIndexOutOfBoundsException(sbP.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a == null) {
            in3.j("not attached to a buffer");
            return;
        }
        this.a = null;
        this.c = null;
        this.d = -1L;
        this.e = null;
        this.f = -1;
        this.g = -1;
    }
}
