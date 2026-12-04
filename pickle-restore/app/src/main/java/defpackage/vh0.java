package defpackage;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class vh0 {
    public final String a;
    public final LocationBias b;
    public final LocationRestriction c;
    public final LatLng d;
    public final List e;
    public final AutocompleteSessionToken f;
    public final List g;
    public final Integer h;
    public final String i;
    public final boolean j;
    public final CancellationToken k;

    public vh0(String str, LocationBias locationBias, LocationRestriction locationRestriction, LatLng latLng, List list, AutocompleteSessionToken autocompleteSessionToken, List list2, Integer num, String str2, boolean z, CancellationToken cancellationToken) {
        this.a = str;
        this.b = locationBias;
        this.c = locationRestriction;
        this.d = latLng;
        this.e = list;
        this.f = autocompleteSessionToken;
        this.g = list2;
        this.h = num;
        this.i = str2;
        this.j = z;
        this.k = cancellationToken;
    }

    public static g9e a() {
        g9e g9eVar = new g9e();
        g9eVar.e = new ArrayList();
        g9eVar.g = new ArrayList();
        g9eVar.j = false;
        g9eVar.l = (byte) 1;
        return g9eVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vh0) {
            vh0 vh0Var = (vh0) obj;
            String str = vh0Var.a;
            String str2 = this.a;
            if (str2 != null ? str2.equals(str) : str == null) {
                LocationBias locationBias = vh0Var.b;
                LocationBias locationBias2 = this.b;
                if (locationBias2 != null ? locationBias2.equals(locationBias) : locationBias == null) {
                    LocationRestriction locationRestriction = vh0Var.c;
                    LocationRestriction locationRestriction2 = this.c;
                    if (locationRestriction2 != null ? locationRestriction2.equals(locationRestriction) : locationRestriction == null) {
                        LatLng latLng = vh0Var.d;
                        LatLng latLng2 = this.d;
                        if (latLng2 != null ? latLng2.equals(latLng) : latLng == null) {
                            if (this.e.equals(vh0Var.e)) {
                                AutocompleteSessionToken autocompleteSessionToken = vh0Var.f;
                                AutocompleteSessionToken autocompleteSessionToken2 = this.f;
                                if (autocompleteSessionToken2 != null ? autocompleteSessionToken2.equals(autocompleteSessionToken) : autocompleteSessionToken == null) {
                                    if (this.g.equals(vh0Var.g)) {
                                        Integer num = vh0Var.h;
                                        Integer num2 = this.h;
                                        if (num2 != null ? num2.equals(num) : num == null) {
                                            String str3 = vh0Var.i;
                                            String str4 = this.i;
                                            if (str4 != null ? str4.equals(str3) : str3 == null) {
                                                if (this.j == vh0Var.j) {
                                                    CancellationToken cancellationToken = vh0Var.k;
                                                    CancellationToken cancellationToken2 = this.k;
                                                    if (cancellationToken2 != null ? cancellationToken2.equals(cancellationToken) : cancellationToken == null) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        LocationBias locationBias = this.b;
        int iHashCode2 = locationBias == null ? 0 : locationBias.hashCode();
        int i = iHashCode ^ 1000003;
        LocationRestriction locationRestriction = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003;
        LatLng latLng = this.d;
        int iHashCode4 = (((iHashCode3 ^ (latLng == null ? 0 : latLng.hashCode())) * 1000003) ^ this.e.hashCode()) * 1000003;
        AutocompleteSessionToken autocompleteSessionToken = this.f;
        int iHashCode5 = (((iHashCode4 ^ (autocompleteSessionToken == null ? 0 : autocompleteSessionToken.hashCode())) * 1000003) ^ this.g.hashCode()) * 1000003;
        Integer num = this.h;
        int iHashCode6 = (iHashCode5 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str2 = this.i;
        int iHashCode7 = (((iHashCode6 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003) ^ (true != this.j ? 1237 : 1231)) * 1000003;
        CancellationToken cancellationToken = this.k;
        return iHashCode7 ^ (cancellationToken != null ? cancellationToken.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.c);
        String strValueOf3 = String.valueOf(this.d);
        String string = this.e.toString();
        String strValueOf4 = String.valueOf(this.f);
        String string2 = this.g.toString();
        String strValueOf5 = String.valueOf(this.k);
        String str = this.a;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = strValueOf3.length();
        int length5 = string.length();
        int length6 = strValueOf4.length();
        int length7 = string2.length();
        Integer num = this.h;
        int length8 = String.valueOf(num).length();
        String str2 = this.i;
        int length9 = String.valueOf(str2).length();
        boolean z = this.j;
        StringBuilder sb = new StringBuilder(length + 56 + length2 + 22 + length3 + 9 + length4 + 12 + length5 + 15 + length6 + 14 + length7 + 14 + length8 + 13 + length9 + 36 + String.valueOf(z).length() + 20 + strValueOf5.length() + 1);
        xf6.o(sb, "FindAutocompletePredictionsRequest{query=", str, ", locationBias=", strValueOf);
        xf6.o(sb, ", locationRestriction=", strValueOf2, ", origin=", strValueOf3);
        xf6.o(sb, ", countries=", string, ", sessionToken=", strValueOf4);
        sb.append(", typesFilter=");
        sb.append(string2);
        sb.append(", inputOffset=");
        sb.append(num);
        sb.append(", regionCode=");
        sb.append(str2);
        sb.append(", pureServiceAreaBusinessesIncluded=");
        sb.append(z);
        return je3.k(sb, ", cancellationToken=", strValueOf5, '}');
    }
}
