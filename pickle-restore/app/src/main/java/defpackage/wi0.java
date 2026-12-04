package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wi0 extends v2a {
    public final CancellationToken a;
    public final List b;
    public final List c;
    public final String d;
    public final int e;

    public wi0(CancellationToken cancellationToken, List list, List list2, String str, int i) {
        this.a = cancellationToken;
        this.b = list;
        this.c = list2;
        this.d = str;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v2a)) {
            return false;
        }
        v2a v2aVar = (v2a) obj;
        CancellationToken cancellationToken = this.a;
        if (cancellationToken == null) {
            if (((wi0) v2aVar).a != null) {
                return false;
            }
        } else if (!cancellationToken.equals(((wi0) v2aVar).a)) {
            return false;
        }
        wi0 wi0Var = (wi0) v2aVar;
        return this.b.equals(wi0Var.b) && this.c.equals(wi0Var.c) && this.d.equals(wi0Var.d) && this.e == wi0Var.e;
    }

    public final int hashCode() {
        CancellationToken cancellationToken = this.a;
        return this.e ^ (((((((((((((((((((cancellationToken == null ? 0 : cancellationToken.hashCode()) ^ 1000003) * 272515929) ^ 1237) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 583896283) ^ 1237) * 1000003) ^ this.d.hashCode()) * 1525764945) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ 1237) * (-721379959));
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String string = this.b.toString();
        String string2 = this.c.toString();
        int length = strValueOf.length();
        int length2 = "null".length();
        int length3 = "null".length();
        int length4 = "null".length();
        int length5 = "null".length();
        int length6 = "null".length();
        int length7 = String.valueOf(false).length();
        int length8 = string.length();
        int length9 = string2.length();
        int length10 = "null".length();
        int length11 = "null".length();
        int length12 = String.valueOf(false).length();
        int length13 = "null".length();
        int length14 = "null".length();
        int iD = je3.d(length + 53 + length2 + 15 + length3 + 22 + length4 + 17 + length5 + 12 + length6 + 10 + length7 + 14 + length8 + 14 + length9 + 17 + length10 + 13 + length11, 22, length12, 12);
        String str = this.d;
        int length15 = "null".length() + str.length() + iD + 18 + length13 + 20 + length14 + 29;
        int length16 = String.valueOf(false).length() + length15 + 27;
        int length17 = "null".length() + ig0.a(length16 + 36 + String.valueOf(false).length() + 20, 12, String.valueOf(false));
        int i = this.e;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + length17 + 19 + 1);
        xf6.o(sb, "SearchByTextRequest{cancellationToken=", strValueOf, ", includedType=null, locationBias=null, locationRestriction=null, maxResultCount=null, minRating=null, openNow=false, placeFields=", string);
        xf6.o(sb, ", priceLevels=", string2, ", rankPreference=", "null");
        sb.append(", regionCode=null, strictTypeFiltering=false, textQuery=");
        sb.append(str);
        sb.append(", evSearchOptions=null, routingParameters=null, searchAlongRouteParameters=null, routingSummariesIncluded=false, pureServiceAreaBusinessesIncluded=false, searchUriIncluded=false, pageToken=null, requestPageIndex=");
        sb.append(i);
        sb.append('}');
        return sb.toString();
    }
}
