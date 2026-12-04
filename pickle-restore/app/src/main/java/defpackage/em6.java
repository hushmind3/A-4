package defpackage;

import android.content.Intent;
import android.view.textclassifier.TextClassifier;
import com.pickle.client.app.PickleApplication;
import com.pickle.client.platform.location.b;
import io.livekit.android.room.a;
import java.util.List;
import livekit.org.webrtc.MediaStreamTrack;
import livekit.org.webrtc.PeerConnection;
import livekit.org.webrtc.SessionDescription;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class em6 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em6(Object obj, Object obj2, kotlin.coroutines.Continuation lc3Var, int i) {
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
                return new em6((fm6) this.c, (mn) obj2, lc3Var, 0);
            case 1:
                return new em6((as6) this.c, obj2, lc3Var, 1);
            case 2:
                return new em6((e17) this.c, (x61) obj2, lc3Var, 2);
            case 3:
                em6 em6Var = new em6((b) obj2, lc3Var, 3);
                em6Var.c = obj;
                return em6Var;
            case 4:
                return new em6((PickleApplication) this.c, (Intent) obj2, lc3Var, 4);
            case 5:
                return new em6((ft7) this.c, (l87) obj2, lc3Var, 5);
            case 6:
                return new em6((s0b) this.c, (rm7) obj2, lc3Var, 6);
            case 7:
                em6 em6Var2 = new em6((un7) obj2, lc3Var, 7);
                em6Var2.c = obj;
                return em6Var2;
            case 8:
                return new em6((pwa) obj2, lc3Var, 8);
            case 9:
                em6 em6Var3 = new em6((e04) obj2, lc3Var, 9);
                em6Var3.c = obj;
                return em6Var3;
            case 10:
                return new em6((zw7) this.c, (List) obj2, lc3Var, 10);
            case 11:
                em6 em6Var4 = new em6((by7) obj2, lc3Var, 11);
                em6Var4.c = obj;
                return em6Var4;
            case 12:
                return new em6((yz7) this.c, (kotlin.jvm.functions.Function2<Object, Object, Object>) obj2, lc3Var, 12);
            case 13:
                em6 em6Var5 = new em6((r11) obj2, lc3Var, 13);
                em6Var5.c = obj;
                return em6Var5;
            case 14:
                return new em6((o10) this.c, (q48) obj2, lc3Var, 14);
            case 15:
                return new em6((o58) this.c, (vp) obj2, lc3Var, 15);
            case 16:
                return new em6((kotlin.jvm.functions.Function2<Object, Object, Object>) this.c, (ch8) obj2, lc3Var, 16);
            case 17:
                return new em6((fg1) this.c, (gh8) obj2, lc3Var, 17);
            case 18:
                return new em6((PickleApplication) this.c, (String) obj2, lc3Var, 18);
            case 19:
                return new em6((PickleApplication) obj2, lc3Var, 19);
            case 20:
                return new em6((TextClassifier) this.c, (kotlin.jvm.functions.Function2<Object, Object, Object>) obj2, lc3Var, 20);
            case 21:
                return new em6((en8) this.c, (im8) obj2, lc3Var, 21);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                em6 em6Var6 = new em6((fz8) obj2, lc3Var, 22);
                em6Var6.c = obj;
                return em6Var6;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new em6((qq9) this.c, obj2, lc3Var, 23);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new em6((kl3) this.c, (a) obj2, lc3Var, 24);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new em6((a) this.c, (w39) obj2, lc3Var, 25);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new em6((a) this.c, (w39) obj2, lc3Var, 26);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                em6 em6Var7 = new em6((SessionDescription) obj2, lc3Var, 27);
                em6Var7.c = obj;
                return em6Var7;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                em6 em6Var8 = new em6((a) obj2, lc3Var, 28);
                em6Var8.c = obj;
                return em6Var8;
            default:
                return new em6((a) this.c, (MediaStreamTrack) obj2, lc3Var, 29);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        af3 af3Var = af3.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        switch (i) {
            case 0:
                ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case 1:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 2:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 3:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 4:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 5:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 6:
                ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case 7:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 8:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 9:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 10:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 11:
                return ((em6) create((iy7) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 12:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 13:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 14:
                ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case 15:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 16:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 17:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 18:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 19:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 20:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 21:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((em6) create((sf1) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
                return af3Var;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((em6) create((PeerConnection) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            default:
                return ((em6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:306:0x05e0 A[PHI: r2 r3
  0x05e0: PHI (r2v19 ye3) = (r2v25 ye3), (r2v27 ye3) binds: [B:311:0x05fd, B:305:0x05de] A[DONT_GENERATE, DONT_INLINE]
  0x05e0: PHI (r3v17 java.lang.Object) = (r3v22 java.lang.Object), (r3v23 java.lang.Object) binds: [B:311:0x05fd, B:305:0x05de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:310:0x05f3 A[Catch: all -> 0x05d1, TryCatch #1 {all -> 0x05d1, blocks: (B:298:0x05cd, B:308:0x05e9, B:310:0x05f3, B:313:0x0600, B:304:0x05db), top: B:415:0x05c3 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:316:0x0620  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [lc3, wza] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r12v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v38, types: [int] */
    /* JADX WARN: Type inference failed for: r1v39, types: [s66] */
    /* JADX WARN: Type inference failed for: r1v43, types: [s66] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:316:0x0620 -> B:308:0x05e9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.xo0
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 2058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em6.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em6(Object obj, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.d = obj;
    }
}
