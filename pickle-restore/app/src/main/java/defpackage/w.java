package defpackage;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends OutputStream {
    public final byte[] a;
    public int b = 1;

    public w(byte[] bArr) {
        this.a = bArr;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        System.arraycopy(bArr, i, this.a, this.b, i2);
        this.b += i2;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        int i2 = this.b;
        this.b = i2 + 1;
        this.a[i2] = (byte) i;
    }
}
