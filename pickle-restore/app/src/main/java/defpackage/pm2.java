package defpackage;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.maps.GoogleMapOptions;
import com.stytch.sdk.ui.shared.theme.CompositionLocalProvidersKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pm2 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;

    public /* synthetic */ pm2(int i) {
        this.a = i;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        int i = this.a;
        d8b d8bVar = d8b.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                w3b w3bVar = w3b.a;
                return new ki5(w3bVar, w3bVar, 1);
            case 1:
                return new t30(w3b.a, 0);
            case 2:
                return Double.valueOf(System.currentTimeMillis() / 1000.0d);
            case 3:
                return qt2.d();
            case 4:
                return kxbVar;
            case 5:
                return null;
            case 6:
                return CompositionLocalProvidersKt.LocalStytchTheme$lambda$0();
            case 7:
                return CompositionLocalProvidersKt.LocalStytchTypography$lambda$1();
            case 8:
                return CompositionLocalProvidersKt.LocalStytchProductConfig$lambda$2();
            case 9:
                return CompositionLocalProvidersKt.LocalStytchB2BProductConfig$lambda$3();
            case 10:
                return CompositionLocalProvidersKt.LocalStytchBootstrapData$lambda$4();
            case 11:
                p23.b("Unexpected call to default provider");
                throw new KotlinNothingValueException();
            case 12:
                return kxbVar;
            case 13:
                LinkedHashMap linkedHashMap = o10.X1;
                return null;
            case 14:
                return "462543";
            case 15:
                return kxbVar;
            case 16:
                return new SimpleDateFormat("h:mm a", Locale.US);
            case 17:
            case 18:
                return kxbVar;
            case 19:
                return kxb.a;
            case 20:
                return Boolean.TRUE;
            case 21:
                return new Handler(Looper.getMainLooper());
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return Long.valueOf(System.currentTimeMillis());
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return Double.valueOf(2.5d);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Double.valueOf(System.nanoTime() / 1.0E9d);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                GoogleMapOptions googleMapOptions = new GoogleMapOptions();
                googleMapOptions.c = -1;
                googleMapOptions.B1 = null;
                googleMapOptions.C1 = null;
                googleMapOptions.D1 = null;
                googleMapOptions.F1 = null;
                googleMapOptions.G1 = null;
                return googleMapOptions;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                kab kabVar = cg5.a;
                ArrayList arrayList = new ArrayList();
                a8b a8bVar = new a8b();
                j3b j3bVar = e8b.e;
                b8b b8bVar = b8b.S1080P_16_9;
                j3b j3bVar2 = e8b.e;
                a8bVar.a(ub6.a(d8bVar, b8bVar, j3bVar2));
                arrayList.add(a8bVar);
                a8b a8bVar2 = new a8b();
                b8b b8bVar2 = b8b.S720P_16_9;
                a8bVar2.a(ub6.a(d8bVar, b8bVar2, j3bVar2));
                arrayList.add(a8bVar2);
                b8b b8bVar3 = b8b.MAXIMUM_16_9;
                arrayList.addAll(cg5.a(b8bVar, b8bVar3));
                b8b b8bVar4 = b8b.UHD;
                arrayList.addAll(cg5.a(b8bVar, b8bVar4));
                arrayList.addAll(cg5.a(b8bVar, b8b.S1440P_16_9));
                arrayList.addAll(cg5.a(b8bVar, b8bVar));
                arrayList.addAll(cg5.a(b8bVar2, b8bVar3));
                arrayList.addAll(cg5.a(b8bVar2, b8bVar4));
                arrayList.addAll(cg5.a(b8bVar2, b8bVar));
                b8b b8bVar5 = b8b.X_VGA;
                b8b b8bVar6 = b8b.MAXIMUM_4_3;
                arrayList.addAll(cg5.a(b8bVar5, b8bVar6));
                arrayList.addAll(cg5.a(b8b.S1080P_4_3, b8bVar6));
                return arrayList;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ArrayList arrayList2 = new ArrayList();
                a8b a8bVar3 = new a8b();
                j3b j3bVar3 = e8b.e;
                b8b b8bVar7 = b8b.S1080P_16_9;
                j3b j3bVar4 = e8b.e;
                qz3.r(a8bVar3, ub6.a(d8bVar, b8bVar7, j3bVar4), d8bVar, b8bVar7, j3bVar4);
                a8b a8bVarF = qz3.f(arrayList2, a8bVar3);
                a8bVarF.a(ub6.a(d8bVar, b8bVar7, j3bVar4));
                a8bVarF.a(ub6.a(d8bVar, b8b.S1440P_16_9, j3bVar4));
                arrayList2.add(a8bVarF);
                a8b a8bVar4 = new a8b();
                a8bVar4.a(ub6.a(d8bVar, b8bVar7, j3bVar4));
                a8bVar4.a(ub6.a(d8bVar, b8b.UHD, j3bVar4));
                arrayList2.add(a8bVar4);
                a8b a8bVar5 = new a8b();
                a8bVar5.a(ub6.a(d8bVar, b8bVar7, j3bVar4));
                qz3.r(a8bVar5, ub6.a(d8b.b, b8bVar7, j3bVar4), d8bVar, b8bVar7, j3bVar4);
                arrayList2.add(a8bVar5);
                return arrayList2;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            default:
                as3 as3Var = j54.a;
                return z77.a.f;
        }
    }
}
