package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.LocationRestriction;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yi0 extends x2a {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final LocationRestriction e;
    public final List f;
    public final CancellationToken g;

    public yi0(List list, List list2, List list3, List list4, LocationRestriction locationRestriction, List list5, CancellationToken cancellationToken) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = locationRestriction;
        this.f = list5;
        this.g = cancellationToken;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x2a)) {
            return false;
        }
        x2a x2aVar = (x2a) obj;
        List list = this.a;
        if (list == null) {
            if (((yi0) x2aVar).a != null) {
                return false;
            }
        } else if (!list.equals(((yi0) x2aVar).a)) {
            return false;
        }
        List list2 = this.b;
        if (list2 == null) {
            if (((yi0) x2aVar).b != null) {
                return false;
            }
        } else if (!list2.equals(((yi0) x2aVar).b)) {
            return false;
        }
        List list3 = this.c;
        if (list3 == null) {
            if (((yi0) x2aVar).c != null) {
                return false;
            }
        } else if (!list3.equals(((yi0) x2aVar).c)) {
            return false;
        }
        List list4 = this.d;
        if (list4 == null) {
            if (((yi0) x2aVar).d != null) {
                return false;
            }
        } else if (!list4.equals(((yi0) x2aVar).d)) {
            return false;
        }
        yi0 yi0Var = (yi0) x2aVar;
        if (!this.e.equals(yi0Var.e) || !this.f.equals(yi0Var.f)) {
            return false;
        }
        CancellationToken cancellationToken = yi0Var.g;
        CancellationToken cancellationToken2 = this.g;
        if (cancellationToken2 == null) {
            if (cancellationToken != null) {
                return false;
            }
        } else if (!cancellationToken2.equals(cancellationToken)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = list == null ? 0 : list.hashCode();
        List list2 = this.b;
        int iHashCode2 = (((iHashCode ^ (1000003 * 1000003)) * 1000003) ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        List list3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (list3 == null ? 0 : list3.hashCode())) * 1000003;
        List list4 = this.d;
        int iHashCode4 = (((((iHashCode3 ^ (list4 == null ? 0 : list4.hashCode())) * (-721379959)) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003;
        CancellationToken cancellationToken = this.g;
        return ((iHashCode4 ^ (cancellationToken != null ? cancellationToken.hashCode() : 0)) * 583896283) ^ 1237;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        String strValueOf3 = String.valueOf(this.c);
        String strValueOf4 = String.valueOf(this.d);
        String string = this.e.toString();
        String string2 = this.f.toString();
        String strValueOf5 = String.valueOf(this.g);
        int length = "null".length();
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = strValueOf3.length();
        int length5 = strValueOf4.length();
        int length6 = "null".length();
        int length7 = string.length();
        int length8 = string2.length();
        int length9 = strValueOf5.length();
        int length10 = "null".length();
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 16 + length3 + 23 + length4 + 23 + length5 + 17 + length6 + 22 + length7 + 14 + length8 + 20 + length9 + 17 + length10 + 20 + "null".length() + 27 + String.valueOf(false).length() + 1);
        xf6.o(sb, "SearchNearbyRequest{regionCode=null, includedTypes=", strValueOf, ", excludedTypes=", strValueOf2);
        xf6.o(sb, ", includedPrimaryTypes=", strValueOf3, ", excludedPrimaryTypes=", strValueOf4);
        xf6.o(sb, ", maxResultCount=null, locationRestriction=", string, ", placeFields=", string2);
        xf6.o(sb, ", cancellationToken=", strValueOf5, ", rankPreference=", "null");
        sb.append(", routingParameters=null, routingSummariesIncluded=false}");
        return sb.toString();
    }
}
