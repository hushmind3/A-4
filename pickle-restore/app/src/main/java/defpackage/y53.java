package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y53 implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;

    public /* synthetic */ y53(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:195:0x039d  */
    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        List list;
        zz1 zz1VarG;
        b bVarG;
        zz1 zz1VarG2;
        b bVarG2;
        String str;
        qd2 qd2Var;
        String str2;
        qd2 qd2Var2;
        String str3;
        String str4;
        String str5;
        qd2 qd2Var3;
        qd2 qd2Var4;
        String str6;
        qd2 qd2Var5;
        String str7;
        qd2 qd2Var6;
        String str8;
        qd2 qd2Var7;
        String str9;
        qd2 qd2Var8;
        qd2 qd2Var9;
        qd2 qd2Var10;
        List list2;
        int i = this.a;
        List<cv8> list3 = vj4.a;
        i = 0;
        int i2 = 0;
        String strC = "";
        switch (i) {
            case 0:
                c53 c53Var = (c53) obj;
                c53Var.getClass();
                j72 j72VarF = c73.f(c53Var, (dl2) obj2);
                if (j72VarF != null && !j72VarF.b.equals("character")) {
                    strC = j72VarF.g;
                }
                return f86.c(strC);
            case 1:
                c53 c53Var2 = (c53) obj;
                c53Var2.getClass();
                dl2 dl2VarI = c73.i(c53Var2, (dl2) obj2);
                return f86.b(Integer.valueOf(dl2VarI != null ? dl2VarI.b.g().j : 0));
            case 2:
                c53 c53Var3 = (c53) obj;
                c53Var3.getClass();
                j72 j72VarF2 = c73.f(c53Var3, (dl2) obj2);
                return f86.c(j72VarF2 != null ? j72VarF2.l : "");
            case 3:
                c53 c53Var4 = (c53) obj;
                c53Var4.getClass();
                j72 j72VarF3 = c73.f(c53Var4, (dl2) obj2);
                return f86.c(j72VarF3 != null ? j72VarF3.m : "");
            case 4:
                c53 c53Var5 = (c53) obj;
                c53Var5.getClass();
                dl2 dl2VarI2 = c73.i(c53Var5, (dl2) obj2);
                if (dl2VarI2 != null && (list = dl2VarI2.c.e().c) != null) {
                    list3 = list;
                }
                ArrayList arrayList = new ArrayList(at2.e(list3, 10));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    Map mapSingletonMap = Collections.singletonMap("path", f86.c(((os1) it.next()).a.a));
                    mapSingletonMap.getClass();
                    arrayList.add(new c(mapSingletonMap));
                }
                return new a(arrayList);
            case 5:
                c53 c53Var6 = (c53) obj;
                c53Var6.getClass();
                dl2 dl2VarI3 = c73.i(c53Var6, (dl2) obj2);
                return f86.a(Boolean.valueOf(dl2VarI3 != null ? dl2VarI3.c.e().b : false));
            case 6:
                c53 c53Var7 = (c53) obj;
                c53Var7.getClass();
                dl2 dl2VarI4 = c73.i(c53Var7, (dl2) obj2);
                return (dl2VarI4 == null || (zz1VarG = g02.g(dl2VarI4.c)) == null || (bVarG = zz1VarG.a.g()) == null) ? new a(list3) : bVarG;
            case 7:
                c53 c53Var8 = (c53) obj;
                c53Var8.getClass();
                dl2 dl2VarI5 = c73.i(c53Var8, (dl2) obj2);
                return (dl2VarI5 == null || (zz1VarG2 = g02.g(dl2VarI5.c)) == null || (bVarG2 = zz1VarG2.b.g()) == null) ? new a(list3) : bVarG2;
            case 8:
                c53 c53Var9 = (c53) obj;
                c53Var9.getClass();
                j72 j72VarF4 = c73.f(c53Var9, (dl2) obj2);
                String strC2 = (String) c53Var9.a.N0.e;
                if (j72VarF4 != null) {
                    String str10 = j72VarF4.b;
                    if (!str10.equals("character")) {
                        if (j72VarF4.b()) {
                            qd2 qd2Var11 = j72VarF4.d;
                            if (str10.equals("character_pair")) {
                                Set set = co2.j;
                                strC2 = poe.g(qd2Var11);
                            } else if (!str10.equals("character_direct") || j72VarF4.i || qd2Var11 == null || (str = qd2Var11.f) == null) {
                                Set set2 = co2.j;
                                strC2 = poe.c(qd2Var11);
                            } else {
                                if (str.length() <= 0) {
                                    str = null;
                                }
                                if (str != null) {
                                    strC2 = str;
                                } else {
                                    Set set3 = co2.j;
                                    strC2 = poe.c(qd2Var11);
                                }
                            }
                        } else {
                            strC2 = j72VarF4.c;
                        }
                    }
                }
                return f86.c(strC2);
            case 9:
                c53 c53Var10 = (c53) obj;
                c53Var10.getClass();
                j72 j72VarF5 = c73.f(c53Var10, (dl2) obj2);
                if (j72VarF5 != null && j72VarF5.b() && (qd2Var = j72VarF5.d) != null && (str2 = qd2Var.a) != null) {
                    strC = str2;
                }
                return f86.c(strC);
            case 10:
                c53 c53Var11 = (c53) obj;
                c53Var11.getClass();
                j72 j72VarF6 = c73.f(c53Var11, (dl2) obj2);
                if (j72VarF6 != null && j72VarF6.b()) {
                    Set set4 = co2.j;
                    strC = poe.c(j72VarF6.d);
                }
                return f86.c(strC);
            case 11:
                c53 c53Var12 = (c53) obj;
                c53Var12.getClass();
                j72 j72VarF7 = c73.f(c53Var12, (dl2) obj2);
                if (j72VarF7 != null && j72VarF7.b() && (qd2Var2 = j72VarF7.d) != null && (str3 = qd2Var2.d) != null) {
                    strC = str3;
                }
                return f86.c(strC);
            case 12:
                ((c53) obj).getClass();
                return f86.c("");
            case 13:
                c53 c53Var13 = (c53) obj;
                c53Var13.getClass();
                j72 j72VarF8 = c73.f(c53Var13, (dl2) obj2);
                return f86.a(Boolean.valueOf(j72VarF8 != null ? j72VarF8.i : false));
            case 14:
                c53 c53Var14 = (c53) obj;
                c53Var14.getClass();
                dl2 dl2VarI6 = c73.i(c53Var14, (dl2) obj2);
                if (dl2VarI6 != null && (str4 = dl2VarI6.b.g().b) != null) {
                    strC = str4;
                }
                return f86.c(strC);
            case 15:
                c53 c53Var15 = (c53) obj;
                c53Var15.getClass();
                j72 j72VarF9 = c73.f(c53Var15, (dl2) obj2);
                return f86.a(Boolean.valueOf(j72VarF9 != null ? j72VarF9.j : false));
            case 16:
                c53 c53Var16 = (c53) obj;
                c53Var16.getClass();
                return f86.c(c73.I(c53Var16, c73.f(c53Var16, (dl2) obj2)));
            case 17:
                o10 o10Var = (o10) obj;
                String str11 = (String) obj2;
                o10Var.getClass();
                str11.getClass();
                jva jvaVar = o10Var.B0;
                jvaVar.getClass();
                kva kvaVar = (kva) jvaVar.s.get(str11);
                return f86.a(Boolean.valueOf((kvaVar == null || kvaVar.b == null || kvaVar.i) ? false : true));
            case 18:
                o10 o10Var2 = (o10) obj;
                String str12 = (String) obj2;
                o10Var2.getClass();
                str12.getClass();
                kva kvaVar2 = (kva) o10Var2.B0.s.get(str12);
                if (kvaVar2 != null && (str5 = kvaVar2.a) != null) {
                    strC = str5;
                }
                return f86.c(strC);
            case 19:
                o10 o10Var3 = (o10) obj;
                String str13 = (String) obj2;
                o10Var3.getClass();
                str13.getClass();
                kva kvaVar3 = (kva) o10Var3.B0.s.get(str13);
                if (kvaVar3 != null && (qd2Var3 = kvaVar3.b) != null) {
                    Set set5 = co2.j;
                    strC = poe.c(qd2Var3);
                }
                return f86.c(strC);
            case 20:
                o10 o10Var4 = (o10) obj;
                String str14 = (String) obj2;
                o10Var4.getClass();
                str14.getClass();
                kva kvaVar4 = (kva) o10Var4.B0.s.get(str14);
                if (kvaVar4 != null && (qd2Var4 = kvaVar4.b) != null && (str6 = qd2Var4.b) != null) {
                    strC = str6;
                }
                return f86.c(strC);
            case 21:
                o10 o10Var5 = (o10) obj;
                String str15 = (String) obj2;
                o10Var5.getClass();
                str15.getClass();
                kva kvaVar5 = (kva) o10Var5.B0.s.get(str15);
                if (kvaVar5 != null && (qd2Var5 = kvaVar5.b) != null && (str7 = qd2Var5.d) != null) {
                    strC = str7;
                }
                return f86.c(strC);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                o10 o10Var6 = (o10) obj;
                String str16 = (String) obj2;
                o10Var6.getClass();
                str16.getClass();
                kva kvaVar6 = (kva) o10Var6.B0.s.get(str16);
                if (kvaVar6 != null && (qd2Var6 = kvaVar6.b) != null && (str8 = qd2Var6.e) != null) {
                    strC = str8;
                }
                return f86.c(strC);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                o10 o10Var7 = (o10) obj;
                String str17 = (String) obj2;
                o10Var7.getClass();
                str17.getClass();
                kva kvaVar7 = (kva) o10Var7.B0.s.get(str17);
                if (kvaVar7 != null && (qd2Var7 = kvaVar7.b) != null && (str9 = qd2Var7.f) != null) {
                    strC = str9;
                }
                return f86.c(strC);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                o10 o10Var8 = (o10) obj;
                String str18 = (String) obj2;
                o10Var8.getClass();
                str18.getClass();
                kva kvaVar8 = (kva) o10Var8.B0.s.get(str18);
                if (kvaVar8 != null && (qd2Var8 = kvaVar8.b) != null) {
                    i2 = qd2Var8.g;
                }
                return f86.b(Integer.valueOf(i2));
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                o10 o10Var9 = (o10) obj;
                String str19 = (String) obj2;
                o10Var9.getClass();
                str19.getClass();
                jva jvaVar2 = o10Var9.B0;
                jvaVar2.getClass();
                kva kvaVar9 = (kva) jvaVar2.s.get(str19);
                String str20 = "none";
                if (kvaVar9 != null) {
                    String str21 = (String) jvaVar2.n.get(str19);
                    if (str21 != null) {
                        str20 = str21;
                    } else {
                        String str22 = (String) jvaVar2.m.get(str19);
                        if (str22 == null) {
                            str22 = "none";
                        }
                        str20 = str22.equals("none") ? kvaVar9.c : str22;
                    }
                }
                return f86.c(str20);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                o10 o10Var10 = (o10) obj;
                String str23 = (String) obj2;
                o10Var10.getClass();
                str23.getClass();
                kva kvaVar10 = (kva) o10Var10.B0.s.get(str23);
                return f86.a(Boolean.valueOf(kvaVar10 != null ? kvaVar10.h : false));
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                o10 o10Var11 = (o10) obj;
                String str24 = (String) obj2;
                o10Var11.getClass();
                str24.getClass();
                jva jvaVar3 = o10Var11.B0;
                return f86.a(Boolean.valueOf(jvaVar3.s.get(str24) != null && jvaVar3.C.contains(str24)));
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                o10 o10Var12 = (o10) obj;
                String str25 = (String) obj2;
                o10Var12.getClass();
                str25.getClass();
                kva kvaVar11 = (kva) o10Var12.B0.s.get(str25);
                if (kvaVar11 != null && (qd2Var9 = kvaVar11.b) != null) {
                    strC = qd2Var9.i;
                }
                return f86.c(strC);
            default:
                o10 o10Var13 = (o10) obj;
                String str26 = (String) obj2;
                o10Var13.getClass();
                str26.getClass();
                kva kvaVar12 = (kva) o10Var13.B0.s.get(str26);
                if (kvaVar12 != null && (qd2Var10 = kvaVar12.b) != null && (list2 = qd2Var10.j) != null) {
                    list3 = list2;
                }
                ArrayList arrayList2 = new ArrayList(at2.e(list3, 10));
                for (cv8 cv8Var : list3) {
                    String str27 = cv8Var.a;
                    String str28 = cv8Var.b;
                    String str29 = cv8Var.c;
                    String str30 = cv8Var.d;
                    str27.getClass();
                    str28.getClass();
                    str29.getClass();
                    str30.getClass();
                    arrayList2.add(new t96(bb7.j(new vb8("kind", new u96(str27)), new vb8("label", new u96(str28)), new vb8("value", new u96(str29)), new vb8("url", new u96(str30)))).g());
                }
                return new a(arrayList2);
        }
    }
}
