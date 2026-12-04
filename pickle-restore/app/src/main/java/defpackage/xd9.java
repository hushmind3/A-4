package defpackage;

import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class xd9<T> {
    public final Response a;
    public final Object b;
    public final ResponseBody c;

    public xd9(Response response, Object obj, ResponseBody$Companion$asResponseBody$1 responseBody$Companion$asResponseBody$1) {
        this.a = response;
        this.b = obj;
        this.c = responseBody$Companion$asResponseBody$1;
    }

    public final String toString() {
        return this.a.toString();
    }
}
