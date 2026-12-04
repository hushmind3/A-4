package okhttp3;

import defpackage.f11;
import defpackage.w11;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ResponseBody$Companion$asResponseBody$1 extends ResponseBody {
    public final /* synthetic */ MediaType b;
    public final /* synthetic */ long c;
    public final /* synthetic */ f11 d;

    public ResponseBody$Companion$asResponseBody$1(MediaType mediaType, long j, f11 f11Var) {
        this.b = mediaType;
        this.c = j;
        this.d = f11Var;
    }

    @Override // okhttp3.ResponseBody
    public final long c() {
        return this.c;
    }

    @Override // okhttp3.ResponseBody
    public final MediaType f() {
        return this.b;
    }

    @Override // okhttp3.ResponseBody
    public final w11 m0() {
        return this.d;
    }
}
