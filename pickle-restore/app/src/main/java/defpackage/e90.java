package defpackage;

import android.util.Log;
import io.livekit.android.room.a;
import io.livekit.android.room.d;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import livekit.org.webrtc.SessionDescription;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class e90 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public /* synthetic */ int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e90(fc0 fc0Var, String str, File file, int i, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.a = 1;
        this.e = fc0Var;
        this.c = str;
        this.f = file;
        this.d = i;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        int i = this.a;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                return new e90((k90) this.e, (pa2) obj2, this.d, (String) this.c, lc3Var, 0);
            case 1:
                return new e90((fc0) this.e, (String) this.c, (File) obj2, this.d, lc3Var);
            case 2:
                return new e90((e91) this.e, (f61) obj2, this.d, (m81) this.c, lc3Var, 2);
            case 3:
                return new e90((List) this.e, lc3Var, (mj1) obj2, this.d);
            case 4:
                return new e90((cr1) this.e, this.d, (hr1) obj2, (zq1) this.c, lc3Var, 4);
            case 5:
                return new e90((jz4[]) this.e, this.d, (AtomicInteger) obj2, (r11) this.c, lc3Var, 5);
            case 6:
                return new e90((ru3) this.e, (tu9) obj2, this.d, (String) this.c, lc3Var, 6);
            case 7:
                e90 e90Var = new e90((a) obj2, this.d, (SessionDescription) this.c, lc3Var);
                e90Var.e = obj;
                return e90Var;
            default:
                e90 e90Var2 = new e90((cm1) this.e, (e1a) obj2, (m1a) this.c, lc3Var);
                e90Var2.d = ((Number) obj).intValue();
                return e90Var2;
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 1:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 2:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 3:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 4:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 5:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 6:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 7:
                return ((e90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            default:
                return ((e90) create(Integer.valueOf(((Number) obj).intValue()), (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r5.b(r3, r1, r21) == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0335, code lost:
    
        if (r4 == r1) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x030c, code lost:
    
        if (defpackage.ucd.l(r5, r21) == r1) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r0 == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013b, code lost:
    
        if (r3 == r8) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0103, code lost:
    
        if (r4 == r8) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00ab, code lost:
    
        if (r5 == r8) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0363 A[Catch: all -> 0x02e0, TRY_LEAVE, TryCatch #0 {all -> 0x02e0, blocks: (B:150:0x02db, B:151:0x035d, B:153:0x0363), top: B:149:0x02db }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object f;
        Object a;
        Object c;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        Throwable th;
        Object w;
        ah4 ah4Var;
        Object g;
        ah4 ah4Var2;
        Object i;
        SessionDescription sessionDescription;
        ah4 ah4Var3;
        Object i2;
        Object a2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        int i3 = 3;
        int i4 = 2;
        int i5 = 1;
        kotlin.coroutines.Continuation<?> lc3Var = null;
        switch (this.a) {
            case 0:
                String str = (String) this.c;
                int i6 = this.d;
                k90 k90Var = (k90) this.e;
                HashMap hashMap = k90Var.f;
                HashMap hashMap2 = k90Var.e;
                af3 af3Var = af3.a;
                int i7 = this.b;
                try {
                    try {
                        try {
                            if (i7 == 0) {
                                ac5.d(obj);
                                pa2 pa2Var = (pa2) this.f;
                                this.b = 1;
                                f = k90Var.f(pa2Var, this);
                                if (f == af3Var) {
                                    return af3Var;
                                }
                            } else {
                                if (i7 != 1) {
                                    in3.j("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ac5.d(obj);
                                f = obj;
                            }
                            File file = (File) f;
                            if (k90Var.g == i6) {
                                hashMap2.put(str, new a90(file));
                                k90Var.a();
                            }
                        } catch (CancellationException e) {
                            throw e;
                        }
                    } catch (Exception e2) {
                        if (k90Var.g == i6) {
                            hashMap2.put(str, y80.a);
                            k90Var.a();
                        }
                        throw e2;
                    }
                } finally {
                    if (k90Var.g == i6) {
                        hashMap.remove(str);
                    }
                }
            case 1:
                kxb kxbVar = kxb.a;
                String str2 = (String) this.c;
                fc0 fc0Var = (fc0) this.e;
                af3 af3Var2 = af3.a;
                int i8 = this.b;
                if (i8 == 0) {
                    ac5.d(obj);
                    File file2 = (File) this.f;
                    int i9 = this.d;
                    this.b = 1;
                    a = fc0Var.a(str2, file2, i9, this);
                    if (a == af3Var2) {
                        return af3Var2;
                    }
                } else {
                    if (i8 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    a = obj;
                }
                mb0 mb0Var = (mb0) a;
                if (mb0Var != null) {
                    fc0Var.f.put(str2, mb0Var);
                    str2.getClass();
                    fc0Var.d("animation:".concat(str2));
                    String str3 = (String) fc0Var.j.remove(str2);
                    if (str3 != null) {
                        if (mb0Var instanceof lb0) {
                            fc0Var.h(((lb0) mb0Var).a, str3);
                        } else {
                            fc0Var.f.remove(str3);
                            fc0Var.d("animation:".concat(str3));
                        }
                    }
                }
                return kxbVar;
            case 2:
                kxb kxbVar2 = kxb.a;
                m81 m81Var = (m81) this.c;
                int i10 = this.d;
                af3 af3Var3 = af3.a;
                int i11 = this.b;
                try {
                    if (i11 == 0) {
                        ac5.d(obj);
                        e91 e91Var = (e91) this.e;
                        f61 f61Var = (f61) this.f;
                        mq mqVar = new mq(i4, lc3Var, i3);
                        db dbVar = new db(i10, m81Var, (kotlin.coroutines.Continuation<?>) null);
                        j81 j81Var = new j81(i5, lc3Var, objArr2 == true ? 1 : 0);
                        j81 j81Var2 = new j81(i5, lc3Var, i5);
                        i81 i81Var = new i81(i10, (Object) m81Var, (int) (objArr == true ? 1 : 0));
                        this.b = 1;
                        e91Var.getClass();
                        Object e3 = zye.e(new vv(e91Var, f61Var, mqVar, dbVar, j81Var, j81Var2, i81Var, (kotlin.coroutines.Continuation<?>) null, 2), this);
                        if (e3 != af3Var3) {
                            e3 = kxbVar2;
                        }
                        if (e3 == af3Var3) {
                            return af3Var3;
                        }
                    } else {
                        if (i11 != 1) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                    }
                } catch (CancellationException e4) {
                    throw e4;
                } catch (Exception unused) {
                    if (i10 == m81Var.a) {
                        m81Var.g = null;
                        m81Var.h = null;
                        ne0 ne0Var = (ne0) m81Var.c;
                        ne0Var.d = le0.d;
                        ne0Var.e = null;
                        ne0Var.a();
                    }
                }
                return kxbVar2;
            case 3:
                af3 af3Var4 = af3.a;
                int i12 = this.b;
                if (i12 == 0) {
                    ac5.d(obj);
                    if (sme.l(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal");
                    }
                    List list = (List) this.e;
                    this.b = 1;
                    break;
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                in3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            autoCloseable2 = (AutoCloseable) this.c;
                            try {
                                ac5.d(obj);
                                if (sme.l(3, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A done");
                                }
                                iad.i(autoCloseable2, null);
                                return kxb.a;
                            } catch (Throwable th2) {
                                th = th2;
                                autoCloseable = autoCloseable2;
                                th = th;
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    iad.i(autoCloseable, th);
                                    throw th3;
                                }
                            }
                        }
                        ac5.d(obj);
                        c = obj;
                        autoCloseable = (AutoCloseable) c;
                        try {
                            wd1 wd1Var = (wd1) autoCloseable;
                            if (sme.l(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Unlocking 3A");
                            }
                            boolean z = this.d == 0;
                            this.c = autoCloseable;
                            this.b = 3;
                            if (wd1Var.s(z) != af3Var4) {
                                autoCloseable2 = autoCloseable;
                                if (sme.l(3, "CXCP")) {
                                }
                                iad.i(autoCloseable2, null);
                                return kxb.a;
                            }
                            return af3Var4;
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            throw th;
                        }
                    }
                    ac5.d(obj);
                }
                if (sme.l(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: Waiting for POST_CAPTURE signal done");
                }
                if (sme.l(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Acquiring session for unlocking 3A");
                }
                td1 a3 = ((mj1) this.f).i.a();
                this.b = 2;
                c = a3.c(this);
                break;
            case 4:
                af3 af3Var5 = af3.a;
                int i13 = this.b;
                if (i13 == 0) {
                    ac5.d(obj);
                    this.b = 1;
                    if (g0f.i(this) == af3Var5) {
                        return af3Var5;
                    }
                } else {
                    if (i13 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                cr1 cr1Var = (cr1) this.e;
                if (cr1Var.b == null) {
                    cr1Var.b = new Integer(this.d);
                    ((mk4) ((hr1) this.f).f).c("slot:" + ((zq1) this.c).b);
                }
                return kxb.a;
            case 5:
                AtomicInteger atomicInteger = (AtomicInteger) this.f;
                r11 r11Var = (r11) this.c;
                af3 af3Var6 = af3.a;
                int i14 = this.b;
                try {
                    if (i14 == 0) {
                        ac5.d(obj);
                        jz4[] jz4VarArr = (jz4[]) this.e;
                        int i15 = this.d;
                        jz4 jz4Var = jz4VarArr[i15];
                        cu2 cu2Var = new cu2(r11Var, i15);
                        this.b = 1;
                        if (jz4Var.collect(cu2Var, this) == af3Var6) {
                            return af3Var6;
                        }
                    } else {
                        if (i14 != 1) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        r11Var.j(null);
                    }
                    return kxb.a;
                } finally {
                    if (atomicInteger.decrementAndGet() == 0) {
                        r11Var.j(null);
                    }
                }
            case 6:
                int i16 = this.d;
                af3 af3Var7 = af3.a;
                int i17 = this.b;
                if (i17 == 0) {
                    ac5.d(obj);
                    ru3 ru3Var = (ru3) this.e;
                    this.b = 1;
                    w = ru3Var.w(this);
                    if (w == af3Var7) {
                        return af3Var7;
                    }
                } else {
                    if (i17 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    w = obj;
                }
                boolean booleanValue = ((Boolean) w).booleanValue();
                tu9 tu9Var = (tu9) this.f;
                if (booleanValue) {
                    tu9Var.c(i16);
                } else {
                    sf2 sf2Var = new sf2((String) this.c, 17);
                    et2.x(tu9Var.h, new cg2(i16, 4));
                    int i18 = tu9Var.f + 1;
                    tu9Var.f = i18;
                    tu9Var.a(i18, sf2Var, "explore-sections");
                }
                return kxb.a;
            case 7:
                b37 b37Var = b37.e;
                kxb kxbVar3 = kxb.a;
                af3 af3Var8 = af3.a;
                int i19 = this.b;
                if (i19 == 0) {
                    ac5.d(obj);
                    kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) this.e;
                    a aVar = (a) this.f;
                    SessionDescription sessionDescription2 = (SessionDescription) this.c;
                    int i20 = this.d;
                    ch8 ch8Var = aVar.u;
                    if (ch8Var == null) {
                        ah4Var = null;
                        if (ah4Var == null) {
                            ah4Var = new zg4("null");
                        }
                        if (ah4Var instanceof zg4) {
                            if (!((a) this.f).F) {
                                ch8 ch8Var2 = ((a) this.f).u;
                                if (ch8Var2 != null) {
                                    f8 f8Var = new f8(i4, lc3Var, i3);
                                    this.e = null;
                                    this.b = 2;
                                    i = ch8Var2.i(f8Var, this);
                                    break;
                                } else {
                                    ah4Var2 = null;
                                    if (ah4Var2 == null) {
                                    }
                                    if (!(ah4Var2 instanceof yg4)) {
                                    }
                                }
                            }
                        } else if (b37Var.compareTo(ple.a) >= 0) {
                            ye6.d(b37Var, null, "error setting remote description for offer: " + ((String) ((zg4) ah4Var).a) + ' ');
                        }
                        return kxbVar3;
                    }
                    this.e = ye3Var;
                    this.b = 1;
                    g = ch8Var.g(sessionDescription2, i20, this);
                    break;
                } else {
                    if (i19 != 1) {
                        if (i19 != 2) {
                            if (i19 != 3) {
                                in3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            SessionDescription sessionDescription3 = (SessionDescription) this.e;
                            ac5.d(obj);
                            sessionDescription = sessionDescription3;
                            i2 = obj;
                            ah4Var3 = (ah4) i2;
                            if (ah4Var3 == null) {
                                ah4Var3 = new zg4("null");
                            }
                            if ((ah4Var3 instanceof yg4) && (ah4Var3 instanceof zg4)) {
                                if (b37Var.compareTo(ple.a) >= 0) {
                                    ye6.d(b37Var, null, "error setting local description for answer: " + ((String) ((zg4) ah4Var3).a));
                                }
                            } else if (!((a) this.f).F) {
                                d dVar = ((a) this.f).a;
                                int i21 = this.d;
                                dVar.getClass();
                                sessionDescription.getClass();
                                xw6 a4 = oea.a(sessionDescription, Integer.valueOf(i21));
                                yw6 s = ax6.s();
                                s.g();
                                ((ax6) s.b).u(a4);
                                dVar.q((ax6) s.d());
                            }
                            return kxbVar3;
                        }
                        ac5.d(obj);
                        i = obj;
                        ah4Var2 = (ah4) i;
                        if (ah4Var2 == null) {
                            ah4Var2 = new zg4("null");
                        }
                        if (!(ah4Var2 instanceof yg4)) {
                            sessionDescription = (SessionDescription) ((yg4) ah4Var2).a;
                            if (!((a) this.f).F) {
                                ch8 ch8Var3 = ((a) this.f).u;
                                if (ch8Var3 != null) {
                                    em6 em6Var = new em6(sessionDescription, lc3Var, 27);
                                    this.e = sessionDescription;
                                    this.b = 3;
                                    i2 = ch8Var3.i(em6Var, this);
                                    break;
                                } else {
                                    ah4Var3 = null;
                                    if (ah4Var3 == null) {
                                    }
                                    if (ah4Var3 instanceof yg4) {
                                    }
                                    if (!((a) this.f).F) {
                                    }
                                }
                            }
                        } else {
                            if (!(ah4Var2 instanceof zg4)) {
                                d21.g();
                                return null;
                            }
                            if (b37Var.compareTo(ple.a) >= 0) {
                                ye6.d(b37Var, null, "error creating answer: " + ((String) ((zg4) ah4Var2).a));
                            }
                        }
                        return kxbVar3;
                    }
                    ac5.d(obj);
                    g = obj;
                }
                ah4Var = (ah4) g;
                if (ah4Var == null) {
                }
                if (ah4Var instanceof zg4) {
                }
                return kxbVar3;
            default:
                int i22 = this.d;
                af3 af3Var9 = af3.a;
                int i23 = this.b;
                if (i23 == 0) {
                    ac5.d(obj);
                    cm1 cm1Var = (cm1) this.e;
                    if (cm1Var != null && (r5 = cm1Var.d) != null) {
                        String str4 = cm1Var.a;
                        this.d = i22;
                        this.b = 1;
                        break;
                    } else {
                        e1a e1aVar = (e1a) this.f;
                        float g2 = i22 - ((m1a) this.c).g();
                        this.d = i22;
                        this.b = 2;
                        a2 = fzc.a(e1aVar, g2, apc.g(0.0f, 0.0f, null, 7), this);
                        break;
                    }
                } else {
                    if (i23 != 1 && i23 != 2) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e90(cm1 cm1Var, e1a e1aVar, m1a m1aVar, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.a = 8;
        this.e = cm1Var;
        this.f = e1aVar;
        this.c = m1aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e90(a aVar, int i, SessionDescription sessionDescription, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.a = 7;
        this.f = aVar;
        this.d = i;
        this.c = sessionDescription;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e90(Object obj, int i, Object obj2, Object obj3, kotlin.coroutines.Continuation<?> lc3Var, int i2) {
        super(2, lc3Var);
        this.a = i2;
        this.e = obj;
        this.d = i;
        this.f = obj2;
        this.c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e90(Object obj, Object obj2, int i, Object obj3, kotlin.coroutines.Continuation<?> lc3Var, int i2) {
        super(2, lc3Var);
        this.a = i2;
        this.e = obj;
        this.f = obj2;
        this.d = i;
        this.c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e90(List list, kotlin.coroutines.Continuation<?> lc3Var, mj1 mj1Var, int i) {
        super(2, lc3Var);
        this.a = 3;
        this.e = list;
        this.f = mj1Var;
        this.d = i;
    }
}
