package defpackage;

import com.google.android.libraries.places.internal.zzccw;
import com.google.android.libraries.places.internal.zzccy;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class vld {
    public static final List d;
    public static final vld e;
    public static final vld f;
    public static final vld g;
    public static final vld h;
    public static final vld i;
    public static final vld j;
    public static final vld k;
    public static final vld l;
    public static final vld m;
    public static final mkd n;
    public static final mkd o;
    public final sld a;
    public final String b;
    public final Throwable c;

    static {
        TreeMap treeMap = new TreeMap();
        boolean z = false;
        for (sld sldVar : sld.values()) {
            vld vldVar = (vld) treeMap.put(Integer.valueOf(sldVar.a), new vld(sldVar, null, null));
            if (vldVar != null) {
                String strName = vldVar.a.name();
                String strName2 = sldVar.name();
                in3.j(xf6.j(new StringBuilder(String.valueOf(strName).length() + 34 + String.valueOf(strName2).length()), "Code value duplication between ", strName, " & ", strName2));
                return;
            }
        }
        d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        e = sld.OK.a();
        f = sld.CANCELLED.a();
        g = sld.UNKNOWN.a();
        sld.INVALID_ARGUMENT.a();
        h = sld.DEADLINE_EXCEEDED.a();
        sld.NOT_FOUND.a();
        sld.ALREADY_EXISTS.a();
        i = sld.PERMISSION_DENIED.a();
        sld.UNAUTHENTICATED.a();
        j = sld.RESOURCE_EXHAUSTED.a();
        k = sld.FAILED_PRECONDITION.a();
        sld.ABORTED.a();
        sld.OUT_OF_RANGE.a();
        sld.UNIMPLEMENTED.a();
        l = sld.INTERNAL.a();
        m = sld.UNAVAILABLE.a();
        sld.DATA_LOSS.a();
        tld tldVar = new tld();
        BitSet bitSet = lkd.c;
        n = new mkd("grpc-status", z, tldVar);
        o = new mkd("grpc-message", z, new uld());
    }

    public vld(sld sldVar, String str, Throwable th) {
        this.a = sldVar;
        this.b = str;
        this.c = th;
    }

    public static vld a(int i2) {
        if (i2 >= 0) {
            List list = d;
            if (i2 < list.size()) {
                return (vld) list.get(i2);
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 13);
        sb.append("Unknown code ");
        sb.append(i2);
        return g.e(sb.toString());
    }

    public static vld b(Throwable th) {
        q4f.l(th, "t");
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof zzccw) {
                return ((zzccw) cause).a;
            }
            if (cause instanceof zzccy) {
                return ((zzccy) cause).a;
            }
        }
        return g.d(th);
    }

    public static String c(vld vldVar) {
        String str = vldVar.b;
        sld sldVar = vldVar.a;
        if (str == null) {
            return sldVar.toString();
        }
        String strValueOf = String.valueOf(sldVar);
        return je3.l(new StringBuilder(strValueOf.length() + 2 + str.length()), strValueOf, ": ", str);
    }

    public final vld d(Throwable th) {
        return d0f.k(this.c, th) ? this : new vld(this.a, this.b, th);
    }

    public final vld e(String str) {
        return d0f.k(this.b, str) ? this : new vld(this.a, str, this.c);
    }

    public final vld f(String str) {
        Throwable th = this.c;
        String str2 = this.b;
        sld sldVar = this.a;
        if (str2 == null) {
            return new vld(sldVar, str, th);
        }
        StringBuilder sb = new StringBuilder(str2.length() + 1 + str.length());
        sb.append(str2);
        sb.append('\n');
        sb.append(str);
        return new vld(sldVar, sb.toString(), th);
    }

    public final boolean g() {
        return sld.OK == this.a;
    }

    public final String toString() {
        v20 v20VarD = xre.d(this);
        v20VarD.f(this.a.name(), "code");
        v20VarD.f(this.b, "description");
        Throwable th = this.c;
        Object string = th;
        if (th != null) {
            Object obj = lmb.a;
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        v20VarD.f(string, "cause");
        return v20VarD.toString();
    }
}
