package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class n1d extends ku4 {
    public final String a;
    public final List b;
    public final AutocompleteSessionToken c;
    public final CancellationToken d;

    public n1d(String str, List list, AutocompleteSessionToken autocompleteSessionToken, CancellationToken cancellationToken) {
        this.a = str;
        this.b = list;
        this.c = autocompleteSessionToken;
        this.d = cancellationToken;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ku4) {
            n1d n1dVar = (n1d) ((ku4) obj);
            if (this.a.equals(n1dVar.a) && this.b.equals(n1dVar.b)) {
                AutocompleteSessionToken autocompleteSessionToken = n1dVar.c;
                AutocompleteSessionToken autocompleteSessionToken2 = this.c;
                if (autocompleteSessionToken2 != null ? autocompleteSessionToken2.equals(autocompleteSessionToken) : autocompleteSessionToken == null) {
                    CancellationToken cancellationToken = n1dVar.d;
                    CancellationToken cancellationToken2 = this.d;
                    if (cancellationToken2 != null ? cancellationToken2.equals(cancellationToken) : cancellationToken == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
        AutocompleteSessionToken autocompleteSessionToken = this.c;
        int iHashCode2 = ((iHashCode * 1000003) ^ (autocompleteSessionToken == null ? 0 : autocompleteSessionToken.hashCode())) * 1000003;
        CancellationToken cancellationToken = this.d;
        return (iHashCode2 ^ (cancellationToken != null ? cancellationToken.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        String string = this.b.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.c);
        String strValueOf2 = String.valueOf(this.d);
        int length2 = strValueOf.length();
        int length3 = strValueOf2.length();
        int length4 = "null".length();
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 40 + length + 15 + length2 + 20 + length3 + 13 + length4 + 1);
        xf6.o(sb, "FetchPlaceRequest{placeId=", str, ", placeFields=", string);
        xf6.o(sb, ", sessionToken=", strValueOf, ", cancellationToken=", strValueOf2);
        sb.append(", regionCode=null}");
        return sb.toString();
    }
}
