package defpackage;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.CancellationSignal;
import android.util.Log;
import android.view.ScrollCaptureSession;
import androidx.camera.core.ImageCaptureException;
import androidx.core.telecom.CallException;
import androidx.lifecycle.LifecycleDestroyedException;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class mn extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public final /* synthetic */ Object e;
    public Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn(lka lkaVar, jz4 jz4Var, ir7 ir7Var, Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.a = 29;
        this.d = lkaVar;
        this.e = jz4Var;
        this.f = ir7Var;
        this.c = obj;
    }

    private final Object h(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i == 1) {
                ac5.d(obj);
                return obj;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        qu3 c = ((xu3) this.c).m().c((List) this.d, (List) this.e, (List) this.f);
        this.b = 1;
        Object w = ((yy2) c).w(this);
        af3 af3Var = af3.a;
        return w == af3Var ? af3Var : w;
    }

    private final Object p(Object obj) {
        Object ce9Var;
        int i = this.b;
        try {
            if (i == 0) {
                ac5.d(obj);
                pwa pwaVar = (pwa) this.d;
                String str = (String) this.e;
                Map map = (Map) this.f;
                this.c = null;
                this.b = 1;
                obj = pwaVar.a(str, map, this);
                af3 af3Var = af3.a;
                if (obj == af3Var) {
                    return af3Var;
                }
            } else {
                if (i != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
            }
            ce9Var = (f04) obj;
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        Throwable a = ee9.a(ce9Var);
        if (a == null) {
            return ce9Var;
        }
        String message = a.getMessage();
        if (message == null) {
            message = a.getClass().getSimpleName();
        }
        return new f04(false, "internal_error", "execution failed: ".concat(message), r96.a, vj4.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        if (((defpackage.tn6) r10).d.compareTo(defpackage.ym6.e) >= 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a6, code lost:
    
        if (r3.s() == r4) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object q(Object obj) {
        wz2 wz2Var;
        int i = this.b;
        int i2 = 2;
        af3 af3Var = af3.a;
        if (i == 0) {
            ac5.d(obj);
            wz2Var = ((uy) ((vp) this.e).b).b.J;
            if (wz2Var == null) {
                return Boolean.FALSE;
            }
            an6 lifecycle = wz2Var.getLifecycle();
            as3 as3Var = j54.a;
            mh5 mh5Var = z77.a.f;
            boolean s = mh5Var.s(getContext());
            if (!s) {
                if (((tn6) lifecycle).d == ym6.a) {
                    throw new LifecycleDestroyedException(null);
                }
            }
            oj0 oj0Var = new oj0(4);
            this.c = wz2Var;
            this.d = null;
            this.b = 1;
            oh1 oh1Var = new oh1(1, pia.c(this));
            oh1Var.u();
            ar3 ar3Var = new ar3(lifecycle, oh1Var, oj0Var);
            if (s) {
                mh5Var.f(tj4.a, new j85(14, lifecycle, ar3Var));
            } else {
                lifecycle.a(ar3Var);
            }
            oh1Var.w(new z23(i2, mh5Var, lifecycle, ar3Var));
        } else {
            if (i != 1) {
                if (i == 2) {
                    ac5.d(obj);
                    return obj;
                }
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wz2Var = (wz2) this.c;
            ac5.d(obj);
        }
        String str = (String) this.f;
        this.c = wz2Var;
        this.d = str;
        this.b = 2;
        oh1 oh1Var2 = new oh1(1, pia.c(this));
        oh1Var2.u();
        CancellationSignal cancellationSignal = new CancellationSignal();
        BiometricPrompt.Builder title = new BiometricPrompt.Builder(wz2Var).setTitle(str);
        title.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            title.setAllowedAuthenticators(33023);
        } else {
            title.setDeviceCredentialAllowed(true);
        }
        title.build().authenticate(cancellationSignal, wz2Var.getMainExecutor(), new j04(oh1Var2));
        oh1Var2.w(new h6(cancellationSignal, 3));
        Object s2 = oh1Var2.s();
        return s2 == af3Var ? af3Var : s2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002f -> B:5:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object s(Object obj) {
        z24 z24Var = (z24) this.d;
        kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
        int i = this.b;
        if (i == 0) {
            ac5.d(obj);
            if (zye.h(ye3Var)) {
            }
            return kxb.a;
        }
        if (i != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        if (zye.h(ye3Var)) {
            k34 k34Var = (k34) this.e;
            if (z24Var == k34Var.n) {
                if (!k34Var.e(z24Var)) {
                    List list = k34.A;
                    a3b a3bVar = (a3b) z24Var;
                    if (u3d.b() - a3bVar.g > 3.0d) {
                        a3bVar.c(((a34) this.f).c());
                        a3bVar.g = u3d.b();
                    }
                }
                if (zye.h(ye3Var)) {
                    this.c = ye3Var;
                    this.b = 1;
                    Object c = k1f.c(100L, this);
                    af3 af3Var = af3.a;
                    if (c == af3Var) {
                        return af3Var;
                    }
                    if (zye.h(ye3Var)) {
                    }
                }
            }
        }
        return kxb.a;
    }

    private final Object t(Object obj) {
        kotlinx.coroutines.CoroutineScope ye3Var;
        int i = this.b;
        kotlin.coroutines.Continuation<?> lc3Var = null;
        if (i == 0) {
            ac5.d(obj);
            kotlinx.coroutines.CoroutineScope ye3Var2 = (kotlinx.coroutines.CoroutineScope) this.c;
            qce.f(ye3Var2, null, null, new e63((hl3) this.e, ye3Var2, lc3Var, 21), 3);
            s0b s0bVar = (s0b) this.d;
            r50 r50Var = new r50((mz4) this.f, 11);
            this.c = ye3Var2;
            this.b = 1;
            Object collect = s0bVar.collect(r50Var, this);
            af3 af3Var = af3.a;
            if (collect == af3Var) {
                return af3Var;
            }
            ye3Var = ye3Var2;
        } else {
            if (i != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
            ac5.d(obj);
        }
        zye.d(ye3Var, null);
        return kxb.a;
    }

    private final Object u(Object obj) {
        ir7 ir7Var = (ir7) this.e;
        jka jkaVar = (jka) this.c;
        int i = this.b;
        if (i == 0) {
            ac5.d(obj);
            int ordinal = jkaVar.ordinal();
            if (ordinal == 0) {
                jz4 jz4Var = (jz4) this.d;
                this.c = null;
                this.b = 1;
                Object collect = jz4Var.collect(ir7Var, this);
                af3 af3Var = af3.a;
                if (collect == af3Var) {
                    return af3Var;
                }
            } else if (ordinal != 1) {
                if (ordinal != 2) {
                    d21.g();
                    return null;
                }
                Object obj2 = this.f;
                if (obj2 == p0f.a) {
                    ir7Var.c();
                } else {
                    ir7Var.d(obj2);
                }
            }
        } else {
            if (i != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kxb.a;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                mn mnVar = new mn((Function1) this.d, (nn) obj2, (fm6) this.f, lc3Var, 0);
                mnVar.c = obj;
                return mnVar;
            case 1:
                return new mn(this.c, (ur) this.d, (androidx.compose.runtime.MutableState<Object>) obj2, (androidx.compose.runtime.MutableState<Object>) this.f, lc3Var, 1);
            case 2:
                mn mnVar2 = new mn((String) this.d, (Long) obj2, (s09) this.f, lc3Var, 2);
                mnVar2.c = obj;
                return mnVar2;
            case 3:
                return new mn((File) this.c, (String) this.d, (x80) obj2, (cb0) this.f, lc3Var, 3);
            case 4:
                return new mn((za0) this.c, (File) this.d, (cb0) obj2, (String) this.f, lc3Var, 4);
            case 5:
                return new mn((Function3) this.c, (String) this.d, (String) obj2, (za0) this.f, lc3Var, 5);
            case 6:
                return new mn((String) this.d, (q00) obj2, (androidx.compose.runtime.MutableState<Object>) this.f, lc3Var, 6);
            case 7:
                mn mnVar3 = new mn((z79) this.d, (xy2) obj2, (xy2) this.f, lc3Var, 7);
                mnVar3.c = obj;
                return mnVar3;
            case 8:
                return new mn(lc3Var, (mj1) this.c, (ArrayList) this.d, (ArrayList) obj2);
            case 9:
                return new mn((hz5) this.c, (List) this.d, (eo4) obj2, (sl1) this.f, lc3Var, 9);
            case 10:
                return new mn((kotlin.jvm.functions.Function2<Object, Object, Object>) this.c, (List) this.d, (hr1) obj2, (LinkedHashMap) this.f, lc3Var, 10);
            case 11:
                return new mn((qu3) this.c, (androidx.compose.runtime.MutableState<Object>) this.d, (androidx.compose.runtime.MutableState<Object>) obj2, (androidx.compose.runtime.MutableState<Object>) this.f, lc3Var, 11);
            case 12:
                return new mn((kotlin.jvm.functions.Function0<Object>) this.c, (ur) this.d, (kotlin.jvm.functions.Function0<Object>) obj2, (androidx.compose.runtime.MutableState<Object>) this.f, lc3Var, 12);
            case 13:
                return new mn((ur) this.c, (eb2) this.d, (eb2) obj2, (androidx.compose.runtime.MutableState<Object>) this.f, lc3Var, 13);
            case 14:
                mn mnVar4 = new mn((ur) this.d, (kotlin.jvm.functions.Function0<Object>) obj2, (ur) this.f, lc3Var, 14);
                mnVar4.c = obj;
                return mnVar4;
            case 15:
                return new mn((ti2) this.c, (dy5) this.d, (dn2) obj2, (kotlinx.coroutines.CoroutineScope) this.f, lc3Var, 15);
            case 16:
                return new mn((cr6) this.c, (ytb) this.d, (ytb) obj2, (dr6) this.f, lc3Var, 16);
            case 17:
                return new mn((v13) this.c, (ScrollCaptureSession) this.d, (Rect) obj2, (Consumer) this.f, lc3Var, 17);
            case 18:
                mn mnVar5 = new mn((q92) this.d, (String) obj2, (jx1) this.f, lc3Var, 18);
                mnVar5.c = obj;
                return mnVar5;
            case 19:
                mn mnVar6 = new mn((c53) obj2, (x80) this.f, lc3Var, 19);
                mnVar6.c = obj;
                return mnVar6;
            case 20:
                mn mnVar7 = new mn((e04) this.d, (p04) obj2, (nea) this.f, lc3Var, 20);
                mnVar7.c = obj;
                return mnVar7;
            case 21:
                mn mnVar8 = new mn((c53) this.d, (String) obj2, (Map) this.f, lc3Var, 21);
                mnVar8.c = obj;
                return mnVar8;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new mn((xu3) this.c, lc3Var, (Map) this.d, (nzb) obj2, (g43) this.f, 22);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new mn((xu3) this.c, lc3Var, (List) this.d, (List) obj2, (List) this.f, 23);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                mn mnVar9 = new mn((pwa) this.d, (String) obj2, (Map) this.f, lc3Var, 24);
                mnVar9.c = obj;
                return mnVar9;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new mn((vp) obj2, (String) this.f, lc3Var, 25);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                mn mnVar10 = new mn((z24) this.d, (k34) obj2, (a34) this.f, lc3Var, 26);
                mnVar10.c = obj;
                return mnVar10;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                mn mnVar11 = new mn((s0b) this.d, (hl3) obj2, (mz4) this.f, lc3Var, 27);
                mnVar11.c = obj;
                return mnVar11;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                mn mnVar12 = new mn((jz4) this.d, (ir7) obj2, this.f, lc3Var, 28);
                mnVar12.c = obj;
                return mnVar12;
            default:
                return new mn((lka) this.d, (jz4) obj2, (ir7) this.f, this.c, lc3Var);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                ((mn) create((oo) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return af3.a;
            case 1:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 2:
                return ((mn) create((q92) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 3:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 4:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 5:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 6:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 7:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 8:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 9:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 10:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 11:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 12:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 13:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 14:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 15:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 16:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 17:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 18:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 19:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 20:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 21:
                return ((mn) create((String) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((mn) create((jka) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            default:
                return ((mn) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x02b4, code lost:
    
        if (defpackage.ur.a(r1, new java.lang.Float(0.0f), (defpackage.ytb) r12, null, null, r23, 12) == r11) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0360, code lost:
    
        if (defpackage.ur.a(r0, r1, r2, null, null, r23, 12) == r11) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:?, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x033a, code lost:
    
        if (defpackage.k1f.c(800, r23) == r11) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0391, code lost:
    
        if (r0.g(r23, r1) == r11) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x041e, code lost:
    
        if (defpackage.ur.a(r0, r1, r2, null, null, r23, 12) == r11) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:?, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x03ea, code lost:
    
        if (defpackage.k1f.c(r0, r23) == r11) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        if (defpackage.nd0.c(r1, r2, r23) == r11) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x068a, code lost:
    
        if (defpackage.ucd.l(r1, r23) == r11) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0171, code lost:
    
        if (r1.e(r2, r0, r23) == r11) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0173, code lost:
    
        r9 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x015e, code lost:
    
        if (r0 == r11) goto L80;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c2 A[Catch: all -> 0x018b, TryCatch #7 {all -> 0x018b, blocks: (B:96:0x0185, B:98:0x01ba, B:100:0x01c2, B:102:0x0195, B:104:0x019b, B:107:0x01a6, B:111:0x01ce), top: B:95:0x0185 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x01b6 -> B:86:0x01ba). Please report as a decompilation issue!!! */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object P;
        Object s;
        Object g;
        Object obj2;
        Object w;
        z79 z79Var;
        u79 u79Var;
        Object c;
        AutoCloseable autoCloseable;
        Object invoke;
        Map d;
        Object await;
        cr6 cr6Var;
        Object a;
        File file;
        Object m;
        Object c2;
        Object y;
        int i = this.a;
        int i2 = 6;
        int i3 = 3;
        int i4 = 4;
        int i5 = 2;
        Object obj3 = kxb.a;
        Object obj4 = af3.a;
        Object obj5 = this.e;
        kotlinx.coroutines.Job wzaVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (i) {
            case 0:
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    ln lnVar = new ln((oo) this.c, (Function1) this.d, (nn) obj5, (fm6) this.f, null, 0);
                    this.b = 1;
                    if (zye.e(lnVar, this) == obj4) {
                        return obj4;
                    }
                } else {
                    if (i6 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                lo3.c();
                return null;
            case 1:
                ur urVar = (ur) this.d;
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    if (x16.d(this.c, ((jra) urVar.e).getValue())) {
                        return obj3;
                    }
                    ur urVar2 = (ur) this.d;
                    Object obj6 = this.c;
                    gya gyaVar = wr.a;
                    bu buVar = (bu) ((androidx.compose.runtime.MutableState<Object>) obj5).getValue();
                    this.b = 1;
                    if (ur.a(urVar2, obj6, buVar, null, null, this, 12) == obj4) {
                        return obj4;
                    }
                } else {
                    if (i7 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) this.f;
                gya gyaVar2 = wr.a;
                Function1 function1 = (Function1) lr7Var.getValue();
                if (function1 == null) {
                    return obj3;
                }
                function1.invoke(urVar.e());
                return obj3;
            case 2:
                q92 q92Var = (q92) this.c;
                int i8 = this.b;
                if (i8 != 0) {
                    if (i8 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    P = obj;
                    return (Boolean) P;
                }
                ac5.d(obj);
                if (!(q92Var instanceof q92)) {
                    q92Var = null;
                }
                if (q92Var != null) {
                    String str = (String) this.d;
                    long longValue = ((Long) obj5).longValue();
                    Integer num = ((s09) this.f).f;
                    this.c = null;
                    this.b = 1;
                    P = q92Var.P(new xv0(str, longValue, num, 1), this);
                    if (P == obj4) {
                        return obj4;
                    }
                    return (Boolean) P;
                }
                return null;
            case 3:
                int i9 = this.b;
                if (i9 == 0) {
                    ac5.d(obj);
                    e2f e2fVar = e2f.e;
                    File file2 = (File) this.c;
                    String str2 = (String) this.d;
                    this.b = 1;
                    s = e2fVar.s(file2, str2, this);
                    if (s == obj4) {
                        return obj4;
                    }
                } else {
                    if (i9 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    s = obj;
                }
                Bitmap bitmap = (Bitmap) s;
                if (bitmap == null) {
                    return obj3;
                }
                cb0 cb0Var = (cb0) this.f;
                za0 za0Var = ((x80) obj5).q;
                if (za0Var == null) {
                    return obj3;
                }
                za0Var.o(cb0Var.a, bitmap);
                return obj3;
            case 4:
                za0 za0Var2 = (za0) this.c;
                int i10 = this.b;
                if (i10 == 0) {
                    ac5.d(obj);
                    File file3 = (File) this.d;
                    String str3 = ((cb0) obj5).c;
                    this.b = 1;
                    za0Var2.getClass();
                    if (x16.d(str3, "file")) {
                        e2f e2fVar2 = e2f.e;
                        Set set = pa2.j;
                        String name = file3.getName();
                        name.getClass();
                        g = e2fVar2.s(file3, ome.e(name), this);
                    } else {
                        g = x16.d(str3, "video") ? qce.g(j54.a, new d90(file3, objArr2 == true ? 1 : 0, i3), this) : x16.d(str3, "image") ? qce.g(j54.a, new d90(file3, objArr == true ? 1 : 0, i4), this) : null;
                    }
                    if (g == obj4) {
                        return obj4;
                    }
                } else {
                    if (i10 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    g = obj;
                }
                Bitmap bitmap2 = (Bitmap) g;
                if (bitmap2 == null) {
                    return obj3;
                }
                za0Var2.o((String) this.f, bitmap2);
                return obj3;
            case 5:
                String str4 = (String) obj5;
                za0 za0Var3 = (za0) this.f;
                String str5 = (String) this.d;
                int i11 = this.b;
                if (i11 == 0) {
                    ac5.d(obj);
                    Function3 function3 = (Function3) this.c;
                    this.b = 1;
                    if (function3.invoke(str5, str4, this) == obj4) {
                        return obj4;
                    }
                } else {
                    if (i11 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                ia0 ia0Var = (ia0) za0Var3.A.get(str5);
                if (ia0Var == null) {
                    return obj3;
                }
                za0Var3.z.remove(str5);
                za0Var3.y.remove(str5);
                ia0Var.c.invoke(str4);
                return obj3;
            case 6:
                androidx.compose.runtime.MutableState<Object> lr7Var2 = (androidx.compose.runtime.MutableState<Object>) this.f;
                int i12 = this.b;
                if (i12 == 0) {
                    ac5.d(obj);
                    String str6 = (String) this.d;
                    obj2 = b04.a;
                    if (str6 == null || ((q00) obj5) == null) {
                        lr7Var2.setValue(obj2);
                        return obj3;
                    }
                    this.c = lr7Var2;
                    this.b = 1;
                    if (obj2 == obj4) {
                        return obj4;
                    }
                } else {
                    if (i12 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lr7Var2 = (androidx.compose.runtime.MutableState<Object>) this.c;
                    ac5.d(obj);
                    obj2 = obj;
                }
                lr7Var2.setValue((c04) obj2);
                return obj3;
            case 7:
                z79 z79Var2 = (z79) this.d;
                int i13 = this.b;
                if (i13 == 0) {
                    ac5.d(obj);
                    kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
                    Log.i(e91.e, "addCall: pausing [" + ye3Var.t() + "] execution until the CallControl or Connection is ready");
                    this.c = z79Var2;
                    this.b = 1;
                    w = ((yy2) ((xy2) obj5)).w(this);
                    if (w == obj4) {
                        return obj4;
                    }
                    z79Var = z79Var2;
                } else {
                    if (i13 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z79 z79Var3 = (z79) this.c;
                    ac5.d(obj);
                    z79Var = z79Var3;
                    w = obj;
                }
                z79Var.a = w;
                if (!(z79Var2.a instanceof yc)) {
                    return obj3;
                }
                xy2 xy2Var = (xy2) this.f;
                if (xy2Var != null) {
                    ((yy2) xy2Var).S(obj3);
                }
                Object obj7 = z79Var2.a;
                obj7.getClass();
                int i14 = ((yc) obj7).b;
                if (i14 == 2) {
                    i2 = 2;
                } else if (i14 == 3) {
                    i2 = 3;
                } else if (i14 == 4) {
                    i2 = 4;
                } else if (i14 == 5) {
                    i2 = 5;
                } else if (i14 != 6) {
                    i2 = 1;
                }
                throw new CallException(i2);
            case 8:
                ArrayList arrayList = (ArrayList) this.d;
                mj1 mj1Var = (mj1) this.c;
                ArrayList arrayList2 = (ArrayList) obj5;
                int i15 = this.b;
                try {
                    try {
                        if (i15 == 0) {
                            ac5.d(obj);
                            if (sme.l(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#submitRequestInternal: Acquiring session for submitting requests");
                            }
                            u79Var = new u79();
                            td1 a2 = mj1Var.i.a();
                            this.f = u79Var;
                            this.b = 1;
                            c = a2.c(this);
                            if (c == obj4) {
                                return obj4;
                            }
                        } else {
                            if (i15 != 1) {
                                if (i15 != 2) {
                                    if (i15 == 3) {
                                        ac5.d(obj);
                                        return obj3;
                                    }
                                    in3.j("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ac5.d(obj);
                                b0c b0cVar = (b0c) mj1Var.k.getValue();
                                this.b = 3;
                                Object a3 = b0cVar.a(this);
                                if (a3 != obj4) {
                                    a3 = obj3;
                                }
                                if (a3 != obj4) {
                                    return obj3;
                                }
                                return obj4;
                            }
                            u79Var = (u79) this.f;
                            ac5.d(obj);
                            c = obj;
                        }
                        wd1 wd1Var = (wd1) autoCloseable;
                        boolean k = ofe.k(arrayList2);
                        u79Var.a = k;
                        if (k) {
                            wd1Var.i();
                        }
                        if (sme.l(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#submitRequestInternal: Submitting " + arrayList2);
                        }
                        wd1Var.l(arrayList2);
                        iad.i(autoCloseable, null);
                        if (!u79Var.a) {
                            return obj3;
                        }
                        this.f = null;
                        this.b = 2;
                        break;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            iad.i(autoCloseable, th);
                            throw th2;
                        }
                    }
                    autoCloseable = (AutoCloseable) c;
                } catch (CancellationException unused) {
                    if (sme.l(4, "CXCP")) {
                        Log.i("CXCP", "CapturePipeline#submitRequestInternal: CameraGraph.Session could not be acquired, requests may need re-submission");
                    }
                    int size = arrayList.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj8 = arrayList.get(i16);
                        i16++;
                        ((yy2) ((xy2) obj8)).g0(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", null));
                    }
                    return obj3;
                }
            case 9:
                int i17 = this.b;
                if (i17 == 0) {
                    ac5.d(obj);
                    ma maVar = ((hz5) this.c).b;
                    List list = (List) this.d;
                    eo4 eo4Var = (eo4) obj5;
                    this.b = 1;
                    tu5 tu5Var = new tu5(list);
                    maVar.a(tu5Var, eo4Var);
                    if (maVar.e(tu5Var, eo4Var, this) == obj4) {
                        return obj4;
                    }
                } else {
                    if (i17 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                ((jra) ((sl1) this.f).f).setValue(Boolean.FALSE);
                return obj3;
            case 10:
                List<String> list2 = (List) this.d;
                hr1 hr1Var = (hr1) obj5;
                mk4 mk4Var = (mk4) hr1Var.f;
                HashSet hashSet = (HashSet) hr1Var.Z;
                int i18 = this.b;
                try {
                    try {
                        if (i18 == 0) {
                            ac5.d(obj);
                            kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = (kotlin.jvm.functions.Function2<Object, Object, Object>) this.c;
                            this.b = 1;
                            invoke = q75Var.invoke(list2, this);
                            if (invoke == obj4) {
                                return obj4;
                            }
                        } else {
                            if (i18 != 1) {
                                in3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ac5.d(obj);
                            invoke = obj;
                        }
                        Map map = (Map) invoke;
                        for (String str7 : list2) {
                            str7.getClass();
                            cr1 h = hr1Var.h(str7);
                            v96 v96Var = (v96) map.get(str7);
                            h.a = (v96Var == null || (d = v96Var.d()) == null) ? fr1.a : new er1(d);
                            Integer num2 = (Integer) ((LinkedHashMap) this.f).get(str7);
                            if (num2 == null) {
                                num2 = new Integer(0);
                            }
                            h.b = num2;
                            h.c = null;
                        }
                        hashSet.removeAll(zs2.t0(list2));
                        for (String str8 : list2) {
                            str8.getClass();
                            mk4Var.c("slot:".concat(str8));
                        }
                    } catch (Exception e) {
                        if (e instanceof CancellationException) {
                            throw e;
                        }
                        long currentTimeMillis = System.currentTimeMillis() + 60000;
                        for (String str9 : list2) {
                            str9.getClass();
                            cr1 h2 = hr1Var.h(str9);
                            h2.c = new Long(currentTimeMillis);
                            if (h2.a == null) {
                                h2.a = new dr1(currentTimeMillis);
                            }
                        }
                        hashSet.removeAll(zs2.t0(list2));
                        for (String str10 : list2) {
                            str10.getClass();
                            mk4Var.c("slot:".concat(str10));
                        }
                    }
                    hr1Var.a();
                    return obj3;
                } catch (Throwable th3) {
                    hashSet.removeAll(zs2.t0(list2));
                    for (String str11 : list2) {
                        str11.getClass();
                        mk4Var.c("slot:".concat(str11));
                    }
                    hr1Var.a();
                    throw th3;
                }
            case 11:
                int i19 = this.b;
                if (i19 == 0) {
                    ac5.d(obj);
                    qu3 qu3Var = (qu3) this.c;
                    this.b = 1;
                    await = qu3Var.await(this);
                    if (await == obj4) {
                        return obj4;
                    }
                } else {
                    if (i19 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    await = obj;
                }
                l34 l34Var = (l34) await;
                boolean z = l34Var.b;
                String str12 = l34Var.a;
                if (!z) {
                    if (str12.length() <= 0) {
                        return obj3;
                    }
                    ((Function1) ((androidx.compose.runtime.MutableState<Object>) this.f).getValue()).invoke(Boolean.TRUE);
                    return obj3;
                }
                if (d4b.P(str12) && !((Boolean) ((androidx.compose.runtime.MutableState<Object>) this.d).getValue()).booleanValue()) {
                    return obj3;
                }
                ((kotlin.jvm.functions.Function0<Object>) ((androidx.compose.runtime.MutableState<Object>) obj5).getValue()).invoke();
                return obj3;
            case 12:
                int i20 = this.b;
                if (i20 == 0) {
                    ac5.d(obj);
                    long j = (long) (ld2.b.a * 1000.0d);
                    this.b = 1;
                    break;
                } else {
                    if (i20 != 1) {
                        if (i20 != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        ((kotlin.jvm.functions.Function0<Object>) obj5).invoke();
                        return obj3;
                    }
                    ac5.d(obj);
                }
                ((kotlin.jvm.functions.Function0<Object>) this.c).invoke();
                ((androidx.compose.runtime.MutableState<Object>) this.f).setValue(Boolean.TRUE);
                ur urVar3 = (ur) this.d;
                Float f = new Float(0.0f);
                ytb h3 = apc.h(140, 0, new mh3(0.42f, 0.0f, 1.0f, 1.0f), 2);
                this.b = 2;
                break;
            case 13:
                int i21 = this.b;
                if (i21 == 0) {
                    ac5.d(obj);
                    ur urVar4 = (ur) this.c;
                    Float f2 = new Float(0.0f);
                    this.b = 1;
                    break;
                } else {
                    if (i21 != 1) {
                        if (i21 == 2) {
                            ac5.d(obj);
                            return obj3;
                        }
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                ur urVar5 = (ur) this.c;
                Float f3 = new Float(1.0f);
                gya a4 = ld2.c.a();
                fz fzVar = new fz(16, (eb2) this.d, (eb2) obj5, (androidx.compose.runtime.MutableState<Object>) this.f);
                this.b = 2;
                if (ur.a(urVar5, f3, a4, null, fzVar, this, 4) != obj4) {
                    return obj3;
                }
                return obj4;
            case 14:
                kotlinx.coroutines.CoroutineScope ye3Var2 = (kotlinx.coroutines.CoroutineScope) this.c;
                int i22 = this.b;
                if (i22 == 0) {
                    ac5.d(obj);
                    qce.f(ye3Var2, null, null, new zt1((ur) this.f, objArr3 == true ? 1 : 0, i4), 3);
                    this.c = null;
                    this.b = 1;
                    break;
                } else {
                    if (i22 != 1) {
                        if (i22 != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        ((kotlin.jvm.functions.Function0<Object>) obj5).invoke();
                        return obj3;
                    }
                    ac5.d(obj);
                }
                ur urVar6 = (ur) this.d;
                Float f4 = new Float(1.0f);
                ytb h4 = apc.h(250, 0, new mh3(0.0f, 0.0f, 0.58f, 1.0f), 2);
                this.c = null;
                this.b = 2;
                break;
            case 15:
                dy5 dy5Var = (dy5) this.d;
                ti2 ti2Var = (ti2) this.c;
                int i23 = this.b;
                if (i23 != 0) {
                    if (i23 == 1) {
                        ac5.d(obj);
                        return obj3;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                v7 v7Var = ti2Var.E;
                v7Var.e = new jo2(i2, ti2Var, dy5Var);
                v7Var.f = new zn(ti2Var, 11);
                kotlinx.coroutines.CoroutineScope ye3Var3 = (kotlinx.coroutines.CoroutineScope) this.f;
                this.b = 1;
                tbd.F(ti2Var, dy5Var, (dn2) obj5, ye3Var3, this);
                return obj3 == obj4 ? obj4 : obj3;
            case 16:
                dr6 dr6Var = (dr6) this.f;
                dq7 dq7Var = dr6Var.c;
                cr6 cr6Var2 = (cr6) this.c;
                ur urVar7 = cr6Var2.c;
                int i24 = this.b;
                if (i24 == 0) {
                    ac5.d(obj);
                    if (!cr6Var2.d) {
                        this.b = 2;
                        cr6Var = cr6Var2;
                        break;
                    } else {
                        if (((Number) urVar7.e()).floatValue() >= 1.0f) {
                            return obj3;
                        }
                        Float f5 = new Float(1.0f);
                        ytb ytbVar = (ytb) this.d;
                        this.b = 1;
                        if (ur.a(urVar7, f5, ytbVar, null, null, this, 12) != obj4) {
                            return obj3;
                        }
                    }
                    return obj4;
                }
                if (i24 == 1) {
                    ac5.d(obj);
                    return obj3;
                }
                if (i24 != 2) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                cr6Var = cr6Var2;
                dr6Var.a.remove(cr6Var.a);
                ((era) dq7Var).m(((era) dq7Var).k() + 1);
                return obj3;
            case 17:
                int i25 = this.b;
                if (i25 == 0) {
                    ac5.d(obj);
                    v13 v13Var = (v13) this.c;
                    ScrollCaptureSession scrollCaptureSession = (ScrollCaptureSession) this.d;
                    Rect rect = (Rect) obj5;
                    mw5 mw5Var = new mw5(rect.left, rect.top, rect.right, rect.bottom);
                    this.b = 1;
                    a = v13Var.a(scrollCaptureSession, mw5Var, this);
                    if (a == obj4) {
                        return obj4;
                    }
                } else {
                    if (i25 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    a = obj;
                }
                ((Consumer) this.f).accept(s6f.c((mw5) a));
                return obj3;
            case 18:
                int i26 = this.b;
                try {
                    if (i26 == 0) {
                        ac5.d(obj);
                        q92 q92Var2 = (q92) this.d;
                        String str13 = (String) obj5;
                        jx1 jx1Var = (jx1) this.f;
                        this.c = null;
                        this.b = 1;
                        if (q92Var2.I(str13, jx1Var, this) == obj4) {
                            obj3 = obj4;
                        }
                    } else {
                        if (i26 != 1) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                    }
                    return obj3;
                } catch (Throwable unused2) {
                    return obj3;
                }
            case 19:
                c53 c53Var = (c53) obj5;
                kotlinx.coroutines.CoroutineScope ye3Var4 = (kotlinx.coroutines.CoroutineScope) this.c;
                int i27 = this.b;
                if (i27 == 0) {
                    ac5.d(obj);
                    if (zye.h(ye3Var4)) {
                        uk7 uk7Var = uk7.f;
                        x80 x80Var = (x80) this.f;
                        this.c = ye3Var4;
                        this.d = file;
                        this.b = 1;
                        m = uk7Var.m(file, x80Var, this);
                        if (m == obj4) {
                        }
                        if (((Boolean) m).booleanValue()) {
                        }
                    }
                    return obj3;
                }
                if (i27 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                file = (File) this.d;
                try {
                    ac5.d(obj);
                    m = obj;
                    if (((Boolean) m).booleanValue()) {
                        if (x16.d(zs2.J(c53Var.n), file)) {
                            c53Var.n.remove(0);
                        }
                        if (zye.h(ye3Var4) && (file = (File) zs2.J(c53Var.n)) != null) {
                            uk7 uk7Var2 = uk7.f;
                            x80 x80Var2 = (x80) this.f;
                            this.c = ye3Var4;
                            this.d = file;
                            this.b = 1;
                            m = uk7Var2.m(file, x80Var2, this);
                            if (m == obj4) {
                                return obj4;
                            }
                            if (((Boolean) m).booleanValue()) {
                            }
                        }
                    }
                    return obj3;
                } finally {
                    c53Var.o = null;
                }
            case 20:
                p04 p04Var = (p04) obj5;
                kotlinx.coroutines.CoroutineScope ye3Var5 = (kotlinx.coroutines.CoroutineScope) this.c;
                int i28 = this.b;
                try {
                    if (i28 == 0) {
                        ac5.d(obj);
                        e04 e04Var = (e04) this.d;
                        String str14 = p04Var.b;
                        Map map2 = p04Var.c;
                        this.c = ye3Var5;
                        this.b = 1;
                        c2 = e04Var.c(str14, map2, this);
                        break;
                    } else {
                        if (i28 != 1) {
                            if (i28 == 2) {
                                ac5.d(obj);
                                return obj3;
                            }
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        c2 = obj;
                    }
                    String str15 = (String) c2;
                    nea neaVar = (nea) this.f;
                    String str16 = p04Var.a;
                    this.c = null;
                    this.b = 2;
                    break;
                } catch (Throwable unused3) {
                    return obj3;
                }
            case 21:
                String str17 = (String) this.c;
                int i29 = this.b;
                if (i29 == 0) {
                    ac5.d(obj);
                    Map map3 = (Map) this.f;
                    this.c = null;
                    this.b = 1;
                    y = ((c53) this.d).a.N.y(this, (String) obj5, str17, map3);
                    if (y == obj4) {
                        return obj4;
                    }
                } else {
                    if (i29 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    y = obj;
                }
                vb8 vb8Var = (vb8) y;
                v96 v96Var2 = (v96) vb8Var.a;
                return new vb8(v96Var2 != null ? v96Var2.g() : null, (String) vb8Var.b);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                int i30 = this.b;
                if (i30 != 0) {
                    if (i30 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                qu3 j2 = ((xu3) this.c).m().j((Map) this.d, (nzb) obj5, (g43) this.f);
                this.b = 1;
                Object await2 = j2.await(this);
                return await2 == obj4 ? obj4 : await2;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return h(obj);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return p(obj);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return q(obj);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return s(obj);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return t(obj);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return u(obj);
            default:
                jz4 jz4Var = (jz4) obj5;
                ir7 ir7Var = (ir7) this.f;
                int i31 = this.b;
                if (i31 != 0) {
                    if (i31 != 1) {
                        if (i31 == 2) {
                            ac5.d(obj);
                        } else if (i31 != 3 && i31 != 4) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    ac5.d(obj);
                    return obj3;
                }
                ac5.d(obj);
                lka lkaVar = (lka) this.d;
                if (lkaVar == kka.a) {
                    this.b = 1;
                    if (jz4Var.collect(ir7Var, this) != obj4) {
                        return obj3;
                    }
                } else {
                    kotlin.coroutines.Continuation<?> lc3Var = null;
                    if (lkaVar == kka.b) {
                        s0b f6 = ir7Var.f();
                        l10 l10Var = new l10(i5, lc3Var, i5);
                        this.b = 2;
                        break;
                    } else {
                        jz4 a5 = zfe.a(lkaVar.f(ir7Var.f()));
                        mn mnVar = new mn(jz4Var, ir7Var, this.c, lc3Var, 28);
                        this.b = 4;
                        if (gd5.f(a5, mnVar, this) != obj4) {
                            return obj3;
                        }
                    }
                }
                return obj4;
                this.b = 3;
                if (jz4Var.collect(ir7Var, this) != obj4) {
                    return obj3;
                }
                return obj4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn(xu3 xu3Var, kotlin.coroutines.Continuation<?> lc3Var, Object obj, Object obj2, Object obj3, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = xu3Var;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn(kotlin.coroutines.Continuation<?> lc3Var, mj1 mj1Var, ArrayList arrayList, ArrayList arrayList2) {
        super(2, lc3Var);
        this.a = 8;
        this.c = mj1Var;
        this.d = arrayList;
        this.e = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn(Object obj, Object obj2, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.e = obj;
        this.f = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn(Object obj, Object obj2, Object obj3, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mn(Object obj, Object obj2, Object obj3, Object obj4, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
