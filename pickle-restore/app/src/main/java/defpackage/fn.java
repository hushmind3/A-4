package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.firebase.encoders.EncodingException;
import com.pickle.client.interpreter.expression.ExpressionError;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.Signature;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes.dex */
public class fn implements Continuation {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;

    public fn(int i, byte b) {
        this.a = i;
        switch (i) {
            case 3:
                this.c = new ArrayList();
                this.d = new ArrayList();
                break;
            case 12:
                this.c = new qr7(new k16[16]);
                break;
            case 21:
                this.c = new Object[8];
                this.b = 0;
                break;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                this.c = Collections.synchronizedMap(new z30(0));
                this.b = 0;
                break;
            default:
                this.c = new WeakHashMap();
                this.d = new BigInteger[8];
                this.b = 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e4, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01dc, code lost:
    
        if (r13.size() <= 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01de, code lost:
    
        r0 = new defpackage.q45(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e5, code lost:
    
        if (r0 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f7, code lost:
    
        if (r11 == 1) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01fa, code lost:
    
        if (r11 == 2) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fc, code lost:
    
        r16 = (int[]) r0.b;
        r17 = (float[]) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x020a, code lost:
    
        if (r10 == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x020c, code lost:
    
        if (r10 == 2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020e, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0221, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r16, r17, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x026a, code lost:
    
        return new defpackage.fn(r11, (android.content.res.ColorStateList) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x021b, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021e, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0225, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, (int[]) r0.b, (float[]) r0.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0237, code lost:
    
        if (r25 <= 0.0f) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0239, code lost:
    
        r20 = (int[]) r0.b;
        r21 = (float[]) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0248, code lost:
    
        if (r10 == 1) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x024b, code lost:
    
        if (r10 == 2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x024d, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x025e, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r20, r21, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0258, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x025b, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0272, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e9, code lost:
    
        if (r20 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01eb, code lost:
    
        r0 = new defpackage.q45(r6, r5, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f1, code lost:
    
        r0 = new defpackage.q45(r6, r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static fn i(int i, Resources.Theme theme, Resources resources) {
        int next;
        float f;
        int i2;
        float f2;
        int i3;
        float f3;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList b = ut2.b(resources, xml, asAttributeSet, theme);
                return new fn((Shader) null, b, b.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray j = tpe.j(resources, theme, asAttributeSet, j29.e);
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? j.getFloat(8, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? j.getFloat(9, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? j.getFloat(10, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? j.getFloat(11, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? j.getFloat(3, 0.0f) : 0.0f;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? j.getFloat(4, 0.0f) : 0.0f;
        int i4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? j.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? j.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? j.getColor(7, 0) : 0;
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null) {
            f = f4;
            i2 = j.getColor(1, 0);
        } else {
            f = f4;
            i2 = 0;
        }
        if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
            f2 = f5;
            i3 = j.getInt(6, 0);
        } else {
            f2 = f5;
            i3 = 0;
        }
        float f10 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? j.getFloat(5, 0.0f) : 0.0f;
        j.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f11 = f10;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            float f12 = f6;
            if (next2 == 1) {
                f3 = f7;
                break;
            }
            int depth2 = xml.getDepth();
            f3 = f7;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray j2 = tpe.j(resources, theme, asAttributeSet, j29.f);
                boolean hasValue = j2.hasValue(0);
                boolean hasValue2 = j2.hasValue(1);
                if (!hasValue || !hasValue2) {
                    break;
                }
                int color3 = j2.getColor(0, 0);
                float f13 = j2.getFloat(1, 0.0f);
                j2.recycle();
                arrayList2.add(Integer.valueOf(color3));
                arrayList.add(Float.valueOf(f13));
            }
            f6 = f12;
            f7 = f3;
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    }

    public static fn x(char c) {
        return new fn(new r87(new dp1(c), 17));
    }

    public static fn y(String str) {
        boolean z = false;
        q4f.c("The separator may not be the empty string.", str.length() != 0);
        return str.length() == 1 ? x(str.charAt(0)) : new fn(new hn1(str, 8, z));
    }

    public Integer A(int i) {
        int i2 = this.b + i;
        int[] iArr = (int[]) this.d;
        if (i2 < iArr.length) {
            return Integer.valueOf(iArr[i2]);
        }
        return null;
    }

    public fn B(Object obj, Object obj2) {
        int i = (this.b + 1) * 2;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, lr5.f(objArr.length, i));
        }
        if (obj == null) {
            mn5.u(mg1.h(obj2, "null key in entry: null="));
        } else if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public fn C(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.b) * 2;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, lr5.f(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            B(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public byte[] D(byte[] bArr) {
        Signature signature = (Signature) xl4.d.a.p((String) this.d, xl4.a("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"));
        ECPrivateKey eCPrivateKey = (ECPrivateKey) this.c;
        signature.initSign(eCPrivateKey);
        signature.update(bArr);
        byte[] sign = signature.sign();
        if (this.b != 1) {
            return sign;
        }
        int bitLength = ((mh4.d(eCPrivateKey.getParams().getCurve()).subtract(BigInteger.ONE).bitLength() + 7) / 8) * 2;
        if (!t3f.d(sign)) {
            mn5.m("Invalid DER encoding");
            return null;
        }
        byte[] bArr2 = new byte[bitLength];
        int i = (sign[1] & 255) >= 128 ? 3 : 2;
        int i2 = i + 1;
        int i3 = i + 2;
        int i4 = sign[i2];
        int i5 = sign[i3] == 0 ? 1 : 0;
        System.arraycopy(sign, i3 + i5, bArr2, ((bitLength / 2) - i4) + i5, i4 - i5);
        int i6 = i4 + 1 + i3;
        int i7 = i6 + 1;
        int i8 = sign[i6];
        int i9 = sign[i7] != 0 ? 0 : 1;
        System.arraycopy(sign, i7 + i9, bArr2, (bitLength - i8) + i9, i8 - i9);
        return bArr2;
    }

    public void E() {
        while (true) {
            int i = this.b;
            int[] iArr = (int[]) this.d;
            if (i >= iArr.length || !nr4.a.contains(Integer.valueOf(iArr[i]))) {
                return;
            } else {
                this.b++;
            }
        }
    }

    public List F(CharSequence charSequence) {
        charSequence.getClass();
        Iterator d = ((dya) this.d).d(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            bya byaVar = (bya) d;
            if (!byaVar.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) byaVar.next());
        }
    }

    public qw2 G() {
        Integer A;
        Integer A2;
        qw2 j = j();
        while (u("&&")) {
            j = new hw2("&&", j, j());
        }
        while (u("||")) {
            qw2 j2 = j();
            while (u("&&")) {
                j2 = new hw2("&&", j2, j());
            }
            j = new hw2("||", j, j2);
        }
        while (true) {
            E();
            Integer A3 = A(0);
            if (A3 != null && A3.intValue() == 63 && (A2 = A(1)) != null && A2.intValue() == 63) {
                this.b += 2;
                qw2 j3 = j();
                while (u("&&")) {
                    j3 = new hw2("&&", j3, j());
                }
                while (u("||")) {
                    qw2 j4 = j();
                    while (u("&&")) {
                        j4 = new hw2("&&", j4, j());
                    }
                    j3 = new hw2("||", j3, j4);
                }
                j = new hw2("??", j, j3);
            }
        }
        E();
        Integer A4 = A(0);
        if (A4 == null || A4.intValue() != 63 || ((A = A(1)) != null && A.intValue() == 63)) {
            return j;
        }
        this.b++;
        qw2 G = G();
        k(":");
        return new iw2(j, G, G());
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0239, code lost:
    
        return new defpackage.pw2(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008e, code lost:
    
        r12.b++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x009e, code lost:
    
        return new defpackage.nw2(defpackage.f86.c(r4.toString()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qw2 H() {
        b bVar;
        Integer A;
        Integer A2;
        Integer A3;
        Integer A4;
        int[] iArr = (int[]) this.d;
        E();
        Integer A5 = A(0);
        if (A5 != null && A5.intValue() == 33 && ((A4 = A(1)) == null || A4.intValue() != 61)) {
            this.b++;
            return new ow2(H());
        }
        String str = (String) this.c;
        E();
        Integer A6 = A(0);
        if (A6 == null) {
            throw new ExpressionError(ig0.i("unexpected end of input in ", str));
        }
        int intValue = A6.intValue();
        if (intValue == 40) {
            this.b++;
            qw2 G = G();
            k(")");
            return G;
        }
        if (intValue == 39) {
            this.b++;
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = this.b;
                if (i >= iArr.length) {
                    throw new ExpressionError(ig0.i("unterminated string literal in ", str));
                }
                int i2 = iArr[i];
                if (i2 == 92 && (A3 = A(1)) != null && A3.intValue() == 39) {
                    sb.append('\'');
                    this.b += 2;
                } else {
                    sb.appendCodePoint(i2);
                    this.b++;
                }
            }
        } else {
            Integer A7 = A(1);
            if (intValue == 45 && A7 != null) {
                Set set = nr4.a;
                if (nr4.c(A7.intValue())) {
                    this.b++;
                    return new nw2(f86.b(Double.valueOf(-w())));
                }
            }
            if (nr4.c(intValue)) {
                return new nw2(f86.b(Double.valueOf(w())));
            }
            if (!nr4.d(intValue)) {
                StringBuilder m = ig0.m(this.b, "unexpected character ", new String(new int[]{intValue}, 0, 1), " at ", " in ");
                m.append(str);
                throw new ExpressionError(m.toString());
            }
            ArrayList m2 = at2.m(new sf8(o()));
            Object obj = m2.get(0);
            obj.getClass();
            String str2 = ((sf8) obj).a;
            int hashCode = str2.hashCode();
            if (hashCode == 3392903) {
                if (str2.equals("null")) {
                    bVar = JsonNull.INSTANCE;
                }
                bVar = null;
            } else if (hashCode != 3569038) {
                if (hashCode == 97196323 && str2.equals("false")) {
                    bVar = f86.a(Boolean.FALSE);
                }
                bVar = null;
            } else {
                if (str2.equals("true")) {
                    bVar = f86.a(Boolean.TRUE);
                }
                bVar = null;
            }
            if (bVar != null && (((A = A(0)) == null || A.intValue() != 46) && ((A2 = A(0)) == null || A2.intValue() != 91))) {
                return new nw2(bVar);
            }
            while (true) {
                Integer A8 = A(0);
                if (A8 != null && A8.intValue() == 46) {
                    this.b++;
                    m2.add(new sf8(o()));
                } else {
                    Integer A9 = A(0);
                    if (A9 != null && A9.intValue() == 91) {
                        this.b++;
                        E();
                        Integer A10 = A(0);
                        if (A10 != null) {
                            Set set2 = nr4.a;
                            if (nr4.c(A10.intValue())) {
                                int i3 = this.b;
                                while (true) {
                                    Integer A11 = A(0);
                                    if (A11 == null) {
                                        break;
                                    }
                                    Set set3 = nr4.a;
                                    if (!nr4.c(A11.intValue())) {
                                        break;
                                    }
                                    this.b++;
                                }
                                Long C = k4b.C(10, new String(iArr, i3, this.b - i3));
                                if (C == null) {
                                    throw new ExpressionError("array index out of range at " + i3 + " in " + str);
                                }
                                m2.add(new rf8(C.longValue()));
                                k("]");
                            }
                        }
                        m2.add(new qf8(G()));
                        k("]");
                    }
                }
            }
        }
    }

    public void I(int i, boolean z) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i3 = this.b;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j = jArr[i5];
            if ((((int) j) & 33554431) == i2) {
                long j2 = 8070450532247928831L & j;
                long j3 = z ? 1L : 0L;
                jArr[i5] = j2 | (1152921504606846976L * j3) | (j3 * Long.MIN_VALUE);
                return;
            }
        }
    }

    public void J(int i, long j, int i2) {
        int i3;
        char c;
        char c2;
        long[] jArr = (long[]) this.c;
        long[] jArr2 = (long[]) this.d;
        jArr2[0] = j;
        int i4 = 1;
        while (i4 > 0) {
            i4--;
            long j2 = jArr2[i4];
            int i5 = 33554431;
            int i6 = ((int) j2) & 33554431;
            char c3 = 25;
            int i7 = ((int) (j2 >> 25)) & 33554431;
            char c4 = '2';
            int i8 = ((int) (j2 >> 50)) & 1023;
            int i9 = i8 == 1023 ? this.b : (i8 * 3) + i7;
            if (i7 < 0) {
                return;
            }
            while (i7 < jArr.length - 2 && i7 < i9) {
                int i10 = i7 + 2;
                long j3 = jArr[i10];
                if ((((int) (j3 >> c3)) & i5) == i6) {
                    long j4 = jArr[i7];
                    int i11 = i7 + 1;
                    i3 = i5;
                    c = c3;
                    long j5 = jArr[i11];
                    c2 = c4;
                    jArr[i7] = ((((int) j4) + i2) & 4294967295L) | ((((int) (j4 >> 32)) + i) << 32);
                    jArr[i11] = ((((int) j5) + i2) & 4294967295L) | ((((int) (j5 >> 32)) + i) << 32);
                    jArr[i10] = (((j3 >> 63) & 1) << 60) | j3;
                    if ((((int) (j3 >> c2)) & 1023) > 0) {
                        int i12 = r69.b;
                        jArr2[i4] = ((-1125899873288193L) & j3) | (((i7 + 3) & i3) << c);
                        i4++;
                    }
                } else {
                    i3 = i5;
                    c = c3;
                    c2 = c4;
                }
                i7 += 3;
                i5 = i3;
                c3 = c;
                c4 = c2;
            }
        }
    }

    public void K(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        int i;
        ECPublicKey eCPublicKey = (ECPublicKey) this.c;
        boolean z = false;
        if (this.b == 1) {
            if (bArr.length != ((mh4.d(eCPublicKey.getParams().getCurve()).subtract(BigInteger.ONE).bitLength() + 7) / 8) * 2) {
                mn5.m("Invalid signature");
                return;
            }
            if (bArr.length % 2 != 0 || bArr.length == 0 || bArr.length > 132) {
                mn5.m("Invalid IEEE_P1363 encoding");
                return;
            }
            byte[] e = t3f.e(Arrays.copyOf(bArr, bArr.length / 2));
            byte[] e2 = t3f.e(Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length));
            int length = e.length + 4 + e2.length;
            if (length >= 128) {
                bArr3 = new byte[length + 3];
                bArr3[0] = 48;
                bArr3[1] = -127;
                bArr3[2] = (byte) length;
                i = 3;
            } else {
                bArr3 = new byte[length + 2];
                bArr3[0] = 48;
                bArr3[1] = (byte) length;
                i = 2;
            }
            int i2 = i + 1;
            bArr3[i] = 2;
            int i3 = i + 2;
            bArr3[i2] = (byte) e.length;
            System.arraycopy(e, 0, bArr3, i3, e.length);
            int length2 = i3 + e.length;
            bArr3[length2] = 2;
            bArr3[length2 + 1] = (byte) e2.length;
            System.arraycopy(e2, 0, bArr3, length2 + 2, e2.length);
            bArr = bArr3;
        }
        if (!t3f.d(bArr)) {
            mn5.m("Invalid signature");
            return;
        }
        Signature signature = (Signature) xl4.d.a.p((String) this.d, xl4.a("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"));
        signature.initVerify(eCPublicKey);
        signature.update(bArr2);
        try {
            z = signature.verify(bArr);
        } catch (RuntimeException unused) {
        }
        if (z) {
            return;
        }
        mn5.m("Invalid signature");
    }

    public void L(int i, kotlin.jvm.functions.Function4<Object, Object, Object, Object, Object> s75Var) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.c;
        int i3 = this.b;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                s75Var.invoke(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }

    public void M(String str, Feature feature) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            if (i2 < 0) {
                in3.h("cannot store more than MAX_VALUE elements");
                return;
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int highestOneBit = Integer.highestOneBit(i2 - 1);
                i3 = highestOneBit + highestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            objArr = Arrays.copyOf(objArr, i3);
            this.c = objArr;
        }
        int i4 = this.b;
        int i5 = i4 + i4;
        objArr[i5] = str;
        objArr[i5 + 1] = feature;
        this.b = i4 + 1;
    }

    public void N(String str, cn6 cn6Var) {
        Map map = (Map) this.c;
        if (map.containsKey(str)) {
            in3.n(je3.l(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
            return;
        }
        map.put(str, cn6Var);
        if (this.b > 0) {
            new cl7(Looper.getMainLooper(), 3).post(new ti5(3, this, cn6Var, str));
        }
    }

    public void O(Bundle bundle) {
        this.b = 1;
        this.d = bundle;
        for (Map.Entry entry : ((Map) this.c).entrySet()) {
            ((cn6) entry.getValue()).onCreate(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public byte[] P(int i) {
        a7e a7eVar;
        k18 k18Var;
        zyd zydVar = zyd.C1;
        qq9 qq9Var = (qq9) this.c;
        ((yk3) this.d).i = Boolean.valueOf(1 == (i ^ 1));
        yk3 yk3Var = (yk3) this.d;
        yk3Var.g = Boolean.FALSE;
        qq9Var.a = new s5f(yk3Var);
        try {
            m7f.l();
            if (i == 0) {
                c0f c0fVar = new c0f(qq9Var);
                b86 b86Var = new b86();
                zydVar.u(b86Var);
                b86Var.d = true;
                StringWriter stringWriter = new StringWriter();
                try {
                    w96 w96Var = new w96(stringWriter, b86Var.a, b86Var.b, b86Var.c, b86Var.d);
                    w96Var.f(c0fVar);
                    w96Var.h();
                    w96Var.b.flush();
                } catch (IOException unused) {
                }
                return stringWriter.toString().getBytes("utf-8");
            }
            c0f c0fVar2 = new c0f(qq9Var);
            g7e g7eVar = new g7e(0);
            zydVar.u(g7eVar);
            HashMap hashMap = new HashMap(g7eVar.b);
            HashMap hashMap2 = new HashMap(g7eVar.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a7eVar = new a7e(byteArrayOutputStream, hashMap, hashMap2);
                k18Var = (k18) hashMap.get(c0f.class);
            } catch (IOException unused2) {
            }
            if (k18Var == null) {
                throw new EncodingException("No encoder for ".concat(String.valueOf(c0f.class)));
            }
            k18Var.a(c0fVar2, a7eVar);
            return byteArrayOutputStream.toByteArray();
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    public void Q(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.c).entrySet()) {
            Bundle bundle2 = new Bundle();
            ((cn6) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // defpackage.zr0
    public yr0 a(xs4 xs4Var, long j) {
        long j2;
        long position = xs4Var.getPosition();
        int min = (int) Math.min(112800L, xs4Var.getLength() - position);
        yc8 yc8Var = (yc8) this.d;
        yc8Var.J(min);
        xs4Var.B(yc8Var.a, 0, min);
        int i = yc8Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (yc8Var.a() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = yc8Var.a;
            int i2 = yc8Var.b;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long c = hpe.c(yc8Var, i2, this.b);
            if (c != j2) {
                long b = ((qnb) this.c).b(c);
                if (b > j) {
                    return j5 == j2 ? new yr0(b, -1, position) : new yr0(-9223372036854775807L, 0, position + j4);
                }
                j5 = b;
                if (100000 + j5 > j) {
                    return new yr0(-9223372036854775807L, 0, position + i2);
                }
                j4 = i2;
            }
            yc8Var.M(i3);
            j3 = i3;
        }
        return j5 != j2 ? new yr0(j5, -2, position + j3) : yr0.d;
    }

    public synchronized void b(BigInteger bigInteger) {
        ((WeakHashMap) this.c).put(bigInteger, Boolean.TRUE);
        BigInteger[] bigIntegerArr = (BigInteger[]) this.d;
        int i = this.b;
        bigIntegerArr[i] = bigInteger;
        this.b = (i + 1) % bigIntegerArr.length;
    }

    public void c(int i, nj6 nj6Var) {
        if (i < 0) {
            ju5.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        k16 k16Var = new k16(this.b, i, nj6Var);
        this.b += i;
        ((qr7) this.c).b(k16Var);
    }

    public qw2 d() {
        qw2 v = v();
        while (true) {
            E();
            Integer A = A(0);
            if ((A != null && A.intValue() == 43) || (A != null && A.intValue() == 45)) {
                this.b++;
                v = new hw2(String.valueOf((char) A.intValue()), v, v());
            }
        }
        return v;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0106 A[LOOP:0: B:58:0x0104->B:59:0x0106, LOOP_END] */
    @Override // defpackage.gq8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hq8 e(hq8 hq8Var) {
        be4 be4Var;
        be4[] be4VarArr;
        be4[] be4VarArr2;
        int length;
        int i;
        be4 be4Var2;
        int i2;
        be4[] be4VarArr3;
        be4[] be4VarArr4;
        l3f l3fVar = null;
        pac pacVar = hq8Var instanceof pac ? (pac) hq8Var : null;
        int max = Math.max(2, Math.min(16, this.b));
        int i3 = 1 << (max - 2);
        if (pacVar != null && pacVar.f >= Math.max(pacVar.b, max) && (be4VarArr3 = pacVar.c) != null && be4VarArr3.length >= i3 && (be4VarArr4 = pacVar.d) != null && be4VarArr4.length >= i3) {
            int i4 = pacVar.a;
            if (i4 > 0) {
                pacVar.a = i4 - 1;
            }
            return pacVar;
        }
        pac pacVar2 = new pac();
        if (pacVar != null) {
            int i5 = pacVar.a;
            if (i5 > 0) {
                i5--;
                pacVar.a = i5;
            }
            pacVar2.a = i5;
            pacVar2.b = pacVar.b;
            be4VarArr = pacVar.c;
            be4VarArr2 = pacVar.d;
            be4Var = pacVar.e;
        } else {
            be4Var = null;
            be4VarArr = null;
            be4VarArr2 = null;
        }
        int min = Math.min(16, Math.max(pacVar2.b, max));
        int i6 = 1 << (min - 2);
        int i7 = 0;
        if (be4VarArr == null) {
            be4VarArr = d3f.d;
            length = 0;
        } else {
            length = be4VarArr.length;
        }
        if (length < i6) {
            be4[] be4VarArr5 = new be4[i6];
            System.arraycopy(be4VarArr, 0, be4VarArr5, 0, be4VarArr.length);
            if (i6 == 1) {
                be4VarArr5[0] = ((be4) this.c).l();
            } else {
                if (length == 0) {
                    be4VarArr5[0] = (be4) this.c;
                    i = 1;
                } else {
                    i = length;
                }
                if (i6 == 2) {
                    be4VarArr5[1] = ((be4) this.c).s();
                } else {
                    be4 be4Var3 = be4VarArr5[i - 1];
                    if (be4Var == null) {
                        be4Var = be4VarArr5[0].u();
                        if (!be4Var.i() && ((jd4) this.d).a.a() == 1 && ((jd4) this.d).l() >= 64 && ((i2 = ((jd4) this.d).f) == 2 || i2 == 3 || i2 == 4)) {
                            l3fVar = be4Var.g();
                            be4Var2 = ((jd4) this.d).e(be4Var.b, be4Var.f());
                            l3f M = l3fVar.M();
                            be4Var3 = be4Var3.p(M).q(M.B(l3fVar));
                            if (length == 0) {
                                be4VarArr5[0] = be4Var3;
                            }
                            while (i < i6) {
                                be4Var3 = be4Var3.a(be4Var2);
                                be4VarArr5[i] = be4Var3;
                                i++;
                            }
                        }
                    }
                    be4Var2 = be4Var;
                    while (i < i6) {
                    }
                }
                ((jd4) this.d).p(be4VarArr5, length, i6 - length, l3fVar);
            }
            be4VarArr = be4VarArr5;
        }
        if (be4VarArr2 == null) {
            be4VarArr2 = new be4[i6];
        } else {
            int length2 = be4VarArr2.length;
            if (length2 < i6) {
                be4[] be4VarArr6 = new be4[i6];
                System.arraycopy(be4VarArr2, 0, be4VarArr6, 0, be4VarArr2.length);
                i7 = length2;
                be4VarArr2 = be4VarArr6;
            } else {
                i7 = length2;
            }
        }
        while (i7 < i6) {
            be4VarArr2[i7] = be4VarArr[i7].k();
            i7++;
        }
        pacVar2.c = be4VarArr;
        pacVar2.d = be4VarArr2;
        pacVar2.e = be4Var;
        pacVar2.f = min;
        return pacVar2;
    }

    public void f() {
        ar2 ar2Var;
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            w94.a(drawable);
        }
        if (drawable == null || (ar2Var = (ar2) this.d) == null) {
            return;
        }
        int[] drawableState = imageView.getDrawableState();
        PorterDuff.Mode mode = ex.b;
        pd9.i(drawable, ar2Var, drawableState);
    }

    public k99 g(boolean z) {
        k99 k99Var;
        vr5 vr5Var;
        vr5 vr5Var2;
        if (z && (vr5Var2 = (vr5) this.d) != null) {
            throw vr5Var2.a();
        }
        int i = this.b;
        Object[] objArr = (Object[]) this.c;
        if (i == 0) {
            k99Var = k99.g;
        } else if (i == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            k99Var = new k99(1, null, objArr);
        } else {
            q4f.m(i, objArr.length >> 1);
            Object k = k99.k(objArr, i, as5.n(i), 0);
            if (k instanceof Object[]) {
                Object[] objArr2 = (Object[]) k;
                this.d = (vr5) objArr2[2];
                Object obj = objArr2[0];
                int intValue = ((Integer) objArr2[1]).intValue();
                objArr = Arrays.copyOf(objArr, intValue * 2);
                k = obj;
                i = intValue;
            }
            k99Var = new k99(i, k, objArr);
        }
        if (!z || (vr5Var = (vr5) this.d) == null) {
            return k99Var;
        }
        throw vr5Var.a();
    }

    public wr5 h() {
        return g(false);
    }

    public qw2 j() {
        Integer A;
        hw2 hw2Var;
        Integer A2;
        qw2 z = z();
        while (true) {
            E();
            Integer A3 = A(0);
            if (A3 != null && A3.intValue() == 61 && (A2 = A(1)) != null && A2.intValue() == 61) {
                this.b += 2;
                hw2Var = new hw2("==", z, z());
            } else {
                Integer A4 = A(0);
                if (A4 != null && A4.intValue() == 33 && (A = A(1)) != null && A.intValue() == 61) {
                    this.b += 2;
                    hw2Var = new hw2("!=", z, z());
                }
            }
            z = hw2Var;
        }
        return z;
    }

    public void k(String str) {
        if (u(str)) {
            return;
        }
        int i = this.b;
        String str2 = (String) this.c;
        StringBuilder m = ig0.m(i, "expected ", str, " at ", " in ");
        m.append(str2);
        throw new ExpressionError(m.toString());
    }

    public k16 l(int i) {
        if (i < 0 || i >= this.b) {
            StringBuilder m = qz3.m(i, "Index ", ", size ");
            m.append(this.b);
            ju5.e(m.toString());
        }
        k16 k16Var = (k16) this.d;
        if (k16Var != null) {
            int i2 = k16Var.a;
            if (i < k16Var.b + i2 && i2 <= i) {
                return k16Var;
            }
        }
        qr7 qr7Var = (qr7) this.c;
        k16 k16Var2 = (k16) qr7Var.a[aae.a(i, qr7Var)];
        this.d = k16Var2;
        return k16Var2;
    }

    public Object m(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public int n() {
        int i = this.b;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    public String o() {
        Integer A = A(0);
        if (A != null) {
            Set set = nr4.a;
            if (nr4.d(A.intValue())) {
                int i = this.b;
                while (true) {
                    Integer A2 = A(0);
                    if (A2 == null) {
                        break;
                    }
                    Set set2 = nr4.a;
                    int intValue = A2.intValue();
                    if (!nr4.d(intValue) && !nr4.c(intValue)) {
                        break;
                    }
                    this.b++;
                }
                return new String((int[]) this.d, i, this.b - i);
            }
        }
        throw new ExpressionError("expected identifier at " + this.b + " in " + ((String) this.c));
    }

    public void p(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, int i7) {
        long[] jArr = (long[]) this.c;
        int i8 = this.b;
        int i9 = i8 + 3;
        this.b = i9;
        int length = jArr.length;
        if (length <= i9) {
            int max = Math.max(length * 2, i9);
            this.c = Arrays.copyOf(jArr, max);
            this.d = Arrays.copyOf((long[]) this.d, max);
        }
        long[] jArr2 = (long[]) this.c;
        jArr2[i8] = (i2 << 32) | (i3 & 4294967295L);
        jArr2[i8 + 1] = (i4 << 32) | (i5 & 4294967295L);
        int i10 = i6 & 33554431;
        jArr2[i8 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (Math.min(0, 1023) << 50) | (i10 << 25) | (i & 33554431);
        if (i6 < 0) {
            return;
        }
        for (int i11 = i7 != -1 ? i7 : i8 - 3; i11 >= 0; i11 -= 3) {
            int i12 = i11 + 2;
            long j = jArr2[i12];
            if ((((int) j) & 33554431) == i10) {
                int i13 = (i8 - i11) / 3;
                int i14 = r69.b;
                jArr2[i12] = (Math.min(i13, 1023) << 50) | (j & (-1151795604700004353L));
                return;
            }
        }
    }

    @Override // defpackage.zr0
    public void r() {
        yc8 yc8Var = (yc8) this.d;
        byte[] bArr = m1c.b;
        yc8Var.K(bArr, bArr.length);
    }

    public boolean s() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = p29.f;
        tz9 C = tz9.C(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) C.c;
        Context context2 = imageView.getContext();
        TypedArray typedArray2 = (TypedArray) C.c;
        WeakHashMap weakHashMap = s7c.a;
        p7c.b(imageView, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = hyc.e(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                w94.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(C.q(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(w94.b(typedArray.getInt(3, -1), null));
            }
            C.G();
        } catch (Throwable th) {
            C.G();
            throw th;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        int i = this.a;
        uzd uzdVar = uzd.a;
        switch (i) {
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                yee yeeVar = (yee) this.c;
                n1d n1dVar = (n1d) this.d;
                int i2 = this.b;
                ube ubeVar = (ube) yeeVar.a;
                ubeVar.getClass();
                g1d p = h1d.p();
                p.i();
                ((h1d) p.b).q(1);
                m2d p2 = n2d.p();
                ArrayList a = noe.a(n1dVar.b);
                p2.i();
                ((n2d) p2.b).q(a);
                n2d n2dVar = (n2d) p2.d();
                p.i();
                ((h1d) p.b).r(n2dVar);
                h1d h1dVar = (h1d) p.d();
                q2d b = ubeVar.b();
                b.k(5);
                b.i();
                ((r2d) b.b).s(h1dVar);
                r2d r2dVar = (r2d) b.d();
                b1d j = v5f.j(ubeVar.b, i2, uzdVar);
                j.n(1);
                j.k(r2dVar);
                j.m(ubeVar.c.a());
                AutocompleteSessionToken autocompleteSessionToken = n1dVar.c;
                if (autocompleteSessionToken != null) {
                    String autocompleteSessionToken2 = autocompleteSessionToken.toString();
                    j.i();
                    ((c1d) j.b).w(autocompleteSessionToken2);
                }
                ubeVar.a.b(j);
                "GetPlace".concat("Duration");
                "GetPlace".concat("Battery");
                return (tid) task.getResult();
            default:
                yee yeeVar2 = (yee) this.c;
                vh0 vh0Var = (vh0) this.d;
                int i3 = this.b;
                ube ubeVar2 = (ube) yeeVar2.a;
                ubeVar2.getClass();
                rzc p3 = szc.p();
                List<String> list = vh0Var.g;
                Integer num = vh0Var.h;
                if (!list.isEmpty()) {
                    for (String str : list) {
                        p3.i();
                        ((szc) p3.b).q(str);
                    }
                }
                if (num != null) {
                    int intValue = num.intValue();
                    p3.i();
                    ((szc) p3.b).r(intValue);
                }
                szc szcVar = (szc) p3.d();
                o0d p4 = p0d.p();
                p4.i();
                ((p0d) p4.b).q(szcVar);
                p0d p0dVar = (p0d) p4.d();
                q2d b2 = ubeVar2.b();
                b2.k(6);
                b2.i();
                ((r2d) b2.b).t(p0dVar);
                r2d r2dVar2 = (r2d) b2.d();
                b1d j2 = v5f.j(ubeVar2.b, i3, uzdVar);
                j2.n(1);
                j2.k(r2dVar2);
                j2.m(ubeVar2.c.a());
                AutocompleteSessionToken autocompleteSessionToken3 = vh0Var.f;
                if (autocompleteSessionToken3 != null) {
                    String autocompleteSessionToken4 = autocompleteSessionToken3.toString();
                    j2.i();
                    ((c1d) j2.b).w(autocompleteSessionToken4);
                }
                ubeVar2.a.b(j2);
                "FindAutocompletePredictionsOnePlatform".concat("Duration");
                "FindAutocompletePredictionsOnePlatform".concat("Battery");
                return (zce) task.getResult();
        }
    }

    public boolean u(String str) {
        E();
        int[] array = str.codePoints().toArray();
        int length = this.b + array.length;
        int[] iArr = (int[]) this.d;
        if (length <= iArr.length) {
            int length2 = array.length;
            for (int i = 0; i < length2; i++) {
                if (iArr[this.b + i] == array[i]) {
                }
            }
            this.b += array.length;
            return true;
        }
        return false;
    }

    public qw2 v() {
        qw2 H = H();
        while (true) {
            E();
            Integer A = A(0);
            if ((A != null && A.intValue() == 42) || ((A != null && A.intValue() == 47) || (A != null && A.intValue() == 37))) {
                this.b++;
                H = new hw2(String.valueOf((char) A.intValue()), H, H());
            }
        }
        return H;
    }

    public double w() {
        Integer A;
        int i = this.b;
        while (true) {
            Integer A2 = A(0);
            if (A2 == null) {
                break;
            }
            Set set = nr4.a;
            if (!nr4.c(A2.intValue())) {
                break;
            }
            this.b++;
        }
        Integer A3 = A(0);
        if (A3 != null && A3.intValue() == 46 && (A = A(1)) != null) {
            Set set2 = nr4.a;
            if (nr4.c(A.intValue())) {
                this.b++;
                while (true) {
                    Integer A4 = A(0);
                    if (A4 == null) {
                        break;
                    }
                    Set set3 = nr4.a;
                    if (!nr4.c(A4.intValue())) {
                        break;
                    }
                    this.b++;
                }
            }
        }
        Double m = j4b.m(new String((int[]) this.d, i, this.b - i));
        if (m != null) {
            return m.doubleValue();
        }
        throw new ExpressionError(ig0.i("invalid number literal in ", (String) this.c));
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0057, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qw2 z() {
        Integer A;
        hw2 hw2Var;
        qw2 d = d();
        while (true) {
            E();
            Integer A2 = A(0);
            if ((A2 != null && A2.intValue() == 60) || (A2 != null && A2.intValue() == 62)) {
                String valueOf = String.valueOf((char) A2.intValue());
                Integer A3 = A(1);
                if (A3 != null && A3.intValue() == 61) {
                    this.b += 2;
                    hw2Var = new hw2(x7b.p(valueOf, "="), d, d());
                } else {
                    this.b++;
                    hw2Var = new hw2(valueOf, d, d());
                }
                d = hw2Var;
            } else if (A2 != null && A2.intValue() == 105 && (A = A(1)) != null && A.intValue() == 110) {
                Integer A4 = A(2);
                if (A4 != null) {
                    Set set = nr4.a;
                    int intValue = A4.intValue();
                    if (nr4.d(intValue) || nr4.c(intValue)) {
                        break;
                    }
                }
                this.b += 2;
                d = new hw2("in", d, d());
            }
        }
        return d;
    }

    public fn(int i, be4 be4Var, jd4 jd4Var) {
        this.a = 20;
        this.b = i;
        this.c = be4Var;
        this.d = jd4Var;
    }

    public fn(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = 24;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ fn(yee yeeVar, Object obj, int i, qbe qbeVar, int i2) {
        this.a = i2;
        this.c = yeeVar;
        this.d = obj;
        this.b = i;
    }

    public fn(qq9 qq9Var, int i) {
        this.a = 27;
        this.d = new yk3();
        this.c = qq9Var;
        m7f.l();
        this.b = i;
    }

    public fn(String str, String[] strArr) {
        String sb;
        this.a = 11;
        if (strArr.length == 0) {
            sb = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            sb = sb2.toString();
        }
        this.d = sb;
        this.c = str;
        p4f.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        int i = 2;
        while (i <= 7 && !Log.isLoggable((String) this.c, i)) {
            i++;
        }
        this.b = i;
    }

    public fn(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.a = 0;
        this.c = arrayList;
        this.b = i;
        this.d = motionEvent;
        if (arrayList.isEmpty()) {
            in3.n("changes cannot be empty");
            throw null;
        }
    }

    public fn(ImageView imageView) {
        this.a = 1;
        this.b = 0;
        this.c = imageView;
    }

    public fn(ECPrivateKey eCPrivateKey, int i, int i2) {
        this.a = 6;
        if (x7b.c(2)) {
            this.c = eCPrivateKey;
            m2c.e(i);
            this.d = qz3.v(i).concat("withECDSA");
            this.b = i2;
            return;
        }
        mn5.m("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        throw null;
    }

    public fn(ECPublicKey eCPublicKey, int i, int i2) {
        this.a = 7;
        if (x7b.c(2)) {
            mh4.b(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
            m2c.e(i);
            this.d = qz3.v(i).concat("withECDSA");
            this.c = eCPublicKey;
            this.b = i2;
            return;
        }
        mn5.m("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        throw null;
    }

    public fn(zq9 zq9Var) {
        this.a = 16;
        this.c = new SparseArray();
        this.d = zq9Var;
        this.b = -1;
    }

    public fn(Shader shader, ColorStateList colorStateList, int i) {
        this.a = 5;
        this.c = shader;
        this.d = colorStateList;
        this.b = i;
    }

    public fn(Context context, af6 af6Var) {
        this.a = 13;
        e2f e2fVar = e2f.y1;
        this.c = context;
        this.d = e2fVar;
        this.b = 1;
    }

    public fn(int i, qnb qnbVar) {
        this.a = 18;
        this.b = i;
        this.c = qnbVar;
        this.d = new yc8();
    }

    public fn(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List unmodifiableList;
        this.a = 19;
        this.b = i2;
        if (arrayList == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.c = unmodifiableList;
        this.d = bArr;
    }

    public fn(dya dyaVar) {
        this.a = 17;
        bp1 bp1Var = bp1.d;
        this.d = dyaVar;
        this.c = bp1Var;
        this.b = Integer.MAX_VALUE;
    }

    public fn(String str) {
        this.a = 9;
        str.getClass();
        this.c = str;
        int[] array = str.codePoints().toArray();
        array.getClass();
        this.d = array;
    }

    public fn(v7c v7cVar) {
        this.a = 4;
        this.c = v7cVar;
    }

    public fn(int i) {
        this.a = 10;
        this.c = new Object[i * 2];
        this.b = 0;
    }

    public fn(ul4 ul4Var) {
        this.a = 8;
        this.d = bfe.c(150, new zl3(this, 25));
        this.c = ul4Var;
    }
}
