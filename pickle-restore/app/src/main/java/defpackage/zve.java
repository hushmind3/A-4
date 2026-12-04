package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zve {
    public final String a;
    public final String b;
    public final List c;
    public final int d;

    public zve(List list, int i, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.d = i;
        this.c = list;
    }

    public final m5f a() {
        m5f m5fVar = new m5f(9);
        m5fVar.c = this.a;
        m5fVar.d = this.b;
        m5fVar.b = this.d;
        m5fVar.e = this.c;
        return m5fVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zve) {
            zve zveVar = (zve) obj;
            if (this.a.equals(zveVar.a)) {
                String str = zveVar.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    int i = zveVar.d;
                    int i2 = this.d;
                    if (i2 != 0 ? i2 == i : i == 0) {
                        List list = zveVar.c;
                        List list2 = this.c;
                        if (list2 != null ? list2.equals(list) : list == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        String str = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        int i = this.d;
        if (i == 0) {
            i = 0;
        }
        int i2 = iHashCode2 ^ i;
        List list = this.c;
        return ((i2 * 583896283) ^ (list != null ? list.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        String str;
        int i = this.d;
        if (i != 1) {
            str = i != 2 ? "null" : "NEWEST";
        } else {
            str = "MOST_RELEVANT";
        }
        String str2 = this.a;
        int length = str2.length();
        String strValueOf = String.valueOf(this.c);
        String str3 = this.b;
        StringBuilder sb = new StringBuilder(strValueOf.length() + ig0.a(ig0.a(length + 45, 17, String.valueOf(str3)), 54, str) + 25);
        xf6.o(sb, "SearchMediaRequest{placeResourceName=", str2, ", query=", str3);
        xf6.o(sb, ", rankPreference=", str, ", mediaSourceFilter=null, regionCode=null, mediaTypes=", strValueOf);
        sb.append(", cancellationToken=null}");
        return sb.toString();
    }
}
