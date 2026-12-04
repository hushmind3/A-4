package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bt implements dd9 {
    public final /* synthetic */ int a;
    public final Object b;

    public bt(byte[] bArr) {
        this.a = 1;
        n4f.d(bArr, "Argument must not be null");
        this.b = bArr;
    }

    @Override // defpackage.dd9
    public final int a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) obj;
                return i1c.f(Bitmap.Config.ARGB_8888) * animatedImageDrawable.getIntrinsicHeight() * animatedImageDrawable.getIntrinsicWidth() * 2;
            case 1:
                return ((byte[]) obj).length;
            case 2:
                return 1;
            default:
                return i1c.e((Bitmap) obj);
        }
    }

    @Override // defpackage.dd9
    public final void c() {
        switch (this.a) {
            case 0:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) this.b;
                animatedImageDrawable.stop();
                animatedImageDrawable.clearAnimationCallbacks();
                break;
        }
    }

    @Override // defpackage.dd9
    public final Class e() {
        switch (this.a) {
            case 0:
                return Drawable.class;
            case 1:
                return byte[].class;
            case 2:
                return this.b.getClass();
            default:
                return Bitmap.class;
        }
    }

    @Override // defpackage.dd9
    public final Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return (AnimatedImageDrawable) obj;
            case 1:
                return (byte[]) obj;
            case 2:
                return obj;
            default:
                return (Bitmap) obj;
        }
    }

    public /* synthetic */ bt(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public bt(Object obj) {
        this.a = 2;
        n4f.d(obj, "Argument must not be null");
        this.b = obj;
    }

    private final void b() {
    }

    private final void d() {
    }

    private final void f() {
    }
}
