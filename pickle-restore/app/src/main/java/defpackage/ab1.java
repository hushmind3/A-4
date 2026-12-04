package defpackage;

import android.os.Build;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ab1 {
    public static final Map c;
    public static final Map d;
    public final za1 a;
    public final s3b b;

    static {
        Map mapSingletonMap = Collections.singletonMap("Google", g40.T(new String[]{"oriole", "raven", "bluejay", "panther", "cheetah", "lynx"}));
        mapSingletonMap.getClass();
        c = mapSingletonMap;
        d = bb7.j(new vb8("google", g40.T(new String[]{"pixel 4", "pixel 4 xl"})), new vb8("samsung", pia.h("sm-g770f")));
    }

    public ab1(za1 za1Var, s3b s3bVar) {
        za1Var.getClass();
        s3bVar.getClass();
        this.a = za1Var;
        this.b = s3bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public final boolean a(String str) {
        boolean z;
        str.getClass();
        this.b.getClass();
        if (Build.VERSION.SDK_INT <= 32) {
            ke1 ke1Var = le1.o;
            le1 le1VarA = this.a.a(str);
            ke1Var.getClass();
            if (ke1.c(le1VarA)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z || ("motorola".equalsIgnoreCase(Build.BRAND) && "moto e20".equalsIgnoreCase(Build.MODEL) && str.equals("1"));
    }
}
