package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.concurrent.futures.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ss3 implements t8b, SurfaceTexture.OnFrameAvailableListener {
    public final LinkedHashMap X;
    public int Y;
    public boolean Z;
    public final r58 a;
    public final HandlerThread b;
    public final rh5 c;
    public final Handler d;
    public final AtomicBoolean e;
    public final float[] f;
    public final float[] g;
    public final ArrayList y1;

    public ss3(ic4 ic4Var) {
        Map map = Collections.EMPTY_MAP;
        this.e = new AtomicBoolean(false);
        this.f = new float[16];
        this.g = new float[16];
        this.X = new LinkedHashMap();
        this.Y = 0;
        this.Z = false;
        this.y1 = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = new rh5(handler);
        this.a = new r58();
        try {
            g(ic4Var);
        } catch (RuntimeException e) {
            release();
            throw e;
        }
    }

    @Override // defpackage.t8b
    public final void a(x8b x8bVar) {
        if (this.e.get()) {
            x8bVar.c();
        } else {
            d(new ps3(1, this, x8bVar), new qs3(x8bVar, 0));
        }
    }

    @Override // defpackage.t8b
    public final void b(s8b s8bVar) {
        if (this.e.get()) {
            s8bVar.close();
        } else {
            d(new ml(29, this, s8bVar), new b2(s8bVar, 27));
        }
    }

    public final void c() {
        if (this.Z && this.Y == 0) {
            LinkedHashMap linkedHashMap = this.X;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((s8b) it.next()).close();
            }
            ArrayList arrayList = this.y1;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ih0) obj).c.c(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            r58 r58Var = this.a;
            if (((AtomicBoolean) r58Var.c).getAndSet(false)) {
                t85.c((Thread) r58Var.e);
                r58Var.o();
            }
            this.b.quit();
        }
    }

    public final void d(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new l1(9, this, runnable2, runnable));
        } catch (RejectedExecutionException e) {
            sme.p("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void e(Exception exc) {
        ArrayList arrayList = this.y1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ih0) obj).c.c(exc);
        }
        arrayList.clear();
    }

    public final Bitmap f(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        fpe.e(fArr2, i);
        fpe.f(fArr2);
        Size sizeG = mrb.g(i, size);
        r58 r58Var = this.a;
        r58Var.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeG.getHeight() * sizeG.getWidth() * 4);
        u4f.a("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeG.getHeight() * sizeG.getWidth()) * 4);
        u4f.a("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = t85.a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        t85.b("glGenTextures");
        int i2 = iArr2[0];
        GLES20.glActiveTexture(33985);
        t85.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        t85.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeG.getWidth(), sizeG.getHeight(), 0, 6407, 5121, null);
        t85.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        t85.b("glGenFramebuffers");
        int i3 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i3);
        t85.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        t85.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        t85.b("glActiveTexture");
        GLES20.glBindTexture(36197, r58Var.a);
        t85.b("glBindTexture");
        r58Var.Z = null;
        GLES20.glViewport(0, 0, sizeG.getWidth(), sizeG.getHeight());
        GLES20.glScissor(0, 0, sizeG.getWidth(), sizeG.getHeight());
        r85 r85Var = (r85) r58Var.z1;
        r85Var.getClass();
        if (r85Var instanceof s85) {
            GLES20.glUniformMatrix4fv(((s85) r85Var).f, 1, false, fArr2, 0);
            t85.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        t85.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeG.getWidth(), sizeG.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        t85.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        t85.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        t85.b("glDeleteFramebuffers");
        int i4 = r58Var.a;
        GLES20.glActiveTexture(33984);
        t85.b("glActiveTexture");
        GLES20.glBindTexture(36197, i4);
        t85.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeG.getWidth(), sizeG.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.e(bitmapCreateBitmap, byteBufferAllocateDirect, sizeG.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void g(ic4 ic4Var) {
        Map map = Collections.EMPTY_MAP;
        b bVar = new b();
        bVar.c = new xc9();
        v81 v81Var = new v81(bVar);
        bVar.b = v81Var;
        bVar.a = je3.class;
        try {
            d(new jb1(this, ic4Var, bVar), new hh(3));
            bVar.a = "Init GlRenderer";
        } catch (Exception e) {
            v81Var.c(e);
        }
        try {
            v81Var.get();
        } catch (InterruptedException | ExecutionException e2) {
            e = e2;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            cp4.k("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    public final void h(ltb ltbVar) {
        ArrayList arrayList = this.y1;
        if (arrayList.isEmpty()) {
            return;
        }
        if (ltbVar == null) {
            e(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int i = -1;
                int i2 = -1;
                Bitmap bitmapF = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    ih0 ih0Var = (ih0) it.next();
                    int i3 = ih0Var.b;
                    int i4 = ih0Var.a;
                    if (i != i3 || bitmapF == null) {
                        if (bitmapF != null) {
                            bitmapF.recycle();
                        }
                        bitmapF = f((Size) ltbVar.b, (float[]) ltbVar.c, i3);
                        i2 = -1;
                        i = i3;
                    }
                    if (i2 != i4) {
                        byteArrayOutputStream.reset();
                        bitmapF.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        i2 = i4;
                    }
                    Surface surface = (Surface) ltbVar.a;
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.j(byteArray, surface);
                    ih0Var.c.a(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.f;
        surfaceTexture.getTransformMatrix(fArr);
        ltb ltbVar = null;
        for (Map.Entry entry : this.X.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            s8b s8bVar = (s8b) entry.getKey();
            float[] fArr2 = s8bVar.e;
            float[] fArr3 = this.g;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            int i = s8bVar.c;
            if (i == 34) {
                try {
                    this.a.s(surfaceTexture.getTimestamp(), fArr3, surface);
                } catch (RuntimeException e) {
                    sme.i("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            } else {
                u4f.e("Unsupported format: " + i, i == 256);
                u4f.e("Only one JPEG output is supported.", ltbVar == null);
                ltbVar = new ltb(surface, s8bVar.d, (float[]) fArr3.clone());
            }
        }
        try {
            h(ltbVar);
        } catch (RuntimeException e2) {
            e(e2);
        }
    }

    @Override // defpackage.t8b
    public final void release() {
        if (this.e.getAndSet(true)) {
            return;
        }
        d(new b2(this, 28), new hh(3));
    }
}
