package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class to7 {
    public static final Pattern b = Pattern.compile("^[\\p{L}\\p{N}]+$");
    public final String a;

    public to7(String str) {
        this.a = str.concat("_");
    }

    public final String a(Object obj) {
        String string = obj.toString();
        if (!b.matcher(string).matches()) {
            in3.n(ig0.i("Invalid key: ", string));
            return null;
        }
        return this.a + obj;
    }
}
