package defpackage;

public final class session_a_support {
    public static Object c(com.pickle.client.protocol.session.a host, mc3 mc3Var) {
        uda udaVar;
        int i2;
        wn4 wn4Var;
        Map map;
        Double c;
        Double c2;
        String obj;
        Double m;
        v96 v96Var;
        try {
            if (mc3Var instanceof uda) {
                udaVar = (uda) mc3Var;
                int i3 = udaVar.c;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    udaVar.c = i3 - Integer.MIN_VALUE;
                    Object obj2 = udaVar.a;
                    i2 = udaVar.c;
                    wn4Var = vn4.a;
                    double d = 0.0d;
                    String str = null;
                    af3 af3Var = af3.a;
                    if (i2 != 0) {
                        ac5.d(obj2);
                        Request.Builder builder = new Request.Builder();
                        HttpUrl.Builder f = host.a.f();
                        f.b("api/session/establishment");
                        builder.a = f.d();
                        builder.b("GET", null);
                        Request request = new Request(builder);
                        v6 v6Var = host.b;
                        OkHttpClient.Builder c3 = ((u47) v6Var).f.c();
                        c3.c(i);
                        OkHttpClient okHttpClient = new OkHttpClient(c3);
                        udaVar.c = 1;
                        obj2 = s6.f(v6Var, request, okHttpClient, udaVar, 4);
                        if (obj2 == af3Var) {
                            return af3Var;
                        }
                    } else if (i2 == 1) {
                        ac5.d(obj2);
                    } else {
                        if (i2 != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj2);
                        ltb ltbVar = (ltb) obj2;
                        int intValue = ((Number) ltbVar.a).intValue();
                        String str2 = (String) ltbVar.b;
                        byte[] bArr = (byte[]) ltbVar.c;
                        if (intValue == 200) {
                            v96.Companion.getClass();
                            v96 c4 = q96.c(bArr);
                            if (c4 != null) {
                                map = c4.d();
                                if (map != null && (v96Var = (v96) map.get("state")) != null) {
                                    str = v96Var.e();
                                }
                                if (str != null) {
                                    if (str2 != null && (obj = d4b.p0(str2).toString()) != null && (m = j4b.m(obj)) != null) {
                                        d = Math.max(m.doubleValue(), 0.0d);
                                    }
                                    return new qn4(wn4Var, d);
                                }
                                v96 v96Var2 = (v96) map.get("poll_after_s");
                                double max = Math.max((v96Var2 == null || (c2 = v96Var2.c()) == null) ? 0.0d : c2.doubleValue(), 0.0d);
                                v96 v96Var3 = (v96) map.get("retry_after_s");
                                if (v96Var3 != null && (c = v96Var3.c()) != null) {
                                    d = c.doubleValue();
                                }
                                switch (str.hashCode()) {
                                    case -1950320381:
                                        break;
                                    case -1281977283:
                                        if (str.equals("failed")) {
                                            wn4Var = new sn4(d);
                                            break;
                                        }
                                        break;
                                    case -1039117529:
                                        break;
                                    case -344107501:
                                        break;
                                    case 3387192:
                                        break;
                                    case 1146090632:
                                        if (str.equals("room_attached")) {
                                            wn4Var = rn4.a;
                                            break;
                                        }
                                        break;
                                    case 1169075481:
                                        break;
                                }
                                return new qn4(wn4Var, max);
                            }
                        }
                        map = null;
                        if (map != null) {
                            str = v96Var.e();
                        }
                        if (str != null) {
                        }
                    }
                    l1a l1aVar = new l1a(17);
                    udaVar.c = 2;
                    obj2 = s6.c((Response) obj2, l1aVar, udaVar);
                }
            }
            if (i2 != 0) {
            }
            l1a l1aVar2 = new l1a(17);
            udaVar.c = 2;
            obj2 = s6.c((Response) obj2, l1aVar2, udaVar);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return new qn4(wn4Var, 0.0d);
        }
        udaVar = new uda(this, mc3Var);
        Object obj22 = udaVar.a;
        i2 = udaVar.c;
        wn4Var = vn4.a;
        double d2 = 0.0d;
        String str3 = null;
        af3 af3Var2 = af3.a;
    }
}
