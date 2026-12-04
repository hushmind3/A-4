package defpackage;

import android.util.Log;
import androidx.compose.runtime.Composer;
import com.pickle.client.secure.SecureBridgeError;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.c;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class l6a implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ r75 X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ l6a(kotlin.jvm.functions.Function0<Object> b75Var, kotlin.jvm.functions.Function0<Object> b75Var2, kotlinx.coroutines.flow.StateFlow<Object> i59Var, k21 k21Var, Map map, kotlin.jvm.functions.Function0<Object> b75Var3, p03 p03Var, int i) {
        this.b = b75Var;
        this.c = b75Var2;
        this.d = i59Var;
        this.e = k21Var;
        this.f = map;
        this.g = b75Var3;
        this.X = p03Var;
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object obj3;
        switch (this.a) {
            case 0:
                cv5 cv5Var = (cv5) this.b;
                tz9 tz9Var = (tz9) this.c;
                t6a t6aVar = (t6a) this.d;
                Object obj4 = (c) this.e;
                u6a u6aVar = (u6a) this.f;
                String str2 = (String) this.g;
                q1 q1Var = (q1) this.X;
                String str3 = (String) obj;
                i6a i6aVar = (i6a) obj2;
                str3.getClass();
                i6aVar.getClass();
                Object obj5 = ((AtomicReference) cv5Var.b).get();
                k6a k6aVar = k6a.b;
                if (obj5 == k6aVar) {
                    try {
                        if (j6a.a.contains(str3)) {
                            obj4 = j6a.c(str3, i6aVar, tz9Var);
                        } else {
                            if (!t6a.f.contains(str3)) {
                                switch (str3.hashCode()) {
                                    case -235365105:
                                        if (str3.equals("publish")) {
                                            Object obj6 = i6aVar.a.get("fields");
                                            c cVar = obj6 instanceof c ? (c) obj6 : null;
                                            Object s = cVar != null ? bb7.s(cVar) : wj4.a;
                                            if (((AtomicReference) cv5Var.b).get() == k6aVar) {
                                                q1Var.invoke(s);
                                            }
                                            obj4 = JsonNull.INSTANCE;
                                            break;
                                        }
                                        int i = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                    case 107332:
                                        if (str3.equals("log")) {
                                            i6aVar.i("message");
                                            Log.i("SecureBridgeHost", "program log");
                                            obj4 = JsonNull.INSTANCE;
                                            break;
                                        }
                                        int i2 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                    case 105010972:
                                        if (str3.equals("nowMs")) {
                                            obj4 = f86.b(Long.valueOf(System.currentTimeMillis()));
                                            break;
                                        }
                                        int i22 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                    case 780852260:
                                        if (str3.equals("deviceInfo")) {
                                            break;
                                        }
                                        int i222 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                    case 1717135029:
                                        if (str3.equals("storeGet")) {
                                            String j = i6aVar.j("key");
                                            u6aVar.getClass();
                                            str2.getClass();
                                            synchronized (u6aVar.b) {
                                                str = (String) u6aVar.d(str2).get(j);
                                            }
                                            if (str != null) {
                                                obj3 = f86.c(str);
                                                if (obj3 == null) {
                                                }
                                                obj4 = obj3;
                                                break;
                                            }
                                            obj3 = JsonNull.INSTANCE;
                                            obj4 = obj3;
                                        }
                                        int i2222 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                    case 1717146561:
                                        if (str3.equals("storeSet")) {
                                            u6aVar.c(str2, i6aVar.j("key"), i6aVar.i("value"));
                                            obj4 = JsonNull.INSTANCE;
                                            break;
                                        }
                                        int i22222 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                    default:
                                        int i222222 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str3));
                                }
                            }
                            obj4 = t6aVar.a(str3, i6aVar);
                        }
                    } catch (SecureBridgeError e) {
                        obj4 = new ce9(e);
                    }
                } else {
                    obj4 = new ce9(new SecureBridgeError("cancelled", ""));
                }
                return new ee9(obj4);
            default:
                ((Integer) obj2).getClass();
                lye.a((kotlin.jvm.functions.Function0<Object>) this.b, (kotlin.jvm.functions.Function0<Object>) this.c, (kotlinx.coroutines.flow.StateFlow<Object>) this.d, (k21) this.e, (Map) this.f, (kotlin.jvm.functions.Function0<Object>) this.g, (p03) this.X, (Composer) obj, j6f.c(1572865));
                return kxb.a;
        }
    }

    public /* synthetic */ l6a(cv5 cv5Var, tz9 tz9Var, t6a t6aVar, kotlinx.serialization.json.JsonObject cVar, u6a u6aVar, String str, q1 q1Var) {
        this.b = cv5Var;
        this.c = tz9Var;
        this.d = t6aVar;
        this.e = cVar;
        this.f = u6aVar;
        this.g = str;
        this.X = q1Var;
    }
}
