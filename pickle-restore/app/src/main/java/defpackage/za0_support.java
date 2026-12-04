package defpackage;

import java.util.*;

public final class za0_support {
    public static void a(za0 host, String str, String str2, ArrayList arrayList) {
        rz rzVar;
        str.getClass();
        la0 la0Var = new la0(str, str2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str3 = (String) obj;
            cb0 cb0Var = (cb0) host.s.get(str3);
            kotlin.coroutines.Continuation<Object> lc3Var = null;
            ma0 ma0Var = ma0.a;
            HashMap hashMap = host.r;
            HashMap hashMap2 = host.B;
            if (cb0Var == null) {
                String str4 = (String) host.F.remove(str3);
                String str5 = str4 != null ? str4 : "attachment_upload_failed";
                hashMap2.put(str3, la0Var);
                hashMap.put(str3, ma0Var);
                f(la0Var, str3, null, str5);
            } else {
                host.A.remove(str3);
                hashMap2.put(str3, la0Var);
                boolean remove = host.y.remove(str3);
                boolean remove2 = host.z.remove(str3);
                if ((remove || remove2) && (rzVar = host.g) != null) {
                    qce.f(host.a, null, null, new ta0(rzVar, str3, lc3Var, i), 3);
                }
                ra0 ra0Var = (ra0) hashMap.get(str3);
                if (ra0Var instanceof oa0) {
                    f(la0Var, str3, ((oa0) ra0Var).a, "attachment_upload_failed");
                } else if (x16.d(ra0Var, ma0Var) || ra0Var == null) {
                    h(cb0Var, false);
                } else if (!ra0Var.equals(na0.a) && !ra0Var.equals(pa0.a) && !ra0Var.equals(qa0.a)) {
                    d21.g();
                    return;
                }
            }
        }
    }
}
