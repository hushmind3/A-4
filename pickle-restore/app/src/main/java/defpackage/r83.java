package defpackage;

import android.os.Build;
import com.google.crypto.tink.shaded.protobuf.n;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r83 {
    public static final y87 a;

    static {
        y87 y87Var = new y87();
        y87Var.put("social.profile_loaded", new y53(26));
        y87Var.put("social.profile_found", new y53(17));
        y87Var.put("social.profile_user_id", new y53(18));
        y87Var.put("social.profile_display_name", new y53(19));
        y87Var.put("social.profile_handle", new y53(20));
        y87Var.put("social.profile_avatar_path", new y53(21));
        y87Var.put("social.profile_character_avatar_path", new y53(22));
        y87Var.put("social.profile_character_name", new y53(23));
        y87Var.put("social.profile_character_level", new y53(24));
        y87Var.put("social.profile_relationship", new y53(25));
        y87Var.put("social.profile_busy", new y53(27));
        y87Var.put("social.profile_bio", new y53(28));
        y87Var.put("social.profile_links", new y53(29));
        y87Var.put("social.profile_character_chat", new l83(0));
        y87Var.put("social.profile_chat_state", new l83(1));
        y87Var.put("social.profile_chat_room_id", new l83(2));
        y87Var.put("social.profile_chat_role", new l83(3));
        y87Var.put("social.profile_observer_room_count", new l83(4));
        a = y87Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(c53 c53Var, lv8 lv8Var, mc3 mc3Var) {
        m83 m83Var;
        if (mc3Var instanceof m83) {
            m83Var = (m83) mc3Var;
            int i = m83Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                m83Var.b = i - Integer.MIN_VALUE;
            } else {
                m83Var = new m83(mc3Var);
            }
        } else {
            m83Var = new m83(mc3Var);
        }
        Object objA = m83Var.a;
        int i2 = m83Var.b;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (i2 == 0) {
            ac5.d(objA);
            pv8 pv8Var = c53Var.a.E0;
            b63 b63Var = new b63(c53Var, lc3Var, 2);
            uq1 uq1Var = new uq1(c53Var, lc3Var, 28);
            m83Var.b = 1;
            objA = pv8Var.a(lv8Var, b63Var, uq1Var, m83Var);
            af3 af3Var = af3.a;
            if (objA == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objA);
        }
        gv8 gv8Var = (gv8) objA;
        if (x16.d(gv8Var, fv8.a)) {
            return zx5.e;
        }
        if (gv8Var instanceof ev8) {
            e2f e2fVar = zx5.d;
            return e2f.n(((ev8) gv8Var).a);
        }
        d21.g();
        return null;
    }

    public static final vb8 b(String str) {
        Object ce9Var;
        Object ce9Var2;
        str.getClass();
        Instant instant = null;
        if (str.length() != 0) {
            try {
                ce9Var = OffsetDateTime.parse(str).toInstant();
            } catch (Throwable th) {
                ce9Var = new ce9(th);
            }
            boolean z = ce9Var instanceof ce9;
            Object obj = ce9Var;
            if (z) {
                obj = null;
            }
            Instant instant2 = (Instant) obj;
            if (instant2 == null) {
                try {
                    ce9Var2 = Instant.parse(str);
                } catch (Throwable th2) {
                    ce9Var2 = new ce9(th2);
                }
                instant = (Instant) (ce9Var2 instanceof ce9 ? null : ce9Var2);
            } else {
                instant = instant2;
            }
        }
        if (instant == null) {
            return new vb8(JsonNull.INSTANCE, f86.c(""));
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Instant instantNow = Instant.now();
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(instant.atZone(zoneIdSystemDefault).getYear() == instantNow.atZone(zoneIdSystemDefault).getYear() ? "MMM d" : "MMM d, yyyy", Locale.US);
        ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
        return new vb8(f86.b(Integer.valueOf((int) ChronoUnit.DAYS.between(instant.atZone(zoneIdSystemDefault2).toLocalDate(), instantNow.atZone(zoneIdSystemDefault2).toLocalDate()))), f86.c(dateTimeFormatterOfPattern.format(instant.atZone(zoneIdSystemDefault))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(c53 c53Var, mc3 mc3Var) {
        n83 n83Var;
        if (mc3Var instanceof n83) {
            n83Var = (n83) mc3Var;
            int i = n83Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                n83Var.c = i - Integer.MIN_VALUE;
            } else {
                n83Var = new n83(mc3Var);
            }
        } else {
            n83Var = new n83(mc3Var);
        }
        Object objW = n83Var.b;
        int i2 = n83Var.c;
        af3 af3Var = af3.a;
        if (i2 == 0) {
            ac5.d(objW);
            tu9 tu9Var = c53Var.s.b;
            int i3 = c53Var.v.b;
            n83Var.a = c53Var;
            n83Var.c = 1;
            if (tu9Var.f(i3)) {
                objW = Boolean.TRUE;
            } else {
                kotlinx.coroutines.CompletableDeferred<Object> yy2VarB = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null);
                tu9Var.m.add(new ou9(i3, yy2VarB));
                objW = yy2VarB.await(n83Var);
            }
            if (objW != af3Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ac5.d(objW);
                return objW;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        c53Var = n83Var.a;
        ac5.d(objW);
        if (!((Boolean) objW).booleanValue()) {
            return "cancelled";
        }
        n83Var.a = null;
        n83Var.c = 2;
        Object objD = d(c53Var, n83Var);
        return objD == af3Var ? af3Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(c53 c53Var, mc3 mc3Var) {
        o83 o83Var;
        Set setS;
        tu9 tu9Var;
        Integer num;
        if (mc3Var instanceof o83) {
            o83Var = (o83) mc3Var;
            int i = o83Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                o83Var.d = i - Integer.MIN_VALUE;
            } else {
                o83Var = new o83(mc3Var);
            }
        } else {
            o83Var = new o83(mc3Var);
        }
        Object obj = o83Var.c;
        int i2 = o83Var.d;
        int i3 = 1;
        if (i2 == 0) {
            ac5.d(obj);
            tu9 tu9Var2 = c53Var.s.b;
            vb8 vb8VarD = tu9Var2.d("activity");
            b bVar = (b) (vb8VarD != null ? vb8VarD.a : null);
            if (bVar != null) {
                ys6 ys6Var = jva.a0;
                v96.Companion.getClass();
                v96 v96VarA = q96.a(bVar);
                ys6Var.getClass();
                setS = ys6.s(v96VarA);
            } else {
                setS = zj4.a;
            }
            Integer num2 = setS.isEmpty() ? null : new Integer(tu9Var2.b("activity", new cz(i3, setS)));
            jva jvaVar = c53Var.a.B0;
            o83Var.a = tu9Var2;
            o83Var.b = num2;
            o83Var.d = 1;
            Object objV = jvaVar.v(o83Var);
            af3 af3Var = af3.a;
            if (objV == af3Var) {
                return af3Var;
            }
            tu9Var = tu9Var2;
            obj = objV;
            num = num2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            num = o83Var.b;
            tu9Var = o83Var.a;
            ac5.d(obj);
        }
        String str = (String) obj;
        if (num != null) {
            int iIntValue = num.intValue();
            if (str == null) {
                tu9Var.c(iIntValue);
                return str;
            }
            ArrayList arrayList = tu9Var.h;
            int size = arrayList.size();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i4 = -1;
                    break;
                }
                Object obj2 = arrayList.get(i5);
                i5++;
                if (((yu9) obj2).b == iIntValue) {
                    break;
                }
                i4++;
            }
            if (i4 >= 0) {
                String str2 = ((yu9) arrayList.get(i4)).a;
                arrayList.remove(i4);
                tu9Var.g(at2.j(str2));
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(c53 c53Var, String str, String str2, mc3 mc3Var) {
        p83 p83Var;
        if (mc3Var instanceof p83) {
            p83Var = (p83) mc3Var;
            int i = p83Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                p83Var.d = i - Integer.MIN_VALUE;
            } else {
                p83Var = new p83(mc3Var);
            }
        } else {
            p83Var = new p83(mc3Var);
        }
        Object objL = p83Var.c;
        int i2 = p83Var.d;
        if (i2 == 0) {
            ac5.d(objL);
            jva jvaVar = c53Var.a.B0;
            p83Var.a = str2;
            p83Var.b = c53Var;
            p83Var.d = 1;
            objL = jvaVar.L(str, p83Var);
            Object obj = af3.a;
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c53Var = p83Var.b;
            str2 = p83Var.a;
            ac5.d(objL);
        }
        o10 o10Var = c53Var.a;
        wz9 wz9Var = o10Var.o0;
        jva jvaVar2 = o10Var.B0;
        int iOrdinal = ((ova) objL).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return "not_found";
            }
            if (iOrdinal == 2) {
                return "transport";
            }
            d21.g();
            return null;
        }
        pva pvaVarP = jvaVar2.p();
        qd2 qd2Var = pvaVarP != null ? pvaVarP.b : null;
        if (pvaVarP != null) {
            String str3 = pvaVarP.c;
            if (qd2Var != null) {
                String str4 = qd2Var.a;
                sv2 sv2Var = (sv2) o10Var.l0.j.getValue();
                if (nxc.b(sv2Var)) {
                    if (x16.d(str3, "friend")) {
                        jvaVar2.T(null);
                        c73.x(c53Var, str4);
                        return null;
                    }
                    ry9 ry9Var = (ry9) zs2.R(wz9Var.D());
                    if (!x16.d(ry9Var != null ? ry9Var.a() : null, "addFriend")) {
                        ry9.a.getClass();
                        ry9 ry9VarB = ex9.b("addFriend", wj4.a, sv2Var);
                        if (ry9VarB != null) {
                            wz9.K(wz9Var, ry9VarB, null, null, 14);
                            return null;
                        }
                    }
                } else {
                    if (x16.d(str3, "friend") || x16.d(str3, "blocked") || pvaVarP.e != null) {
                        jvaVar2.T(null);
                        c73.x(c53Var, str4);
                        return null;
                    }
                    if (x16.d(str3, "self")) {
                        jvaVar2.T(null);
                        return null;
                    }
                    Map mapJ = bb7.j(new vb8("user_id", f86.c(str4)), new vb8("name", f86.c(qd2Var.c)), new vb8("source", f86.c(str2)));
                    ry9.a.getClass();
                    ry9 ry9VarB2 = ex9.b("contactRegister", mapJ, sv2Var);
                    if (ry9VarB2 != null) {
                        wz9.K(wz9Var, ry9VarB2, null, null, 14);
                    }
                }
                return null;
            }
        }
        jvaVar2.T(null);
        return "not_found";
    }

    public static final void f(c53 c53Var, String str) {
        c53Var.getClass();
        o10 o10Var = c53Var.a;
        wz9 wz9Var = o10Var.o0;
        sv2 sv2Var = (sv2) o10Var.l0.j.getValue();
        if (!nxc.b(sv2Var)) {
            wz9Var.W("contacts");
            return;
        }
        if (!str.equals("requests")) {
            wz9Var.W("friends");
            return;
        }
        ry9.a.getClass();
        ry9 ry9VarB = ex9.b("friendRequests", wj4.a, sv2Var);
        if (ry9VarB != null) {
            wz9.K(wz9Var, ry9VarB, null, null, 14);
        }
    }

    public static final LinkedHashMap g(c53 c53Var, kotlin.jvm.functions.Function0<Object> b75Var) {
        c53Var.getClass();
        y87 y87Var = a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(y87Var.Y));
        for (Map.Entry entry : y87Var.entrySet()) {
            linkedHashMap.put(entry.getKey(), new g16(new s23(3, (kotlin.jvm.functions.Function2<Object, Object, Object>) entry.getValue(), c53Var, b75Var), (Function1) null, 6));
        }
        return linkedHashMap;
    }

    public static final LinkedHashMap h(um2 um2Var, jva jvaVar) {
        um2Var.getClass();
        jvaVar.getClass();
        ys6 ys6Var = jva.a0;
        qd2 qd2Var = um2Var.a;
        ys6Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ys6.p(qd2Var));
        linkedHashMap.put("busy", new p96(jvaVar.C.contains(qd2Var.a)));
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(c53 c53Var, String str, String str2, mc3 mc3Var) {
        q83 q83Var;
        x80 x80Var;
        String str3;
        if (mc3Var instanceof q83) {
            q83Var = (q83) mc3Var;
            int i = q83Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                q83Var.c = i - Integer.MIN_VALUE;
            } else {
                q83Var = new q83(mc3Var);
            }
        } else {
            q83Var = new q83(mc3Var);
        }
        Object obj = q83Var.b;
        int i2 = q83Var.c;
        if (i2 == 0) {
            ac5.d(obj);
            x80 x80Var2 = c53Var.a.A0;
            Iterable<ga0> iterable = (Iterable) x80Var2.d.getValue();
            ArrayList arrayList = new ArrayList();
            for (ga0 ga0Var : iterable) {
                if (ga0Var.f != null) {
                    String lowerCase = ga0Var.e.name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    if (lowerCase.equals("uploaded")) {
                        str3 = ga0Var.f;
                    } else {
                        str3 = null;
                    }
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    arrayList.add(str3);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            mg1.t(str, linkedHashMap, "description");
            if (str2 != null) {
                mg1.t(str2, linkedHashMap, "category");
            }
            ArrayList arrayList2 = new ArrayList(at2.e(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                arrayList2.add(new u96((String) obj2));
            }
            linkedHashMap.put("attachments", new o96(arrayList2));
            linkedHashMap.put("app_version", new u96("1.1.19"));
            linkedHashMap.put("app_build", new u96("462543"));
            String str4 = Build.VERSION.RELEASE;
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put("os_version", new u96(str4));
            String str5 = Build.MODEL;
            linkedHashMap.put("device_model", new u96(str5 != null ? str5 : ""));
            q7 q7Var = c53Var.a.N;
            q83Var.a = x80Var2;
            q83Var.c = 1;
            Object objC = q7Var.c(q83Var, "POST", "api/issue-reports", linkedHashMap);
            af3 af3Var = af3.a;
            if (objC == af3Var) {
                return af3Var;
            }
            obj = objC;
            x80Var = x80Var2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x80Var = q83Var.a;
            ac5.d(obj);
        }
        zx5 zx5VarS = k83.S((kcb) obj);
        if (zx5VarS.a) {
            x80Var.d();
        }
        return zx5VarS;
    }
}
