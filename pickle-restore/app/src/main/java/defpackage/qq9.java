package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import com.caverock.androidsvg.b;
import com.google.android.gms.tasks.Tasks;
import com.google.android.libraries.places.api.model.zzcw;
import com.google.android.libraries.places.api.model.zzcx;
import com.google.android.libraries.places.api.model.zzho;
import com.pickle.client.R;
import com.stytch.sdk.common.ConstantsKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qq9 implements x40 {
    public static HashSet g;
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public qq9(int i) {
        switch (i) {
            case 18:
                this.a = new ArrayList();
                this.b = new ArrayList();
                new ArrayList();
                xf7 xf7Var = new xf7();
                xf7Var.j(0);
                this.e = xf7Var;
                xf7 xf7Var2 = new xf7();
                xf7Var2.j(wyd.a);
                this.f = xf7Var2;
                while (true) {
                    ArrayList arrayList = (ArrayList) this.a;
                    int i2 = 3;
                    if (arrayList.size() >= 3) {
                        break;
                    } else {
                        int size = arrayList.size();
                        xf7 xf7Var3 = new xf7();
                        gq7 gq7Var = new gq7();
                        arrayList.add(xf7Var3);
                        ((ArrayList) this.b).add(gq7Var);
                        int i3 = 1;
                        xf7Var3.l(gq7Var, new rrb(i3, new y0e(this, size, 2)));
                        gq7 gq7Var2 = (gq7) this.c;
                        if (gq7Var2 != null) {
                            xf7Var3.l(gq7Var2, new rrb(i3, new y0e(this, size, i2)));
                        }
                        gq7 gq7Var3 = (gq7) this.d;
                        if (gq7Var3 != null) {
                            xf7Var3.l(gq7Var3, new rrb(i3, new y0e(this, size, 4)));
                        }
                    }
                }
                break;
            default:
                this.a = new int[]{2131230935, 2131230933, 2131230859};
                this.b = new int[]{2131230883, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.c = new int[]{2131230932, 2131230934, 2131230876, R.drawable.abc_text_cursor_material, 2131230929, 2131230930, 2131230931};
                this.d = new int[]{2131230908, R.drawable.abc_cab_background_internal_bg, 2131230907};
                this.e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public static LayerDrawable D(pd9 pd9Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = pd9Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = pd9Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean F(ef7 ef7Var, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = ef7Var.a;
        int i4 = ef7Var.b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && ef7Var.c == i2) {
            return true;
        }
        return !z && i4 == -1 && ef7Var.e == i3;
    }

    public static boolean G(ip9 ip9Var, long j) {
        return (ip9Var.a & j) != 0;
    }

    public static Path K(dp9 dp9Var) {
        Path path = new Path();
        float[] fArr = dp9Var.o;
        path.moveTo(fArr[0], fArr[1]);
        int i = 2;
        while (true) {
            float[] fArr2 = dp9Var.o;
            if (i >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i], fArr2[i + 1]);
            i += 2;
        }
        if (dp9Var instanceof ep9) {
            path.close();
        }
        if (dp9Var.h == null) {
            dp9Var.h = e(path);
        }
        return path;
    }

    public static void b(float f, float f2, float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7, bp9 bp9Var) {
        if (f == f6 && f2 == f7) {
            return;
        }
        if (f3 == 0.0f || f4 == 0.0f) {
            bp9Var.e(f6, f7);
            return;
        }
        float fAbs = Math.abs(f3);
        float fAbs2 = Math.abs(f4);
        double radians = Math.toRadians(((double) f5) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = ((double) (f - f6)) / 2.0d;
        double d2 = ((double) (f2 - f7)) / 2.0d;
        double d3 = (dSin * d2) + (dCos * d);
        double d4 = (dCos * d2) + ((-dSin) * d);
        double d5 = fAbs * fAbs;
        double d6 = fAbs2 * fAbs2;
        double d7 = d3 * d3;
        double d8 = d4 * d4;
        double d9 = (d8 / d6) + (d7 / d5);
        if (d9 > 0.99999d) {
            double dSqrt = Math.sqrt(d9) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d5 = fAbs * fAbs;
            d6 = fAbs2 * fAbs2;
        }
        double d10 = z == z2 ? -1.0d : 1.0d;
        double d11 = d5 * d6;
        double d12 = d5 * d8;
        double d13 = d6 * d7;
        double d14 = ((d11 - d12) - d13) / (d12 + d13);
        if (d14 < 0.0d) {
            d14 = 0.0d;
        }
        double dSqrt2 = Math.sqrt(d14) * d10;
        double d15 = fAbs;
        double d16 = fAbs2;
        double d17 = ((d15 * d4) / d16) * dSqrt2;
        double d18 = dSqrt2 * (-((d16 * d3) / d15));
        double d19 = ((dCos * d17) - (dSin * d18)) + (((double) (f + f6)) / 2.0d);
        double d20 = (dCos * d18) + (dSin * d17) + (((double) (f2 + f7)) / 2.0d);
        double d21 = (d3 - d17) / d15;
        double d22 = (d4 - d18) / d16;
        double d23 = ((-d3) - d17) / d15;
        double d24 = ((-d4) - d18) / d16;
        double d25 = (d22 * d22) + (d21 * d21);
        double dAcos = Math.acos(d21 / Math.sqrt(d25)) * (d22 < 0.0d ? -1.0d : 1.0d);
        double dSqrt3 = Math.sqrt(((d24 * d24) + (d23 * d23)) * d25);
        double d26 = (d22 * d24) + (d21 * d23);
        double d27 = d26 / dSqrt3;
        double dAcos2 = ((d21 * d24) - (d22 * d23) < 0.0d ? -1.0d : 1.0d) * (d27 < -1.0d ? 3.141592653589793d : d27 > 1.0d ? 0.0d : Math.acos(d27));
        if (!z2 && dAcos2 > 0.0d) {
            dAcos2 -= 6.283185307179586d;
        } else if (z2 && dAcos2 < 0.0d) {
            dAcos2 += 6.283185307179586d;
        }
        double d28 = dAcos2 % 6.283185307179586d;
        double d29 = dAcos % 6.283185307179586d;
        int iCeil = (int) Math.ceil((Math.abs(d28) * 2.0d) / 3.141592653589793d);
        double d30 = d28 / ((double) iCeil);
        double d31 = d30 / 2.0d;
        double dSin2 = (Math.sin(d31) * 1.3333333333333333d) / (Math.cos(d31) + 1.0d);
        int i = iCeil * 6;
        float[] fArr = new float[i];
        int i2 = 0;
        int i3 = 0;
        while (i2 < iCeil) {
            double d32 = d29;
            double d33 = (((double) i2) * d30) + d32;
            double dCos2 = Math.cos(d33);
            double dSin3 = Math.sin(d33);
            int i4 = i2;
            int i5 = i3;
            fArr[i5] = (float) (dCos2 - (dSin2 * dSin3));
            fArr[i3 + 1] = (float) ((dCos2 * dSin2) + dSin3);
            double d34 = d33 + d30;
            double dCos3 = Math.cos(d34);
            double dSin4 = Math.sin(d34);
            fArr[i5 + 2] = (float) ((dSin2 * dSin4) + dCos3);
            fArr[i5 + 3] = (float) (dSin4 - (dSin2 * dCos3));
            fArr[i5 + 4] = (float) dCos3;
            i3 = i5 + 6;
            fArr[i5 + 5] = (float) dSin4;
            i2 = i4 + 1;
            d29 = d32;
            iCeil = iCeil;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f5);
        matrix.postTranslate((float) d19, (float) d20);
        matrix.mapPoints(fArr);
        fArr[i - 2] = f6;
        fArr[i - 1] = f7;
        for (int i6 = 0; i6 < i; i6 += 6) {
            bp9Var.c(fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i6 + 3], fArr[i6 + 4], fArr[i6 + 5]);
        }
    }

    public static boolean c(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static void d0(oq9 oq9Var, boolean z, rp9 rp9Var) {
        int i;
        ip9 ip9Var = oq9Var.a;
        float fFloatValue = (z ? ip9Var.c : ip9Var.e).floatValue();
        if (rp9Var instanceof lo9) {
            i = ((lo9) rp9Var).a;
        } else if (!(rp9Var instanceof mo9)) {
            return;
        } else {
            i = oq9Var.a.y1.a;
        }
        int iL = l(i, fFloatValue);
        if (z) {
            oq9Var.d.setColor(iL);
        } else {
            oq9Var.e.setColor(iL);
        }
    }

    public static cr7 e(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new cr7(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public static void e0(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterF;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = ex.b;
        }
        PorterDuff.Mode mode2 = ex.b;
        synchronized (ex.class) {
            porterDuffColorFilterF = pd9.f(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilterF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r7 != 9) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix g(defpackage.cr7 r9, defpackage.cr7 r10, defpackage.rr8 r11) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r11 == 0) goto L8a
            qr8 r1 = r11.a
            if (r1 != 0) goto Ld
            goto L8a
        Ld:
            float r2 = r9.d
            float r3 = r10.d
            float r2 = r2 / r3
            float r3 = r9.e
            float r4 = r10.e
            float r3 = r3 / r4
            float r4 = r10.b
            float r4 = -r4
            float r5 = r10.c
            float r5 = -r5
            rr8 r6 = defpackage.rr8.c
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L33
            float r10 = r9.b
            float r9 = r9.c
            r0.preTranslate(r10, r9)
            r0.preScale(r2, r3)
            r0.preTranslate(r4, r5)
            return r0
        L33:
            int r11 = r11.b
            r6 = 2
            if (r11 != r6) goto L3d
            float r11 = java.lang.Math.max(r2, r3)
            goto L41
        L3d:
            float r11 = java.lang.Math.min(r2, r3)
        L41:
            float r2 = r9.d
            float r2 = r2 / r11
            float r3 = r9.e
            float r3 = r3 / r11
            int r7 = r1.ordinal()
            r8 = 1073741824(0x40000000, float:2.0)
            if (r7 == r6) goto L66
            r6 = 3
            if (r7 == r6) goto L61
            r6 = 5
            if (r7 == r6) goto L66
            r6 = 6
            if (r7 == r6) goto L61
            r6 = 8
            if (r7 == r6) goto L66
            r6 = 9
            if (r7 == r6) goto L61
            goto L6b
        L61:
            float r6 = r10.d
            float r6 = r6 - r2
        L64:
            float r4 = r4 - r6
            goto L6b
        L66:
            float r6 = r10.d
            float r6 = r6 - r2
            float r6 = r6 / r8
            goto L64
        L6b:
            int r1 = r1.ordinal()
            switch(r1) {
                case 4: goto L78;
                case 5: goto L78;
                case 6: goto L78;
                case 7: goto L73;
                case 8: goto L73;
                case 9: goto L73;
                default: goto L72;
            }
        L72:
            goto L7d
        L73:
            float r10 = r10.e
            float r10 = r10 - r3
        L76:
            float r5 = r5 - r10
            goto L7d
        L78:
            float r10 = r10.e
            float r10 = r10 - r3
            float r10 = r10 / r8
            goto L76
        L7d:
            float r10 = r9.b
            float r9 = r9.c
            r0.preTranslate(r10, r9)
            r0.preScale(r11, r11)
            r0.preTranslate(r4, r5)
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq9.g(cr7, cr7, rr8):android.graphics.Matrix");
    }

    public static Typeface j(int i, Integer num, String str) {
        int i2;
        boolean z = i == 2;
        if (num.intValue() > 500) {
            i2 = z ? 3 : 1;
        } else {
            i2 = z ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i2);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "serif":
                return Typeface.create(Typeface.SERIF, i2);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            default:
                return null;
        }
    }

    public static int l(int i, float f) {
        int i2 = 255;
        int iRound = Math.round(((i >> 24) & 255) * f);
        if (iRound < 0) {
            i2 = 0;
        } else if (iRound <= 255) {
            i2 = iRound;
        }
        return (i & 16777215) | (i2 << 24);
    }

    public static ColorStateList m(Context context, int i) {
        int iC = xlb.c(context, R.attr.colorControlHighlight);
        int iB = xlb.b(context, R.attr.colorButtonNormal);
        int[] iArr = xlb.b;
        int[] iArr2 = xlb.d;
        int iB2 = wt2.b(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, xlb.c, xlb.f}, new int[]{iB, iB2, wt2.b(iC, i), i});
    }

    public static void t(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    public static void v(po9 po9Var, String str) {
        op9 op9VarD = po9Var.a.d(str);
        if (op9VarD == null) {
            Log.w("SVGAndroidRenderer", "Gradient reference '" + str + "' not found");
            return;
        }
        if (!(op9VarD instanceof po9)) {
            t("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (op9VarD == po9Var) {
            t("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        po9 po9Var2 = (po9) op9VarD;
        if (po9Var.i == null) {
            po9Var.i = po9Var2.i;
        }
        if (po9Var.j == null) {
            po9Var.j = po9Var2.j;
        }
        if (po9Var.k == 0) {
            po9Var.k = po9Var2.k;
        }
        if (po9Var.h.isEmpty()) {
            po9Var.h = po9Var2.h;
        }
        try {
            if (po9Var instanceof pp9) {
                pp9 pp9Var = (pp9) po9Var;
                pp9 pp9Var2 = (pp9) op9VarD;
                if (pp9Var.m == null) {
                    pp9Var.m = pp9Var2.m;
                }
                if (pp9Var.n == null) {
                    pp9Var.n = pp9Var2.n;
                }
                if (pp9Var.o == null) {
                    pp9Var.o = pp9Var2.o;
                }
                if (pp9Var.p == null) {
                    pp9Var.p = pp9Var2.p;
                }
            } else {
                w((tp9) po9Var, (tp9) op9VarD);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = po9Var2.l;
        if (str2 != null) {
            v(po9Var, str2);
        }
    }

    public static void w(tp9 tp9Var, tp9 tp9Var2) {
        if (tp9Var.m == null) {
            tp9Var.m = tp9Var2.m;
        }
        if (tp9Var.n == null) {
            tp9Var.n = tp9Var2.n;
        }
        if (tp9Var.o == null) {
            tp9Var.o = tp9Var2.o;
        }
        if (tp9Var.p == null) {
            tp9Var.p = tp9Var2.p;
        }
        if (tp9Var.q == null) {
            tp9Var.q = tp9Var2.q;
        }
    }

    public static void x(cp9 cp9Var, String str) {
        op9 op9VarD = cp9Var.a.d(str);
        if (op9VarD == null) {
            Log.w("SVGAndroidRenderer", "Pattern reference '" + str + "' not found");
            return;
        }
        if (!(op9VarD instanceof cp9)) {
            t("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (op9VarD == cp9Var) {
            t("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        cp9 cp9Var2 = (cp9) op9VarD;
        if (cp9Var.p == null) {
            cp9Var.p = cp9Var2.p;
        }
        if (cp9Var.q == null) {
            cp9Var.q = cp9Var2.q;
        }
        if (cp9Var.r == null) {
            cp9Var.r = cp9Var2.r;
        }
        if (cp9Var.s == null) {
            cp9Var.s = cp9Var2.s;
        }
        if (cp9Var.t == null) {
            cp9Var.t = cp9Var2.t;
        }
        if (cp9Var.u == null) {
            cp9Var.u = cp9Var2.u;
        }
        if (cp9Var.v == null) {
            cp9Var.v = cp9Var2.v;
        }
        if (cp9Var.i.isEmpty()) {
            cp9Var.i = cp9Var2.i;
        }
        if (cp9Var.o == null) {
            cp9Var.o = cp9Var2.o;
        }
        if (cp9Var.n == null) {
            cp9Var.n = cp9Var2.n;
        }
        String str2 = cp9Var2.w;
        if (str2 != null) {
            x(cp9Var, str2);
        }
    }

    public static ef7 y(un8 un8Var, tr5 tr5Var, ef7 ef7Var, enb enbVar) {
        sq4 sq4Var = (sq4) un8Var;
        gnb gnbVarL0 = sq4Var.L0();
        int iI0 = sq4Var.I0();
        Object objL = gnbVarL0.p() ? null : gnbVarL0.l(iI0);
        int iB = (sq4Var.U0() || gnbVarL0.p()) ? -1 : gnbVarL0.f(iI0, enbVar, false).b(m1c.I(sq4Var.J0()) - enbVar.e);
        for (int i = 0; i < tr5Var.size(); i++) {
            ef7 ef7Var2 = (ef7) tr5Var.get(i);
            if (F(ef7Var2, objL, sq4Var.U0(), sq4Var.F0(), sq4Var.G0(), iB)) {
                return ef7Var2;
            }
        }
        if (tr5Var.isEmpty() && ef7Var != null && F(ef7Var, objL, sq4Var.U0(), sq4Var.F0(), sq4Var.G0(), iB)) {
            return ef7Var;
        }
        return null;
    }

    public void A(qp9 qp9Var, oq9 oq9Var) {
        int i;
        ArrayList arrayList = new ArrayList();
        while (true) {
            i = 0;
            if (qp9Var instanceof op9) {
                arrayList.add(0, (op9) qp9Var);
            }
            Object obj = qp9Var.b;
            if (obj == null) {
                break;
            } else {
                qp9Var = (qp9) obj;
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            m0(oq9Var, (op9) obj2);
        }
        oq9 oq9Var2 = (oq9) this.c;
        oq9Var.g = oq9Var2.g;
        oq9Var.f = oq9Var2.f;
    }

    public int B() {
        int i;
        ip9 ip9Var = ((oq9) this.c).a;
        if (ip9Var.W1 == 1 || (i = ip9Var.X1) == 2) {
            return ip9Var.X1;
        }
        return i == 1 ? 3 : 1;
    }

    public int C() {
        int iP;
        aoe.h();
        u4f.e("The ImageReader is not initialized.", ((fz5) this.b) != null);
        fz5 fz5Var = (fz5) this.b;
        synchronized (fz5Var.c) {
            iP = ((eq5) fz5Var.d).p() - fz5Var.a;
        }
        return iP;
    }

    public ColorStateList E(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return nd0.f(context, R.color.abc_tint_edittext);
        }
        if (i == 2131230925) {
            return nd0.f(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return m(context, xlb.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return m(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return m(context, xlb.c(context, R.attr.colorAccent));
            }
            if (i == 2131230920 || i == R.drawable.abc_spinner_textfield_background_material) {
                return nd0.f(context, R.color.abc_tint_spinner);
            }
            if (c((int[]) this.b, i)) {
                return xlb.d(context, R.attr.colorControlNormal);
            }
            if (c((int[]) this.e, i)) {
                return nd0.f(context, R.color.abc_tint_default);
            }
            if (c((int[]) this.f, i)) {
                return nd0.f(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return nd0.f(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = xlb.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = xlb.b;
            iArr2[0] = xlb.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = xlb.e;
            iArr2[1] = xlb.c(context, R.attr.colorControlActivated);
            iArr[2] = xlb.f;
            iArr2[2] = xlb.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = xlb.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = xlb.e;
            iArr2[1] = xlb.c(context, R.attr.colorControlActivated);
            iArr[2] = xlb.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public Uri H(String str, Bitmap bitmap, sj8 sj8Var) {
        sj8 sj8Var2;
        sj8 sj8Var3;
        str.getClass();
        ((mk4) this.f).d(str);
        HashMap map = (HashMap) this.b;
        Object rj8Var = map.get(str);
        if (rj8Var == null) {
            rj8Var = new rj8();
            map.put(str, rj8Var);
        }
        rj8 rj8Var2 = (rj8) rj8Var;
        if (rj8Var2.a == null && bitmap != null && (((sj8Var2 = rj8Var2.b) == null || sj8Var2.compareTo(sj8Var) < 0) && ((sj8Var3 = rj8Var2.c) == null || sj8Var3.compareTo(sj8Var) < 0))) {
            kotlinx.coroutines.CoroutineScope ec3Var = (kotlinx.coroutines.CoroutineScope) this.a;
            as3 as3Var = j54.a;
            qce.f(ec3Var, z77.a, null, new vt5(this, str, bitmap, sj8Var, (kotlin.coroutines.Continuation<Object>) null, 9), 2);
        }
        return rj8Var2.a;
    }

    public Path I(jo9 jo9Var) {
        uo9 uo9Var = jo9Var.o;
        float fG = uo9Var != null ? uo9Var.g(this) : 0.0f;
        uo9 uo9Var2 = jo9Var.p;
        float fH = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
        float fD = jo9Var.q.d(this);
        float f = fG - fD;
        float f2 = fH - fD;
        float f3 = fG + fD;
        float f4 = fH + fD;
        if (jo9Var.h == null) {
            float f5 = 2.0f * fD;
            jo9Var.h = new cr7(f, f2, f5, f5);
        }
        float f6 = fD * 0.5522848f;
        Path path = new Path();
        path.moveTo(fG, f2);
        float f7 = fG + f6;
        float f8 = fH - f6;
        path.cubicTo(f7, f2, f3, f8, f3, fH);
        float f9 = fH + f6;
        path.cubicTo(f3, f9, f7, f4, fG, f4);
        float f10 = fG - f6;
        path.cubicTo(f10, f4, f, f9, f, fH);
        path.cubicTo(f, f8, f10, f2, fG, f2);
        path.close();
        return path;
    }

    public Path J(oo9 oo9Var) {
        uo9 uo9Var = oo9Var.o;
        float fG = uo9Var != null ? uo9Var.g(this) : 0.0f;
        uo9 uo9Var2 = oo9Var.p;
        float fH = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
        float fG2 = oo9Var.q.g(this);
        float fH2 = oo9Var.r.h(this);
        float f = fG - fG2;
        float f2 = fH - fH2;
        float f3 = fG + fG2;
        float f4 = fH + fH2;
        if (oo9Var.h == null) {
            oo9Var.h = new cr7(f, f2, fG2 * 2.0f, 2.0f * fH2);
        }
        float f5 = fG2 * 0.5522848f;
        float f6 = fH2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fG, f2);
        float f7 = fG + f5;
        float f8 = fH - f6;
        path.cubicTo(f7, f2, f3, f8, f3, fH);
        float f9 = fH + f6;
        path.cubicTo(f3, f9, f7, f4, fG, f4);
        float f10 = fG - f5;
        path.cubicTo(f10, f4, f, f9, f, fH);
        path.cubicTo(f, f8, f10, f2, fG, f2);
        path.close();
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    public Path L(fp9 fp9Var) {
        float fG;
        float fH;
        float fMin;
        uo9 uo9Var;
        float fG2;
        uo9 uo9Var2;
        float fH2;
        float fG3;
        float fH3;
        float f;
        float f2;
        Path path;
        uo9 uo9Var3 = fp9Var.s;
        if (uo9Var3 == null && fp9Var.t == null) {
            fG = 0.0f;
        } else {
            uo9 uo9Var4 = fp9Var.t;
            if (uo9Var3 != null) {
                if (uo9Var4 == null) {
                    fG = uo9Var3.g(this);
                } else {
                    fG = uo9Var3.g(this);
                    fH = fp9Var.t.h(this);
                }
                fMin = Math.min(fG, fp9Var.q.g(this) / 2.0f);
                float fMin2 = Math.min(fH, fp9Var.r.h(this) / 2.0f);
                uo9Var = fp9Var.o;
                if (uo9Var != null) {
                    fG2 = uo9Var.g(this);
                } else {
                    fG2 = 0.0f;
                }
                uo9Var2 = fp9Var.p;
                if (uo9Var2 != null) {
                    fH2 = uo9Var2.h(this);
                } else {
                    fH2 = 0.0f;
                }
                fG3 = fp9Var.q.g(this);
                fH3 = fp9Var.r.h(this);
                if (fp9Var.h == null) {
                    fp9Var.h = new cr7(fG2, fH2, fG3, fH3);
                }
                f = fG3 + fG2;
                f2 = fH2 + fH3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fG2, fH2);
                    path.lineTo(f, fH2);
                    path.lineTo(f, f2);
                    path.lineTo(fG2, f2);
                    path.lineTo(fG2, fH2);
                } else {
                    float f3 = fMin * 0.5522848f;
                    float f4 = 0.5522848f * fMin2;
                    float f5 = fH2 + fMin2;
                    path.moveTo(fG2, f5);
                    float f6 = f5 - f4;
                    float f7 = fG2 + fMin;
                    float f8 = f7 - f3;
                    path.cubicTo(fG2, f6, f8, fH2, f7, fH2);
                    float f9 = f - fMin;
                    path.lineTo(f9, fH2);
                    float f10 = f9 + f3;
                    path.cubicTo(f10, fH2, f, f6, f, f5);
                    float f11 = f2 - fMin2;
                    path.lineTo(f, f11);
                    float f12 = f11 + f4;
                    path.cubicTo(f, f12, f10, f2, f9, f2);
                    path.lineTo(f7, f2);
                    float f13 = fG2;
                    path.cubicTo(f8, f2, f13, f12, fG2, f11);
                    path.lineTo(f13, f5);
                }
                path.close();
                return path;
            }
            fG = uo9Var4.h(this);
        }
        fH = fG;
        fMin = Math.min(fG, fp9Var.q.g(this) / 2.0f);
        float fMin3 = Math.min(fH, fp9Var.r.h(this) / 2.0f);
        uo9Var = fp9Var.o;
        if (uo9Var != null) {
            fG2 = uo9Var.g(this);
        } else {
            fG2 = 0.0f;
        }
        uo9Var2 = fp9Var.p;
        if (uo9Var2 != null) {
            fH2 = uo9Var2.h(this);
        } else {
            fH2 = 0.0f;
        }
        fG3 = fp9Var.q.g(this);
        fH3 = fp9Var.r.h(this);
        if (fp9Var.h == null) {
            fp9Var.h = new cr7(fG2, fH2, fG3, fH3);
        }
        f = fG3 + fG2;
        f2 = fH2 + fH3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fG2, fH2);
            path.lineTo(f, fH2);
            path.lineTo(f, f2);
            path.lineTo(fG2, f2);
            path.lineTo(fG2, fH2);
        } else {
            path.moveTo(fG2, fH2);
            path.lineTo(f, fH2);
            path.lineTo(f, f2);
            path.lineTo(fG2, f2);
            path.lineTo(fG2, fH2);
        }
        path.close();
        return path;
    }

    public cr7 M(uo9 uo9Var, uo9 uo9Var2, uo9 uo9Var3, uo9 uo9Var4) {
        float fG = uo9Var != null ? uo9Var.g(this) : 0.0f;
        float fH = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
        oq9 oq9Var = (oq9) this.c;
        cr7 cr7Var = oq9Var.g;
        if (cr7Var == null) {
            cr7Var = oq9Var.f;
        }
        return new cr7(fG, fH, uo9Var3 != null ? uo9Var3.g(this) : cr7Var.d, uo9Var4 != null ? uo9Var4.h(this) : cr7Var.e);
    }

    public Path N(np9 np9Var, boolean z) {
        Path path;
        Path pathN;
        Path pathD;
        ((Stack) this.d).push((oq9) this.c);
        oq9 oq9Var = new oq9((oq9) this.c);
        this.c = oq9Var;
        m0(oq9Var, np9Var);
        if (!o() || !o0()) {
            this.c = (oq9) ((Stack) this.d).pop();
            return null;
        }
        if (np9Var instanceof fq9) {
            if (!z) {
                t("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            fq9 fq9Var = (fq9) np9Var;
            op9 op9VarD = np9Var.a.d(fq9Var.o);
            if (op9VarD == null) {
                t("Use reference '%s' not found", fq9Var.o);
                this.c = (oq9) ((Stack) this.d).pop();
                return null;
            }
            if (!(op9VarD instanceof np9)) {
                this.c = (oq9) ((Stack) this.d).pop();
                return null;
            }
            pathN = N((np9) op9VarD, false);
            if (pathN != null) {
                if (fq9Var.h == null) {
                    fq9Var.h = e(pathN);
                }
                Matrix matrix = fq9Var.n;
                if (matrix != null) {
                    pathN.transform(matrix);
                }
                if (((oq9) this.c).a.L1 != null && (pathD = d(np9Var, np9Var.h)) != null) {
                    pathN.op(pathD, Path.Op.INTERSECT);
                }
                this.c = (oq9) ((Stack) this.d).pop();
                return pathN;
            }
            return null;
        }
        if (np9Var instanceof qo9) {
            qo9 qo9Var = (qo9) np9Var;
            if (np9Var instanceof ap9) {
                kq9 kq9Var = new kq9(((ap9) np9Var).o);
                cr7 cr7Var = np9Var.h;
                Path path2 = kq9Var.a;
                if (cr7Var == null) {
                    np9Var.h = e(path2);
                }
                path = path2;
            } else if (np9Var instanceof fp9) {
                path = L((fp9) np9Var);
            } else if (np9Var instanceof jo9) {
                path = I((jo9) np9Var);
            } else if (np9Var instanceof oo9) {
                path = J((oo9) np9Var);
            } else {
                path = np9Var instanceof dp9 ? K((dp9) np9Var) : null;
            }
            if (path != null) {
                if (qo9Var.h == null) {
                    qo9Var.h = e(path);
                }
                Matrix matrix2 = qo9Var.n;
                if (matrix2 != null) {
                    path.transform(matrix2);
                }
                int i = ((oq9) this.c).a.Y1;
                path.setFillType((i == 0 || i != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
            }
            return null;
        }
        if (!(np9Var instanceof zp9)) {
            t("Invalid %s element found in clipPath definition", np9Var.n());
            return null;
        }
        zp9 zp9Var = (zp9) np9Var;
        ArrayList arrayList = zp9Var.n;
        float fH = 0.0f;
        float fG = (arrayList == null || arrayList.size() == 0) ? 0.0f : ((uo9) zp9Var.n.get(0)).g(this);
        ArrayList arrayList2 = zp9Var.o;
        float fH2 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((uo9) zp9Var.o.get(0)).h(this);
        ArrayList arrayList3 = zp9Var.p;
        float fG2 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((uo9) zp9Var.p.get(0)).g(this);
        ArrayList arrayList4 = zp9Var.q;
        if (arrayList4 != null && arrayList4.size() != 0) {
            fH = ((uo9) zp9Var.q.get(0)).h(this);
        }
        if (((oq9) this.c).a.X1 != 1) {
            float f = f(zp9Var);
            if (((oq9) this.c).a.X1 == 2) {
                f /= 2.0f;
            }
            fG -= f;
        }
        if (zp9Var.h == null) {
            nq9 nq9Var = new nq9(this, fG, fH2);
            r(zp9Var, nq9Var);
            Object obj = nq9Var.j;
            RectF rectF = (RectF) obj;
            zp9Var.h = new cr7(rectF.left, rectF.top, rectF.width(), ((RectF) obj).height());
        }
        path = new Path();
        r(zp9Var, new nq9(this, fG + fG2, fH2 + fH, path));
        Matrix matrix3 = zp9Var.r;
        if (matrix3 != null) {
            path.transform(matrix3);
        }
        int i2 = ((oq9) this.c).a.Y1;
        path.setFillType((i2 == 0 || i2 != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
        pathN = path;
        if (((oq9) this.c).a.L1 != null) {
            pathN.op(pathD, Path.Op.INTERSECT);
        }
        this.c = (oq9) ((Stack) this.d).pop();
        return pathN;
    }

    public void O(zp5 zp5Var) throws Exception {
        nu8 nu8Var;
        nu8 nu8Var2;
        aoe.h();
        if (((nu8) this.a) == null) {
            sme.o("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + zp5Var);
            zp5Var.close();
            return;
        }
        tdb tdbVarD = zp5Var.T().d();
        if (((Integer) tdbVarD.a.get(((nu8) this.a).h)) == null) {
            sme.o("CaptureNode", "Discarding ImageProxy which was acquired for another request, mCurrentRequest id = " + ((nu8) this.a).a + ", ImageProxy tagBundle keys = " + tdbVarD.a.keySet());
            zp5Var.close();
            return;
        }
        aoe.h();
        ri0 ri0Var = (ri0) this.d;
        Objects.requireNonNull(ri0Var);
        ri0Var.a.accept(new si0((nu8) this.a, zp5Var));
        nu8 nu8Var3 = (nu8) this.a;
        dh0 dh0Var = (dh0) this.e;
        boolean z = dh0Var != null && dh0Var.h.size() > 1;
        if (z && (nu8Var2 = (nu8) this.a) != null) {
            nu8Var2.b.b(zp5Var.getFormat());
        }
        if (!z || ((nu8Var = (nu8) this.a) != null && nu8Var.b.a())) {
            this.a = null;
        }
        sme.k("ProcessingRequest", "onImageCaptured: request ID = " + nu8Var3.a);
        if (nu8Var3.k != -1) {
            nu8Var3.a(100);
        }
        pc9 pc9Var = nu8Var3.g;
        aoe.h();
        if (pc9Var.g) {
            return;
        }
        if (!pc9Var.h) {
            aoe.h();
            if (!pc9Var.g && !pc9Var.h) {
                pc9Var.h = true;
            }
        }
        pc9Var.e.a(null);
    }

    public void P(nu8 nu8Var) {
        aoe.h();
        int i = 0;
        u4f.e("only one capture stage is supported.", nu8Var.i.size() == 1);
        u4f.e("Too many acquire images. Close image to be able to process next.", C() > 0);
        this.a = nu8Var;
        gr6 gr6Var = nu8Var.j;
        gr6Var.a(new j85(i, gr6Var, new wy0(this, nu8Var)), h44.a());
    }

    public void Q(cr7 cr7Var) {
        Canvas canvas = (Canvas) this.a;
        if (((oq9) this.c).a.M1 != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            canvas.saveLayer(null, paint2, 31);
            xo9 xo9Var = (xo9) ((hq9) this.b).d(((oq9) this.c).a.M1);
            Y(xo9Var, cr7Var);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint3, 31);
            Y(xo9Var, cr7Var);
            canvas.restore();
            canvas.restore();
        }
        f0();
    }

    public boolean R() {
        op9 op9VarD;
        int i = 0;
        if (((oq9) this.c).a.Z.floatValue() >= 1.0f && ((oq9) this.c).a.M1 == null) {
            return false;
        }
        Canvas canvas = (Canvas) this.a;
        int iFloatValue = (int) (((oq9) this.c).a.Z.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i = 255;
            if (iFloatValue <= 255) {
                i = iFloatValue;
            }
        }
        canvas.saveLayerAlpha(null, i, 31);
        ((Stack) this.d).push((oq9) this.c);
        oq9 oq9Var = new oq9((oq9) this.c);
        this.c = oq9Var;
        String str = oq9Var.a.M1;
        if (str != null && ((op9VarD = ((hq9) this.b).d(str)) == null || !(op9VarD instanceof xo9))) {
            t("Mask reference '%s' not found", ((oq9) this.c).a.M1);
            ((oq9) this.c).a.M1 = null;
        }
        return true;
    }

    public void S(jp9 jp9Var, cr7 cr7Var, cr7 cr7Var2, rr8 rr8Var) {
        if (cr7Var.d == 0.0f || cr7Var.e == 0.0f) {
            return;
        }
        if (rr8Var == null && (rr8Var = jp9Var.n) == null) {
            rr8Var = rr8.d;
        }
        m0((oq9) this.c, jp9Var);
        if (o()) {
            oq9 oq9Var = (oq9) this.c;
            oq9Var.f = cr7Var;
            if (!oq9Var.a.C1.booleanValue()) {
                cr7 cr7Var3 = ((oq9) this.c).f;
                b0(cr7Var3.b, cr7Var3.c, cr7Var3.d, cr7Var3.e);
            }
            h(jp9Var, ((oq9) this.c).f);
            Canvas canvas = (Canvas) this.a;
            oq9 oq9Var2 = (oq9) this.c;
            if (cr7Var2 != null) {
                canvas.concat(g(oq9Var2.f, cr7Var2, rr8Var));
                ((oq9) this.c).g = jp9Var.o;
            } else {
                cr7 cr7Var4 = oq9Var2.f;
                canvas.translate(cr7Var4.b, cr7Var4.c);
            }
            boolean zR = R();
            n0();
            U(jp9Var, true);
            if (zR) {
                Q(jp9Var.h);
            }
            k0(jp9Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void T(qp9 qp9Var) {
        uo9 uo9Var;
        String str;
        int iIndexOf;
        Set setA;
        uo9 uo9Var2;
        Boolean bool;
        if (qp9Var instanceof yo9) {
            return;
        }
        g0();
        if ((qp9Var instanceof op9) && (bool = ((op9) qp9Var).d) != null) {
            ((oq9) this.c).h = bool.booleanValue();
        }
        if (qp9Var instanceof jp9) {
            jp9 jp9Var = (jp9) qp9Var;
            S(jp9Var, M(jp9Var.p, jp9Var.q, jp9Var.r, jp9Var.s), jp9Var.o, jp9Var.n);
        } else {
            Bitmap bitmapDecodeByteArray = null;
            float fH = 0.0f;
            if (qp9Var instanceof fq9) {
                fq9 fq9Var = (fq9) qp9Var;
                Canvas canvas = (Canvas) this.a;
                uo9 uo9Var3 = fq9Var.r;
                if ((uo9Var3 == null || !uo9Var3.j()) && ((uo9Var2 = fq9Var.s) == null || !uo9Var2.j())) {
                    m0((oq9) this.c, fq9Var);
                    if (o()) {
                        qp9 qp9VarD = fq9Var.a.d(fq9Var.o);
                        if (qp9VarD == null) {
                            t("Use reference '%s' not found", fq9Var.o);
                        } else {
                            Matrix matrix = fq9Var.n;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            uo9 uo9Var4 = fq9Var.p;
                            float fG = uo9Var4 != null ? uo9Var4.g(this) : 0.0f;
                            uo9 uo9Var5 = fq9Var.q;
                            canvas.translate(fG, uo9Var5 != null ? uo9Var5.h(this) : 0.0f);
                            h(fq9Var, fq9Var.h);
                            boolean zR = R();
                            ((Stack) this.e).push(fq9Var);
                            ((Stack) this.f).push(((Canvas) this.a).getMatrix());
                            if (qp9VarD instanceof jp9) {
                                jp9 jp9Var2 = (jp9) qp9VarD;
                                cr7 cr7VarM = M(null, null, fq9Var.r, fq9Var.s);
                                g0();
                                S(jp9Var2, cr7VarM, jp9Var2.o, jp9Var2.n);
                                f0();
                            } else if (qp9VarD instanceof wp9) {
                                uo9 uo9Var6 = fq9Var.r;
                                if (uo9Var6 == null) {
                                    uo9Var6 = new uo9(9, 100.0f);
                                }
                                uo9 uo9Var7 = fq9Var.s;
                                if (uo9Var7 == null) {
                                    uo9Var7 = new uo9(9, 100.0f);
                                }
                                cr7 cr7VarM2 = M(null, null, uo9Var6, uo9Var7);
                                g0();
                                wp9 wp9Var = (wp9) qp9VarD;
                                if (cr7VarM2.d != 0.0f && cr7VarM2.e != 0.0f) {
                                    rr8 rr8Var = wp9Var.n;
                                    if (rr8Var == null) {
                                        rr8Var = rr8.d;
                                    }
                                    m0((oq9) this.c, wp9Var);
                                    oq9 oq9Var = (oq9) this.c;
                                    oq9Var.f = cr7VarM2;
                                    if (!oq9Var.a.C1.booleanValue()) {
                                        cr7 cr7Var = ((oq9) this.c).f;
                                        b0(cr7Var.b, cr7Var.c, cr7Var.d, cr7Var.e);
                                    }
                                    cr7 cr7Var2 = wp9Var.o;
                                    oq9 oq9Var2 = (oq9) this.c;
                                    if (cr7Var2 != null) {
                                        canvas.concat(g(oq9Var2.f, cr7Var2, rr8Var));
                                        ((oq9) this.c).g = wp9Var.o;
                                    } else {
                                        cr7 cr7Var3 = oq9Var2.f;
                                        canvas.translate(cr7Var3.b, cr7Var3.c);
                                    }
                                    boolean zR2 = R();
                                    U(wp9Var, true);
                                    if (zR2) {
                                        Q(wp9Var.h);
                                    }
                                    k0(wp9Var);
                                }
                                f0();
                            } else {
                                T(qp9VarD);
                            }
                            ((Stack) this.e).pop();
                            ((Stack) this.f).pop();
                            if (zR) {
                                Q(fq9Var.h);
                            }
                            k0(fq9Var);
                        }
                    }
                }
            } else {
                int i = 0;
                if (qp9Var instanceof vp9) {
                    vp9 vp9Var = (vp9) qp9Var;
                    m0((oq9) this.c, vp9Var);
                    if (o()) {
                        Matrix matrix2 = vp9Var.n;
                        if (matrix2 != null) {
                            ((Canvas) this.a).concat(matrix2);
                        }
                        h(vp9Var, vp9Var.h);
                        boolean zR3 = R();
                        String language = Locale.getDefault().getLanguage();
                        ArrayList arrayList = vp9Var.i;
                        int size = arrayList.size();
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            qp9 qp9Var2 = (qp9) obj;
                            if (qp9Var2 instanceof kp9) {
                                kp9 kp9Var = (kp9) qp9Var2;
                                if (kp9Var.b() == null && ((setA = kp9Var.a()) == null || (!setA.isEmpty() && setA.contains(language)))) {
                                    Set setF = kp9Var.f();
                                    if (setF != null) {
                                        if (g == null) {
                                            synchronized (qq9.class) {
                                                HashSet hashSet = new HashSet();
                                                g = hashSet;
                                                hashSet.add("Structure");
                                                g.add("BasicStructure");
                                                g.add("ConditionalProcessing");
                                                g.add("Image");
                                                g.add("Style");
                                                g.add("ViewportAttribute");
                                                g.add("Shape");
                                                g.add("BasicText");
                                                g.add("PaintAttribute");
                                                g.add("BasicPaintAttribute");
                                                g.add("OpacityAttribute");
                                                g.add("BasicGraphicsAttribute");
                                                g.add("Marker");
                                                g.add("Gradient");
                                                g.add("Pattern");
                                                g.add("Clip");
                                                g.add("BasicClip");
                                                g.add("Mask");
                                                g.add("View");
                                            }
                                        }
                                        if (setF.isEmpty() || !g.containsAll(setF)) {
                                        }
                                    }
                                    Set setL = kp9Var.l();
                                    if (setL == null) {
                                        Set setM = kp9Var.m();
                                        if (setM == null) {
                                            T(qp9Var2);
                                            break;
                                        }
                                        setM.isEmpty();
                                    } else {
                                        setL.isEmpty();
                                    }
                                }
                            }
                        }
                        if (zR3) {
                            Q(vp9Var.h);
                        }
                        k0(vp9Var);
                    }
                } else if (qp9Var instanceof ro9) {
                    ro9 ro9Var = (ro9) qp9Var;
                    m0((oq9) this.c, ro9Var);
                    if (o()) {
                        Matrix matrix3 = ro9Var.n;
                        if (matrix3 != null) {
                            ((Canvas) this.a).concat(matrix3);
                        }
                        h(ro9Var, ro9Var.h);
                        boolean zR4 = R();
                        U(ro9Var, true);
                        if (zR4) {
                            Q(ro9Var.h);
                        }
                        k0(ro9Var);
                    }
                } else if (qp9Var instanceof to9) {
                    to9 to9Var = (to9) qp9Var;
                    Canvas canvas2 = (Canvas) this.a;
                    uo9 uo9Var8 = to9Var.r;
                    if (uo9Var8 != null && !uo9Var8.j() && (uo9Var = to9Var.s) != null && !uo9Var.j() && (str = to9Var.o) != null) {
                        rr8 rr8Var2 = to9Var.n;
                        if (rr8Var2 == null) {
                            rr8Var2 = rr8.d;
                        }
                        if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                            try {
                                byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                                bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                            } catch (Exception e) {
                                Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e);
                            }
                        }
                        if (bitmapDecodeByteArray != null) {
                            cr7 cr7Var4 = new cr7(0.0f, 0.0f, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
                            m0((oq9) this.c, to9Var);
                            if (o() && o0()) {
                                Matrix matrix4 = to9Var.t;
                                if (matrix4 != null) {
                                    canvas2.concat(matrix4);
                                }
                                uo9 uo9Var9 = to9Var.p;
                                float fG2 = uo9Var9 != null ? uo9Var9.g(this) : 0.0f;
                                uo9 uo9Var10 = to9Var.q;
                                float fH2 = uo9Var10 != null ? uo9Var10.h(this) : 0.0f;
                                float fG3 = to9Var.r.g(this);
                                float fG4 = to9Var.s.g(this);
                                oq9 oq9Var3 = (oq9) this.c;
                                oq9Var3.f = new cr7(fG2, fH2, fG3, fG4);
                                if (!oq9Var3.a.C1.booleanValue()) {
                                    cr7 cr7Var5 = ((oq9) this.c).f;
                                    b0(cr7Var5.b, cr7Var5.c, cr7Var5.d, cr7Var5.e);
                                }
                                to9Var.h = ((oq9) this.c).f;
                                k0(to9Var);
                                h(to9Var, to9Var.h);
                                boolean zR5 = R();
                                n0();
                                canvas2.save();
                                canvas2.concat(g(((oq9) this.c).f, cr7Var4, rr8Var2));
                                canvas2.drawBitmap(bitmapDecodeByteArray, 0.0f, 0.0f, new Paint(((oq9) this.c).a.a2 != 3 ? 2 : 0));
                                canvas2.restore();
                                if (zR5) {
                                    Q(to9Var.h);
                                }
                            }
                        }
                    }
                } else if (qp9Var instanceof ap9) {
                    ap9 ap9Var = (ap9) qp9Var;
                    if (ap9Var.o != null) {
                        m0((oq9) this.c, ap9Var);
                        if (o() && o0()) {
                            oq9 oq9Var4 = (oq9) this.c;
                            if (oq9Var4.c || oq9Var4.b) {
                                Matrix matrix5 = ap9Var.n;
                                if (matrix5 != null) {
                                    ((Canvas) this.a).concat(matrix5);
                                }
                                Path path = new kq9(ap9Var.o).a;
                                if (ap9Var.h == null) {
                                    ap9Var.h = e(path);
                                }
                                k0(ap9Var);
                                i(ap9Var);
                                h(ap9Var, ap9Var.h);
                                boolean zR6 = R();
                                oq9 oq9Var5 = (oq9) this.c;
                                if (oq9Var5.b) {
                                    int i2 = oq9Var5.a.R1;
                                    path.setFillType((i2 == 0 || i2 != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    p(ap9Var, path);
                                }
                                if (((oq9) this.c).c) {
                                    q(path);
                                }
                                X(ap9Var);
                                if (zR6) {
                                    Q(ap9Var.h);
                                }
                            }
                        }
                    }
                } else if (qp9Var instanceof fp9) {
                    fp9 fp9Var = (fp9) qp9Var;
                    uo9 uo9Var11 = fp9Var.q;
                    if (uo9Var11 != null && fp9Var.r != null && !uo9Var11.j() && !fp9Var.r.j()) {
                        m0((oq9) this.c, fp9Var);
                        if (o() && o0()) {
                            Matrix matrix6 = fp9Var.n;
                            if (matrix6 != null) {
                                ((Canvas) this.a).concat(matrix6);
                            }
                            Path pathL = L(fp9Var);
                            k0(fp9Var);
                            i(fp9Var);
                            h(fp9Var, fp9Var.h);
                            boolean zR7 = R();
                            if (((oq9) this.c).b) {
                                p(fp9Var, pathL);
                            }
                            if (((oq9) this.c).c) {
                                q(pathL);
                            }
                            if (zR7) {
                                Q(fp9Var.h);
                            }
                        }
                    }
                } else if (qp9Var instanceof jo9) {
                    jo9 jo9Var = (jo9) qp9Var;
                    uo9 uo9Var12 = jo9Var.q;
                    if (uo9Var12 != null && !uo9Var12.j()) {
                        m0((oq9) this.c, jo9Var);
                        if (o() && o0()) {
                            Matrix matrix7 = jo9Var.n;
                            if (matrix7 != null) {
                                ((Canvas) this.a).concat(matrix7);
                            }
                            Path pathI = I(jo9Var);
                            k0(jo9Var);
                            i(jo9Var);
                            h(jo9Var, jo9Var.h);
                            boolean zR8 = R();
                            if (((oq9) this.c).b) {
                                p(jo9Var, pathI);
                            }
                            if (((oq9) this.c).c) {
                                q(pathI);
                            }
                            if (zR8) {
                                Q(jo9Var.h);
                            }
                        }
                    }
                } else if (qp9Var instanceof oo9) {
                    oo9 oo9Var = (oo9) qp9Var;
                    uo9 uo9Var13 = oo9Var.q;
                    if (uo9Var13 != null && oo9Var.r != null && !uo9Var13.j() && !oo9Var.r.j()) {
                        m0((oq9) this.c, oo9Var);
                        if (o() && o0()) {
                            Matrix matrix8 = oo9Var.n;
                            if (matrix8 != null) {
                                ((Canvas) this.a).concat(matrix8);
                            }
                            Path pathJ = J(oo9Var);
                            k0(oo9Var);
                            i(oo9Var);
                            h(oo9Var, oo9Var.h);
                            boolean zR9 = R();
                            if (((oq9) this.c).b) {
                                p(oo9Var, pathJ);
                            }
                            if (((oq9) this.c).c) {
                                q(pathJ);
                            }
                            if (zR9) {
                                Q(oo9Var.h);
                            }
                        }
                    }
                } else if (qp9Var instanceof vo9) {
                    vo9 vo9Var = (vo9) qp9Var;
                    m0((oq9) this.c, vo9Var);
                    if (o() && o0() && ((oq9) this.c).c) {
                        Matrix matrix9 = vo9Var.n;
                        if (matrix9 != null) {
                            ((Canvas) this.a).concat(matrix9);
                        }
                        uo9 uo9Var14 = vo9Var.o;
                        float fG5 = uo9Var14 == null ? 0.0f : uo9Var14.g(this);
                        uo9 uo9Var15 = vo9Var.p;
                        float fH3 = uo9Var15 == null ? 0.0f : uo9Var15.h(this);
                        uo9 uo9Var16 = vo9Var.q;
                        float fG6 = uo9Var16 == null ? 0.0f : uo9Var16.g(this);
                        uo9 uo9Var17 = vo9Var.r;
                        fH = uo9Var17 != null ? uo9Var17.h(this) : 0.0f;
                        if (vo9Var.h == null) {
                            vo9Var.h = new cr7(Math.min(fG5, fG6), Math.min(fH3, fH), Math.abs(fG6 - fG5), Math.abs(fH - fH3));
                        }
                        Path path2 = new Path();
                        path2.moveTo(fG5, fH3);
                        path2.lineTo(fG6, fH);
                        k0(vo9Var);
                        i(vo9Var);
                        h(vo9Var, vo9Var.h);
                        boolean zR10 = R();
                        q(path2);
                        X(vo9Var);
                        if (zR10) {
                            Q(vo9Var.h);
                        }
                    }
                } else if (qp9Var instanceof ep9) {
                    ep9 ep9Var = (ep9) qp9Var;
                    m0((oq9) this.c, ep9Var);
                    if (o() && o0()) {
                        oq9 oq9Var6 = (oq9) this.c;
                        if (oq9Var6.c || oq9Var6.b) {
                            Matrix matrix10 = ep9Var.n;
                            if (matrix10 != null) {
                                ((Canvas) this.a).concat(matrix10);
                            }
                            if (ep9Var.o.length >= 2) {
                                Path pathK = K(ep9Var);
                                k0(ep9Var);
                                i(ep9Var);
                                h(ep9Var, ep9Var.h);
                                boolean zR11 = R();
                                if (((oq9) this.c).b) {
                                    p(ep9Var, pathK);
                                }
                                if (((oq9) this.c).c) {
                                    q(pathK);
                                }
                                X(ep9Var);
                                if (zR11) {
                                    Q(ep9Var.h);
                                }
                            }
                        }
                    }
                } else if (qp9Var instanceof dp9) {
                    dp9 dp9Var = (dp9) qp9Var;
                    m0((oq9) this.c, dp9Var);
                    if (o() && o0()) {
                        oq9 oq9Var7 = (oq9) this.c;
                        if (oq9Var7.c || oq9Var7.b) {
                            Matrix matrix11 = dp9Var.n;
                            if (matrix11 != null) {
                                ((Canvas) this.a).concat(matrix11);
                            }
                            if (dp9Var.o.length >= 2) {
                                Path pathK2 = K(dp9Var);
                                k0(dp9Var);
                                int i3 = ((oq9) this.c).a.R1;
                                pathK2.setFillType((i3 == 0 || i3 != 2) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                i(dp9Var);
                                h(dp9Var, dp9Var.h);
                                boolean zR12 = R();
                                if (((oq9) this.c).b) {
                                    p(dp9Var, pathK2);
                                }
                                if (((oq9) this.c).c) {
                                    q(pathK2);
                                }
                                X(dp9Var);
                                if (zR12) {
                                    Q(dp9Var.h);
                                }
                            }
                        }
                    }
                } else if (qp9Var instanceof zp9) {
                    zp9 zp9Var = (zp9) qp9Var;
                    m0((oq9) this.c, zp9Var);
                    if (o()) {
                        Matrix matrix12 = zp9Var.r;
                        if (matrix12 != null) {
                            ((Canvas) this.a).concat(matrix12);
                        }
                        ArrayList arrayList2 = zp9Var.n;
                        float fG7 = (arrayList2 == null || arrayList2.size() == 0) ? 0.0f : ((uo9) zp9Var.n.get(0)).g(this);
                        ArrayList arrayList3 = zp9Var.o;
                        float fH4 = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((uo9) zp9Var.o.get(0)).h(this);
                        ArrayList arrayList4 = zp9Var.p;
                        float fG8 = (arrayList4 == null || arrayList4.size() == 0) ? 0.0f : ((uo9) zp9Var.p.get(0)).g(this);
                        ArrayList arrayList5 = zp9Var.q;
                        if (arrayList5 != null && arrayList5.size() != 0) {
                            fH = ((uo9) zp9Var.q.get(0)).h(this);
                        }
                        int iB = B();
                        if (iB != 1) {
                            float f = f(zp9Var);
                            if (iB == 2) {
                                f /= 2.0f;
                            }
                            fG7 -= f;
                        }
                        if (zp9Var.h == null) {
                            nq9 nq9Var = new nq9(this, fG7, fH4);
                            r(zp9Var, nq9Var);
                            RectF rectF = (RectF) nq9Var.j;
                            zp9Var.h = new cr7(rectF.left, rectF.top, rectF.width(), ((RectF) nq9Var.j).height());
                        }
                        k0(zp9Var);
                        i(zp9Var);
                        h(zp9Var, zp9Var.h);
                        boolean zR13 = R();
                        r(zp9Var, new mq9(this, fG7 + fG8, fH4 + fH));
                        if (zR13) {
                            Q(zp9Var.h);
                        }
                    }
                }
            }
        }
        f0();
    }

    public void U(mp9 mp9Var, boolean z) {
        if (z) {
            ((Stack) this.e).push(mp9Var);
            ((Stack) this.f).push(((Canvas) this.a).getMatrix());
        }
        Iterator it = mp9Var.getChildren().iterator();
        while (it.hasNext()) {
            T((qp9) it.next());
        }
        if (z) {
            ((Stack) this.e).pop();
            ((Stack) this.f).pop();
        }
    }

    public void V(hq9 hq9Var, zk7 zk7Var) {
        ArrayList arrayList;
        this.b = hq9Var;
        jp9 jp9Var = hq9Var.a;
        a51 a51Var = hq9Var.b;
        if (jp9Var == null) {
            Log.w("SVGAndroidRenderer", "Nothing to render. Document is empty.");
            return;
        }
        cr7 cr7Var = jp9Var.o;
        rr8 rr8Var = jp9Var.n;
        a51 a51Var2 = (a51) zk7Var.b;
        if (a51Var2 != null) {
            ArrayList arrayList2 = a51Var2.b;
            if ((arrayList2 != null ? arrayList2.size() : 0) > 0) {
                a51Var.g((a51) zk7Var.b);
            }
        }
        this.c = new oq9();
        this.d = new Stack();
        l0((oq9) this.c, ip9.b());
        oq9 oq9Var = (oq9) this.c;
        oq9Var.f = null;
        oq9Var.h = false;
        ((Stack) this.d).push(new oq9(oq9Var));
        this.f = new Stack();
        this.e = new Stack();
        Boolean bool = jp9Var.d;
        if (bool != null) {
            ((oq9) this.c).h = bool.booleanValue();
        }
        g0();
        cr7 cr7Var2 = new cr7((cr7) zk7Var.c);
        uo9 uo9Var = jp9Var.r;
        if (uo9Var != null) {
            cr7Var2.d = uo9Var.e(this, cr7Var2.d);
        }
        uo9 uo9Var2 = jp9Var.s;
        if (uo9Var2 != null) {
            cr7Var2.e = uo9Var2.e(this, cr7Var2.e);
        }
        S(jp9Var, cr7Var2, cr7Var, rr8Var);
        f0();
        a51 a51Var3 = (a51) zk7Var.b;
        if (a51Var3 != null) {
            ArrayList arrayList3 = a51Var3.b;
            if ((arrayList3 != null ? arrayList3.size() : 0) <= 0 || (arrayList = a51Var.b) == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((z41) it.next()).c == 2) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:70:0x010d  */
    public void W(wo9 wo9Var, jq9 jq9Var) {
        float fFloatValue;
        float f;
        float f2;
        float f3;
        Canvas canvas = (Canvas) this.a;
        g0();
        Float f4 = wo9Var.u;
        float f5 = 0.0f;
        if (f4 == null) {
            fFloatValue = 0.0f;
        } else if (Float.isNaN(f4.floatValue())) {
            float f6 = jq9Var.c;
            if (f6 == 0.0f && jq9Var.d == 0.0f) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = (float) Math.toDegrees(Math.atan2(jq9Var.d, f6));
            }
        } else {
            fFloatValue = wo9Var.u.floatValue();
        }
        float fB = wo9Var.p ? 1.0f : ((oq9) this.c).a.f.b();
        this.c = z(wo9Var);
        Matrix matrix = new Matrix();
        matrix.preTranslate(jq9Var.a, jq9Var.b);
        matrix.preRotate(fFloatValue);
        matrix.preScale(fB, fB);
        uo9 uo9Var = wo9Var.q;
        float fG = uo9Var != null ? uo9Var.g(this) : 0.0f;
        uo9 uo9Var2 = wo9Var.r;
        float fH = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
        uo9 uo9Var3 = wo9Var.s;
        float fG2 = uo9Var3 != null ? uo9Var3.g(this) : 3.0f;
        uo9 uo9Var4 = wo9Var.t;
        float fH2 = uo9Var4 != null ? uo9Var4.h(this) : 3.0f;
        cr7 cr7Var = wo9Var.o;
        if (cr7Var != null) {
            float fMax = fG2 / cr7Var.d;
            float f7 = fH2 / cr7Var.e;
            rr8 rr8Var = wo9Var.n;
            if (rr8Var == null) {
                rr8Var = rr8.d;
            }
            boolean zEquals = rr8Var.equals(rr8.c);
            qr8 qr8Var = rr8Var.a;
            if (!zEquals) {
                fMax = rr8Var.b == 2 ? Math.max(fMax, f7) : Math.min(fMax, f7);
                f7 = fMax;
            }
            matrix.preTranslate((-fG) * fMax, (-fH) * f7);
            canvas.concat(matrix);
            cr7 cr7Var2 = wo9Var.o;
            float f8 = cr7Var2.d * fMax;
            float f9 = cr7Var2.e * f7;
            int iOrdinal = qr8Var.ordinal();
            if (iOrdinal == 2) {
                f = (fG2 - f8) / 2.0f;
                f2 = 0.0f - f;
            } else {
                if (iOrdinal != 3) {
                    if (iOrdinal != 5) {
                        if (iOrdinal != 6) {
                            if (iOrdinal != 8) {
                                if (iOrdinal != 9) {
                                    f2 = 0.0f;
                                }
                            }
                        }
                    }
                    f = (fG2 - f8) / 2.0f;
                    f2 = 0.0f - f;
                }
                f = fG2 - f8;
                f2 = 0.0f - f;
            }
            switch (qr8Var.ordinal()) {
                case 4:
                case 5:
                case 6:
                    f3 = (fH2 - f9) / 2.0f;
                    f5 = 0.0f - f3;
                    if (!((oq9) this.c).a.C1.booleanValue()) {
                        b0(f2, f5, fG2, fH2);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f7);
                    canvas.concat(matrix);
                    break;
                case 7:
                case 8:
                case 9:
                    f3 = fH2 - f9;
                    f5 = 0.0f - f3;
                    if (!((oq9) this.c).a.C1.booleanValue()) {
                        b0(f2, f5, fG2, fH2);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f7);
                    canvas.concat(matrix);
                    break;
                default:
                    if (!((oq9) this.c).a.C1.booleanValue()) {
                        b0(f2, f5, fG2, fH2);
                    }
                    matrix.reset();
                    matrix.preScale(fMax, f7);
                    canvas.concat(matrix);
                    break;
            }
        } else {
            matrix.preTranslate(-fG, -fH);
            canvas.concat(matrix);
            if (!((oq9) this.c).a.C1.booleanValue()) {
                b0(0.0f, 0.0f, fG2, fH2);
            }
        }
        boolean zR = R();
        U(wo9Var, false);
        if (zR) {
            Q(wo9Var.h);
        }
        f0();
    }

    public void X(qo9 qo9Var) {
        wo9 wo9Var;
        wo9 wo9Var2;
        wo9 wo9Var3;
        int i;
        float f;
        float f2;
        float f3;
        ArrayList arrayList;
        int size;
        ip9 ip9Var = ((oq9) this.c).a;
        String str = ip9Var.E1;
        if (str == null && ip9Var.F1 == null && ip9Var.G1 == null) {
            return;
        }
        if (str == null) {
            wo9Var = null;
        } else {
            op9 op9VarD = qo9Var.a.d(str);
            if (op9VarD != null) {
                wo9Var = (wo9) op9VarD;
            } else {
                t("Marker reference '%s' not found", ((oq9) this.c).a.E1);
                wo9Var = null;
            }
        }
        String str2 = ((oq9) this.c).a.F1;
        if (str2 == null) {
            wo9Var2 = null;
        } else {
            op9 op9VarD2 = qo9Var.a.d(str2);
            if (op9VarD2 != null) {
                wo9Var2 = (wo9) op9VarD2;
            } else {
                t("Marker reference '%s' not found", ((oq9) this.c).a.F1);
                wo9Var2 = null;
            }
        }
        String str3 = ((oq9) this.c).a.G1;
        if (str3 == null) {
            wo9Var3 = null;
        } else {
            op9 op9VarD3 = qo9Var.a.d(str3);
            if (op9VarD3 != null) {
                wo9Var3 = (wo9) op9VarD3;
            } else {
                t("Marker reference '%s' not found", ((oq9) this.c).a.G1);
                wo9Var3 = null;
            }
        }
        float f4 = 0.0f;
        if (qo9Var instanceof ap9) {
            arrayList = new iq9(this, ((ap9) qo9Var).o).a;
            f2 = 0.0f;
            i = 1;
        } else if (qo9Var instanceof vo9) {
            vo9 vo9Var = (vo9) qo9Var;
            uo9 uo9Var = vo9Var.o;
            float fG = uo9Var != null ? uo9Var.g(this) : 0.0f;
            uo9 uo9Var2 = vo9Var.p;
            float fH = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
            uo9 uo9Var3 = vo9Var.q;
            float fG2 = uo9Var3 != null ? uo9Var3.g(this) : 0.0f;
            uo9 uo9Var4 = vo9Var.r;
            float fH2 = uo9Var4 != null ? uo9Var4.h(this) : 0.0f;
            ArrayList arrayList2 = new ArrayList(2);
            float f5 = fG2 - fG;
            i = 1;
            float f6 = fH2 - fH;
            arrayList2.add(new jq9(fG, fH, f5, f6));
            arrayList2.add(new jq9(fG2, fH2, f5, f6));
            f2 = 0.0f;
            arrayList = arrayList2;
        } else {
            i = 1;
            dp9 dp9Var = (dp9) qo9Var;
            int length = dp9Var.o.length;
            if (length < 2) {
                arrayList = null;
                f2 = 0.0f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                float[] fArr = dp9Var.o;
                jq9 jq9Var = new jq9(fArr[0], fArr[1], 0.0f, 0.0f);
                int i2 = 2;
                float f7 = 0.0f;
                float f8 = 0.0f;
                while (true) {
                    f = jq9Var.b;
                    f2 = f4;
                    f3 = jq9Var.a;
                    if (i2 >= length) {
                        break;
                    }
                    float[] fArr2 = dp9Var.o;
                    float f9 = fArr2[i2];
                    float f10 = fArr2[i2 + 1];
                    jq9Var.a(f9, f10);
                    arrayList3.add(jq9Var);
                    jq9Var = new jq9(f9, f10, f9 - f3, f10 - f);
                    i2 += 2;
                    f8 = f10;
                    f7 = f9;
                    f4 = f2;
                }
                if (dp9Var instanceof ep9) {
                    float[] fArr3 = dp9Var.o;
                    float f11 = fArr3[0];
                    if (f7 != f11) {
                        float f12 = fArr3[1];
                        if (f8 != f12) {
                            jq9Var.a(f11, f12);
                            arrayList3.add(jq9Var);
                            jq9 jq9Var2 = new jq9(f11, f12, f11 - f3, f12 - f);
                            jq9Var2.b((jq9) arrayList3.get(0));
                            arrayList3.add(jq9Var2);
                            arrayList3.set(0, jq9Var2);
                        }
                    }
                } else {
                    arrayList3.add(jq9Var);
                }
                arrayList = arrayList3;
            }
        }
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        ip9 ip9Var2 = ((oq9) this.c).a;
        ip9Var2.G1 = null;
        ip9Var2.F1 = null;
        ip9Var2.E1 = null;
        if (wo9Var != null) {
            W(wo9Var, (jq9) arrayList.get(0));
        }
        if (wo9Var2 != null && arrayList.size() > 2) {
            jq9 jq9Var3 = (jq9) arrayList.get(0);
            jq9 jq9Var4 = (jq9) arrayList.get(i);
            int i3 = 1;
            while (i3 < size - 1) {
                i3++;
                jq9 jq9Var5 = (jq9) arrayList.get(i3);
                if (jq9Var4.e) {
                    float f13 = jq9Var4.c;
                    float f14 = jq9Var4.d;
                    float f15 = jq9Var4.a;
                    float f16 = f15 - jq9Var3.a;
                    float f17 = jq9Var4.b;
                    float f18 = ((f17 - jq9Var3.b) * f14) + (f16 * f13);
                    if (f18 == f2) {
                        f18 = ((jq9Var5.a - f15) * f13) + ((jq9Var5.b - f17) * f14);
                    }
                    if (f18 <= f2 && (f18 != f2 || (f13 <= f2 && f14 < f2))) {
                        jq9Var4.c = -f13;
                        jq9Var4.d = -f14;
                    }
                }
                W(wo9Var2, jq9Var4);
                jq9Var3 = jq9Var4;
                jq9Var4 = jq9Var5;
            }
        }
        if (wo9Var3 != null) {
            W(wo9Var3, (jq9) arrayList.get(size - 1));
        }
    }

    public void Y(xo9 xo9Var, cr7 cr7Var) {
        float fG;
        float fH;
        Canvas canvas = (Canvas) this.a;
        Boolean bool = xo9Var.n;
        if (bool == null || !bool.booleanValue()) {
            uo9 uo9Var = xo9Var.p;
            float fE = uo9Var != null ? uo9Var.e(this, 1.0f) : 1.2f;
            uo9 uo9Var2 = xo9Var.q;
            float fE2 = uo9Var2 != null ? uo9Var2.e(this, 1.0f) : 1.2f;
            fG = fE * cr7Var.d;
            fH = fE2 * cr7Var.e;
        } else {
            uo9 uo9Var3 = xo9Var.p;
            fG = uo9Var3 != null ? uo9Var3.g(this) : cr7Var.d;
            uo9 uo9Var4 = xo9Var.q;
            fH = uo9Var4 != null ? uo9Var4.h(this) : cr7Var.e;
        }
        if (fG == 0.0f || fH == 0.0f) {
            return;
        }
        g0();
        oq9 oq9VarZ = z(xo9Var);
        this.c = oq9VarZ;
        oq9VarZ.a.Z = Float.valueOf(1.0f);
        boolean zR = R();
        canvas.save();
        Boolean bool2 = xo9Var.o;
        if (bool2 != null && !bool2.booleanValue()) {
            canvas.translate(cr7Var.b, cr7Var.c);
            canvas.scale(cr7Var.d, cr7Var.e);
        }
        U(xo9Var, false);
        canvas.restore();
        if (zR) {
            Q(cr7Var);
        }
        f0();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00da  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object Z(String str, Bitmap bitmap, sj8 sj8Var, mc3 mc3Var) throws Throwable {
        tj8 tj8Var;
        rj8 rj8Var;
        sj8 sj8Var2;
        sj8 sj8Var3;
        zr7 zr7Var;
        zr7 zr7Var2;
        rj8 rj8Var2;
        String str2;
        Uri uri;
        sj8 sj8Var4;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar;
        Object value;
        HashMap map = (HashMap) this.b;
        if (mc3Var instanceof tj8) {
            tj8Var = (tj8) mc3Var;
            int i = tj8Var.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                tj8Var.X = i - Integer.MIN_VALUE;
            } else {
                tj8Var = new tj8(this, mc3Var);
            }
        } else {
            tj8Var = new tj8(this, mc3Var);
        }
        Object obj = tj8Var.f;
        int i2 = tj8Var.X;
        int i3 = 2;
        kxb kxbVar = kxb.a;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        af3 af3Var = af3.a;
        try {
            if (i2 == 0) {
                ac5.d(obj);
                Object rj8Var3 = map.get(str);
                if (rj8Var3 == null) {
                    rj8Var3 = new rj8();
                    map.put(str, rj8Var3);
                }
                rj8Var = (rj8) rj8Var3;
                if (rj8Var.a == null && (((sj8Var2 = rj8Var.b) == null || sj8Var2.compareTo(sj8Var) < 0) && ((sj8Var3 = rj8Var.c) == null || sj8Var3.compareTo(sj8Var) < 0))) {
                    rj8Var.c = sj8Var;
                    bs7 bs7Var = (bs7) this.c;
                    tj8Var.a = str;
                    tj8Var.b = bitmap;
                    tj8Var.c = sj8Var;
                    tj8Var.d = rj8Var;
                    tj8Var.e = bs7Var;
                    tj8Var.X = 1;
                    Object objF = bs7Var.f(tj8Var);
                    zr7Var = bs7Var;
                    if (objF != af3Var) {
                    }
                    return af3Var;
                }
                return kxbVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zr7Var2 = tj8Var.e;
                rj8Var2 = tj8Var.d;
                sj8Var = tj8Var.c;
                str2 = tj8Var.a;
                try {
                    ac5.d(obj);
                    zr7Var2 = zr7Var2;
                    uri = (Uri) obj;
                    ((bs7) zr7Var2).h(null);
                    if (rj8Var2.c == sj8Var) {
                        rj8Var2.c = null;
                    }
                    sj8Var4 = rj8Var2.b;
                    if (sj8Var4 == null) {
                        sj8Var4 = sj8Var;
                    }
                    sj8Var4.getClass();
                    sj8Var.getClass();
                    if (sj8Var4.compareTo(sj8Var) >= 0) {
                        sj8Var = sj8Var4;
                    }
                    rj8Var2.b = sj8Var;
                    if (uri != null && rj8Var2.a == null) {
                        rj8Var2.a = uri;
                        if (map.get(str2) == rj8Var2) {
                            v0bVar = (kotlinx.coroutines.flow.MutableStateFlow<Object>) this.d;
                            do {
                                value = v0bVar.getValue();
                            } while (!v0bVar.a(value, new Long(((Number) value).longValue() + 1)));
                            ((mk4) this.f).c(str2);
                            return kxbVar;
                        }
                    }
                    return kxbVar;
                } catch (Throwable th) {
                    th = th;
                    ((bs7) zr7Var2).h(null);
                    throw th;
                }
            }
            zr7 zr7Var3 = tj8Var.e;
            rj8 rj8Var4 = tj8Var.d;
            sj8Var = tj8Var.c;
            Bitmap bitmap2 = tj8Var.b;
            String str3 = tj8Var.a;
            ac5.d(obj);
            rj8Var = rj8Var4;
            bitmap = bitmap2;
            zr7Var = zr7Var3;
            str = str3;
            as3 as3Var = j54.a;
            yb0 yb0Var = new yb0(bitmap, lc3Var, i3);
            tj8Var.a = str;
            tj8Var.b = null;
            tj8Var.c = sj8Var;
            tj8Var.d = rj8Var;
            tj8Var.e = zr7Var;
            tj8Var.X = 2;
            Object objG = qce.g(as3Var, yb0Var, tj8Var);
            if (objG != af3Var) {
                rj8 rj8Var5 = rj8Var;
                obj = objG;
                rj8Var2 = rj8Var5;
                str2 = str;
                zr7Var2 = zr7Var;
                uri = (Uri) obj;
                ((bs7) zr7Var2).h(null);
                if (rj8Var2.c == sj8Var) {
                    rj8Var2.c = null;
                }
                sj8Var4 = rj8Var2.b;
                if (sj8Var4 == null) {
                    sj8Var4 = sj8Var;
                }
                sj8Var4.getClass();
                sj8Var.getClass();
                if (sj8Var4.compareTo(sj8Var) >= 0) {
                    sj8Var = sj8Var4;
                }
                rj8Var2.b = sj8Var;
                if (uri != null) {
                    rj8Var2.a = uri;
                    if (map.get(str2) == rj8Var2) {
                        v0bVar = (kotlinx.coroutines.flow.MutableStateFlow<Object>) this.d;
                        do {
                            value = v0bVar.getValue();
                        } while (!v0bVar.a(value, new Long(((Number) value).longValue() + 1)));
                        ((mk4) this.f).c(str2);
                        return kxbVar;
                    }
                }
                return kxbVar;
            }
            return af3Var;
        } catch (Throwable th2) {
            th = th2;
            zr7Var2 = zr7Var;
            ((bs7) zr7Var2).h(null);
            throw th;
        }
    }

    public void a(fn fnVar, ef7 ef7Var, gnb gnbVar) {
        if (ef7Var == null) {
            return;
        }
        if (gnbVar.b(ef7Var.a) != -1) {
            fnVar.B(ef7Var, gnbVar);
            return;
        }
        gnb gnbVar2 = (gnb) ((k99) this.c).get(ef7Var);
        if (gnbVar2 != null) {
            fnVar.B(ef7Var, gnbVar2);
        }
    }

    public void a0(ij0 ij0Var) {
        int i;
        boolean z;
        aoe.h();
        nu8 nu8Var = (nu8) this.a;
        if (nu8Var == null || (i = nu8Var.a) != ij0Var.a) {
            return;
        }
        ImageCaptureException imageCaptureException = ij0Var.b;
        sme.p("ProcessingRequest", "onCaptureFailure: request ID = " + i, imageCaptureException);
        pc9 pc9Var = nu8Var.g;
        jj0 jj0Var = pc9Var.a;
        aoe.h();
        if (pc9Var.g) {
            return;
        }
        aoe.h();
        int i2 = jj0Var.a;
        if (i2 > 0) {
            z = true;
            jj0Var.a = i2 - 1;
        } else {
            z = false;
        }
        if (!z) {
            aoe.h();
            jj0Var.c.execute(new hs8(jj0Var, imageCaptureException));
        }
        pc9Var.a();
        pc9Var.e.c(imageCaptureException);
        if (z) {
            ydb ydbVar = pc9Var.b;
            aoe.h();
            sme.d("TakePictureManagerImpl", "Add a new request for retrying.");
            ydbVar.a.addFirst(jj0Var);
            ydbVar.c();
        }
    }

    public void b0(float f, float f2, float f3, float f4) {
        float fG = f3 + f;
        float fH = f4 + f2;
        ft7 ft7Var = ((oq9) this.c).a.D1;
        if (ft7Var != null) {
            f += ((uo9) ft7Var.e).g(this);
            f2 += ((uo9) ((oq9) this.c).a.D1.b).h(this);
            fG -= ((uo9) ((oq9) this.c).a.D1.c).g(this);
            fH -= ((uo9) ((oq9) this.c).a.D1.d).h(this);
        }
        ((Canvas) this.a).clipRect(f, f2, fG, fH);
    }

    public void c0(String str, Bundle bundle, boolean z) {
        String str2;
        String strEncodeToString;
        boolean zE;
        int i;
        bundle.putString("scope", "*");
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        cx4 cx4Var = (cx4) this.a;
        cx4Var.a();
        bundle.putString("gmp_app_id", cx4Var.c.b);
        bundle.putString("gmsv", Integer.toString(((dh1) this.b).e()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((dh1) this.b).c());
        dh1 dh1Var = (dh1) this.b;
        synchronized (dh1Var) {
            try {
                if (((String) dh1Var.e) == null) {
                    dh1Var.h();
                }
                str2 = (String) dh1Var.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle.putString("app_ver_name", str2);
        cx4 cx4Var2 = (cx4) this.a;
        cx4Var2.a();
        try {
            strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(cx4Var2.b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            strEncodeToString = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", strEncodeToString);
        if (z) {
            cx4 cx4Var3 = (cx4) this.a;
            cx4Var3.a();
            bundle.putString("Goog-Api-Key", cx4Var3.c.a);
        }
        try {
            String str3 = ((di0) Tasks.await(((fx4) ((gx4) this.f)).d())).a;
            if (TextUtils.isEmpty(str3)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str3);
            }
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
        }
        bundle.putString("appid", (String) Tasks.await(((fx4) ((gx4) this.f)).c()));
        bundle.putString("cliv", "fcm-26.0.0");
        cj5 cj5Var = (cj5) ((ky8) this.e).get();
        pt3 pt3Var = (pt3) ((ky8) this.d).get();
        if (cj5Var == null || pt3Var == null) {
            return;
        }
        gq3 gq3Var = (gq3) cj5Var;
        synchronized (gq3Var) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            dj5 dj5Var = (dj5) gq3Var.a.get();
            synchronized (dj5Var) {
                zE = dj5Var.e(dj5.b, jCurrentTimeMillis);
            }
            if (zE) {
                synchronized (dj5Var) {
                    dj5Var.a.a(new sf2(dj5Var, dj5.b(System.currentTimeMillis())));
                }
                i = 3;
            } else {
                i = 1;
            }
        }
        if (i != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(je3.B(i)));
            bundle.putString("Firebase-Client", pt3Var.a());
        }
    }

    public Path d(np9 np9Var, cr7 cr7Var) {
        Path pathN;
        op9 op9VarD = np9Var.a.d(((oq9) this.c).a.L1);
        if (op9VarD == null) {
            t("ClipPath reference '%s' not found", ((oq9) this.c).a.L1);
            return null;
        }
        ko9 ko9Var = (ko9) op9VarD;
        ((Stack) this.d).push((oq9) this.c);
        this.c = z(ko9Var);
        Boolean bool = ko9Var.o;
        int i = 0;
        boolean z = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z) {
            matrix.preTranslate(cr7Var.b, cr7Var.c);
            matrix.preScale(cr7Var.d, cr7Var.e);
        }
        Matrix matrix2 = ko9Var.n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        ArrayList arrayList = ko9Var.i;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qp9 qp9Var = (qp9) obj;
            if ((qp9Var instanceof np9) && (pathN = N((np9) qp9Var, true)) != null) {
                path.op(pathN, Path.Op.UNION);
            }
        }
        if (((oq9) this.c).a.L1 != null) {
            cr7 cr7VarE = ko9Var.h;
            if (cr7VarE == null) {
                cr7VarE = e(path);
                ko9Var.h = cr7VarE;
            }
            Path pathD = d(ko9Var, cr7VarE);
            if (pathD != null) {
                path.op(pathD, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.c = (oq9) ((Stack) this.d).pop();
        return path;
    }

    public float f(bq9 bq9Var) {
        pq9 pq9Var = new pq9(this);
        r(bq9Var, pq9Var);
        return pq9Var.f;
    }

    public void f0() {
        ((Canvas) this.a).restore();
        this.c = (oq9) ((Stack) this.d).pop();
    }

    public void g0() {
        ((Canvas) this.a).save();
        ((Stack) this.d).push((oq9) this.c);
        this.c = new oq9((oq9) this.c);
    }

    public void h(np9 np9Var, cr7 cr7Var) {
        Path pathD;
        if (((oq9) this.c).a.L1 == null || (pathD = d(np9Var, cr7Var)) == null) {
            return;
        }
        ((Canvas) this.a).clipPath(pathD);
    }

    public void h0() {
        x09 x09Var;
        String str = (String) this.d;
        if (str == null || (x09Var = (x09) this.e) == null || x09Var.k) {
            return;
        }
        if (x09Var.i) {
            x09Var.j = true;
            return;
        }
        boolean zBooleanValue = ((Boolean) x09Var.d.invoke()).booleanValue();
        y10.b.getClass();
        String strP = zs2.P(at2.k(str, y10.c.a, "462543", by8.j(zBooleanValue ? 1 : 0, "task_progress=")), "|", null, null, null, 62);
        if (strP.equals(x09Var.h)) {
            return;
        }
        y87 y87Var = new y87();
        y87Var.put("device_id", new u96(x09Var.c));
        y87Var.put(ConstantsKt.QUERY_TOKEN, new u96(str));
        y87Var.put("platform", new u96("android"));
        y87Var.put("app_build", new u96("462543"));
        y87Var.put("task_progress", new p96(zBooleanValue));
        y87 y87VarB = y87Var.b();
        x09Var.i = true;
        x09Var.e.r(new v09(x09Var, y87VarB, strP, (kotlin.coroutines.Continuation<Object>) null, 0));
    }

    public void i(np9 np9Var) {
        rp9 rp9Var = ((oq9) this.c).a.b;
        if (rp9Var instanceof zo9) {
            n(true, np9Var.h, (zo9) rp9Var);
        }
        rp9 rp9Var2 = ((oq9) this.c).a.d;
        if (rp9Var2 instanceof zo9) {
            n(false, np9Var.h, (zo9) rp9Var2);
        }
    }

    public String i0(String str, boolean z, boolean z2) {
        if (((oq9) this.c).h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public void j0(gnb gnbVar) {
        tr5 tr5Var;
        fn fnVarA = wr5.a();
        if (((tr5) this.b).isEmpty()) {
            a(fnVarA, (ef7) this.e, gnbVar);
            if (!Objects.equals((ef7) this.f, (ef7) this.e)) {
                a(fnVarA, (ef7) this.f, gnbVar);
            }
            if (!Objects.equals((ef7) this.d, (ef7) this.e) && !Objects.equals((ef7) this.d, (ef7) this.f)) {
                a(fnVarA, (ef7) this.d, gnbVar);
            }
        } else {
            int i = 0;
            while (true) {
                int size = ((tr5) this.b).size();
                tr5Var = (tr5) this.b;
                if (i >= size) {
                    break;
                }
                a(fnVarA, (ef7) tr5Var.get(i), gnbVar);
                i++;
            }
            if (!tr5Var.contains((ef7) this.d)) {
                a(fnVarA, (ef7) this.d, gnbVar);
            }
        }
        this.c = fnVarA.g(true);
    }

    public void k(Throwable th) {
        o30 o30Var = (o30) this.f;
        r11 r11Var = (r11) this.e;
        if (r11Var.e(th, false)) {
            for (Object objA = r11Var.a(); !(objA instanceof oo1); objA = r11Var.a()) {
                po1.b(objA);
                o30Var.addLast(objA);
            }
            if (o30Var.isEmpty()) {
                return;
            }
            ((Function1) this.b).invoke(new ArrayList(o30Var));
            o30Var.clear();
        }
    }

    public void k0(np9 np9Var) {
        if (np9Var.b == null || np9Var.h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) ((Stack) this.f).peek()).invert(matrix)) {
            cr7 cr7Var = np9Var.h;
            float f = cr7Var.b;
            float f2 = cr7Var.c;
            float fC = cr7Var.c();
            cr7 cr7Var2 = np9Var.h;
            float f3 = cr7Var2.c;
            float fC2 = cr7Var2.c();
            float fD = np9Var.h.d();
            cr7 cr7Var3 = np9Var.h;
            float[] fArr = {f, f2, fC, f3, fC2, fD, cr7Var3.b, cr7Var3.d()};
            matrix.preConcat(((Canvas) this.a).getMatrix());
            matrix.mapPoints(fArr);
            float f4 = fArr[0];
            float f5 = fArr[1];
            RectF rectF = new RectF(f4, f5, f4, f5);
            for (int i = 2; i <= 6; i += 2) {
                float f6 = fArr[i];
                if (f6 < rectF.left) {
                    rectF.left = f6;
                }
                if (f6 > rectF.right) {
                    rectF.right = f6;
                }
                float f7 = fArr[i + 1];
                if (f7 < rectF.top) {
                    rectF.top = f7;
                }
                if (f7 > rectF.bottom) {
                    rectF.bottom = f7;
                }
            }
            np9 np9Var2 = (np9) ((Stack) this.e).peek();
            cr7 cr7Var4 = np9Var2.h;
            float f8 = rectF.left;
            float f9 = rectF.top;
            if (cr7Var4 == null) {
                np9Var2.h = new cr7(f8, f9, rectF.right - f8, rectF.bottom - f9);
                return;
            }
            float f10 = rectF.right - f8;
            float f11 = rectF.bottom - f9;
            if (f8 < cr7Var4.b) {
                cr7Var4.b = f8;
            }
            if (f9 < cr7Var4.c) {
                cr7Var4.c = f9;
            }
            if (f8 + f10 > cr7Var4.c()) {
                cr7Var4.d = (f8 + f10) - cr7Var4.b;
            }
            if (f9 + f11 > cr7Var4.d()) {
                cr7Var4.e = (f9 + f11) - cr7Var4.c;
            }
        }
    }

    public void l0(oq9 oq9Var, ip9 ip9Var) {
        if (G(ip9Var, 4096L)) {
            oq9Var.a.y1 = ip9Var.y1;
        }
        if (G(ip9Var, 2048L)) {
            oq9Var.a.Z = ip9Var.Z;
        }
        boolean zG = G(ip9Var, 1L);
        lo9 lo9Var = lo9.c;
        if (zG) {
            oq9Var.a.b = ip9Var.b;
            rp9 rp9Var = ip9Var.b;
            oq9Var.b = (rp9Var == null || rp9Var == lo9Var) ? false : true;
        }
        if (G(ip9Var, 4L)) {
            oq9Var.a.c = ip9Var.c;
        }
        if (G(ip9Var, 6149L)) {
            d0(oq9Var, true, oq9Var.a.b);
        }
        if (G(ip9Var, 2L)) {
            oq9Var.a.R1 = ip9Var.R1;
        }
        if (G(ip9Var, 8L)) {
            oq9Var.a.d = ip9Var.d;
            rp9 rp9Var2 = ip9Var.d;
            oq9Var.c = (rp9Var2 == null || rp9Var2 == lo9Var) ? false : true;
        }
        if (G(ip9Var, 16L)) {
            oq9Var.a.e = ip9Var.e;
        }
        if (G(ip9Var, 6168L)) {
            d0(oq9Var, false, oq9Var.a.d);
        }
        if (G(ip9Var, 34359738368L)) {
            oq9Var.a.Z1 = ip9Var.Z1;
        }
        if (G(ip9Var, 32L)) {
            ip9 ip9Var2 = oq9Var.a;
            uo9 uo9Var = ip9Var.f;
            ip9Var2.f = uo9Var;
            oq9Var.e.setStrokeWidth(uo9Var.d(this));
        }
        if (G(ip9Var, 64L)) {
            ip9 ip9Var3 = oq9Var.a;
            Paint paint = oq9Var.e;
            ip9Var3.S1 = ip9Var.S1;
            int iB = je3.B(ip9Var.S1);
            if (iB == 0) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (iB == 1) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (iB == 2) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (G(ip9Var, 128L)) {
            ip9 ip9Var4 = oq9Var.a;
            Paint paint2 = oq9Var.e;
            ip9Var4.T1 = ip9Var.T1;
            int iB2 = je3.B(ip9Var.T1);
            if (iB2 == 0) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (iB2 == 1) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (iB2 == 2) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (G(ip9Var, 256L)) {
            oq9Var.a.g = ip9Var.g;
            oq9Var.e.setStrokeMiter(ip9Var.g.floatValue());
        }
        if (G(ip9Var, 512L)) {
            oq9Var.a.X = ip9Var.X;
        }
        if (G(ip9Var, 1024L)) {
            oq9Var.a.Y = ip9Var.Y;
        }
        Typeface typefaceJ = null;
        if (G(ip9Var, 1536L)) {
            ip9 ip9Var5 = oq9Var.a;
            Paint paint3 = oq9Var.e;
            uo9[] uo9VarArr = ip9Var5.X;
            if (uo9VarArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length = uo9VarArr.length;
                int i = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i];
                float f = 0.0f;
                for (int i2 = 0; i2 < i; i2++) {
                    float fD = ip9Var5.X[i2 % length].d(this);
                    fArr[i2] = fD;
                    f += fD;
                }
                if (f == 0.0f) {
                    paint3.setPathEffect(null);
                } else {
                    float fD2 = ip9Var5.Y.d(this);
                    if (fD2 < 0.0f) {
                        fD2 = (fD2 % f) + f;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fD2));
                }
            }
        }
        if (G(ip9Var, 16384L)) {
            float textSize = ((oq9) this.c).d.getTextSize();
            oq9Var.a.A1 = ip9Var.A1;
            oq9Var.d.setTextSize(ip9Var.A1.e(this, textSize));
            oq9Var.e.setTextSize(ip9Var.A1.e(this, textSize));
        }
        if (G(ip9Var, 8192L)) {
            oq9Var.a.z1 = ip9Var.z1;
        }
        if (G(ip9Var, 32768L)) {
            if (ip9Var.B1.intValue() == -1 && oq9Var.a.B1.intValue() > 100) {
                ip9 ip9Var6 = oq9Var.a;
                ip9Var6.B1 = Integer.valueOf(ip9Var6.B1.intValue() - 100);
            } else if (ip9Var.B1.intValue() != 1 || oq9Var.a.B1.intValue() >= 900) {
                oq9Var.a.B1 = ip9Var.B1;
            } else {
                ip9 ip9Var7 = oq9Var.a;
                ip9Var7.B1 = Integer.valueOf(ip9Var7.B1.intValue() + 100);
            }
        }
        if (G(ip9Var, 65536L)) {
            oq9Var.a.U1 = ip9Var.U1;
        }
        if (G(ip9Var, 106496L)) {
            ip9 ip9Var8 = oq9Var.a;
            ArrayList arrayList = ip9Var8.z1;
            if (arrayList != null && ((hq9) this.b) != null) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    typefaceJ = j(ip9Var8.U1, ip9Var8.B1, (String) obj);
                    if (typefaceJ != null) {
                        break;
                    }
                }
            }
            if (typefaceJ == null) {
                typefaceJ = j(ip9Var8.U1, ip9Var8.B1, "serif");
            }
            oq9Var.d.setTypeface(typefaceJ);
            oq9Var.e.setTypeface(typefaceJ);
        }
        if (G(ip9Var, 131072L)) {
            ip9 ip9Var9 = oq9Var.a;
            Paint paint4 = oq9Var.e;
            Paint paint5 = oq9Var.d;
            ip9Var9.V1 = ip9Var.V1;
            paint5.setStrikeThruText(ip9Var.V1 == 4);
            paint5.setUnderlineText(ip9Var.V1 == 2);
            paint4.setStrikeThruText(ip9Var.V1 == 4);
            paint4.setUnderlineText(ip9Var.V1 == 2);
        }
        if (G(ip9Var, 68719476736L)) {
            oq9Var.a.W1 = ip9Var.W1;
        }
        if (G(ip9Var, 262144L)) {
            oq9Var.a.X1 = ip9Var.X1;
        }
        if (G(ip9Var, 524288L)) {
            oq9Var.a.C1 = ip9Var.C1;
        }
        if (G(ip9Var, 2097152L)) {
            oq9Var.a.E1 = ip9Var.E1;
        }
        if (G(ip9Var, 4194304L)) {
            oq9Var.a.F1 = ip9Var.F1;
        }
        if (G(ip9Var, 8388608L)) {
            oq9Var.a.G1 = ip9Var.G1;
        }
        if (G(ip9Var, 16777216L)) {
            oq9Var.a.H1 = ip9Var.H1;
        }
        if (G(ip9Var, 33554432L)) {
            oq9Var.a.I1 = ip9Var.I1;
        }
        if (G(ip9Var, 1048576L)) {
            oq9Var.a.D1 = ip9Var.D1;
        }
        if (G(ip9Var, 268435456L)) {
            oq9Var.a.L1 = ip9Var.L1;
        }
        if (G(ip9Var, 536870912L)) {
            oq9Var.a.Y1 = ip9Var.Y1;
        }
        if (G(ip9Var, 1073741824L)) {
            oq9Var.a.M1 = ip9Var.M1;
        }
        if (G(ip9Var, 67108864L)) {
            oq9Var.a.J1 = ip9Var.J1;
        }
        if (G(ip9Var, 134217728L)) {
            oq9Var.a.K1 = ip9Var.K1;
        }
        if (G(ip9Var, 8589934592L)) {
            oq9Var.a.P1 = ip9Var.P1;
        }
        if (G(ip9Var, 17179869184L)) {
            oq9Var.a.Q1 = ip9Var.Q1;
        }
        if (G(ip9Var, 137438953472L)) {
            oq9Var.a.a2 = ip9Var.a2;
        }
    }

    public void m0(oq9 oq9Var, op9 op9Var) {
        int i = 0;
        boolean z = op9Var.b == null;
        ip9 ip9Var = oq9Var.a;
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        ip9Var.H1 = bool;
        if (!z) {
            bool = Boolean.FALSE;
        }
        ip9Var.C1 = bool;
        ip9Var.D1 = null;
        ip9Var.L1 = null;
        ip9Var.Z = fValueOf;
        ip9Var.J1 = lo9.b;
        ip9Var.K1 = fValueOf;
        ip9Var.M1 = null;
        ip9Var.N1 = null;
        ip9Var.O1 = fValueOf;
        ip9Var.P1 = null;
        ip9Var.Q1 = fValueOf;
        ip9Var.Z1 = 1;
        ip9 ip9Var2 = op9Var.e;
        if (ip9Var2 != null) {
            l0(oq9Var, ip9Var2);
        }
        ArrayList arrayList = ((hq9) this.b).b.b;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = ((hq9) this.b).b.b;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                z41 z41Var = (z41) obj;
                if (b.g(z41Var.a, op9Var)) {
                    l0(oq9Var, z41Var.b);
                }
            }
        }
        ip9 ip9Var3 = op9Var.f;
        if (ip9Var3 != null) {
            l0(oq9Var, ip9Var3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x009c A[PHI: r11 r12 r15 r17
  0x009c: PHI (r11v9 float) = (r11v6 float), (r11v15 float) binds: [B:67:0x00cc, B:50:0x0095] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r12v7 float) = (r12v5 float), (r12v12 float) binds: [B:67:0x00cc, B:50:0x0095] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r15v13 float) = (r15v11 float), (r15v20 float) binds: [B:67:0x00cc, B:50:0x0095] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r17v2 float) = (r17v1 float), (r17v4 float) binds: [B:67:0x00cc, B:50:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    public void n(boolean z, cr7 cr7Var, zo9 zo9Var) {
        float fE;
        float f;
        float fE2;
        float f2;
        float fE3;
        float fE4;
        float fE5;
        float fE6;
        int i;
        op9 op9VarD = ((hq9) this.b).d(zo9Var.a);
        if (op9VarD == null) {
            t("%s reference '%s' not found", z ? "Fill" : "Stroke", zo9Var.a);
            rp9 rp9Var = zo9Var.b;
            oq9 oq9Var = (oq9) this.c;
            if (rp9Var != null) {
                d0(oq9Var, z, rp9Var);
                return;
            } else if (z) {
                oq9Var.b = false;
                return;
            } else {
                oq9Var.c = false;
                return;
            }
        }
        boolean z2 = op9VarD instanceof pp9;
        lo9 lo9Var = lo9.b;
        if (z2) {
            pp9 pp9Var = (pp9) op9VarD;
            String str = pp9Var.l;
            if (str != null) {
                v(pp9Var, str);
            }
            Boolean bool = pp9Var.i;
            boolean z3 = bool != null && bool.booleanValue();
            oq9 oq9Var2 = (oq9) this.c;
            Paint paint = z ? oq9Var2.d : oq9Var2.e;
            if (z3) {
                cr7 cr7Var2 = oq9Var2.g;
                if (cr7Var2 == null) {
                    cr7Var2 = oq9Var2.f;
                }
                uo9 uo9Var = pp9Var.m;
                fE3 = uo9Var != null ? uo9Var.g(this) : 0.0f;
                uo9 uo9Var2 = pp9Var.n;
                fE4 = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
                f2 = 0.0f;
                uo9 uo9Var3 = pp9Var.o;
                fE5 = uo9Var3 != null ? uo9Var3.g(this) : cr7Var2.d;
                uo9 uo9Var4 = pp9Var.p;
                if (uo9Var4 != null) {
                    fE6 = uo9Var4.h(this);
                } else {
                    fE6 = f2;
                }
            } else {
                f2 = 0.0f;
                uo9 uo9Var5 = pp9Var.m;
                fE3 = uo9Var5 != null ? uo9Var5.e(this, 1.0f) : 0.0f;
                uo9 uo9Var6 = pp9Var.n;
                fE4 = uo9Var6 != null ? uo9Var6.e(this, 1.0f) : 0.0f;
                uo9 uo9Var7 = pp9Var.o;
                fE5 = uo9Var7 != null ? uo9Var7.e(this, 1.0f) : 1.0f;
                uo9 uo9Var8 = pp9Var.p;
                if (uo9Var8 != null) {
                    fE6 = uo9Var8.e(this, 1.0f);
                } else {
                    fE6 = f2;
                }
            }
            float f3 = fE4;
            float f4 = fE5;
            float f5 = fE6;
            float f6 = fE3;
            g0();
            this.c = z(pp9Var);
            Matrix matrix = new Matrix();
            if (!z3) {
                matrix.preTranslate(cr7Var.b, cr7Var.c);
                matrix.preScale(cr7Var.d, cr7Var.e);
            }
            Matrix matrix2 = pp9Var.j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = pp9Var.h.size();
            if (size == 0) {
                f0();
                oq9 oq9Var3 = (oq9) this.c;
                if (z) {
                    oq9Var3.b = false;
                    return;
                } else {
                    oq9Var3.c = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            ArrayList arrayList = pp9Var.h;
            int size2 = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            float f7 = -1.0f;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                hp9 hp9Var = (hp9) ((qp9) obj);
                Float f8 = hp9Var.h;
                float fFloatValue = f8 != null ? f8.floatValue() : f2;
                if (i2 == 0 || fFloatValue >= f7) {
                    fArr[i2] = fFloatValue;
                    f7 = fFloatValue;
                } else {
                    fArr[i2] = f7;
                }
                g0();
                m0((oq9) this.c, hp9Var);
                ip9 ip9Var = ((oq9) this.c).a;
                lo9 lo9Var2 = (lo9) ip9Var.J1;
                if (lo9Var2 == null) {
                    lo9Var2 = lo9Var;
                }
                iArr[i2] = l(lo9Var2.a, ip9Var.K1.floatValue());
                i2++;
                f0();
            }
            if ((f6 == f4 && f3 == f5) || size == 1) {
                f0();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            int i4 = pp9Var.k;
            if (i4 != 0) {
                if (i4 == 2) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (i4 == 3) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Shader.TileMode tileMode2 = tileMode;
            f0();
            LinearGradient linearGradient = new LinearGradient(f6, f3, f4, f5, iArr, fArr, tileMode2);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            int iFloatValue = (int) (((oq9) this.c).a.c.floatValue() * 256.0f);
            if (iFloatValue < 0) {
                i = 0;
            } else {
                i = iFloatValue > 255 ? 255 : iFloatValue;
            }
            paint.setAlpha(i);
            return;
        }
        if (!(op9VarD instanceof tp9)) {
            if (op9VarD instanceof gp9) {
                gp9 gp9Var = (gp9) op9VarD;
                ip9 ip9Var2 = gp9Var.e;
                if (z) {
                    if (G(ip9Var2, 2147483648L)) {
                        oq9 oq9Var4 = (oq9) this.c;
                        ip9 ip9Var3 = oq9Var4.a;
                        rp9 rp9Var2 = gp9Var.e.N1;
                        ip9Var3.b = rp9Var2;
                        oq9Var4.b = rp9Var2 != null;
                    }
                    if (G(gp9Var.e, 4294967296L)) {
                        ((oq9) this.c).a.c = gp9Var.e.O1;
                    }
                    if (G(gp9Var.e, 6442450944L)) {
                        oq9 oq9Var5 = (oq9) this.c;
                        d0(oq9Var5, z, oq9Var5.a.b);
                        return;
                    }
                    return;
                }
                if (G(ip9Var2, 2147483648L)) {
                    oq9 oq9Var6 = (oq9) this.c;
                    ip9 ip9Var4 = oq9Var6.a;
                    rp9 rp9Var3 = gp9Var.e.N1;
                    ip9Var4.d = rp9Var3;
                    oq9Var6.c = rp9Var3 != null;
                }
                if (G(gp9Var.e, 4294967296L)) {
                    ((oq9) this.c).a.e = gp9Var.e.O1;
                }
                if (G(gp9Var.e, 6442450944L)) {
                    oq9 oq9Var7 = (oq9) this.c;
                    d0(oq9Var7, z, oq9Var7.a.d);
                    return;
                }
                return;
            }
            return;
        }
        tp9 tp9Var = (tp9) op9VarD;
        String str2 = tp9Var.l;
        if (str2 != null) {
            v(tp9Var, str2);
        }
        Boolean bool2 = tp9Var.i;
        boolean z4 = bool2 != null && bool2.booleanValue();
        oq9 oq9Var8 = (oq9) this.c;
        Paint paint2 = z ? oq9Var8.d : oq9Var8.e;
        if (z4) {
            uo9 uo9Var9 = new uo9(9, 50.0f);
            uo9 uo9Var10 = tp9Var.m;
            float fG = uo9Var10 != null ? uo9Var10.g(this) : uo9Var9.g(this);
            uo9 uo9Var11 = tp9Var.n;
            fE = uo9Var11 != null ? uo9Var11.h(this) : uo9Var9.h(this);
            uo9 uo9Var12 = tp9Var.o;
            fE2 = uo9Var12 != null ? uo9Var12.d(this) : uo9Var9.d(this);
            f = fG;
        } else {
            uo9 uo9Var13 = tp9Var.m;
            float fE7 = uo9Var13 != null ? uo9Var13.e(this, 1.0f) : 0.5f;
            uo9 uo9Var14 = tp9Var.n;
            fE = uo9Var14 != null ? uo9Var14.e(this, 1.0f) : 0.5f;
            uo9 uo9Var15 = tp9Var.o;
            f = fE7;
            fE2 = uo9Var15 != null ? uo9Var15.e(this, 1.0f) : 0.5f;
        }
        float f9 = fE;
        g0();
        this.c = z(tp9Var);
        Matrix matrix3 = new Matrix();
        if (!z4) {
            matrix3.preTranslate(cr7Var.b, cr7Var.c);
            matrix3.preScale(cr7Var.d, cr7Var.e);
        }
        Matrix matrix4 = tp9Var.j;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size3 = tp9Var.h.size();
        if (size3 == 0) {
            f0();
            oq9 oq9Var9 = (oq9) this.c;
            if (z) {
                oq9Var9.b = false;
                return;
            } else {
                oq9Var9.c = false;
                return;
            }
        }
        int[] iArr2 = new int[size3];
        float[] fArr2 = new float[size3];
        ArrayList arrayList2 = tp9Var.h;
        int size4 = arrayList2.size();
        int i5 = 0;
        int i6 = 0;
        float f10 = -1.0f;
        while (i6 < size4) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            hp9 hp9Var2 = (hp9) ((qp9) obj2);
            Float f11 = hp9Var2.h;
            float fFloatValue2 = f11 != null ? f11.floatValue() : 0.0f;
            if (i5 == 0 || fFloatValue2 >= f10) {
                fArr2[i5] = fFloatValue2;
                f10 = fFloatValue2;
            } else {
                fArr2[i5] = f10;
            }
            g0();
            m0((oq9) this.c, hp9Var2);
            ip9 ip9Var5 = ((oq9) this.c).a;
            lo9 lo9Var3 = (lo9) ip9Var5.J1;
            if (lo9Var3 == null) {
                lo9Var3 = lo9Var;
            }
            iArr2[i5] = l(lo9Var3.a, ip9Var5.K1.floatValue());
            i5++;
            f0();
        }
        if (fE2 == 0.0f || size3 == 1) {
            f0();
            paint2.setColor(iArr2[size3 - 1]);
            return;
        }
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        int i7 = tp9Var.k;
        if (i7 != 0) {
            if (i7 == 2) {
                tileMode3 = Shader.TileMode.MIRROR;
            } else if (i7 == 3) {
                tileMode3 = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode4 = tileMode3;
        f0();
        RadialGradient radialGradient = new RadialGradient(f, f9, fE2, iArr2, fArr2, tileMode4);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        int iFloatValue2 = (int) (((oq9) this.c).a.c.floatValue() * 256.0f);
        if (iFloatValue2 < 0) {
            iFloatValue2 = 0;
        } else if (iFloatValue2 > 255) {
            iFloatValue2 = 255;
        }
        paint2.setAlpha(iFloatValue2);
    }

    public void n0() {
        int iL;
        ip9 ip9Var = ((oq9) this.c).a;
        rp9 rp9Var = ip9Var.P1;
        if (rp9Var instanceof lo9) {
            iL = ((lo9) rp9Var).a;
        } else if (!(rp9Var instanceof mo9)) {
            return;
        } else {
            iL = ip9Var.y1.a;
        }
        Float f = ip9Var.Q1;
        if (f != null) {
            iL = l(iL, f.floatValue());
        }
        ((Canvas) this.a).drawColor(iL);
    }

    public boolean o() {
        Boolean bool = ((oq9) this.c).a.H1;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public boolean o0() {
        Boolean bool = ((oq9) this.c).a.I1;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    public void p(np9 np9Var, Path path) {
        float fH;
        float fG;
        float fH2;
        float fG2;
        int i;
        int i2;
        Canvas canvas = (Canvas) this.a;
        rp9 rp9Var = ((oq9) this.c).a.b;
        if (rp9Var instanceof zo9) {
            op9 op9VarD = ((hq9) this.b).d(((zo9) rp9Var).a);
            if (op9VarD instanceof cp9) {
                cp9 cp9Var = (cp9) op9VarD;
                Boolean bool = cp9Var.p;
                boolean z = bool != null && bool.booleanValue();
                String str = cp9Var.w;
                if (str != null) {
                    x(cp9Var, str);
                }
                uo9 uo9Var = cp9Var.s;
                if (z) {
                    fG = uo9Var != null ? uo9Var.g(this) : 0.0f;
                    uo9 uo9Var2 = cp9Var.t;
                    fH2 = uo9Var2 != null ? uo9Var2.h(this) : 0.0f;
                    uo9 uo9Var3 = cp9Var.u;
                    fG2 = uo9Var3 != null ? uo9Var3.g(this) : 0.0f;
                    uo9 uo9Var4 = cp9Var.v;
                    fH = uo9Var4 != null ? uo9Var4.h(this) : 0.0f;
                } else {
                    float fE = uo9Var != null ? uo9Var.e(this, 1.0f) : 0.0f;
                    uo9 uo9Var5 = cp9Var.t;
                    float fE2 = uo9Var5 != null ? uo9Var5.e(this, 1.0f) : 0.0f;
                    uo9 uo9Var6 = cp9Var.u;
                    float fE3 = uo9Var6 != null ? uo9Var6.e(this, 1.0f) : 0.0f;
                    uo9 uo9Var7 = cp9Var.v;
                    float fE4 = uo9Var7 != null ? uo9Var7.e(this, 1.0f) : 0.0f;
                    cr7 cr7Var = np9Var.h;
                    float f = cr7Var.b;
                    float f2 = cr7Var.d;
                    float f3 = (fE * f2) + f;
                    float f4 = cr7Var.c;
                    float f5 = cr7Var.e;
                    float f6 = fE3 * f2;
                    fH = fE4 * f5;
                    fG = f3;
                    fH2 = (fE2 * f5) + f4;
                    fG2 = f6;
                }
                if (fG2 == 0.0f || fH == 0.0f) {
                    return;
                }
                rr8 rr8Var = cp9Var.n;
                if (rr8Var == null) {
                    rr8Var = rr8.d;
                }
                g0();
                canvas.clipPath(path);
                oq9 oq9Var = new oq9();
                l0(oq9Var, ip9.b());
                oq9Var.a.C1 = Boolean.FALSE;
                A(cp9Var, oq9Var);
                this.c = oq9Var;
                cr7 cr7Var2 = np9Var.h;
                Matrix matrix = cp9Var.r;
                if (matrix != null) {
                    canvas.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (cp9Var.r.invert(matrix2)) {
                        cr7 cr7Var3 = np9Var.h;
                        float f7 = cr7Var3.b;
                        float f8 = cr7Var3.c;
                        float fC = cr7Var3.c();
                        i = 1;
                        cr7 cr7Var4 = np9Var.h;
                        i2 = 0;
                        float f9 = cr7Var4.c;
                        float fC2 = cr7Var4.c();
                        float fD = np9Var.h.d();
                        cr7 cr7Var5 = np9Var.h;
                        float[] fArr = {f7, f8, fC, f9, fC2, fD, cr7Var5.b, cr7Var5.d()};
                        matrix2.mapPoints(fArr);
                        float f10 = fArr[0];
                        float f11 = fArr[1];
                        RectF rectF = new RectF(f10, f11, f10, f11);
                        for (int i3 = 2; i3 <= 6; i3 += 2) {
                            float f12 = fArr[i3];
                            if (f12 < rectF.left) {
                                rectF.left = f12;
                            }
                            if (f12 > rectF.right) {
                                rectF.right = f12;
                            }
                            float f13 = fArr[i3 + 1];
                            if (f13 < rectF.top) {
                                rectF.top = f13;
                            }
                            if (f13 > rectF.bottom) {
                                rectF.bottom = f13;
                            }
                        }
                        float f14 = rectF.left;
                        float f15 = rectF.top;
                        cr7Var2 = new cr7(f14, f15, rectF.right - f14, rectF.bottom - f15);
                    } else {
                        i = 1;
                        i2 = 0;
                    }
                } else {
                    i = 1;
                    i2 = 0;
                }
                float fFloor = (((float) Math.floor((cr7Var2.b - fG) / fG2)) * fG2) + fG;
                float fC3 = cr7Var2.c();
                float fD2 = cr7Var2.d();
                cr7 cr7Var6 = new cr7(0.0f, 0.0f, fG2, fH);
                boolean zR = R();
                for (float fFloor2 = (((float) Math.floor((cr7Var2.c - fH2) / fH)) * fH) + fH2; fFloor2 < fD2; fFloor2 += fH) {
                    float f16 = fFloor;
                    while (f16 < fC3) {
                        cr7Var6.b = f16;
                        cr7Var6.c = fFloor2;
                        g0();
                        if (!((oq9) this.c).a.C1.booleanValue()) {
                            b0(cr7Var6.b, cr7Var6.c, cr7Var6.d, cr7Var6.e);
                        }
                        cr7 cr7Var7 = cp9Var.o;
                        if (cr7Var7 != null) {
                            canvas.concat(g(cr7Var6, cr7Var7, rr8Var));
                        } else {
                            Boolean bool2 = cp9Var.q;
                            int i4 = (bool2 == null || bool2.booleanValue()) ? i : i2;
                            canvas.translate(f16, fFloor2);
                            if (i4 == 0) {
                                cr7 cr7Var8 = np9Var.h;
                                canvas.scale(cr7Var8.d, cr7Var8.e);
                            }
                        }
                        ArrayList arrayList = cp9Var.i;
                        int size = arrayList.size();
                        int i5 = i2;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            T((qp9) obj);
                        }
                        f0();
                        f16 += fG2;
                        fD2 = fD2;
                        fFloor = fFloor;
                    }
                }
                if (zR) {
                    Q(cp9Var.h);
                }
                f0();
                return;
            }
        }
        canvas.drawPath(path, ((oq9) this.c).d);
    }

    public void p0(int i) {
        zzcw zzcwVarA;
        Boolean bool;
        xf7 xf7Var = (xf7) zs2.K(i, (ArrayList) this.a);
        if (xf7Var == null) {
            return;
        }
        gq7 gq7Var = (gq7) this.c;
        boolean zBooleanValue = false;
        if (gq7Var != null && (bool = (Boolean) gq7Var.d()) != null) {
            zBooleanValue = bool.booleanValue();
        }
        gq7 gq7Var2 = (gq7) zs2.K(i, (ArrayList) this.b);
        String strA = null;
        eyd eydVar = gq7Var2 != null ? (eyd) gq7Var2.d() : null;
        gq7 gq7Var3 = (gq7) this.d;
        List list = gq7Var3 != null ? (List) gq7Var3.d() : null;
        if (zBooleanValue || (eydVar instanceof pvd)) {
            xf7Var.j(pvd.a);
            return;
        }
        Object vudVar = jwd.a;
        if (list == null || list.isEmpty()) {
            if (eydVar != null) {
                xf7Var.j(eydVar);
                return;
            } else {
                if (xf7Var.d() != null) {
                    xf7Var.j(vudVar);
                    return;
                }
                return;
            }
        }
        if (i >= list.size()) {
            xf7Var.j(vudVar);
            return;
        }
        zzcx zzcxVarC = ((zzho) list.get(i)).c();
        if (zzcxVarC != null && (zzcwVarA = zzcxVarC.a()) != null) {
            strA = zzcwVarA.a();
        }
        if (strA != null) {
            Uri uri = Uri.parse(strA);
            uri.getClass();
            vudVar = new vud(uri);
        }
        xf7Var.j(vudVar);
    }

    public void q(Path path) {
        oq9 oq9Var = (oq9) this.c;
        int i = oq9Var.a.Z1;
        Canvas canvas = (Canvas) this.a;
        if (i != 2) {
            canvas.drawPath(path, oq9Var.e);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = ((oq9) this.c).e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, ((oq9) this.c).e);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public void q0() {
        Boolean bool;
        gq7 gq7Var = (gq7) this.c;
        boolean zBooleanValue = false;
        if (gq7Var != null && (bool = (Boolean) gq7Var.d()) != null) {
            zBooleanValue = bool.booleanValue();
        }
        gq7 gq7Var2 = (gq7) this.d;
        List list = gq7Var2 != null ? (List) gq7Var2.d() : null;
        ((xf7) this.f).j((((gq7) this.c) == null || (!zBooleanValue && (list == null || list.isEmpty()))) ? wyd.a : wyd.b);
    }

    public void r(bq9 bq9Var, iub iubVar) {
        float f;
        float fH;
        float fG;
        int iB;
        if (o()) {
            Iterator it = bq9Var.i.iterator();
            boolean z = true;
            while (it.hasNext()) {
                qp9 qp9Var = (qp9) it.next();
                if (qp9Var instanceof eq9) {
                    iubVar.g(i0(((eq9) qp9Var).c, z, !it.hasNext()));
                } else if (iubVar.e((bq9) qp9Var)) {
                    float fH2 = 0.0f;
                    if (qp9Var instanceof cq9) {
                        g0();
                        cq9 cq9Var = (cq9) qp9Var;
                        m0((oq9) this.c, cq9Var);
                        if (o() && o0()) {
                            op9 op9VarD = cq9Var.a.d(cq9Var.n);
                            if (op9VarD == null) {
                                t("TextPath reference '%s' not found", cq9Var.n);
                            } else {
                                ap9 ap9Var = (ap9) op9VarD;
                                kq9 kq9Var = new kq9(ap9Var.o);
                                Matrix matrix = ap9Var.n;
                                Path path = kq9Var.a;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                uo9 uo9Var = cq9Var.o;
                                fH2 = uo9Var != null ? uo9Var.e(this, pathMeasure.getLength()) : 0.0f;
                                int iB2 = B();
                                if (iB2 != 1) {
                                    float f2 = f(cq9Var);
                                    if (iB2 == 2) {
                                        f2 /= 2.0f;
                                    }
                                    fH2 -= f2;
                                }
                                i(cq9Var.p);
                                boolean zR = R();
                                r(cq9Var, new lq9(this, path, fH2));
                                if (zR) {
                                    Q(cq9Var.h);
                                }
                            }
                        }
                        f0();
                    } else if (qp9Var instanceof yp9) {
                        g0();
                        yp9 yp9Var = (yp9) qp9Var;
                        m0((oq9) this.c, yp9Var);
                        if (o()) {
                            ArrayList arrayList = yp9Var.n;
                            boolean z2 = arrayList != null && arrayList.size() > 0;
                            boolean z3 = iubVar instanceof mq9;
                            if (z3) {
                                float fG2 = !z2 ? ((mq9) iubVar).f : ((uo9) yp9Var.n.get(0)).g(this);
                                ArrayList arrayList2 = yp9Var.o;
                                fH = (arrayList2 == null || arrayList2.size() == 0) ? ((mq9) iubVar).g : ((uo9) yp9Var.o.get(0)).h(this);
                                ArrayList arrayList3 = yp9Var.p;
                                fG = (arrayList3 == null || arrayList3.size() == 0) ? 0.0f : ((uo9) yp9Var.p.get(0)).g(this);
                                ArrayList arrayList4 = yp9Var.q;
                                if (arrayList4 != null && arrayList4.size() != 0) {
                                    fH2 = ((uo9) yp9Var.q.get(0)).h(this);
                                }
                                float f3 = fG2;
                                f = fH2;
                                fH2 = f3;
                            } else {
                                f = 0.0f;
                                fH = 0.0f;
                                fG = 0.0f;
                            }
                            if (z2 && (iB = B()) != 1) {
                                float f4 = f(yp9Var);
                                if (iB == 2) {
                                    f4 /= 2.0f;
                                }
                                fH2 -= f4;
                            }
                            i(yp9Var.r);
                            if (z3) {
                                mq9 mq9Var = (mq9) iubVar;
                                mq9Var.f = fH2 + fG;
                                mq9Var.g = fH + f;
                            }
                            boolean zR2 = R();
                            r(yp9Var, iubVar);
                            if (zR2) {
                                Q(yp9Var.h);
                            }
                        }
                        f0();
                    } else if (qp9Var instanceof xp9) {
                        g0();
                        xp9 xp9Var = (xp9) qp9Var;
                        m0((oq9) this.c, xp9Var);
                        if (o()) {
                            i(xp9Var.o);
                            op9 op9VarD2 = qp9Var.a.d(xp9Var.n);
                            if (op9VarD2 == null || !(op9VarD2 instanceof bq9)) {
                                t("Tref reference '%s' not found", xp9Var.n);
                            } else {
                                StringBuilder sb = new StringBuilder();
                                u((bq9) op9VarD2, sb);
                                if (sb.length() > 0) {
                                    iubVar.g(sb.toString());
                                }
                            }
                        }
                        f0();
                    }
                }
                z = false;
            }
        }
    }

    @Override // defpackage.x40
    public z40 s(eg4 eg4Var, Looper looper, y40 y40Var, ip4 ip4Var) {
        pe7 pe7Var = eg4Var.a;
        Context context = (Context) this.a;
        String strB = xoe.b(context, pe7Var);
        if (strB != null && ij7.i(strB)) {
            me7 me7Var = pe7Var.b;
            me7Var.getClass();
            if (me7Var.e != -9223372036854775807L) {
                q45 q45Var = (q45) this.e;
                if (q45Var == null) {
                    q45Var = new q45(11, context, (fm3) this.c);
                    this.e = q45Var;
                }
                return q45Var.s(eg4Var, looper, y40Var, ip4Var);
            }
        }
        v7 v7Var = (v7) this.f;
        if (v7Var == null) {
            v7Var = new v7(context, (kp3) this.b, (LogSessionId) this.d);
            this.f = v7Var;
        }
        return v7Var.s(eg4Var, looper, y40Var, ip4Var);
    }

    public void u(bq9 bq9Var, StringBuilder sb) {
        Iterator it = bq9Var.i.iterator();
        boolean z = true;
        while (it.hasNext()) {
            qp9 qp9Var = (qp9) it.next();
            if (qp9Var instanceof bq9) {
                u((bq9) qp9Var, sb);
            } else if (qp9Var instanceof eq9) {
                sb.append(i0(((eq9) qp9Var).c, z, !it.hasNext()));
            }
            z = false;
        }
    }

    public oq9 z(qp9 qp9Var) {
        oq9 oq9Var = new oq9();
        l0(oq9Var, ip9.b());
        A(qp9Var, oq9Var);
        return oq9Var;
    }

    public qq9(e6 e6Var, vz vzVar, uy uyVar) {
        this.a = e6Var;
        this.b = vzVar;
        this.c = uyVar;
        this.f = new kab(new u09(this, 0));
    }

    public qq9(kotlinx.coroutines.CoroutineScope ec3Var) {
        this.a = ec3Var;
        this.b = new HashMap();
        this.c = new bs7();
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = m1f.a(0L);
        this.d = v0bVarA;
        this.e = xn0.b(v0bVarA);
        this.f = new mk4(1);
    }

    public /* synthetic */ qq9(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.f = obj6;
    }

    public qq9(Canvas canvas) {
        this.a = canvas;
    }
}
