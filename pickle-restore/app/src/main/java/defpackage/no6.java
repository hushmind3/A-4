package defpackage;

import com.linecorp.linesdk.LineApiError;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class no6 {
    public static final no6 d = new no6(oo6.a, null, LineApiError.d);
    public final oo6 a;
    public final Object b;
    public final LineApiError c;

    public no6(oo6 oo6Var, Object obj, LineApiError lineApiError) {
        this.a = oo6Var;
        this.b = obj;
        this.c = lineApiError;
    }

    public static no6 a(oo6 oo6Var, LineApiError lineApiError) {
        return new no6(oo6Var, null, lineApiError);
    }

    public static no6 b(Object obj) {
        return obj == null ? d : new no6(oo6.a, obj, LineApiError.d);
    }

    public final Object c() {
        Object obj = this.b;
        if (obj != null) {
            return obj;
        }
        zq9.j("response data is null. Please check result by isSuccess before.");
        return null;
    }

    public final boolean d() {
        return this.a == oo6.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || no6.class != obj.getClass()) {
            return false;
        }
        no6 no6Var = (no6) obj;
        if (this.a != no6Var.a) {
            return false;
        }
        Object obj2 = no6Var.b;
        Object obj3 = this.b;
        if (obj3 != null) {
            if (!obj3.equals(obj2)) {
                return false;
            }
        } else if (obj2 != null) {
            return false;
        }
        return this.c.equals(no6Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Object obj = this.b;
        return this.c.hashCode() + ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LineApiResponse{errorData=" + this.c + ", responseCode=" + this.a + ", responseData=" + this.b + '}';
    }
}
