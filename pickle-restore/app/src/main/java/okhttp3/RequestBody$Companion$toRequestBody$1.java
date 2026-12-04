package okhttp3;

import defpackage.j41;
import defpackage.v11;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestBody$Companion$toRequestBody$1 extends RequestBody {
    public final /* synthetic */ MediaType b;
    public final /* synthetic */ j41 c;

    public RequestBody$Companion$toRequestBody$1(MediaType mediaType, j41 j41Var) {
        this.b = mediaType;
        this.c = j41Var;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        return this.c.d();
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return this.b;
    }

    @Override // okhttp3.RequestBody
    public final void d(v11 v11Var) {
        v11Var.u0(this.c);
    }
}
