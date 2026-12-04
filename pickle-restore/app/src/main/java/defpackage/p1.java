package defpackage;

import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.util.Log;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.pickle.client.platform.audio.a;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlinx.coroutines.TimeoutCancellationException;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class p1 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(Object obj, Object obj2, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new p1((eq7) this.c, (am5) obj2, lc3Var, 0);
            case 1:
                return new p1((eq7) this.c, (bm5) obj2, lc3Var, 1);
            case 2:
                p1 p1Var = new p1((g8) obj2, lc3Var, 2);
                p1Var.c = obj;
                return p1Var;
            case 3:
                return new p1((p9) this.c, (UUID) obj2, lc3Var, 3);
            case 4:
                return new p1((nn) this.c, (tu5) obj2, lc3Var, 4);
            case 5:
                p1 p1Var2 = new p1((oo) obj2, lc3Var, 5);
                p1Var2.c = obj;
                return p1Var2;
            case 6:
                p1 p1Var3 = new p1((bq8) obj2, lc3Var, 6);
                p1Var3.c = obj;
                return p1Var3;
            case 7:
                return new p1((fc0) this.c, (k90) obj2, lc3Var, 7);
            case 8:
                p1 p1Var4 = new p1((q7) obj2, lc3Var, 8);
                p1Var4.c = obj;
                return p1Var4;
            case 9:
                p1 p1Var5 = new p1((uqb) obj2, lc3Var, 9);
                p1Var5.c = obj;
                return p1Var5;
            case 10:
                return new p1((o10) this.c, (c53) obj2, lc3Var, 10);
            case 11:
                return new p1((an6) this.c, (pda) obj2, lc3Var, 11);
            case 12:
                return new p1((pp0) this.c, (z79) obj2, lc3Var, 12);
            case 13:
                return new p1((w15) this.c, (bpb) obj2, lc3Var, 13);
            case 14:
                return new p1((a) obj2, lc3Var, 14);
            case 15:
                return new p1((a) obj2, lc3Var, 15);
            case 16:
                p1 p1Var6 = new p1((qq9) obj2, lc3Var, 16);
                p1Var6.c = obj;
                return p1Var6;
            case 17:
                return new p1((jy0) this.c, (q69) obj2, lc3Var, 17);
            case 18:
                return new p1((py0) this.c, (uk0) obj2, lc3Var, 18);
            case 19:
                return new p1((wy0) this.c, (u4f) obj2, lc3Var, 19);
            case 20:
                p1 p1Var7 = new p1((l01) obj2, lc3Var, 20);
                p1Var7.c = obj;
                return p1Var7;
            case 21:
                return new p1((eq7) this.c, (SnapshotStateList) obj2, lc3Var, 21);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new p1((x71) this.c, (d81) obj2, lc3Var, 22);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new p1((a81) this.c, (d81) obj2, lc3Var, 23);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new p1((a81) this.c, (u79) obj2, lc3Var, 24);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new p1((m81) this.c, (n61) obj2, lc3Var, 25);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                p1 p1Var8 = new p1((pda) obj2, lc3Var, 26);
                p1Var8.c = obj;
                return p1Var8;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                p1 p1Var9 = new p1((fa1) obj2, lc3Var, 27);
                p1Var9.c = obj;
                return p1Var9;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                p1 p1Var10 = new p1((sa1) obj2, lc3Var, 28);
                p1Var10.c = obj;
                return p1Var10;
            default:
                return new p1((Long) this.c, (zh1) obj2, lc3Var, 29);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 1:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 2:
                return ((p1) create((g8) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 3:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 4:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 5:
                ((p1) create((uu5) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return af3.a;
            case 6:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 7:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 8:
                return ((p1) create((a9) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 9:
                return ((p1) create((String) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 10:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 11:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 12:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 13:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 14:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 15:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 16:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 17:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 18:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 19:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 20:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 21:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((p1) create((qu8) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((p1) create((qu8) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((p1) create((qu8) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            default:
                return ((p1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0277, code lost:
    
        if (defpackage.k1f.c(r5, r9) == r2) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0263, code lost:
    
        if (r0.m(r9) == r2) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x03fb, code lost:
    
        if (r10 == r1) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x05e9, code lost:
    
        if (r10.P(536870912, r9) == r2) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x05d7, code lost:
    
        if (r10.P(268435456, r9) == r2) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x05cc, code lost:
    
        if (r10.P(268435456, r9) == r2) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x06eb, code lost:
    
        if (defpackage.tre.d(getContext()).a(new defpackage.wc5(r4, r10), r9) == r0) goto L352;
     */
    /* JADX WARN: Removed duplicated region for block: B:204:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x065c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0277 -> B:122:0x0253). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x0372 -> B:174:0x0376). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:320:0x0632 -> B:308:0x0636). Please report as a decompilation issue!!! */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.CoroutineScope ye3Var;
        Map map;
        Map map2;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar;
        Object value;
        o43 o43Var;
        m11 m11Var;
        ArrayList arrayList;
        int i = 3;
        int i2 = 0;
        int i3 = 1;
        kotlin.coroutines.Continuation<?> lc3Var = null;
        switch (this.a) {
            case 0:
                af3 af3Var = af3.a;
                int i4 = this.b;
                if (i4 == 0) {
                    ac5.d(obj);
                    eq7 eq7Var = (eq7) this.c;
                    am5 am5Var = (am5) this.d;
                    this.b = 1;
                    if (((fq7) eq7Var).a(am5Var, this) == af3Var) {
                        return af3Var;
                    }
                } else {
                    if (i4 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 1:
                af3 af3Var2 = af3.a;
                int i5 = this.b;
                if (i5 == 0) {
                    ac5.d(obj);
                    eq7 eq7Var2 = (eq7) this.c;
                    bm5 bm5Var = (bm5) this.d;
                    this.b = 1;
                    if (((fq7) eq7Var2).a(bm5Var, this) == af3Var2) {
                        return af3Var2;
                    }
                } else {
                    if (i5 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 2:
                g8 g8Var = (g8) this.c;
                af3 af3Var3 = af3.a;
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    this.c = null;
                    this.b = 1;
                    List list = g8.t;
                    if (g8Var.p(this) == af3Var3) {
                        return af3Var3;
                    }
                } else {
                    if (i6 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                g8 g8Var2 = (g8) this.d;
                synchronized (g8Var2.m) {
                    g8Var2.q = null;
                }
                return kxb.a;
            case 3:
                af3 af3Var4 = af3.a;
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    p9 p9Var = (p9) this.c;
                    UUID uuid = (UUID) this.d;
                    this.b = 1;
                    List list2 = p9.h;
                    if (p9Var.c(uuid, false, this) == af3Var4) {
                        return af3Var4;
                    }
                } else {
                    if (i7 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 4:
                af3 af3Var5 = af3.a;
                int i8 = this.b;
                if (i8 == 0) {
                    ac5.d(obj);
                    y5 y5Var = new y5(i);
                    this.b = 1;
                    break;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        lo3.c();
                        return null;
                    }
                    ac5.d(obj);
                }
                ir7 i9 = ((nn) this.c).i();
                if (i9 == null) {
                    return kxb.a;
                }
                jn jnVar = new jn((tu5) this.d, i2);
                this.b = 2;
                zja.m((zja) i9, jnVar, this);
                return af3Var5;
            case 5:
                af3 af3Var6 = af3.a;
                int i10 = this.b;
                if (i10 == 0) {
                    ac5.d(obj);
                    uu5 uu5Var = (uu5) this.c;
                    oo ooVar = (oo) this.d;
                    this.c = uu5Var;
                    this.b = 1;
                    oh1 oh1Var = new oh1(1, pia.c(this));
                    oh1Var.u();
                    zjb zjbVar = ooVar.b;
                    am8 am8Var = zjbVar.a;
                    am8Var.b();
                    zjbVar.b.set(new ckb(zjbVar, am8Var));
                    oh1Var.w(new no(i3, uu5Var, ooVar));
                    if (oh1Var.s() == af3Var6) {
                        return af3Var6;
                    }
                } else {
                    if (i10 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                lo3.c();
                return null;
            case 6:
                af3 af3Var7 = af3.a;
                int i11 = this.b;
                if (i11 == 0) {
                    ac5.d(obj);
                    ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
                    if (zye.h(ye3Var)) {
                    }
                } else {
                    if (i11 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
                    ac5.d(obj);
                    bq8 bq8Var = (bq8) this.d;
                    int[] iArr = bq8Var.T1;
                    if (bq8Var.isAttachedToWindow()) {
                        int i12 = iArr[0];
                        int i13 = iArr[1];
                        bq8Var.D1.getLocationOnScreen(iArr);
                        if (i12 != iArr[0] || i13 != iArr[1]) {
                            bq8Var.p();
                        }
                    }
                    if (zye.h(ye3Var)) {
                        jb jbVar = jb.D1;
                        this.c = ye3Var;
                        this.b = 1;
                        if (getContext().get(zyd.e) != null) {
                            aw7.a();
                            return null;
                        }
                        if (tre.d(getContext()).a(jbVar, this) == af3Var7) {
                            return af3Var7;
                        }
                        bq8 bq8Var2 = (bq8) this.d;
                        int[] iArr2 = bq8Var2.T1;
                        if (bq8Var2.isAttachedToWindow()) {
                        }
                        if (zye.h(ye3Var)) {
                            return kxb.a;
                        }
                    }
                }
                break;
            case 7:
                fc0 fc0Var = (fc0) this.c;
                af3 af3Var8 = af3.a;
                int i14 = this.b;
                if (i14 == 0) {
                    ac5.d(obj);
                    fo5 fo5Var = fc0Var.a;
                    this.b = 1;
                    break;
                } else if (i14 == 1) {
                    ac5.d(obj);
                } else if (i14 == 2) {
                    ac5.d(obj);
                    fo5 fo5Var2 = ((k90) this.d).a;
                    this.b = 3;
                    break;
                } else {
                    if (i14 == 3) {
                        ac5.d(obj);
                        return kxb.a;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fo5 fo5Var3 = fc0Var.b;
                this.b = 2;
                break;
            case 8:
                a9 a9Var = (a9) this.c;
                af3 af3Var9 = af3.a;
                int i15 = this.b;
                if (i15 != 0) {
                    if (i15 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                q7 q7Var = (q7) this.d;
                this.c = null;
                this.b = 1;
                Object n = q7Var.n(a9Var, this);
                return n == af3Var9 ? af3Var9 : n;
            case 9:
                String str = (String) this.c;
                af3 af3Var10 = af3.a;
                int i16 = this.b;
                if (i16 != 0) {
                    if (i16 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                uqb uqbVar = (uqb) this.d;
                this.c = null;
                this.b = 1;
                Object A = uqbVar.A(str, this);
                return A == af3Var10 ? af3Var10 : A;
            case 10:
                c53 c53Var = (c53) this.d;
                af3 af3Var11 = af3.a;
                int i17 = this.b;
                if (i17 == 0) {
                    ac5.d(obj);
                    o10 o10Var = (o10) this.c;
                    co1 a = d05.a(o10Var.o0.c, c53Var.u.e, o10Var.l0.j);
                    v50 v50Var = new v50(c53Var, i2);
                    this.b = 1;
                    if (a.collect(v50Var, this) == af3Var11) {
                        return af3Var11;
                    }
                } else {
                    if (i17 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 11:
                af3 af3Var12 = af3.a;
                int i18 = this.b;
                if (i18 == 0) {
                    ac5.d(obj);
                    an6 an6Var = (an6) this.c;
                    ym6 ym6Var = ym6.d;
                    db dbVar = new db((pda) this.d, lc3Var, 5);
                    this.b = 1;
                    if (qi3.e(an6Var, ym6Var, dbVar, this) == af3Var12) {
                        return af3Var12;
                    }
                } else {
                    if (i18 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 12:
                kxb kxbVar = kxb.a;
                af3 af3Var13 = af3.a;
                int i19 = this.b;
                if (i19 == 0) {
                    ac5.d(obj);
                    pp0 pp0Var = (pp0) this.c;
                    String str2 = (String) ((z79) this.d).a;
                    this.b = 1;
                    y78 y78Var = pp0Var.a;
                    Object b = y78Var.b.b(y78Var.a, str2, this);
                    if (b != af3Var13) {
                        b = kxbVar;
                    }
                    if (b != af3Var13) {
                        b = kxbVar;
                    }
                    if (b == af3Var13) {
                        return af3Var13;
                    }
                } else {
                    if (i19 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxbVar;
            case 13:
                w15 w15Var = (w15) this.c;
                bpb bpbVar = (bpb) this.d;
                af3 af3Var14 = af3.a;
                int i20 = this.b;
                if (i20 == 0) {
                    ac5.d(obj);
                    if (w15Var.b()) {
                        sr7 sr7Var = sr7.c;
                        this.b = 1;
                        if (bpbVar.c(sr7Var, this) == af3Var14) {
                            return af3Var14;
                        }
                    }
                } else {
                    if (i20 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                if (bpbVar.b() && !w15Var.b()) {
                    bpbVar.a();
                }
                return kxb.a;
            case 14:
                a aVar = (a) this.d;
                af3 af3Var15 = af3.a;
                int i21 = this.b;
                if (i21 == 0) {
                    ac5.d(obj);
                    as3 as3Var = j54.a;
                    pq3 pq3Var = pq3.c;
                    g6 g6Var = new g6(aVar, lc3Var, 6);
                    this.b = 1;
                    obj = qce.g(pq3Var, g6Var, this);
                    break;
                } else {
                    if (i21 != 1) {
                        if (i21 != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Map map3 = (Map) this.c;
                        ac5.d(obj);
                        map = map3;
                        map2 = (Map) obj;
                        v0bVar = aVar.h;
                        do {
                            value = v0bVar.getValue();
                        } while (!v0bVar.a(value, cr0.a((cr0) value, map2, null, null, 12)));
                        if (map2.size() != map.size()) {
                            aVar.e();
                        }
                        if (!map2.isEmpty() && (o43Var = aVar.j) != null) {
                            o43Var.invoke();
                        }
                        return kxb.a;
                    }
                    ac5.d(obj);
                }
                Map map4 = (Map) obj;
                as3 as3Var2 = j54.a;
                pq3 pq3Var2 = pq3.c;
                m6 m6Var = new m6(aVar, map4, lc3Var, 14);
                this.c = map4;
                this.b = 2;
                Object g = qce.g(pq3Var2, m6Var, this);
                if (g != af3Var15) {
                    map = map4;
                    obj = g;
                    map2 = (Map) obj;
                    v0bVar = aVar.h;
                    do {
                        value = v0bVar.getValue();
                    } while (!v0bVar.a(value, cr0.a((cr0) value, map2, null, null, 12)));
                    if (map2.size() != map.size()) {
                    }
                    if (!map2.isEmpty()) {
                        o43Var.invoke();
                    }
                    return kxb.a;
                }
                return af3Var15;
            case 15:
                a aVar2 = (a) this.d;
                af3 af3Var16 = af3.a;
                int i22 = this.b;
                if (i22 == 0) {
                    ac5.d(obj);
                    r11 r11Var = aVar2.l;
                    r11Var.getClass();
                    m11Var = new m11(r11Var);
                    this.c = m11Var;
                    this.b = 1;
                    obj = m11Var.b(this);
                    if (obj == af3Var16) {
                    }
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i22 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    m11Var = (m11) this.c;
                    ac5.d(obj);
                    if (((Boolean) obj).booleanValue()) {
                        byte[] bArr = (byte[]) m11Var.c();
                        Uri uri = a.n;
                        File file = aVar2.b;
                        try {
                        } catch (IOException e) {
                            Log.e("BgmLibraryStore", "bgm library index write failed: " + e);
                        }
                        file.mkdirs();
                        File file2 = new File(file, "index.json.tmp");
                        hw4.n(file2, bArr);
                        File file3 = new File(file, "index.json");
                        file3.delete();
                        if (!file2.renameTo(file3)) {
                            hw4.g(file2, file3);
                            file2.delete();
                        }
                        this.c = m11Var;
                        this.b = 1;
                        obj = m11Var.b(this);
                        if (obj == af3Var16) {
                            return af3Var16;
                        }
                        if (((Boolean) obj).booleanValue()) {
                            return kxb.a;
                        }
                    }
                }
            case 16:
                qq9 qq9Var = (qq9) this.d;
                af3 af3Var17 = af3.a;
                int i23 = this.b;
                if (i23 == 0) {
                    ac5.d(obj);
                    as6 as6Var = new as6((te3) qq9Var.a, ((kotlinx.coroutines.CoroutineScope) this.c).t());
                    e63 e63Var = (e63) qq9Var.b;
                    this.b = 1;
                    if (e63Var.invoke(as6Var, this) == af3Var17) {
                        return af3Var17;
                    }
                } else {
                    if (i23 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                ((og2) qq9Var.d).invoke();
                return kxb.a;
            case 17:
                af3 af3Var18 = af3.a;
                int i24 = this.b;
                if (i24 == 0) {
                    ac5.d(obj);
                    jy0 jy0Var = (jy0) this.c;
                    mo moVar = new mo((q69) this.d, i);
                    this.b = 1;
                    if (fce.a(jy0Var, moVar, this) == af3Var18) {
                        return af3Var18;
                    }
                } else {
                    if (i24 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 18:
                af3 af3Var19 = af3.a;
                int i25 = this.b;
                if (i25 == 0) {
                    ac5.d(obj);
                    py0 py0Var = (py0) this.c;
                    uk0 uk0Var = (uk0) this.d;
                    this.b = 1;
                    if (fce.a(py0Var, uk0Var, this) == af3Var19) {
                        return af3Var19;
                    }
                } else {
                    if (i25 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 19:
                af3 af3Var20 = af3.a;
                int i26 = this.b;
                if (i26 == 0) {
                    ac5.d(obj);
                    wy0 wy0Var = (wy0) this.c;
                    u4f u4fVar = (u4f) this.d;
                    this.b = 1;
                    if (wy0Var.q(u4fVar, this) == af3Var20) {
                        return af3Var20;
                    }
                } else {
                    if (i26 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 20:
                l01 l01Var = (l01) this.d;
                kotlinx.coroutines.CoroutineScope ye3Var2 = (kotlinx.coroutines.CoroutineScope) this.c;
                af3 af3Var21 = af3.a;
                int i27 = this.b;
                if (i27 != 0) {
                    if (i27 == 1) {
                        ac5.d(obj);
                        long j = l01Var.l ? 2000L : 700L;
                        this.c = ye3Var2;
                        this.b = 2;
                        break;
                    } else if (i27 != 2) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                ac5.d(obj);
                if (!zye.h(ye3Var2)) {
                    return kxb.a;
                }
                this.c = ye3Var2;
                this.b = 1;
                Set set = l01.U;
                break;
            case 21:
                af3 af3Var22 = af3.a;
                int i28 = this.b;
                if (i28 != 0) {
                    if (i28 == 1) {
                        ac5.d(obj);
                        return kxb.a;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                zja zjaVar = ((fq7) ((eq7) this.c)).a;
                jn jnVar2 = new jn((SnapshotStateList) this.d, i3);
                this.b = 1;
                zjaVar.collect(jnVar2, this);
                return af3Var22;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                af3 af3Var23 = af3.a;
                int i29 = this.b;
                if (i29 == 0) {
                    ac5.d(obj);
                    ir7 ir7Var = ((x71) this.c).X;
                    d81 d81Var = (d81) this.d;
                    this.b = 1;
                    if (ir7Var.emit(d81Var, this) == af3Var23) {
                        return af3Var23;
                    }
                } else {
                    if (i29 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                af3 af3Var24 = af3.a;
                int i30 = this.b;
                if (i30 == 0) {
                    ac5.d(obj);
                    ir7 ir7Var2 = ((a81) this.c).Z;
                    d81 d81Var2 = (d81) this.d;
                    this.b = 1;
                    if (ir7Var2.emit(d81Var2, this) == af3Var24) {
                        return af3Var24;
                    }
                } else {
                    if (i30 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                a81 a81Var = (a81) this.c;
                af3 af3Var25 = af3.a;
                int i31 = this.b;
                try {
                    if (i31 == 0) {
                        ac5.d(obj);
                        y71 y71Var = new y71(a81Var, lc3Var, 7);
                        this.b = 1;
                        if (doe.f(5000L, y71Var, this) == af3Var25) {
                            return af3Var25;
                        }
                    } else {
                        if (i31 != 1) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                    }
                    a81Var.setActive();
                    a81Var.f(d81.b);
                } catch (TimeoutCancellationException unused) {
                    ((u79) this.d).a = true;
                }
                return kxb.a;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                af3 af3Var26 = af3.a;
                int i32 = this.b;
                if (i32 == 0) {
                    ac5.d(obj);
                    m81 m81Var = (m81) this.c;
                    n61 n61Var = (n61) this.d;
                    this.b = 1;
                    if (m81Var.b(n61Var, this) == af3Var26) {
                        return af3Var26;
                    }
                } else {
                    if (i32 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                pda pdaVar = (pda) this.d;
                af3 af3Var27 = af3.a;
                int i33 = this.b;
                if (i33 == 0) {
                    ac5.d(obj);
                    qu8 qu8Var = (qu8) this.c;
                    n91 n91Var = new n91(qu8Var);
                    CameraManager cameraManager = (CameraManager) ((my8) pdaVar.b).get();
                    cameraManager.getClass();
                    Executor executor = (Executor) ((jmb) pdaVar.c).h.getValue();
                    executor.getClass();
                    cameraManager.registerAvailabilityCallback(executor, n91Var);
                    m8 m8Var = new m8(16, cameraManager, n91Var);
                    this.b = 1;
                    if (u5f.a(qu8Var, m8Var, this) == af3Var27) {
                        return af3Var27;
                    }
                } else {
                    if (i33 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                fa1 fa1Var = (fa1) this.d;
                af3 af3Var28 = af3.a;
                int i34 = this.b;
                if (i34 == 0) {
                    ac5.d(obj);
                    qu8 qu8Var2 = (qu8) this.c;
                    ea1 ea1Var = new ea1(qu8Var2, fa1Var);
                    CameraManager cameraManager2 = fa1Var.c;
                    cameraManager2.getClass();
                    cameraManager2.registerAvailabilityCallback(fa1Var.a.e, ea1Var);
                    m8 m8Var2 = new m8(17, fa1Var, ea1Var);
                    this.b = 1;
                    if (u5f.a(qu8Var2, m8Var2, this) == af3Var28) {
                        return af3Var28;
                    }
                } else {
                    if (i34 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                af3 af3Var29 = af3.a;
                int i35 = this.b;
                if (i35 == 0) {
                    ac5.d(obj);
                    qu8 qu8Var3 = (qu8) this.c;
                    ea1 ea1Var2 = new ea1((sa1) this.d, qu8Var3);
                    CameraManager cameraManager3 = (CameraManager) ((sa1) this.d).a.get();
                    cameraManager3.registerAvailabilityCallback(ea1Var2, ((sa1) this.d).b.a());
                    sa1 sa1Var = (sa1) this.d;
                    synchronized (sa1Var.f) {
                        arrayList = sa1Var.g;
                    }
                    sa1 sa1Var2 = (sa1) this.d;
                    if (arrayList != null) {
                        sa1.e(qu8Var3, arrayList);
                    } else {
                        ArrayList d = sa1Var2.d();
                        if (d != null) {
                            sa1.e(qu8Var3, d);
                        }
                    }
                    m8 m8Var3 = new m8(18, cameraManager3, ea1Var2);
                    this.b = 1;
                    if (u5f.a(qu8Var3, m8Var3, this) == af3Var29) {
                        return af3Var29;
                    }
                } else {
                    if (i35 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            default:
                af3 af3Var30 = af3.a;
                int i36 = this.b;
                if (i36 == 0) {
                    ac5.d(obj);
                    long longValue = ((Long) this.c).longValue();
                    this.b = 1;
                    if (k1f.c(longValue, this) == af3Var30) {
                        return af3Var30;
                    }
                } else {
                    if (i36 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                zh1 zh1Var = (zh1) this.d;
                v89 v89Var = zh1.r;
                zh1Var.b("");
                return kxb.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p1(Object obj, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.d = obj;
    }
}
