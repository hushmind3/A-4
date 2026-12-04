package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.os.Build;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class df5 {
    public static final dg6 y;
    public final hf5 a;
    public Outline f;
    public float j;
    public m1f k;
    public go l;
    public go m;
    public boolean n;
    public xh1 o;
    public uqb p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public RectF x;
    public jz3 b = jde.a;
    public ig6 c = ig6.a;
    public Function1 d = t13.C1;
    public final fi e = new fi(this, 16);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final vp r = new vp();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        y = lowerCase.equals("robolectric") ? gr2.Y : ag4.f;
    }

    public df5(hf5 hf5Var) {
        this.a = hf5Var;
        hf5Var.t = false;
        hf5Var.a();
        this.t = 0L;
        this.u = 0L;
        this.v = 9205357640488583168L;
    }

    public final void a() {
        hf5 hf5Var = this.a;
        RenderNode renderNode = hf5Var.c;
        if (this.g) {
            boolean z = this.w;
            if (z || hf5Var.o > 0.0f) {
                go goVar = this.l;
                if (goVar != null) {
                    RectF rectF = this.x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.x = rectF;
                    }
                    boolean z2 = goVar instanceof go;
                    if (!z2) {
                        zq9.q("Unable to obtain android.graphics.Path");
                        return;
                    }
                    Path path = goVar.a;
                    path.computeBounds(rectF, false);
                    Outline outline = this.f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f = outline;
                    }
                    if (Build.VERSION.SDK_INT >= 30) {
                        if (!z2) {
                            zq9.q("Unable to obtain android.graphics.Path");
                            return;
                        }
                        outline.setPath(path);
                    } else {
                        if (!z2) {
                            zq9.q("Unable to obtain android.graphics.Path");
                            return;
                        }
                        outline.setConvexPath(path);
                    }
                    this.n = !outline.canClip();
                    this.l = goVar;
                    outline.setAlpha(hf5Var.h);
                    Math.round(rectF.width());
                    Math.round(rectF.height());
                    renderNode.setOutline(outline);
                    hf5Var.g = true;
                    hf5Var.a();
                    if (this.n && this.w) {
                        hf5Var.t = false;
                        hf5Var.a();
                        renderNode.discardDisplayList();
                    } else {
                        hf5Var.t = this.w;
                        hf5Var.a();
                    }
                } else {
                    hf5Var.t = z;
                    hf5Var.a();
                    Outline outline2 = this.f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jB = s8e.b(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jB = j2;
                    }
                    int i = (int) (j >> 32);
                    int i2 = (int) (j & 4294967295L);
                    int i3 = (int) (jB >> 32);
                    int i4 = (int) (jB & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), this.j);
                    outline3.setAlpha(hf5Var.h);
                    Math.round(Float.intBitsToFloat(i3));
                    Math.round(Float.intBitsToFloat(i4));
                    renderNode.setOutline(outline3);
                    hf5Var.g = true;
                    hf5Var.a();
                }
            } else {
                hf5Var.t = false;
                hf5Var.a();
                renderNode.setOutline(null);
                hf5Var.g = false;
                hf5Var.a();
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            vp vpVar = this.r;
            df5 df5Var = (df5) vpVar.b;
            if (df5Var != null) {
                df5Var.q--;
                df5Var.b();
                vpVar.b = null;
            }
            er7 er7Var = (er7) vpVar.d;
            if (er7Var != null) {
                Object[] objArr = er7Var.b;
                long[] jArr = er7Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    df5 df5Var2 = (df5) objArr[(i << 3) + i3];
                                    df5Var2.q--;
                                    df5Var2.b();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                er7Var.b();
            }
            this.a.c.discardDisplayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    public final void c(vh1 vh1Var, df5 df5Var) {
        boolean z;
        boolean z2;
        float f;
        Matrix matrix;
        hf5 hf5Var = this.a;
        RenderNode renderNode = hf5Var.c;
        if (this.s) {
            return;
        }
        a();
        if (!renderNode.hasDisplayList()) {
            try {
                g();
            } catch (Throwable unused) {
            }
        }
        boolean z3 = hf5Var.o > 0.0f;
        if (z3) {
            vh1Var.s();
        }
        Canvas canvasB = zj.b(vh1Var);
        boolean zIsHardwareAccelerated = canvasB.isHardwareAccelerated();
        if (zIsHardwareAccelerated) {
            z = z3;
        } else {
            long j = this.t;
            float f2 = (int) (j >> 32);
            float f3 = (int) (j & 4294967295L);
            long j2 = this.u;
            float f4 = f2 + ((int) (j2 >> 32));
            float f5 = ((int) (j2 & 4294967295L)) + f3;
            float f6 = hf5Var.h;
            cu0 cu0Var = hf5Var.j;
            int i = hf5Var.i;
            if (f6 >= 1.0f && i == 3 && cu0Var == null) {
                z = z3;
                if (hf5Var.x != 1) {
                    canvasB.save();
                    canvasB = canvasB;
                    f = f2;
                }
                canvasB.translate(f, f3);
                matrix = hf5Var.f;
                if (matrix == null) {
                    matrix = new Matrix();
                    hf5Var.f = matrix;
                }
                renderNode.getMatrix(matrix);
                canvasB.concat(matrix);
            } else {
                z = z3;
            }
            uqb uqbVarA = this.p;
            if (uqbVarA == null) {
                uqbVarA = ic7.a();
                this.p = uqbVarA;
            }
            uqbVarA.H(f6);
            uqbVarA.I(i);
            uqbVarA.K(cu0Var);
            canvasB = canvasB;
            f = f2;
            canvasB.saveLayer(f, f3, f4, f5, (Paint) uqbVarA.c);
            canvasB.translate(f, f3);
            matrix = hf5Var.f;
            if (matrix == null) {
                matrix = new Matrix();
                hf5Var.f = matrix;
            }
            renderNode.getMatrix(matrix);
            canvasB.concat(matrix);
        }
        boolean z4 = !zIsHardwareAccelerated && this.w;
        if (z4) {
            vh1Var.i();
            m1f m1fVarE = e();
            if (m1fVarE instanceof f88) {
                vh1.p(vh1Var, ((f88) m1fVarE).c);
            } else if (m1fVarE instanceof g88) {
                go goVarA = this.m;
                if (goVarA != null) {
                    goVarA.a.rewind();
                } else {
                    goVarA = ko.a();
                    this.m = goVarA;
                }
                go.d(goVarA, ((g88) m1fVarE).c);
                vh1Var.e(goVarA, 1);
            } else {
                if (!(m1fVarE instanceof e88)) {
                    d21.g();
                    return;
                }
                vh1Var.e(((e88) m1fVarE).c, 1);
            }
        }
        if (df5Var != null) {
            vp vpVar = df5Var.r;
            if (!vpVar.a) {
                fu5.a("Only add dependencies during a tracking");
            }
            er7 er7Var = (er7) vpVar.d;
            if (er7Var != null) {
                er7Var.a(this);
            } else if (((df5) vpVar.b) != null) {
                er7 er7Var2 = nt9.a;
                er7 er7Var3 = new er7();
                df5 df5Var2 = (df5) vpVar.b;
                df5Var2.getClass();
                er7Var3.a(df5Var2);
                er7Var3.a(this);
                vpVar.d = er7Var3;
                vpVar.b = null;
            } else {
                vpVar.b = this;
            }
            er7 er7Var4 = (er7) vpVar.e;
            if (er7Var4 != null) {
                z2 = !er7Var4.l(this);
            } else if (((df5) vpVar.c) != this) {
                z2 = true;
            } else {
                vpVar.c = null;
                z2 = false;
            }
            if (z2) {
                this.q++;
            }
        }
        yj yjVar = (yj) vh1Var;
        if (yjVar.a.isHardwareAccelerated()) {
            yjVar.a.drawRenderNode(renderNode);
        } else {
            xh1 xh1Var = this.o;
            if (xh1Var == null) {
                xh1Var = new xh1();
                this.o = xh1Var;
            }
            t10 t10Var = xh1Var.b;
            jz3 jz3Var = this.b;
            ig6 ig6Var = this.c;
            long jB = s8e.b(this.u);
            jz3 jz3VarF = t10Var.F();
            ig6 ig6VarH = t10Var.H();
            vh1 vh1VarB = t10Var.B();
            long jL = t10Var.L();
            df5 df5Var3 = (df5) t10Var.b;
            t10Var.X(jz3Var);
            t10Var.Z(ig6Var);
            t10Var.W(vh1Var);
            t10Var.a0(jB);
            t10Var.b = this;
            vh1Var.i();
            try {
                d(xh1Var);
                vh1Var.o();
                t10Var.X(jz3VarF);
                t10Var.Z(ig6VarH);
                t10Var.W(vh1VarB);
                t10Var.a0(jL);
                t10Var.b = df5Var3;
            } catch (Throwable th) {
                vh1Var.o();
                t10Var.X(jz3VarF);
                t10Var.Z(ig6VarH);
                t10Var.W(vh1VarB);
                t10Var.a0(jL);
                t10Var.b = df5Var3;
                throw th;
            }
        }
        if (z4) {
            vh1Var.o();
        }
        if (z) {
            vh1Var.j();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasB.restore();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void d(i94 i94Var) {
        vp vpVar = this.r;
        vpVar.c = (df5) vpVar.b;
        er7 er7Var = (er7) vpVar.d;
        if (er7Var != null && er7Var.h()) {
            er7 er7Var2 = (er7) vpVar.e;
            if (er7Var2 == null) {
                er7 er7Var3 = nt9.a;
                er7Var2 = new er7();
                vpVar.e = er7Var2;
            }
            er7Var2.j(er7Var);
            er7Var.b();
        }
        vpVar.a = true;
        this.d.invoke(i94Var);
        vpVar.a = false;
        df5 df5Var = (df5) vpVar.c;
        if (df5Var != null) {
            df5Var.q--;
            df5Var.b();
        }
        er7 er7Var4 = (er7) vpVar.e;
        if (er7Var4 == null || !er7Var4.h()) {
            return;
        }
        Object[] objArr = er7Var4.b;
        long[] jArr = er7Var4.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            df5 df5Var2 = (df5) objArr[(i << 3) + i3];
                            df5Var2.q--;
                            df5Var2.b();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        er7Var4.b();
    }

    public final m1f e() {
        m1f f88Var;
        m1f m1fVar = this.k;
        go goVar = this.l;
        if (m1fVar != null) {
            return m1fVar;
        }
        if (goVar != null) {
            e88 e88Var = new e88(goVar);
            this.k = e88Var;
            return e88Var;
        }
        long jB = s8e.b(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jB = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jB >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jB & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
            f88Var = new g88(ab7.a(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))));
        } else {
            f88Var = new f88(new q69(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = f88Var;
        return f88Var;
    }

    public final void f(jz3 jz3Var, ig6 ig6Var, long j, Function1 function1) {
        if (!qw5.a(this.u, j)) {
            this.u = j;
            l(this.t, j);
            if (this.i == 9205357640488583168L) {
                this.g = true;
                a();
            }
        }
        this.b = jz3Var;
        this.c = ig6Var;
        this.d = function1;
        g();
    }

    public final void g() {
        jz3 jz3Var = this.b;
        ig6 ig6Var = this.c;
        fi fiVar = this.e;
        hf5 hf5Var = this.a;
        xh1 xh1Var = hf5Var.b;
        RenderNode renderNode = hf5Var.c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        try {
            p87 p87Var = hf5Var.a;
            yj yjVar = (yj) p87Var.b;
            Canvas canvas = yjVar.a;
            yjVar.a = recordingCanvasBeginRecording;
            t10 t10Var = xh1Var.b;
            t10Var.X(jz3Var);
            t10Var.Z(ig6Var);
            t10Var.b = this;
            t10Var.a0(hf5Var.d);
            t10Var.W(yjVar);
            fiVar.invoke(xh1Var);
            ((yj) p87Var.b).a = canvas;
        } finally {
            renderNode.endRecording();
        }
    }

    public final void h(float f) {
        hf5 hf5Var = this.a;
        if (hf5Var.h == f) {
            return;
        }
        hf5Var.h = f;
        hf5Var.c.setAlpha(f);
    }

    public final void i(int i) {
        hf5 hf5Var = this.a;
        if (hf5Var.i == i) {
            return;
        }
        hf5Var.i = i;
        Paint paint = hf5Var.e;
        if (paint == null) {
            paint = new Paint();
            hf5Var.e = paint;
        }
        paint.setBlendMode(ac5.e(i));
        hf5Var.c();
    }

    public final void j(cu0 cu0Var) {
        hf5 hf5Var = this.a;
        if (x16.d(hf5Var.j, cu0Var)) {
            return;
        }
        hf5Var.j = cu0Var;
        Paint paint = hf5Var.e;
        if (paint == null) {
            paint = new Paint();
            hf5Var.e = paint;
        }
        paint.setColorFilter(cu0Var != null ? cu0Var.a : null);
        hf5Var.c();
    }

    public final void k(long j) {
        if (b28.c(this.v, j)) {
            return;
        }
        this.v = j;
        long j2 = 9223372034707292159L & j;
        RenderNode renderNode = this.a.c;
        if (j2 == 9205357640488583168L) {
            renderNode.resetPivot();
        } else {
            renderNode.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            renderNode.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    public final void l(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        hf5 hf5Var = this.a;
        hf5Var.c.setPosition(i, i2, ((int) (j2 >> 32)) + i, ((int) (4294967295L & j2)) + i2);
        hf5Var.d = s8e.b(j2);
    }

    public final void m(wv0 wv0Var) {
        RenderEffect renderEffectCreateOffsetEffect;
        hf5 hf5Var = this.a;
        if (x16.d(hf5Var.w, wv0Var)) {
            return;
        }
        hf5Var.w = wv0Var;
        if (Build.VERSION.SDK_INT >= 31) {
            RenderNode renderNode = hf5Var.c;
            if (wv0Var != null) {
                renderEffectCreateOffsetEffect = wv0Var.a;
                if (renderEffectCreateOffsetEffect == null) {
                    float f = wv0Var.b;
                    float f2 = wv0Var.c;
                    renderEffectCreateOffsetEffect = (f == 0.0f && f2 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f, f2, iub.i(wv0Var.d));
                    wv0Var.a = renderEffectCreateOffsetEffect;
                }
            } else {
                renderEffectCreateOffsetEffect = null;
            }
            renderNode.setRenderEffect(renderEffectCreateOffsetEffect);
        }
    }

    public final void n(long j, long j2, float f) {
        if (b28.c(this.h, j) && una.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = j;
        this.i = j2;
        this.j = f;
        a();
    }

    public final void o(long j) {
        if (iw5.c(this.t, j)) {
            return;
        }
        this.t = j;
        l(j, this.u);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(mc3 mc3Var) {
        cf5 cf5Var;
        if (mc3Var instanceof cf5) {
            cf5Var = (cf5) mc3Var;
            int i = cf5Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cf5Var.c = i - Integer.MIN_VALUE;
            } else {
                cf5Var = new cf5(this, mc3Var);
            }
        } else {
            cf5Var = new cf5(this, mc3Var);
        }
        Object objG = cf5Var.a;
        int i2 = cf5Var.c;
        if (i2 == 0) {
            ac5.d(objG);
            cf5Var.c = 1;
            objG = y.g(this);
            Object obj = af3.a;
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objG);
        }
        return new bn((Bitmap) objG);
    }
}
