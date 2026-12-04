package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qia extends e45 {
    public final Object d;
    public final mp5 e;
    public final int f;
    public final int g;

    public qia(zp5 zp5Var, Size size, mp5 mp5Var) {
        super(zp5Var);
        this.d = new Object();
        if (size == null) {
            this.f = this.b.getWidth();
            this.g = this.b.getHeight();
        } else {
            this.f = size.getWidth();
            this.g = size.getHeight();
        }
        this.e = mp5Var;
    }

    @Override // defpackage.e45, defpackage.zp5
    public final mp5 T() {
        return this.e;
    }

    public final void c(Rect rect) {
        Rect rect2 = new Rect(rect);
        if (!rect2.intersect(0, 0, this.f, this.g)) {
            rect2.setEmpty();
        }
        synchronized (this.d) {
        }
    }

    @Override // defpackage.e45, defpackage.zp5
    public final int getHeight() {
        return this.g;
    }

    @Override // defpackage.e45, defpackage.zp5
    public final int getWidth() {
        return this.f;
    }
}
