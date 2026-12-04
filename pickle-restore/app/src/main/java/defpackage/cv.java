package defpackage;

import com.kakao.sdk.common.model.ApiError;
import com.kakao.sdk.common.model.ApiErrorCause;
import com.kakao.sdk.common.model.ApiErrorResponse;
import com.kakao.sdk.network.ExceptionWrapper;
import okhttp3.ResponseBody;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cv implements q81, rp2 {
    public final boolean a;

    public /* synthetic */ cv(boolean z) {
        this.a = z;
    }

    public abstract void a(Object obj, Throwable th);

    @Override // defpackage.q81
    public void b(c61 c61Var, Throwable th) {
        if (th instanceof ExceptionWrapper) {
            th = ((ExceptionWrapper) th).a;
        }
        if (this.a) {
            kab kabVar = j2a.d;
            s0d.n(th);
        }
        a(null, th);
    }

    @Override // defpackage.q81
    public void l(c61 c61Var, xd9 xd9Var) {
        ApiError apiError;
        Object obj = xd9Var.b;
        if (obj != null) {
            if (this.a) {
                kab kabVar = j2a.d;
                s0d.o(obj);
            }
            a(obj, null);
            return;
        }
        HttpException httpException = new HttpException(xd9Var);
        try {
            ResponseBody responseBody = httpException.b.c;
            String strH = responseBody != null ? responseBody.h() : null;
            l86 l86Var = ya6.a;
            strH.getClass();
            l86 l86Var2 = ya6.a;
            l86Var2.getClass();
            ApiErrorResponse apiErrorResponse = (ApiErrorResponse) l86Var2.b(strH, ApiErrorResponse.Companion.serializer());
            ApiErrorCause apiErrorCause = (ApiErrorCause) l86Var2.b(String.valueOf(apiErrorResponse.b()), xce.j(ApiErrorCause.Companion.serializer()));
            if (apiErrorCause == null) {
                apiErrorCause = ApiErrorCause.Unknown;
            }
            apiError = new ApiError(httpException.a, apiErrorCause, apiErrorResponse);
        } catch (Throwable th) {
            apiError = th;
        }
        b(c61Var, apiError);
    }
}
