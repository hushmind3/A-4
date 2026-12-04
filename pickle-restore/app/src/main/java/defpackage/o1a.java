package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.compat.quirk.UltraWideFlashCaptureUnderexposureQuirk;
import com.caverock.androidsvg.a;
import com.caverock.androidsvg.b;
import com.pickle.client.R;
import com.pickle.client.app.MainActivity;
import java.math.BigInteger;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1a implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o1a(kwd kwdVar, af1 af1Var) {
        this.a = 17;
        this.b = af1Var;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0392 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0394 A[Catch: all -> 0x03a9, LOOP:2: B:148:0x0357->B:158:0x0394, LOOP_END, TryCatch #4 {all -> 0x03a9, blocks: (B:145:0x0343, B:148:0x0357, B:150:0x036c, B:152:0x0378, B:154:0x0382, B:155:0x038b, B:160:0x039d, B:158:0x0394), top: B:216:0x0343 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x039d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r17v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    @Override // defpackage.b75
    public final Object invoke() throws Throwable {
        Object[] objArr;
        Throwable th;
        tu5 tu5Var;
        float f;
        float f2;
        int i;
        int i2;
        float fMax;
        boolean z = false;
        switch (this.a) {
            case 0:
                p1a p1aVar = (p1a) this.b;
                s98 s98Var = (s98) uxe.d(p1aVar, t98.a);
                p1aVar.P1 = s98Var;
                p1aVar.Q1 = s98Var != null ? s98Var.a() : null;
                return kxb.a;
            case 1:
                yy2 yy2Var = (yy2) this.b;
                kxb kxbVar = kxb.a;
                yy2Var.S(kxbVar);
                return kxbVar;
            case 2:
                o8a o8aVar = (o8a) this.b;
                isb isbVar = o8aVar.e;
                o8aVar.f = isbVar != null ? ((Number) isbVar.l.getValue()).longValue() : 0L;
                return kxb.a;
            case 3:
                return this.b;
            case 4:
                vca vcaVar = (vca) this.b;
                return Integer.valueOf(t3f.c(vcaVar, vcaVar.k));
            case 5:
                return Boolean.valueOf(((g8) this.b).g().f);
            case 6:
                sia siaVar = (sia) this.b;
                androidx.compose.runtime.MutableState<Object> lr7Var = siaVar.c;
                if (((una) ((jra) lr7Var).getValue()).a == 9205357640488583168L || una.e(((una) ((jra) lr7Var).getValue()).a)) {
                    return null;
                }
                return siaVar.a.b(((una) ((jra) lr7Var).getValue()).a);
            case 7:
                rra rraVar = (rra) this.b;
                do {
                    synchronized (rraVar.g) {
                        try {
                            if (!rraVar.c) {
                                rraVar.c = true;
                                try {
                                    qr7 qr7Var = rraVar.f;
                                    Object[] objArr2 = qr7Var.a;
                                    int i3 = qr7Var.c;
                                    for (int r6 = z; r6 < i3; r6++) {
                                        try {
                                            qra qraVar = (qra) objArr2[r6];
                                            er7 er7Var = qraVar.g;
                                            Function1 function1 = qraVar.a;
                                            Object[] objArr3 = er7Var.b;
                                            long[] jArr = er7Var.a;
                                            int length = jArr.length - 2;
                                            if (length >= 0) {
                                                int r12 = z;
                                                while (true) {
                                                    long j = jArr[r12];
                                                    objArr = objArr2;
                                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i4 = 8 - ((~(r12 - length)) >>> 31);
                                                        for (int r15 = z; r15 < i4; r15++) {
                                                            if ((j & 255) < 128) {
                                                                function1.invoke(objArr3[(r12 << 3) + r15]);
                                                            }
                                                            j >>= 8;
                                                        }
                                                        if (i4 == 8) {
                                                            if (r12 != length) {
                                                                objArr2 = objArr;
                                                                z = false;
                                                                r12++;
                                                            }
                                                        }
                                                    } else if (r12 != length) {
                                                        objArr2 = objArr;
                                                        z = false;
                                                        r12++;
                                                    }
                                                }
                                            } else {
                                                objArr = objArr2;
                                            }
                                            er7Var.b();
                                            objArr2 = objArr;
                                            z = false;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            z = false;
                                            rraVar.c = z;
                                            throw th;
                                        }
                                    }
                                    rraVar.c = z;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                } while (rraVar.c());
                return kxb.a;
            case 8:
                View viewInflate = View.inflate((MainActivity) ((kr9) this.b).b, R.layout.splash_screen_view, null);
                viewInflate.getClass();
                return (ViewGroup) viewInflate;
            case 9:
                double d = ((es6) this.b).read();
                if (d < 0.0d) {
                    d = 0.0d;
                }
                return Double.valueOf(d);
            case 10:
                q9b q9bVar = (q9b) this.b;
                tq5 tq5Var = q9bVar.a;
                i78 i78Var = q9bVar.b;
                w11 w11VarM0 = tq5Var.m0();
                try {
                    tu5Var = new tu5(new gd0().h(w11VarM0.v0()), 13);
                    try {
                        w11VarM0.close();
                        th = null;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    try {
                        w11VarM0.close();
                    } catch (Throwable th7) {
                        a5f.b(th6, th7);
                    }
                    th = th6;
                    tu5Var = null;
                    break;
                }
                if (th != null) {
                    throw th;
                }
                hq9 hq9Var = (hq9) tu5Var.b;
                RectF rectFB = hq9Var.b();
                o9b o9bVar = rectFB != null ? new o9b(rectFB.left, rectFB.top, rectFB.right, rectFB.bottom) : null;
                if (o9bVar == null) {
                    if (hq9Var.a != null) {
                        f = hq9Var.a().d;
                        if (hq9Var.a != null) {
                            f2 = hq9Var.a().e;
                        } else {
                            in3.n("SVG document is empty");
                        }
                    } else {
                        in3.n("SVG document is empty");
                    }
                    return null;
                }
                f = o9bVar.c - o9bVar.a;
                f2 = o9bVar.d - o9bVar.b;
                sna snaVar = i78Var.b;
                at9 at9Var = i78Var.c;
                if (x16.d(snaVar, sna.c)) {
                    float fFloatValue = ((Number) q9bVar.c.invoke(i78Var.a)).floatValue();
                    if (f > 0.0f) {
                        f *= fFloatValue;
                    }
                    if (f2 > 0.0f) {
                        f2 *= fFloatValue;
                    }
                }
                int i5 = f > 0.0f ? ic7.i(f) : 512;
                int i6 = f2 > 0.0f ? ic7.i(f2) : 512;
                sna snaVar2 = i78Var.b;
                bt4 bt4Var = nq5.b;
                long jC = i0f.c(i5, i6, snaVar2, at9Var, (sna) w5f.d(i78Var, bt4Var));
                int i7 = (int) (jC >> 32);
                int i8 = (int) (jC & 4294967295L);
                if (f <= 0.0f || f2 <= 0.0f) {
                    i = i8;
                    i2 = i7;
                } else {
                    sna snaVar3 = (sna) w5f.d(i78Var, bt4Var);
                    float f3 = i7 / f;
                    float f4 = i8 / f2;
                    int iOrdinal = at9Var.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            fMax = Math.min(f3, f4);
                        } else {
                            d21.g();
                        }
                        return null;
                    }
                    fMax = Math.max(f3, f4);
                    d44 d44Var = snaVar3.a;
                    if (d44Var instanceof b44) {
                        float f5 = ((b44) d44Var).a / f;
                        if (fMax > f5) {
                            fMax = f5;
                        }
                    }
                    d44 d44Var2 = snaVar3.b;
                    if (d44Var2 instanceof b44) {
                        float f6 = ((b44) d44Var2).a / f2;
                        if (fMax > f6) {
                            fMax = f6;
                        }
                    }
                    int i9 = (int) (fMax * f);
                    int i10 = (int) (fMax * f2);
                    if (o9bVar == null) {
                        float f7 = f - 0.0f;
                        float f8 = f2 - 0.0f;
                        jp9 jp9Var = hq9Var.a;
                        if (jp9Var != null) {
                            jp9Var.o = new cr7(0.0f, 0.0f, f7, f8);
                        } else {
                            in3.n("SVG document is empty");
                        }
                        return null;
                    }
                    i2 = i9;
                    i = i10;
                }
                jp9 jp9Var2 = hq9Var.a;
                if (jp9Var2 != null) {
                    jp9Var2.r = gd0.v("100%");
                    jp9 jp9Var3 = hq9Var.a;
                    if (jp9Var3 != null) {
                        jp9Var3.s = gd0.v("100%");
                        String str = (String) w5f.d(i78Var, wie.a);
                        if (str != null) {
                            zk7 zk7Var = new zk7(26);
                            b bVar = new b(2);
                            a aVar = new a(str);
                            aVar.a0();
                            zk7Var.b = bVar.e(aVar);
                            tu5Var.c = zk7Var;
                        }
                        return new tn3(new pt0(tbd.H(new t9b(hq9Var, (zk7) tu5Var.c, i2, i))), true);
                    }
                    in3.n("SVG document is empty");
                } else {
                    in3.n("SVG document is empty");
                }
                return null;
            case 11:
                ((bab) this.b).d();
                return Boolean.TRUE;
            case 12:
                ogb ogbVar = (ogb) this.b;
                ogbVar.S1 = null;
                m7e.d(ogbVar);
                gge.d(ogbVar);
                b3f.b(ogbVar);
                return Boolean.TRUE;
            case 13:
                PendingIntent actionIntent = ((RemoteAction) this.b).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        actionIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                    } catch (PendingIntent.CanceledException e) {
                        Log.e("TextClassification", "error sending pendingIntent: " + actionIntent + " error: " + e);
                    }
                    break;
                } else {
                    actionIntent.send();
                }
                return kxb.a;
            case 14:
                lhb lhbVar = (lhb) this.b;
                return lhbVar.B1 ? rke.b(lhbVar) : wgb.b;
            case 15:
                return new iw5(((mw5) this.b).c());
            case 16:
                llb llbVar = (llb) this.b;
                llbVar.M1 = null;
                m7e.d(llbVar);
                gge.d(llbVar);
                b3f.b(llbVar);
                return Boolean.TRUE;
            case 17:
                af1 af1Var = (af1) this.b;
                HandlerThread handlerThread = new HandlerThread("CXCP-Camera-H", -3);
                handlerThread.start();
                af1Var.a(ye1.c, new zlb(handlerThread, 0));
                return new Handler(handlerThread.getLooper());
            case 18:
                return (Executor) ((uha) this.b).invoke();
            case 19:
                aob aobVar = (aob) this.b;
                aobVar.d2.invoke(Boolean.valueOf(!aobVar.c2));
                return kxb.a;
            case 20:
                return Boolean.valueOf(((qf1) ((ft7) this.b).b).a().a(UltraWideFlashCaptureUnderexposureQuirk.class));
            case 21:
                return Float.valueOf(((cra) this.b).k());
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                e4c e4cVar = (e4c) this.b;
                return BigInteger.valueOf(e4cVar.a).shiftLeft(32).or(BigInteger.valueOf(e4cVar.b)).shiftLeft(32).or(BigInteger.valueOf(e4cVar.c));
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return (s2c) ((jra) ((t2c) this.b).c).getValue();
            default:
                le1 le1Var = ((dkc) this.b).a;
                CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
                key.getClass();
                Object objD = ((da1) le1Var).d(key);
                if (objD != null) {
                    return (StreamConfigurationMap) objD;
                }
                in3.j("Required value was null.");
                return null;
        }
    }

    public /* synthetic */ o1a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
