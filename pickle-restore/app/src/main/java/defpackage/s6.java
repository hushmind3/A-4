package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s6 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object a(v6 v6Var, Request request, String str, String str2, mc3 mc3Var) {
        f6 f6Var;
        b47 b47Var;
        Request request2;
        String str3;
        if (mc3Var instanceof f6) {
            f6Var = (f6) mc3Var;
            int i = f6Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                f6Var.f = i - Integer.MIN_VALUE;
            } else {
                f6Var = new f6(mc3Var);
            }
        } else {
            f6Var = new f6(mc3Var);
        }
        Object objB = f6Var.e;
        int i2 = f6Var.f;
        p20 p20Var = null;
        Object[] objArr = 0;
        af3 af3Var = af3.a;
        if (i2 == 0) {
            ac5.d(objB);
            String strX = d4b.X(str, "Bearer ");
            f6Var.a = request;
            f6Var.b = str;
            f6Var.c = str2;
            f6Var.f = 1;
            objB = ((u47) v6Var).b(strX, f6Var);
            if (objB != af3Var) {
            }
            return af3Var;
        }
        if (i2 == 1) {
            str2 = f6Var.c;
            str = f6Var.b;
            request = f6Var.a;
            ac5.d(objB);
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b47Var = f6Var.d;
            str3 = f6Var.b;
            request2 = f6Var.a;
            ac5.d(objB);
        }
        str2 = (String) objB;
        Request request3 = request2;
        str = str3;
        request = request3;
        p20Var = new p20(str, str2, b47Var);
        Request.Builder builderA = request.a();
        builderA.a("Authorization", str);
        builderA.c.b("X-Pickle-App-Signature");
        builderA.c.b("X-Pickle-Content-SHA256");
        builderA.e = builderA.e.b(j89.a(p20.class), p20Var);
        return new Request(builderA);
        b47Var = (b47) objB;
        if (b47Var != null) {
            if (str2 == null) {
                as3 as3Var = j54.a;
                pq3 pq3Var = pq3.c;
                g6 g6Var = new g6(request, objArr == true ? 1 : 0, 0);
                f6Var.a = request;
                f6Var.b = str;
                f6Var.c = null;
                f6Var.d = b47Var;
                f6Var.f = 2;
                objB = qce.g(pq3Var, g6Var, f6Var);
                if (objB != af3Var) {
                    String str4 = str;
                    request2 = request;
                    str3 = str4;
                    str2 = (String) objB;
                    Request request4 = request2;
                    str = str3;
                    request = request4;
                }
                return af3Var;
            }
            p20Var = new p20(str, str2, b47Var);
        }
        Request.Builder builderA2 = request.a();
        builderA2.a("Authorization", str);
        builderA2.c.b("X-Pickle-App-Signature");
        builderA2.c.b("X-Pickle-Content-SHA256");
        builderA2.e = builderA2.e.b(j89.a(p20.class), p20Var);
        return new Request(builderA2);
    }

    public static final Object b(okhttp3.Call realCall, mc3 mc3Var) {
        oh1 oh1Var = new oh1(1, pia.c(mc3Var));
        oh1Var.u();
        int i = 0;
        oh1Var.w(new h6(realCall, i));
        realCall.enqueue(new k6(oh1Var, i));
        return oh1Var.s();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(Response response, Function1 function1, mc3 mc3Var) {
        l6 l6Var;
        if (mc3Var instanceof l6) {
            l6Var = (l6) mc3Var;
            int i = l6Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                l6Var.d = i - Integer.MIN_VALUE;
            } else {
                l6Var = new l6(mc3Var);
            }
        } else {
            l6Var = new l6(mc3Var);
        }
        Object obj = l6Var.c;
        int i2 = l6Var.d;
        int i3 = 0;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        af3 af3Var = af3.a;
        try {
            if (i2 == 0) {
                ac5.d(obj);
                as3 as3Var = j54.a;
                pq3 pq3Var = pq3.c;
                m6 m6Var = new m6(response, function1, lc3Var, i3);
                l6Var.a = response;
                l6Var.d = 1;
                Object objG = qce.g(pq3Var, m6Var, l6Var);
                return objG == af3Var ? af3Var : objG;
            }
            if (i2 == 1) {
                Response response2 = l6Var.a;
                ac5.d(obj);
                return obj;
            }
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            CancellationException cancellationException = l6Var.b;
            ac5.d(obj);
            throw cancellationException;
        } catch (CancellationException e) {
            sz7 sz7Var = sz7.b;
            as3 as3Var2 = j54.a;
            pq3 pq3Var2 = pq3.c;
            sz7Var.getClass();
            kotlin.coroutines.CoroutineContext ne3VarC = nye.C(sz7Var, pq3Var2);
            n6 n6Var = new n6(response, lc3Var, i3);
            l6Var.a = null;
            l6Var.b = e;
            l6Var.d = 2;
            if (qce.g(ne3VarC, n6Var, l6Var) != af3Var) {
                throw e;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(Response response, mc3 mc3Var) {
        o6 o6Var;
        if (mc3Var instanceof o6) {
            o6Var = (o6) mc3Var;
            int i = o6Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                o6Var.d = i - Integer.MIN_VALUE;
            } else {
                o6Var = new o6(mc3Var);
            }
        } else {
            o6Var = new o6(mc3Var);
        }
        Object objG = o6Var.c;
        int i2 = o6Var.d;
        int i3 = 1;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        af3 af3Var = af3.a;
        try {
            if (i2 == 0) {
                ac5.d(objG);
                as3 as3Var = j54.a;
                pq3 pq3Var = pq3.c;
                m6 m6Var = new m6(response, null);
                o6Var.a = response;
                o6Var.d = 1;
                objG = qce.g(pq3Var, m6Var, o6Var);
                if (objG == af3Var) {
                    return af3Var;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    CancellationException cancellationException = o6Var.b;
                    ac5.d(objG);
                    throw cancellationException;
                }
                response = o6Var.a;
                ac5.d(objG);
            }
            return (String) objG;
        } catch (CancellationException e) {
            Response response2 = response;
            sz7 sz7Var = sz7.b;
            as3 as3Var2 = j54.a;
            pq3 pq3Var2 = pq3.c;
            sz7Var.getClass();
            kotlin.coroutines.CoroutineContext ne3VarC = nye.C(sz7Var, pq3Var2);
            n6 n6Var = new n6(response2, lc3Var, i3);
            o6Var.a = null;
            o6Var.b = e;
            o6Var.d = 2;
            if (qce.g(ne3VarC, n6Var, o6Var) != af3Var) {
                throw e;
            }
        }
    }

    public static final Object e(long j, v6 v6Var, kotlin.coroutines.Continuation<Object> mc3Var, OkHttpClient okHttpClient, Request request) {
        Request.Builder builderA = request.a();
        qq2.a(builderA);
        y10.b.getClass();
        x10.c(builderA, request);
        fb7.c(builderA);
        if (okHttpClient == null) {
            okHttpClient = ((u47) v6Var).f;
        }
        return g(j, v6Var, mc3Var, okHttpClient, new Request(builderA));
    }

    public static /* synthetic */ Object f(v6 v6Var, Request request, OkHttpClient okHttpClient, mc3 mc3Var, int i) {
        if ((i & 2) != 0) {
            okHttpClient = null;
        }
        return e(0L, v6Var, mc3Var, okHttpClient, request);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object g(long j, v6 v6Var, kotlin.coroutines.Continuation<Object> mc3Var, OkHttpClient okHttpClient, Request request) {
        p6 p6Var;
        v6 v6Var2;
        v6 v6Var3;
        if (mc3Var instanceof p6) {
            p6Var = (p6) mc3Var;
            int i = p6Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                p6Var.g = i - Integer.MIN_VALUE;
            } else {
                p6Var = new p6(mc3Var);
            }
        } else {
            p6Var = new p6(mc3Var);
        }
        p6 p6Var2 = p6Var;
        Object objC = p6Var2.f;
        int i2 = p6Var2.g;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        af3 af3Var = af3.a;
        if (i2 == 0) {
            ac5.d(objC);
            p6Var2.a = v6Var;
            p6Var2.b = v6Var;
            p6Var2.c = okHttpClient;
            p6Var2.d = request;
            p6Var2.e = j;
            p6Var2.g = 1;
            u47 u47Var = (u47) v6Var;
            objC = u47Var.c(j, p6Var2);
            if (objC != af3Var) {
                v6Var2 = u47Var;
                v6Var3 = u47Var;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ac5.d(objC);
                return objC;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = p6Var2.e;
        request = p6Var2.d;
        okHttpClient = p6Var2.c;
        v6 v6Var4 = p6Var2.b;
        v6 v6Var5 = p6Var2.a;
        ac5.d(objC);
        v6Var2 = v6Var5;
        v6Var3 = v6Var4;
        OkHttpClient okHttpClient2 = okHttpClient;
        q6 q6Var = new q6(v6Var2, lc3Var, 0);
        p6Var2.a = null;
        p6Var2.b = null;
        p6Var2.c = null;
        p6Var2.d = null;
        p6Var2.e = j;
        p6Var2.g = 2;
        Object objH = h(v6Var3, okHttpClient2, request, (String) objC, null, q6Var, p6Var2);
        return objH == af3Var ? af3Var : objH;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:31:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:35:0x0118  */
    /* JADX WARN: Code duplicated, block: B:38:0x0125 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x0155  */
    /* JADX WARN: Code duplicated, block: B:45:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x019f A[PHI: r8 r9 r14
  0x019f: PHI (r8v20 boolean) = (r8v17 boolean), (r8v23 boolean) binds: [B:54:0x019c, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r9v24 okhttp3.OkHttpClient) = (r9v18 okhttp3.OkHttpClient), (r9v26 okhttp3.OkHttpClient) binds: [B:54:0x019c, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x019f: PHI (r14v18 java.lang.Object) = (r14v16 java.lang.Object), (r14v1 java.lang.Object) binds: [B:54:0x019c, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x01c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(v6 v6Var, OkHttpClient okHttpClient, Request request, String str, String str2, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, mc3 mc3Var) {
        r6 r6Var;
        Object obj;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var2;
        String str3;
        String str4;
        Request request2;
        OkHttpClient okHttpClient2;
        Object objB;
        v6 v6Var2;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var3;
        String str5;
        OkHttpClient okHttpClient3;
        String str6;
        Request request3;
        Response response;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var4;
        Response response2;
        String str7;
        String str8;
        boolean zD;
        kotlin.coroutines.CoroutineContext ne3VarC;
        n6 n6Var;
        boolean z;
        OkHttpClient okHttpClient4;
        String str9;
        Request request4;
        OkHttpClient okHttpClient5;
        v6 v6Var3;
        Object objB2;
        if (mc3Var instanceof r6) {
            r6Var = (r6) mc3Var;
            int i = r6Var.y1;
            if ((i & Integer.MIN_VALUE) != 0) {
                r6Var.y1 = i - Integer.MIN_VALUE;
            } else {
                r6Var = new r6(mc3Var);
            }
        } else {
            r6Var = new r6(mc3Var);
        }
        Object objD = r6Var.Z;
        int i2 = r6Var.y1;
        int i3 = 2;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        af3 af3Var = af3.a;
        switch (i2) {
            case 0:
                ac5.d(objD);
                r6Var.a = v6Var;
                r6Var.b = okHttpClient;
                r6Var.c = request;
                r6Var.d = str;
                r6Var.e = str2;
                r6Var.f = q75Var;
                r6Var.g = okHttpClient;
                r6Var.y1 = 1;
                Object objA = a(v6Var, request, str, str2, r6Var);
                if (objA != af3Var) {
                    obj = objA;
                    q75Var2 = q75Var;
                    str3 = str2;
                    str4 = str;
                    request2 = request;
                    okHttpClient2 = okHttpClient;
                    RealCall realCallA = okHttpClient.a((Request) obj);
                    r6Var.a = v6Var;
                    r6Var.b = okHttpClient2;
                    r6Var.c = request2;
                    r6Var.d = str4;
                    r6Var.e = str3;
                    r6Var.f = q75Var2;
                    r6Var.g = null;
                    r6Var.y1 = 2;
                    objB = b(realCallA, r6Var);
                    if (objB != af3Var) {
                        v6Var2 = v6Var;
                        q75Var3 = q75Var2;
                        objD = objB;
                        str5 = str3;
                        okHttpClient3 = okHttpClient2;
                        str6 = str4;
                        request3 = request2;
                        response = (Response) objD;
                        if (response.d != 401) {
                            return response;
                        }
                        r6Var.a = v6Var2;
                        r6Var.b = okHttpClient3;
                        r6Var.c = request3;
                        r6Var.d = str6;
                        r6Var.e = str5;
                        r6Var.f = q75Var3;
                        r6Var.g = response;
                        r6Var.y1 = 3;
                        objD = d(response, r6Var);
                        if (objD != af3Var) {
                            String str10 = str5;
                            q75Var4 = q75Var3;
                            response2 = response;
                            str7 = str6;
                            str8 = str10;
                            zD = x16.d(objD, "app_request_replayed");
                            if (zD && q75Var4 == null) {
                                return response2;
                            }
                            sz7 sz7Var = sz7.b;
                            as3 as3Var = j54.a;
                            pq3 pq3Var = pq3.c;
                            sz7Var.getClass();
                            ne3VarC = nye.C(sz7Var, pq3Var);
                            n6Var = new n6(response2, lc3Var, i3);
                            r6Var.a = v6Var2;
                            r6Var.b = okHttpClient3;
                            r6Var.c = request3;
                            r6Var.d = str7;
                            r6Var.e = str8;
                            r6Var.f = q75Var4;
                            r6Var.g = null;
                            r6Var.Y = zD;
                            r6Var.y1 = 4;
                            if (qce.g(ne3VarC, n6Var, r6Var) != af3Var) {
                                z = zD;
                                if (!z || q75Var4 == null) {
                                    okHttpClient4 = okHttpClient3;
                                    r6Var.a = null;
                                    r6Var.b = null;
                                    r6Var.c = null;
                                    r6Var.d = null;
                                    r6Var.e = null;
                                    r6Var.f = null;
                                    r6Var.g = null;
                                    r6Var.X = okHttpClient4;
                                    r6Var.Y = z;
                                    r6Var.y1 = 6;
                                    objD = a(v6Var2, request3, str7, str8, r6Var);
                                    if (objD != af3Var) {
                                        RealCall realCallA2 = okHttpClient4.a((Request) objD);
                                        r6Var.a = null;
                                        r6Var.b = null;
                                        r6Var.c = null;
                                        r6Var.d = null;
                                        r6Var.e = null;
                                        r6Var.f = null;
                                        r6Var.g = null;
                                        r6Var.X = null;
                                        r6Var.Y = z;
                                        r6Var.y1 = 7;
                                        objB2 = b(realCallA2, r6Var);
                                        if (objB2 != af3Var) {
                                            return objB2;
                                        }
                                    }
                                } else {
                                    r6Var.a = v6Var2;
                                    r6Var.b = okHttpClient3;
                                    r6Var.c = request3;
                                    r6Var.d = null;
                                    r6Var.e = str8;
                                    r6Var.f = null;
                                    r6Var.g = null;
                                    r6Var.Y = z;
                                    r6Var.y1 = 5;
                                    objD = q75Var4.invoke(str7, r6Var);
                                    if (objD != af3Var) {
                                        str9 = str8;
                                        request4 = request3;
                                        okHttpClient5 = okHttpClient3;
                                        v6Var3 = v6Var2;
                                        v6Var2 = v6Var3;
                                        request3 = request4;
                                        str8 = str9;
                                        okHttpClient4 = okHttpClient5;
                                        str7 = (String) objD;
                                        r6Var.a = null;
                                        r6Var.b = null;
                                        r6Var.c = null;
                                        r6Var.d = null;
                                        r6Var.e = null;
                                        r6Var.f = null;
                                        r6Var.g = null;
                                        r6Var.X = okHttpClient4;
                                        r6Var.Y = z;
                                        r6Var.y1 = 6;
                                        objD = a(v6Var2, request3, str7, str8, r6Var);
                                        if (objD != af3Var) {
                                            RealCall realCallA3 = okHttpClient4.a((Request) objD);
                                            r6Var.a = null;
                                            r6Var.b = null;
                                            r6Var.c = null;
                                            r6Var.d = null;
                                            r6Var.e = null;
                                            r6Var.f = null;
                                            r6Var.g = null;
                                            r6Var.X = null;
                                            r6Var.Y = z;
                                            r6Var.y1 = 7;
                                            objB2 = b(realCallA3, r6Var);
                                            if (objB2 != af3Var) {
                                                return objB2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return af3Var;
            case 1:
                okHttpClient = (OkHttpClient) r6Var.g;
                kotlin.jvm.functions.Function2<Object, Object, Object> q75Var5 = r6Var.f;
                String str11 = r6Var.e;
                String str12 = r6Var.d;
                Request request5 = r6Var.c;
                OkHttpClient okHttpClient6 = r6Var.b;
                v6 v6Var4 = r6Var.a;
                ac5.d(objD);
                okHttpClient2 = okHttpClient6;
                v6Var = v6Var4;
                obj = objD;
                q75Var2 = q75Var5;
                str3 = str11;
                str4 = str12;
                request2 = request5;
                RealCall realCallA4 = okHttpClient.a((Request) obj);
                r6Var.a = v6Var;
                r6Var.b = okHttpClient2;
                r6Var.c = request2;
                r6Var.d = str4;
                r6Var.e = str3;
                r6Var.f = q75Var2;
                r6Var.g = null;
                r6Var.y1 = 2;
                objB = b(realCallA4, r6Var);
                if (objB != af3Var) {
                    v6Var2 = v6Var;
                    q75Var3 = q75Var2;
                    objD = objB;
                    str5 = str3;
                    okHttpClient3 = okHttpClient2;
                    str6 = str4;
                    request3 = request2;
                    response = (Response) objD;
                    if (response.d != 401) {
                        return response;
                    }
                    r6Var.a = v6Var2;
                    r6Var.b = okHttpClient3;
                    r6Var.c = request3;
                    r6Var.d = str6;
                    r6Var.e = str5;
                    r6Var.f = q75Var3;
                    r6Var.g = response;
                    r6Var.y1 = 3;
                    objD = d(response, r6Var);
                    if (objD != af3Var) {
                        String str13 = str5;
                        q75Var4 = q75Var3;
                        response2 = response;
                        str7 = str6;
                        str8 = str13;
                        zD = x16.d(objD, "app_request_replayed");
                        if (zD) {
                        }
                        sz7 sz7Var2 = sz7.b;
                        as3 as3Var2 = j54.a;
                        pq3 pq3Var2 = pq3.c;
                        sz7Var2.getClass();
                        ne3VarC = nye.C(sz7Var2, pq3Var2);
                        n6Var = new n6(response2, lc3Var, i3);
                        r6Var.a = v6Var2;
                        r6Var.b = okHttpClient3;
                        r6Var.c = request3;
                        r6Var.d = str7;
                        r6Var.e = str8;
                        r6Var.f = q75Var4;
                        r6Var.g = null;
                        r6Var.Y = zD;
                        r6Var.y1 = 4;
                        if (qce.g(ne3VarC, n6Var, r6Var) != af3Var) {
                            z = zD;
                            if (z) {
                            }
                            okHttpClient4 = okHttpClient3;
                            r6Var.a = null;
                            r6Var.b = null;
                            r6Var.c = null;
                            r6Var.d = null;
                            r6Var.e = null;
                            r6Var.f = null;
                            r6Var.g = null;
                            r6Var.X = okHttpClient4;
                            r6Var.Y = z;
                            r6Var.y1 = 6;
                            objD = a(v6Var2, request3, str7, str8, r6Var);
                            if (objD != af3Var) {
                                RealCall realCallA5 = okHttpClient4.a((Request) objD);
                                r6Var.a = null;
                                r6Var.b = null;
                                r6Var.c = null;
                                r6Var.d = null;
                                r6Var.e = null;
                                r6Var.f = null;
                                r6Var.g = null;
                                r6Var.X = null;
                                r6Var.Y = z;
                                r6Var.y1 = 7;
                                objB2 = b(realCallA5, r6Var);
                                if (objB2 != af3Var) {
                                    return objB2;
                                }
                            }
                        }
                    }
                }
                return af3Var;
            case 2:
                q75Var3 = r6Var.f;
                str5 = r6Var.e;
                str6 = r6Var.d;
                request2 = r6Var.c;
                OkHttpClient okHttpClient7 = r6Var.b;
                v6 v6Var5 = r6Var.a;
                ac5.d(objD);
                v6Var2 = v6Var5;
                okHttpClient3 = okHttpClient7;
                request3 = request2;
                response = (Response) objD;
                if (response.d != 401) {
                    return response;
                }
                r6Var.a = v6Var2;
                r6Var.b = okHttpClient3;
                r6Var.c = request3;
                r6Var.d = str6;
                r6Var.e = str5;
                r6Var.f = q75Var3;
                r6Var.g = response;
                r6Var.y1 = 3;
                objD = d(response, r6Var);
                if (objD != af3Var) {
                    String str14 = str5;
                    q75Var4 = q75Var3;
                    response2 = response;
                    str7 = str6;
                    str8 = str14;
                    zD = x16.d(objD, "app_request_replayed");
                    if (zD) {
                    }
                    sz7 sz7Var3 = sz7.b;
                    as3 as3Var3 = j54.a;
                    pq3 pq3Var3 = pq3.c;
                    sz7Var3.getClass();
                    ne3VarC = nye.C(sz7Var3, pq3Var3);
                    n6Var = new n6(response2, lc3Var, i3);
                    r6Var.a = v6Var2;
                    r6Var.b = okHttpClient3;
                    r6Var.c = request3;
                    r6Var.d = str7;
                    r6Var.e = str8;
                    r6Var.f = q75Var4;
                    r6Var.g = null;
                    r6Var.Y = zD;
                    r6Var.y1 = 4;
                    if (qce.g(ne3VarC, n6Var, r6Var) != af3Var) {
                        z = zD;
                        if (z) {
                        }
                        okHttpClient4 = okHttpClient3;
                        r6Var.a = null;
                        r6Var.b = null;
                        r6Var.c = null;
                        r6Var.d = null;
                        r6Var.e = null;
                        r6Var.f = null;
                        r6Var.g = null;
                        r6Var.X = okHttpClient4;
                        r6Var.Y = z;
                        r6Var.y1 = 6;
                        objD = a(v6Var2, request3, str7, str8, r6Var);
                        if (objD != af3Var) {
                            RealCall realCallA6 = okHttpClient4.a((Request) objD);
                            r6Var.a = null;
                            r6Var.b = null;
                            r6Var.c = null;
                            r6Var.d = null;
                            r6Var.e = null;
                            r6Var.f = null;
                            r6Var.g = null;
                            r6Var.X = null;
                            r6Var.Y = z;
                            r6Var.y1 = 7;
                            objB2 = b(realCallA6, r6Var);
                            if (objB2 != af3Var) {
                                return objB2;
                            }
                        }
                    }
                }
                return af3Var;
            case 3:
                response2 = (Response) r6Var.g;
                q75Var4 = r6Var.f;
                str8 = r6Var.e;
                str7 = r6Var.d;
                request3 = r6Var.c;
                okHttpClient3 = r6Var.b;
                v6Var2 = r6Var.a;
                ac5.d(objD);
                zD = x16.d(objD, "app_request_replayed");
                if (zD) {
                }
                sz7 sz7Var4 = sz7.b;
                as3 as3Var4 = j54.a;
                pq3 pq3Var4 = pq3.c;
                sz7Var4.getClass();
                ne3VarC = nye.C(sz7Var4, pq3Var4);
                n6Var = new n6(response2, lc3Var, i3);
                r6Var.a = v6Var2;
                r6Var.b = okHttpClient3;
                r6Var.c = request3;
                r6Var.d = str7;
                r6Var.e = str8;
                r6Var.f = q75Var4;
                r6Var.g = null;
                r6Var.Y = zD;
                r6Var.y1 = 4;
                if (qce.g(ne3VarC, n6Var, r6Var) != af3Var) {
                    z = zD;
                    if (z) {
                    }
                    okHttpClient4 = okHttpClient3;
                    r6Var.a = null;
                    r6Var.b = null;
                    r6Var.c = null;
                    r6Var.d = null;
                    r6Var.e = null;
                    r6Var.f = null;
                    r6Var.g = null;
                    r6Var.X = okHttpClient4;
                    r6Var.Y = z;
                    r6Var.y1 = 6;
                    objD = a(v6Var2, request3, str7, str8, r6Var);
                    if (objD != af3Var) {
                        RealCall realCallA7 = okHttpClient4.a((Request) objD);
                        r6Var.a = null;
                        r6Var.b = null;
                        r6Var.c = null;
                        r6Var.d = null;
                        r6Var.e = null;
                        r6Var.f = null;
                        r6Var.g = null;
                        r6Var.X = null;
                        r6Var.Y = z;
                        r6Var.y1 = 7;
                        objB2 = b(realCallA7, r6Var);
                        if (objB2 != af3Var) {
                            return objB2;
                        }
                    }
                }
                return af3Var;
            case 4:
                z = r6Var.Y;
                q75Var4 = r6Var.f;
                str8 = r6Var.e;
                str7 = r6Var.d;
                request3 = r6Var.c;
                okHttpClient3 = r6Var.b;
                v6Var2 = r6Var.a;
                ac5.d(objD);
                if (z) {
                }
                okHttpClient4 = okHttpClient3;
                r6Var.a = null;
                r6Var.b = null;
                r6Var.c = null;
                r6Var.d = null;
                r6Var.e = null;
                r6Var.f = null;
                r6Var.g = null;
                r6Var.X = okHttpClient4;
                r6Var.Y = z;
                r6Var.y1 = 6;
                objD = a(v6Var2, request3, str7, str8, r6Var);
                if (objD != af3Var) {
                    RealCall realCallA8 = okHttpClient4.a((Request) objD);
                    r6Var.a = null;
                    r6Var.b = null;
                    r6Var.c = null;
                    r6Var.d = null;
                    r6Var.e = null;
                    r6Var.f = null;
                    r6Var.g = null;
                    r6Var.X = null;
                    r6Var.Y = z;
                    r6Var.y1 = 7;
                    objB2 = b(realCallA8, r6Var);
                    if (objB2 != af3Var) {
                        return objB2;
                    }
                }
                return af3Var;
            case 5:
                z = r6Var.Y;
                str9 = r6Var.e;
                request4 = r6Var.c;
                okHttpClient5 = r6Var.b;
                v6Var3 = r6Var.a;
                ac5.d(objD);
                v6Var2 = v6Var3;
                request3 = request4;
                str8 = str9;
                okHttpClient4 = okHttpClient5;
                str7 = (String) objD;
                r6Var.a = null;
                r6Var.b = null;
                r6Var.c = null;
                r6Var.d = null;
                r6Var.e = null;
                r6Var.f = null;
                r6Var.g = null;
                r6Var.X = okHttpClient4;
                r6Var.Y = z;
                r6Var.y1 = 6;
                objD = a(v6Var2, request3, str7, str8, r6Var);
                if (objD != af3Var) {
                    RealCall realCallA9 = okHttpClient4.a((Request) objD);
                    r6Var.a = null;
                    r6Var.b = null;
                    r6Var.c = null;
                    r6Var.d = null;
                    r6Var.e = null;
                    r6Var.f = null;
                    r6Var.g = null;
                    r6Var.X = null;
                    r6Var.Y = z;
                    r6Var.y1 = 7;
                    objB2 = b(realCallA9, r6Var);
                    if (objB2 != af3Var) {
                        return objB2;
                    }
                }
                return af3Var;
            case 6:
                z = r6Var.Y;
                okHttpClient4 = r6Var.X;
                ac5.d(objD);
                RealCall realCallA10 = okHttpClient4.a((Request) objD);
                r6Var.a = null;
                r6Var.b = null;
                r6Var.c = null;
                r6Var.d = null;
                r6Var.e = null;
                r6Var.f = null;
                r6Var.g = null;
                r6Var.X = null;
                r6Var.Y = z;
                r6Var.y1 = 7;
                objB2 = b(realCallA10, r6Var);
                if (objB2 != af3Var) {
                    return af3Var;
                }
                return objB2;
            case 7:
                ac5.d(objD);
                return objD;
            default:
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
