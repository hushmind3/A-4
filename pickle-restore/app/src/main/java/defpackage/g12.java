package defpackage;

import com.pickle.client.protocol.support.TransportError;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class g12 implements lm2 {
    public static final MediaType e;
    public final HttpUrl a;
    public final v6 b;
    public final m80 c;
    public final wy d;

    static {
        v89 v89Var = MediaType.d;
        e = MediaType.Companion.a("application/json");
    }

    public g12(HttpUrl httpUrl, u47 u47Var, m80 m80Var, wy wyVar) {
        httpUrl.getClass();
        u47Var.getClass();
        m80Var.getClass();
        this.a = httpUrl;
        this.b = u47Var;
        this.c = m80Var;
        this.d = wyVar;
    }

    public static mo2 b(byte[] bArr) throws TransportError {
        mo2 mo2Var;
        Map mapD;
        v96 v96Var;
        String strE;
        v96.Companion.getClass();
        v96 v96VarC = q96.c(bArr);
        if (v96VarC == null || (mapD = v96VarC.d()) == null || (v96Var = (v96) mapD.get("status")) == null || (strE = v96Var.e()) == null) {
            mo2Var = null;
        } else {
            v96 v96Var2 = (v96) mapD.get("error");
            String strE2 = v96Var2 != null ? v96Var2.e() : null;
            v96 v96Var3 = (v96) mapD.get("message");
            mo2Var = new mo2(strE, strE2, v96Var3 != null ? v96Var3.e() : null);
        }
        if (mo2Var != null) {
            return mo2Var;
        }
        throw new TransportError("invalid_response", "채팅 쓰기 응답 형태 불일치", null, 4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kq1 kq1Var, kotlin.coroutines.Continuation<Object> mc3Var) {
        y02 y02Var;
        if (mc3Var instanceof y02) {
            y02Var = (y02) mc3Var;
            int i = y02Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                y02Var.d = i - Integer.MIN_VALUE;
            } else {
                y02Var = new y02(this, mc3Var);
            }
        } else {
            y02Var = new y02(this, mc3Var);
        }
        Object objF = y02Var.b;
        int i2 = y02Var.d;
        if (i2 == 0) {
            ac5.d(objF);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = kq1Var.b;
            String str2 = kq1Var.g;
            String str3 = kq1Var.f;
            linkedHashMap.put("action", new u96(str));
            linkedHashMap.put("in_call", new p96(this.c.a.get()));
            String str4 = kq1Var.c;
            if (str4 != null) {
                mg1.t(str4, linkedHashMap, "option_id");
            }
            List list = kq1Var.d;
            if (list != null) {
                ArrayList arrayList = new ArrayList(at2.e(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new u96((String) it.next()));
                }
                linkedHashMap.put("option_ids", new o96(arrayList));
            }
            String str5 = kq1Var.e;
            if (str5 != null) {
                mg1.t(str5, linkedHashMap, "value");
            }
            if (str3 != null && str2 != null) {
                linkedHashMap.put("item", new t96(bb7.j(new vb8("dataset", new u96(str3)), new vb8("name", new u96(str2)))));
            }
            String strM = by8.m("api/chat/requests/", kq1Var.a, "/answer");
            y02Var.a = this;
            y02Var.d = 1;
            objF = f("POST", strM, new t96(linkedHashMap).a(), y02Var);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = y02Var.a;
            ac5.d(objF);
        }
        this.getClass();
        return b((byte[]) objF);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, kotlin.coroutines.Continuation<Object> mc3Var) throws TransportError {
        z02 z02Var;
        if (mc3Var instanceof z02) {
            z02Var = (z02) mc3Var;
            int i = z02Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                z02Var.c = i - Integer.MIN_VALUE;
            } else {
                z02Var = new z02(this, mc3Var);
            }
        } else {
            z02Var = new z02(this, mc3Var);
        }
        Object obj = z02Var.a;
        int i2 = z02Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            z02Var.c = 1;
            Serializable serializableF = f("POST", "api/rooms/" + str + "/leave", null, z02Var);
            Serializable serializable = af3.a;
            if (serializableF == serializable) {
                return serializable;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, kotlin.coroutines.Continuation<Object> mc3Var) throws TransportError {
        a12 a12Var;
        Map mapD;
        String strE;
        if (mc3Var instanceof a12) {
            a12Var = (a12) mc3Var;
            int i = a12Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                a12Var.c = i - Integer.MIN_VALUE;
            } else {
                a12Var = new a12(this, mc3Var);
            }
        } else {
            a12Var = new a12(this, mc3Var);
        }
        Object objF = a12Var.a;
        int i2 = a12Var.c;
        if (i2 == 0) {
            ac5.d(objF);
            a12Var.c = 1;
            objF = f("GET", "api/chat/requests/" + str + "/live-view", null, a12Var);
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
        v96.Companion.getClass();
        v96 v96VarC = q96.c((byte[]) objF);
        if (v96VarC == null || (mapD = v96VarC.d()) == null) {
            throw new TransportError("invalid_response", "채팅 쓰기 응답 형태 불일치", null, 4);
        }
        v96 v96Var = (v96) mapD.get("status");
        if (v96Var == null || (strE = v96Var.e()) == null) {
            throw new TransportError("invalid_response", "채팅 쓰기 응답 형태 불일치", null, 4);
        }
        v96 v96Var2 = (v96) mapD.get("error");
        String strE2 = v96Var2 != null ? v96Var2.e() : null;
        v96 v96Var3 = (v96) mapD.get("url");
        return new uz0(strE, strE2, v96Var3 != null ? v96Var3.e() : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(String str, String str2, int i, int i2, String str3, kotlin.coroutines.Continuation<Object> mc3Var) throws TransportError {
        b12 b12Var;
        if (mc3Var instanceof b12) {
            b12Var = (b12) mc3Var;
            int i3 = b12Var.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                b12Var.d = i3 - Integer.MIN_VALUE;
            } else {
                b12Var = new b12(this, mc3Var);
            }
        } else {
            b12Var = new b12(this, mc3Var);
        }
        Object objF = b12Var.b;
        int i4 = b12Var.d;
        try {
            if (i4 == 0) {
                ac5.d(objF);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String lowerCase = ig0.e().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                linkedHashMap.put("client_msg_id", new u96(lowerCase));
                linkedHashMap.put("target_id", new u96(str2));
                linkedHashMap.put("target_seq", new s96(i));
                linkedHashMap.put("part_index", new s96(i2));
                linkedHashMap.put("emoji", new u96(str3));
                if (x16.d(str, this.d.b.h())) {
                    linkedHashMap.put("in_call", new p96(this.c.a.get()));
                }
                b12Var.a = this;
                b12Var.d = 1;
                objF = f("POST", "api/rooms/" + str + "/reactions", new t96(linkedHashMap).a(), b12Var);
                Object obj = af3.a;
                if (objF == obj) {
                    return obj;
                }
            } else {
                if (i4 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = b12Var.a;
                ac5.d(objF);
            }
            this.getClass();
            return b((byte[]) objF);
        } catch (TransportError e2) {
            if (ple.b(e2)) {
                return new mo2("error", ple.f(e2), null);
            }
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0098, code lost:
    
        if (r11 == r6) goto L36;
     */
    /* JADX WARN: Type inference failed for: r8v5, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable f(java.lang.String r8, java.lang.String r9, byte[] r10, defpackage.mc3 r11) throws com.pickle.client.protocol.support.TransportError {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g12.f(java.lang.String, java.lang.String, byte[], mc3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, gm2 gm2Var, kotlin.coroutines.Continuation<Object> mc3Var) throws TransportError {
        c12 c12Var;
        Map mapD;
        Double dC;
        if (mc3Var instanceof c12) {
            c12Var = (c12) mc3Var;
            int i = c12Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12Var.c = i - Integer.MIN_VALUE;
            } else {
                c12Var = new c12(this, mc3Var);
            }
        } else {
            c12Var = new c12(this, mc3Var);
        }
        Object objF = c12Var.a;
        int i2 = c12Var.c;
        String strE = null;
        try {
            if (i2 == 0) {
                ac5.d(objF);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = gm2Var.b;
                ArrayList arrayList = gm2Var.c;
                eca ecaVar = gm2Var.d;
                linkedHashMap.put("text", new u96(str2));
                linkedHashMap.put("client_msg_id", new u96(gm2Var.a));
                int i3 = 0;
                if (x16.d(str, this.d.b.h())) {
                    linkedHashMap.put("in_call", new p96((ecaVar != null ? ecaVar.d : null) == null && this.c.a.get()));
                }
                if (!arrayList.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList(at2.e(arrayList, 10));
                    int size = arrayList.size();
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        arrayList2.add(new u96((String) obj));
                    }
                    linkedHashMap.put("attachments", new o96(arrayList2));
                }
                tl2 tl2Var = gm2Var.e;
                if (tl2Var != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("kind", new u96(tl2Var.a));
                    linkedHashMap2.put("id", new u96(tl2Var.b));
                    String str3 = tl2Var.c;
                    if (str3 != null) {
                        mg1.t(str3, linkedHashMap2, "option_id");
                    }
                    Integer num = tl2Var.d;
                    if (num != null) {
                        linkedHashMap2.put("button_index", new s96(num.intValue()));
                    }
                    Integer num2 = tl2Var.e;
                    if (num2 != null) {
                        linkedHashMap2.put("item_index", new s96(num2.intValue()));
                    }
                    List list = tl2Var.f;
                    if (list != null) {
                        ArrayList arrayList3 = new ArrayList(at2.e(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(new s96(((Number) it.next()).intValue()));
                        }
                        linkedHashMap2.put("item_path", new o96(arrayList3));
                    }
                    String str4 = tl2Var.g;
                    if (str4 != null) {
                        mg1.t(str4, linkedHashMap2, "label");
                    }
                    String str5 = tl2Var.h;
                    if (str5 != null) {
                        mg1.t(str5, linkedHashMap2, "origin");
                    }
                    linkedHashMap.put("context", new t96(linkedHashMap2));
                }
                if (ecaVar != null) {
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap3.put("target_id", new u96(ecaVar.a));
                    linkedHashMap3.put("target_seq", new s96(ecaVar.b));
                    linkedHashMap3.put("part_index", new s96(ecaVar.c));
                    Integer num3 = ecaVar.d;
                    if (num3 != null) {
                        linkedHashMap3.put("resume_seq", new s96(num3.intValue()));
                    }
                    linkedHashMap.put("reply_to", new t96(linkedHashMap3));
                }
                c12Var.c = 1;
                objF = f("POST", "api/rooms/" + str + "/messages", new t96(linkedHashMap).a(), c12Var);
                Object obj2 = af3.a;
                if (objF == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(objF);
            }
            byte[] bArr = (byte[]) objF;
            v96.Companion.getClass();
            v96 v96VarC = q96.c(bArr);
            if (v96VarC == null || (mapD = v96VarC.d()) == null) {
                throw new TransportError("invalid_response", "채팅 쓰기 응답 형태 불일치", null, 4);
            }
            v96 v96Var = (v96) mapD.get("status");
            if (x16.d(v96Var != null ? v96Var.e() : null, "ok")) {
                v96 v96Var2 = (v96) mapD.get("responder");
                String strE2 = v96Var2 != null ? v96Var2.e() : null;
                v96 v96Var3 = (v96) mapD.get("seq");
                Integer num4 = (v96Var3 == null || (dC = v96Var3.c()) == null) ? null : new Integer((int) dC.doubleValue());
                if (strE2 != null) {
                    strE = strE2.equals("voice") ? "voice" : "chat";
                }
                return new ul2(num4, strE);
            }
            v96 v96Var4 = (v96) mapD.get("error");
            String strE3 = v96Var4 != null ? v96Var4.e() : null;
            v96 v96Var5 = (v96) mapD.get("reason");
            strE = v96Var5 != null ? v96Var5.e() : null;
            if (x16.d(strE3, "character_unavailable") && strE != null && strE.length() != 0) {
                strE3 = strE;
            } else if (strE3 == null) {
                strE3 = "";
            }
            return new vl2(strE3);
        } catch (TransportError e2) {
            if (ple.b(e2)) {
                return new vl2(ple.f(e2));
            }
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(kotlin.coroutines.Continuation<Object> mc3Var, String str, boolean z) throws TransportError {
        e12 e12Var;
        if (mc3Var instanceof e12) {
            e12Var = (e12) mc3Var;
            int i = e12Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                e12Var.c = i - Integer.MIN_VALUE;
            } else {
                e12Var = new e12(this, mc3Var);
            }
        } else {
            e12Var = new e12(this, mc3Var);
        }
        Object obj = e12Var.a;
        int i2 = e12Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            String str2 = "api/rooms/" + str + "/notifications";
            Map mapSingletonMap = Collections.singletonMap("muted", new p96(z));
            mapSingletonMap.getClass();
            byte[] bArrA = new t96(mapSingletonMap).a();
            e12Var.c = 1;
            Serializable serializableF = f("PUT", str2, bArrA, e12Var);
            Serializable serializable = af3.a;
            if (serializableF == serializable) {
                return serializable;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(kotlin.coroutines.Continuation<Object> mc3Var, String str, boolean z) throws TransportError {
        f12 f12Var;
        if (mc3Var instanceof f12) {
            f12Var = (f12) mc3Var;
            int i = f12Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                f12Var.c = i - Integer.MIN_VALUE;
            } else {
                f12Var = new f12(this, mc3Var);
            }
        } else {
            f12Var = new f12(this, mc3Var);
        }
        Object obj = f12Var.a;
        int i2 = f12Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            String str2 = "api/rooms/" + str + "/pin";
            Map mapSingletonMap = Collections.singletonMap("pinned", new p96(z));
            mapSingletonMap.getClass();
            byte[] bArrA = new t96(mapSingletonMap).a();
            f12Var.c = 1;
            Serializable serializableF = f("PUT", str2, bArrA, f12Var);
            Serializable serializable = af3.a;
            if (serializableF == serializable) {
                return serializable;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kotlin.Unit.INSTANCE;
    }
}
