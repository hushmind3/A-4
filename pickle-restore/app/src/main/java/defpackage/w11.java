package defpackage;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public interface w11 extends owa, ReadableByteChannel {
    long F(v11 v11Var);

    long I(long j, j41 j41Var);

    String P(Charset charset);

    boolean W(long j);

    String Z();

    f11 b();

    j41 j(long j);

    int k(h78 h78Var);

    long l0(j41 j41Var);

    boolean n(long j, j41 j41Var);

    byte[] o();

    k59 peek();

    boolean q();

    void q0(long j);

    int read(byte[] bArr, int i, int i2);

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    long s0();

    void skip(long j);

    InputStream v0();

    long w(j41 j41Var);

    void w0(f11 f11Var, long j);

    String x(long j);
}
