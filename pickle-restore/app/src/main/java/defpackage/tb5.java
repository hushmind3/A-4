package defpackage;

import android.opengl.GLES20;
import androidx.media3.common.util.GlUtil.GlException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tb5 {
    public static final tb5 e = new tb5(-1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public tb5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final void a() throws GlException {
        int i = this.a;
        if (i != -1) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            hhe.e();
        }
        int i2 = this.b;
        if (i2 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
            hhe.e();
        }
    }
}
