package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import com.google.android.gms.internal.play_billing.zzhb;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.places.internal.zzbtb;
import com.google.android.libraries.places.internal.zzbtc;
import com.google.android.recaptcha.internal.zzcv;
import com.google.android.recaptcha.internal.zzow;
import com.google.android.recaptcha.internal.zzox;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import okhttp3.EventListener;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1c implements z9c, zs4, xb6, EventListener.Factory {
    public static /* synthetic */ void a() throws zzbtb {
        throw new zzbtb();
    }

    public static /* synthetic */ void e(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static /* synthetic */ void f(int i, int i2, Throwable th) throws zzcv {
        throw new zzcv(i, i2, th);
    }

    public static /* synthetic */ void g(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj.toString()));
    }

    public static /* synthetic */ void h(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void i(String str) throws zzbtc {
        throw new zzbtc(str);
    }

    public static /* synthetic */ void j(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void k(String str, Object[] objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static /* synthetic */ void l(Throwable th) {
        throw new RuntimeRemoteException(th);
    }

    public static /* synthetic */ void m() throws zzow {
        throw new zzow("Protocol message tag had invalid wire type.");
    }

    public static /* synthetic */ void n(String str) throws zzer {
        throw new zzer(str);
    }

    public static /* synthetic */ void o(String str) throws zzhb {
        throw new zzhb(str);
    }

    public static /* synthetic */ void p(String str) throws zzox {
        throw new zzox(str);
    }

    @Override // defpackage.xb6
    public cee b(ada adaVar) throws GeneralSecurityException {
        nf nfVar;
        tx8 tx8Var = (tx8) adaVar;
        if (!tx8Var.a.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
            in3.n("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
            return null;
        }
        try {
            bic bicVarA = bic.A(tx8Var.c, xr4.a());
            if (bicVarA.y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            t88 t88Var = tx8Var.e;
            int iOrdinal = t88Var.ordinal();
            if (iOrdinal == 1) {
                nfVar = nf.y1;
            } else if (iOrdinal == 2) {
                nfVar = nf.z1;
            } else if (iOrdinal == 3) {
                nfVar = nf.A1;
            } else {
                if (iOrdinal != 4) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + t88Var.b());
                }
                nfVar = nf.z1;
            }
            return cic.m(nfVar, new r87(k41.a(bicVarA.x().i()), 14), tx8Var.f);
        } catch (InvalidProtocolBufferException unused) {
            mn5.m("Parsing XChaCha20Poly1305Key failed");
            return null;
        }
    }

    @Override // defpackage.zs4
    public ws4[] c() {
        return new ws4[]{new ebc()};
    }

    @Override // defpackage.z9c
    public trb filter(ou ouVar) {
        return new trb(ouVar, d28.a);
    }
}
