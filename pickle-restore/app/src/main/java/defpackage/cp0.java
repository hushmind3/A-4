package defpackage;

import com.google.common.io.BaseEncoding.DecodingException;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class cp0 {
    public static final bp0 d = new bp0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    public static final ap0 e;
    public final zo0 a;
    public final Character b;
    public volatile cp0 c;

    static {
        new bp0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new cp0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new cp0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        e = new ap0(new zo0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public cp0(zo0 zo0Var, Character ch) {
        boolean z;
        zo0Var.getClass();
        this.a = zo0Var;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = zo0Var.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        q4f.h(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final byte[] a(String str) {
        try {
            CharSequence charSequenceF = f(str);
            int length = (int) (((((long) this.a.d) * ((long) charSequenceF.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iB = b(bArr, charSequenceF);
            if (iB == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iB];
            System.arraycopy(bArr, 0, bArr2, 0, iB);
            return bArr2;
        } catch (BaseEncoding$DecodingException e2) {
            mn5.t(e2);
            return null;
        }
    }

    public int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceF = f(charSequence);
        int length = charSequenceF.length();
        zo0 zo0Var = this.a;
        boolean[] zArr = zo0Var.h;
        int i = zo0Var.d;
        int i2 = zo0Var.e;
        if (!zArr[length % i2]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceF.length());
        }
        int i3 = 0;
        for (int i4 = 0; i4 < charSequenceF.length(); i4 += i2) {
            long jA = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                jA <<= i;
                if (i4 + i6 < charSequenceF.length()) {
                    jA |= (long) zo0Var.a(charSequenceF.charAt(i5 + i4));
                    i5++;
                }
            }
            int i7 = zo0Var.f;
            int i8 = (i7 * 8) - (i5 * i);
            int i9 = (i7 - 1) * 8;
            while (i9 >= i8) {
                bArr[i3] = (byte) ((jA >>> i9) & 255);
                i9 -= 8;
                i3++;
            }
        }
        return i3;
    }

    public final String c(byte[] bArr, int i) {
        q4f.n(0, i, bArr.length);
        zo0 zo0Var = this.a;
        int i2 = zo0Var.e;
        int i3 = zo0Var.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(t7e.d(i, i3) * i2);
        try {
            e(sb, bArr, i);
            return sb.toString();
        } catch (IOException e2) {
            in3.h(e2);
            return null;
        }
    }

    public final void d(StringBuilder sb, byte[] bArr, int i, int i2) {
        q4f.n(i, i + i2, bArr.length);
        zo0 zo0Var = this.a;
        int i3 = zo0Var.f;
        int i4 = zo0Var.d;
        int i5 = 0;
        q4f.f(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(zo0Var.b[((int) (j >>> (i7 - i5))) & zo0Var.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < zo0Var.f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        q4f.n(0, i, bArr.length);
        while (i2 < i) {
            zo0 zo0Var = this.a;
            d(sb, bArr, i2, Math.min(zo0Var.f, i - i2));
            i2 += zo0Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cp0) {
            cp0 cp0Var = (cp0) obj;
            if (this.a.equals(cp0Var.a) && Objects.equals(this.b, cp0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final CharSequence f(CharSequence charSequence) {
        Character ch = this.b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        zo0 zo0Var = this.a;
        sb.append(zo0Var);
        if (8 % zo0Var.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public cp0(String str, String str2) {
        this(new zo0(str, str2.toCharArray()), (Character) '=');
    }
}
