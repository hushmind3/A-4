package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.compat.quirk.ImageCaptureRotationOptionQuirk;
import androidx.media3.common.b;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tb6 implements fx5, t87, b1a, d7b, k98, sf3, g03, j7e, Continuation, wrb {
    public static final /* synthetic */ tb6 b = new tb6(21);
    public final /* synthetic */ int a;

    public /* synthetic */ tb6(int i) {
        this.a = i;
    }

    public static spb a(hv6 hv6Var) {
        int iOrdinal = hv6Var.ordinal();
        if (iOrdinal == 0) {
            return spb.AUDIO;
        }
        if (iOrdinal == 1) {
            return spb.VIDEO;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return spb.UNRECOGNIZED;
        }
        d21.g();
        return null;
    }

    public static ne8 b(String str) {
        str.getClass();
        j41 j41Var = f.a;
        f11 f11Var = new f11();
        f11Var.G0(str);
        return f.d(f11Var, false);
    }

    @Override // defpackage.wrb
    public Object apply(Object obj) throws ImageCaptureException {
        dp4 dp4Var;
        switch (this.a) {
            case 6:
                si0 si0Var = (si0) obj;
                zp5 zp5Var = si0Var.b;
                nu8 nu8Var = si0Var.a;
                if (dbd.h(zp5Var.getFormat())) {
                    try {
                        ne neVar = dp4.b;
                        ByteBuffer byteBufferB = zp5Var.g()[0].b();
                        byteBufferB.rewind();
                        byte[] bArr = new byte[byteBufferB.capacity()];
                        byteBufferB.get(bArr);
                        dp4Var = new dp4(new qp4(new ByteArrayInputStream(bArr)));
                        zp5Var.g()[0].b().rewind();
                    } catch (IOException e) {
                        throw new ImageCaptureException(1, "Failed to extract EXIF data.", e);
                    }
                    break;
                } else {
                    dp4Var = null;
                }
                if (((ImageCaptureRotationOptionQuirk) m04.a.b(ImageCaptureRotationOptionQuirk.class)) != null) {
                    gh0 gh0Var = ci1.f;
                } else if (dbd.h(zp5Var.getFormat())) {
                    u4f.d(dp4Var, "JPEG image must have exif.");
                    Size size = new Size(zp5Var.getWidth(), zp5Var.getHeight());
                    int iA = nu8Var.d - dp4Var.a();
                    Size size2 = mrb.c(mrb.i(iA)) ? new Size(size.getHeight(), size.getWidth()) : size;
                    Matrix matrixA = mrb.a(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), iA, false);
                    RectF rectF = new RectF(nu8Var.c);
                    matrixA.mapRect(rectF);
                    rectF.sort();
                    Rect rect = new Rect();
                    rectF.round(rect);
                    int iA2 = dp4Var.a();
                    Matrix matrix = new Matrix(nu8Var.f);
                    matrix.postConcat(matrixA);
                    vb1 zydVar = zp5Var.T() instanceof wb1 ? ((wb1) zp5Var.T()).a : new zyd();
                    zp5Var.getFormat();
                    return new ni0(zp5Var, dp4Var, zp5Var.getFormat(), size2, rect, iA2, matrix, zydVar);
                }
                Rect rect2 = nu8Var.c;
                int i = nu8Var.d;
                Matrix matrix2 = nu8Var.f;
                vb1 zydVar2 = zp5Var.T() instanceof wb1 ? ((wb1) zp5Var.T()).a : new zyd();
                Size size3 = new Size(zp5Var.getWidth(), zp5Var.getHeight());
                if (dbd.h(zp5Var.getFormat())) {
                    u4f.d(dp4Var, "JPEG image must have Exif.");
                }
                return new ni0(zp5Var, dp4Var, zp5Var.getFormat(), size3, rect2, i, matrix2, zydVar2);
            default:
                return (byte[]) obj;
        }
    }

    @Override // defpackage.t87
    public Object c(ij8 ij8Var) {
        return ij8Var.W1;
    }

    @Override // defpackage.fx5
    public Object d(Object obj) {
        us6 us6VarB = us6.b(((Integer) obj).intValue());
        return us6VarB == null ? us6.UNRECOGNIZED : us6VarB;
    }

    @Override // defpackage.d7b
    public int k(b bVar) {
        return 1;
    }

    @Override // defpackage.d7b
    public f7b q(b bVar) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.g03
    public Object r(v7 v7Var) {
        return new m9e((pge) v7Var.a(pge.class), (bp4) v7Var.a(bp4.class), (sj7) v7Var.a(sj7.class));
    }

    @Override // defpackage.d7b
    public boolean s(b bVar) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        return yee.a(task);
    }

    @Override // defpackage.j7e
    public t8e zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // defpackage.j7e
    public boolean zzc(Class cls) {
        return false;
    }

    @Override // defpackage.b1a
    public void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // defpackage.b1a
    public void onScrollProgress(int i, int i2, int i3, int i4) {
    }
}
