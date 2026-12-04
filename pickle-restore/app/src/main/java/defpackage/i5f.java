package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class i5f {
    public final String a;
    public final String b;
    public final int c;

    public i5f(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i5f)) {
            return false;
        }
        i5f i5fVar = (i5f) obj;
        if (!this.a.equals(i5fVar.a)) {
            return false;
        }
        String str = i5fVar.b;
        String str2 = this.b;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        int i = i5fVar.c;
        int i2 = this.c;
        if (i2 == 0) {
            return i == 0;
        }
        return i2 == i;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        String str = this.b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003;
        int i = this.c;
        return (iHashCode2 ^ (i != 0 ? i : 0)) * (-721379959);
    }

    public final String toString() {
        String str;
        int i = this.c;
        if (i == 1) {
            str = "MOST_RELEVANT";
        } else if (i == 2) {
            str = "NEWEST";
        } else if (i != 3) {
            str = i != 4 ? "null" : "LOWEST_RATING";
        } else {
            str = "HIGHEST_RATING";
        }
        String str2 = this.a;
        int length = str2.length();
        String str3 = this.b;
        StringBuilder sb = new StringBuilder(str.length() + ig0.a(length + 51, 17, String.valueOf(str3)) + 42);
        xf6.o(sb, "SearchReviewPostsRequest{placeResourceName=", str2, ", query=", str3);
        return je3.l(sb, ", rankPreference=", str, ", regionCode=null, cancellationToken=null}");
    }
}
