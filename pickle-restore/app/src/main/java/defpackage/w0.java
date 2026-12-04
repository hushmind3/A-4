package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextHelper;
import com.google.android.gms.internal.play_billing.d;
import com.google.android.gms.internal.play_billing.zzfv;
import java.io.EOFException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Arrays;
import java.util.Locale;
import org.bouncycastle.asn1.ASN1Exception;

/* JADX INFO: loaded from: classes.dex */
public class w0 implements bp9 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public Object d;
    public Object e;

    public w0(CharSequence charSequence, int i, Locale locale) {
        this.a = 10;
        this.d = charSequence;
        if (charSequence.length() < 0) {
            hu5.a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            hu5.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.e = wordInstance;
        this.b = Math.max(0, -50);
        this.c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new ip1(i, charSequence));
    }

    public static boolean C(int i) {
        return i == 32 || i == 10 || i == 13 || i == 9;
    }

    public static int q0(int i) {
        return mg1.b(i, 9, 352) >>> 6;
    }

    public static int r0(long j) {
        return mg1.c(9, j, 640) >>> 6;
    }

    public boolean A(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!ai4.d()) {
                return false;
            }
            ai4 ai4VarA = ai4.a();
            if (ai4VarA.c() != 1 || ai4VarA.b(i, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    public boolean B(int i) {
        int i2 = this.b;
        if (i >= this.c || i2 > i) {
            return false;
        }
        return lze.h(Character.codePointAt((CharSequence) this.d, i));
    }

    public bn0 D(int i, int i2) throws IOException {
        b0 b0VarU = U();
        int i3 = b0VarU.b;
        if (i3 == 1) {
            return new bn0(3, i, i2, b0VarU.e(0), 0);
        }
        ym0 ym0Var = vm0.a;
        return new bn0(4, i, i2, i3 < 1 ? vm0.a : new ym0(b0VarU), 0);
    }

    public int E(int i) {
        k(i);
        int iFollowing = ((BreakIterator) this.e).following(i);
        return (A(iFollowing + (-1)) && A(iFollowing) && !z(iFollowing)) ? E(iFollowing) : iFollowing;
    }

    public Integer F() {
        int i = this.b;
        if (i == this.c) {
            return null;
        }
        String str = (String) this.d;
        this.b = i + 1;
        return Integer.valueOf(str.charAt(i));
    }

    public float G() {
        zc0 zc0Var = (zc0) this.e;
        float fL = zc0Var.l(this.b, this.c, (String) this.d);
        if (!Float.isNaN(fL)) {
            this.b = zc0Var.b;
        }
        return fL;
    }

    public uo9 H() {
        float fG = G();
        if (Float.isNaN(fG)) {
            return null;
        }
        int iL = L();
        return iL == 0 ? new uo9(1, fG) : new uo9(iL, fG);
    }

    public String I() {
        String str = (String) this.d;
        if (s()) {
            return null;
        }
        int i = this.b;
        char cCharAt = str.charAt(i);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        int iH = h();
        while (iH != -1 && iH != cCharAt) {
            iH = h();
        }
        if (iH == -1) {
            this.b = i;
            return null;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        return str.substring(i + 1, i2);
    }

    public String J() {
        return K(' ', false);
    }

    public String K(char c, boolean z) {
        String str = (String) this.d;
        if (s()) {
            return null;
        }
        char cCharAt = str.charAt(this.b);
        if ((!z && C(cCharAt)) || cCharAt == c) {
            return null;
        }
        int i = this.b;
        int iH = h();
        while (iH != -1 && iH != c && (z || !C(iH))) {
            iH = h();
        }
        return str.substring(i, this.b);
    }

    public int L() {
        String str = (String) this.d;
        if (s()) {
            return 0;
        }
        char cCharAt = str.charAt(this.b);
        int i = this.b;
        if (cCharAt == '%') {
            this.b = i + 1;
            return 9;
        }
        if (i > this.c - 2) {
            return 0;
        }
        try {
            int iB = by8.B(str.substring(i, i + 2).toLowerCase(Locale.US));
            this.b += 2;
            return iB;
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public void N(Typeface typeface) {
        int i = this.b;
        int i2 = 0;
        if (i != -1) {
            typeface = cy.a(typeface, i, (this.c & 2) != 0);
        }
        AppCompatTextHelper appCompatTextHelper = (AppCompatTextHelper) this.e;
        WeakReference weakReference = (WeakReference) this.d;
        if (appCompatTextHelper.m) {
            appCompatTextHelper.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i3 = appCompatTextHelper.j;
                if (zIsAttachedToWindow) {
                    textView.post(new yx(textView, typeface, i3, i2));
                } else {
                    textView.setTypeface(typeface, i3);
                }
            }
        }
    }

    public Object O(long j, boolean z) {
        Object objR = null;
        long j2 = Long.MAX_VALUE;
        while (this.c > 0) {
            long j3 = j - ((long[]) this.d)[this.b];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            objR = R();
            j2 = j3;
        }
        return objR;
    }

    public synchronized Object P() {
        return this.c == 0 ? null : R();
    }

    public synchronized Object Q(long j) {
        return O(j, true);
    }

    public Object R() {
        q4f.q(this.c > 0);
        Object[] objArr = (Object[]) this.e;
        int i = this.b;
        Object obj = objArr[i];
        objArr[i] = null;
        this.b = (i + 1) % objArr.length;
        this.c--;
        return obj;
    }

    public float S() {
        Z();
        zc0 zc0Var = (zc0) this.e;
        float fL = zc0Var.l(this.b, this.c, (String) this.d);
        if (!Float.isNaN(fL)) {
            this.b = zc0Var.b;
        }
        return fL;
    }

    public int T(int i) {
        k(i);
        int iPreceding = ((BreakIterator) this.e).preceding(i);
        return (A(iPreceding) && w(iPreceding) && !z(iPreceding)) ? T(iPreceding) : iPreceding;
    }

    public b0 U() throws IOException {
        io6 io6Var = (io6) this.d;
        int i = io6Var.read();
        if (i < 0) {
            return new b0(0);
        }
        b0 b0Var = new b0(0, false);
        do {
            a0 a0VarV = v(i);
            b0Var.d(a0VarV instanceof hs5 ? ((hs5) a0VarV).i() : a0VarV.c());
            i = io6Var.read();
        } while (i >= 0);
        return b0Var;
    }

    public void V(int i, int i2, String str) {
        if (i > i2) {
            hu5.a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            hu5.a("start must be non-negative, but was " + i);
        }
        y32 y32Var = (y32) this.e;
        int i3 = 2;
        if (y32Var == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.d).length() - i2, 64);
            String str2 = (String) this.d;
            int i4 = i - iMin;
            str2.getClass();
            str2.getChars(i4, i, cArr, 0);
            String str3 = (String) this.d;
            int i5 = iMax - iMin2;
            int i6 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i6, cArr, i5);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            y32 y32Var2 = new y32(i3);
            y32Var2.b = iMax;
            y32Var2.e = cArr;
            y32Var2.c = length;
            y32Var2.d = i5;
            this.e = y32Var2;
            this.b = i4;
            this.c = i6;
            return;
        }
        int i7 = this.b;
        int i8 = i - i7;
        int i9 = i2 - i7;
        if (i8 < 0 || i9 > y32Var.b - y32Var.d()) {
            this.d = toString();
            this.e = null;
            this.b = -1;
            this.c = -1;
            V(i, i2, str);
            return;
        }
        int length2 = str.length() - (i9 - i8);
        if (length2 > y32Var.d()) {
            int iD = length2 - y32Var.d();
            int i10 = y32Var.b * 2;
            while (i10 - y32Var.b < iD) {
                i10 *= 2;
            }
            char[] cArr2 = new char[i10];
            System.arraycopy((char[]) y32Var.e, 0, cArr2, 0, y32Var.c);
            int i11 = y32Var.b;
            int i12 = y32Var.d;
            int i13 = i11 - i12;
            int i14 = i10 - i13;
            System.arraycopy((char[]) y32Var.e, i12, cArr2, i14, (i13 + i12) - i12);
            y32Var.e = cArr2;
            y32Var.b = i10;
            y32Var.d = i14;
        }
        int i15 = y32Var.c;
        if (i8 < i15 && i9 <= i15) {
            int i16 = i15 - i9;
            char[] cArr3 = (char[]) y32Var.e;
            System.arraycopy(cArr3, i9, cArr3, y32Var.d - i16, i16);
            y32Var.c = i8;
            y32Var.d -= i16;
        } else if (i8 >= i15 || i9 < i15) {
            int iD2 = y32Var.d() + i8;
            int iD3 = y32Var.d() + i9;
            int i17 = y32Var.d;
            int i18 = iD2 - i17;
            char[] cArr4 = (char[]) y32Var.e;
            System.arraycopy(cArr4, i17, cArr4, y32Var.c, i18);
            i8 = y32Var.c + i18;
            y32Var.c = i8;
            y32Var.d = iD3;
        } else {
            y32Var.d = y32Var.d() + i9;
            y32Var.c = i8;
        }
        str.getChars(0, str.length(), (char[]) y32Var.e, i8);
        y32Var.c = str.length() + y32Var.c;
    }

    public void W(String str) {
        String strL = ij7.l(str);
        q4f.h(strL == null || ij7.h(strL), "Not an audio MIME type: %s", strL);
        this.d = strL;
    }

    public void X(String str) {
        String strL = ij7.l(str);
        q4f.h(strL == null || ij7.k(strL), "Not a video MIME type: %s", strL);
        this.e = strL;
    }

    public synchronized int Y() {
        return this.c;
    }

    public boolean Z() {
        a0();
        int i = this.b;
        if (i == this.c || ((String) this.d).charAt(i) != ',') {
            return false;
        }
        this.b++;
        a0();
        return true;
    }

    @Override // defpackage.bp9
    public void a(float f, float f2, float f3, float f4) {
        g((byte) 3);
        q(4);
        float[] fArr = (float[]) this.d;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        fArr[i] = f;
        int i3 = i + 2;
        this.c = i3;
        fArr[i2] = f2;
        int i4 = i + 3;
        this.c = i4;
        fArr[i3] = f3;
        this.c = i + 4;
        fArr[i4] = f4;
    }

    public void a0() {
        while (true) {
            int i = this.b;
            if (i >= this.c || !C(((String) this.d).charAt(i))) {
                return;
            } else {
                this.b++;
            }
        }
    }

    @Override // defpackage.bp9
    public void b(float f, float f2) {
        g((byte) 0);
        q(2);
        float[] fArr = (float[]) this.d;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        fArr[i] = f;
        this.c = i + 2;
        fArr[i2] = f2;
    }

    public void b0() {
        int i = this.b;
        int i2 = this.c;
        if (i - i2 > 0) {
            in3.j("Did not write as much data as expected.");
        } else {
            if (i - i2 >= 0) {
                return;
            }
            in3.j("Wrote more data than expected.");
        }
    }

    @Override // defpackage.bp9
    public void c(float f, float f2, float f3, float f4, float f5, float f6) {
        g((byte) 2);
        q(6);
        float[] fArr = (float[]) this.d;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        fArr[i] = f;
        int i3 = i + 2;
        this.c = i3;
        fArr[i2] = f2;
        int i4 = i + 3;
        this.c = i4;
        fArr[i3] = f3;
        int i5 = i + 4;
        this.c = i5;
        fArr[i4] = f4;
        int i6 = i + 5;
        this.c = i6;
        fArr[i5] = f5;
        this.c = i + 6;
        fArr[i6] = f6;
    }

    public void c0(byte b) throws zzfv {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.c;
        try {
            int i2 = i + 1;
            try {
                ((byte[]) this.e)[i] = b;
                this.c = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new zzfv(i, this.b, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    @Override // defpackage.bp9
    public void close() {
        g((byte) 8);
    }

    @Override // defpackage.bp9
    public void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        g((byte) ((z ? 2 : 0) | 4 | (z2 ? 1 : 0)));
        q(5);
        float[] fArr = (float[]) this.d;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        fArr[i] = f;
        int i3 = i + 2;
        this.c = i3;
        fArr[i2] = f2;
        int i4 = i + 3;
        this.c = i4;
        fArr[i3] = f3;
        int i5 = i + 4;
        this.c = i5;
        fArr[i4] = f4;
        this.c = i + 5;
        fArr[i5] = f5;
    }

    public void d0(byte[] bArr, int i, int i2) throws zzfv {
        try {
            System.arraycopy(bArr, i, (byte[]) this.e, this.c, i2);
            this.c += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfv(this.c, this.b, i2, e);
        }
    }

    @Override // defpackage.bp9
    public void e(float f, float f2) {
        g((byte) 1);
        q(2);
        float[] fArr = (float[]) this.d;
        int i = this.c;
        int i2 = i + 1;
        this.c = i2;
        fArr[i] = f;
        this.c = i + 2;
        fArr[i2] = f2;
    }

    public void e0(int i, int i2) throws zzfv {
        n0((i << 3) | 5);
        f0(i2);
    }

    public synchronized void f(Object obj, long j) {
        int i = this.c;
        if (i > 0) {
            if (j <= ((long[]) this.d)[((this.b + i) - 1) % ((Object[]) this.e).length]) {
                n();
            }
        }
        r();
        int i2 = this.b;
        int i3 = this.c;
        Object[] objArr = (Object[]) this.e;
        int length = (i2 + i3) % objArr.length;
        ((long[]) this.d)[length] = j;
        objArr[length] = obj;
        this.c = i3 + 1;
    }

    public void f0(int i) throws zzfv {
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.c = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfv(i2, this.b, 4, e);
        }
    }

    public void g(byte b) {
        int i = this.b;
        byte[] bArr = (byte[]) this.e;
        if (i == bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.e = bArr2;
            bArr = bArr2;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = b;
    }

    public void g0(int i, long j) throws zzfv {
        n0((i << 3) | 1);
        h0(j);
    }

    public int h() {
        int i = this.b;
        int i2 = this.c;
        if (i == i2) {
            return -1;
        }
        int i3 = i + 1;
        this.b = i3;
        if (i3 < i2) {
            return ((String) this.d).charAt(i3);
        }
        return -1;
    }

    public void h0(long j) throws zzfv {
        int i = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.c = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfv(i, this.b, 8, e);
        }
    }

    public orb i() {
        int i = this.b;
        return new orb((String) this.d, i, this.c, (String) this.e);
    }

    public void i0(int i, int i2) throws zzfv {
        n0(i << 3);
        j0(i2);
    }

    public void j(int i) {
        new Handler(Looper.getMainLooper()).post(new kq(this, i, 7));
    }

    public void j0(int i) throws zzfv {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            n0(i);
            return;
        }
        int i2 = this.c;
        try {
            byte[] bArr = (byte[]) this.e;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.c = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new zzfv(i2, this.b, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public void k(int i) {
        int i2 = this.b;
        int i3 = this.c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbN = ig0.n("Invalid offset: ", i, ". Valid range is [", i2, " , ");
        sbN.append(i3);
        sbN.append(']');
        hu5.a(sbN.toString());
    }

    public void k0(String str) throws zzfv {
        byte[] bArr = (byte[]) this.e;
        int i = this.c;
        try {
            int iQ0 = q0(str.length() * 3);
            int iQ1 = q0(str.length());
            if (iQ1 != iQ0) {
                int i2 = eke.a;
                n0(d.a(str));
                int i3 = this.c;
                this.c = eke.a(str, bArr, i3, bArr.length - i3);
                return;
            }
            int i4 = i + iQ1;
            this.c = i4;
            int iA = eke.a(str, bArr, i4, bArr.length - i4);
            this.c = i;
            n0((iA - i) - iQ1);
            this.c = iA;
        } catch (IndexOutOfBoundsException e) {
            throw new zzfv("CodedOutputStream was writing to a flat byte array and ran out of space.", e);
        }
    }

    public Boolean l(Object obj) {
        if (obj == null) {
            return null;
        }
        Z();
        int i = this.b;
        if (i == this.c) {
            return null;
        }
        char cCharAt = ((String) this.d).charAt(i);
        if (cCharAt != '0' && cCharAt != '1') {
            return null;
        }
        this.b++;
        return Boolean.valueOf(cCharAt == '1');
    }

    public void l0(int i, int i2) throws zzfv {
        n0((i << 3) | i2);
    }

    public float m(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        Z();
        return G();
    }

    public void m0(int i, int i2) throws zzfv {
        n0(i << 3);
        n0(i2);
    }

    public synchronized void n() {
        this.b = 0;
        this.c = 0;
        Arrays.fill((Object[]) this.e, (Object) null);
    }

    public void n0(int i) throws zzfv {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.c;
        int i3 = i & (-128);
        byte[] bArr = (byte[]) this.e;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.c = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.c = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.c = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.c = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.c = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = i8;
                }
                throw new zzfv(i3, this.b, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    public boolean o(char c) {
        int i = this.b;
        boolean z = i < this.c && ((String) this.d).charAt(i) == c;
        if (z) {
            this.b++;
        }
        return z;
    }

    public void o0(int i, long j) throws zzfv {
        n0(i << 3);
        p0(j);
    }

    public boolean p(String str) {
        int length = str.length();
        int i = this.b;
        boolean z = i <= this.c - length && ((String) this.d).substring(i, i + length).equals(str);
        if (z) {
            this.b += length;
        }
        return z;
    }

    public void p0(long j) throws zzfv {
        long j2 = j & (-128);
        int i = this.c;
        byte[] bArr = (byte[]) this.e;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.c = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.c = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.c = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.c = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.c = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.c = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.c = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.c = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.c = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.c = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new zzfv(i, this.b, 1, e);
        }
    }

    public void q(int i) {
        float[] fArr = (float[]) this.d;
        if (fArr.length < this.c + i) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.d = fArr2;
        }
    }

    public void r() {
        int length = ((Object[]) this.e).length;
        if (this.c < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.b;
        int i3 = length - i2;
        System.arraycopy((long[]) this.d, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.e, this.b, objArr, 0, i3);
        int i4 = this.b;
        if (i4 > 0) {
            System.arraycopy((long[]) this.d, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.e, 0, objArr, i3, this.b);
        }
        this.d = jArr;
        this.e = objArr;
        this.b = 0;
    }

    public boolean s() {
        return this.b == this.c;
    }

    public void t(bp9 bp9Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.b; i2++) {
            byte b = ((byte[]) this.e)[i2];
            if (b == 0) {
                float[] fArr = (float[]) this.d;
                int i3 = i + 1;
                float f = fArr[i];
                i += 2;
                bp9Var.b(f, fArr[i3]);
            } else if (b == 1) {
                float[] fArr2 = (float[]) this.d;
                int i4 = i + 1;
                float f2 = fArr2[i];
                i += 2;
                bp9Var.e(f2, fArr2[i4]);
            } else if (b == 2) {
                float[] fArr3 = (float[]) this.d;
                bp9Var.c(fArr3[i], fArr3[i + 1], fArr3[i + 2], fArr3[i + 3], fArr3[i + 4], fArr3[i + 5]);
                i += 6;
            } else if (b == 3) {
                float[] fArr4 = (float[]) this.d;
                float f3 = fArr4[i];
                float f4 = fArr4[i + 1];
                int i5 = i + 3;
                float f5 = fArr4[i + 2];
                i += 4;
                bp9Var.a(f3, f4, f5, fArr4[i5]);
            } else if (b != 8) {
                boolean z = (b & 2) != 0;
                boolean z2 = (b & 1) != 0;
                float[] fArr5 = (float[]) this.d;
                bp9Var.d(fArr5[i], fArr5[i + 1], fArr5[i + 2], z, z2, fArr5[i + 3], fArr5[i + 4]);
                i += 5;
            } else {
                bp9Var.close();
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                y32 y32Var = (y32) this.e;
                String str = (String) this.d;
                if (y32Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.b);
                sb.append((char[]) y32Var.e, 0, y32Var.c);
                char[] cArr = (char[]) y32Var.e;
                int i = y32Var.d;
                sb.append(cArr, i, y32Var.b - i);
                String str2 = (String) this.d;
                sb.append((CharSequence) str2, this.c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public int u() {
        y32 y32Var = (y32) this.e;
        String str = (String) this.d;
        if (y32Var == null) {
            return str.length();
        }
        return (y32Var.b - y32Var.d()) + (str.length() - (this.c - this.b));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0164  */
    /* JADX WARN: Code duplicated, block: B:102:0x016a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0170  */
    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x008f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x0101  */
    /* JADX WARN: Code duplicated, block: B:71:0x0109  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0119  */
    /* JADX WARN: Code duplicated, block: B:77:0x011f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0123  */
    /* JADX WARN: Code duplicated, block: B:81:0x012c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x013c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x014c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x015e  */
    public a0 v(int i) throws IOException {
        a0 a0Var;
        long j;
        long j2;
        int i2;
        int i3;
        int iMin;
        yu3 yu3Var;
        w0 w0Var;
        int i4;
        boolean z;
        ws5 ws5Var;
        w0 w0Var2;
        int i5;
        int i6 = this.b;
        byte[] bArr = (byte[]) this.e;
        int i7 = this.c;
        io6 io6Var = (io6) this.d;
        if (io6Var instanceof ws5) {
            ws5 ws5Var2 = (ws5) io6Var;
            ws5Var2.f = false;
            ws5Var2.c();
        }
        int iH = e0.h(io6Var, i);
        int i8 = io6Var.read();
        int i9 = 1;
        long j3 = 0;
        if ((i8 >>> 7) != 0) {
            if (128 == i8) {
                j2 = -1;
            } else {
                if (i8 < 0) {
                    throw new EOFException("EOF found when length expected");
                }
                if (255 == i8) {
                    cp4.n("invalid long form definite-length 0xFF");
                    return null;
                }
                int i10 = i8 & 127;
                int i11 = 0;
                long j4 = 0;
                a0Var = null;
                while (true) {
                    int i12 = io6Var.read();
                    if (i12 < 0) {
                        throw new EOFException("EOF found reading length");
                    }
                    if ((j4 >>> 55) != j3) {
                        cp4.n("long form definite-length more than 63 bits");
                        return null;
                    }
                    j = j3;
                    j4 = (j4 << 8) + ((long) i12);
                    i11++;
                    if (i11 >= i10) {
                        j2 = j4;
                        break;
                    }
                    j3 = j;
                }
            }
            i2 = 4;
            i3 = 3;
            if (j2 < j) {
                if ((i & 32) != 0) {
                    cp4.n("indefinite-length primitive encoding encountered");
                    return a0Var;
                }
                ws5Var = new ws5(io6Var, i7);
                if (i6 > 0) {
                    throw new ASN1Exception("maximum nested construction level reached");
                }
                w0Var2 = new w0(ws5Var, i6 - 1, i7, bArr);
                i5 = i & 192;
                if (i5 != 0) {
                    return new cn0(i5, iH, w0Var2);
                }
                if (iH != 3) {
                    return new um0(w0Var2);
                }
                if (iH != 4) {
                    return new xm0(w0Var2);
                }
                if (iH != 8) {
                    return new zm0(w0Var2);
                }
                if (iH != 16) {
                    zm0 zm0Var = new zm0(0);
                    zm0Var.b = w0Var2;
                    return zm0Var;
                }
                if (iH == 17) {
                    in3.i(Integer.toHexString(iH), "unknown BER object encountered: 0x");
                    return a0Var;
                }
                zm0 zm0Var2 = new zm0(i9);
                zm0Var2.b = w0Var2;
                return zm0Var2;
            }
            iMin = (int) Math.min(i7, j2);
            yu3Var = new yu3(io6Var, j2, iMin);
            if ((i & 224) == 0) {
                if (iH != 3) {
                    return new hk3(yu3Var);
                }
                if (iH != 4) {
                    xm0 xm0Var = new xm0();
                    xm0Var.b = yu3Var;
                    return xm0Var;
                }
                if (iH != 8) {
                    throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
                }
                if (iH != 16) {
                    throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
                }
                if (iH != 17) {
                    throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
                }
                rfe.b(yu3Var.d, yu3Var.b);
                try {
                    return e0.c(iH, yu3Var, bArr);
                } catch (IllegalArgumentException e) {
                    throw new ASN1Exception(e, "corrupted stream detected");
                }
            }
            if (i6 > 0) {
                throw new ASN1Exception("maximum nested construction level reached");
            }
            w0Var = new w0(yu3Var, i6 - 1, iMin, bArr);
            i4 = i & 192;
            if (i4 != 0) {
                if ((i & 32) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new kk3(i4, iH, z, w0Var);
            }
            if (iH != 3) {
                return new um0(w0Var);
            }
            if (iH != 4) {
                return new xm0(w0Var);
            }
            if (iH != 8) {
                return new zm0(w0Var);
            }
            if (iH != 16) {
                zm0 zm0Var3 = new zm0(i3);
                zm0Var3.b = w0Var;
                return zm0Var3;
            }
            if (iH == 17) {
                in3.i(Integer.toHexString(iH), "unknown DL object encountered: 0x");
                return a0Var;
            }
            zm0 zm0Var4 = new zm0(i2);
            zm0Var4.b = w0Var;
            return zm0Var4;
        }
        j2 = i8;
        j = 0;
        a0Var = null;
        i2 = 4;
        i3 = 3;
        if (j2 < j) {
            if ((i & 32) != 0) {
                cp4.n("indefinite-length primitive encoding encountered");
                return a0Var;
            }
            ws5Var = new ws5(io6Var, i7);
            if (i6 > 0) {
                throw new ASN1Exception("maximum nested construction level reached");
            }
            w0Var2 = new w0(ws5Var, i6 - 1, i7, bArr);
            i5 = i & 192;
            if (i5 != 0) {
                return new cn0(i5, iH, w0Var2);
            }
            if (iH != 3) {
                return new um0(w0Var2);
            }
            if (iH != 4) {
                return new xm0(w0Var2);
            }
            if (iH != 8) {
                return new zm0(w0Var2);
            }
            if (iH != 16) {
                zm0 zm0Var5 = new zm0(0);
                zm0Var5.b = w0Var2;
                return zm0Var5;
            }
            if (iH == 17) {
                in3.i(Integer.toHexString(iH), "unknown BER object encountered: 0x");
                return a0Var;
            }
            zm0 zm0Var6 = new zm0(i9);
            zm0Var6.b = w0Var2;
            return zm0Var6;
        }
        iMin = (int) Math.min(i7, j2);
        yu3Var = new yu3(io6Var, j2, iMin);
        if ((i & 224) == 0) {
            if (iH != 3) {
                return new hk3(yu3Var);
            }
            if (iH != 4) {
                xm0 xm0Var2 = new xm0();
                xm0Var2.b = yu3Var;
                return xm0Var2;
            }
            if (iH != 8) {
                throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
            }
            if (iH != 16) {
                throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (iH != 17) {
                throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
            }
            rfe.b(yu3Var.d, yu3Var.b);
            return e0.c(iH, yu3Var, bArr);
        }
        if (i6 > 0) {
            throw new ASN1Exception("maximum nested construction level reached");
        }
        w0Var = new w0(yu3Var, i6 - 1, iMin, bArr);
        i4 = i & 192;
        if (i4 != 0) {
            if ((i & 32) != 0) {
                z = true;
            } else {
                z = false;
            }
            return new kk3(i4, iH, z, w0Var);
        }
        if (iH != 3) {
            return new um0(w0Var);
        }
        if (iH != 4) {
            return new xm0(w0Var);
        }
        if (iH != 8) {
            return new zm0(w0Var);
        }
        if (iH != 16) {
            zm0 zm0Var7 = new zm0(i3);
            zm0Var7.b = w0Var;
            return zm0Var7;
        }
        if (iH == 17) {
            in3.i(Integer.toHexString(iH), "unknown DL object encountered: 0x");
            return a0Var;
        }
        zm0 zm0Var8 = new zm0(i2);
        zm0Var8.b = w0Var;
        return zm0Var8;
    }

    public boolean w(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!ai4.d()) {
                    return false;
                }
                ai4 ai4VarA = ai4.a();
                if (ai4VarA.c() != 1 || ai4VarA.b(i3, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean x(int i) {
        int i2 = this.b + 1;
        if (i > this.c || i2 > i) {
            return false;
        }
        return lze.h(Character.codePointBefore((CharSequence) this.d, i));
    }

    public boolean y(int i) {
        k(i);
        if (!((BreakIterator) this.e).isBoundary(i)) {
            return false;
        }
        if (A(i) && A(i - 1) && A(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.d).length() - 1 || !(z(i) || z(i + 1));
    }

    public boolean z(int i) {
        CharSequence charSequence = (CharSequence) this.d;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (x16.d(unicodeBlockOf, unicodeBlock) && x16.d(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return x16.d(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && x16.d(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    public void M(int i) {
    }

    public w0(io6 io6Var, int i, int i2, byte[] bArr) {
        this.a = 0;
        this.d = io6Var;
        this.b = i;
        this.c = i2;
        this.e = bArr;
    }

    public w0(byte[] bArr, int i) {
        this.a = 11;
        int length = bArr.length;
        if (((length - i) | i) >= 0) {
            this.e = bArr;
            this.c = 0;
            this.b = i;
        } else {
            Locale locale = Locale.US;
            in3.n(xf6.h("Array range is invalid. Buffer.length=", length, i, ", offset=0, length="));
            throw null;
        }
    }

    public /* synthetic */ w0(int i, byte b) {
        this.a = i;
    }

    public w0() {
        this.a = 8;
        this.d = new long[10];
        this.e = new Object[10];
    }

    public w0(int i, int i2, float[] fArr, float[] fArr2) {
        this.a = 4;
        this.b = i;
        q4f.f(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.d = fArr;
        this.e = fArr2;
        this.c = i2;
    }

    public w0(w0 w0Var) {
        this.a = 5;
        float[] fArr = (float[]) w0Var.d;
        this.b = fArr.length / 3;
        this.d = hhe.k(fArr);
        this.e = hhe.k((float[]) w0Var.e);
        int i = w0Var.c;
        if (i == 1) {
            this.c = 5;
        } else if (i != 2) {
            this.c = 4;
        } else {
            this.c = 6;
        }
    }

    public w0(AppCompatTextHelper appCompatTextHelper, int i, int i2, WeakReference weakReference) {
        this.a = 1;
        this.e = appCompatTextHelper;
        this.b = i;
        this.c = i2;
        this.d = weakReference;
    }

    public w0(String str) {
        this.a = 7;
        this.b = 0;
        this.c = 0;
        this.e = new zc0(1);
        String strTrim = str.trim();
        this.d = strTrim;
        this.c = strTrim.length();
    }

    public w0(int i) {
        this.a = 2;
        this.d = new cqb[i];
        this.c = 0;
    }
}
