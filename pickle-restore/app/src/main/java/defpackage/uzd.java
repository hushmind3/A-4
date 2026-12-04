package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class uzd {
    public static final uzd a = new uzd();

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof uzd);
    }

    public final int hashCode() {
        return 385623362 * 1000003;
    }

    public final String toString() {
        int length = String.valueOf(false).length();
        StringBuilder sb = new StringBuilder(length + 47 + "null".length() + 26 + "null".length() + 1);
        sb.append("AppCheckResult{appCheckEnabled=false, appCheckToken=null, appCheckTokenFetchError=null}");
        return sb.toString();
    }
}
