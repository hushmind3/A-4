package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class k59 implements w11 {
    public final owa a;
    public final f11 b;
    public boolean c;

    public k59(owa owaVar) {
        owaVar.getClass();
        this.a = owaVar;
        this.b = new f11();
    }

    @Override // defpackage.w11
    public final long F(v11 v11Var) {
        f11 f11Var;
        long j = 0;
        while (true) {
            owa owaVar = this.a;
            f11Var = this.b;
            if (owaVar.H(f11Var, 8192L) == -1) {
                break;
            }
            long jI = f11Var.i();
            if (jI > 0) {
                j += jI;
                v11Var.i0(f11Var, jI);
            }
        }
        long j2 = f11Var.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        v11Var.i0(f11Var, j2);
        return j3;
    }

    @Override // defpackage.owa
    public final long H(f11 f11Var, long j) {
        f11Var.getClass();
        if (j < 0) {
            in3.m(qz3.h(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.c) {
            in3.j("closed");
            return 0L;
        }
        f11 f11Var2 = this.b;
        if (f11Var2.b == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.a.H(f11Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return f11Var2.H(f11Var, Math.min(j, f11Var2.b));
    }

    @Override // defpackage.w11
    public final long I(long j, j41 j41Var) {
        j41Var.getClass();
        return t5f.a(this, j41Var, j41Var.d(), 0L, j);
    }

    @Override // defpackage.w11
    public final String P(Charset charset) {
        charset.getClass();
        owa owaVar = this.a;
        f11 f11Var = this.b;
        f11Var.y0(owaVar);
        return f11Var.N(f11Var.b, charset);
    }

    @Override // defpackage.w11
    public final boolean W(long j) {
        f11 f11Var;
        if (j < 0) {
            in3.m(qz3.h(j, "byteCount < 0: "));
            return false;
        }
        if (this.c) {
            in3.j("closed");
            return false;
        }
        do {
            f11Var = this.b;
            if (f11Var.b >= j) {
                return true;
            }
        } while (this.a.H(f11Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.w11
    public final String Z() {
        return x(Long.MAX_VALUE);
    }

    public final long a(byte b, long j, long j2) {
        if (this.c) {
            in3.j("closed");
            return 0L;
        }
        if (0 > j2) {
            in3.m(qz3.h(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            f11 f11Var = this.b;
            byte b2 = b;
            long j3 = j2;
            long jZ = f11Var.z(b2, jMax, j3);
            if (jZ != -1) {
                return jZ;
            }
            long j4 = f11Var.b;
            if (j4 >= j3 || this.a.H(f11Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // defpackage.w11, defpackage.v11
    public final f11 b() {
        return this.b;
    }

    public final int c() throws EOFException {
        q0(4L);
        return v5f.f(this.b.readInt());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.close();
        this.b.h();
    }

    @Override // defpackage.owa
    public final jnb d() {
        return this.a.d();
    }

    public final long f() throws EOFException {
        q0(8L);
        long j = this.b.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public final short h() throws EOFException {
        q0(2L);
        return this.b.K();
    }

    public final String i(long j) throws EOFException {
        q0(j);
        return this.b.N(j, rp1.a);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.w11
    public final j41 j(long j) throws EOFException {
        q0(j);
        return this.b.j(j);
    }

    @Override // defpackage.w11
    public final int k(h78 h78Var) throws EOFException {
        f11 f11Var;
        h78Var.getClass();
        if (this.c) {
            in3.j("closed");
            return 0;
        }
        do {
            f11Var = this.b;
            int iD = e.d(f11Var, h78Var, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                f11Var.skip(h78Var.a[iD].d());
                return iD;
            }
        } while (this.a.H(f11Var, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.w11
    public final long l0(j41 j41Var) {
        j41Var.getClass();
        return I(Long.MAX_VALUE, j41Var);
    }

    @Override // defpackage.w11
    public final boolean n(long j, j41 j41Var) {
        j41Var.getClass();
        int iD = j41Var.d();
        if (!this.c) {
            return iD >= 0 && j >= 0 && iD <= j41Var.d() && (iD == 0 || t5f.a(this, j41Var, iD, j, j + 1) != -1);
        }
        in3.j("closed");
        return false;
    }

    @Override // defpackage.w11
    public final byte[] o() {
        owa owaVar = this.a;
        f11 f11Var = this.b;
        f11Var.y0(owaVar);
        return f11Var.J(f11Var.b);
    }

    @Override // defpackage.w11
    public final k59 peek() {
        return new k59(new eg8(this));
    }

    @Override // defpackage.w11
    public final boolean q() {
        if (this.c) {
            in3.j("closed");
            return false;
        }
        f11 f11Var = this.b;
        return f11Var.q() && this.a.H(f11Var, 8192L) == -1;
    }

    @Override // defpackage.w11
    public final void q0(long j) throws EOFException {
        if (W(j)) {
            return;
        }
        in3.l();
    }

    @Override // defpackage.w11
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        v5f.c(bArr.length, 0L, j);
        f11 f11Var = this.b;
        if (f11Var.b == 0) {
            if (i2 == 0) {
                return 0;
            }
            if (this.a.H(f11Var, 8192L) == -1) {
                return -1;
            }
        }
        return f11Var.read(bArr, 0, (int) Math.min(j, f11Var.b));
    }

    @Override // defpackage.w11
    public final byte readByte() throws EOFException {
        q0(1L);
        return this.b.readByte();
    }

    @Override // defpackage.w11
    public final void readFully(byte[] bArr) throws EOFException {
        f11 f11Var = this.b;
        bArr.getClass();
        try {
            q0(bArr.length);
            f11Var.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = f11Var.b;
                if (j <= 0) {
                    throw e;
                }
                int i2 = f11Var.read(bArr, i, (int) j);
                if (i2 == -1) {
                    aw7.q();
                    return;
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.w11
    public final int readInt() throws EOFException {
        q0(4L);
        return this.b.readInt();
    }

    @Override // defpackage.w11
    public final long readLong() throws EOFException {
        q0(8L);
        return this.b.readLong();
    }

    @Override // defpackage.w11
    public final short readShort() throws EOFException {
        q0(2L);
        return this.b.readShort();
    }

    @Override // defpackage.w11
    public final long s0() throws EOFException {
        f11 f11Var;
        q0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zW = W(i2);
            f11Var = this.b;
            if (!zW) {
                break;
            }
            byte bU = f11Var.u(i);
            if ((bU < 48 || bU > 57) && ((bU < 97 || bU > 102) && (bU < 65 || bU > 70))) {
                if (i != 0) {
                    break;
                }
                nie.c(16);
                String string = Integer.toString(bU, 16);
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return f11Var.s0();
    }

    @Override // defpackage.w11
    public final void skip(long j) throws EOFException {
        if (this.c) {
            in3.j("closed");
            return;
        }
        while (j > 0) {
            f11 f11Var = this.b;
            if (f11Var.b == 0 && this.a.H(f11Var, 8192L) == -1) {
                in3.l();
                return;
            } else {
                long jMin = Math.min(j, f11Var.b);
                f11Var.skip(jMin);
                j -= jMin;
            }
        }
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.w11
    public final InputStream v0() {
        return new e11(this, 1);
    }

    @Override // defpackage.w11
    public final long w(j41 j41Var) {
        j41Var.getClass();
        long jMax = 0;
        if (this.c) {
            in3.j("closed");
            return 0L;
        }
        while (true) {
            f11 f11Var = this.b;
            long jB = f11Var.B(jMax, j41Var);
            if (jB != -1) {
                return jB;
            }
            long j = f11Var.b;
            if (this.a.H(f11Var, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // defpackage.w11
    public final void w0(f11 f11Var, long j) throws EOFException {
        f11 f11Var2 = this.b;
        try {
            q0(j);
            f11Var2.w0(f11Var, j);
        } catch (EOFException e) {
            f11Var.y0(f11Var2);
            throw e;
        }
    }

    @Override // defpackage.w11
    public final String x(long j) throws EOFException {
        if (j < 0) {
            in3.m(qz3.h(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        f11 f11Var = this.b;
        if (jA != -1) {
            return e.c(f11Var, jA);
        }
        if (j2 < Long.MAX_VALUE && W(j2) && f11Var.u(j2 - 1) == 13 && W(j2 + 1) && f11Var.u(j2) == 10) {
            return e.c(f11Var, j2);
        }
        f11 f11Var2 = new f11();
        f11Var.t(f11Var2, 0L, Math.min(32L, f11Var.b));
        throw new EOFException("\\n not found: limit=" + Math.min(f11Var.b, j) + " content=" + f11Var2.j(f11Var2.b).e() + (char) 8230);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        f11 f11Var = this.b;
        if (f11Var.b == 0 && this.a.H(f11Var, 8192L) == -1) {
            return -1;
        }
        return f11Var.read(byteBuffer);
    }
}
