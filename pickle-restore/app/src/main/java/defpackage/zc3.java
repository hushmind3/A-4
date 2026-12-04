package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zc3 {
    public static final s82 A;
    public static final List f = at2.k(2, 4, 3);
    public static final List g = at2.k(2, 3);
    public static final List h = at2.k(2, 6, 4, 5);
    public static final List i = at2.j(3);
    public static final List j = at2.j(3);
    public static final List k = at2.k(4, 5);
    public static final List l = at2.k(2, 4, 3);
    public static final List m = at2.k(2, 3);
    public static final Map n;
    public static final Map o;
    public static final Map p;
    public static final Map q;
    public static final yy2 r;
    public static final List s;
    public static final List t;
    public static final List u;
    public static final Map v;
    public static final Map w;
    public static final Map x;
    public static final Map y;
    public static final Map z;
    public final pe5 a;
    public final le1 b;
    public final xe5 c;
    public final hr6 d;
    public yy2 e;

    static {
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
        Map mapSingletonMap = Collections.singletonMap(key, 1);
        mapSingletonMap.getClass();
        n = mapSingletonMap;
        Map mapSingletonMap2 = Collections.singletonMap(key, 2);
        mapSingletonMap2.getClass();
        o = mapSingletonMap2;
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER;
        Map mapSingletonMap3 = Collections.singletonMap(key2, 1);
        mapSingletonMap3.getClass();
        p = mapSingletonMap3;
        q = bb7.j(new vb8(key, 1), new vb8(key2, 1));
        r = n.a(new fe9(4, null));
        s = at2.k(0, 1, 2, 4);
        List listK = at2.k(0, 3, 1, 2, 6);
        t = listK;
        u = at2.k(0, 1, 2);
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_LOCK;
        Boolean bool = Boolean.TRUE;
        Map mapSingletonMap4 = Collections.singletonMap(key3, bool);
        mapSingletonMap4.getClass();
        v = mapSingletonMap4;
        w = bb7.j(new vb8(key, 2), new vb8(key3, bool));
        Map mapSingletonMap5 = Collections.singletonMap(key3, Boolean.FALSE);
        mapSingletonMap5.getClass();
        x = mapSingletonMap5;
        Map mapSingletonMap6 = Collections.singletonMap(key2, 2);
        mapSingletonMap6.getClass();
        y = mapSingletonMap6;
        z = bb7.j(new vb8(key, 2), new vb8(key2, 2));
        Map mapSingletonMap7 = Collections.singletonMap(CaptureResult.CONTROL_AF_STATE, listK);
        mapSingletonMap7.getClass();
        A = new s82(2, mapSingletonMap7);
    }

    public zc3(pe5 pe5Var, le1 le1Var, xe5 xe5Var, hr6 hr6Var) {
        pe5Var.getClass();
        le1Var.getClass();
        xe5Var.getClass();
        hr6Var.getClass();
        this.a = pe5Var;
        this.b = le1Var;
        this.c = xe5Var;
        this.d = hr6Var;
    }

    public static yy2 b(zc3 zc3Var, pd pdVar, zf zfVar, wk0 wk0Var, py4 py4Var, List list, List list2, List list3, int i2) {
        zf zfVar2 = (i2 & 2) != 0 ? null : zfVar;
        wk0 wk0Var2 = (i2 & 4) != 0 ? null : wk0Var;
        py4 py4Var2 = (i2 & 8) != 0 ? null : py4Var;
        List list4 = (i2 & 16) != 0 ? null : list;
        List list5 = (i2 & 32) != 0 ? null : list2;
        List list6 = (i2 & 64) != 0 ? null : list3;
        if (zc3Var.a.c.f() == null) {
            xe5.b(zc3Var.c, pdVar, zfVar2, wk0Var2, py4Var2, list4, list5, list6, null, null, null, 896);
            zc3Var.a.f(zc3Var.c.a());
            return r;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (pdVar != null) {
            int i3 = pdVar.a;
            CaptureResult.Key key = CaptureResult.CONTROL_AE_MODE;
            key.getClass();
        }
        if (zfVar2 != null) {
            int i4 = zfVar2.a;
            CaptureResult.Key key2 = CaptureResult.CONTROL_AF_MODE;
            key2.getClass();
        }
        if (wk0Var2 != null) {
            int i5 = wk0Var2.a;
            CaptureResult.Key key3 = CaptureResult.CONTROL_AWB_MODE;
            key3.getClass();
        }
        if (py4Var2 != null) {
            int i6 = py4Var2.a;
            CaptureResult.Key key4 = CaptureResult.FLASH_MODE;
            key4.getClass();
        }
        ge9 ge9Var = new ge9(bb7.s(linkedHashMap));
        hr6 hr6Var = zc3Var.d;
        hr6Var.getClass();
        hr6Var.a.add(ge9Var);
        xe5.b(zc3Var.c, pdVar, zfVar2, wk0Var2, py4Var2, list4, list5, list6, null, null, null, 896);
        zc3Var.a.f(zc3Var.c.a());
        yy2 yy2Var = ge9Var.d;
        synchronized (zc3Var) {
            try {
                Log.d("CXCP", "Controller3A#update3A: cancelling previous request " + zc3Var.e);
                yy2 yy2Var2 = zc3Var.e;
                if (yy2Var2 != null) {
                    yy2Var2.cancel(w4f.a("A newer call for 3A state update initiated.", null));
                }
                zc3Var.e = yy2Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return yy2Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01da  */
    /* JADX WARN: Code duplicated, block: B:106:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:123:0x0229 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x022a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0291  */
    /* JADX WARN: Code duplicated, block: B:139:0x0294  */
    /* JADX WARN: Code duplicated, block: B:141:0x029a  */
    /* JADX WARN: Code duplicated, block: B:142:0x029d  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:147:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:148:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:151:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02de  */
    /* JADX WARN: Code duplicated, block: B:166:0x0331  */
    /* JADX WARN: Code duplicated, block: B:168:0x0334  */
    /* JADX WARN: Code duplicated, block: B:170:0x0338 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x033a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0365  */
    /* JADX WARN: Code duplicated, block: B:176:0x0374  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:67:0x011c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:74:0x012d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0137  */
    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    /* JADX WARN: Code duplicated, block: B:81:0x0152  */
    /* JADX WARN: Code duplicated, block: B:84:0x016c  */
    /* JADX WARN: Code duplicated, block: B:85:0x016e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x017a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0181  */
    /* JADX WARN: Code duplicated, block: B:96:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:99:0x018a  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d0, code lost:
    
        if (r9.e(defpackage.zc3.o) == false) goto L25;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:165:0x02de, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:99:0x018a, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List r45, java.util.List r46, java.util.List r47, defpackage.o27 r48, defpackage.o27 r49, defpackage.o27 r50, defpackage.pd r51, kotlin.jvm.functions.Function1 r52, int r53, java.lang.Long r54, java.lang.Long r55, defpackage.mc3 r56) {
        /*
            Method dump skipped, instruction units count: 980
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc3.a(java.util.List, java.util.List, java.util.List, o27, o27, o27, pd, kotlin.jvm.functions.Function1, int, java.lang.Long, java.lang.Long, mc3):java.lang.Object");
    }
}
