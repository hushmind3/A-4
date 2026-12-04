package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lx5 {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int i = (0 - 0) + 0;
        try {
            if (i < 0) {
                throw InvalidProtocolBufferException.d();
            }
            if (i > Integer.MAX_VALUE) {
                throw InvalidProtocolBufferException.e();
            }
        } catch (InvalidProtocolBufferException e) {
            mn5.t(e);
        }
    }

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        mn5.u(str);
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
