package okhttp3;

import defpackage.v11;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestBody$Companion$toRequestBody$3 extends RequestBody {
    public final /* synthetic */ MediaType b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte[] d;

    public RequestBody$Companion$toRequestBody$3(int i, MediaType mediaType, byte[] bArr) {
        this.b = mediaType;
        this.c = i;
        this.d = bArr;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        return this.c;
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return this.b;
    }

    @Override // okhttp3.RequestBody
    public final void d(v11 v11Var) {
        v11Var.E(this.d, this.c);
    }
}
