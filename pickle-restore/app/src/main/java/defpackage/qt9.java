package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import androidx.media3.common.b;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qt9 implements z4c, me1 {
    public byte[] A1;
    public int Y;
    public SurfaceTexture Z;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final xw8 c = new xw8();
    public final v20 d = new v20(7);
    public final w0 e = new w0();
    public final w0 f = new w0();
    public final float[] g = new float[16];
    public final float[] X = new float[16];
    public volatile int y1 = 0;
    public int z1 = -1;

    @Override // defpackage.me1
    public final void a(long j, float[] fArr) {
        ((w0) this.d.e).f(fArr, j);
    }

    @Override // defpackage.me1
    public final void b() {
        this.e.n();
        v20 v20Var = this.d;
        ((w0) v20Var.e).n();
        v20Var.b = false;
        this.b.set(true);
    }

    @Override // defpackage.z4c
    public final void c(long j, long j2, b bVar, MediaFormat mediaFormat) {
        int i;
        ArrayList arrayListA;
        this.e.f(Long.valueOf(j), j2);
        byte[] bArr = bVar.F;
        int i2 = bVar.G;
        byte[] bArr2 = this.A1;
        int i3 = this.z1;
        this.A1 = bArr;
        if (i2 == -1) {
            i2 = this.y1;
        }
        this.z1 = i2;
        if (i3 == i2 && Arrays.equals(bArr2, this.A1)) {
            return;
        }
        byte[] bArr3 = this.A1;
        vw8 vw8Var = null;
        if (bArr3 != null) {
            int i4 = this.z1;
            int i5 = ww8.b;
            yc8 yc8Var = new yc8(bArr3);
            try {
                yc8Var.N(4);
                int iM = yc8Var.m();
                yc8Var.M(0);
                if (iM == 1886547818) {
                    yc8Var.N(8);
                    int i6 = yc8Var.b;
                    int i7 = yc8Var.c;
                    while (true) {
                        if (i6 < i7) {
                            int iM2 = yc8Var.m() + i6;
                            if (iM2 > i6 && iM2 <= i7) {
                                int iM3 = yc8Var.m();
                                if (iM3 != 2037673328 && iM3 != 1836279920) {
                                    yc8Var.M(iM2);
                                    i6 = iM2;
                                }
                                yc8Var.L(iM2);
                                arrayListA = ww8.a(yc8Var);
                            }
                        }
                        arrayListA = null;
                    }
                } else {
                    arrayListA = ww8.a(yc8Var);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            if (arrayListA != null) {
                int size = arrayListA.size();
                if (size == 1) {
                    uw8 uw8Var = (uw8) arrayListA.get(0);
                    vw8Var = new vw8(uw8Var, uw8Var, i4);
                } else if (size == 2) {
                    vw8Var = new vw8((uw8) arrayListA.get(0), (uw8) arrayListA.get(1), i4);
                }
            }
        }
        if (vw8Var == null || !xw8.c(vw8Var)) {
            int i8 = this.z1;
            float radians = (float) Math.toRadians(180.0d);
            float radians2 = (float) Math.toRadians(360.0d);
            float f = radians / 36.0f;
            float f2 = radians2 / 72.0f;
            float[] fArr = new float[15984];
            float[] fArr2 = new float[10656];
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < 36; i11 = i) {
                float f3 = radians / 2.0f;
                float f4 = (i11 * f) - f3;
                i = i11 + 1;
                float f5 = (i * f) - f3;
                int i12 = 0;
                while (i12 < 73) {
                    int i13 = i;
                    int i14 = 0;
                    int i15 = 2;
                    while (i14 < i15) {
                        float f6 = radians;
                        float f7 = i12 * f2;
                        float f8 = radians2;
                        double d = (f7 + 3.1415927f) - (radians2 / 2.0f);
                        double d2 = i14 == 0 ? f4 : f5;
                        fArr[i9] = -((float) (Math.cos(d2) * Math.sin(d) * 50.0d));
                        fArr[i9 + 1] = (float) (Math.sin(d2) * 50.0d);
                        int i16 = i9 + 3;
                        float f9 = f;
                        fArr[i9 + 2] = (float) (Math.cos(d2) * Math.cos(d) * 50.0d);
                        fArr2[i10] = f7 / f8;
                        int i17 = i10 + 2;
                        fArr2[i10 + 1] = ((i11 + i14) * f9) / f6;
                        if ((i12 == 0 && i14 == 0) || (i12 == 72 && i14 == 1)) {
                            System.arraycopy(fArr, i9, fArr, i16, 3);
                            i9 += 6;
                            i15 = 2;
                            System.arraycopy(fArr2, i10, fArr2, i17, 2);
                            i10 += 4;
                        } else {
                            i15 = 2;
                            i9 = i16;
                            i10 = i17;
                        }
                        i14++;
                        radians = f6;
                        f = f9;
                        radians2 = f8;
                    }
                    i12++;
                    i = i13;
                }
            }
            uw8 uw8Var2 = new uw8(new w0(0, 1, fArr, fArr2));
            vw8Var = new vw8(uw8Var2, uw8Var2, i8);
        }
        this.f.f(vw8Var, j2);
    }

    public final SurfaceTexture d() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            hhe.e();
            this.c.a();
            hhe.e();
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            hhe.e();
            int i = iArr[0];
            hhe.c(36197, i, 9729);
            this.Y = i;
        } catch (GlUtil$GlException e) {
            sme.g("SceneRenderer", "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.Y);
        this.Z = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new pt9(this, 0));
        return this.Z;
    }
}
