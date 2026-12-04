package defpackage;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class hn1 implements gh3, dya {
    public static final hn1 A1;
    public static final hn1 X;
    public static final hn1 Y;
    public static final hn1 Z;
    public static final hn1 c;
    public static final hn1 d;
    public static final hn1 e;
    public static final hn1 f;
    public static final hn1 g;
    public static final hn1 y1;
    public static final hn1 z1;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i = 0;
        boolean z = false;
        c = new hn1("TINK", i, z);
        d = new hn1("CRUNCHY", i, z);
        e = new hn1("NO_PREFIX", i, z);
        int i2 = 1;
        f = new hn1("TINK", i2, z);
        g = new hn1("CRUNCHY", i2, z);
        X = new hn1("LEGACY", i2, z);
        Y = new hn1("NO_PREFIX", i2, z);
        int i3 = 2;
        Z = new hn1("TINK", i3, z);
        y1 = new hn1("CRUNCHY", i3, z);
        z1 = new hn1("LEGACY", i3, z);
        A1 = new hn1("NO_PREFIX", i3, z);
    }

    public hn1(String str, int i) {
        this.a = i;
        switch (i) {
            case 7:
                this.b = str.concat("_");
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    public static hn1 f(yc8 yc8Var) {
        String str;
        yc8Var.N(2);
        int iZ = yc8Var.z();
        int i = iZ >> 1;
        int i2 = 5;
        int iZ2 = ((yc8Var.z() >> 3) & 31) | ((iZ & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        return new hn1(qz3.g(iZ2, iZ2 < 10 ? ".0" : ".", sb), i2, false);
    }

    public static CharSequence g(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // defpackage.gh3
    public String a() {
        return this.b;
    }

    public void b(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(g(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(g(it.next()));
                }
            }
        } catch (IOException e2) {
            in3.h(e2);
        }
    }

    public String c(Object obj) {
        String string = obj.toString();
        if (string != null && string.length() != 0) {
            int length = string.length();
            int iCharCount = 0;
            while (iCharCount < length) {
                int iCodePointAt = string.codePointAt(iCharCount);
                if (Character.isLetterOrDigit(iCodePointAt)) {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            return this.b + obj;
        }
        in3.n(ig0.i("Invalid key: ", string));
        return null;
    }

    @Override // defpackage.dya
    public Iterator d(fn fnVar, CharSequence charSequence) {
        return new bya(this, fnVar, charSequence, 1);
    }

    public String e(Collection collection) {
        Iterator it = collection.iterator();
        StringBuilder sb = new StringBuilder();
        b(sb, it);
        return sb.toString();
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ hn1(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
    }

    public /* synthetic */ hn1() {
        this.a = 4;
    }
}
