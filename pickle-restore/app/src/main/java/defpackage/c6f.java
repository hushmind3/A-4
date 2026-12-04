package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c6f {
    public static SharedPreferences a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static final int b(String str) {
        int iM;
        char c = File.separatorChar;
        int iM2 = d4b.M(str, c, 0, 4);
        if (iM2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iM = d4b.M(str, c, 2, 4)) < 0) {
                return 1;
            }
            int iM3 = d4b.M(str, c, iM + 1, 4);
            return iM3 >= 0 ? iM3 + 1 : str.length();
        }
        if (iM2 > 0 && str.charAt(iM2 - 1) == ':') {
            return iM2 + 1;
        }
        if (iM2 == -1 && d4b.J(str, ':')) {
            return str.length();
        }
        return 0;
    }

    public static final ov4 e(File file) {
        List list;
        String path = file.getPath();
        path.getClass();
        int iB = b(path);
        String strSubstring = path.substring(0, iB);
        String strSubstring2 = path.substring(iB);
        if (strSubstring2.length() == 0) {
            list = vj4.a;
        } else {
            List listC0 = d4b.c0(strSubstring2, new char[]{File.separatorChar}, 6);
            ArrayList arrayList = new ArrayList(at2.e(listC0, 10));
            Iterator it = listC0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new ov4(new File(strSubstring), list);
    }

    public static final f2d f(Context context, int i) {
        e2d e2dVarU = f2d.u();
        boolean zE = d5f.e(context, i, d5f.a);
        e2dVarU.i();
        ((f2d) e2dVarU.b).v(zE);
        boolean zE2 = d5f.e(context, i, d5f.b);
        e2dVarU.i();
        ((f2d) e2dVarU.b).w(zE2);
        boolean z = true;
        if (!d5f.e(context, i, d5f.d) && !d5f.e(context, i, d5f.c)) {
            z = false;
        }
        e2dVarU.i();
        ((f2d) e2dVarU.b).x(z);
        boolean zE3 = d5f.e(context, i, d5f.e);
        e2dVarU.i();
        ((f2d) e2dVarU.b).y(zE3);
        boolean zE4 = d5f.e(context, i, d5f.f);
        e2dVarU.i();
        ((f2d) e2dVarU.b).z(zE4);
        return (f2d) e2dVarU.d();
    }

    public be4 c(be4 be4Var, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || be4Var.i()) {
            return be4Var.a.m();
        }
        be4 be4VarD = d(be4Var, bigInteger.abs());
        if (iSignum <= 0) {
            be4VarD = be4VarD.k();
        }
        j3f.a(be4VarD);
        return be4VarD;
    }

    public abstract be4 d(be4 be4Var, BigInteger bigInteger);
}
