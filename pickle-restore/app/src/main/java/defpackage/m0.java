package defpackage;

import io.jsonwebtoken.JwtParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends q0 {
    public static final ConcurrentHashMap c;
    public final byte[] a;
    public String b;

    static {
        new v(3, m0.class);
        c = new ConcurrentHashMap();
    }

    public m0(String str) {
        char cCharAt;
        if (str.length() > 16385) {
            in3.n("exceeded OID contents length limit");
            throw null;
        }
        if (str.length() >= 3 && str.charAt(1) == '.' && (cCharAt = str.charAt(0)) >= '0' && cCharAt <= '2') {
            int i = 2;
            if (r0.x(2, str) && (cCharAt == '2' || str.length() == 3 || str.charAt(3) == '.' || ((str.length() == 4 || str.charAt(4) == '.') && str.charAt(2) < '4'))) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
                int iCharAt = (str.charAt(0) - '0') * 40;
                int i2 = 2;
                while (true) {
                    int i3 = i + 1;
                    if (i3 >= str.length()) {
                        B(byteArrayOutputStream, str, i2, i3, iCharAt);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        w(byteArray.length);
                        this.a = byteArray;
                        this.b = str;
                        return;
                    }
                    if (str.charAt(i3) == '.') {
                        B(byteArrayOutputStream, str, i2, i3, iCharAt);
                        i2 = i + 2;
                        iCharAt = 0;
                        i = i2;
                    } else {
                        i = i3;
                    }
                }
            }
        }
        in3.n(by8.m("string ", str, " not a valid OID"));
        throw null;
    }

    public static String A(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        BigInteger bigIntegerShiftLeft = null;
        long j = 0;
        for (int i = 0; i != bArr.length; i++) {
            byte b = bArr[i];
            if (j <= 72057594037927808L) {
                long j2 = j + ((long) (b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        if (j2 < 40) {
                            sb.append('0');
                        } else if (j2 < 80) {
                            sb.append('1');
                            j2 -= 40;
                        } else {
                            sb.append('2');
                            j2 -= 80;
                        }
                        z = false;
                    }
                    sb.append(JwtParser.SEPARATOR_CHAR);
                    sb.append(j2);
                    j = 0;
                } else {
                    j = j2 << 7;
                }
            } else {
                if (bigIntegerShiftLeft == null) {
                    bigIntegerShiftLeft = BigInteger.valueOf(j);
                }
                BigInteger bigIntegerOr = bigIntegerShiftLeft.or(BigInteger.valueOf(b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        sb.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z = false;
                    }
                    sb.append(JwtParser.SEPARATOR_CHAR);
                    sb.append(bigIntegerOr);
                    bigIntegerShiftLeft = null;
                    j = 0;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                }
            }
        }
        return sb.toString();
    }

    public static void B(ByteArrayOutputStream byteArrayOutputStream, String str, int i, int i2, int i3) {
        String strSubstring = str.substring(i, i2);
        if (strSubstring.length() <= 18) {
            r0.y(byteArrayOutputStream, Long.parseLong(strSubstring) + ((long) i3));
        } else {
            r0.z(byteArrayOutputStream, new BigInteger(strSubstring).add(BigInteger.valueOf(i3)));
        }
    }

    public static void w(int i) {
        if (i <= 4096) {
            return;
        }
        in3.n("exceeded OID contents length limit");
    }

    public static m0 x(int i, boolean z, byte[] bArr) {
        m0 m0Var = (m0) c.get(new k0(bArr, i));
        if (m0Var != null) {
            return m0Var;
        }
        if (!r0.w(bArr, i)) {
            in3.n("invalid OID contents");
            return null;
        }
        if (z) {
            bArr = o2d.k(bArr, 0, i);
        }
        return new m0(bArr, null);
    }

    public static m0 y(a0 a0Var) {
        if (a0Var == null || (a0Var instanceof m0)) {
            return (m0) a0Var;
        }
        q0 q0VarC = a0Var.c();
        if (q0VarC instanceof m0) {
            return (m0) q0VarC;
        }
        in3.n("illegal object in getInstance: ".concat(a0Var.getClass().getName()));
        return null;
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return o2d.l(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (this == q0Var) {
            return true;
        }
        if (q0Var instanceof m0) {
            return Arrays.equals(this.a, ((m0) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public final void n(zl3 zl3Var, boolean z) throws IOException {
        zl3Var.P(6, z, this.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        return zl3.A(this.a.length, z);
    }

    public final String toString() {
        String strA;
        synchronized (this) {
            strA = this.b;
            if (strA == null) {
                strA = A(this.a);
                this.b = strA;
            }
        }
        return strA;
    }

    public final m0 v(String str) {
        String strM;
        int i;
        byte[] bArrE;
        String strA;
        byte[] bArr = this.a;
        ConcurrentHashMap concurrentHashMap = r0.c;
        if (str.length() <= 16383) {
            int i2 = 0;
            if (r0.x(0, str)) {
                if (str.length() <= 2) {
                    w(bArr.length + 1);
                    int iCharAt = str.charAt(0) - '0';
                    if (str.length() == 2) {
                        iCharAt = (iCharAt * 10) + (str.charAt(1) - '0');
                    }
                    int length = bArr.length;
                    bArrE = new byte[length + 1];
                    System.arraycopy(bArr, 0, bArrE, 0, length);
                    bArrE[length] = (byte) iCharAt;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() + 1) / 2);
                    int i3 = 0;
                    while (true) {
                        i = i2 + 1;
                        if (i >= str.length()) {
                            break;
                        }
                        if (str.charAt(i) == '.') {
                            String strSubstring = str.substring(i3, i);
                            if (strSubstring.length() <= 18) {
                                r0.y(byteArrayOutputStream, Long.parseLong(strSubstring));
                            } else {
                                r0.z(byteArrayOutputStream, new BigInteger(strSubstring));
                            }
                            i3 = i2 + 2;
                            i2 = i3;
                        } else {
                            i2 = i;
                        }
                    }
                    String strSubstring2 = str.substring(i3, i);
                    if (strSubstring2.length() <= 18) {
                        r0.y(byteArrayOutputStream, Long.parseLong(strSubstring2));
                    } else {
                        r0.z(byteArrayOutputStream, new BigInteger(strSubstring2));
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    w(bArr.length + byteArray.length);
                    bArrE = o2d.e(bArr, byteArray);
                }
                synchronized (this) {
                    strA = this.b;
                    if (strA == null) {
                        strA = A(this.a);
                        this.b = strA;
                    }
                }
                return new m0(bArrE, by8.m(strA, ".", str));
            }
            strM = by8.m("string ", str, " not a valid relative OID");
        } else {
            strM = "exceeded relative OID contents length limit";
        }
        in3.n(strM);
        return null;
    }

    public final m0 z() {
        byte[] bArr = this.a;
        k0 k0Var = new k0(bArr, bArr.length);
        ConcurrentHashMap concurrentHashMap = c;
        m0 m0Var = (m0) concurrentHashMap.get(k0Var);
        if (m0Var != null) {
            return m0Var;
        }
        synchronized (concurrentHashMap) {
            try {
                if (concurrentHashMap.containsKey(k0Var)) {
                    this = (m0) concurrentHashMap.get(k0Var);
                } else {
                    concurrentHashMap.put(k0Var, this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public m0(byte[] bArr, String str) {
        this.a = bArr;
        this.b = str;
    }
}
