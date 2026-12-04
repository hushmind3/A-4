package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jo2 implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jo2(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:132:0x03ff  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        Typeface typeface;
        int i = this.a;
        float f = 0.0f;
        wj4 wj4Var = wj4.a;
        int i2 = 12;
        dl7 dl7Var = dl7.b;
        aj5 aj5Var = h23.a;
        nd2 nd2VarE = null;
        kxb kxbVar = kxb.a;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (i) {
            case 0:
                fc0 fc0Var = (fc0) obj5;
                pa2 pa2Var = (pa2) obj4;
                ht1 ht1Var = (ht1) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ht1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((f95) composer).g(ht1Var) : ((f95) composer).i(ht1Var) ? 4 : 2;
                }
                f95 f95Var = (f95) composer;
                if (f95Var.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean z = ht1Var instanceof ft1;
                    wo7 wo7Var = tb3.a;
                    if (z) {
                        f95Var.e0(-1025041136);
                        b8d.e(((ft1) ht1Var).a, null, doa.c, wo7Var, null, f95Var, 25008, 232);
                        f95Var.q(false);
                    } else {
                        f95Var.e0(-1711382467);
                        Bitmap bitmapK = fc0Var.k(pa2Var);
                        if (bitmapK != null) {
                            f95Var.e0(-1711281934);
                            b8d.e(new bn(bitmapK), null, doa.c, wo7Var, null, f95Var, 25008, 232);
                            f95Var.q(false);
                        } else {
                            f95Var.e0(-1711126438);
                            jw4 jw4Var = doa.c;
                            androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
                            sx0.a(fzc.d(jw4Var, rdc.b(gt2.c(0.08f, gt2.b), gt2.c(0.12f, gt2.e)), hxe.a), f95Var, 0);
                            f95Var.q(false);
                        }
                        f95Var.q(false);
                    }
                } else {
                    f95Var.Y();
                }
                return kxbVar;
            case 1:
                mv8 mv8Var = (mv8) obj5;
                pv8 pv8Var = (pv8) obj4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var2 = (f95) composer2;
                if (f95Var2.V(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    jw4 jw4Var2 = doa.c;
                    bd7 bd7VarC = sx0.c(aj5.b, false);
                    int iHashCode = Long.hashCode(f95Var2.T);
                    qh8 qh8VarM = f95Var2.m();
                    Modifier modifierF = sxe.f(f95Var2, jw4Var2);
                    b23.r.getClass();
                    u33 u33Var = a23.b;
                    f95Var2.i0();
                    if (f95Var2.S) {
                        f95Var2.l(u33Var);
                    } else {
                        f95Var2.r0();
                    }
                    gre.f(a23.f, f95Var2, bd7VarC);
                    gre.f(a23.e, f95Var2, qh8VarM);
                    gre.f(a23.g, f95Var2, Integer.valueOf(iHashCode));
                    gre.e(f95Var2, a23.h);
                    gre.f(a23.d, f95Var2, modifierF);
                    Bitmap bitmap = mv8Var.b;
                    boolean z2 = mv8Var.c;
                    boolean zI = f95Var2.i(pv8Var);
                    Object objS = f95Var2.S();
                    if (zI || objS == aj5Var) {
                        objS = new yi9(pv8Var, 1);
                        f95Var2.o0(objS);
                    }
                    kotlin.jvm.functions.Function0<Object> b75Var = (kotlin.jvm.functions.Function0<Object>) objS;
                    boolean zI2 = f95Var2.i(pv8Var);
                    Object objS2 = f95Var2.S();
                    if (zI2 || objS2 == aj5Var) {
                        objS2 = new im7(pv8Var, 23);
                        f95Var2.o0(objS2);
                    }
                    rre.e(bitmap, z2, b75Var, (Function1) objS2, f95Var2, 0);
                    f95Var2.q(true);
                } else {
                    f95Var2.Y();
                }
                return kxbVar;
            case 2:
                t0f.b((Function1) obj5, obj4, (kotlin.coroutines.CoroutineContext) obj3);
                return kxbVar;
            case 3:
                sl1 sl1Var = (sl1) obj5;
                androidx.compose.runtime.MutableState<Object> lr7Var2 = sl1Var.g;
                dq7 dq7Var = sl1Var.s;
                dq7 dq7Var2 = sl1Var.r;
                String str2 = (String) obj4;
                dd7 dd7Var = (dd7) obj;
                xc7 xc7Var = (xc7) obj2;
                fa3 fa3Var = (fa3) obj3;
                dd7Var.getClass();
                xc7Var.getClass();
                boolean zC = fa3.c(fa3Var.a);
                long j = fa3Var.a;
                if (!zC) {
                    zk8 zk8VarX = xc7Var.x(j);
                    return dd7Var.w(zk8VarX.a, zk8VarX.b, wj4Var, new e2(zk8VarX, 5));
                }
                int iG = fa3.g(j);
                int iIntValue3 = ((Number) sl1Var.m.invoke(dd7Var)).intValue();
                sl1Var.p = iG;
                sl1Var.q = iIntValue3;
                if (((era) dq7Var2).k() < 0) {
                    ((era) dq7Var2).m(iG);
                    ((era) dq7Var).m(iIntValue3);
                } else if ((iG != ((era) dq7Var2).k() || iIntValue3 != ((era) dq7Var).k()) && !((Boolean) ((jra) lr7Var2).getValue()).booleanValue()) {
                    ((jra) lr7Var2).setValue(Boolean.TRUE);
                }
                int iC = sl1Var.c(str2);
                return dd7Var.w(fa3.h(j), fa3.g(j), wj4Var, new e2(xc7Var.x(ha3.a(0, fa3.h(j), 0, Math.max((iC >= 0 ? sl1Var.g(iC) ? ((era) dq7Var2).k() : sl1Var.p : fa3.g(j)) - sl1Var.d(str2, dd7Var), 0))), 6));
            case 4:
                o14 o14Var = (o14) obj5;
                androidx.compose.runtime.MutableState<Object> lr7Var3 = (androidx.compose.runtime.MutableState<Object>) obj4;
                Composer composer3 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var3 = (f95) composer3;
                if (f95Var3.V(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    yke.a(o14Var.f, ((l14) lr7Var3.getValue()) == l14.d, doa.d(dl7Var, 1.0f), f95Var3, 384);
                } else {
                    f95Var3.Y();
                }
                return kxbVar;
            case 5:
                androidx.compose.runtime.MutableState<Object> lr7Var4 = (androidx.compose.runtime.MutableState<Object>) obj5;
                p03 p03Var = (p03) obj4;
                Composer composer4 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var4 = (f95) composer4;
                if (f95Var4.V(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    bg2 bg2Var = (bg2) lr7Var4.getValue();
                    if (bg2Var == null) {
                        f95Var4.e0(-229646725);
                    } else {
                        f95Var4.e0(-229646724);
                        p03Var.invoke(bg2Var, f95Var4, 0);
                    }
                    f95Var4.q(false);
                } else {
                    f95Var4.Y();
                }
                return kxbVar;
            case 6:
                ti2 ti2Var = (ti2) obj5;
                dy5 dy5Var = (dy5) obj4;
                g02 g02Var = dy5Var.b;
                String str3 = (String) obj;
                List list = (List) obj2;
                pa2 pa2Var2 = (pa2) zs2.K(((Integer) obj3).intValue(), list);
                if (pa2Var2 != null) {
                    List list2 = g02Var.e().c;
                    List listJ = at2.j(new vb8(str3, list));
                    List<cz1> list3 = dy5Var.a.g().e;
                    ArrayList arrayList = new ArrayList();
                    for (cz1 cz1Var : list3) {
                        LinkedHashMap linkedHashMap = az1.a;
                        cz1Var.getClass();
                        List listJ2 = at2.j(new vb8(cz1Var.a, cz1Var.k));
                        List<dt1> listC = az1.c(cz1Var);
                        ArrayList arrayList2 = new ArrayList(at2.e(listC, 10));
                        for (dt1 dt1Var : listC) {
                            arrayList2.add(new vb8(dt1Var.a, dt1Var.b));
                        }
                        et2.v(arrayList, zs2.X(listJ2, arrayList2));
                    }
                    nd2VarE = wme.e(list2, pa2Var2, zs2.X(listJ, arrayList));
                }
                if (nd2VarE != null) {
                    ti2Var.i();
                    g02Var.c();
                    ti2Var.u(nd2VarE);
                }
                return kxbVar;
            case 7:
                String str4 = (String) obj5;
                mlb mlbVar = (mlb) obj4;
                kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = (kotlin.jvm.functions.Function2<Object, Object, Object>) obj;
                Composer composer5 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                q75Var.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((f95) composer5).i(q75Var) ? 4 : 2;
                }
                f95 f95Var5 = (f95) composer5;
                if (f95Var5.V(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    bd7 bd7VarC2 = sx0.c(aj5.e, false);
                    int iHashCode2 = Long.hashCode(f95Var5.T);
                    qh8 qh8VarM2 = f95Var5.m();
                    Modifier modifierF2 = sxe.f(f95Var5, dl7Var);
                    b23.r.getClass();
                    u33 u33Var2 = a23.b;
                    f95Var5.i0();
                    if (f95Var5.S) {
                        f95Var5.l(u33Var2);
                    } else {
                        f95Var5.r0();
                    }
                    gre.f(a23.f, f95Var5, bd7VarC2);
                    gre.f(a23.e, f95Var5, qh8VarM2);
                    gre.f(a23.g, f95Var5, Integer.valueOf(iHashCode2));
                    gre.e(f95Var5, a23.h);
                    gre.f(a23.d, f95Var5, modifierF2);
                    if (str4.length() == 0) {
                        f95Var5.e0(-2065192607);
                        pca.b("Add your own", null, mlbVar, null, 0, false, 1, 0, null, f95Var5, 1572870, 954);
                    } else {
                        f95Var5.e0(403602051);
                    }
                    f95Var5.q(false);
                    q75Var.invoke(f95Var5, Integer.valueOf(iIntValue6 & 14));
                    f95Var5.q(true);
                } else {
                    f95Var5.Y();
                }
                return kxbVar;
            case 8:
                c53 c53Var = (c53) obj5;
                gz1 gz1Var = (gz1) obj4;
                String str5 = (String) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                String str6 = (String) obj3;
                str5.getClass();
                str6.getClass();
                c53Var.getClass();
                o10 o10Var = c53Var.a;
                q92 q92Var = o10Var.r0.d;
                if (q92Var != null && (str = gz1Var.g().b) != null) {
                    qce.f(o10Var.c, null, null, new m63(q92Var, str, str5, iIntValue7, str6, System.currentTimeMillis() / 1000.0d, o10Var.s0, null), 3);
                }
                return kxbVar;
            case 9:
                Function1 function1 = (Function1) obj5;
                ac3 ac3Var = (ac3) obj4;
                Composer composer6 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                f95 f95Var6 = (f95) composer6;
                if (f95Var6.V(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    Object objS3 = f95Var6.S();
                    if (objS3 == aj5Var) {
                        objS3 = new bc3();
                        f95Var6.o0(objS3);
                    }
                    bc3 bc3Var = (bc3) objS3;
                    bc3Var.a.clear();
                    function1.invoke(bc3Var);
                    bc3Var.a(ac3Var, f95Var6, 0);
                } else {
                    f95Var6.Y();
                }
                return kxbVar;
            case 10:
                l0b l0bVar = (l0b) obj5;
                wg wgVar = (wg) obj4;
                tk9 tk9Var = (tk9) obj;
                Composer composer7 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                tk9Var.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((f95) composer7).g(tk9Var) ? 4 : 2;
                }
                f95 f95Var7 = (f95) composer7;
                if (f95Var7.V(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    String str7 = l0bVar.a;
                    if (str7 == null) {
                        str7 = "";
                    }
                    pca.b(str7, ml3.c(tk9Var.a(dl7Var, 1.0f, true), 0.7f), ev0.G(wgVar, 17.0d, 0.0d, gt2.e, 0.0d, 0, f95Var7, 3128, 26), null, 0, false, 0, 0, null, f95Var7, 0, 1016);
                } else {
                    f95Var7.Y();
                }
                return kxbVar;
            case 11:
                nb8 nb8Var = (nb8) obj5;
                ig6 ig6Var = (ig6) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                float fFloatValue3 = ((Float) obj3).floatValue();
                boolean zB = c2f.b(nb8Var, fFloatValue);
                if (nb8Var.l().e != n78.a && ig6Var != ig6.a) {
                    zB = !zB;
                }
                int i3 = nb8Var.l().b;
                float fA = i3 == 0 ? 0.0f : c2f.a(nb8Var) / i3;
                float f2 = fA - ((int) fA);
                char c = Math.abs(fFloatValue) >= nb8Var.n.k0(400.0f) ? fFloatValue > 0.0f ? (char) 1 : (char) 2 : (char) 0;
                if (c == 0) {
                    if (Math.abs(f2) <= 0.5f) {
                        float fAbs = Math.abs(fA);
                        jz3 jz3Var = nb8Var.n;
                        ob8 ob8Var = pb8.a;
                        if (fAbs < Math.abs(Math.min(jz3Var.k0(56.0f), nb8Var.n() / 2.0f) / nb8Var.n()) ? Math.abs(fFloatValue2) >= Math.abs(fFloatValue3) : !zB) {
                            f = fFloatValue3;
                        } else {
                            f = fFloatValue2;
                        }
                    } else if (zB) {
                        f = fFloatValue3;
                    } else {
                        f = fFloatValue2;
                    }
                } else if (c == 1) {
                    f = fFloatValue3;
                } else if (c == 2) {
                    f = fFloatValue2;
                }
                return Float.valueOf(f);
            case 12:
                Bitmap bitmap2 = (Bitmap) obj5;
                qv8 qv8Var = (qv8) obj4;
                fy0 fy0Var = (fy0) obj;
                Composer composer8 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                fy0Var.getClass();
                long j2 = fy0Var.b;
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= ((f95) composer8).g(fy0Var) ? 4 : 2;
                }
                f95 f95Var8 = (f95) composer8;
                if (f95Var8.V(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    float fC = ((jz3) f95Var8.k(w33.h)).c();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fa3.g(j2))) & 4294967295L) | (((long) Float.floatToRawIntBits(fa3.h(j2))) << 32);
                    int i4 = (int) (jFloatToRawIntBits >> 32);
                    int i5 = (int) (jFloatToRawIntBits & 4294967295L);
                    float fMax = Math.max(0.0f, Math.min(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5)) - (106.0f * fC));
                    if (Float.intBitsToFloat(i4) <= 0.0f || Float.intBitsToFloat(i5) <= 0.0f || fMax <= 0.0f) {
                        f95Var8.e0(-464171378);
                        f95Var8.q(false);
                        qv8Var.a = null;
                    } else {
                        f95Var8.e0(-464265308);
                        rre.d(bitmap2, qv8Var, jFloatToRawIntBits, fMax, fC, f95Var8, 0);
                        f95Var8.q(false);
                    }
                } else {
                    f95Var8.Y();
                }
                return kxbVar;
            case 13:
                q48 q48Var = (q48) obj5;
                o10 o10Var2 = (o10) obj4;
                Composer composer9 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var9 = (f95) composer9;
                if (!f95Var9.V(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    f95Var9.Y();
                } else if (q48Var != null) {
                    f95Var9.e0(1868840154);
                    LinkedHashMap linkedHashMap2 = o10.X1;
                    bk9.l(o10Var2, f95Var9, 8);
                    bk9.k(o10Var2, f95Var9, 8);
                    f95Var9.c0(1999951859, q48Var);
                    Map map = q48.z;
                    w48.b(q48Var, o10Var2, f95Var9, 72);
                    f95Var9.q(false);
                    f95Var9.q(false);
                } else {
                    f95Var9.e0(1869033315);
                    f95Var9.q(false);
                }
                return kxbVar;
            case 14:
                v20 v20Var = (v20) obj5;
                r0b r0bVar = (r0b) obj4;
                Composer composer10 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var10 = (f95) composer10;
                if (f95Var10.V(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    en7 en7Var = (en7) ((sv2) r0bVar.getValue()).c.a.get("press-scale");
                    boolean zI3 = f95Var10.i(v20Var);
                    Object objS4 = f95Var10.S();
                    if (zI3 || objS4 == aj5Var) {
                        objS4 = new aj9(v20Var, true ? 1 : 0);
                        f95Var10.o0(objS4);
                    }
                    wge.a(en7Var, (Function1) objS4, f95Var10, 0);
                } else {
                    f95Var10.Y();
                }
                return kxbVar;
            case 15:
                kotlin.jvm.functions.Function0<Object> b75Var2 = (kotlin.jvm.functions.Function0<Object>) obj5;
                Function1 function2 = (Function1) obj4;
                ((Integer) obj3).getClass();
                f95 f95Var11 = (f95) ((Composer) obj2);
                f95Var11.e0(759876635);
                Object objS5 = f95Var11.S();
                Object obj6 = objS5;
                if (objS5 == aj5Var) {
                    xz3 xz3VarB = lra.b(b75Var2);
                    f95Var11.o0(xz3VarB);
                    obj6 = xz3VarB;
                }
                r0b r0bVar2 = (r0b) obj6;
                Object objS6 = f95Var11.S();
                Object obj7 = objS6;
                if (objS6 == aj5Var) {
                    b28 b28Var = (b28) r0bVar2.getValue();
                    long j3 = b28Var.a;
                    ur urVar = new ur(b28Var, waa.b, new b28(waa.c), 8);
                    f95Var11.o0(urVar);
                    obj7 = urVar;
                }
                ur urVar2 = (ur) obj7;
                boolean zI4 = f95Var11.i(urVar2);
                Object objS7 = f95Var11.S();
                Object obj8 = objS7;
                if (zI4 || objS7 == aj5Var) {
                    v09 v09Var = new v09((Object) r0bVar2, (Object) urVar2, (kotlin.coroutines.Continuation<Object>) (false ? 1 : 0), 13);
                    f95Var11.o0(v09Var);
                    obj8 = v09Var;
                }
                jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) obj8, f95Var11, kxbVar);
                cu cuVar = urVar2.c;
                boolean zG = f95Var11.g(cuVar);
                Object objS8 = f95Var11.S();
                if (zG || objS8 == aj5Var) {
                    objS8 = new px1(cuVar, 12);
                    f95Var11.o0(objS8);
                }
                Modifier modifier = (Modifier) function2.invoke((kotlin.jvm.functions.Function0<Object>) objS8);
                f95Var11.q(false);
                return modifier;
            case 16:
                hxb hxbVar = (hxb) obj4;
                dd7 dd7Var2 = (dd7) obj;
                xc7 xc7Var2 = (xc7) obj2;
                fa3 fa3Var2 = (fa3) obj3;
                dd7Var2.getClass();
                xc7Var2.getClass();
                int iA = (((((int) (((xl6) ((zdc) obj5)).a() & 4294967295L)) - hxbVar.a(dd7Var2)) - hxbVar.c(dd7Var2)) - dd7Var2.z0(10.0f)) - dd7Var2.z0(pka.a);
                long j4 = fa3Var2.a;
                zk8 zk8VarX2 = xc7Var2.x(fa3.a(j4, 0, 0, 0, h6f.c(iA, fa3.i(j4), fa3.g(fa3Var2.a)), 7));
                return dd7Var2.w(zk8VarX2.a, zk8VarX2.b, wj4Var, new e2(zk8VarX2, 25));
            case 17:
                Spannable spannable = (Spannable) obj5;
                eo eoVar = (eo) obj4;
                ywa ywaVar = (ywa) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                int iIntValue14 = ((Integer) obj3).intValue();
                l25 l25Var = ywaVar.f;
                m35 m35Var = ywaVar.c;
                if (m35Var == null) {
                    m35Var = m35.f;
                }
                i35 i35Var = ywaVar.d;
                int i6 = i35Var != null ? i35Var.a : 0;
                j35 j35Var = ywaVar.e;
                int i7 = j35Var != null ? j35Var.a : 65535;
                fo foVar = (fo) eoVar.b;
                vub vubVarB = ((m25) foVar.e).b(l25Var, m35Var, i6, i7);
                if (vubVarB instanceof uub) {
                    Object obj9 = ((uub) vubVarB).a;
                    obj9.getClass();
                    typeface = (Typeface) obj9;
                } else {
                    tz9 tz9Var = new tz9(vubVarB, foVar.Z);
                    foVar.Z = tz9Var;
                    Object obj10 = tz9Var.d;
                    obj10.getClass();
                    typeface = (Typeface) obj10;
                }
                spannable.setSpan(new o25(typeface, 1), iIntValue13, iIntValue14, 33);
                return kxbVar;
            default:
                g80 g80Var = (g80) obj5;
                eq7 eq7Var = (eq7) obj4;
                ((Integer) obj3).getClass();
                f95 f95Var12 = (f95) ((Composer) obj2);
                f95Var12.e0(-102778667);
                Object objS9 = f95Var12.S();
                Object obj11 = objS9;
                if (objS9 == aj5Var) {
                    kotlinx.coroutines.CoroutineScope ye3VarK = jee.k(f95Var12);
                    f95Var12.o0(ye3VarK);
                    obj11 = ye3VarK;
                }
                kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) obj11;
                Object objS10 = f95Var12.S();
                Object obj12 = objS10;
                if (objS10 == aj5Var) {
                    androidx.compose.runtime.MutableState<Object> lr7VarF = j.f(null);
                    f95Var12.o0(lr7VarF);
                    obj12 = lr7VarF;
                }
                androidx.compose.runtime.MutableState<Object> lr7Var5 = (androidx.compose.runtime.MutableState<Object>) obj12;
                androidx.compose.runtime.MutableState<Object> lr7VarG = j.g(g80Var, f95Var12);
                boolean zG2 = f95Var12.g(eq7Var);
                Object objS11 = f95Var12.S();
                Object obj13 = objS11;
                if (zG2 || objS11 == aj5Var) {
                    v4b v4bVar = new v4b(i2, lr7Var5, eq7Var);
                    f95Var12.o0(v4bVar);
                    obj13 = v4bVar;
                }
                jee.c(eq7Var, (Function1) obj13, f95Var12);
                boolean zI5 = f95Var12.i(ye3Var) | f95Var12.g(eq7Var) | f95Var12.g(lr7VarG);
                Object objS12 = f95Var12.S();
                Object obj14 = objS12;
                if (zI5 || objS12 == aj5Var) {
                    fpa fpaVar = new fpa(ye3Var, lr7Var5, eq7Var, lr7VarG);
                    f95Var12.o0(fpaVar);
                    obj14 = fpaVar;
                }
                Modifier modifierA = j9b.a(dl7Var, eq7Var, (PointerInputEventHandler) obj14);
                f95Var12.q(false);
                return modifierA;
        }
    }
}
