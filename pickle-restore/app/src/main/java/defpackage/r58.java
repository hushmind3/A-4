package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class r58 implements s3c {
    public Object A1;
    public Object X;
    public Object Y;
    public Object Z;
    public int a;
    public int[] b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object y1;
    public Object z1;

    public r58() {
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        this.f = EGL14.EGL_NO_DISPLAY;
        this.g = EGL14.EGL_NO_CONTEXT;
        this.b = t85.a;
        this.Y = EGL14.EGL_NO_SURFACE;
        this.y1 = Collections.EMPTY_MAP;
        this.z1 = null;
        this.A1 = q85.a;
        this.a = -1;
    }

    public void c(ic4 ic4Var, wh0 wh0Var) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            in3.j("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize((EGLDisplay) this.f, iArr, 0, iArr, 1)) {
            this.f = EGL14.EGL_NO_DISPLAY;
            in3.j("Unable to initialize EGL14");
            return;
        }
        if (wh0Var != null) {
            wh0Var.b = iArr[0] + "." + iArr[1];
        }
        int i = ic4Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.f, new int[]{12324, i, 12323, i, 12322, i, 12321, ic4Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, ic4Var.a() ? 64 : 4, 12610, ic4Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            in3.j("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.f, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, ic4Var.a() ? 3 : 2, 12344}, 0);
        t85.a("eglCreateContext");
        this.X = eGLConfig;
        this.g = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext((EGLDisplay) this.f, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public mi0 d(Surface surface) {
        try {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLConfig eGLConfig = (EGLConfig) this.X;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceI = t85.i(eGLDisplay, eGLConfig, surface, this.b);
            EGLDisplay eGLDisplay2 = (EGLDisplay) this.f;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
            int i = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
            Size size = new Size(i, iArr2[0]);
            return new mi0(eGLSurfaceI, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            sme.p("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public void e() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f;
        EGLConfig eGLConfig = (EGLConfig) this.X;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = t85.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        t85.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            this.Y = eGLSurfaceEglCreatePbufferSurface;
        } else {
            in3.j("surface was null");
        }
    }

    public int f(int i) {
        int i2;
        aq7 aq7Var = (aq7) this.c;
        int i3 = aq7Var.b;
        int i4 = 0;
        if (i3 <= 0) {
            lo3.g("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = aq7Var.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public float g(int i, int i2, boolean z) {
        he4 he4Var;
        float f;
        aq7 aq7Var = (aq7) this.c;
        if (i >= aq7Var.b - 1) {
            f = i2;
        } else {
            int iC = aq7Var.c(i);
            int iC2 = aq7Var.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                v3c v3cVar = (v3c) ((bq7) this.d).b(iC);
                if (v3cVar == null || (he4Var = v3cVar.b) == null) {
                    he4Var = (he4) this.e;
                }
                float f2 = i3;
                float fD = he4Var.d((i2 - iC) / f2);
                return z ? fD : ((f2 * fD) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public wb8 h(ic4 ic4Var) {
        t85.d((AtomicBoolean) this.c, false);
        try {
            c(ic4Var, null);
            e();
            m((EGLSurface) this.Y);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString((EGLDisplay) this.f, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new wb8(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            sme.p("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new wb8("", "");
        } finally {
            o();
        }
    }

    @Override // defpackage.p3c
    public iu i(long j, iu iuVar, iu iuVar2, iu iuVar3) {
        long j2 = j / 1000000;
        int[] iArr = r3c.a;
        long j3 = this.a;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return iuVar3;
        }
        l(iuVar, iuVar2, iuVar3);
        iu iuVar4 = (iu) this.X;
        iuVar4.getClass();
        int i = 0;
        if (((zl3) this.A1) != r3c.c) {
            int i2 = (int) j4;
            float fG = g(f(i2), i2, false);
            float[] fArr = (float[]) this.z1;
            d30[][] d30VarArr = (d30[][]) ((zl3) this.A1).b;
            float f = d30VarArr[0][0].a;
            float f2 = d30VarArr[d30VarArr.length - 1][0].b;
            if (fG < f) {
                fG = f;
            }
            if (fG <= f2) {
                f2 = fG;
            }
            int length = fArr.length;
            boolean z = false;
            for (d30[] d30VarArr2 : d30VarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    d30 d30Var = d30VarArr2[i4];
                    if (f2 <= d30Var.b) {
                        if (d30Var.p) {
                            fArr[i3] = d30Var.q;
                            fArr[i3 + 1] = d30Var.r;
                        } else {
                            d30Var.c(f2);
                            fArr[i3] = d30Var.a();
                            fArr[i3 + 1] = d30Var.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                iuVar4.e(i, fArr[i]);
                i++;
            }
        } else {
            iu iuVarR = r((j4 - 1) * 1000000, iuVar, iuVar2, iuVar3);
            iu iuVarR2 = r(j4 * 1000000, iuVar, iuVar2, iuVar3);
            int iB = iuVarR.b();
            while (i < iB) {
                iuVar4.e(i, (iuVarR.a(i) - iuVarR2.a(i)) * 1000.0f);
                i++;
            }
        }
        return iuVar4;
    }

    public xh0 j(ic4 ic4Var) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        t85.d(atomicBoolean, false);
        wh0 wh0Var = new wh0();
        wh0Var.a = "0.0";
        wh0Var.b = "0.0";
        wh0Var.c = "";
        wh0Var.d = "";
        try {
            if (ic4Var.a()) {
                wb8 wb8VarH = h(ic4Var);
                String str = (String) wb8VarH.a;
                String str2 = (String) wb8VarH.b;
                if (!str.contains("GL_EXT_YUV_target")) {
                    sme.o("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    ic4Var = ic4.d;
                }
                this.b = t85.f(str2, ic4Var);
                wh0Var.c = str;
                wh0Var.d = str2;
            }
            c(ic4Var, wh0Var);
            e();
            m((EGLSurface) this.Y);
            wh0Var.a = t85.j();
            this.y1 = t85.g(ic4Var);
            int iH = t85.h();
            this.a = iH;
            u(iH);
            this.e = Thread.currentThread();
            atomicBoolean.set(true);
            if ("".isEmpty()) {
                return new xh0(wh0Var.a, wh0Var.b, wh0Var.c, wh0Var.d);
            }
            in3.j("Missing required properties:".concat(""));
            return null;
        } catch (IllegalArgumentException | IllegalStateException e) {
            o();
            throw e;
        }
    }

    @Override // defpackage.s3c
    public int k() {
        return 0;
    }

    public void l(iu iuVar, iu iuVar2, iu iuVar3) {
        float[] fArr;
        bq7 bq7Var = (bq7) this.d;
        aq7 aq7Var = (aq7) this.c;
        boolean z = ((zl3) this.A1) != r3c.c;
        if (((iu) this.g) == null) {
            this.g = iuVar.c();
            this.X = iuVar3.c();
            int i = aq7Var.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = aq7Var.c(i2) / 1000.0f;
            }
            this.f = fArr2;
            int i3 = aq7Var.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.b = iArr;
        }
        if (z) {
            if (((zl3) this.A1) != r3c.c && x16.d((iu) this.Y, iuVar) && x16.d((iu) this.Z, iuVar2)) {
                return;
            }
            this.Y = iuVar;
            this.Z = iuVar2;
            int iB = iuVar.b() + (iuVar.b() % 2);
            this.y1 = new float[iB];
            this.z1 = new float[iB];
            int i5 = aq7Var.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = aq7Var.c(i6);
                v3c v3cVar = (v3c) bq7Var.b(iC);
                if (iC == 0 && v3cVar == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = iuVar.a(i7);
                    }
                } else if (iC == this.a && v3cVar == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = iuVar2.a(i8);
                    }
                } else {
                    v3cVar.getClass();
                    iu iuVar4 = v3cVar.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = iuVar4.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.A1 = new zl3(this.b, (float[]) this.f, fArr3);
        }
    }

    public void m(EGLSurface eGLSurface) {
        ((EGLDisplay) this.f).getClass();
        ((EGLContext) this.g).getClass();
        if (EGL14.eglMakeCurrent((EGLDisplay) this.f, eGLSurface, eGLSurface, (EGLContext) this.g)) {
            return;
        }
        in3.j("eglMakeCurrent failed");
    }

    public void n(Surface surface) {
        t85.d((AtomicBoolean) this.c, true);
        t85.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, t85.j);
    }

    public void o() {
        HashMap map = (HashMap) this.d;
        Iterator it = ((Map) this.y1).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((r85) it.next()).a);
        }
        this.y1 = Collections.EMPTY_MAP;
        this.z1 = null;
        if (!Objects.equals((EGLDisplay) this.f, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (mi0 mi0Var : map.values()) {
                if (!Objects.equals(mi0Var.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.f, mi0Var.a)) {
                    try {
                        t85.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        sme.i("GLUtils", e.toString(), e);
                    }
                }
            }
            map.clear();
            if (!Objects.equals((EGLSurface) this.Y, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.f, (EGLSurface) this.Y);
                this.Y = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.g, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.f, (EGLContext) this.g);
                this.g = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.f);
            this.f = EGL14.EGL_NO_DISPLAY;
        }
        this.X = null;
        this.a = -1;
        this.A1 = q85.a;
        this.Z = null;
        this.e = null;
    }

    public void p(Surface surface, boolean z) {
        if (((Surface) this.Z) == surface) {
            this.Z = null;
            m((EGLSurface) this.Y);
        }
        HashMap map = (HashMap) this.d;
        mi0 mi0Var = z ? (mi0) map.remove(surface) : (mi0) map.put(surface, t85.j);
        if (mi0Var == null || mi0Var == t85.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface((EGLDisplay) this.f, mi0Var.a);
        } catch (RuntimeException e) {
            sme.p("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
        }
    }

    @Override // defpackage.s3c
    public int q() {
        return this.a;
    }

    @Override // defpackage.p3c
    public iu r(long j, iu iuVar, iu iuVar2, iu iuVar3) {
        iu iuVar4;
        iu iuVar5;
        iu iuVar6 = iuVar;
        iu iuVar7 = iuVar2;
        aq7 aq7Var = (aq7) this.c;
        long j2 = j / 1000000;
        int[] iArr = r3c.a;
        int i = this.a;
        long j3 = i;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i2 = (int) j3;
        bq7 bq7Var = (bq7) this.d;
        v3c v3cVar = (v3c) bq7Var.b(i2);
        if (v3cVar != null) {
            return v3cVar.a;
        }
        if (i2 >= i) {
            return iuVar7;
        }
        if (i2 <= 0) {
            return iuVar6;
        }
        l(iuVar6, iuVar7, iuVar3);
        iu iuVar8 = (iu) this.g;
        iuVar8.getClass();
        int i3 = 0;
        if (((zl3) this.A1) != r3c.c) {
            float fG = g(f(i2), i2, false);
            float[] fArr = (float[]) this.y1;
            d30[][] d30VarArr = (d30[][]) ((zl3) this.A1).b;
            int length = d30VarArr.length - 1;
            float f = d30VarArr[0][0].a;
            float f2 = d30VarArr[length][0].b;
            int length2 = fArr.length;
            if (fG < f || fG > f2) {
                if (fG > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = fG - f;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2 - 1) {
                    d30 d30Var = d30VarArr[length][i5];
                    boolean z = d30Var.p;
                    float f4 = d30Var.r;
                    float f5 = d30Var.q;
                    if (z) {
                        float f6 = d30Var.a;
                        float f7 = d30Var.k;
                        float f8 = d30Var.c;
                        fArr[i4] = (f5 * f3) + je3.c(d30Var.e, f8, (f - f6) * f7, f8);
                        float f9 = (f - f6) * f7;
                        float f10 = d30Var.d;
                        fArr[i4 + 1] = (f4 * f3) + je3.c(d30Var.f, f10, f9, f10);
                    } else {
                        d30Var.c(f);
                        fArr[i4] = (d30Var.a() * f3) + (d30Var.n * d30Var.h) + f5;
                        fArr[i4 + 1] = (d30Var.b() * f3) + (d30Var.o * d30Var.i) + f4;
                    }
                    i4 += 2;
                    i5++;
                    d30VarArr = d30VarArr;
                }
            } else {
                int length3 = d30VarArr.length;
                int i6 = 0;
                boolean z2 = false;
                while (i6 < length3) {
                    int i7 = i3;
                    int i8 = i7;
                    while (i7 < length2 - 1) {
                        d30 d30Var2 = d30VarArr[i6][i8];
                        if (fG <= d30Var2.b) {
                            if (d30Var2.p) {
                                float f11 = d30Var2.a;
                                float f12 = d30Var2.k;
                                float f13 = d30Var2.c;
                                fArr[i7] = je3.c(d30Var2.e, f13, (fG - f11) * f12, f13);
                                float f14 = d30Var2.d;
                                fArr[i7 + 1] = je3.c(d30Var2.f, f14, (fG - f11) * f12, f14);
                            } else {
                                d30Var2.c(fG);
                                fArr[i7] = (d30Var2.n * d30Var2.h) + d30Var2.q;
                                fArr[i7 + 1] = (d30Var2.o * d30Var2.i) + d30Var2.r;
                            }
                            z2 = true;
                        }
                        i7 += 2;
                        i8++;
                    }
                    if (z2) {
                        break;
                    }
                    i6++;
                    i3 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                iuVar8.e(i9, fArr[i9]);
            }
        } else {
            int iF = f(i2);
            float fG2 = g(iF, i2, true);
            v3c v3cVar2 = (v3c) bq7Var.b(aq7Var.c(iF));
            if (v3cVar2 != null && (iuVar5 = v3cVar2.a) != null) {
                iuVar6 = iuVar5;
            }
            v3c v3cVar3 = (v3c) bq7Var.b(aq7Var.c(iF + 1));
            if (v3cVar3 != null && (iuVar4 = v3cVar3.a) != null) {
                iuVar7 = iuVar4;
            }
            int iB = iuVar8.b();
            for (int i10 = 0; i10 < iB; i10++) {
                iuVar8.e(i10, (iuVar7.a(i10) * fG2) + ((1.0f - fG2) * iuVar6.a(i10)));
            }
        }
        return iuVar8;
    }

    public void s(long j, float[] fArr, Surface surface) {
        t85.d((AtomicBoolean) this.c, true);
        t85.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        u4f.e("The surface is not registered.", map.containsKey(surface));
        mi0 mi0VarD = (mi0) map.get(surface);
        Objects.requireNonNull(mi0VarD);
        if (mi0VarD == t85.j) {
            mi0VarD = d(surface);
            if (mi0VarD == null) {
                return;
            } else {
                map.put(surface, mi0VarD);
            }
        }
        int i = mi0VarD.c;
        int i2 = mi0VarD.b;
        EGLSurface eGLSurface = mi0VarD.a;
        if (surface != ((Surface) this.Z)) {
            m(eGLSurface);
            this.Z = surface;
            GLES20.glViewport(0, 0, i2, i);
            GLES20.glScissor(0, 0, i2, i);
        }
        r85 r85Var = (r85) this.z1;
        r85Var.getClass();
        if (r85Var instanceof s85) {
            GLES20.glUniformMatrix4fv(((s85) r85Var).f, 1, false, fArr, 0);
            t85.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        t85.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        sme.o("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        p(surface, false);
    }

    public void u(int i) {
        r85 r85Var = (r85) ((Map) this.y1).get((q85) this.A1);
        if (r85Var == null) {
            aw7.v((q85) this.A1, "Unable to configure program for input format: ");
            return;
        }
        if (((r85) this.z1) != r85Var) {
            this.z1 = r85Var;
            r85Var.b();
            Log.d("OpenGlRenderer", "Using program for input format " + ((q85) this.A1) + ": " + ((r85) this.z1));
        }
        GLES20.glActiveTexture(33984);
        t85.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        t85.b("glBindTexture");
    }

    public r58(aq7 aq7Var, bq7 bq7Var, int i, he4 he4Var) {
        this.c = aq7Var;
        this.d = bq7Var;
        this.a = i;
        this.e = he4Var;
        this.b = r3c.a;
        float[] fArr = r3c.b;
        this.f = fArr;
        this.y1 = fArr;
        this.z1 = fArr;
        this.A1 = r3c.c;
    }
}
