package defpackage;

import com.stytch.sdk.ui.b2b.navigation.Routes;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ok9 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;

    public /* synthetic */ ok9(int i) {
        this.a = i;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return Routes.TOTPEntry._init_$_anonymous_();
            case 1:
                return new vr9(new LinkedHashMap());
            case 2:
                return null;
            case 3:
                w3b w3bVar = w3b.a;
                return kotlinx.serialization.builtins.BuiltinSerializersKt.MapSerializer(w3bVar, kotlinx.serialization.builtins.BuiltinSerializersKt.ListSerializer(w3bVar));
            case 4:
                return kotlinx.serialization.builtins.BuiltinSerializersKt.ListSerializer(w3b.a);
            case 5:
                w3b w3bVar2 = w3b.a;
                return kotlinx.serialization.builtins.BuiltinSerializersKt.MapSerializer(w3bVar2, w3bVar2);
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 10:
                return new m1a(0);
            case 11:
                return new bba(1L);
            case 12:
                return null;
            case 13:
                try {
                    return vqe.e(oca.l(oca.i(Arrays.asList(new s28()).iterator())));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            case 14:
                try {
                    return vqe.e(oca.l(oca.i(Arrays.asList(new va5(), new r9b()).iterator())));
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(th2.getMessage(), th2);
                }
            case 15:
                return kotlin.Unit.INSTANCE;
            case 16:
                return Double.valueOf((r49.a.c() * 0.4d) + 0.8d);
            case 17:
                return Double.valueOf(System.nanoTime() / 1.0E9d);
            case 18:
                return new tja();
            case 19:
                return new t30(nua.a, 0);
            case 20:
                return kotlinx.serialization.builtins.BuiltinSerializersKt.ListSerializer(w3b.a);
            case 21:
                return new t30(nua.a, 0);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new t30(nsa.a, 0);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new t30(gsa.a, 0);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new t30(kua.a, 0);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new t30(kua.a, 0);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return kotlin.Unit.INSTANCE;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new t30(nua.a, 0);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new t30(nua.a, 0);
            default:
                return null;
        }
    }
}
