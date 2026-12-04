package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class plc {
    public static final f30 b = new f30(0);
    public static final f30 c = new f30(1);
    public static bn d;
    public static yj e;
    public static xh1 f;
    public final /* synthetic */ int a;

    public /* synthetic */ plc(int i) {
        this.a = i;
    }

    public static final void a(dr7 dr7Var, Object obj, Object obj2) {
        int iF = dr7Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : dr7Var.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof er7) {
                ((er7) obj3).a(obj2);
            } else if (obj3 != obj2) {
                er7 er7Var = new er7();
                er7Var.a(obj3);
                er7Var.a(obj2);
                obj2 = er7Var;
            }
            obj2 = obj3;
        }
        if (!z) {
            dr7Var.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        dr7Var.b[i] = obj;
        dr7Var.c[i] = obj2;
    }

    public static dr7 c() {
        long[] jArr = kt9.a;
        return new dr7();
    }

    public static final boolean d(dr7 dr7Var, Object obj, Object obj2) {
        Object objG = dr7Var.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof er7)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            dr7Var.k(obj);
            return true;
        }
        er7 er7Var = (er7) objG;
        boolean zL = er7Var.l(obj2);
        if (zL && er7Var.g()) {
            dr7Var.k(obj);
        }
        return zL;
    }

    public static final void e(dr7 dr7Var, Object obj) {
        boolean zG;
        long[] jArr = dr7Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj2 = dr7Var.b[i4];
                        Object obj3 = dr7Var.c[i4];
                        if (obj3 instanceof er7) {
                            er7 er7Var = (er7) obj3;
                            er7Var.l(obj);
                            zG = er7Var.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            dr7Var.l(i4);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public a b(Context context, Looper looper, n03 n03Var, Object obj, nd5 nd5Var, od5 od5Var) {
        a rncVar;
        int i = this.a;
        switch (i) {
            case 0:
                Object obj2 = n03Var.f;
                Integer num = (Integer) n03Var.g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new wla(context, looper, n03Var, bundle, nd5Var, od5Var);
            case 1:
                throw ig0.d(obj);
            case 5:
                return new onc(context, looper, n03Var, (mnc) obj, (ulc) nd5Var, (ulc) od5Var);
            case 8:
                return new nnc(context, looper, n03Var, (GoogleSignInOptions) obj, (ulc) nd5Var, (ulc) od5Var);
            case 13:
                return new mxe(context, looper, 148, n03Var, nd5Var, od5Var);
            default:
                ulc ulcVar = (ulc) nd5Var;
                ulc ulcVar2 = (ulc) od5Var;
                switch (i) {
                    case 2:
                        return new dnc(context, looper, 308, n03Var, ulcVar, ulcVar2);
                    case 3:
                        return new rlc(context, looper, 449, n03Var, ulcVar, ulcVar2);
                    case 4:
                        return new cnc(context, looper, n03Var, (zfb) obj, ulcVar, ulcVar2);
                    case 5:
                    case 8:
                    case 13:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 6:
                        rncVar = new rnc(context, looper, n03Var, ulcVar, ulcVar2);
                        break;
                    case 7:
                        rncVar = new hnc(context, looper, n03Var, ulcVar, ulcVar2);
                        break;
                    case 9:
                        return new p6f(context, looper, 126, n03Var, ulcVar, ulcVar2);
                    case 10:
                        rncVar = new l3e(context, looper, n03Var, ulcVar, ulcVar2);
                        break;
                    case 11:
                        return new b0e(context, looper, 457, n03Var, ulcVar, ulcVar2);
                    case 12:
                        context.getClass();
                        looper.getClass();
                        ((tu) obj).getClass();
                        return new use(context, looper, 380, n03Var, ulcVar, ulcVar2);
                    case 14:
                        return new g6e(context, looper, 258, n03Var, ulcVar, ulcVar2);
                }
                return rncVar;
        }
    }
}
