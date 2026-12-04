package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface zd0 {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean b();

    ByteBuffer c();

    void d(yd0 yd0Var);

    void e(ByteBuffer byteBuffer);

    wd0 f(wd0 wd0Var);

    void g();

    boolean isActive();

    void reset();

    default long h(long j) {
        return j;
    }
}
