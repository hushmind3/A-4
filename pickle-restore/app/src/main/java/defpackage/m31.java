package defpackage;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class m31 implements wl3 {
    public final /* synthetic */ int a;

    public /* synthetic */ m31(int i) {
        this.a = i;
    }

    @Override // defpackage.wl3
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // defpackage.wl3
    public final xl3 b(Object obj) {
        switch (this.a) {
            case 0:
                return new n31((ByteBuffer) obj, 0);
            case 1:
                return new yl3(obj, 0);
            default:
                return new a((ParcelFileDescriptor) obj);
        }
    }
}
