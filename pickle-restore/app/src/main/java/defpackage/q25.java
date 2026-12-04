package defpackage;

import android.app.Activity;
import com.pickle.client.app.MainActivity;
import com.pickle.client.platform.location.b;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes.dex */
public final class q25 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q25(yi6 yi6Var, int i, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.a = 8;
        this.c = yi6Var;
        this.b = i;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        int i = this.a;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return new q25((w60) obj2, lc3Var, 0);
            case 1:
                return new q25((xb5) obj2, lc3Var, 1);
            case 2:
                return new q25((ge5) obj2, lc3Var, 2);
            case 3:
                return new q25((zh5) obj2, lc3Var, 3);
            case 4:
                return new q25((ik5) obj2, lc3Var, 4);
            case 5:
                return new q25((is) obj2, lc3Var, 5);
            case 6:
                return new q25((g66) obj2, lc3Var, 6);
            case 7:
                return new q25((Activity) obj2, lc3Var, 7);
            case 8:
                return new q25((yi6) obj2, this.b, lc3Var);
            case 9:
                return new q25((q45) obj2, lc3Var, 9);
            case 10:
                return new q25((b) obj2, lc3Var, 10);
            case 11:
                return new q25((s77) obj2, lc3Var, 11);
            case 12:
                return new q25((MainActivity) obj2, lc3Var, 12);
            case 13:
                return new q25((zj7) obj2, lc3Var, 13);
            case 14:
                return new q25((un7) obj2, lc3Var, 14);
            case 15:
                return new q25((zw7) obj2, lc3Var, 15);
            case 16:
                return new q25((o58) obj2, lc3Var, 16);
            case 17:
                return new q25((ch8) obj2, lc3Var, 17);
            case 18:
                return new q25((v7) obj2, lc3Var, 18);
            case 19:
                return new q25((qq9) obj2, lc3Var, 19);
            case 20:
                return new q25((io.livekit.android.room.b) obj2, lc3Var, 20);
            case 21:
                return new q25((r07) obj2, lc3Var, 21);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new q25((ArrayList) obj2, lc3Var, 22);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new q25((o8a) obj2, lc3Var, 23);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                q25 q25Var = new q25((yaa) obj2, lc3Var, 24);
                long j = ((b28) obj).a;
                return q25Var;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new q25((aia) obj2, lc3Var, 25);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new q25((gza) obj2, lc3Var, 26);
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new q25((a3b) obj2, lc3Var, 27);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new q25((n9b) obj2, lc3Var, 28);
            default:
                return new q25((vh3) obj2, lc3Var, 29);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 8:
                ((q25) create((k1a) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                break;
            case 11:
                ((q25) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                break;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                long j = ((b28) obj).a;
                break;
        }
        return ((q25) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:278:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03f0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:233:0x03ee -> B:226:0x03df). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:235:0x0408 -> B:224:0x040c). Please report as a decompilation issue!!! */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q25.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q25(Object obj, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = obj;
    }
}
