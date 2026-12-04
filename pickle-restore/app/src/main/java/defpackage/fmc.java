package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zaw;
import com.google.android.gms.signin.internal.zai;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class fmc extends slc implements nd5, od5 {
    public static final plc k = imc.a;
    public final Context b;
    public final Handler c;
    public final plc d;
    public final Set e;
    public final n03 f;
    public wla i;
    public e71 j;

    public fmc(Context context, cl7 cl7Var, n03 n03Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.b = context;
        this.c = cl7Var;
        this.f = n03Var;
        this.e = (Set) n03Var.a;
        this.d = k;
    }

    @Override // defpackage.nd5
    public final void b(int i) {
        e71 e71Var = this.j;
        ulc ulcVar = (ulc) ((pd5) e71Var.g).Z.get((nv) e71Var.d);
        if (ulcVar != null) {
            if (ulcVar.k) {
                ulcVar.m(new ConnectionResult(17, null, null));
            } else {
                ulcVar.b(i);
            }
        }
    }

    @Override // defpackage.nd5
    public final void c() {
        wla wlaVar = this.i;
        wlaVar.getClass();
        try {
            wlaVar.A.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? c2b.a(wlaVar.c).b() : null;
            Integer num = wlaVar.C;
            p4f.h(num);
            zaw zawVar = new zaw(2, account, num.intValue(), googleSignInAccountB);
            nmc nmcVar = (nmc) wlaVar.h();
            zai zaiVar = new zai(1, zawVar);
            Parcel parcelC = nmcVar.c();
            cmc.b(parcelC, zaiVar);
            parcelC.writeStrongBinder(this);
            nmcVar.d(parcelC, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.c.post(new j85(this, false, new zak(1, new ConnectionResult(8, null, null), null), 16));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // defpackage.od5
    public final void d(ConnectionResult connectionResult) {
        this.j.d(connectionResult);
    }

    @Override // defpackage.slc
    public final boolean i(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        switch (i) {
            case 3:
                cmc.c(parcel);
                break;
            case 4:
                cmc.c(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                cmc.c(parcel);
                break;
            case 7:
                cmc.c(parcel);
                break;
            case 8:
                zak zakVar = (zak) cmc.a(parcel, zak.CREATOR);
                cmc.c(parcel);
                this.c.post(new j85(this, z, zakVar, 16));
                break;
            case 9:
                cmc.c(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
