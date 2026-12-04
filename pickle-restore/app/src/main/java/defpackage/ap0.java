package defpackage;

import com.google.common.io.BaseEncoding.DecodingException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ap0 extends cp0 {
    public final char[] f;

    public ap0(zo0 zo0Var) {
        super(zo0Var, (Character) null);
        this.f = new char[512];
        char[] cArr = zo0Var.b;
        q4f.f(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.f;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // defpackage.cp0
    public final int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        if (charSequence.length() % 2 == 1) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequence.length());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            zo0 zo0Var = this.a;
            bArr[i2] = (byte) ((zo0Var.a(cCharAt) << 4) | zo0Var.a(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // defpackage.cp0
    public final void e(StringBuilder sb, byte[] bArr, int i) {
        q4f.n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.f;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}
