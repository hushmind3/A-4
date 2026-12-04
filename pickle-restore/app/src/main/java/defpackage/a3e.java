package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.PhotoMetadata;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class a3e {
    public final Integer a;
    public final Integer b;
    public final PhotoMetadata c;
    public final CancellationToken d;

    public a3e(Integer num, Integer num2, PhotoMetadata photoMetadata, CancellationToken cancellationToken) {
        this.a = num;
        this.b = num2;
        this.c = photoMetadata;
        this.d = cancellationToken;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a3e) {
            a3e a3eVar = (a3e) obj;
            Integer num = a3eVar.a;
            Integer num2 = this.a;
            if (num2 != null ? num2.equals(num) : num == null) {
                Integer num3 = a3eVar.b;
                Integer num4 = this.b;
                if (num4 != null ? num4.equals(num3) : num3 == null) {
                    if (this.c.equals(a3eVar.c)) {
                        CancellationToken cancellationToken = a3eVar.d;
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
        Integer num = this.a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.b;
        int iHashCode2 = ((((iHashCode ^ 1000003) * 1000003) ^ (num2 == null ? 0 : num2.hashCode())) * 1000003) ^ this.c.hashCode();
        CancellationToken cancellationToken = this.d;
        return (iHashCode2 * 1000003) ^ (cancellationToken != null ? cancellationToken.hashCode() : 0);
    }

    public final String toString() {
        String string = this.c.toString();
        String strValueOf = String.valueOf(this.d);
        Integer num = this.a;
        int length = String.valueOf(num).length();
        Integer num2 = this.b;
        int length2 = String.valueOf(num2).length();
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 16 + string.length() + 20 + strValueOf.length() + 1);
        sb.append("FetchResolvedPhotoUriRequest{maxWidth=");
        sb.append(num);
        sb.append(", maxHeight=");
        sb.append(num2);
        xf6.o(sb, ", photoMetadata=", string, ", cancellationToken=", strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
