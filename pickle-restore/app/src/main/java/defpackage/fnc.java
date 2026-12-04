package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import androidx.credentials.playservices.HiddenActivity;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fnc extends kd5 {
    public static final tu5 m = new tu5("Auth.Api.Identity.CredentialSaving.API", new plc(6), new aj5(13));
    public static final tu5 n = new tu5("Auth.Api.Identity.SignIn.API", new plc(7), new aj5(13));
    public final String l;

    public fnc(HiddenActivity hiddenActivity, tnc tncVar) {
        super(hiddenActivity, hiddenActivity, m, tncVar, jd5.c);
        this.l = inc.a();
    }

    public static SignInCredential d(Intent intent) throws ApiException {
        Status status = Status.g;
        if (intent == null) {
            throw new ApiException(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : apc.d(byteArrayExtra, creator));
        if (status2 == null) {
            throw new ApiException(Status.Y);
        }
        if (!status2.a()) {
            throw new ApiException(status2);
        }
        Parcelable.Creator<SignInCredential> creator2 = SignInCredential.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        SignInCredential signInCredential = (SignInCredential) (byteArrayExtra2 != null ? apc.d(byteArrayExtra2, creator2) : null);
        if (signInCredential != null) {
            return signInCredential;
        }
        throw new ApiException(status);
    }

    public fnc(HiddenActivity hiddenActivity, znc zncVar) {
        super(hiddenActivity, hiddenActivity, n, zncVar, jd5.c);
        this.l = inc.a();
    }

    public fnc(Context context, znc zncVar) {
        super(context, null, n, zncVar, jd5.c);
        this.l = inc.a();
    }
}
