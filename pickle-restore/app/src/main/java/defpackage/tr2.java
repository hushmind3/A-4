package defpackage;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tr2 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    public tr2(byte[] bArr, int i) throws InvalidKeyException {
        this.a = 3;
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        this.c = kn1.c(bArr);
        this.b = i;
    }

    public static String d(int i, int i2, int i3, int i4, String str) {
        return qz3.g(i4, "-", new StringBuilder(e(i, i2, i3, str)));
    }

    public static String e(int i, int i2, int i3, String str) {
        return qz3.g(i3, "-", new StringBuilder(f(i, i2, str)));
    }

    public static String f(int i, int i2, String str) {
        return str + "-" + i + "-16-" + i2;
    }

    public static int g(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static int h(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long i(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static long j(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public abstract int A();

    public abstract long B();

    public abstract float C();

    public abstract int D();

    public abstract long E();

    public abstract int F();

    public abstract long G();

    public abstract int H();

    public abstract long I();

    public abstract String J();

    public abstract String K();

    public abstract int L();

    public abstract int M();

    public abstract long N();

    public abstract boolean O(int i);

    public void P() throws InvalidProtocolBufferException {
        boolean zO;
        do {
            int iL = L();
            if (iL == 0) {
                return;
            }
            int i = this.b;
            if (i >= 100) {
                throw new InvalidProtocolBufferException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.b = i + 1;
            zO = O(iL);
            this.b--;
        } while (zO);
    }

    public ByteBuffer a(byte[] bArr, int i) {
        int[] iArrC = c(kn1.c(bArr), i);
        int[] iArr = (int[]) iArrC.clone();
        kn1.b(iArr);
        for (int i2 = 0; i2 < iArrC.length; i2++) {
            iArrC[i2] = iArrC[i2] + iArr[i2];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.asIntBuffer().put(iArrC, 0, 16);
        return byteBufferOrder;
    }

    public abstract void b(int i);

    public abstract int[] c(int[] iArr, int i);

    public abstract int k();

    public abstract boolean l();

    public abstract int m();

    public abstract efc q(efc efcVar, List list);

    public abstract void s(int i);

    public void t(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws GeneralSecurityException {
        if (bArr.length != m()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + m());
        }
        int iRemaining = byteBuffer2.remaining();
        int i = iRemaining / 64;
        int i2 = i + 1;
        for (int i3 = 0; i3 < i2; i3++) {
            ByteBuffer byteBufferA = a(bArr, this.b + i3);
            if (i3 == i) {
                wde.d(byteBuffer, byteBuffer2, byteBufferA, iRemaining % 64);
            } else {
                wde.d(byteBuffer, byteBuffer2, byteBufferA, 64);
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 5:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public abstract int u(int i);

    public abstract boolean v();

    public abstract e41 w();

    public abstract g41 x();

    public abstract double y();

    public abstract int z();

    public tr2(int i, String str) {
        this.a = 5;
        this.b = i;
        this.c = str;
    }

    public void o(lec lecVar) {
    }

    public void p(lec lecVar) {
    }

    public /* synthetic */ tr2(int i, byte b) {
        this.a = i;
    }

    public tr2(int i) {
        this.a = 4;
        this.b = i;
    }

    public dxb r(lec lecVar, dxb dxbVar) {
        return dxbVar;
    }
}
