package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProcessingUtil;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.common.b;
import com.google.android.libraries.places.api.internal.inject.hilt.root._PlacesSdkRoot_Info;
import com.pickle.client.platform.media.VideoTranscodeException;
import io.jsonwebtoken.JwtParser;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class aj5 implements jd3, me3, ks5, hk4, j18 {
    public static volatile tzd O1;
    public static volatile ste P1;
    public final /* synthetic */ int a;
    public static final lr0 b = new lr0(-1.0f, -1.0f);
    public static final lr0 c = new lr0(0.0f, -1.0f);
    public static final lr0 d = new lr0(1.0f, -1.0f);
    public static final lr0 e = new lr0(-1.0f, 0.0f);
    public static final lr0 f = new lr0(0.0f, 0.0f);
    public static final lr0 g = new lr0(1.0f, 0.0f);
    public static final lr0 X = new lr0(-1.0f, 1.0f);
    public static final lr0 Y = new lr0(0.0f, 1.0f);
    public static final lr0 Z = new lr0(1.0f, 1.0f);
    public static final kr0 y1 = new kr0(-1.0f);
    public static final kr0 z1 = new kr0(0.0f);
    public static final kr0 A1 = new kr0(1.0f);
    public static final jr0 B1 = new jr0(-1.0f);
    public static final jr0 C1 = new jr0(0.0f);
    public static final jr0 D1 = new jr0(1.0f);
    public static final aj5 E1 = new aj5(2);
    public static final /* synthetic */ aj5 F1 = new aj5(3);
    public static final aj5 G1 = new aj5(4);
    public static final aj5 H1 = new aj5(6);
    public static final aj5 I1 = new aj5(7);
    public static final aj5 J1 = new aj5(8);
    public static final aj5 K1 = new aj5(9);
    public static final aj5 L1 = new aj5(10);
    public static final aj5 M1 = new aj5(11);
    public static final aj5 N1 = new aj5(12);

    public aj5() {
        this.a = 22;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static k52 j(gi0 gi0Var, double d2) {
        long jB = c52.B(gi0Var, "surfaceCard", gt2.e, rdc.a());
        double d3 = ((28 & 4) != 0 ? 14.15625d : 0.0d) * d2;
        double d4 = 15.0d * d2;
        return new k52(j52.c, d2, d3, m35.c, at2.k(Double.valueOf(d4), Double.valueOf(d4), Double.valueOf(d3)), 14.0d, jB, null, null);
    }

    public static long l(iob iobVar, hob hobVar, long j) {
        long jA = zb5.a(iobVar.a, j);
        if (hobVar == null) {
            return jA;
        }
        return gt2.c(gt2.d(jA) < 1.0f ? gt2.d(jA) : 1.0f, zb5.a(hobVar, j));
    }

    public static long m(iob iobVar, hob hobVar, long j) {
        if (hobVar != null) {
            return xqe.j(l(iobVar, hobVar, j)) > 0.5f ? gt2.b : gt2.e;
        }
        hob hobVar2 = iobVar.c;
        androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
        return zb5.a(hobVar2, rdc.b(gt2.b, gt2.e));
    }

    public static Modifier n(Modifier modifier, iob iobVar, gi0 gi0Var, fk5 fk5Var, hob hobVar, long j, wb5 wb5Var, boolean z) {
        wb5 wb5Var2 = wb5Var;
        modifier.getClass();
        gi0Var.getClass();
        long jL = l(iobVar, hobVar, j);
        String str = iobVar.b;
        List list = str != null ? (List) ((LinkedHashMap) gi0Var.g).get(str) : null;
        boolean z2 = gt2.d(jL) == 1.0f;
        if (list != null && !list.isEmpty()) {
            modifier = kde.d(modifier, new uia(z2, zs2.g0(list, 4), fk5Var, j, 1.0f));
        }
        Modifier modifierD = fzc.d(modifier, jL, fk5Var.a());
        if (wb5Var2 == null) {
            return modifierD;
        }
        if (!wb5Var2.c || !iobVar.d || !z) {
            wb5Var2 = null;
        }
        return wb5Var2 == null ? modifierD : jre.h(modifierD, wb5Var2.a, fk5Var, m(iobVar, hobVar, j));
    }

    public static final tzd u(Context context) {
        tzd tzdVar = O1;
        if (tzdVar != null) {
            return tzdVar;
        }
        aj5 aj5Var = N1;
        synchronized (aj5Var) {
            tzd tzdVar2 = O1;
            if (tzdVar2 != null) {
                return tzdVar2;
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            bte bteVar = new bte(applicationContext);
            if (P1 == null) {
                synchronized (aj5Var) {
                    if (P1 == null) {
                        try {
                            Object obj = _PlacesSdkRoot_Info.class.getField("SDK_ROOT_CLASS_NAME").get(null);
                            obj.getClass();
                            Method declaredMethod = Class.forName(v((String) obj)).getDeclaredMethod("builder", null);
                            declaredMethod.getClass();
                            declaredMethod.setAccessible(true);
                            Object objInvoke = declaredMethod.invoke(null, null);
                            objInvoke.getClass();
                            P1 = (ste) objInvoke;
                        } catch (Exception e2) {
                            throw new IllegalStateException("Failed to reflectively load the Hilt root from compiled defaults: ", e2);
                        }
                    }
                }
            }
            tzd tzdVar3 = new tzd(bteVar);
            O1 = tzdVar3;
            return tzdVar3;
        }
    }

    public static final String v(String str) {
        int iS = d4b.S(str, JwtParser.SEPARATOR_CHAR, 0, 6);
        if (iS == -1) {
            return "Hilt_".concat(str);
        }
        String strSubstring = str.substring(0, iS);
        String strSubstring2 = str.substring(iS + 1);
        return je3.l(new StringBuilder(strSubstring.length() + 6 + strSubstring2.length()), strSubstring, ".Hilt_", strSubstring2);
    }

    @Override // defpackage.ks5
    public void b(int i, pu3 pu3Var, td1 td1Var) {
        pu3Var.getClass();
    }

    @Override // defpackage.jd3
    public Object d(Object obj) {
        ((ResponseBody) obj).close();
        return kxb.a;
    }

    public void e(Drawable drawable, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(257732500);
        int i2 = (f95Var.i(drawable) ? 4 : 2) | i;
        if (f95Var.V(i2 & 1, (i2 & 3) != 2)) {
            Modifier modifierL = doa.l(dl7.b, cc3.e);
            boolean zI = f95Var.i(drawable);
            Object objS = f95Var.S();
            if (zI || objS == h23.a) {
                objS = new c2a(drawable, 19);
                f95Var.o0(objS);
            }
            sx0.a(kde.c(modifierL, (Function1) objS), f95Var, 0);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ud5(this, drawable, i, 26);
        }
    }

    public void g(final Icon icon, Composer composer, final int i) {
        c69 c69VarU;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var;
        f95 f95Var = (f95) composer;
        f95Var.g0(2116504409);
        int i2 = (f95Var.i(icon) ? 4 : 2) | i;
        final int i3 = 0;
        final int i4 = 1;
        if (f95Var.V(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) f95Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = f95Var.g(icon) | f95Var.g(context);
            Object objS = f95Var.S();
            if (zG || objS == h23.a) {
                objS = icon.loadDrawable(context);
                f95Var.o0(objS);
            }
            Drawable drawable = (Drawable) objS;
            if (drawable == null) {
                c69VarU = f95Var.u();
                if (c69VarU == null) {
                    return;
                } else {
                    q75Var = new q75(this, icon, i, i3) { // from class: chb
                        public final /* synthetic */ int a;
                        public final /* synthetic */ aj5 b;
                        public final /* synthetic */ Icon c;

                        {
                            this.a = i3;
                            this.b = this;
                        }

                        @Override // defpackage.q75
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.a;
                            kxb kxbVar = kxb.a;
                            Icon icon2 = this.c;
                            aj5 aj5Var = this.b;
                            Composer composer2 = (Composer) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    aj5Var.g(icon2, composer2, j6f.c(49));
                                    break;
                                default:
                                    aj5Var.g(icon2, composer2, j6f.c(49));
                                    break;
                            }
                            return kxbVar;
                        }
                    };
                }
            } else {
                e(drawable, f95Var, 48);
            }
            c69VarU.d = q75Var;
        }
        f95Var.Y();
        c69VarU = f95Var.u();
        if (c69VarU != null) {
            q75Var = new q75(this, icon, i, i4) { // from class: chb
                public final /* synthetic */ int a;
                public final /* synthetic */ aj5 b;
                public final /* synthetic */ Icon c;

                {
                    this.a = i4;
                    this.b = this;
                }

                @Override // defpackage.q75
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.a;
                    kxb kxbVar = kxb.a;
                    Icon icon2 = this.c;
                    aj5 aj5Var = this.b;
                    Composer composer2 = (Composer) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            aj5Var.g(icon2, composer2, j6f.c(49));
                            break;
                        default:
                            aj5Var.g(icon2, composer2, j6f.c(49));
                            break;
                    }
                    return kxbVar;
                }
            };
            c69VarU.d = q75Var;
        }
    }

    public Object h(Object obj) throws Throwable {
        UnsupportedOperationException unsupportedOperationException;
        Throwable th;
        Bitmap bitmapCreateBitmap;
        ni0 ni0Var = (ni0) obj;
        int i = ni0Var.c;
        Object obj2 = ni0Var.a;
        int i2 = ni0Var.f;
        fz5 fz5Var = null;
        try {
            try {
                if (i == 35) {
                    zp5 zp5Var = (zp5) obj2;
                    boolean z = i2 % 180 != 0;
                    fz5 fz5Var2 = new fz5(m9d.p(z ? zp5Var.getHeight() : zp5Var.getWidth(), z ? zp5Var.getWidth() : zp5Var.getHeight(), 1, 2));
                    try {
                        jo5 jo5VarD = ImageProcessingUtil.d(zp5Var, fz5Var2, ByteBuffer.allocateDirect(zp5Var.getWidth() * zp5Var.getHeight() * 4), i2, false);
                        zp5Var.close();
                        if (jo5VarD == null) {
                            throw new ImageCaptureException(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapCreateBitmap = dbd.f(jo5VarD);
                        jo5VarD.close();
                        fz5Var = fz5Var2;
                    } catch (UnsupportedOperationException e2) {
                        unsupportedOperationException = e2;
                        throw new ImageCaptureException(0, "Can't convert " + (i == 35 ? "YUV" : "JPEG") + " to bitmap", unsupportedOperationException);
                    } catch (Throwable th2) {
                        th = th2;
                        fz5Var = fz5Var2;
                        if (fz5Var == null) {
                            throw th;
                        }
                        fz5Var.close();
                        throw th;
                    }
                } else {
                    if (i != 256 && i != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + i);
                    }
                    zp5 zp5Var2 = (zp5) obj2;
                    Bitmap bitmapF = dbd.f(zp5Var2);
                    zp5Var2.close();
                    Matrix matrix = new Matrix();
                    matrix.postRotate(i2);
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapF, 0, 0, bitmapF.getWidth(), bitmapF.getHeight(), matrix, true);
                }
                if (fz5Var != null) {
                    fz5Var.close();
                }
                return bitmapCreateBitmap;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnsupportedOperationException e3) {
            unsupportedOperationException = e3;
        }
    }

    @Override // defpackage.hk4
    public boolean i(Object obj, File file, g78 g78Var) throws Throwable {
        try {
            p31.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e2);
            return false;
        }
    }

    public ibe k(b bVar) {
        String str = bVar.p;
        if (str != null) {
            int i = 1;
            int i2 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new s10(i2);
                case "application/x-icy":
                    return new jn5();
                case "application/id3":
                    return new nn5(null);
                case "application/x-emsg":
                    return new s10(i);
                case "application/x-scte35":
                    return new wxa();
            }
        }
        in3.n(ig0.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public Object p(Context context, File file, m4c m4cVar, File file2, Function1 function1, mc3 mc3Var) {
        b7c b7cVar;
        Context context2;
        Function1 function2;
        m4c m4cVar2;
        File file3;
        File file4 = file;
        if (mc3Var instanceof b7c) {
            b7cVar = (b7c) mc3Var;
            int i = b7cVar.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                b7cVar.Y = i - Integer.MIN_VALUE;
            } else {
                b7cVar = new b7c(this, mc3Var);
            }
        } else {
            b7cVar = new b7c(this, mc3Var);
        }
        b7c b7cVar2 = b7cVar;
        Object objG = b7cVar2.g;
        int i2 = b7cVar2.Y;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        Object obj = af3.a;
        if (i2 == 0) {
            ac5.d(objG);
            as3 as3Var = j54.a;
            p0b p0bVar = new p0b(file4, m4cVar, lc3Var, 4);
            b7cVar2.a = context;
            b7cVar2.b = file4;
            b7cVar2.c = m4cVar;
            b7cVar2.d = file2;
            b7cVar2.e = function1;
            b7cVar2.Y = 1;
            objG = qce.g(as3Var, p0bVar, b7cVar2);
            if (objG != obj) {
                context2 = context;
                function2 = function1;
                m4cVar2 = m4cVar;
                file3 = file2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            File file5 = b7cVar2.f;
            ac5.d(objG);
            return file5;
        }
        Function1 function3 = b7cVar2.e;
        file3 = b7cVar2.d;
        m4c m4cVar3 = b7cVar2.c;
        File file6 = b7cVar2.b;
        Context context3 = b7cVar2.a;
        ac5.d(objG);
        function2 = function3;
        m4cVar2 = m4cVar3;
        file4 = file6;
        context2 = context3;
        a7c a7cVar = (a7c) objG;
        if (x16.d(a7cVar, y6c.a)) {
            return null;
        }
        if (!(a7cVar instanceof z6c)) {
            d21.g();
            return null;
        }
        File file7 = new File(file3, "normalized-" + UUID.randomUUID() + ".mp4");
        b7cVar2.a = null;
        b7cVar2.b = null;
        b7cVar2.c = null;
        b7cVar2.d = null;
        b7cVar2.e = null;
        b7cVar2.f = file7;
        b7cVar2.Y = 2;
        return s(context2, file4, file7, (z6c) a7cVar, m4cVar2, function2, b7cVar2) == obj ? obj : file7;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0065->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public Object q(List list, lm3 lm3Var, mc3 mc3Var) throws Throwable {
        rl3 rl3Var;
        List list2;
        Iterator it;
        z79 z79Var;
        Throwable th;
        Function1 function1;
        if (mc3Var instanceof rl3) {
            rl3Var = (rl3) mc3Var;
            int i = rl3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                rl3Var.e = i - Integer.MIN_VALUE;
            } else {
                rl3Var = new rl3(this, mc3Var);
            }
        } else {
            rl3Var = new rl3(this, mc3Var);
        }
        Object obj = rl3Var.c;
        int i2 = rl3Var.e;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        Object obj2 = af3.a;
        if (i2 == 0) {
            ac5.d(obj);
            ArrayList arrayList = new ArrayList();
            vr vrVar = new vr(list, arrayList, lc3Var, 4);
            rl3Var.a = arrayList;
            rl3Var.e = 1;
            if (lm3Var.a(vrVar, rl3Var) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 == 1) {
            list2 = (List) rl3Var.a;
            ac5.d(obj);
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = rl3Var.b;
            z79Var = (z79) rl3Var.a;
            try {
                ac5.d(obj);
            } catch (Throwable th2) {
                Object obj3 = z79Var.a;
                if (obj3 == null) {
                    z79Var.a = th2;
                } else {
                    a5f.b((Throwable) obj3, th2);
                }
            }
        }
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            rl3Var.a = z79Var;
            rl3Var.b = it;
            rl3Var.e = 2;
            if (function1.invoke(rl3Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) z79Var.a;
        if (th == null) {
            return kxb.a;
        }
        throw th;
        z79 z79Var2 = new z79();
        it = list2.iterator();
        z79Var = z79Var2;
        while (it.hasNext()) {
            function1 = (Function1) it.next();
            rl3Var.a = z79Var;
            rl3Var.b = it;
            rl3Var.e = 2;
            if (function1.invoke(rl3Var) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) z79Var.a;
        if (th == null) {
            return kxb.a;
        }
        throw th;
    }

    public boolean r(b bVar) {
        String str = bVar.p;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object s(Context context, File file, File file2, z6c z6cVar, m4c m4cVar, Function1 function1, mc3 mc3Var) throws VideoTranscodeException {
        c7c c7cVar;
        File file3;
        Function1 function2;
        m4c m4cVar2 = m4cVar;
        if (mc3Var instanceof c7c) {
            c7cVar = (c7c) mc3Var;
            int i = c7cVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7cVar.f = i - Integer.MIN_VALUE;
            } else {
                c7cVar = new c7c(this, mc3Var);
            }
        } else {
            c7cVar = new c7c(this, mc3Var);
        }
        Object obj = c7cVar.d;
        int i2 = c7cVar.f;
        if (i2 == 0) {
            ac5.d(obj);
            file2.delete();
            double d2 = z6cVar.d;
            double d3 = z6cVar.c;
            y4c y4cVar = d2 > 0.01d + d3 ? new y4c(1.0d / d3, 1.0d / d2) : null;
            ArrayList arrayList = new ArrayList();
            if (y4cVar != null) {
                arrayList.add(new x55(y4cVar));
            }
            arrayList.add(or8.g(z6cVar.a, z6cVar.b, 2));
            mwa mwaVar = new mwa(false);
            mwaVar.c = 48000;
            List listJ = at2.j(mwaVar);
            sp3 sp3Var = new sp3(context);
            sp3Var.b = new u4c(z6cVar.e, -1, -1, 2.0f, -1, -1, -1);
            sp3Var.c = new zc0(m4cVar2.d * 1000, 0);
            sp3 sp3Var2 = new sp3(sp3Var);
            Uri uriFromFile = Uri.fromFile(file);
            int i3 = pe7.g;
            he7 he7Var = new he7();
            u05 u05Var = tr5.b;
            f99 f99Var = f99.e;
            List list = Collections.EMPTY_LIST;
            u05 u05Var2 = tr5.b;
            f99 f99Var2 = f99.e;
            ke7 ke7Var = new ke7();
            ne7 ne7Var = ne7.a;
            me7 me7Var = uriFromFile != null ? new me7(uriFromFile, null, null, list, f99Var2, -9223372036854775807L) : null;
            pe7 pe7Var = new pe7("", new je7(he7Var), me7Var, new le7(ke7Var), se7.C, ne7Var);
            me7 me7Var2 = me7Var;
            dg4 dg4Var = new dg4();
            dg4Var.a = pe7Var;
            dg4Var.d = me7Var2 == null ? -9223372036854775807L : m1c.I(me7Var2.e);
            dg4Var.e = -2147483647;
            dg4Var.f = lg4.c;
            dg4Var.g = e2f.z1;
            dg4Var.h = f99Var2;
            dg4Var.f = new lg4(listJ, arrayList);
            eg4 eg4Var = new eg4(dg4Var);
            as3 as3Var = j54.a;
            mh5 mh5Var = z77.a;
            file3 = file2;
            function2 = function1;
            aua auaVar = new aua(context, sp3Var2, function2, eg4Var, file3, (kotlin.coroutines.Continuation<Object>) null);
            c7cVar.a = file3;
            c7cVar.b = m4cVar2;
            c7cVar.c = function2;
            c7cVar.f = 1;
            Object objG = qce.g(mh5Var, auaVar, c7cVar);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Function1 function3 = c7cVar.c;
            m4cVar2 = c7cVar.b;
            File file4 = c7cVar.a;
            ac5.d(obj);
            function2 = function3;
            file3 = file4;
        }
        if (!xce.l(c7cVar.getContext())) {
            file3.delete();
            throw new CancellationException();
        }
        if (file3.length() <= m4cVar2.a) {
            function2.invoke(new Double(1.0d));
            return kxb.a;
        }
        file3.delete();
        throw new VideoTranscodeException(u6c.a);
    }

    @Override // defpackage.j18
    public Object t() {
        return new LinkedHashMap();
    }

    public String toString() {
        switch (this.a) {
            case 19:
                return "Empty";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ aj5(int i) {
        this.a = i;
    }

    @Override // defpackage.ks5
    public void a() {
    }

    @Override // defpackage.ks5
    public void c(pu3 pu3Var) {
    }
}
