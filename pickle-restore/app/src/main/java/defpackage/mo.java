package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.credentials.exceptions.ClearCredentialUnsupportedException;
import androidx.credentials.exceptions.CreateCredentialUnsupportedException;
import androidx.credentials.exceptions.GetCredentialUnsupportedException;
import com.kakao.sdk.user.model.LoginUiMode;
import com.linecorp.linesdk.api.LineApiClientBuilder;
import com.linecorp.linesdk.openchat.ui.CreateOpenChatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import livekit.org.webrtc.DataChannel;
import livekit.org.webrtc.JniCommon;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mo extends wf6 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo(Object obj, int i) {
        super(0);
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        q33 q33Var;
        String string;
        Object ce9Var;
        int i = this.a;
        boolean z = false;
        int i2 = 1;
        Object obj = null;
        kxb kxbVar = kxb.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                zye.d(((oo) obj2).c, null);
                return kxbVar;
            case 1:
                return kxbVar;
            case 2:
                isb isbVar = (isb) obj2;
                Object objU = isbVar.a.u();
                om4 om4Var = om4.c;
                if (objU == om4Var && ((jra) isbVar.d).getValue() == om4Var) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                return (q69) obj2;
            case 4:
                d51 d51Var = (d51) obj2;
                zt9 zt9Var = d51Var.E1;
                if (zt9Var == null) {
                    zt9Var = new zt9();
                    d51Var.E1 = zt9Var;
                }
                if (zt9Var.b == null) {
                    af5 graphicsContext = ((vk) m1f.j(d51Var)).getGraphicsContext();
                    zt9Var.c();
                    zt9Var.b = graphicsContext;
                }
                return zt9Var;
            case 5:
                boolean zA = qw5.a(0L, 0L);
                View view = ((f23) obj2).a;
                return zA ? p1c.a(view) : new vz3(0L, x16.a(view.getContext()).t(s8e.b(0L)));
            case 6:
                CreateOpenChatActivity createOpenChatActivity = (CreateOpenChatActivity) obj2;
                String stringExtra = createOpenChatActivity.getIntent().getStringExtra("arg_channel_id");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                jo6 jo6VarBuild = new LineApiClientBuilder(createOpenChatActivity, stringExtra).build();
                jo6VarBuild.getClass();
                return jo6VarBuild;
            case 7:
                cg3 cg3Var = (cg3) obj2;
                cg3Var.f().execute(new b2(cg3Var, 21));
                return kxbVar;
            case 8:
                lg3 lg3Var = (lg3) obj2;
                Executor executor = lg3Var.f;
                if (executor != null) {
                    executor.execute(new fg3(lg3Var, i2));
                    return kxbVar;
                }
                x16.j("executor");
                throw null;
            case 9:
                ((uf3) obj2).a(new ClearCredentialUnsupportedException("Your device doesn't support credential manager", "androidx.credentials.TYPE_CLEAR_CREDENTIAL_UNSUPPORTED_EXCEPTION"));
                return kxbVar;
            case 10:
                ((kj) obj2).a(new CreateCredentialUnsupportedException("Your device doesn't support credential manager", "androidx.credentials.TYPE_CREATE_CREDENTIAL_UNSUPPORTED_EXCEPTION"));
                return kxbVar;
            case 11:
                ((fw1) obj2).a(new GetCredentialUnsupportedException("Your device doesn't support credential manager", "androidx.credentials.TYPE_GET_CREDENTIAL_UNSUPPORTED_EXCEPTION"));
                return kxbVar;
            case 12:
                DataChannel dataChannel = ((kl3) obj2).a;
                dataChannel.i();
                dataChannel.c();
                dataChannel.b();
                JniCommon.nativeReleaseRef(dataChannel.a);
                dataChannel.a = 0L;
                return kxbVar;
            case 13:
                i40 i40Var = ((bj4) obj2).z1;
                if (i40Var != null) {
                    return i40Var;
                }
                x16.j("emojiPickerItems");
                throw null;
            case 14:
                ((a25) obj2).c1();
                return kxbVar;
            case 15:
                Object systemService = ((View) ((aq5) obj2).d).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 16:
                ch6 ch6Var = ((yg6) obj2).U1;
                ch6Var.p.O1 = true;
                l67 l67Var = ch6Var.q;
                if (l67Var != null) {
                    l67Var.I1 = true;
                }
                return kxbVar;
            case 17:
                eh6 eh6Var = (eh6) obj2;
                if (!((Boolean) ((jra) eh6Var.g).getValue()).booleanValue() && (q33Var = eh6Var.c) != null) {
                    q33Var.m();
                }
                return kxbVar;
            case 18:
                j87 j87Var = (j87) ((zn6) obj2).a.b;
                if (!j87Var.b) {
                    if (j87Var.c) {
                        lq8.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    j87Var.a();
                    j87Var.c = true;
                }
                return kxbVar;
            case 19:
                Bundle bundle = ((f37) obj2).f;
                if (bundle != null && (string = bundle.getString("arg_ui_mode")) != null) {
                    try {
                        ce9Var = LoginUiMode.valueOf(string);
                    } catch (Throwable th) {
                        ce9Var = new ce9(th);
                    }
                    Object obj3 = LoginUiMode.AUTO;
                    if (ce9Var instanceof ce9) {
                        ce9Var = obj3;
                    }
                    LoginUiMode loginUiMode = (LoginUiMode) ce9Var;
                    if (loginUiMode != null) {
                        return loginUiMode;
                    }
                    break;
                }
                return LoginUiMode.AUTO;
            case 20:
                ArrayList arrayList = (ArrayList) obj2;
                return (pv9) (arrayList.isEmpty() ? null : arrayList.remove(0));
            case 21:
                wu7 wu7Var = (wu7) obj2;
                Context context = wu7Var.a;
                kw7 kw7Var = wu7Var.v;
                context.getClass();
                kw7Var.getClass();
                return new cv7();
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new nu7((String) obj2);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return aze.a((Context) obj2);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                List list = (List) ((r0b) obj2).getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : list) {
                    if (((cu7) obj4).b.a.equals("composable")) {
                        arrayList2.add(obj4);
                    }
                }
                return arrayList2;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((ex7) obj2).d;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((ix7) obj2).a1();
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new vb8[((jz4[]) obj2).length];
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                bq8 bq8Var = (bq8) obj2;
                hg6 parentLayoutCoordinates = bq8Var.getParentLayoutCoordinates();
                if (parentLayoutCoordinates != null && parentLayoutCoordinates.o()) {
                    obj = parentLayoutCoordinates;
                }
                if (obj != null && bq8Var.m2getPopupContentSizebOM6tXw() != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                ((xz8) obj2).a.k();
                return kxbVar;
        }
    }
}
