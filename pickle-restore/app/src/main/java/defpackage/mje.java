package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mje {
    public final Place a;
    public final String b;
    public final long c;
    public final CancellationToken d;

    public mje(Place place, String str, long j, CancellationToken cancellationToken) {
        this.a = place;
        this.b = str;
        this.c = j;
        this.d = cancellationToken;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mje) {
            mje mjeVar = (mje) obj;
            Place place = mjeVar.a;
            Place place2 = this.a;
            if (place2 != null ? place2.equals(place) : place == null) {
                String str = mjeVar.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c == mjeVar.c) {
                        CancellationToken cancellationToken = mjeVar.d;
                        CancellationToken cancellationToken2 = this.d;
                        if (cancellationToken2 != null ? cancellationToken2.equals(cancellationToken) : cancellationToken == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Place place = this.a;
        int iHashCode = place == null ? 0 : place.hashCode();
        String str = this.b;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i = iHashCode ^ 1000003;
        CancellationToken cancellationToken = this.d;
        int iHashCode3 = cancellationToken != null ? cancellationToken.hashCode() : 0;
        long j = this.c;
        return (((((i * 1000003) ^ iHashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ iHashCode3;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.d);
        int length = strValueOf.length();
        String str = this.b;
        int length2 = String.valueOf(str).length();
        long j = this.c;
        StringBuilder sb = new StringBuilder(length + 30 + length2 + 16 + String.valueOf(j).length() + 20 + strValueOf2.length() + 1);
        xf6.o(sb, "IsOpenRequest{place=", strValueOf, ", placeId=", str);
        sb.append(", utcTimeMillis=");
        sb.append(j);
        sb.append(", cancellationToken=");
        return qz3.l(sb, strValueOf2, '}');
    }
}
