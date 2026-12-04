package defpackage;

import android.graphics.Bitmap;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import androidx.media3.common.b;
import androidx.media3.transformer.ExportException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.material.appbar.AppBarLayout;
import com.google.protobuf.a;
import com.google.protobuf.d;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class zl3 implements androidx.appcompat.view.menu.MenuPresenter.Callback, f71, com.google.gson.internal.ObjectConstructor<Object>, com.google.common.util.concurrent.FutureCallback<Object> {
    public static zl3 e;
    public final /* synthetic */ int a;
    public Object b;
    public static final m31 c = new m31(1);
    public static final Object d = new Object();
    public static final de9[] f = new de9[0];
    public static final tb6 g = new tb6(15);

    /* JADX WARN: Code duplicated, block: B:14:0x0029 A[PHI: r10
  0x0029: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x0019, B:10:0x0022, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    public zl3(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        this.a = 7;
        int i2 = 1;
        int length = fArr.length - 1;
        d30[][] d30VarArr = new d30[length][];
        int i3 = 1;
        int i4 = 1;
        int i5 = 0;
        while (i5 < length) {
            int i6 = iArr[i5];
            int i7 = 3;
            if (i6 == 0) {
                i = i7;
            } else if (i6 == i2) {
                i3 = i2;
                i = i3;
            } else {
                if (i6 != 2) {
                    if (i6 != 3) {
                        i7 = 4;
                        if (i6 != 4) {
                            i7 = 5;
                            if (i6 != 5) {
                                i = i4;
                            } else {
                                i = i7;
                            }
                        } else {
                            i = i7;
                        }
                    } else {
                        if (i3 != i2) {
                            i3 = i2;
                        }
                        i = i3;
                    }
                }
                i3 = 2;
                i = i3;
            }
            float[] fArr3 = fArr2[i5];
            int i8 = i5 + 1;
            float[] fArr4 = fArr2[i8];
            float f2 = fArr[i5];
            float f3 = fArr[i8];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            d30[] d30VarArr2 = new d30[length2];
            int i9 = 0;
            while (i9 < length2) {
                int i10 = i9 * 2;
                int i11 = i9;
                int i12 = i10 + 1;
                d30VarArr2[i11] = new d30(i, f2, f3, fArr3[i10], fArr3[i12], fArr4[i10], fArr4[i12]);
                i9 = i11 + 1;
            }
            d30VarArr[i5] = d30VarArr2;
            i5 = i8;
            i4 = i;
            i2 = 1;
        }
        this.b = d30VarArr;
    }

    public static int A(int i, boolean z) {
        return z(i) + (z ? 1 : 0) + i;
    }

    public static int B(int i) {
        if (i < 31) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 7;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public static Task G(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        tad.a(1, new lod(callable, false, taskCompletionSource, 9));
        return taskCompletionSource.getTask();
    }

    public static void q(zl3 zl3Var, float f2, float f3, int i) {
        t10 t10Var = (t10) zl3Var.b;
        if ((i & 4) != 0) {
            f2 = Float.intBitsToFloat((int) (t10Var.L() >> 32));
        }
        float f4 = f2;
        if ((i & 8) != 0) {
            f3 = Float.intBitsToFloat((int) (t10Var.L() & 4294967295L));
        }
        zl3Var.p(0.0f, 0.0f, f4, f3, 1);
    }

    public static zl3 y() {
        zl3 zl3Var;
        synchronized (d) {
            try {
                zl3Var = e;
                if (zl3Var == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    zl3 zl3Var2 = new zl3(handlerThread.getLooper());
                    e = zl3Var2;
                    zl3Var = zl3Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zl3Var;
    }

    public static int z(int i) {
        if (i < 128) {
            return 1;
        }
        int i2 = 2;
        while (true) {
            i >>>= 8;
            if (i == 0) {
                return i2;
            }
            i2++;
        }
    }

    public void C(float f2, float f3, float f4, float f5) {
        t10 t10Var = (t10) this.b;
        vh1 vh1VarB = t10Var.B();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (t10Var.L() >> 32)) - (f4 + f2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (t10Var.L() & 4294967295L)) - (f5 + f3))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) < 0.0f) {
            fu5.a("Width and height must be greater than or equal to zero");
        }
        t10Var.a0(jFloatToRawIntBits);
        vh1VarB.n(f2, f3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[LOOP:1: B:4:0x0009->B:51:?, LOOP_END, SYNTHETIC] */
    public ni7 D(xs4 xs4Var, mn5 mn5Var, int i) {
        int i2;
        yc8 yc8Var = (yc8) this.b;
        int i3 = 0;
        ni7 ni7VarM = null;
        while (true) {
            int i4 = 0;
            while (true) {
                i2 = i4 % 10;
                int i5 = i2 + 10;
                if (i2 == 0 && i4 != 0) {
                    byte[] bArr = yc8Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i6 = i4 == 0 ? 10 : 1;
                try {
                    xs4Var.B(yc8Var.a, i5 - i6, i6);
                    yc8Var.M(i2);
                    yc8Var.L(i5);
                    if (yc8Var.a() < 3) {
                        mn5.f(yc8Var.b, yc8Var.c);
                        return null;
                    }
                    int iC = yc8Var.C();
                    yc8Var.b -= 3;
                    if (iC == 4801587) {
                        yc8Var.N(3);
                        int iZ = yc8Var.z();
                        if (iZ < 2 || iZ > 4) {
                            if (i4 == 0) {
                                yc8Var.c(20);
                            }
                            i4++;
                            if (i4 > i) {
                            }
                        }
                    } else if (aoe.i(yc8Var.i()) == -1) {
                        if (i4 == 0) {
                            yc8Var.c(20);
                        }
                        i4++;
                        if (i4 > i) {
                        }
                    }
                    xs4Var.t();
                    xs4Var.k(i3);
                    return ni7VarM;
                } catch (EOFException unused) {
                }
            }
            yc8Var.M(i2);
            int i7 = yc8Var.b;
            yc8Var.N(6);
            int iY = yc8Var.y();
            int i8 = iY + 10;
            if (xs4Var.getLength() != -1 && xs4Var.j() + ((long) iY) > xs4Var.getLength()) {
                StringBuilder sbM = qz3.m(i8, "Skipping ID3 tag with tagLength=", " greater than input length=");
                sbM.append(xs4Var.getLength());
                androidx.media3.common.util.Log.w("Id3Peeker", sbM.toString());
                xs4Var.t();
                xs4Var.k(i3);
                return ni7VarM;
            }
            if (ni7VarM == null) {
                byte[] bArr2 = new byte[i8];
                System.arraycopy(yc8Var.a, i7, bArr2, 0, 10);
                xs4Var.B(bArr2, 10, iY);
                ni7VarM = new nn5(mn5Var).m(bArr2, i8);
            } else {
                xs4Var.k(iY);
            }
            i3 += i8;
        }
    }

    public void E(float f2, long j) {
        vh1 vh1VarB = ((t10) this.b).B();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        vh1VarB.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        vh1VarB.c(f2);
        vh1VarB.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public void F(float f2, float f3, long j) {
        vh1 vh1VarB = ((t10) this.b).B();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        vh1VarB.n(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        vh1VarB.b(f2, f3);
        vh1VarB.n(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    @Override // defpackage.hh7
    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder gg7Var) {
        ua uaVar = (ua) this.b;
        if (gg7Var == uaVar.c) {
            return false;
        }
        android.view.MenuItem og7Var = ((androidx.appcompat.view.menu.SubMenuBuilder) gg7Var).getItem();
        androidx.appcompat.view.menu.MenuPresenter.Callback hh7Var = uaVar.e;
        if (hh7Var != null) {
            return hh7Var.onOpenSubMenu(gg7Var);
        }
        return false;
    }

    public void I(String str, a72 a72Var, boolean z) {
        str.getClass();
        c62 c62Var = (c62) this.b;
        if (c62Var != null) {
            c62Var.v = new jna(str, a72Var, z);
            c62Var.b();
        }
    }

    public void J(float f2, float f3) {
        ((t10) this.b).B().n(f2, f3);
    }

    public void K(int i) throws IOException {
        ((OutputStream) this.b).write(i);
    }

    public void L(byte[] bArr, int i, int i2) throws IOException {
        ((OutputStream) this.b).write(bArr, i, i2);
    }

    public void M(int i, i41 i41Var) {
        d dVar = (d) this.b;
        dVar.r(i, 2);
        dVar.m(i41Var);
    }

    public void N(int i) throws IOException {
        OutputStream outputStream = (OutputStream) this.b;
        if (i < 128) {
            outputStream.write(i);
            return;
        }
        int i2 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i3 = i2 - 1;
            bArr[i3] = (byte) i;
            i >>>= 8;
            if (i == 0) {
                int i4 = i2 - 2;
                bArr[i4] = (byte) ((5 - i3) | 128);
                outputStream.write(bArr, i4, 6 - i3);
                return;
            }
            i2 = i3;
        }
    }

    public void O(a0[] a0VarArr) {
        for (a0 a0Var : a0VarArr) {
            a0Var.c().n(this, true);
        }
    }

    public void P(int i, boolean z, byte[] bArr) throws IOException {
        T(i, z);
        N(bArr.length);
        L(bArr, 0, bArr.length);
    }

    public void Q(boolean z, int i, a0[] a0VarArr) throws IOException {
        T(i, z);
        K(128);
        O(a0VarArr);
        K(0);
        K(0);
    }

    public void R(int i, Object obj, tt9 tt9Var) {
        d dVar = (d) this.b;
        dVar.r(i, 3);
        tt9Var.g((a) obj, dVar.a);
        dVar.r(i, 4);
    }

    public void S(int i, int i2) throws IOException {
        OutputStream outputStream = (OutputStream) this.b;
        if (i2 < 31) {
            outputStream.write(i | i2);
            return;
        }
        byte[] bArr = new byte[6];
        int i3 = 5;
        bArr[5] = (byte) (i2 & 127);
        while (i2 > 127) {
            i2 >>>= 7;
            i3--;
            bArr[i3] = (byte) ((i2 & 127) | 128);
        }
        int i4 = i3 - 1;
        bArr[i4] = (byte) (i | 31);
        outputStream.write(bArr, i4, 6 - i4);
    }

    public void T(int i, boolean z) throws IOException {
        if (z) {
            K(i);
        }
    }

    public void U(int i, Object obj, tt9 tt9Var) {
        d dVar = (d) this.b;
        a aVar = (a) obj;
        dVar.r(i, 2);
        dVar.s(aVar.a(tt9Var));
        tt9Var.g(aVar, dVar.a);
    }

    public void V(q0 q0Var) {
        q0Var.n(this, true);
    }

    public void W(q0[] q0VarArr) {
        for (q0 q0Var : q0VarArr) {
            q0Var.n(this, true);
        }
    }

    public Type a() {
        return (Type) this.b;
    }

    public Object b(k1a k1aVar, Float f2, Float f3, Function1 function1, kqa kqaVar) {
        Object objB = gce.b(k1aVar, f2.floatValue(), gpc.a(0.0f, f3.floatValue(), 28), (ln3) this.b, function1, kqaVar);
        return objB == af3.a ? objB : (yt) objB;
    }

    @Override // defpackage.f71
    public boolean c() {
        return true;
    }

    @Override // defpackage.hh7
    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder gg7Var, boolean z) {
        if (gg7Var instanceof androidx.appcompat.view.menu.SubMenuBuilder) {
            ((androidx.appcompat.view.menu.SubMenuBuilder) gg7Var).getRootMenu().close(false);
        }
        androidx.appcompat.view.menu.MenuPresenter.Callback hh7Var = ((ua) this.b).e;
        if (hh7Var != null) {
            hh7Var.onCloseMenu(gg7Var, z);
        }
    }

    @Override // defpackage.f71
    public Boolean e(boolean z) {
        int i = Build.VERSION.SDK_INT;
        ne0 ne0Var = (ne0) this.b;
        AudioManager audioManager = ne0Var.a;
        if (i < 31) {
            return Boolean.valueOf(audioManager.isSpeakerphoneOn() == z);
        }
        AudioDeviceInfo communicationDevice = audioManager.getCommunicationDevice();
        if (communicationDevice == null) {
            return null;
        }
        AudioDeviceInfo audioDeviceInfoC = ne0Var.c(z);
        return Boolean.valueOf(audioDeviceInfoC != null && communicationDevice.getId() == audioDeviceInfoC.getId());
    }

    public Object f() {
        fn fnVar = (fn) this.b;
        return new com.bumptech.glide.load.engine.a((ul4) fnVar.c, (qp2) fnVar.d);
    }

    public long g(mw5 mw5Var, long j, ig6 ig6Var, long j2) {
        long j3 = ((iw5) ((kotlin.jvm.functions.Function0<Object>) this.b).invoke()).a;
        int iE = fye.e(mw5Var.a + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), ig6Var == ig6.a);
        return (((long) fye.e(mw5Var.b + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true)) & 4294967295L) | (((long) iE) << 32);
    }

    public Object h(q28 q28Var) {
        az2 az2Var = new az2(q28Var);
        q28Var.p(new jc5(az2Var, 17));
        return az2Var;
    }

    public boolean i(int i, int i2) {
        n70 n70Var = (n70) this.b;
        Object obj = n70Var.a.get(i);
        Object obj2 = n70Var.b.get(i2);
        if (obj != null && obj2 != null) {
            jc5 jc5Var = n70Var.d.b;
            return ((AutocompletePrediction) obj).equals((AutocompletePrediction) obj2);
        }
        if (obj == null && obj2 == null) {
            return true;
        }
        aw7.q();
        return false;
    }

    public boolean j(int i, int i2) {
        n70 n70Var = (n70) this.b;
        Object obj = n70Var.a.get(i);
        Object obj2 = n70Var.b.get(i2);
        if (obj == null || obj2 == null) {
            return obj == null && obj2 == null;
        }
        jc5 jc5Var = n70Var.d.b;
        try {
            return ((AutocompletePrediction) obj).b().equals(((AutocompletePrediction) obj2).b());
        } catch (Error | RuntimeException e2) {
            hve.b(e2);
            throw e2;
        }
    }

    @Override // defpackage.f85
    public void onFailure(Throwable th) {
        ((mo5) this.b).d.d(ExportException.a(th, 2000));
    }

    public void l(go goVar, int i) {
        ((t10) this.b).B().e(goVar, i);
    }

    @Override // defpackage.f71
    public boolean m() {
        int i = Build.VERSION.SDK_INT;
        AudioManager audioManager = ((ne0) this.b).a;
        if (i >= 31) {
            List availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
            availableCommunicationDevices.getClass();
            if (!availableCommunicationDevices.isEmpty()) {
                Iterator it = availableCommunicationDevices.iterator();
                while (it.hasNext()) {
                    if (ne0.q.contains(Integer.valueOf(((AudioDeviceInfo) it.next()).getType()))) {
                        return true;
                    }
                }
            }
        } else {
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            devices.getClass();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (ne0.q.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
        }
        return false;
    }

    public efc n(View view, efc efcVar) {
        AppBarLayout appBarLayout = (AppBarLayout) this.b;
        WeakHashMap weakHashMap = s7c.a;
        efc efcVar2 = appBarLayout.getFitsSystemWindows() ? efcVar : null;
        if (!Objects.equals(appBarLayout.g, efcVar2)) {
            appBarLayout.g = efcVar2;
            appBarLayout.setWillNotDraw(!(appBarLayout.L1 != null && appBarLayout.getTopInset() > 0));
            appBarLayout.requestLayout();
        }
        return efcVar;
    }

    @Override // defpackage.f71
    public Object o(boolean z, kotlin.coroutines.Continuation lc3Var) {
        int i = Build.VERSION.SDK_INT;
        ne0 ne0Var = (ne0) this.b;
        AudioManager audioManager = ne0Var.a;
        if (i < 31) {
            audioManager.setSpeakerphoneOn(z);
            return Boolean.TRUE;
        }
        AudioDeviceInfo audioDeviceInfoC = ne0Var.c(z);
        return audioDeviceInfoC == null ? Boolean.FALSE : Boolean.valueOf(audioManager.setCommunicationDevice(audioDeviceInfoC));
    }

    @Override // defpackage.f85
    public void onSuccess(Object obj) {
        b bVar;
        Bitmap bitmap = (Bitmap) obj;
        ((mo5) this.b).i = 50;
        u35 u35Var = new u35();
        u35Var.w = bitmap.getHeight();
        u35Var.v = bitmap.getWidth();
        u35Var.o = ij7.l("image/raw");
        u35Var.G = jt2.i;
        b bVar2 = new b(u35Var);
        if (((mo5) this.b).e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            u35 u35VarA = bVar2.a();
            u35VarA.o = ij7.l("image/jpeg_r");
            bVar = new b(u35VarA);
        } else {
            bVar = bVar2;
        }
        try {
            ((mo5) this.b).d.a(2, bVar2);
            ((mo5) this.b).f.submit(new l1(13, this, bitmap, bVar));
        } catch (RuntimeException e2) {
            ((mo5) this.b).d.d(ExportException.a(e2, 1000));
        }
    }

    public void p(float f2, float f3, float f4, float f5, int i) {
        ((t10) this.b).B().m(f2, f3, f4, f5, i);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02d6 A[Catch: ReaderException -> 0x0319, TryCatch #2 {ReaderException -> 0x0319, blocks: (B:132:0x02b4, B:137:0x02c3, B:139:0x02d6, B:140:0x02d9, B:142:0x02df, B:143:0x02e4, B:145:0x02e8, B:147:0x02ec, B:148:0x02fe), top: B:192:0x02b4 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02df A[Catch: ReaderException -> 0x0319, TryCatch #2 {ReaderException -> 0x0319, blocks: (B:132:0x02b4, B:137:0x02c3, B:139:0x02d6, B:140:0x02d9, B:142:0x02df, B:143:0x02e4, B:145:0x02e8, B:147:0x02ec, B:148:0x02fe), top: B:192:0x02b4 }] */
    public de9[] r(tu5 tu5Var, Map map) throws NotFoundException {
        int i;
        qw4[][] qw4VarArr;
        int i2;
        ArrayList arrayList;
        int i3;
        int i4;
        qw4 qw4Var;
        float f2;
        int i5;
        int i6;
        ke9 ke9Var;
        ke9 ke9Var2;
        de9 de9Var;
        List list;
        String str;
        int i7;
        ArrayList arrayList2 = new ArrayList();
        dt0 dt0VarP = tu5Var.p();
        int i8 = 2;
        jc5 jc5Var = new jc5(dt0VarP, i8);
        yz3[] yz3VarArr = jc5.f;
        if (map != null && map.get(rn3.c) != null) {
            aw7.a();
            return null;
        }
        t10 t10Var = new t10();
        t10Var.a = dt0VarP;
        t10Var.b = new ArrayList();
        t10Var.c = new int[5];
        rw4[] rw4VarArr = t10.Z;
        int i9 = 1;
        int i10 = 0;
        boolean z = map != null && map.containsKey(rn3.a);
        int i11 = dt0VarP.b;
        int i12 = dt0VarP.a;
        int i13 = (i11 * 3) / 388;
        int i14 = 3;
        if (i13 < 3 || z) {
            i13 = 3;
        }
        int[] iArr = new int[5];
        int i15 = i13 - 1;
        while (i15 < i11) {
            Arrays.fill(iArr, i10);
            int i16 = i8;
            int i17 = i10;
            int i18 = i14;
            for (int i19 = i17; i19 < i12; i19++) {
                if (dt0VarP.d(i19, i15)) {
                    if ((i17 & 1) == 1) {
                        i17++;
                    }
                    iArr[i17] = iArr[i17] + 1;
                } else if ((i17 & 1) != 0) {
                    iArr[i17] = iArr[i17] + 1;
                } else if (i17 != 4) {
                    i17++;
                    iArr[i17] = iArr[i17] + 1;
                } else if (t10.z(iArr) && t10Var.M(i15, i19, iArr)) {
                    i17 = 0;
                    Arrays.fill(iArr, 0);
                } else {
                    iArr[0] = iArr[i16];
                    iArr[1] = iArr[i18];
                    iArr[i16] = iArr[4];
                    iArr[i18] = 1;
                    iArr[4] = 0;
                    i17 = i18;
                }
            }
            if (t10.z(iArr)) {
                t10Var.M(i15, i12, iArr);
            }
            i15 += i13;
            i14 = i18;
            i8 = i16;
            i10 = 0;
        }
        int i20 = i8;
        int i21 = i14;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = (ArrayList) t10Var.b;
        int size = arrayList4.size();
        int i22 = 0;
        while (i22 < size) {
            Object obj = arrayList4.get(i22);
            i22++;
            qw4 qw4Var2 = (qw4) obj;
            if (qw4Var2.d >= i20) {
                arrayList3.add(qw4Var2);
            }
            i20 = 2;
        }
        int size2 = arrayList3.size();
        if (size2 < i21) {
            throw NotFoundException.a();
        }
        if (size2 == i21) {
            qw4VarArr = new qw4[][]{(qw4[]) arrayList3.toArray(t10.y1)};
            i = 1;
        } else {
            Collections.sort(arrayList3, new uo7(0));
            ArrayList arrayList5 = new ArrayList();
            int i23 = 0;
            while (i23 < size2 - 2) {
                qw4 qw4Var3 = (qw4) arrayList3.get(i23);
                if (qw4Var3 != null) {
                    float f3 = qw4Var3.c;
                    int i24 = i23 + 1;
                    while (i24 < size2 - 1) {
                        qw4 qw4Var4 = (qw4) arrayList3.get(i24);
                        if (qw4Var4 == null) {
                            arrayList = arrayList3;
                            i5 = size2;
                            i6 = i23;
                            i2 = i9;
                            break;
                        }
                        float f4 = qw4Var4.c;
                        float f5 = f3 - f4;
                        float fMin = f5 / Math.min(f3, f4);
                        if (Math.abs(f5) > 0.5f && fMin >= 0.05f) {
                            break;
                        }
                        int i25 = i24 + 1;
                        while (true) {
                            if (i25 >= size2) {
                                arrayList = arrayList3;
                                i5 = size2;
                                i6 = i23;
                                i2 = i9;
                                break;
                            }
                            i2 = i9;
                            qw4 qw4Var5 = (qw4) arrayList3.get(i25);
                            arrayList = arrayList3;
                            if (qw4Var5 != null) {
                                float f6 = qw4Var5.c;
                                float f7 = f4 - f6;
                                float fMin2 = f7 / Math.min(f4, f6);
                                if (Math.abs(f7) > 0.5f && fMin2 >= 0.05f) {
                                    i5 = size2;
                                    i6 = i23;
                                    break;
                                }
                                qw4[] qw4VarArr2 = {qw4Var3, qw4Var4, qw4Var5};
                                le9.b(qw4VarArr2);
                                qw4 qw4Var6 = qw4VarArr2[0];
                                i3 = size2;
                                qw4 qw4Var7 = qw4VarArr2[i2];
                                i4 = i23;
                                qw4 qw4Var8 = qw4VarArr2[2];
                                qw4Var = qw4Var3;
                                float fA = le9.a(qw4Var7, qw4Var6);
                                float fA2 = le9.a(qw4Var8, qw4Var6);
                                float fA3 = le9.a(qw4Var7, qw4Var8);
                                float f8 = (fA + fA3) / (2.0f * f3);
                                if (f8 <= 180.0f && f8 >= 9.0f && Math.abs((fA - fA3) / Math.min(fA, fA3)) < 0.1f) {
                                    f2 = f3;
                                    double d2 = fA;
                                    double d3 = d2 * d2;
                                    double d4 = fA3;
                                    float fSqrt = (float) Math.sqrt((d4 * d4) + d3);
                                    if (Math.abs((fA2 - fSqrt) / Math.min(fA2, fSqrt)) < 0.1f) {
                                        arrayList5.add(qw4VarArr2);
                                    }
                                }
                                i25++;
                                f3 = f2;
                                arrayList3 = arrayList;
                                i9 = i2;
                                size2 = i3;
                                i23 = i4;
                                qw4Var3 = qw4Var;
                            } else {
                                i3 = size2;
                                i4 = i23;
                                qw4Var = qw4Var3;
                            }
                            f2 = f3;
                            i25++;
                            f3 = f2;
                            arrayList3 = arrayList;
                            i9 = i2;
                            size2 = i3;
                            i23 = i4;
                            qw4Var3 = qw4Var;
                        }
                        i24++;
                        f3 = f3;
                        arrayList3 = arrayList;
                        i9 = i2;
                        size2 = i5;
                        i23 = i6;
                        qw4Var3 = qw4Var3;
                    }
                }
                i23++;
                arrayList3 = arrayList3;
                i9 = i9;
                size2 = size2;
            }
            i = i9;
            if (arrayList5.isEmpty()) {
                throw NotFoundException.a();
            }
            qw4VarArr = (qw4[][]) arrayList5.toArray(t10.z1);
        }
        ArrayList arrayList6 = new ArrayList();
        for (qw4[] qw4VarArr3 : qw4VarArr) {
            le9.b(qw4VarArr3);
            arrayList6.add(new rw4(qw4VarArr3));
        }
        if (!arrayList6.isEmpty()) {
            rw4VarArr = (rw4[]) arrayList6.toArray(rw4VarArr);
        }
        if (rw4VarArr.length == 0) {
            throw NotFoundException.a();
        }
        ArrayList arrayList7 = new ArrayList();
        for (rw4 rw4Var : rw4VarArr) {
            try {
                arrayList7.add(jc5Var.D(rw4Var));
            } catch (ReaderException unused) {
            }
        }
        if (!arrayList7.isEmpty()) {
            yz3VarArr = (yz3[]) arrayList7.toArray(yz3VarArr);
        }
        int length = yz3VarArr.length;
        int i26 = 0;
        while (true) {
            ke9Var = ke9.c;
            ke9Var2 = ke9.a;
            if (i26 >= length) {
                break;
            }
            yz3 yz3Var = yz3VarArr[i26];
            try {
                co3 co3VarN = ((ri9) this.b).N(yz3Var.a, map);
                le9[] le9VarArr = yz3Var.b;
                tb6 tb6Var = (tb6) co3VarN.h;
                if (tb6Var != null) {
                    tb6Var.getClass();
                    if (le9VarArr.length >= 3) {
                        try {
                            le9 le9Var = le9VarArr[0];
                            try {
                                le9VarArr[0] = le9VarArr[2];
                                le9VarArr[2] = le9Var;
                            } catch (ReaderException unused2) {
                            }
                        } catch (ReaderException unused3) {
                        }
                    }
                    de9Var = new de9((byte[]) co3VarN.d, (String) co3VarN.e);
                    list = (List) co3VarN.g;
                    if (list != null) {
                        de9Var.a(ke9Var2, list);
                    }
                    str = (String) co3VarN.f;
                    if (str != null) {
                        de9Var.a(ke9.b, str);
                    }
                    if (co3VarN.a >= 0 && (i7 = co3VarN.b) >= 0) {
                        de9Var.a(ke9Var, Integer.valueOf(i7));
                        de9Var.a(ke9.d, Integer.valueOf(co3VarN.a));
                    }
                    de9Var.a(ke9.e, "]Q" + co3VarN.c);
                    arrayList2.add(de9Var);
                    i26++;
                }
                de9Var = new de9((byte[]) co3VarN.d, (String) co3VarN.e);
                list = (List) co3VarN.g;
                if (list != null) {
                    de9Var.a(ke9Var2, list);
                }
                str = (String) co3VarN.f;
                if (str != null) {
                    de9Var.a(ke9.b, str);
                }
                if (co3VarN.a >= 0) {
                    de9Var.a(ke9Var, Integer.valueOf(i7));
                    de9Var.a(ke9.d, Integer.valueOf(co3VarN.a));
                }
                de9Var.a(ke9.e, "]Q" + co3VarN.c);
                arrayList2.add(de9Var);
            } catch (ReaderException unused4) {
            }
            i26++;
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        de9[] de9VarArr = f;
        if (zIsEmpty) {
            return de9VarArr;
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        int size3 = arrayList2.size();
        int i27 = 0;
        while (i27 < size3) {
            Object obj2 = arrayList2.get(i27);
            i27++;
            de9 de9Var2 = (de9) obj2;
            if (de9Var2.c.containsKey(ke9Var)) {
                arrayList9.add(de9Var2);
            } else {
                arrayList8.add(de9Var2);
            }
        }
        if (!arrayList9.isEmpty()) {
            Collections.sort(arrayList9, new uo7(i));
            StringBuilder sb = new StringBuilder();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int size4 = arrayList9.size();
            int i28 = 0;
            while (i28 < size4) {
                Object obj3 = arrayList9.get(i28);
                i28++;
                de9 de9Var3 = (de9) obj3;
                sb.append(de9Var3.a);
                byte[] bArr = de9Var3.b;
                byteArrayOutputStream.write(bArr, 0, bArr.length);
                Iterable<byte[]> iterable = (Iterable) de9Var3.c.get(ke9Var2);
                if (iterable != null) {
                    for (byte[] bArr2 : iterable) {
                        byteArrayOutputStream2.write(bArr2, 0, bArr2.length);
                    }
                }
            }
            de9 de9Var4 = new de9(byteArrayOutputStream.toByteArray(), sb.toString());
            if (byteArrayOutputStream2.size() > 0) {
                de9Var4.a(ke9Var2, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
            }
            arrayList8.add(de9Var4);
            arrayList2 = arrayList8;
        }
        return (de9[]) arrayList2.toArray(de9VarArr);
    }

    public f8c s(dq2 dq2Var) {
        ft7 ft7Var = (ft7) this.b;
        String strF = dq2Var.f();
        if (strF != null) {
            return ft7Var.y(dq2Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
        }
        in3.n("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // defpackage.j18
    public Object construct() {
        switch (this.a) {
            case 15:
                Class cls = (Class) this.b;
                try {
                    return byb.a.a(cls);
                } catch (Exception e2) {
                    aw7.p(by8.l(cls, "Unable to create instance of ", ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."), e2);
                    return null;
                }
            default:
                Constructor constructor = (Constructor) this.b;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e3) {
                    n40 n40Var = n89.a;
                    aw7.p("Unexpected IllegalAccessException occurred (Gson 2.10). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e3);
                    return null;
                } catch (InstantiationException e4) {
                    throw new RuntimeException("Failed to invoke constructor '" + n89.b(constructor) + "' with no args", e4);
                } catch (InvocationTargetException e5) {
                    aw7.p("Failed to invoke constructor '" + n89.b(constructor) + "' with no args", e5.getCause());
                    return null;
                }
        }
    }

    public void u(int i, int i2) {
        n70 n70Var = (n70) this.b;
        Object obj = n70Var.a.get(i);
        Object obj2 = n70Var.b.get(i2);
        if (obj == null || obj2 == null) {
            aw7.q();
        } else {
            jc5 jc5Var = n70Var.d.b;
        }
    }

    public pj3 v() {
        return new pj3((OutputStream) this.b, 4);
    }

    public jk3 w() {
        return new jk3((OutputStream) this.b, 4);
    }

    public List x() {
        c62 c62Var = (c62) this.b;
        if (c62Var == null) {
            return vj4.a;
        }
        List list = c62Var.a.g().k;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = ((al6) it.next()).l;
            String str = obj instanceof String ? (String) obj : null;
            nk2 nk2Var = str != null ? (nk2) c62Var.r.get(str) : null;
            if (nk2Var != null) {
                arrayList.add(nk2Var);
            }
        }
        return arrayList;
    }

    public /* synthetic */ zl3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public zl3(Looper looper) {
        this.a = 1;
        cl7 cl7Var = new cl7(looper, 2, false);
        Looper.getMainLooper();
        this.b = cl7Var;
    }

    public zl3(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new ri9(22);
                break;
            case 12:
                break;
            case 20:
                this.b = new ConcurrentHashMap(16);
                break;
            case 21:
                this.b = new ArrayDeque();
                break;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                this.b = new yc8(10);
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public zl3(gc5 gc5Var) {
        this.a = 27;
        this.b = Collections.unmodifiableMap(new HashMap(gc5Var.a));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zl3(p8c p8cVar, l8c l8cVar) {
        this(p8cVar, l8cVar, rf3.b);
        this.a = 3;
        p8cVar.getClass();
        this.a = 3;
    }

    public zl3(p8c p8cVar, l8c l8cVar, tf3 tf3Var) {
        this.a = 3;
        p8cVar.getClass();
        l8cVar.getClass();
        tf3Var.getClass();
        this.b = new ft7(p8cVar, l8cVar, tf3Var);
    }

    public zl3(d dVar) {
        this.a = 13;
        Charset charset = lx5.a;
        this.b = dVar;
        dVar.a = this;
    }

    public zl3(TextView textView) {
        this.a = 24;
        this.b = new hj4(textView);
    }
}
