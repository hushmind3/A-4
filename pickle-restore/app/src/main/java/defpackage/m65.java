package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.activity.result.ActivityResult;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.kakao.sdk.auth.TalkAuthCodeActivity;
import com.kakao.sdk.common.model.AuthError;
import com.kakao.sdk.common.model.AuthErrorCause;
import com.kakao.sdk.common.model.AuthErrorResponse;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.pickle.client.app.MainActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import livekit.org.webrtc.VideoFrame;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m65 implements OnCompleteListener, Continuation, OnSuccessListener, yn5, y60, y75, sxa, rx4, dq5, ob, bp5, eb9, na3, v28 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m65(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.sxa
    public boolean a() {
        u79 u79Var = (u79) this.b;
        int i = MainActivity.f;
        return !u79Var.a;
    }

    @Override // defpackage.na3
    public void accept(Object obj) {
        ((pr5) this.b).b((rh3) obj);
    }

    @Override // defpackage.y60
    public gr6 apply(Object obj) {
        return (gr6) ((cg4) this.b).invoke(obj);
    }

    @Override // defpackage.ob
    public void b(Object obj) {
        int i;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 17:
                fg1 fg1Var = (fg1) obj2;
                Map map = (Map) obj;
                map.getClass();
                kotlinx.coroutines.CompletableDeferred<Object> yy2Var = (kotlinx.coroutines.CompletableDeferred<Object>) fg1Var.h;
                if (yy2Var != null) {
                    yy2Var.complete(map);
                }
                fg1Var.h = null;
                fg1Var.e = null;
                return;
            default:
                TalkAuthCodeActivity talkAuthCodeActivity = (TalkAuthCodeActivity) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                int i3 = TalkAuthCodeActivity.f;
                Bundle bundle = new Bundle();
                Intent intent = activityResult.b;
                if (intent == null || (i = activityResult.a) == 0) {
                    talkAuthCodeActivity.j(new ClientError(ClientErrorCause.Cancelled));
                    return;
                }
                if (i != -1) {
                    zq9.b();
                    return;
                }
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    talkAuthCodeActivity.j(new ClientError(ClientErrorCause.Unknown, "No result from KakaoTalk."));
                    return;
                }
                String string = extras.getString(talkAuthCodeActivity.d);
                String string2 = extras.getString(talkAuthCodeActivity.e);
                if (x16.d(string, "access_denied")) {
                    talkAuthCodeActivity.j(new ClientError(ClientErrorCause.Cancelled));
                    return;
                }
                if (string == null) {
                    bundle.putParcelable("key.url", Uri.parse(extras.getString("com.kakao.sdk.talk.redirectUrl")));
                    ResultReceiver resultReceiver = talkAuthCodeActivity.b;
                    if (resultReceiver == null) {
                        x16.j("resultReceiver");
                        throw null;
                    }
                    resultReceiver.send(-1, bundle);
                    talkAuthCodeActivity.finish();
                    talkAuthCodeActivity.overridePendingTransition(0, 0);
                    return;
                }
                l86 l86Var = ya6.a;
                l86 l86Var2 = ya6.a;
                l86Var2.getClass();
                AuthErrorCause authErrorCause = (AuthErrorCause) l86Var2.b(string, xce.j(AuthErrorCause.Companion.serializer()));
                if (authErrorCause == null) {
                    authErrorCause = AuthErrorCause.Unknown;
                }
                if (string2 == null) {
                    string2 = "no error description";
                }
                talkAuthCodeActivity.j(new AuthError(302, authErrorCause, new AuthErrorResponse(string, string2)));
                return;
        }
    }

    @Override // defpackage.rx4
    public void c(float f) {
        de7 de7Var = (de7) this.b;
        o5c o5cVar = de7Var.a3.b;
        if (o5cVar.f != f) {
            o5cVar.f = f;
            o5cVar.c(false);
        }
        de7Var.D0(de7Var.a2);
    }

    public void d() {
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = (kotlin.jvm.functions.Function2<Object, Object, Object>) this.b;
        synchronized (xqa.c) {
            xqa.h = zs2.W(xqa.h, q75Var);
        }
    }

    public void e(tr0 tr0Var, List list) {
        en8 en8Var = (en8) this.b;
        tr0Var.getClass();
        kotlinx.coroutines.CompletableDeferred<Object> yy2Var = en8Var.s;
        kotlin.coroutines.Continuation lc3Var = null;
        if (yy2Var != null) {
            en8Var.s = null;
            yy2Var.complete(new vb8(tr0Var, list));
        } else {
            if (tr0Var.a != 0 || list == null || list.isEmpty()) {
                return;
            }
            qce.f(en8Var.b, null, null, new ln(en8Var, list, lc3Var, 24), 3);
        }
    }

    @Override // defpackage.eb9
    public void f(long j, yc8 yc8Var) {
        hhe.h(j, yc8Var, ((l9a) this.b).c);
    }

    @Override // defpackage.bp5
    public void g() {
        cv9 cv9Var = (cv9) this.b;
        synchronized (cv9Var.b) {
            try {
                if (cv9Var.d == null) {
                    androidx.camera.core.Logger.w("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                cv9Var.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.dq5
    public void h(eq5 eq5Var) {
        si7 si7Var = (si7) this.b;
        synchronized (si7Var.a) {
            si7Var.c++;
        }
        si7Var.g(eq5Var);
    }

    @Override // defpackage.yn5
    public void i(qia qiaVar) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 6:
                ((yn5) obj).i(qiaVar);
                return;
            default:
                try {
                    x4c x4cVar = ((js6) obj).s;
                    if (x4cVar != null) {
                        VideoFrame videoFrame = new VideoFrame(tle.j(qiaVar), qiaVar.e.a(), System.nanoTime());
                        bk1 bk1Var = x4cVar.a;
                        if (bk1Var != null) {
                            bk1Var.b(videoFrame);
                        }
                        videoFrame.release();
                        break;
                    }
                    return;
                } finally {
                    qiaVar.close();
                }
        }
    }

    public void j(cv5 cv5Var) {
        MainActivity mainActivity = (MainActivity) this.b;
        int i = MainActivity.f;
        cv5Var.getClass();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = ((kr9) cv5Var.b).I().animate();
        viewPropertyAnimatorAnimate.alpha(0.0f);
        viewPropertyAnimatorAnimate.setDuration(150L);
        viewPropertyAnimatorAnimate.withEndAction(new u77(0, cv5Var, mainActivity));
        viewPropertyAnimatorAnimate.start();
    }

    @Override // defpackage.v28
    public efc n(View view, efc efcVar) {
        ncb ncbVar = (ncb) this.b;
        ArrayList arrayList = ncbVar.b;
        bfc bfcVar = efcVar.a;
        jv5 jv5VarB = jv5.b(bfcVar.i(519), bfcVar.i(64));
        jv5 jv5VarB2 = jv5.b(bfcVar.j(519), bfcVar.j(64));
        if (!jv5VarB.equals(ncbVar.c) || !jv5VarB2.equals(ncbVar.d)) {
            ncbVar.c = jv5VarB;
            ncbVar.d = jv5VarB2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ox8 ox8Var = (ox8) arrayList.get(size);
                ox8Var.c = jv5VarB;
                ox8Var.d = jv5VarB2;
                ox8Var.c();
            }
        }
        return efcVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        qia qiaVar = (qia) this.b;
        task.getClass();
        qiaVar.close();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 2:
                int i2 = HiddenActivity.c;
                ((qj5) obj2).invoke(obj);
                break;
            case 3:
                int i3 = HiddenActivity.c;
                ((qj5) obj2).invoke(obj);
                break;
            case 4:
                int i4 = HiddenActivity.c;
                ((qj5) obj2).invoke(obj);
                break;
            case 5:
                int i5 = HiddenActivity.c;
                ((qj5) obj2).invoke(obj);
                break;
            case 11:
                ((nn0) obj2).invoke(obj);
                break;
            default:
                ((j5b) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Exception exception;
        v7 v7Var = (v7) this.b;
        v7Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((fx4) ((gx4) v7Var.d)).c.z().delete();
        return v7Var.M();
    }

    @Override // defpackage.y75
    /* JADX INFO: renamed from: apply, reason: collision with other method in class */
    public Object mo126apply(Object obj) {
        return (Void) ((b34) this.b).invoke(obj);
    }
}
