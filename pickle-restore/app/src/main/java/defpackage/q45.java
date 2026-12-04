package defpackage;

import android.animation.Animator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.media.LoudnessCodecController;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import com.linecorp.linesdk.auth.LineLoginResult;
import com.linecorp.linesdk.auth.internal.LineAuthenticationActivity;
import java.lang.reflect.InvocationTargetException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class q45 implements z8a, e28, x40, h6b, ob, qi7, ri7, ny8 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public q45(int i) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = new HashMap();
                break;
            case 14:
                this.b = new HashSet();
                this.c = new HashMap();
                break;
            case 17:
                Float fValueOf = Float.valueOf(0.0f);
                ztb ztbVar = x2f.a;
                this.c = new cu(ztbVar, fValueOf, (iu) ztbVar.a.invoke(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
            case 19:
                this.b = new HashSet();
                break;
            default:
                this.b = new ag5(null);
                this.c = new HashMap();
                break;
        }
    }

    public Object A(sp8 sp8Var) {
        HashMap map = (HashMap) this.c;
        ag5 ag5Var = (ag5) map.get(sp8Var);
        if (ag5Var == null) {
            ag5Var = new ag5(sp8Var);
            map.put(sp8Var, ag5Var);
        } else {
            sp8Var.a();
        }
        ag5 ag5Var2 = ag5Var.d;
        ag5Var2.c = ag5Var.c;
        ag5Var.c.d = ag5Var2;
        ag5 ag5Var3 = (ag5) this.b;
        ag5Var.d = ag5Var3;
        ag5 ag5Var4 = ag5Var3.c;
        ag5Var.c = ag5Var4;
        ag5Var4.d = ag5Var;
        ag5Var.d.c = ag5Var;
        ArrayList arrayList = ag5Var.b;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return ag5Var.b.remove(size - 1);
        }
        return null;
    }

    public bd7 B() {
        return (bd7) ((jra) ((androidx.compose.runtime.MutableState<Object>) this.c)).getValue();
    }

    public synchronized Map C() {
        Map mapUnmodifiableMap;
        mapUnmodifiableMap = (Map) this.c;
        if (mapUnmodifiableMap == null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = mapUnmodifiableMap;
        }
        return mapUnmodifiableMap;
    }

    public hb6 D(h41 h41Var) throws GeneralSecurityException {
        g1 g1Var = (g1) this.b;
        try {
            y0 y0VarU = g1Var.u();
            a aVarG = y0VarU.g(h41Var);
            y0VarU.h(aVarG);
            a aVarA = y0VarU.a(aVarG);
            fb6 fb6VarB = hb6.B();
            String strR = g1Var.r();
            fb6VarB.h();
            ((hb6) fb6VarB.b).D(strR);
            e41 e41VarF = aVarA.f();
            fb6VarB.h();
            ((hb6) fb6VarB.b).E(e41VarF);
            gb6 gb6VarV = g1Var.v();
            fb6VarB.h();
            ((hb6) fb6VarB.b).C(gb6VarV);
            return (hb6) fb6VarB.d();
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("Unexpected proto", e);
        }
    }

    public boolean E(String str, LinkedHashMap linkedHashMap) {
        if (!((Set) this.b).contains(str)) {
            return false;
        }
        ((SnapshotStateList) this.c).add(new qw7(str, linkedHashMap));
        return true;
    }

    public void F(sp8 sp8Var, Object obj) {
        HashMap map = (HashMap) this.c;
        ag5 ag5Var = (ag5) map.get(sp8Var);
        if (ag5Var == null) {
            ag5Var = new ag5(sp8Var);
            ag5Var.d = ag5Var;
            ag5 ag5Var2 = (ag5) this.b;
            ag5Var.d = ag5Var2.d;
            ag5Var.c = ag5Var2;
            ag5Var2.d = ag5Var;
            ag5Var.d.c = ag5Var;
            map.put(sp8Var, ag5Var);
        } else {
            sp8Var.a();
        }
        ArrayList arrayList = ag5Var.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            ag5Var.b = arrayList;
        }
        arrayList.add(obj);
    }

    public Object G() {
        ag5 ag5Var = (ag5) this.b;
        ag5 ag5Var2 = ag5Var.d;
        while (true) {
            boolean zEquals = ag5Var2.equals(ag5Var);
            Object obj = ag5Var2.a;
            if (zEquals) {
                return null;
            }
            ArrayList arrayList = ag5Var2.b;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? ag5Var2.b.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            ag5 ag5Var3 = ag5Var2.d;
            ag5Var3.c = ag5Var2.c;
            ag5Var2.c.d = ag5Var3;
            ((HashMap) this.c).remove(obj);
            ((sp8) obj).a();
            ag5Var2 = ag5Var2.d;
        }
    }

    public void H(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!((HashSet) this.b).remove(mediaCodec) || (loudnessCodecController = (LoudnessCodecController) this.c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void I(int i) {
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) this.c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i, g44.a, new o67());
        this.c = loudnessCodecControllerCreate;
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec((MediaCodec) it.next())) {
                it.remove();
            }
        }
    }

    public void J() {
        kotlinx.coroutines.Job wzaVar = (kotlinx.coroutines.Job) this.b;
        iu iuVar = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        this.c = new cu(x2f.a, Float.valueOf(0.0f), iuVar, 60);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void K(float f, jz3 jz3Var, kotlinx.coroutines.CoroutineScope ye3Var) {
        if (f <= jz3Var.k0(1.0f)) {
            return;
        }
        rqa rqaVarD = mce.d();
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        Object[] objArr = 0;
        Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
        rqa rqaVarF = mce.f(rqaVarD);
        try {
            float fFloatValue = ((Number) ((jra) ((cu) this.c).b).getValue()).floatValue();
            kotlinx.coroutines.Job wzaVar = (kotlinx.coroutines.Job) this.b;
            if (wzaVar != null) {
                wzaVar.cancel(null);
            }
            cu cuVar = (cu) this.c;
            if (cuVar.f) {
                this.c = gpc.c(cuVar, fFloatValue - f, 0.0f, 30);
            } else {
                this.c = new cu(x2f.a, Float.valueOf(-f), objArr == true ? 1 : 0, 60);
            }
            this.b = qce.f(ye3Var, null, null, new q25(this, lc3Var, 9), 3);
        } finally {
            mce.h(rqaVarD, rqaVarF, function1E);
        }
    }

    public void a(ij8 ij8Var) {
        ((ConcurrentHashMap) this.b).put(((t87) this.c).c(ij8Var), ij8Var);
    }

    @Override // defpackage.ob
    public void b(Object obj) {
        LineLoginResult lineLoginResultB;
        ActivityResult activityResult = (ActivityResult) obj;
        oh1 oh1Var = (oh1) this.c;
        activityResult.getClass();
        Object obj2 = ((z79) this.b).a;
        if (obj2 == null) {
            x16.j("launcher");
            throw null;
        }
        ((xb) obj2).b();
        if (oh1Var.t() instanceof c08) {
            Intent intent = activityResult.b;
            if (intent == null) {
                lineLoginResultB = LineLoginResult.b("Callback intent is null");
            } else {
                int i = LineAuthenticationActivity.d;
                lineLoginResultB = (LineLoginResult) intent.getParcelableExtra("authentication_result");
                if (lineLoginResultB == null) {
                    lineLoginResultB = LineLoginResult.b("Authentication result is not found.");
                }
            }
            oh1Var.resumeWith(lineLoginResultB);
        }
    }

    @Override // defpackage.h6b
    public void c(g6b g6bVar) {
        pq7 pq7Var = (pq7) this.c;
        pq7Var.a();
        vq7 vq7Var = (vq7) g6bVar.b;
        Object[] objArr = vq7Var.b;
        long[] jArr = vq7Var.c;
        int i = vq7Var.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((xj6) this.b).b(obj);
            int iE = pq7Var.e(0, objB);
            if (iE == 7) {
                g6bVar.remove(obj);
            } else {
                pq7Var.h(iE + 1, objB);
            }
            i = i2;
        }
    }

    @Override // defpackage.h6b
    public boolean d(Object obj, Object obj2) {
        xj6 xj6Var = (xj6) this.b;
        return x16.d(xj6Var.b(obj), xj6Var.b(obj2));
    }

    public void e(jj8 jj8Var) {
        ((ConcurrentHashMap) this.b).put(((u87) this.c).c(jj8Var), jj8Var);
    }

    @Override // defpackage.z8a
    public int f(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
        if (textRunCursor == -1 || ((TextPaint) this.c).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    @Override // defpackage.z8a
    public int g(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
        if (textRunCursor == -1 || ((TextPaint) this.c).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
            return -1;
        }
        return textRunCursor;
    }

    @Override // defpackage.my8
    public Object get() {
        return new pi7((Context) ((mp3) this.b).a, (qp2) ((ri9) this.c).get());
    }

    public void h(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.h(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void i(boolean z) {
        j jVar = (j) this.c;
        Context context = jVar.u.Y;
        Fragment fragment = jVar.w;
        if (fragment != null) {
            fragment.k().m.i(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    @Override // defpackage.z8a
    public int j(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 2);
    }

    @Override // defpackage.z8a
    public int k(int i) {
        TextPaint textPaint = (TextPaint) this.c;
        CharSequence charSequence = (CharSequence) this.b;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i, 0);
    }

    public void l(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.l(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void m(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.m(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void n(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.n(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void o(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.o(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    @Override // defpackage.e28
    public int originalToTransformed(int i) {
        List list = (List) this.b;
        int i2 = 0;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() < i && (i2 = i2 + 1) < 0) {
                    at2.o();
                    throw null;
                }
            }
        }
        return i + i2;
    }

    public void p(boolean z) {
        j jVar = (j) this.c;
        Context context = jVar.u.Y;
        Fragment fragment = jVar.w;
        if (fragment != null) {
            fragment.k().m.p(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void q(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.q(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void r(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.r(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    @Override // defpackage.x40
    public z40 s(eg4 eg4Var, Looper looper, y40 y40Var, ip4 ip4Var) {
        return new mo5((Context) this.b, eg4Var, y40Var, (fm3) this.c, ip4Var.b);
    }

    public void t(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.t(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 8:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                ag5 ag5Var = (ag5) this.b;
                ag5 ag5Var2 = ag5Var.c;
                boolean z = false;
                while (!ag5Var2.equals(ag5Var)) {
                    sb.append('{');
                    sb.append(ag5Var2.a);
                    sb.append(':');
                    ArrayList arrayList = ag5Var2.b;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    ag5Var2 = ag5Var2.c;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.e28
    public int transformedToOriginal(int i) {
        int i2 = 0;
        while (i2 < ((String) this.c).length()) {
            int i3 = i2 + 1;
            if (originalToTransformed(i3) > i) {
                break;
            }
            i2 = i3;
        }
        return i2;
    }

    public void u(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.u(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void v(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.v(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public void w(Fragment fragment, View view, boolean z) {
        Fragment fragment2 = ((j) this.c).w;
        if (fragment2 != null) {
            fragment2.k().m.w(fragment, view, true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
                j jVar = (j) this.c;
                if (fragment == ((Fragment) q45Var.b)) {
                    q45 q45Var2 = jVar.m;
                    synchronized (((CopyOnWriteArrayList) q45Var2.b)) {
                        try {
                            int size = ((CopyOnWriteArrayList) q45Var2.b).size();
                            for (int i = 0; i < size; i++) {
                                if (((w45) ((CopyOnWriteArrayList) q45Var2.b).get(i)).a == q45Var) {
                                    ((CopyOnWriteArrayList) q45Var2.b).remove(i);
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    j55.k(view, (FrameLayout) q45Var.c);
                } else {
                    continue;
                }
            }
        }
    }

    public void x(boolean z) {
        Fragment fragment = ((j) this.c).w;
        if (fragment != null) {
            fragment.k().m.x(true);
        }
        for (w45 w45Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                w45Var.getClass();
            } else {
                q45 q45Var = w45Var.a;
            }
        }
    }

    public byte[] y(byte[] bArr) {
        int length = bArr.length;
        d77 d77Var = (d77) this.c;
        int i = d77Var.j;
        e96 e96Var = d77Var.a;
        if (length != i) {
            in3.n("encapsulation wrong length");
            return null;
        }
        f77 f77Var = (f77) this.b;
        int i2 = d77Var.i;
        byte[] encoded = f77Var.getEncoded();
        byte[] bArr2 = new byte[64];
        d77 d77Var2 = (d77) e96Var.b;
        int i3 = d77Var2.b;
        cv5 cv5Var = new cv5(i3);
        cv5 cv5Var2 = new cv5(i3);
        short[] sArr = new short[256];
        r87 r87Var = new r87(8);
        short[] sArr2 = (short[]) r87Var.b;
        r87[] r87VarArr = (r87[]) cv5Var.b;
        int i4 = 8;
        if (r87VarArr.length == 4) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < r87VarArr.length) {
                int i7 = i5;
                int i8 = 0;
                while (i8 < 32) {
                    int i9 = bArr[i6] & 255;
                    int i10 = i8;
                    int i11 = bArr[i6 + 1] & 255;
                    short s = (short) (i9 | (((short) i11) << 8));
                    int i12 = i11 >> 3;
                    int i13 = bArr[i6 + 2] & 255;
                    short s2 = (short) (i12 | (((short) i13) << 5));
                    int i14 = (i13 >> 6) | (((short) (bArr[i6 + 3] & 255)) << 2);
                    int i15 = bArr[i6 + 4] & 255;
                    short s3 = (short) (i14 | ((short) (i15 << 10)));
                    int i16 = i15 >> 1;
                    int i17 = bArr[i6 + 5] & 255;
                    short s4 = (short) (i16 | (((short) i17) << 7));
                    int i18 = i17 >> 4;
                    int i19 = bArr[i6 + 6] & 255;
                    short s5 = (short) (i18 | (((short) i19) << 4));
                    int i20 = (i19 >> 7) | (((short) (bArr[i6 + 7] & 255)) << 1);
                    int i21 = bArr[i6 + 8] & 255;
                    short s6 = (short) (i20 | ((short) (i21 << 9)));
                    int i22 = i21 >> 2;
                    int i23 = bArr[i6 + 9] & 255;
                    short s7 = (short) (i22 | (((short) i23) << 6));
                    short s8 = (short) ((i23 >> 5) | (((short) (bArr[i6 + 10] & 255)) << 3));
                    short[] sArr3 = new short[i4];
                    sArr3[0] = s;
                    sArr3[1] = s2;
                    sArr3[2] = s3;
                    sArr3[3] = s4;
                    sArr3[4] = s5;
                    sArr3[5] = s6;
                    sArr3[6] = s7;
                    sArr3[7] = s8;
                    i6 += 11;
                    int i24 = 0;
                    while (i24 < 8) {
                        int i25 = i24;
                        ((short[]) r87VarArr[i7].b)[(i10 * 8) + i24] = (short) ((((sArr3[i25] & 2047) * 3329) + 1024) >> 11);
                        i24 = i25 + 1;
                    }
                    i8 = i10 + 1;
                    i4 = 8;
                }
                i5 = i7 + 1;
                i4 = 8;
            }
        } else {
            int i26 = 0;
            int i27 = 0;
            while (i26 < r87VarArr.length) {
                int i28 = i26;
                int i29 = 0;
                while (i29 < 64) {
                    int i30 = bArr[i27] & 255;
                    int i31 = bArr[i27 + 1] & 255;
                    short s9 = (short) (i30 | ((short) (i31 << 8)));
                    int i32 = i31 >> 2;
                    int i33 = bArr[i27 + 2] & 255;
                    short s10 = (short) (i32 | ((short) (i33 << 6)));
                    int i34 = i33 >> 4;
                    int i35 = bArr[i27 + 3] & 255;
                    short s11 = (short) (i34 | ((short) (i35 << 4)));
                    short s12 = (short) ((i35 >> 6) | ((short) ((bArr[i27 + 4] & 255) << 2)));
                    int i36 = i27;
                    short[] sArr4 = {s9, s10, s11, s12};
                    int i37 = i36 + 5;
                    int i38 = 0;
                    for (int i39 = 4; i38 < i39; i39 = 4) {
                        int i40 = i38;
                        ((short[]) r87VarArr[i28].b)[(i29 * 4) + i38] = (short) ((((sArr4[i40] & 1023) * 3329) + 512) >> 10);
                        i38 = i40 + 1;
                    }
                    i29++;
                    i27 = i37;
                }
                i26 = i28 + 1;
            }
        }
        int i41 = d77Var2.e;
        if (i3 == 4) {
            int i42 = 0;
            while (i42 < 32) {
                int i43 = bArr[i41] & 255;
                byte b = (byte) i43;
                int i44 = bArr[i41 + 1] & 255;
                byte b2 = (byte) ((i43 >> 5) | (i44 << 3));
                int i45 = i41;
                byte b3 = (byte) (i44 >> 2);
                int i46 = bArr[i45 + 2] & 255;
                byte b4 = (byte) ((i44 >> 7) | (i46 << 1));
                int i47 = i46 >> 4;
                int i48 = bArr[i45 + 3] & 255;
                byte b5 = (byte) (i47 | (i48 << 4));
                byte b6 = (byte) (i48 >> 1);
                int i49 = i48 >> 6;
                int i50 = bArr[i45 + 4] & 255;
                byte b7 = (byte) (i49 | (i50 << 2));
                byte b8 = (byte) (i50 >> 3);
                int i51 = i42;
                byte[] bArr3 = {b, b2, b3, b4, b5, b6, b7, b8};
                int i52 = i45 + 5;
                int i53 = 0;
                for (int i54 = 8; i53 < i54; i54 = 8) {
                    sArr[(i51 * 8) + i53] = (short) ((((bArr3[i53] & 31) * 3329) + 16) >> 5);
                    i53++;
                }
                i42 = i51 + 1;
                i41 = i52;
            }
        } else {
            for (int i55 = 0; i55 < 128; i55++) {
                int i56 = i55 * 2;
                byte b9 = bArr[i41];
                sArr[i56] = (short) (((((short) (b9 & 15)) * 3329) + 8) >> 4);
                sArr[i56 + 1] = (short) (((((short) ((b9 & 255) >> 4)) * 3329) + 8) >> 4);
                i41++;
            }
        }
        cv5Var2.m(encoded, 0);
        cv5Var.y();
        cv5.x(r87Var, cv5Var2, cv5Var, d77Var2);
        r87Var.v();
        for (int i57 = 0; i57 < 256; i57++) {
            sArr2[i57] = (short) (sArr[i57] - sArr2[i57]);
        }
        r87Var.w();
        r87Var.h();
        for (int i58 = 0; i58 < 32; i58++) {
            bArr2[i58] = 0;
            for (int i59 = 0; i59 < 8; i59++) {
                short s13 = sArr2[(i58 * 8) + i59];
                bArr2[i58] = (byte) (((byte) ((((s13 - 2497) & (832 - s13)) >>> 31) << i59)) | bArr2[i58]);
            }
        }
        System.arraycopy(encoded, i2 - 64, bArr2, 32, 32);
        byte[] bArr4 = new byte[64];
        d77.d(bArr2, bArr4);
        byte[] bArrZ = e96Var.z(d77Var.h, encoded, bArr2, bArr4);
        int length2 = bArrZ.length ^ bArr.length;
        for (int i60 = 0; i60 != bArrZ.length; i60++) {
            length2 |= bArr[i60] ^ bArrZ[i60];
        }
        int i61 = length2 & 255;
        int i62 = 32;
        byte[] bArr5 = new byte[32];
        cn9 cn9Var = new cn9(256);
        cn9Var.update(encoded, i2 - 32, 32);
        cn9Var.update(bArr, 0, d77Var.j);
        cn9Var.n(bArr5, 0, 32);
        int i63 = (0 - i61) >> 24;
        int i64 = 0;
        while (i64 != i62) {
            bArr4[i64] = (byte) ((bArr5[i64] & i63) | (bArr4[i64] & (~i63)));
            i64++;
            i62 = 32;
        }
        return o2d.k(bArr4, 0, i62);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public CctBackendFactory z(String str) {
        Bundle bundle;
        Object obj;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.c = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public q45(f77 f77Var) {
        this.a = 20;
        this.b = f77Var;
        this.c = d77.c((e77) f77Var.b);
    }

    public /* synthetic */ q45(Object obj, int i) {
        this.a = i;
        this.b = obj;
        this.c = null;
    }

    public /* synthetic */ q45(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public q45(qp2 qp2Var) {
        this.a = 29;
        t10 t10Var = new t10();
        t10Var.a = new ArrayList();
        t10Var.b = new HashSet();
        t10Var.c = qp2Var;
        this.c = new qa9(1);
        this.b = t10Var;
    }

    public q45(yg6 yg6Var, bd7 bd7Var) {
        this.a = 13;
        this.b = yg6Var;
        this.c = androidx.compose.runtime.j.f(bd7Var);
    }

    public q45(g1 g1Var, Class cls) {
        this.a = 15;
        if (!((Map) g1Var.b).keySet().contains(cls) && !Void.class.equals(cls)) {
            in3.n(ig0.j("Given internalKeyMananger ", g1Var.toString(), " does not support primitive class ", cls.getName()));
            throw null;
        }
        this.b = g1Var;
        this.c = cls;
    }

    public q45(to7 to7Var, cq2 cq2Var, yi7 yi7Var) {
        this.a = 28;
        tu5 tu5Var = new tu5(cq2Var, yi7Var, new wy0(18));
        this.b = to7Var;
        this.c = tu5Var;
    }

    public q45(hn1 hn1Var, ri9 ri9Var, xi7 xi7Var) {
        this.a = 27;
        wy0 wy0Var = new wy0(17);
        t10 t10Var = new t10();
        t10Var.a = ri9Var;
        t10Var.b = wy0Var;
        t10Var.c = new ConcurrentHashMap();
        this.b = hn1Var;
        this.c = t10Var;
    }

    public q45(u87 u87Var) {
        this.a = 23;
        this.b = new ConcurrentHashMap();
        this.c = u87Var;
    }

    public q45(j jVar) {
        this.a = 1;
        this.b = new CopyOnWriteArrayList();
        this.c = jVar;
    }

    public q45(t87 t87Var) {
        this.a = 22;
        this.b = new ConcurrentHashMap();
        this.c = t87Var;
    }

    public q45(kotlinx.coroutines.Job wzaVar, ft7 ft7Var) {
        this.a = 21;
        ft7Var.getClass();
        this.b = wzaVar;
        this.c = ft7Var;
    }

    public q45(xj6 xj6Var) {
        this.a = 16;
        this.b = xj6Var;
        pq7 pq7Var = m18.a;
        this.c = new pq7();
    }

    public q45(Animator animator) {
        this.a = 0;
        this.b = null;
        this.c = animator;
    }

    public q45(ArrayList arrayList, ArrayList arrayList2) {
        this.a = 5;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public q45(int i, int i2) {
        this.a = 5;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public q45(int i, int i2, int i3) {
        this.a = 5;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public q45(j55 j55Var, Fragment fragment, FrameLayout frameLayout) {
        this.a = 2;
        this.b = fragment;
        this.c = frameLayout;
    }

    public q45(Set set) {
        this.a = 12;
        this.b = set;
        this.c = new SnapshotStateList();
    }
}
