package defpackage;

import com.pickle.client.protocol.support.TransportError;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class x02 implements bo2 {
    public static final MediaType c;
    public final HttpUrl a;
    public final v6 b;

    static {
        v89 v89Var = MediaType.d;
        c = MediaType.Companion.a("application/json");
    }

    public x02(HttpUrl httpUrl, u47 u47Var, kotlin.jvm.functions.Function0<Object> t6Var) {
        httpUrl.getClass();
        u47Var.getClass();
        this.a = httpUrl;
        this.b = u47Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(String str, int i, mc3 mc3Var) throws TransportError {
        r02 r02Var;
        if (mc3Var instanceof r02) {
            r02Var = (r02) mc3Var;
            int i2 = r02Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r02Var.c = i2 - Integer.MIN_VALUE;
            } else {
                r02Var = new r02(this, mc3Var);
            }
        } else {
            r02Var = new r02(this, mc3Var);
        }
        r02 r02Var2 = r02Var;
        Object obj = r02Var2.a;
        int i3 = r02Var2.c;
        if (i3 == 0) {
            ac5.d(obj);
            byte[] bArrA = new t96(bb7.j(new vb8("seq", new s96(i)), new vb8("device_id", new u96("")))).a();
            String strM = by8.m("api/rooms/", str, "/read");
            r02Var2.c = 1;
            Serializable serializableF = f("PUT", strM, wj4.a, bArrA, r02Var2);
            Serializable serializable = af3.a;
            if (serializableF == serializable) {
                return serializable;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(String str, int i, int i2, mc3 mc3Var) throws TransportError {
        s02 s02Var;
        if (mc3Var instanceof s02) {
            s02Var = (s02) mc3Var;
            int i3 = s02Var.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s02Var.c = i3 - Integer.MIN_VALUE;
            } else {
                s02Var = new s02(this, mc3Var);
            }
        } else {
            s02Var = new s02(this, mc3Var);
        }
        s02 s02Var2 = s02Var;
        Object objF = s02Var2.a;
        int i4 = s02Var2.c;
        if (i4 == 0) {
            ac5.d(objF);
            Map mapJ = bb7.j(new vb8("after_seq", String.valueOf(i)), new vb8("limit", String.valueOf(i2)));
            s02Var2.c = 1;
            objF = f("GET", "api/rooms/" + str + "/history/delta", mapJ, null, s02Var2);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i4 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        Object objB = ko2.b(j02.Companion.serializer(), (byte[]) objF);
        if (objB == null || ((j02) objB).a != 1) {
            throw new TransportError("invalid_response", "채팅 히스토리 본문 형태 불일치", null, 4);
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(String str, Integer num, int i, mc3 mc3Var) throws TransportError {
        t02 t02Var;
        if (mc3Var instanceof t02) {
            t02Var = (t02) mc3Var;
            int i2 = t02Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t02Var.c = i2 - Integer.MIN_VALUE;
            } else {
                t02Var = new t02(this, mc3Var);
            }
        } else {
            t02Var = new t02(this, mc3Var);
        }
        t02 t02Var2 = t02Var;
        Object objF = t02Var2.a;
        int i3 = t02Var2.c;
        if (i3 == 0) {
            ac5.d(objF);
            HashMap map = new HashMap();
            map.put("limit", String.valueOf(i));
            if (num != null) {
                map.put("before_seq", String.valueOf(num.intValue()));
            }
            String strM = by8.m("api/rooms/", str, "/history/page");
            t02Var2.c = 1;
            objF = f("GET", strM, map, null, t02Var2);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        Object objB = ko2.b(m02.Companion.serializer(), (byte[]) objF);
        if (objB == null || ((m02) objB).a != 1) {
            throw new TransportError("invalid_response", "채팅 히스토리 본문 형태 불일치", null, 4);
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(mc3 mc3Var) {
        u02 u02Var;
        if (mc3Var instanceof u02) {
            u02Var = (u02) mc3Var;
            int i = u02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                u02Var.c = i - Integer.MIN_VALUE;
            } else {
                u02Var = new u02(this, mc3Var);
            }
        } else {
            u02Var = new u02(this, mc3Var);
        }
        u02 u02Var2 = u02Var;
        Object objF = u02Var2.a;
        int i2 = u02Var2.c;
        if (i2 == 0) {
            ac5.d(objF);
            u02Var2.c = 1;
            objF = f("GET", "api/sync", wj4.a, null, u02Var2);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        l86 l86Var = ko2.a;
        kl2 kl2Var = (kl2) ko2.b(kl2.Companion.serializer(), (byte[]) objF);
        if (kl2Var != null) {
            return kl2Var;
        }
        throw new TransportError("invalid_response", "룸 목록 본문 형태 불일치", null, 4);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(String str, mc3 mc3Var) throws TransportError {
        v02 v02Var;
        if (mc3Var instanceof v02) {
            v02Var = (v02) mc3Var;
            int i = v02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                v02Var.c = i - Integer.MIN_VALUE;
            } else {
                v02Var = new v02(this, mc3Var);
            }
        } else {
            v02Var = new v02(this, mc3Var);
        }
        v02 v02Var2 = v02Var;
        Object objF = v02Var2.a;
        int i2 = v02Var2.c;
        if (i2 == 0) {
            ac5.d(objF);
            v02Var2.c = 1;
            objF = f("GET", "api/rooms/" + str + "/history", wj4.a, null, v02Var2);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        Object objB = ko2.b(om2.Companion.serializer(), (byte[]) objF);
        if (objB == null || ((om2) objB).a != 1) {
            throw new TransportError("invalid_response", "채팅 히스토리 본문 형태 불일치", null, 4);
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a2, code lost:
    
        if (r12 == r6) goto L34;
     */
    /* JADX WARN: Type inference failed for: r8v6, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable f(java.lang.String r8, java.lang.String r9, java.util.Map r10, byte[] r11, defpackage.mc3 r12) throws com.pickle.client.protocol.support.TransportError {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x02.f(java.lang.String, java.lang.String, java.util.Map, byte[], mc3):java.io.Serializable");
    }
}
