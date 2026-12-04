package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.Spatializer;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.google.crypto.tink.shaded.protobuf.n;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.zxing.FormatException;
import com.google.zxing.WriterException;
import java.io.File;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class v20 {
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;

    public v20(int i) {
        this.a = i;
        switch (i) {
            case 8:
                kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Boolean.FALSE);
                this.c = v0bVarA;
                this.d = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0bVarA);
                break;
            case 9:
                this.c = new Object();
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.b = true;
                break;
            case 17:
                this.c = new Object();
                this.d = new ArrayDeque();
                this.e = new AtomicReference();
                break;
            default:
                this.c = new float[16];
                this.d = new float[16];
                this.e = new w0();
                break;
        }
    }

    public static void d(mj7[][][] mj7VarArr, int i, mj7 mj7Var) {
        mj7[] mj7VarArr2 = mj7VarArr[i + mj7Var.d][mj7Var.c];
        rk7 rk7Var = mj7Var.a;
        int iOrdinal = rk7Var.ordinal();
        char c = 2;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                c = 1;
            } else if (iOrdinal == 4) {
                c = 3;
            } else {
                if (iOrdinal != 6) {
                    aw7.y(rk7Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        mj7 mj7Var2 = mj7VarArr2[c];
        if (mj7Var2 == null || mj7Var2.f > mj7Var.f) {
            mj7VarArr2[c] = mj7Var;
        }
    }

    public static boolean j(rk7 rk7Var, char c) {
        int iOrdinal = rk7Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if ((c < '`' ? gk4.a[c] : -1) == -1) {
                    return false;
                }
            } else if (iOrdinal != 4) {
                if (iOrdinal != 6) {
                    return false;
                }
                return gk4.b(String.valueOf(c));
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static void l(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        float f3 = fArr2[10] / fSqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3;
    }

    public static d4c s(int i) {
        int iB = je3.B(i);
        if (iB != 0) {
            return iB != 1 ? d4c.c(40) : d4c.c(26);
        }
        return d4c.c(9);
    }

    public void A() {
        if (((v35) this.e) == null) {
            return;
        }
        int i = je3.C(8)[((v35) this.e).b];
        dt0 dt0Var = (dt0) this.c;
        int i2 = dt0Var.b;
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (mg1.a(i, i3, i4)) {
                    dt0Var.b(i4, i3);
                }
            }
        }
    }

    public void B() {
        if (this.b) {
            ((tcb) this.e).f(new b2(this, 5));
            this.b = false;
        }
    }

    public void C(Runnable runnable, Executor executor) {
        synchronized (this.c) {
            try {
                if (this.b) {
                    ((ArrayDeque) this.d).add(new k5f(runnable, executor));
                } else {
                    this.b = true;
                    E(runnable, executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void D() {
        synchronized (this.c) {
            try {
                if (((ArrayDeque) this.d).isEmpty()) {
                    this.b = false;
                    return;
                }
                k5f k5fVar = (k5f) ((ArrayDeque) this.d).remove();
                E(k5fVar.b, k5fVar.a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E(Runnable runnable, Executor executor) {
        try {
            executor.execute(new lod(this, false, runnable, 11));
        } catch (RejectedExecutionException unused) {
            D();
        }
    }

    public void a() {
        ((c54) this.e).c(this, false);
    }

    public void b(long j, String str) {
        g(str, String.valueOf(j));
    }

    public void c(String str, boolean z) {
        g(str, String.valueOf(z));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002f  */
    public void e(d4c d4cVar, mj7[][][] mj7VarArr, int i, mj7 mj7Var) {
        int i2;
        String str = (String) this.c;
        td4 td4Var = (td4) this.d;
        CharsetEncoder[] charsetEncoderArr = td4Var.a;
        int length = charsetEncoderArr.length;
        int i3 = td4Var.b;
        if (i3 >= 0) {
            char cCharAt = str.charAt(i);
            if (charsetEncoderArr[i3].canEncode("" + cCharAt)) {
                length = i3 + 1;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        int i4 = length;
        for (int i5 = i3; i5 < i4; i5++) {
            char cCharAt2 = str.charAt(i);
            if (charsetEncoderArr[i5].canEncode("" + cCharAt2)) {
                d(mj7VarArr, i, new mj7(this, rk7.BYTE, i, i5, 1, mj7Var, d4cVar));
            }
        }
        char cCharAt3 = str.charAt(i);
        rk7 rk7Var = rk7.KANJI;
        if (j(rk7Var, cCharAt3)) {
            d(mj7VarArr, i, new mj7(this, rk7Var, i, 0, 1, mj7Var, d4cVar));
        }
        int length2 = str.length();
        char cCharAt4 = str.charAt(i);
        rk7 rk7Var2 = rk7.ALPHANUMERIC;
        int i6 = 2;
        if (j(rk7Var2, cCharAt4)) {
            int i7 = i + 1;
            d(mj7VarArr, i, new mj7(this, rk7Var2, i, 0, (i7 >= length2 || !j(rk7Var2, str.charAt(i7))) ? 1 : 2, mj7Var, d4cVar));
        }
        char cCharAt5 = str.charAt(i);
        rk7 rk7Var3 = rk7.NUMERIC;
        if (j(rk7Var3, cCharAt5)) {
            int i8 = i + 1;
            if (i8 >= length2 || !j(rk7Var3, str.charAt(i8))) {
                i2 = 1;
            } else {
                int i9 = i + 2;
                if (i9 < length2 && j(rk7Var3, str.charAt(i9))) {
                    i6 = 3;
                }
                i2 = i6;
            }
            d(mj7VarArr, i, new mj7(this, rk7Var3, i, 0, i2, mj7Var, d4cVar));
        }
    }

    public void f(Object obj, String str) {
        aq5 aq5Var = new aq5(14);
        ((aq5) this.e).c = aq5Var;
        this.e = aq5Var;
        aq5Var.b = obj;
        aq5Var.d = str;
    }

    public void g(String str, String str2) {
        ul7 ul7Var = new ul7(14);
        ((aq5) this.e).c = ul7Var;
        this.e = ul7Var;
        ul7Var.b = str2;
        ul7Var.d = str;
    }

    public void h() {
        UiModeManager uiModeManager;
        int i;
        if (Build.VERSION.SDK_INT < 31 || (uiModeManager = (UiModeManager) this.d) == null) {
            return;
        }
        u20 u20Var = (u20) this.e;
        if (u20Var == null) {
            u20Var = u20.SYSTEM;
        }
        int iOrdinal = u20Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                i = 2;
                if (iOrdinal != 2) {
                    d21.g();
                    return;
                }
            }
        } else {
            i = 0;
        }
        uiModeManager.setApplicationNightMode(i);
    }

    public void i() {
        boolean z;
        androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
        u20 u20Var = (u20) this.e;
        if (u20Var == null) {
            u20Var = u20.SYSTEM;
        }
        int iOrdinal = u20Var.ordinal();
        if (iOrdinal != 0) {
            z = true;
            if (iOrdinal == 1) {
                z = false;
            } else if (iOrdinal != 2) {
                d21.g();
                return;
            }
        } else {
            z = this.b;
        }
        ((androidx.compose.runtime.MutableState<Object>) rdc.a).setValue(Boolean.valueOf(z));
    }

    public void k(boolean z) {
        d54 d54Var = (d54) this.e;
        synchronized (d54Var.X) {
            try {
                if (this.b) {
                    throw new IllegalStateException("editor is closed");
                }
                if (x16.d(((z44) this.c).g, this)) {
                    d54Var.a(this, z);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int m(int i, int i2, int i3) {
        boolean z = this.b;
        dt0 dt0Var = (dt0) this.c;
        return z ? dt0Var.d(i2, i) : dt0Var.d(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public aq5 o(d4c d4cVar) throws WriterException {
        int i;
        String str = (String) this.c;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((td4) this.d).a;
        mj7[][][] mj7VarArr = (mj7[][][]) Array.newInstance((Class<?>) mj7.class, length + 1, charsetEncoderArr.length, 4);
        e(d4cVar, mj7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    mj7 mj7Var = mj7VarArr[i2][i3][i4];
                    if (mj7Var != null && i2 < length) {
                        e(d4cVar, mj7VarArr, i2, mj7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                mj7 mj7Var2 = mj7VarArr[length][i8][i9];
                if (mj7Var2 != null && (i = mj7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new aq5(this, d4cVar, mj7VarArr[length][i5][i7]);
        }
        throw new WriterException(by8.m("Internal error: failed to encode \"", str, "\""));
    }

    public ne8 p(int i) {
        ne8 ne8Var;
        d54 d54Var = (d54) this.e;
        synchronized (d54Var.X) {
            if (this.b) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.d)[i] = true;
            Object obj = ((z44) this.c).d.get(i);
            a6f.G(d54Var.E1, (ne8) obj);
            ne8Var = (ne8) obj;
        }
        return ne8Var;
    }

    public void q(t65 t65Var) {
        kotlinx.coroutines.CompletableDeferred<Object> yy2Var = (kotlinx.coroutines.CompletableDeferred<Object>) this.e;
        if (yy2Var == null) {
            return;
        }
        this.e = null;
        ((kotlinx.coroutines.flow.MutableStateFlow<Object>) this.c).setValue(Boolean.FALSE);
        yy2Var.complete(t65Var);
    }

    public File r() {
        File file;
        synchronized (((c54) this.e)) {
            try {
                y44 y44Var = (y44) this.c;
                if (y44Var.f != this) {
                    throw new IllegalStateException();
                }
                if (!y44Var.e) {
                    ((boolean[]) this.d)[0] = true;
                }
                file = y44Var.d[0];
                ((c54) this.e).a.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public synchronized boolean t() {
        boolean z;
        boolean zBooleanValue;
        try {
            synchronized (this) {
                try {
                    if (!this.b) {
                        Boolean boolW = w();
                        this.d = boolW;
                        if (boolW == null) {
                            ((fo4) ((t6b) this.c)).a(new cp4(14));
                        }
                        this.b = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zBooleanValue;
        } catch (Throwable th2) {
            throw th2;
        }
        Boolean bool = (Boolean) this.d;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            cx4 cx4Var = ((FirebaseMessaging) this.e).a;
            cx4Var.a();
            ll3 ll3Var = (ll3) cx4Var.g.get();
            synchronized (ll3Var) {
                z = ll3Var.a;
            }
            zBooleanValue = z;
        }
        return zBooleanValue;
    }

    public String toString() {
        switch (this.a) {
            case 11:
                boolean z = this.b;
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append('{');
                String str = "";
                for (aq5 aq5Var = (aq5) ((aq5) this.d).c; aq5Var != null; aq5Var = (aq5) aq5Var.c) {
                    Object obj = aq5Var.b;
                    if ((aq5Var instanceof ul7) || obj != null || !z) {
                        sb.append(str);
                        String str2 = (String) aq5Var.d;
                        if (str2 != null) {
                            sb.append(str2);
                            sb.append('=');
                        }
                        if (obj == null || !obj.getClass().isArray()) {
                            sb.append(obj);
                        } else {
                            String strDeepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                        }
                        str = ", ";
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object u(v00 v00Var, mc3 mc3Var) {
        u65 u65Var;
        if (mc3Var instanceof u65) {
            u65Var = (u65) mc3Var;
            int i = u65Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                u65Var.c = i - Integer.MIN_VALUE;
            } else {
                u65Var = new u65(this, mc3Var);
            }
        } else {
            u65Var = new u65(this, mc3Var);
        }
        Object objInvoke = u65Var.a;
        int i2 = u65Var.c;
        Object obj = af3.a;
        if (i2 == 0) {
            ac5.d(objInvoke);
            u65Var.c = 1;
            objInvoke = v00Var.invoke(u65Var);
            if (objInvoke != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ac5.d(objInvoke);
                return objInvoke;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(objInvoke);
        if (!((Boolean) objInvoke).booleanValue()) {
            return p65.a;
        }
        if (!this.b) {
            return r65.a;
        }
        kotlinx.coroutines.CompletableDeferred<Object> yy2Var = (kotlinx.coroutines.CompletableDeferred<Object>) this.e;
        if (yy2Var != null) {
            yy2Var.complete(q65.a);
        }
        kotlinx.coroutines.CompletableDeferred<Object> yy2VarB = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null);
        this.e = yy2VarB;
        ((kotlinx.coroutines.flow.MutableStateFlow<Object>) this.c).setValue(Boolean.TRUE);
        u65Var.c = 2;
        Object objW = yy2VarB.await(u65Var);
        return objW == obj ? obj : objW;
    }

    public d4c z() throws FormatException {
        d4c d4cVar = (d4c) this.d;
        if (d4cVar != null) {
            return d4cVar;
        }
        int i = ((dt0) this.c).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return d4c.c(i2);
        }
        int i3 = i - 11;
        int iM = 0;
        int iM2 = 0;
        for (int i4 = 5; i4 >= 0; i4--) {
            for (int i5 = i - 9; i5 >= i3; i5--) {
                iM2 = m(i5, i4, iM2);
            }
        }
        d4c d4cVarB = d4c.b(iM2);
        if (d4cVarB != null && (d4cVarB.a * 4) + 17 == i) {
            this.d = d4cVarB;
            return d4cVarB;
        }
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                iM = m(i6, i7, iM);
            }
        }
        d4c d4cVarB2 = d4c.b(iM);
        if (d4cVarB2 == null || (d4cVarB2.a * 4) + 17 != i) {
            throw FormatException.a();
        }
        this.d = d4cVarB2;
        return d4cVarB2;
    }

    public v20(Context context, t8 t8Var) {
        u20 u20VarW;
        this.a = 0;
        t8Var.getClass();
        this.c = t8Var;
        this.d = (UiModeManager) context.getSystemService(UiModeManager.class);
        String strD = t8Var.d("appearance.mode");
        if (strD != null) {
            u20.b.getClass();
            u20VarW = zyd.w(strD);
        } else {
            u20VarW = null;
        }
        this.e = u20VarW;
        h();
    }

    public v20(dt0 dt0Var) throws FormatException {
        this.a = 2;
        int i = dt0Var.b;
        if (i >= 21 && (i & 3) == 1) {
            this.c = dt0Var;
            return;
        }
        throw FormatException.a();
    }

    public /* synthetic */ v20(Cloneable cloneable, Object obj, String str, boolean z, int i) {
        this.a = i;
        this.c = cloneable;
        this.d = obj;
        this.e = str;
        this.b = z;
    }

    public v20(Context context, Looper looper, Looper looper2, oq4 oq4Var, pcb pcbVar) {
        this.a = 1;
        this.c = context.getApplicationContext();
        this.e = pcbVar.a(looper, null);
        this.d = new ic0(this, pcbVar.a(looper2, null), oq4Var);
    }

    public v20(Context context, Runnable runnable, Boolean bool) {
        this.a = 15;
        AudioManager audioManagerE = context == null ? null : nd0.e(context);
        if (audioManagerE != null && (bool == null || !bool.booleanValue())) {
            Spatializer spatializer = audioManagerE.getSpatializer();
            this.c = spatializer;
            this.b = spatializer.getImmersiveAudioLevel() != 0;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            Handler handler = new Handler(looperMyLooper);
            this.d = handler;
            hxa hxaVar = new hxa(runnable);
            this.e = hxaVar;
            spatializer.addOnSpatializerStateChangedListener(new a43(handler, 0), hxaVar);
            return;
        }
        this.c = null;
        this.b = false;
        this.d = null;
        this.e = null;
    }

    public v20(String str, Charset charset, boolean z, in4 in4Var) {
        this.a = 10;
        this.c = str;
        this.b = z;
        this.d = new td4(str, charset);
        this.e = in4Var;
    }

    public v20(String str) {
        this.a = 11;
        aq5 aq5Var = new aq5(14);
        this.d = aq5Var;
        this.e = aq5Var;
        this.b = false;
        this.c = str;
    }

    public v20(ul4 ul4Var, ina inaVar) {
        this.a = 14;
        this.e = new c10(this, 2);
        this.d = ul4Var;
        this.c = inaVar;
    }

    public v20(xj6 xj6Var, e6b e6bVar, kr8 kr8Var) {
        this.a = 12;
        this.c = xj6Var;
        this.d = e6bVar;
        this.e = kr8Var;
        this.b = true;
    }

    public v20(d54 d54Var, z44 z44Var) {
        this.a = 5;
        this.e = d54Var;
        this.c = z44Var;
        this.d = new boolean[2];
    }

    public v20(c54 c54Var, y44 y44Var) {
        this.a = 4;
        this.e = c54Var;
        this.c = y44Var;
        this.d = y44Var.e ? null : new boolean[c54Var.g];
    }

    public v20(FirebaseMessaging firebaseMessaging, t6b t6bVar) {
        this.a = 6;
        this.e = firebaseMessaging;
        this.c = t6bVar;
    }
}
