package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.g;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public abstract class i4d {
    @androidx.compose.runtime.Composable
    public static final void a(pda pdaVar, WindowInsets windowInsets, Composer composer, int i) {
        pda pdaVar2;
        int systemBars;
        int displayCutout;
        WindowMetrics maximumWindowMetrics;
        WindowInsets windowInsets2;
        Insets insets;
        pdaVar.getClass();
        f95 f95Var = (f95) composer;
        f95Var.g0(-1791397169);
        int i2 = 4;
        int i3 = (f95Var.i(pdaVar) ? 4 : 2) | i | (f95Var.i(windowInsets) ? 32 : 16);
        if (f95Var.V(i3 & 1, (i3 & 19) != 18)) {
            an6 lifecycle = ((rn6) f95Var.k(a07.a)).getLifecycle();
            boolean i4 = f95Var.i(lifecycle) | f95Var.i(pdaVar);
            Object S = f95Var.S();
            t20 t20Var = null;
            boolean z = false;
            aj5 aj5Var = h23.a;
            Object obj = S;
            if (i4 || S == aj5Var) {
                p1 p1Var = new p1(lifecycle, pdaVar, z ? 1 : 0, 11);
                f95Var.o0(p1Var);
                obj = p1Var;
            }
            jee.f(pdaVar, lifecycle, (kotlin.jvm.functions.Function2<Object, Object, Object>) obj, f95Var);
            Context context = (Context) f95Var.k(AndroidCompositionLocals_androidKt.b);
            boolean g = f95Var.g((Configuration) f95Var.k(AndroidCompositionLocals_androidKt.a)) | f95Var.g(context) | f95Var.g(windowInsets);
            Object S2 = f95Var.S();
            if (g || S2 == aj5Var) {
                double d = context.getResources().getDisplayMetrics().density;
                if (Build.VERSION.SDK_INT >= 30) {
                    systemBars = WindowInsets.Type.systemBars();
                    displayCutout = WindowInsets.Type.displayCutout();
                    maximumWindowMetrics = ((WindowManager) context.getSystemService(WindowManager.class)).getMaximumWindowMetrics();
                    windowInsets2 = maximumWindowMetrics.getWindowInsets();
                    insets = windowInsets2.getInsets(systemBars | displayCutout);
                    insets.getClass();
                    t20Var = new t20(insets.top / d, insets.bottom / d);
                } else if (windowInsets != null) {
                    DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
                    t20Var = new t20(Math.max(windowInsets.getStableInsetTop(), displayCutout2 != null ? displayCutout2.getSafeInsetTop() : 0) / d, Math.max(windowInsets.getStableInsetBottom(), displayCutout2 != null ? displayCutout2.getSafeInsetBottom() : 0) / d);
                }
                f95Var.o0(t20Var);
                S2 = t20Var;
            }
            t20 t20Var2 = (t20) S2;
            double d2 = t20Var2 != null ? t20Var2.a : 0.0d;
            pdaVar2 = pdaVar;
            y77.a(rdc.a(), i5e.g(100202801, new g60(pdaVar2, (((d2 > 24.0d ? 8.0d : 0.0d) + d2) + 116.75d) - 20.0d, t20Var2, 1), f95Var), f95Var, 48);
        } else {
            pdaVar2 = pdaVar;
            f95Var.Y();
        }
        c69 u = f95Var.u();
        if (u != null) {
            u.d = new el1(pdaVar2, windowInsets, i, i2);
        }
    }

    public static final void b(n60 n60Var, t20 t20Var, Composer composer, int i) {
        mr7 mr7Var;
        Object obj;
        androidx.compose.runtime.MutableState<Object> lr7Var;
        Object obj2;
        Object obj3;
        androidx.compose.runtime.MutableState<Object> lr7Var2;
        boolean g;
        Object S;
        boolean f;
        Object S2;
        boolean g2;
        Object S3;
        boolean i2;
        Object S4;
        f95 f95Var = (f95) composer;
        f95Var.g0(-145235082);
        int i3 = (f95Var.i(n60Var) ? 4 : 2) | i | (f95Var.g(t20Var) ? 32 : 16);
        if (f95Var.V(i3 & 1, (i3 & 19) != 18)) {
            o10 o10Var = n60Var.a;
            aia aiaVar = n60Var.b;
            androidx.compose.runtime.MutableState<Object> f2 = xce.f(o10Var.l0.j, f95Var, 0);
            Context applicationContext = ((Context) f95Var.k(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            boolean g3 = f95Var.g(o10Var.j()) | f95Var.g(aiaVar);
            Object S5 = f95Var.S();
            Object obj4 = h23.a;
            if (g3 || S5 == obj4) {
                applicationContext.getClass();
                S5 = bk9.B(aiaVar, o10Var, applicationContext);
                f95Var.o0(S5);
            }
            iy5 iy5Var = (iy5) S5;
            boolean g4 = f95Var.g(aiaVar);
            Object S6 = f95Var.S();
            if (g4 || S6 == obj4) {
                S6 = m1f.a(0L);
                f95Var.o0(S6);
            }
            mr7 mr7Var2 = (mr7) S6;
            boolean g5 = f95Var.g(aiaVar);
            Object S7 = f95Var.S();
            if (g5 || S7 == obj4) {
                S7 = m1f.a(twa.b);
                f95Var.o0(S7);
            }
            mr7 mr7Var3 = (mr7) S7;
            boolean g6 = f95Var.g(aiaVar);
            Object S8 = f95Var.S();
            if (g6 || S8 == obj4) {
                S8 = new dw9(o10Var.l0, o10Var.n0, aiaVar.d.s.b, null, mr7Var2, mr7Var3, o10Var.T0.b, w16.B1.a(), 280);
                mr7Var = mr7Var2;
                f95Var.o0(S8);
            } else {
                mr7Var = mr7Var2;
            }
            dw9 dw9Var = (dw9) S8;
            jz3 jz3Var = (jz3) f95Var.k(w33.h);
            Object S9 = f95Var.S();
            if (S9 == obj4) {
                S9 = j.f(null);
                f95Var.o0(S9);
            }
            androidx.compose.runtime.MutableState<Object> lr7Var3 = (androidx.compose.runtime.MutableState<Object>) S9;
            qw5 qw5Var = (qw5) lr7Var3.getValue();
            if (qw5Var != null) {
                long j = qw5Var.a;
                obj = obj4;
                double c = jz3Var.c();
                lr7Var = f2;
                obj2 = new s60(t20Var.a, t20Var.b, ((int) (j >> 32)) / c, ((int) (j & 4294967295L)) / c);
            } else {
                obj = obj4;
                lr7Var = f2;
                obj2 = null;
            }
            androidx.compose.runtime.MutableState<Object> g7 = j.g(obj2, f95Var);
            boolean g8 = f95Var.g(aiaVar);
            Object S10 = f95Var.S();
            if (g8) {
                obj3 = obj;
            } else {
                obj3 = obj;
                if (S10 != obj3) {
                    lr7Var2 = lr7Var;
                    Map map = (Map) S10;
                    g = f95Var.g(aiaVar);
                    S = f95Var.S();
                    if (!g || S == obj3) {
                        int i4 = 6;
                        Function1 function1 = null;
                        S = bb7.m(aiaVar.h, bb7.j(new vb8("session.call_minimized_bar", new g16(new t6(20), function1, i4)), new vb8("device.assistant_session", new g16(new t6(21), function1, i4))));
                        f95Var.o0(S);
                    }
                    Map map2 = (Map) S;
                    f = f95Var.f(((Number) xce.f(o10Var.D, f95Var, 0).getValue()).longValue());
                    S2 = f95Var.S();
                    if (!f || S2 == obj3) {
                        S2 = Double.valueOf(o10Var.h());
                        f95Var.o0(S2);
                    }
                    double doubleValue = ((Number) S2).doubleValue();
                    g gVar = iz5.a;
                    fy5 a = fy5.a((fy5) f95Var.k(gVar), null, null, null, false, false, false, null, null, map, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, doubleValue, 0.0d, o10Var.T0, false, bk9.n, 738196479);
                    g2 = f95Var.g(obj2) | f95Var.i(mr7Var3);
                    S3 = f95Var.S();
                    if (!g2 || S3 == obj3) {
                        S3 = new m6(obj2, mr7Var3, null, 9);
                        f95Var.o0(S3);
                    }
                    jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) S3, f95Var, obj2);
                    i2 = f95Var.i(aiaVar) | f95Var.i(mr7Var) | f95Var.i(mr7Var3) | f95Var.i(o10Var);
                    S4 = f95Var.S();
                    if (!i2 || S4 == obj3) {
                        S4 = new m60(aiaVar, mr7Var, mr7Var3, o10Var, (kotlin.coroutines.Continuation<Object>) null);
                        f95Var.o0(S4);
                    }
                    jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) S4, f95Var, aiaVar);
                    vxe.b(new jy8[]{a16.d.a(dw9Var), gVar.a(a), iz5.c.a(iz5.g(a)), nz9.a.a(aiaVar)}, i5e.g(-1944147914, new e60(lr7Var3, obj2, iy5Var, map2, o10Var, lr7Var2, 0), f95Var), f95Var, 48);
                }
            }
            lr7Var2 = lr7Var;
            S10 = bb7.m(o10Var.v1, bb7.j(new vb8("device.screen_width", d(g7, new gz(7))), new vb8("device.screen_height", d(g7, new gz(8))), new vb8("device.safe_area_top", d(g7, new gz(9))), new vb8("device.safe_area_bottom", d(g7, new gz(10)))));
            f95Var.o0(S10);
            Map map3 = (Map) S10;
            g = f95Var.g(aiaVar);
            S = f95Var.S();
            if (!g) {
            }
            int i42 = 6;
            Function1 function12 = null;
            S = bb7.m(aiaVar.h, bb7.j(new vb8("session.call_minimized_bar", new g16(new t6(20), function12, i42)), new vb8("device.assistant_session", new g16(new t6(21), function12, i42))));
            f95Var.o0(S);
            Map map22 = (Map) S;
            f = f95Var.f(((Number) xce.f(o10Var.D, f95Var, 0).getValue()).longValue());
            S2 = f95Var.S();
            if (!f) {
            }
            S2 = Double.valueOf(o10Var.h());
            f95Var.o0(S2);
            double doubleValue2 = ((Number) S2).doubleValue();
            g gVar2 = iz5.a;
            fy5 a2 = fy5.a((fy5) f95Var.k(gVar2), null, null, null, false, false, false, null, null, map3, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, doubleValue2, 0.0d, o10Var.T0, false, bk9.n, 738196479);
            g2 = f95Var.g(obj2) | f95Var.i(mr7Var3);
            S3 = f95Var.S();
            if (!g2) {
            }
            S3 = new m6(obj2, mr7Var3, null, 9);
            f95Var.o0(S3);
            jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) S3, f95Var, obj2);
            i2 = f95Var.i(aiaVar) | f95Var.i(mr7Var) | f95Var.i(mr7Var3) | f95Var.i(o10Var);
            S4 = f95Var.S();
            if (!i2) {
            }
            S4 = new m60(aiaVar, mr7Var, mr7Var3, o10Var, (kotlin.coroutines.Continuation<Object>) null);
            f95Var.o0(S4);
            jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) S4, f95Var, aiaVar);
            vxe.b(new jy8[]{a16.d.a(dw9Var), gVar2.a(a2), iz5.c.a(iz5.g(a2)), nz9.a.a(aiaVar)}, i5e.g(-1944147914, new e60(lr7Var3, obj2, iy5Var, map22, o10Var, lr7Var2, 0), f95Var), f95Var, 48);
        } else {
            f95Var.Y();
        }
        c69 u = f95Var.u();
        if (u != null) {
            u.d = new el1(n60Var, t20Var, i, 3);
        }
    }

    public static final void c(mr7 mr7Var, Set set) {
        Object value;
        do {
            value = mr7Var.getValue();
        } while (!mr7Var.a(value, ((twa) value).a(set)));
    }

    public static final g16 d(androidx.compose.runtime.MutableState<Object> lr7Var, Function1 function1) {
        return new g16(new f60(lr7Var, function1), (Function1) null, 6);
    }

    public static final void e(final by5 by5Var, final Modifier modifier, Composer composer, final int i) {
        c69 u;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var;
        js6 js6Var = by5Var.a;
        f95 f95Var = (f95) composer;
        f95Var.g0(-21919424);
        int i2 = 2;
        int i3 = (f95Var.i(by5Var) ? 4 : 2) | i | (f95Var.g(modifier) ? 32 : 16);
        int i4 = 18;
        final int i5 = 0;
        final int i6 = 1;
        if (f95Var.V(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.runtime.MutableState<Object> f = xce.f(js6Var.k, f95Var, 0);
            androidx.compose.runtime.MutableState<Object> f2 = xce.f(js6Var.i, f95Var, 0);
            Object obj = (g17) f.getValue();
            if (obj == null) {
                u = f95Var.u();
                if (u != null) {
                    q75Var = new q75(by5Var, modifier, i, i5) { // from class: tg1
                        public final /* synthetic */ int a;
                        public final /* synthetic */ by5 b;
                        public final /* synthetic */ Modifier c;

                        {
                            this.a = i5;
                        }

                        @Override // defpackage.q75
                        public final Object invoke(Object obj2, Object obj3) {
                            int i7 = this.a;
                            kxb kxbVar = kxb.a;
                            Modifier modifier2 = this.c;
                            by5 by5Var2 = this.b;
                            Composer composer2 = (Composer) obj2;
                            ((Integer) obj3).getClass();
                            switch (i7) {
                                case 0:
                                    i4d.e(by5Var2, modifier2, composer2, j6f.c(9));
                                    break;
                                default:
                                    i4d.e(by5Var2, modifier2, composer2, j6f.c(9));
                                    break;
                            }
                            return kxbVar;
                        }
                    };
                    u.d = q75Var;
                }
                return;
            }
            Object S = f95Var.S();
            Object obj2 = h23.a;
            if (S == obj2) {
                S = new wlb[1];
                f95Var.o0(S);
            }
            Object obj3 = (wlb[]) S;
            Modifier e = modifier.e(doa.c);
            boolean i7 = f95Var.i(by5Var) | f95Var.i(obj3);
            Object S2 = f95Var.S();
            int i8 = 17;
            if (i7 || S2 == obj2) {
                S2 = new o1(i8, by5Var, obj3);
                f95Var.o0(S2);
            }
            Function1 function1 = (Function1) S2;
            boolean g = f95Var.g(f2);
            Object S3 = f95Var.S();
            if (g || S3 == obj2) {
                S3 = new iu0(f2, i2);
                f95Var.o0(S3);
            }
            f93.a(function1, e, (Function1) S3, f95Var, 0, 0);
            boolean i9 = f95Var.i(obj3) | f95Var.i(obj);
            Object S4 = f95Var.S();
            if (i9 || S4 == obj2) {
                S4 = new o1(i4, obj3, obj);
                f95Var.o0(S4);
            }
            jee.c(obj, (Function1) S4, f95Var);
            boolean i10 = f95Var.i(obj3);
            Object S5 = f95Var.S();
            if (i10 || S5 == obj2) {
                S5 = new y1(obj3, i8);
                f95Var.o0(S5);
            }
            jee.c(kxb.a, (Function1) S5, f95Var);
        } else {
            f95Var.Y();
        }
        u = f95Var.u();
        if (u != null) {
            q75Var = new q75(by5Var, modifier, i, i6) { // from class: tg1
                public final /* synthetic */ int a;
                public final /* synthetic */ by5 b;
                public final /* synthetic */ Modifier c;

                {
                    this.a = i6;
                }

                @Override // defpackage.q75
                public final Object invoke(Object obj22, Object obj32) {
                    int i72 = this.a;
                    kxb kxbVar = kxb.a;
                    Modifier modifier2 = this.c;
                    by5 by5Var2 = this.b;
                    Composer composer2 = (Composer) obj22;
                    ((Integer) obj32).getClass();
                    switch (i72) {
                        case 0:
                            i4d.e(by5Var2, modifier2, composer2, j6f.c(9));
                            break;
                        default:
                            i4d.e(by5Var2, modifier2, composer2, j6f.c(9));
                            break;
                    }
                    return kxbVar;
                }
            };
            u.d = q75Var;
        }
    }

    public static void f(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void g(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = j & 576460752303423487L;
        jArr2[1] = ((j >>> 59) ^ (j2 << 5)) & 576460752303423487L;
        jArr2[2] = ((j2 >>> 54) ^ (j3 << 10)) & 576460752303423487L;
        jArr2[3] = (j3 >>> 49) ^ (j4 << 15);
    }

    public static void h(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        g(jArr, jArr4);
        g(jArr2, jArr5);
        long[] jArr6 = new long[8];
        i(jArr6, jArr4[0], jArr5[0], jArr3, 0);
        i(jArr6, jArr4[1], jArr5[1], jArr3, 1);
        i(jArr6, jArr4[2], jArr5[2], jArr3, 2);
        i(jArr6, jArr4[3], jArr5[3], jArr3, 3);
        for (int i = 5; i > 0; i--) {
            jArr3[i] = jArr3[i] ^ jArr3[i - 1];
        }
        i(jArr6, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        i(jArr6, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i2 = 7; i2 > 1; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 2];
        }
        long j = jArr4[0] ^ jArr4[2];
        long j2 = jArr4[1] ^ jArr4[3];
        long j3 = jArr5[0] ^ jArr5[2];
        long j4 = jArr5[3] ^ jArr5[1];
        i(jArr6, j ^ j2, j3 ^ j4, jArr3, 3);
        long[] jArr7 = new long[3];
        i(jArr6, j, j3, jArr7, 0);
        i(jArr6, j2, j4, jArr7, 1);
        long j5 = jArr7[0];
        long j6 = jArr7[1];
        long j7 = jArr7[2];
        long j8 = jArr3[2] ^ j5;
        jArr3[2] = j8;
        long j9 = jArr3[3] ^ (j5 ^ j6);
        jArr3[3] = j9;
        long j10 = jArr3[4] ^ (j6 ^ j7);
        jArr3[4] = j10;
        long j11 = jArr3[5] ^ j7;
        jArr3[5] = j11;
        long j12 = jArr3[0];
        long j13 = jArr3[1];
        long j14 = jArr3[6];
        long j15 = jArr3[7];
        jArr3[0] = j12 ^ (j13 << 59);
        jArr3[1] = (j13 >>> 5) ^ (j8 << 54);
        jArr3[2] = (j8 >>> 10) ^ (j9 << 49);
        jArr3[3] = (j9 >>> 15) ^ (j10 << 44);
        jArr3[4] = (j10 >>> 20) ^ (j11 << 39);
        jArr3[5] = (j11 >>> 25) ^ (j14 << 34);
        jArr3[6] = (j14 >>> 30) ^ (j15 << 29);
        jArr3[7] = j15 >>> 35;
    }

    public static void i(long[] jArr, long j, long j2, long[] jArr2, int i) {
        jArr[1] = j2;
        long j3 = j2 << 1;
        jArr[2] = j3;
        long j4 = j3 ^ j2;
        jArr[3] = j4;
        long j5 = j2 << 2;
        jArr[4] = j5;
        jArr[5] = j5 ^ j2;
        long j6 = j4 << 1;
        jArr[6] = j6;
        jArr[7] = j6 ^ j2;
        int i2 = (int) j;
        long j7 = (jArr[(i2 >>> 3) & 7] << 3) ^ jArr[i2 & 7];
        long j8 = 0;
        int i3 = 54;
        do {
            int i4 = (int) (j >>> i3);
            long j9 = jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3);
            j7 ^= j9 << i3;
            j8 ^= j9 >>> (-i3);
            i3 -= 6;
        } while (i3 > 0);
        jArr2[i] = jArr2[i] ^ (576460752303423487L & j7);
        int i5 = i + 1;
        jArr2[i5] = jArr2[i5] ^ ((j7 >>> 59) ^ (j8 << 5));
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        h(jArr, jArr2, jArr4);
        k(jArr4, jArr3);
    }

    public static void k(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = j6 ^ (j8 >>> 31);
        long j10 = (j5 ^ ((j8 >>> 41) ^ (j8 << 33))) ^ (j7 >>> 31);
        long j11 = ((j4 ^ (j8 << 23)) ^ ((j7 >>> 41) ^ (j7 << 33))) ^ (j9 >>> 31);
        long j12 = j ^ (j10 << 23);
        long j13 = (j2 ^ (j9 << 23)) ^ ((j10 >>> 41) ^ (j10 << 33));
        long j14 = ((j3 ^ (j7 << 23)) ^ ((j9 >>> 41) ^ (j9 << 33))) ^ (j10 >>> 31);
        long j15 = j11 >>> 41;
        jArr2[0] = j12 ^ j15;
        jArr2[1] = (j15 << 10) ^ j13;
        jArr2[2] = j14;
        jArr2[3] = 2199023255551L & j11;
    }

    public static void l(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        p9e.b(4, jArr, jArr3);
        k(jArr3, jArr2);
    }

    public static void m(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        p9e.b(4, jArr, jArr3);
        while (true) {
            k(jArr3, jArr2);
            i--;
            if (i <= 0) {
                return;
            } else {
                p9e.b(4, jArr2, jArr3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Icon n(IconCompat iconCompat, Context context) {
        Icon createWithBitmap;
        String str;
        InputStream openInputStream;
        int i = iconCompat.a;
        switch (i) {
            case -1:
                return (Icon) iconCompat.b;
            case 0:
            default:
                in3.n("Unknown type");
                return null;
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.b);
                break;
            case 2:
                if (i == -1) {
                    str = ((Icon) iconCompat.b).getResPackage();
                } else {
                    if (i != 2) {
                        aw7.y(iconCompat, "called getResPackage() on ");
                        return null;
                    }
                    String str2 = iconCompat.j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) iconCompat.b).split(":", -1)[0] : iconCompat.j;
                }
                createWithBitmap = Icon.createWithResource(str, iconCompat.e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) iconCompat.b, iconCompat.e, iconCompat.f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) iconCompat.b);
                break;
            case 5:
                createWithBitmap = Icon.createWithAdaptiveBitmap((Bitmap) iconCompat.b);
                break;
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    createWithBitmap = j5.b(iconCompat.c());
                    break;
                } else {
                    if (context == null) {
                        lo3.h(iconCompat.c(), "Context is required to resolve the file uri of the icon: ");
                        return null;
                    }
                    Uri c = iconCompat.c();
                    String scheme = c.getScheme();
                    if ("content".equals(scheme) || "file".equals(scheme)) {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(c);
                        } catch (Exception e) {
                            Log.w("IconCompat", "Unable to load image from URI: " + c, e);
                            openInputStream = null;
                            if (openInputStream == null) {
                            }
                        }
                    } else {
                        try {
                            openInputStream = new FileInputStream(new File((String) iconCompat.b));
                        } catch (FileNotFoundException e2) {
                            Log.w("IconCompat", "Unable to load image from path: " + c, e2);
                            openInputStream = null;
                            if (openInputStream == null) {
                            }
                        }
                    }
                    if (openInputStream == null) {
                        aw7.v(iconCompat.c(), "Cannot load adaptive icon from uri: ");
                        return null;
                    }
                    createWithBitmap = Icon.createWithAdaptiveBitmap(BitmapFactory.decodeStream(openInputStream));
                    break;
                }
                break;
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.h;
        if (mode != IconCompat.k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }
}
