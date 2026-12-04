package defpackage;

import com.google.common.io.BaseEncoding.DecodingException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bp0 extends cp0 {
    public bp0(String str, String str2) {
        this(new zo0(str, str2.toCharArray()), (Character) '=');
    }

    @Override // defpackage.cp0
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceF = f(charSequence);
        int length = charSequenceF.length();
        zo0 zo0Var = this.a;
        if (!zo0Var.h[length % zo0Var.e]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceF.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceF.length()) {
            int i3 = i + 2;
            int iA = (zo0Var.a(charSequenceF.charAt(i + 1)) << 12) | (zo0Var.a(charSequenceF.charAt(i)) << 18);
            int i4 = i2 + 1;
            bArr[i2] = (byte) (iA >>> 16);
            if (i3 < charSequenceF.length()) {
                int i5 = i + 3;
                int iA2 = iA | (zo0Var.a(charSequenceF.charAt(i3)) << 6);
                int i6 = i2 + 2;
                bArr[i4] = (byte) ((iA2 >>> 8) & 255);
                if (i5 < charSequenceF.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iA2 | zo0Var.a(charSequenceF.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i2 = i4;
                i = i3;
            }
        }
        return i2;
    }

    @Override // defpackage.cp0
    public final void e(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        q4f.n(0, i, bArr.length);
        for (int i3 = i; i3 >= 3; i3 -= 3) {
            int i4 = i2 + 2;
            int i5 = ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2] & 255) << 16);
            i2 += 3;
            int i6 = i5 | (bArr[i4] & 255);
            zo0 zo0Var = this.a;
            char[] cArr = zo0Var.b;
            char[] cArr2 = zo0Var.b;
            sb.append(cArr[i6 >>> 18]);
            sb.append(cArr2[(i6 >>> 12) & 63]);
            sb.append(cArr2[(i6 >>> 6) & 63]);
            sb.append(cArr2[i6 & 63]);
        }
        if (i2 < i) {
            d(sb, bArr, i2, i - i2);
        }
    }

    public bp0(zo0 zo0Var, Character ch) {
        super(zo0Var, ch);
        q4f.f(zo0Var.b.length == 64);
    }
}
