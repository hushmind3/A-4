package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class q28 implements c61 {
    public Throwable X;
    public boolean Y;
    public final dc9 a;
    public final Object b;
    public final Object[] c;
    public final Call.Factory d;
    public final jd3 e;
    public volatile boolean f;
    public Call g;

    public q28(dc9 dc9Var, Object obj, Object[] objArr, Call.Factory factory, jd3 jd3Var) {
        this.a = dc9Var;
        this.b = obj;
        this.c = objArr;
        this.d = factory;
        this.e = jd3Var;
    }

    @Override // defpackage.c61
    public final synchronized Request a() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return d().a();
    }

    public final Call b() {
        HttpUrl.Builder builder;
        HttpUrl httpUrlD;
        dc9 dc9Var = this.a;
        i2f[] i2fVarArr = dc9Var.k;
        Object[] objArr = this.c;
        int length = objArr.length;
        if (length != i2fVarArr.length) {
            in3.n(ig0.h(i2fVarArr.length, ")", qz3.m(length, "Argument count (", ") doesn't match expected count (")));
            return null;
        }
        vb9 vb9Var = new vb9(dc9Var.d, dc9Var.c, dc9Var.e, dc9Var.f, dc9Var.g, dc9Var.h, dc9Var.i, dc9Var.j);
        if (dc9Var.l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            i2fVarArr[i].c(vb9Var, objArr[i]);
        }
        HttpUrl.Builder builder2 = vb9Var.d;
        if (builder2 != null) {
            httpUrlD = builder2.d();
        } else {
            String str = vb9Var.c;
            HttpUrl httpUrl = vb9Var.b;
            httpUrl.getClass();
            str.getClass();
            try {
                builder = new HttpUrl.Builder();
                builder.f(httpUrl, str);
            } catch (IllegalArgumentException unused) {
                builder = null;
            }
            httpUrlD = builder != null ? builder.d() : null;
            if (httpUrlD == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(httpUrl);
                zq9.n(sb, ", Relative: ", vb9Var.c);
                return null;
            }
        }
        RequestBody ub9Var = vb9Var.k;
        if (ub9Var == null) {
            FormBody.Builder builder3 = vb9Var.j;
            if (builder3 != null) {
                ub9Var = new FormBody(builder3.a, builder3.b);
            } else {
                MultipartBody.Builder builder4 = vb9Var.i;
                if (builder4 != null) {
                    ArrayList arrayList2 = builder4.c;
                    if (arrayList2.isEmpty()) {
                        in3.j("Multipart body must have at least one part.");
                        return null;
                    }
                    ub9Var = new MultipartBody(builder4.a, builder4.b, _UtilJvmKt.j(arrayList2));
                } else if (vb9Var.h) {
                    int i2 = RequestBody.a;
                    _UtilCommonKt.a(0L, 0L, 0L);
                    ub9Var = new RequestBody$Companion$toRequestBody$3(0, null, new byte[0]);
                }
            }
        }
        MediaType mediaType = vb9Var.g;
        Headers.Builder builder5 = vb9Var.f;
        if (mediaType != null) {
            if (ub9Var != null) {
                ub9Var = new ub9(ub9Var, mediaType);
            } else {
                builder5.a("Content-Type", mediaType.a);
            }
        }
        Request.Builder builder6 = vb9Var.e;
        builder6.a = httpUrlD;
        builder5.getClass();
        builder6.c = _HeadersCommonKt.d(_HeadersCommonKt.b(builder5));
        builder6.b(vb9Var.a, ub9Var);
        builder6.e = builder6.e.b(j89.a(j26.class), new j26(dc9Var.a, this.b, dc9Var.b, arrayList));
        return this.d.a(new Request(builder6));
    }

    @Override // defpackage.c61
    public final xd9 c() {
        Call callD;
        synchronized (this) {
            if (this.Y) {
                throw new IllegalStateException("Already executed.");
            }
            this.Y = true;
            callD = d();
        }
        if (this.f) {
            callD.cancel();
        }
        return e(callD.c());
    }

    @Override // defpackage.c61
    public final void cancel() {
        Call call;
        this.f = true;
        synchronized (this) {
            call = this.g;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // defpackage.c61
    public final c61 clone() {
        return new q28(this.a, this.b, this.c, this.d, this.e);
    }

    public final Call d() throws IOException {
        Call call = this.g;
        if (call != null) {
            return call;
        }
        Throwable th = this.X;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            Call callB = b();
            this.g = callB;
            return callB;
        } catch (IOException | Error | RuntimeException e) {
            w2f.p(e);
            this.X = e;
            throw e;
        }
    }

    public final xd9 e(Response response) throws IOException {
        ResponseBody responseBody = response.g;
        Response.Builder builderC = response.c();
        builderC.g = new p28(responseBody.f(), responseBody.c());
        Response responseA = builderC.a();
        boolean z = responseA.D1;
        int i = responseA.d;
        if (i < 200 || i >= 300) {
            try {
                f11 f11Var = new f11();
                responseBody.m0().F(f11Var);
                ResponseBody$Companion$asResponseBody$1 responseBody$Companion$asResponseBody$1 = new ResponseBody$Companion$asResponseBody$1(responseBody.f(), responseBody.c(), f11Var);
                if (z) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                xd9 xd9Var = new xd9(responseA, null, responseBody$Companion$asResponseBody$1);
                responseBody.close();
                return xd9Var;
            } catch (Throwable th) {
                responseBody.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            responseBody.close();
            if (z) {
                return new xd9(responseA, null, null);
            }
            in3.n("rawResponse must be successful response");
            return null;
        }
        o28 o28Var = new o28(responseBody);
        try {
            Object objD = this.e.d(o28Var);
            if (z) {
                return new xd9(responseA, objD, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = o28Var.d;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.c61
    public final boolean f() {
        boolean z = true;
        if (this.f) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.g;
                if (call == null || !call.f()) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.c61
    public final void p(q81 q81Var) {
        Call call;
        Throwable th;
        synchronized (this) {
            try {
                if (this.Y) {
                    throw new IllegalStateException("Already executed.");
                }
                this.Y = true;
                call = this.g;
                th = this.X;
                if (call == null && th == null) {
                    try {
                        Call callB = b();
                        this.g = callB;
                        call = callB;
                    } catch (Throwable th2) {
                        th = th2;
                        w2f.p(th);
                        this.X = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            q81Var.b(this, th);
            return;
        }
        if (this.f) {
            call.cancel();
        }
        call.l(new zk7(this, false, q81Var, 6));
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final Object m127clone() {
        return new q28(this.a, this.b, this.c, this.d, this.e);
    }
}
