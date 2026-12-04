package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.e;
import androidx.datastore.preferences.protobuf.f;
import com.google.android.libraries.places.internal.zzbtc;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.Provider;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class iue implements ox0, kz3, g03, me3, r0c, sd9, androidx.appcompat.view.menu.MenuPresenter.Callback, h30, j30, d41, com.google.gson.internal.ObjectConstructor<Object>, ub3, km4, gt4 {
    public static iue b;
    public final /* synthetic */ int a;
    public static final iue c = new iue(1);
    public static final iue d = new iue(3);
    public static final iue e = new iue(4);
    public static final /* synthetic */ iue f = new iue(5);
    public static final iue g = new iue(6);
    public static final iue X = new iue(7);
    public static final iue Y = new iue(9);
    public static final iue Z = new iue(10);

    public /* synthetic */ iue(int i) {
        this.a = i;
    }

    public static ArrayList l(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        kotlin.collections.ArrayDeque<Object> o30Var = new kotlin.collections.ArrayDeque<>(zs2.b0(arrayList));
        while (!o30Var.isEmpty()) {
            j32 j32Var = (j32) o30Var.removeLast();
            if (j32Var instanceof w22) {
                arrayList2.addAll(((w22) j32Var).a);
            } else if (j32Var instanceof v22) {
                arrayList2.addAll(((v22) j32Var).a);
            } else if (j32Var instanceof x22) {
                o30Var.addAll(zs2.b0(((x22) j32Var).a));
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bf  */
    public static String m(List list) {
        List<String> listX;
        Object obj;
        String str;
        kotlin.collections.ArrayDeque<Object> o30Var = new kotlin.collections.ArrayDeque<>(zs2.b0(list));
        while (!o30Var.isEmpty()) {
            j32 j32Var = (j32) o30Var.removeLast();
            if (j32Var instanceof e32) {
                listX = at2.j(((e32) j32Var).a);
            } else if (j32Var instanceof g32) {
                listX = at2.j(((g32) j32Var).a);
            } else if (j32Var instanceof a32) {
                v89 v89Var = n52.a;
                listX = at2.j(n52.a(((a32) j32Var).b).b);
            } else if (j32Var instanceof d32) {
                List list2 = ((d32) j32Var).a;
                ArrayList arrayList = new ArrayList(at2.e(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e52) it.next()).d);
                }
                listX = arrayList;
            } else {
                boolean z = j32Var instanceof i32;
                List list3 = vj4.a;
                if (z) {
                    p52 p52Var = ((i32) j32Var).a;
                    List list4 = p52Var.a;
                    if (!list4.isEmpty()) {
                        list3 = list4;
                    }
                    listX = zs2.X(list3, at2.g(p52Var.b));
                } else {
                    if (j32Var instanceof x22) {
                        o30Var.addAll(zs2.b0(((x22) j32Var).a));
                    }
                    listX = list3;
                }
            }
            for (String str2 : listX) {
                v89 v89Var2 = c42.d;
                str2.getClass();
                if (d4b.E(str2, "://", false)) {
                    ArrayList arrayList2 = zle.d(str2).b;
                    int size = arrayList2.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList2.get(i);
                        i++;
                        String str3 = ((b42) obj).d;
                        if (str3 != null) {
                            int iM = d4b.M(str3, ':', 0, 6);
                            String lowerCase = (iM == -1 ? "" : str3.substring(0, iM)).toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                            if (lowerCase.equals("http") || lowerCase.equals("https")) {
                                break;
                            }
                        }
                    }
                    b42 b42Var = (b42) obj;
                    if (b42Var != null) {
                        str = b42Var.d;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
        }
        return null;
    }

    public static ArrayList o(List list, zc0 zc0Var) {
        Object v22Var;
        list.getClass();
        ArrayList arrayList = new ArrayList(at2.e(list, 10));
        for (Object objB : list) {
            if (objB instanceof w22) {
                v22Var = new w22(p(((w22) objB).a, zc0Var));
            } else {
                if (objB instanceof v22) {
                    v22Var = new v22(p(((v22) objB).a, zc0Var));
                } else if (objB instanceof x22) {
                    x22 x22Var = (x22) objB;
                    objB = x22.b(x22Var, o(x22Var.a, zc0Var), null, 2);
                }
                arrayList.add(objB);
            }
            objB = v22Var;
            arrayList.add(objB);
        }
        return arrayList;
    }

    public static ArrayList p(List list, zc0 zc0Var) {
        ArrayList arrayList = new ArrayList(at2.e(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k32 k32Var = (k32) it.next();
            if (k32Var.e == null) {
                Integer numValueOf = Integer.valueOf(zc0Var.b);
                String str = k32Var.a;
                String str2 = k32Var.b;
                String str3 = k32Var.c;
                boolean z = k32Var.d;
                zq1 zq1Var = k32Var.e;
                str2.getClass();
                str3.getClass();
                k32 k32Var2 = new k32(str, str2, str3, z, zq1Var, numValueOf);
                zc0Var.b++;
                k32Var = k32Var2;
            }
            arrayList.add(k32Var);
        }
        return arrayList;
    }

    public static ArrayList q(String str, c32 c32Var, Map map) {
        str.getClass();
        map.getClass();
        return s(str, c32Var, map, false);
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0345  */
    /* JADX WARN: Code duplicated, block: B:210:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:225:0x0428  */
    /* JADX WARN: Code duplicated, block: B:234:0x0456  */
    /* JADX WARN: Code duplicated, block: B:239:0x0468  */
    /* JADX WARN: Code duplicated, block: B:241:0x0472  */
    /* JADX WARN: Code duplicated, block: B:242:0x047f  */
    /* JADX WARN: Code duplicated, block: B:244:0x0489  */
    /* JADX WARN: Code duplicated, block: B:247:0x0498  */
    /* JADX WARN: Code duplicated, block: B:249:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:250:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:253:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:255:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:257:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:263:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:264:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:267:0x0513  */
    /* JADX WARN: Code duplicated, block: B:268:0x0516  */
    /* JADX WARN: Code duplicated, block: B:274:0x0535  */
    /* JADX WARN: Code duplicated, block: B:276:0x053c  */
    /* JADX WARN: Code duplicated, block: B:277:0x0549  */
    /* JADX WARN: Code duplicated, block: B:278:0x055a  */
    /* JADX WARN: Code duplicated, block: B:281:0x0564  */
    /* JADX WARN: Code duplicated, block: B:284:0x057e  */
    /* JADX WARN: Code duplicated, block: B:306:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:309:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:311:0x05d8 A[LOOP:9: B:307:0x05ca->B:311:0x05d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:313:0x05e1 A[EDGE_INSN: B:313:0x05e1->B:314:0x05e3 BREAK  A[LOOP:9: B:307:0x05ca->B:311:0x05d8]] */
    /* JADX WARN: Code duplicated, block: B:340:0x0655  */
    /* JADX WARN: Code duplicated, block: B:342:0x065d  */
    /* JADX WARN: Code duplicated, block: B:343:0x0668  */
    /* JADX WARN: Code duplicated, block: B:345:0x0671  */
    /* JADX WARN: Code duplicated, block: B:347:0x0682  */
    /* JADX WARN: Code duplicated, block: B:349:0x068d  */
    /* JADX WARN: Code duplicated, block: B:351:0x0693  */
    /* JADX WARN: Code duplicated, block: B:359:0x06da  */
    /* JADX WARN: Code duplicated, block: B:361:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:380:0x0751  */
    /* JADX WARN: Code duplicated, block: B:382:0x075a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:383:0x075c  */
    /* JADX WARN: Code duplicated, block: B:385:0x075f  */
    /* JADX WARN: Code duplicated, block: B:388:0x076c  */
    /* JADX WARN: Code duplicated, block: B:389:0x077c  */
    /* JADX WARN: Code duplicated, block: B:391:0x0789  */
    /* JADX WARN: Code duplicated, block: B:417:0x0768 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x045a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:451:0x0422 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x0526 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x0492 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:0x05db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x05e1 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:343:0x0668, please report this as an issue */
    public static ArrayList s(String str, c32 c32Var, Map map, boolean z) {
        String str2;
        boolean z2;
        boolean z3;
        Integer numValueOf;
        int i;
        Map map2;
        int i2;
        int i3;
        boolean zY;
        ArrayList arrayList;
        Integer num;
        int i4;
        e52 e52VarN;
        ArrayList arrayList2;
        int iOrdinal;
        String strG;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z4;
        String str3;
        m52 m52VarA;
        String strQ0;
        zq1 zq1VarC;
        boolean zY2;
        int i5;
        String strQ1;
        String str4;
        k32 k32Var;
        k32 k32Var2;
        j32 z22Var;
        boolean z5;
        v32 v32Var;
        boolean z6;
        String str5;
        str.getClass();
        map.getClass();
        f52 f52Var = new f52(c32Var, map, z);
        String str6 = "\n";
        Iterator it = d4b.d0(k4b.v(str, "\r\n", "\n"), new String[]{"\n"}, 6).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            HashSet hashSet = f52Var.r;
            ArrayList arrayList5 = f52Var.d;
            if (!zHasNext) {
                if (f52Var.j) {
                    f52Var.d();
                }
                if (f52Var.m) {
                    f52Var.c();
                }
                f52Var.a();
                Iterator it2 = zs2.f0(hashSet, vt7.c).iterator();
                while (it2.hasNext()) {
                    int iIntValue = ((Number) it2.next()).intValue();
                    if (iIntValue > 0 && iIntValue < arrayList5.size()) {
                        arrayList5.add(iIntValue, f32.a);
                    }
                }
                return arrayList5;
            }
            String string = (String) it.next();
            Set set = f52.s;
            u32 u32Var = f52Var.k;
            ArrayList arrayList6 = u32Var.a;
            string.getClass();
            int i6 = 0;
            String strQ2 = d4b.q0(string, ' ');
            boolean z7 = f52Var.p;
            f52Var.p = false;
            if (f52Var.j || f52Var.m) {
                it = it;
                str2 = str6;
                u32Var.b(string);
                boolean zIsEmpty = arrayList6.isEmpty();
                boolean z8 = f52Var.j;
                if (zIsEmpty) {
                    if (z8) {
                        f52Var.j = false;
                        f52Var.d();
                    } else {
                        f52Var.m = false;
                        f52Var.c();
                    }
                } else if (z8) {
                    f52Var.h.add(string);
                } else {
                    f52Var.l.add(string);
                }
            } else {
                if (u32Var.b(string) != null) {
                    f52Var.a();
                    t32 t32Var = (t32) zs2.J(arrayList6);
                    if ((t32Var != null ? t32Var.b : null) == s32.a) {
                        f52Var.m = true;
                    } else {
                        f52Var.j = true;
                        t32 t32Var2 = (t32) zs2.J(arrayList6);
                        if (t32Var2 != null) {
                            String strSubstring = t32Var2.a.c;
                            int length = strSubstring.length();
                            for (int i7 = 0; i7 < length; i7++) {
                                char cCharAt = strSubstring.charAt(i7);
                                if (!Character.isLetterOrDigit(cCharAt) && !d4b.F("+#.-_", cCharAt)) {
                                    strSubstring = strSubstring.substring(0, i7);
                                    break;
                                }
                            }
                            if (strSubstring.length() == 0) {
                                str5 = null;
                            } else {
                                str5 = strSubstring;
                            }
                        } else {
                            str5 = null;
                        }
                        f52Var.i = str5;
                    }
                } else {
                    int length2 = strQ2.length();
                    c32 c32Var2 = c32.a;
                    ArrayList arrayList7 = f52Var.o;
                    ArrayList arrayList8 = f52Var.q;
                    boolean z9 = f52Var.c;
                    char c2 = ' ';
                    c32 c32Var3 = f52Var.a;
                    if (length2 == 0) {
                        f52Var.f();
                        f52Var.e();
                        f52Var.g();
                        f52Var.h();
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(new w22(zs2.o0(arrayList7)));
                            arrayList7.clear();
                        }
                        if (!z9 && c32Var3 == c32Var2 && !arrayList5.isEmpty() && arrayList8.isEmpty()) {
                            hashSet.add(Integer.valueOf(arrayList5.size()));
                        }
                    } else {
                        v89 v89Var = zq1.f;
                        zq1 zq1VarC2 = sie.c(strQ2);
                        Map map3 = f52Var.b;
                        if (zq1VarC2 != null) {
                            f52Var.a();
                            String strA = (String) map3.get(strQ2);
                            if (strA == null) {
                                strA = zq1VarC2.a();
                            }
                            j32 t22Var = new t22(zq1VarC2, strA);
                            if (!z9) {
                                t22Var = new x22(at2.j(t22Var), vj4.a);
                            }
                            arrayList5.add(t22Var);
                        } else {
                            String str7 = "pickle://";
                            if (d4b.E(string, "pickle://", false)) {
                                char[] charArray = string.toCharArray();
                                charArray.getClass();
                                StringBuilder sb = new StringBuilder();
                                while (i6 < charArray.length) {
                                    char c3 = charArray[i6];
                                    str6 = str6;
                                    if (c3 == '\\') {
                                        int i8 = i6 + 1;
                                        z3 = z7;
                                        if (i8 < charArray.length) {
                                            sb.append(c3);
                                            sb.append(charArray[i8]);
                                            i6 += 2;
                                        }
                                        str6 = str6;
                                        z7 = z3;
                                    } else {
                                        z3 = z7;
                                    }
                                    if (c3 == '`') {
                                        int i9 = i6;
                                        while (i9 < charArray.length && charArray[i9] == '`') {
                                            i9++;
                                        }
                                        int i10 = i9 - i6;
                                        int i11 = i9;
                                        while (true) {
                                            if (i11 >= charArray.length) {
                                                numValueOf = null;
                                                break;
                                            }
                                            int i12 = i11;
                                            if (charArray[i11] != '`') {
                                                i11 = i12 + 1;
                                            } else {
                                                int i13 = i12;
                                                while (true) {
                                                    if (i13 >= charArray.length) {
                                                        i = i13;
                                                        break;
                                                    }
                                                    i = i13;
                                                    if (charArray[i13] != '`') {
                                                        break;
                                                    }
                                                    i13 = i + 1;
                                                }
                                                if (i - i12 == i10) {
                                                    numValueOf = Integer.valueOf(i);
                                                    break;
                                                }
                                                i11 = i;
                                            }
                                        }
                                        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : i11;
                                        sb.append(charArray, i6, iIntValue2 - i6);
                                        i6 = iIntValue2;
                                    } else {
                                        char c4 = '!';
                                        if (c3 != '[') {
                                            if (c3 == '!' && (i3 = i6 + 1) < charArray.length && charArray[i3] == '[') {
                                                c4 = '!';
                                            } else if (k4b.x(i6, string, str7, false)) {
                                                int i14 = i6;
                                                while (i14 < charArray.length && !nie.e(charArray[i14]) && !f52.u.contains(Character.valueOf(charArray[i14]))) {
                                                    i14++;
                                                }
                                                int i15 = i14;
                                                while (true) {
                                                    if (i15 <= i6) {
                                                        i2 = i14;
                                                        break;
                                                    }
                                                    i2 = i14;
                                                    if (!f52.t.contains(Character.valueOf(charArray[i15 - 1]))) {
                                                        break;
                                                    }
                                                    i15--;
                                                    i14 = i2;
                                                }
                                                String str8 = new String(charArray, i6, i15 - i6);
                                                v89 v89Var2 = zq1.f;
                                                zq1 zq1VarC3 = sie.c(str8);
                                                if (zq1VarC3 != null) {
                                                    String strA2 = (String) map3.get(str8);
                                                    if (strA2 == null) {
                                                        strA2 = zq1VarC3.a();
                                                    }
                                                    int i16 = i15;
                                                    ArrayList arrayList9 = new ArrayList(strA2.length());
                                                    int i17 = 0;
                                                    while (i17 < strA2.length()) {
                                                        char cCharAt2 = strA2.charAt(i17);
                                                        int i18 = i17;
                                                        Map map4 = map3;
                                                        arrayList9.add(f52.s.contains(Character.valueOf(cCharAt2)) ? "\\" + cCharAt2 : String.valueOf(cCharAt2));
                                                        i17 = i18 + 1;
                                                        map3 = map4;
                                                    }
                                                    map2 = map3;
                                                    xf6.o(sb, "[", zs2.P(arrayList9, "", null, null, null, 62), "](", str8);
                                                    sb.append(")");
                                                    i6 = i16;
                                                    z7 = z3;
                                                    str7 = str7;
                                                    map3 = map2;
                                                } else {
                                                    sb.append(charArray, i6, i2 - i6);
                                                    str6 = str6;
                                                    z7 = z3;
                                                    i6 = i2;
                                                }
                                            } else {
                                                sb.append(charArray[i6]);
                                                i6++;
                                            }
                                        }
                                        map2 = map3;
                                        int iMin = (c3 == c4 ? 2 : 1) + i6;
                                        int i19 = 1;
                                        while (iMin < charArray.length && i19 > 0) {
                                            char c5 = charArray[iMin];
                                            if (c5 == '\\') {
                                                iMin += Math.min(2, charArray.length - iMin);
                                            } else {
                                                if (c5 == '[') {
                                                    i19++;
                                                }
                                                if (c5 == ']') {
                                                    i19--;
                                                }
                                                iMin++;
                                            }
                                        }
                                        if (i19 == 0 && iMin < charArray.length && charArray[iMin] == '(') {
                                            int iMin2 = iMin + 1;
                                            int i20 = 1;
                                            while (iMin2 < charArray.length && i20 > 0) {
                                                char c6 = charArray[iMin2];
                                                if (c6 == '\\') {
                                                    iMin2 += Math.min(2, charArray.length - iMin2);
                                                } else {
                                                    if (c6 == '(') {
                                                        i20++;
                                                    }
                                                    if (c6 == ')') {
                                                        i20--;
                                                    }
                                                    iMin2++;
                                                }
                                            }
                                            if (i20 == 0) {
                                                sb.append(charArray, i6, iMin2 - i6);
                                                i6 = iMin2;
                                            } else {
                                                sb.append(charArray[i6]);
                                                i6++;
                                            }
                                        } else {
                                            sb.append(charArray[i6]);
                                            i6++;
                                        }
                                        z7 = z3;
                                        str7 = str7;
                                        map3 = map2;
                                    }
                                    str6 = str6;
                                    z7 = z3;
                                }
                                str2 = str6;
                                z2 = z7;
                                string = sb.toString();
                            } else {
                                str2 = str6;
                                z2 = z7;
                            }
                            String strQ3 = d4b.q0(string, ' ');
                            List<d52> listE = cme.e(strQ3);
                            if (listE == null) {
                                f52Var.b();
                                if (!arrayList7.isEmpty()) {
                                    arrayList5.add(new w22(zs2.o0(arrayList7)));
                                    arrayList7.clear();
                                }
                                zY = k4b.y(strQ3, "|", false);
                                arrayList = f52Var.n;
                                if (!zY || (!arrayList.isEmpty() && fme.i(strQ3) && fme.f(strQ3) == null && fme.n(strQ3) == null && !k4b.y(strQ3, ">", false))) {
                                    f52Var.f();
                                    f52Var.e();
                                    f52Var.g();
                                    arrayList.add(strQ3);
                                } else {
                                    f52Var.h();
                                    if (strQ3.length() <= 0) {
                                        if (strQ3.length() >= 3) {
                                            num = null;
                                            break;
                                        }
                                        i4 = 0;
                                        while (true) {
                                            if (i4 < strQ3.length()) {
                                                num = 2;
                                                break;
                                            }
                                            if (strQ3.charAt(i4) == '-') {
                                                num = null;
                                                break;
                                            }
                                            i4++;
                                        }
                                    } else {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 >= strQ3.length()) {
                                                num = 1;
                                            } else if (strQ3.charAt(i21) != '=') {
                                                if (strQ3.length() >= 3) {
                                                    num = null;
                                                    break;
                                                }
                                                i4 = 0;
                                                while (true) {
                                                    if (i4 < strQ3.length()) {
                                                        num = 2;
                                                        break;
                                                    }
                                                    if (strQ3.charAt(i4) == '-') {
                                                        num = null;
                                                        break;
                                                    }
                                                    i4++;
                                                }
                                            } else {
                                                i21++;
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = f52Var.e;
                                    if (num == null || arrayList10.isEmpty()) {
                                        a32 a32VarF = fme.f(strQ3);
                                        if (a32VarF != null) {
                                            f52Var.a();
                                            arrayList5.add(a32VarF);
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            int length3 = strQ3.length();
                                            int i22 = 0;
                                            while (i22 < length3) {
                                                char cCharAt3 = strQ3.charAt(i22);
                                                if (cCharAt3 != c2) {
                                                    sb2.append(cCharAt3);
                                                }
                                                i22++;
                                                c2 = ' ';
                                            }
                                            String string2 = sb2.toString();
                                            if (string2.length() < 3) {
                                                e52VarN = fme.n(string);
                                                arrayList2 = f52Var.f;
                                                if (e52VarN != null) {
                                                    f52Var.f();
                                                    f52Var.g();
                                                    arrayList2.add(e52VarN);
                                                } else if (k4b.y(strQ3, ">", false)) {
                                                    f52Var.f();
                                                    f52Var.e();
                                                    strG = d4b.G(1, strQ3);
                                                    if (k4b.y(strG, " ", false)) {
                                                        strG = d4b.G(1, strG);
                                                    }
                                                    f52Var.g.add(strG);
                                                } else if (arrayList2.isEmpty() && (k4b.y(string, "  ", false) || k4b.y(string, "\t", false))) {
                                                    Object objRemove = arrayList2.remove(arrayList2.size() - 1);
                                                    objRemove.getClass();
                                                    e52 e52Var = (e52) objRemove;
                                                    arrayList2.add(new e52(e52Var.a, e52Var.b, e52Var.c, e52Var.d + (c32Var3 == c32Var2 ? str2 : " ") + strQ3));
                                                } else {
                                                    f52Var.e();
                                                    f52Var.g();
                                                    if (fme.i(strQ3) || !fme.m(fme.g(strQ3))) {
                                                        f52Var.p = true;
                                                        iOrdinal = c32Var3.ordinal();
                                                        if (iOrdinal == 0) {
                                                            arrayList10.add(strQ3);
                                                        } else if (iOrdinal == 1) {
                                                            arrayList10.add(d4b.q0(string, '\t'));
                                                        } else {
                                                            if (iOrdinal != 2) {
                                                                d21.g();
                                                                return null;
                                                            }
                                                            arrayList5.add(new e32(strQ3));
                                                        }
                                                    } else {
                                                        ArrayList arrayList11 = new ArrayList();
                                                        arrayList11.add(strQ3);
                                                        String str9 = (String) zs2.R(arrayList10);
                                                        if (str9 != null && fme.i(str9)) {
                                                            arrayList10.remove(arrayList10.size() - 1);
                                                            arrayList11.add(0, d4b.q0(str9, ' '));
                                                        } else if (c32Var3 == c32.c && z2) {
                                                            Object objR = zs2.R(arrayList5);
                                                            e32 e32Var = objR instanceof e32 ? (e32) objR : null;
                                                            if (e32Var != null) {
                                                                String str10 = e32Var.a;
                                                                if (fme.i(str10)) {
                                                                    arrayList5.remove(arrayList5.size() - 1);
                                                                    arrayList11.add(0, str10);
                                                                }
                                                            }
                                                        }
                                                        f52Var.f();
                                                        arrayList.addAll(arrayList11);
                                                    }
                                                }
                                            } else {
                                                char cCharAt4 = string2.charAt(0);
                                                if (d4b.F("-*_", cCharAt4)) {
                                                    int i23 = 0;
                                                    while (true) {
                                                        if (i23 >= string2.length()) {
                                                            f52Var.a();
                                                            arrayList5.add(h32.a);
                                                        } else if (string2.charAt(i23) == cCharAt4) {
                                                            i23++;
                                                        } else {
                                                            e52VarN = fme.n(string);
                                                            arrayList2 = f52Var.f;
                                                            if (e52VarN != null) {
                                                                f52Var.f();
                                                                f52Var.g();
                                                                arrayList2.add(e52VarN);
                                                            } else if (k4b.y(strQ3, ">", false)) {
                                                                f52Var.f();
                                                                f52Var.e();
                                                                strG = d4b.G(1, strQ3);
                                                                if (k4b.y(strG, " ", false)) {
                                                                    strG = d4b.G(1, strG);
                                                                }
                                                                f52Var.g.add(strG);
                                                            } else if (arrayList2.isEmpty()) {
                                                                f52Var.e();
                                                                f52Var.g();
                                                                if (fme.i(strQ3)) {
                                                                    f52Var.p = true;
                                                                    iOrdinal = c32Var3.ordinal();
                                                                    if (iOrdinal == 0) {
                                                                        arrayList10.add(strQ3);
                                                                    } else if (iOrdinal == 1) {
                                                                        arrayList10.add(d4b.q0(string, '\t'));
                                                                    } else {
                                                                        if (iOrdinal != 2) {
                                                                            d21.g();
                                                                            return null;
                                                                        }
                                                                        arrayList5.add(new e32(strQ3));
                                                                    }
                                                                } else {
                                                                    f52Var.p = true;
                                                                    iOrdinal = c32Var3.ordinal();
                                                                    if (iOrdinal == 0) {
                                                                        arrayList10.add(strQ3);
                                                                    } else if (iOrdinal == 1) {
                                                                        arrayList10.add(d4b.q0(string, '\t'));
                                                                    } else {
                                                                        if (iOrdinal != 2) {
                                                                            d21.g();
                                                                            return null;
                                                                        }
                                                                        arrayList5.add(new e32(strQ3));
                                                                    }
                                                                }
                                                            } else {
                                                                f52Var.e();
                                                                f52Var.g();
                                                                if (fme.i(strQ3)) {
                                                                    f52Var.p = true;
                                                                    iOrdinal = c32Var3.ordinal();
                                                                    if (iOrdinal == 0) {
                                                                        arrayList10.add(strQ3);
                                                                    } else if (iOrdinal == 1) {
                                                                        arrayList10.add(d4b.q0(string, '\t'));
                                                                    } else {
                                                                        if (iOrdinal != 2) {
                                                                            d21.g();
                                                                            return null;
                                                                        }
                                                                        arrayList5.add(new e32(strQ3));
                                                                    }
                                                                } else {
                                                                    f52Var.p = true;
                                                                    iOrdinal = c32Var3.ordinal();
                                                                    if (iOrdinal == 0) {
                                                                        arrayList10.add(strQ3);
                                                                    } else if (iOrdinal == 1) {
                                                                        arrayList10.add(d4b.q0(string, '\t'));
                                                                    } else {
                                                                        if (iOrdinal != 2) {
                                                                            d21.g();
                                                                            return null;
                                                                        }
                                                                        arrayList5.add(new e32(strQ3));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    e52VarN = fme.n(string);
                                                    arrayList2 = f52Var.f;
                                                    if (e52VarN != null) {
                                                        f52Var.f();
                                                        f52Var.g();
                                                        arrayList2.add(e52VarN);
                                                    } else if (k4b.y(strQ3, ">", false)) {
                                                        f52Var.f();
                                                        f52Var.e();
                                                        strG = d4b.G(1, strQ3);
                                                        if (k4b.y(strG, " ", false)) {
                                                            strG = d4b.G(1, strG);
                                                        }
                                                        f52Var.g.add(strG);
                                                    } else if (arrayList2.isEmpty()) {
                                                        f52Var.e();
                                                        f52Var.g();
                                                        if (fme.i(strQ3)) {
                                                            f52Var.p = true;
                                                            iOrdinal = c32Var3.ordinal();
                                                            if (iOrdinal == 0) {
                                                                arrayList10.add(strQ3);
                                                            } else if (iOrdinal == 1) {
                                                                arrayList10.add(d4b.q0(string, '\t'));
                                                            } else {
                                                                if (iOrdinal != 2) {
                                                                    d21.g();
                                                                    return null;
                                                                }
                                                                arrayList5.add(new e32(strQ3));
                                                            }
                                                        } else {
                                                            f52Var.p = true;
                                                            iOrdinal = c32Var3.ordinal();
                                                            if (iOrdinal == 0) {
                                                                arrayList10.add(strQ3);
                                                            } else if (iOrdinal == 1) {
                                                                arrayList10.add(d4b.q0(string, '\t'));
                                                            } else {
                                                                if (iOrdinal != 2) {
                                                                    d21.g();
                                                                    return null;
                                                                }
                                                                arrayList5.add(new e32(strQ3));
                                                            }
                                                        }
                                                    } else {
                                                        f52Var.e();
                                                        f52Var.g();
                                                        if (fme.i(strQ3)) {
                                                            f52Var.p = true;
                                                            iOrdinal = c32Var3.ordinal();
                                                            if (iOrdinal == 0) {
                                                                arrayList10.add(strQ3);
                                                            } else if (iOrdinal == 1) {
                                                                arrayList10.add(d4b.q0(string, '\t'));
                                                            } else {
                                                                if (iOrdinal != 2) {
                                                                    d21.g();
                                                                    return null;
                                                                }
                                                                arrayList5.add(new e32(strQ3));
                                                            }
                                                        } else {
                                                            f52Var.p = true;
                                                            iOrdinal = c32Var3.ordinal();
                                                            if (iOrdinal == 0) {
                                                                arrayList10.add(strQ3);
                                                            } else if (iOrdinal == 1) {
                                                                arrayList10.add(d4b.q0(string, '\t'));
                                                            } else {
                                                                if (iOrdinal != 2) {
                                                                    d21.g();
                                                                    return null;
                                                                }
                                                                arrayList5.add(new e32(strQ3));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        arrayList5.add(new a32(num.intValue(), f52Var.i(arrayList10)));
                                        arrayList10.clear();
                                    }
                                }
                            } else if (z9 || c32Var3 == c32.b) {
                                f52Var.b();
                                arrayList3 = new ArrayList();
                                for (d52 d52Var : listE) {
                                    z5 = d52Var.a;
                                    String str11 = d52Var.c;
                                    if (z5 || str11.length() == 0 || d4b.E(str11, "://", false)) {
                                        v32Var = null;
                                    } else {
                                        v32Var = new v32(d4b.q0(d52Var.b, ' '), str11);
                                    }
                                    if (v32Var != null) {
                                        arrayList3.add(v32Var);
                                    }
                                }
                                if (arrayList3.size() == listE.size()) {
                                    f52Var.a();
                                    if (arrayList3.size() == 1) {
                                        z22Var = new b32((v32) arrayList3.get(0));
                                    } else {
                                        z22Var = new z22(arrayList3);
                                    }
                                    arrayList5.add(z22Var);
                                } else {
                                    arrayList4 = new ArrayList();
                                    for (d52 d52Var2 : listE) {
                                        z4 = d52Var2.a;
                                        str3 = d52Var2.c;
                                        if (z4) {
                                            k32Var2 = null;
                                        } else {
                                            v89 v89Var3 = n52.a;
                                            m52VarA = n52.a(d52Var2.b);
                                            v89 v89Var4 = c42.d;
                                            strQ0 = d4b.q0(zle.e(m52VarA.b), ' ');
                                            if (strQ0.length() == 0) {
                                                k32Var2 = null;
                                            } else {
                                                v89 v89Var5 = zq1.f;
                                                zq1VarC = sie.c(str3);
                                                if (zq1VarC != null) {
                                                    k32Var = new k32(m52VarA.a, strQ0, "", false, zq1VarC, 32);
                                                } else {
                                                    zY2 = k4b.y(str3, "prompt!:", false);
                                                    if (!zY2 || k4b.y(str3, "prompt:", false)) {
                                                        if (zY2) {
                                                            i5 = 8;
                                                        } else {
                                                            i5 = 7;
                                                        }
                                                        strQ1 = d4b.q0(d4b.G(i5, str3), ' ');
                                                        String str12 = m52VarA.a;
                                                        if (strQ1.length() == 0) {
                                                            str4 = strQ0;
                                                        } else {
                                                            str4 = strQ1;
                                                        }
                                                        k32Var = new k32(str12, strQ0, str4, zY2, (zq1) null, 48);
                                                    } else {
                                                        k32Var2 = null;
                                                    }
                                                }
                                                k32Var2 = k32Var;
                                            }
                                        }
                                        if (k32Var2 != null) {
                                            arrayList4.add(k32Var2);
                                        }
                                    }
                                    if (arrayList4.size() == listE.size()) {
                                        f52Var.b();
                                        if (!arrayList7.isEmpty()) {
                                            arrayList5.add(new w22(zs2.o0(arrayList7)));
                                            arrayList7.clear();
                                        }
                                        zY = k4b.y(strQ3, "|", false);
                                        arrayList = f52Var.n;
                                        if (zY) {
                                            f52Var.f();
                                            f52Var.e();
                                            f52Var.g();
                                            arrayList.add(strQ3);
                                        } else {
                                            f52Var.f();
                                            f52Var.e();
                                            f52Var.g();
                                            arrayList.add(strQ3);
                                        }
                                    } else if (arrayList4.size() > 1) {
                                        f52Var.a();
                                        arrayList5.add(new v22(arrayList4));
                                    } else {
                                        f52Var.f();
                                        f52Var.e();
                                        f52Var.g();
                                        f52Var.h();
                                        arrayList7.addAll(arrayList4);
                                    }
                                }
                            } else {
                                if (!listE.isEmpty()) {
                                    Iterator it3 = listE.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            d52 d52Var3 = (d52) it3.next();
                                            v89 v89Var6 = s22.d;
                                            String str13 = d52Var3.c;
                                            str13.getClass();
                                            Character chK = d4b.K(str13);
                                            if (chK != null) {
                                                char cCharValue = chK.charValue();
                                                if (d4b.E(str13, "://", false) || cCharValue == '#' || cCharValue == '?') {
                                                    z6 = false;
                                                } else {
                                                    z6 = !s22.d.a.matcher(str13).find();
                                                }
                                            } else {
                                                z6 = false;
                                            }
                                            if (!z6) {
                                                f52Var.b();
                                                arrayList3 = new ArrayList();
                                                while (r8.hasNext()) {
                                                    z5 = d52Var.a;
                                                    String str14 = d52Var.c;
                                                    if (z5) {
                                                        v32Var = null;
                                                    } else {
                                                        v32Var = null;
                                                    }
                                                    if (v32Var != null) {
                                                        arrayList3.add(v32Var);
                                                    }
                                                }
                                                if (arrayList3.size() == listE.size()) {
                                                    f52Var.a();
                                                    if (arrayList3.size() == 1) {
                                                        z22Var = new b32((v32) arrayList3.get(0));
                                                    } else {
                                                        z22Var = new z22(arrayList3);
                                                    }
                                                    arrayList5.add(z22Var);
                                                } else {
                                                    arrayList4 = new ArrayList();
                                                    while (r6.hasNext()) {
                                                        z4 = d52Var2.a;
                                                        str3 = d52Var2.c;
                                                        if (z4) {
                                                            k32Var2 = null;
                                                        } else {
                                                            v89 v89Var7 = n52.a;
                                                            m52VarA = n52.a(d52Var2.b);
                                                            v89 v89Var8 = c42.d;
                                                            strQ0 = d4b.q0(zle.e(m52VarA.b), ' ');
                                                            if (strQ0.length() == 0) {
                                                                k32Var2 = null;
                                                            } else {
                                                                v89 v89Var9 = zq1.f;
                                                                zq1VarC = sie.c(str3);
                                                                if (zq1VarC != null) {
                                                                    k32Var = new k32(m52VarA.a, strQ0, "", false, zq1VarC, 32);
                                                                } else {
                                                                    zY2 = k4b.y(str3, "prompt!:", false);
                                                                    if (zY2) {
                                                                    }
                                                                    if (zY2) {
                                                                        i5 = 8;
                                                                    } else {
                                                                        i5 = 7;
                                                                    }
                                                                    strQ1 = d4b.q0(d4b.G(i5, str3), ' ');
                                                                    String str15 = m52VarA.a;
                                                                    if (strQ1.length() == 0) {
                                                                        str4 = strQ0;
                                                                    } else {
                                                                        str4 = strQ1;
                                                                    }
                                                                    k32Var = new k32(str15, strQ0, str4, zY2, (zq1) null, 48);
                                                                }
                                                                k32Var2 = k32Var;
                                                            }
                                                        }
                                                        if (k32Var2 != null) {
                                                            arrayList4.add(k32Var2);
                                                        }
                                                    }
                                                    if (arrayList4.size() == listE.size()) {
                                                        f52Var.b();
                                                        if (!arrayList7.isEmpty()) {
                                                            arrayList5.add(new w22(zs2.o0(arrayList7)));
                                                            arrayList7.clear();
                                                        }
                                                        zY = k4b.y(strQ3, "|", false);
                                                        arrayList = f52Var.n;
                                                        if (zY) {
                                                            f52Var.f();
                                                            f52Var.e();
                                                            f52Var.g();
                                                            arrayList.add(strQ3);
                                                        } else {
                                                            f52Var.f();
                                                            f52Var.e();
                                                            f52Var.g();
                                                            arrayList.add(strQ3);
                                                        }
                                                    } else if (arrayList4.size() > 1) {
                                                        f52Var.a();
                                                        arrayList5.add(new v22(arrayList4));
                                                    } else {
                                                        f52Var.f();
                                                        f52Var.e();
                                                        f52Var.g();
                                                        f52Var.h();
                                                        arrayList7.addAll(arrayList4);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                f52Var.f();
                                f52Var.e();
                                f52Var.g();
                                f52Var.h();
                                if (!arrayList7.isEmpty()) {
                                    arrayList5.add(new w22(zs2.o0(arrayList7)));
                                    arrayList7.clear();
                                }
                                ArrayList arrayList12 = new ArrayList(at2.e(listE, 10));
                                for (d52 d52Var4 : listE) {
                                    arrayList12.add(new s22(d4b.q0(d52Var4.b, ' '), d52Var4.c, d52Var4.a));
                                }
                                arrayList8.addAll(arrayList12);
                            }
                        }
                    }
                }
                it = it;
                str2 = str6;
            }
            it = it;
            str6 = str2;
        }
    }

    public static yq7 v(FileInputStream fileInputStream) throws CorruptionException {
        byte[] bArr;
        try {
            br8 br8VarO = br8.o(fileInputStream);
            yq7 yq7Var = new yq7(false);
            xq8[] xq8VarArr = (xq8[]) Arrays.copyOf(new xq8[0], 0);
            yq7Var.b();
            if (xq8VarArr.length > 0) {
                xq8 xq8Var = xq8VarArr[0];
                throw null;
            }
            Map mapL = br8VarO.l();
            mapL.getClass();
            for (Map.Entry entry : mapL.entrySet()) {
                String str = (String) entry.getKey();
                fr8 fr8Var = (fr8) entry.getValue();
                str.getClass();
                fr8Var.getClass();
                int iU = fr8Var.u();
                switch (iU == 0 ? -1 : yq8.a[je3.B(iU)]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", null);
                    case 0:
                    default:
                        d21.g();
                        return null;
                    case 1:
                        yq7Var.e(new wq8(str), Boolean.valueOf(fr8Var.l()));
                        break;
                    case 2:
                        yq7Var.e(new wq8(str), Float.valueOf(fr8Var.p()));
                        break;
                    case 3:
                        yq7Var.e(new wq8(str), Double.valueOf(fr8Var.o()));
                        break;
                    case 4:
                        yq7Var.e(new wq8(str), Integer.valueOf(fr8Var.q()));
                        break;
                    case 5:
                        yq7Var.e(new wq8(str), Long.valueOf(fr8Var.r()));
                        break;
                    case 6:
                        yq7Var.e(new wq8(str), fr8Var.s());
                        break;
                    case 7:
                        wq8 wq8Var = new wq8(str);
                        jx5 jx5VarN = fr8Var.t().n();
                        jx5VarN.getClass();
                        yq7Var.e(wq8Var, zs2.t0(jx5VarN));
                        break;
                    case 8:
                        wq8 wq8Var2 = new wq8(str);
                        g41 g41VarM = fr8Var.m();
                        int size = g41VarM.size();
                        if (size == 0) {
                            bArr = mx5.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            g41VarM.h(bArr2, size);
                            bArr = bArr2;
                        }
                        yq7Var.e(wq8Var2, bArr);
                        break;
                    case 9:
                        throw new CorruptionException("Value not set.", null);
                }
            }
            return new yq7(new LinkedHashMap(yq7Var.a()), true);
        } catch (InvalidProtocolBufferException e2) {
            throw new CorruptionException("Unable to parse preferences proto.", e2);
        }
    }

    public static void w(Object obj, axb axbVar) {
        f fVarB;
        Map mapA = ((yq7) obj).a();
        zq8 zq8VarN = br8.n();
        for (Map.Entry entry : mapA.entrySet()) {
            wq8 wq8Var = (wq8) entry.getKey();
            Object value = entry.getValue();
            String str = wq8Var.a;
            if (value instanceof Boolean) {
                er8 er8VarV = fr8.v();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                er8VarV.e();
                ((fr8) er8VarV.b).w(zBooleanValue);
                fVarB = er8VarV.b();
            } else if (value instanceof Float) {
                er8 er8VarV2 = fr8.v();
                float fFloatValue = ((Number) value).floatValue();
                er8VarV2.e();
                ((fr8) er8VarV2.b).z(fFloatValue);
                fVarB = er8VarV2.b();
            } else if (value instanceof Double) {
                er8 er8VarV3 = fr8.v();
                double dDoubleValue = ((Number) value).doubleValue();
                er8VarV3.e();
                ((fr8) er8VarV3.b).y(dDoubleValue);
                fVarB = er8VarV3.b();
            } else if (value instanceof Integer) {
                er8 er8VarV4 = fr8.v();
                int iIntValue = ((Number) value).intValue();
                er8VarV4.e();
                ((fr8) er8VarV4.b).A(iIntValue);
                fVarB = er8VarV4.b();
            } else if (value instanceof Long) {
                er8 er8VarV5 = fr8.v();
                long jLongValue = ((Number) value).longValue();
                er8VarV5.e();
                ((fr8) er8VarV5.b).B(jLongValue);
                fVarB = er8VarV5.b();
            } else if (value instanceof String) {
                er8 er8VarV6 = fr8.v();
                er8VarV6.e();
                ((fr8) er8VarV6.b).C((String) value);
                fVarB = er8VarV6.b();
            } else if (value instanceof Set) {
                er8 er8VarV7 = fr8.v();
                cr8 cr8VarO = dr8.o();
                cr8VarO.e();
                ((dr8) cr8VarO.b).l((Set) value);
                er8VarV7.e();
                ((fr8) er8VarV7.b).D((dr8) cr8VarO.b());
                fVarB = er8VarV7.b();
            } else {
                if (!(value instanceof byte[])) {
                    in3.j("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                er8 er8VarV8 = fr8.v();
                byte[] bArr = (byte[]) value;
                g41 g41VarF = g41.f(bArr, 0, bArr.length);
                er8VarV8.e();
                ((fr8) er8VarV8.b).x(g41VarF);
                fVarB = er8VarV8.b();
            }
            zq8VarN.getClass();
            str.getClass();
            zq8VarN.e();
            ((br8) zq8VarN.b).m().put(str, (fr8) fVarB);
        }
        br8 br8Var = (br8) zq8VarN.b();
        int iA = br8Var.a(null);
        Logger logger = e.f;
        if (iA > 4096) {
            iA = 4096;
        }
        e eVar = new e(axbVar, iA);
        br8Var.b(eVar);
        if (eVar.d > 0) {
            eVar.k();
        }
    }

    public static synchronized void x() {
        if (b == null) {
            b = new iue(0);
        }
    }

    public static boolean y(int i, y32 y32Var, Object obj) throws zzbtc {
        x87 x87Var = (x87) y32Var.e;
        int i2 = y32Var.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            y32Var.D(0);
            ((led) obj).d(i3 << 3, Long.valueOf(x87Var.q()));
            return true;
        }
        if (i4 == 1) {
            y32Var.D(1);
            ((led) obj).d((i3 << 3) | 1, Long.valueOf(x87Var.s()));
            return true;
        }
        if (i4 == 2) {
            ((led) obj).d((i3 << 3) | 2, y32Var.M());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                o1c.i("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 != 5) {
                o1c.a();
                return false;
            }
            y32Var.D(5);
            ((led) obj).d(5 | (i3 << 3), Integer.valueOf(x87Var.t()));
            return true;
        }
        led ledVarA = led.a();
        int i5 = i3 << 3;
        int i6 = i + 1;
        if (i6 >= 100) {
            o1c.i("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (y32Var.K() != Integer.MAX_VALUE && y(i6, y32Var, ledVarA)) {
        }
        if ((i5 | 4) != y32Var.b) {
            o1c.i("Protocol message end-group tag did not match expected tag.");
            return false;
        }
        if (ledVarA.e) {
            ledVarA.e = false;
        }
        ((led) obj).d(i5 | 3, ledVarA);
        return true;
    }

    public static final led z(Object obj) {
        ddd dddVar = (ddd) obj;
        led ledVar = dddVar.zzc;
        if (ledVar != led.f) {
            return ledVar;
        }
        led ledVarA = led.a();
        dddVar.zzc = ledVarA;
        return ledVarA;
    }

    @Override // defpackage.hh7
    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder gg7Var) {
        return false;
    }

    @Override // defpackage.ub3
    public long a(long j, long j2) {
        if (Float.intBitsToFloat((int) (j >> 32)) <= Float.intBitsToFloat((int) (j2 >> 32)) && Float.intBitsToFloat((int) (j & 4294967295L)) <= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L);
            int i = ht9.a;
            return jFloatToRawIntBits;
        }
        float fH = cye.h(j, j2);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fH)) & 4294967295L);
        int i2 = ht9.a;
        return jFloatToRawIntBits2;
    }

    @Override // defpackage.d41
    public byte[] b(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.h30, defpackage.j30
    public float c() {
        return 0.0f;
    }

    @Override // defpackage.h30
    public void e(jz3 jz3Var, int i, int[] iArr, ig6 ig6Var, int[] iArr2) {
        if (ig6Var == ig6.a) {
            iwc.e(i, iArr, iArr2, false);
        } else {
            iwc.e(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.ox0
    public Rect f(Activity activity) throws Exception {
        nx0 nx0Var = ox0.i;
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        DisplayCutout displayCutout = null;
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (activity.isInMultiWindowMode()) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                objInvoke.getClass();
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                objInvoke2.getClass();
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e2) {
            if (!(e2 instanceof NoSuchFieldException) && !(e2 instanceof NoSuchMethodException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InvocationTargetException)) {
                throw e2;
            }
            nx0Var.getClass();
            Log.w(nx0.b, e2);
            activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        if (!activity.isInMultiWindowMode()) {
            Resources resources = activity.getResources();
            int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
            int i = rect.bottom + dimensionPixelSize;
            if (i == point.y) {
                rect.bottom = i;
            } else {
                int i2 = rect.right + dimensionPixelSize;
                if (i2 == point.x) {
                    rect.right = i2;
                } else if (rect.left == dimensionPixelSize) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
            try {
                Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(defaultDisplay, objNewInstance);
                Field declaredField2 = objNewInstance.getClass().getDeclaredField("displayCutout");
                declaredField2.setAccessible(true);
                Object obj2 = declaredField2.get(objNewInstance);
                if (obj2 instanceof DisplayCutout) {
                    displayCutout = (DisplayCutout) obj2;
                }
            } catch (Exception e3) {
                if (!(e3 instanceof ClassNotFoundException) && !(e3 instanceof NoSuchMethodException) && !(e3 instanceof NoSuchFieldException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InvocationTargetException) && !(e3 instanceof InstantiationException)) {
                    throw e3;
                }
                nx0Var.getClass();
                Log.w(nx0.b, e3);
            }
            if (displayCutout != null) {
                if (rect.left == displayCutout.getSafeInsetLeft()) {
                    rect.left = 0;
                }
                if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                    rect.right = displayCutout.getSafeInsetRight() + rect.right;
                }
                if (rect.top == displayCutout.getSafeInsetTop()) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                    rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                }
            }
        }
        return rect;
    }

    @Override // defpackage.kz3
    public float g(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    @Override // defpackage.km4
    public Object h(String str, Provider provider) {
        return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
    }

    @Override // defpackage.r0c
    public boolean j() {
        return false;
    }

    @Override // defpackage.j30
    public void k(jz3 jz3Var, int i, int[] iArr, int[] iArr2) {
        iwc.e(i, iArr, iArr2, false);
    }

    @Override // defpackage.gt4
    public void n(Object obj) {
        ((List) obj).clear();
    }

    @Override // defpackage.g03
    public Object r(v7 v7Var) {
        Object objH = v7Var.h(new l19(fo6.class, Executor.class));
        objH.getClass();
        return c5f.b((Executor) objH);
    }

    @Override // defpackage.j18
    public Object construct() {
        return new ArrayDeque();
    }

    public String toString() {
        switch (this.a) {
            case 9:
                return "Start";
            case 13:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }

    public int u(int i, int i2, int i3, int i4) {
        return 0;
    }

    @Override // defpackage.hh7
    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder gg7Var, boolean z) {
    }

    @Override // defpackage.sd9
    public dd9 i(dd9 dd9Var, g78 g78Var) {
        return dd9Var;
    }
}
