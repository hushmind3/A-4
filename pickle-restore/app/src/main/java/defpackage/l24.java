package defpackage;

import com.stytch.sdk.common.ConstantsKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class l24 {
    public static final List d = at2.k(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(4.0d), Double.valueOf(8.0d), Double.valueOf(15.0d), Double.valueOf(30.0d));
    public final e6 a;
    public final uy b;
    public final zja c = p0f.b(0, 1, null, 5);

    public l24(e6 e6Var, uy uyVar) {
        this.a = e6Var;
        this.b = uyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(String str, mc3 mc3Var) {
        i24 i24Var;
        String string;
        Double dM;
        Object next;
        String strE;
        n24 n24Var;
        Map mapD;
        v96 v96VarH;
        v96 v96VarH2;
        v96 v96VarH3;
        Double dC;
        Double dC2;
        v96 v96VarH4;
        if (mc3Var instanceof i24) {
            i24Var = (i24) mc3Var;
            int i = i24Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                i24Var.c = i - Integer.MIN_VALUE;
            } else {
                i24Var = new i24(this, mc3Var);
            }
        } else {
            i24Var = new i24(this, mc3Var);
        }
        Object objG = i24Var.a;
        int i2 = i24Var.c;
        kotlin.coroutines.Continuation lc3Var = null;
        if (i2 == 0) {
            ac5.d(objG);
            HashMap map = new HashMap();
            if (str != null && str.length() != 0) {
                map.put("language_hint", new u96(str));
            }
            e63 e63Var = new e63(this, map, lc3Var, 16);
            i24Var.c = 1;
            objG = doe.g(6000L, e63Var, i24Var);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objG);
        }
        z5 z5Var = (z5) objG;
        double dMax = 0.0d;
        if (z5Var == null) {
            return new r14(0.0d, true);
        }
        byte[] bArr = z5Var.c;
        int i3 = z5Var.a;
        if (200 > i3 || i3 >= 300) {
            if (we9.a.contains(Integer.valueOf(i3))) {
                String strA = z5Var.b.a("Retry-After");
                if (strA != null && (string = d4b.p0(strA).toString()) != null && (dM = j4b.m(string)) != null) {
                    dMax = Math.max(dM.doubleValue(), 0.0d);
                }
                return new r14(dMax, true);
            }
            if (400 > i3 || i3 >= 500) {
                return new r14(0.0d, false);
            }
            List list = e6.e;
            String str2 = k6f.b(bArr, i3).a;
            return x16.d(str2, "credits_exhausted") ? p14.a : new s14(str2);
        }
        v96.Companion.getClass();
        v96 v96VarC = q96.c(bArr);
        String strE2 = (v96VarC == null || (v96VarH4 = v96VarC.h("session_id")) == null) ? null : v96VarH4.e();
        if (v96VarC != null) {
            v96 v96VarH5 = v96VarC.h("status");
            if (x16.d(v96VarH5 != null ? v96VarH5.e() : null, "ok") && strE2 != null && strE2.length() != 0) {
                v96 v96VarH6 = v96VarC.h("max_seconds");
                int iDoubleValue = (v96VarH6 == null || (dC2 = v96VarH6.c()) == null) ? 600 : (int) dC2.doubleValue();
                v96 v96VarH7 = v96VarC.h("provider");
                String strE3 = v96VarH7 != null ? v96VarH7.e() : null;
                g24.b.getClass();
                Iterator it = g24.f.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((g24) next).a.equals(strE3));
                g24 g24Var = (g24) next;
                g24 g24Var2 = g24.NATIVE;
                if (g24Var == null) {
                    g24Var = g24Var2;
                }
                v96 v96VarH8 = v96VarC.h(ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN);
                if (v96VarH8 == null || (strE = v96VarH8.e()) == null) {
                    strE = "";
                }
                v96 v96VarH9 = v96VarC.h("audio");
                int iDoubleValue2 = (v96VarH9 == null || (v96VarH3 = v96VarH9.h("sample_rate")) == null || (dC = v96VarH3.c()) == null) ? 16000 : (int) dC.doubleValue();
                v96 v96VarH10 = v96VarC.h("connection");
                String strE4 = (v96VarH10 == null || (v96VarH2 = v96VarH10.h("url")) == null) ? null : v96VarH2.e();
                if (g24Var == g24Var2 || strE4 == null || strE4.length() == 0) {
                    n24Var = null;
                } else {
                    HashMap map2 = new HashMap();
                    v96 v96VarH11 = v96VarC.h("connection");
                    if (v96VarH11 == null || (v96VarH = v96VarH11.h("headers")) == null || (mapD = v96VarH.d()) == null) {
                        mapD = wj4.a;
                    }
                    for (Map.Entry entry : mapD.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String strE5 = ((v96) entry.getValue()).e();
                        if (strE5 != null) {
                            map2.put(str3, strE5);
                        }
                    }
                    v96 v96VarH12 = v96VarC.h("connection");
                    n24Var = new n24(strE4, map2, v96VarH12 != null ? v96VarH12.h("first_message") : null);
                }
                g24 g24Var3 = n24Var == null ? g24Var2 : g24Var;
                return new q14(new h24(strE2, g24Var3, Math.max(1, iDoubleValue), g24Var3 == g24Var2 ? "" : strE, Math.max(8000, iDoubleValue2), g24Var3 == g24Var2 ? null : n24Var));
            }
        }
        return new r14(0.0d, false);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x012e  */
    /* JADX WARN: Code duplicated, block: B:33:0x013c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0189  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:54:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:69:0x0206  */
    /* JADX WARN: Code duplicated, block: B:71:0x020a  */
    /* JADX WARN: Code duplicated, block: B:75:0x024d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:93:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x024d -> B:76:0x0251). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:98:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(defpackage.h24 r32, double r33, defpackage.m24 r35, defpackage.mc3 r36) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l24.b(h24, double, m24, mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(double d2, mc3 mc3Var) {
        k24 k24Var;
        if (mc3Var instanceof k24) {
            k24Var = (k24) mc3Var;
            int i = k24Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k24Var.c = i - Integer.MIN_VALUE;
            } else {
                k24Var = new k24(this, mc3Var);
            }
        } else {
            k24Var = new k24(this, mc3Var);
        }
        Object obj = k24Var.a;
        int i2 = k24Var.c;
        kotlin.coroutines.Continuation lc3Var = null;
        if (i2 == 0) {
            ac5.d(obj);
            long jMax = (long) (Math.max(0.0d, d2) * 1000.0d);
            db dbVar = new db(this, lc3Var, 25);
            k24Var.c = 1;
            Object objG = doe.g(jMax, dbVar, k24Var);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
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
