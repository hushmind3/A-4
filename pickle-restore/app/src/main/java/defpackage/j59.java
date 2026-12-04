package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class j59 implements v11 {
    public final pna a;
    public final f11 b;
    public boolean c;

    public j59(pna pnaVar) {
        pnaVar.getClass();
        this.a = pnaVar;
        this.b = new f11();
    }

    @Override // defpackage.v11
    public final v11 E(byte[] bArr, int i) {
        bArr.getClass();
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.write(bArr, 0, i);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 L(String str) {
        str.getClass();
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.G0(str);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 R(long j) {
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.B0(j);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 V(int i, int i2, String str) {
        str.getClass();
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.F0(i, i2, str);
        a();
        return this;
    }

    public final v11 a() {
        if (this.c) {
            in3.j("closed");
            return null;
        }
        f11 f11Var = this.b;
        long jI = f11Var.i();
        if (jI > 0) {
            this.a.i0(f11Var, jI);
        }
        return this;
    }

    @Override // defpackage.v11
    public final f11 b() {
        return this.b;
    }

    public final v11 c(long j) {
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.A0(j);
        a();
        return this;
    }

    @Override // defpackage.pna, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        pna pnaVar = this.a;
        if (this.c) {
            return;
        }
        f11 f11Var = this.b;
        long j = f11Var.b;
        if (j > 0) {
            pnaVar.i0(f11Var, j);
        }
        th = null;
        try {
            pnaVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.pna
    public final jnb d() {
        return this.a.d();
    }

    @Override // defpackage.v11, defpackage.pna, java.io.Flushable
    public final void flush() {
        if (this.c) {
            in3.j("closed");
            return;
        }
        f11 f11Var = this.b;
        long j = f11Var.b;
        pna pnaVar = this.a;
        if (j > 0) {
            pnaVar.i0(f11Var, j);
        }
        pnaVar.flush();
    }

    @Override // defpackage.pna
    public final void i0(f11 f11Var, long j) {
        f11Var.getClass();
        if (this.c) {
            in3.j("closed");
        } else {
            this.b.i0(f11Var, j);
            a();
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    public final String toString() {
        return "buffer(" + this.a + ')';
    }

    @Override // defpackage.v11
    public final v11 u0(j41 j41Var) {
        j41Var.getClass();
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.x0(j41Var);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 write(byte[] bArr) {
        bArr.getClass();
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.write(bArr, 0, bArr.length);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 writeByte(int i) {
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.z0(i);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 writeInt(int i) {
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.C0(i);
        a();
        return this;
    }

    @Override // defpackage.v11
    public final v11 writeShort(int i) {
        if (this.c) {
            in3.j("closed");
            return null;
        }
        this.b.D0(i);
        a();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.c) {
            int iWrite = this.b.write(byteBuffer);
            a();
            return iWrite;
        }
        in3.j("closed");
        return 0;
    }
}
