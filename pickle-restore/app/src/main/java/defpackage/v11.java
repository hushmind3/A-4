package defpackage;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public interface v11 extends pna, WritableByteChannel {
    v11 E(byte[] bArr, int i);

    v11 L(String str);

    v11 R(long j);

    v11 V(int i, int i2, String str);

    f11 b();

    @Override // defpackage.pna, java.io.Flushable
    void flush();

    v11 u0(j41 j41Var);

    v11 write(byte[] bArr);

    v11 writeByte(int i);

    v11 writeInt(int i);

    v11 writeShort(int i);
}
