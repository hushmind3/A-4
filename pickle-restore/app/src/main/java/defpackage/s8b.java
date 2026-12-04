package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.b;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class s8b implements Closeable {
    public Executor X;
    public final Surface b;
    public final int c;
    public final Size d;
    public final float[] e;
    public final float[] f;
    public oa3 g;
    public final v81 y1;
    public final b z1;
    public final Object a = new Object();
    public boolean Y = false;
    public boolean Z = false;

    public s8b(Surface surface, int i, Size size, dj0 dj0Var, dj0 dj0Var2) {
        float[] fArr = new float[16];
        this.e = fArr;
        float[] fArr2 = new float[16];
        this.f = fArr2;
        this.b = surface;
        this.c = i;
        this.d = size;
        a(fArr, new float[16], dj0Var);
        a(fArr2, new float[16], dj0Var2);
        b bVar = new b();
        bVar.c = new xc9();
        v81 v81Var = new v81(bVar);
        bVar.b = v81Var;
        try {
            this.z1 = bVar;
            bVar.a = "SurfaceOutputImpl close future complete";
        } catch (Exception e) {
            v81Var.c(e);
        }
        this.y1 = v81Var;
    }

    public static void a(float[] fArr, float[] fArr2, dj0 dj0Var) {
        Matrix.setIdentityM(fArr, 0);
        if (dj0Var == null) {
            return;
        }
        Size size = dj0Var.a;
        boolean z = dj0Var.e;
        int i = dj0Var.d;
        fpe.f(fArr);
        fpe.e(fArr, i);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeG = mrb.g(i, size);
        android.graphics.Matrix matrixA = mrb.a(mrb.h(size), mrb.h(sizeG), i, z);
        RectF rectF = new RectF(dj0Var.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeG.getWidth();
        float height = ((sizeG.getHeight() - rectF.height()) - rectF.top) / sizeG.getHeight();
        float fWidth = rectF.width() / sizeG.getWidth();
        float fHeight = rectF.height() / sizeG.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        fe1 fe1Var = dj0Var.c;
        Matrix.setIdentityM(fArr2, 0);
        fpe.f(fArr2);
        if (fe1Var != null) {
            u4f.e("Camera has no transform.", fe1Var.o());
            fpe.e(fArr2, fe1Var.a().d());
            if (fe1Var.e()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public final Surface c(rh5 rh5Var, oa3 oa3Var) {
        boolean z;
        synchronized (this.a) {
            this.X = rh5Var;
            this.g = oa3Var;
            z = this.Y;
        }
        if (z) {
            f();
        }
        return this.b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            try {
                if (!this.Z) {
                    this.Z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.z1.a(null);
    }

    public final void f() {
        Executor executor;
        oa3 oa3Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.a) {
            try {
                if (this.X == null || (oa3Var = this.g) == null) {
                    this.Y = true;
                } else if (!this.Z) {
                    atomicReference.set(oa3Var);
                    executor = this.X;
                    this.Y = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new u77(27, this, atomicReference));
            } catch (RejectedExecutionException e) {
                if (sme.l(3, "SurfaceOutputImpl")) {
                    Log.d("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
                }
            }
        }
    }
}
