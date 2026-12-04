package defpackage;

import android.location.Geocoder;
import android.location.Location;
import io.livekit.android.room.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class p59 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p59(Object obj, Object obj2, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new p59((r59) this.c, (lq5) obj2, lc3Var, 0);
            case 1:
                return new p59((Geocoder) this.c, (Location) obj2, lc3Var, 1);
            case 2:
                return new p59((ypb) this.c, (ta9) obj2, lc3Var, 2);
            case 3:
                p59 p59Var = new p59((cp) obj2, lc3Var, 3);
                p59Var.c = obj;
                return p59Var;
            case 4:
                return new p59((c) this.c, (ph9) obj2, lc3Var, 4);
            case 5:
                return new p59((z79) this.c, (c) obj2, lc3Var, 5);
            case 6:
                return new p59((c) this.c, (f17) obj2, lc3Var, 6);
            case 7:
                return new p59((c) this.c, (xg9) obj2, lc3Var, 7);
            case 8:
                return new p59((g8) this.c, (ii9) obj2, lc3Var, 8);
            case 9:
                return new p59((aia) this.c, (ybb) obj2, lc3Var, 9);
            case 10:
                return new p59((kotlin.jvm.functions.Function2<Object, Object, Object>) this.c, (List) obj2, lc3Var, 10);
            case 11:
                return new p59((v7) this.c, (f53) obj2, lc3Var, 11);
            case 12:
                return new p59((e0a) this.c, (androidx.activity.ComponentActivity) obj2, lc3Var, 12);
            case 13:
                return new p59((m1a) this.c, (i1a) obj2, lc3Var, 13);
            case 14:
                return new p59((e84) this.c, (z1a) obj2, lc3Var, 14);
            case 15:
                return new p59((eq7) this.c, (dq7) obj2, lc3Var, 15);
            case 16:
                return new p59((wq2) this.c, (ou) obj2, lc3Var, 16);
            case 17:
                return new p59((dha) this.c, (pha) obj2, lc3Var, 17);
            case 18:
                p59 p59Var2 = new p59((en8) obj2, lc3Var, 18);
                p59Var2.c = obj;
                return p59Var2;
            case 19:
                return new p59((ft7) obj2, lc3Var, 19);
            case 20:
                return new p59((vp) this.c, (bu) obj2, lc3Var, 20);
            case 21:
                return new p59((List) this.c, (x1b) obj2, lc3Var, 21);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new p59((s66) this.c, (wr8) obj2, lc3Var, 22);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                p59 p59Var3 = new p59((egb) obj2, lc3Var, 23);
                p59Var3.c = obj;
                return p59Var3;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new p59((egb) this.c, (String) obj2, lc3Var, 24);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                p59 p59Var4 = new p59((kotlinx.coroutines.flow.FlowCollector<Object>) obj2, lc3Var, 25);
                p59Var4.c = obj;
                return p59Var4;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new p59((Function1) this.c, (kotlinx.coroutines.CompletableDeferred<Object>) obj2, lc3Var, 26);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new p59((rzb) this.c, (ArrayList) obj2, lc3Var, 27);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new p59((kotlinx.coroutines.flow.MutableStateFlow<Object>) this.c, (v9c) obj2, lc3Var, 28);
            default:
                p59 p59Var5 = new p59((jdc) obj2, lc3Var, 29);
                p59Var5.c = obj;
                return p59Var5;
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        af3 af3Var = af3.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        switch (i) {
            case 0:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 1:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 2:
                ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case 3:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 4:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 5:
                ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case 6:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 7:
                ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case 8:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 9:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 10:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 11:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 12:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 13:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 14:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 15:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 16:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 17:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 18:
                return ((p59) create((String) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 19:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 20:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 21:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((p59) create(obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((p59) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            default:
                return ((p59) create((Map) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0286 A[PHI: r0 r1
  0x0286: PHI (r0v128 e63) = (r0v134 e63), (r0v141 e63) binds: [B:138:0x0283, B:134:0x024d] A[DONT_GENERATE, DONT_INLINE]
  0x0286: PHI (r1v32 java.lang.Object) = (r1v35 java.lang.Object), (r1v36 java.lang.Object) binds: [B:138:0x0283, B:134:0x024d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:250:0x0491  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:141:0x028e -> B:143:0x0292). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x016f -> B:86:0x0173). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.xo0
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p59.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p59(Object obj, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.d = obj;
    }
}
