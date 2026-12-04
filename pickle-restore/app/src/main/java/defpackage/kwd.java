package defpackage;

import android.content.res.TypedArray;
import android.os.Parcel;
import android.view.View;
import androidx.compose.runtime.j;
import androidx.media3.common.VideoFrameProcessingException;
import com.google.android.gms.internal.play_billing.e;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.widget.internal.placedetails.photoviewer.PlacesLightboxActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.annotation.Annotation;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import livekit.org.webrtc.Logging;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kwd implements w5, h5c, tz8, tra, Continuation {
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    public kwd(int i) {
        this.a = i;
        switch (i) {
            case 8:
                this.c = new ArrayList();
                this.b = 0;
                break;
            case 11:
                this.c = j.c(0);
                break;
            case 13:
                this.c = new LinkedHashMap();
                break;
            case 17:
                this.c = new yc8(8);
                break;
            default:
                this.c = new Object();
                break;
        }
    }

    @Override // defpackage.h5c
    public void a(VideoFrameProcessingException videoFrameProcessingException) {
        vp7 vp7Var = (vp7) this.c;
        vp7Var.e.execute(new u77(9, vp7Var, videoFrameProcessingException));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:97:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void d(o76 o76Var) {
        Method[] methodArr;
        Object obj;
        String str;
        Class cls;
        int i;
        int i2;
        uc tcVar;
        uc ucVarB;
        boolean z;
        String str2;
        uc tcVar2;
        uc ucVarB2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Class<?> superclass = o76Var.getClass();
        while (superclass != Object.class) {
            Method[] declaredMethods = superclass.getDeclaredMethods();
            int i3 = 0;
            for (int length = declaredMethods.length; i3 < length; length = length) {
                Method method = declaredMethods[i3];
                boolean zIsAnnotationPresent = method.isAnnotationPresent(ynb.class);
                Class<o76> cls2 = o76.class;
                Class cls3 = Void.TYPE;
                if (zIsAnnotationPresent) {
                    method.setAccessible(true);
                    Type genericReturnType = method.getGenericReturnType();
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                    i = 0;
                    if (genericParameterTypes.length >= 2 && genericParameterTypes[0] == ba6.class && genericReturnType == cls3) {
                        int length2 = genericParameterTypes.length;
                        int i4 = 2;
                        while (true) {
                            if (i4 < length2) {
                                int i5 = length2;
                                Type type = genericParameterTypes[i4];
                                methodArr = declaredMethods;
                                if ((type instanceof ParameterizedType) && ((ParameterizedType) type).getRawType() == cls2) {
                                    i4++;
                                    length2 = i5;
                                    declaredMethods = methodArr;
                                }
                            } else {
                                methodArr = declaredMethods;
                                obj = "Nullable";
                                str2 = "Unexpected signature for ";
                                tcVar2 = new sc(genericParameterTypes[1], l1c.e(parameterAnnotations[1]), o76Var, method, genericParameterTypes.length, 2, true, 0);
                                cls = cls3;
                            }
                            ucVarB2 = vc.b(arrayList, tcVar2.a, tcVar2.b);
                            if (ucVarB2 == null) {
                                StringBuilder sb = new StringBuilder("Conflicting @ToJson methods:\n    ");
                                sb.append(ucVarB2.d);
                                zq9.n(sb, "\n    ", tcVar2.d);
                                return;
                            }
                            arrayList.add(tcVar2);
                            str = str2;
                        }
                    } else {
                        methodArr = declaredMethods;
                    }
                    obj = "Nullable";
                    str2 = "Unexpected signature for ";
                    if (genericParameterTypes.length != 1 || genericReturnType == cls3) {
                        mn5.y(str2, method, ".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
                        return;
                    }
                    Set set = l1c.a;
                    Set setE = l1c.e(method.getAnnotations());
                    Set setE2 = l1c.e(parameterAnnotations[0]);
                    Annotation[] annotationArr = parameterAnnotations[0];
                    int length3 = annotationArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            z2 = false;
                            break;
                        } else {
                            if (annotationArr[i6].annotationType().getSimpleName().equals(obj)) {
                                z2 = true;
                                break;
                            }
                            i6++;
                        }
                    }
                    cls = cls3;
                    tcVar2 = new tc(genericParameterTypes[0], setE2, o76Var, method, genericParameterTypes.length, z2, genericParameterTypes, genericReturnType, setE2, setE, 0);
                    ucVarB2 = vc.b(arrayList, tcVar2.a, tcVar2.b);
                    if (ucVarB2 == null) {
                        StringBuilder sb2 = new StringBuilder("Conflicting @ToJson methods:\n    ");
                        sb2.append(ucVarB2.d);
                        zq9.n(sb2, "\n    ", tcVar2.d);
                        return;
                    }
                    arrayList.add(tcVar2);
                    str = str2;
                } else {
                    methodArr = declaredMethods;
                    obj = "Nullable";
                    cls2 = cls2;
                    str = "Unexpected signature for ";
                    cls = cls3;
                    i = 0;
                }
                if (method.isAnnotationPresent(z65.class)) {
                    method.setAccessible(true);
                    String str3 = str;
                    Type genericReturnType2 = method.getGenericReturnType();
                    Set set2 = l1c.a;
                    Set setE3 = l1c.e(method.getAnnotations());
                    Type[] genericParameterTypes2 = method.getGenericParameterTypes();
                    Annotation[][] parameterAnnotations2 = method.getParameterAnnotations();
                    if (genericParameterTypes2.length < 1 || genericParameterTypes2[i] != c96.class || genericReturnType2 == cls) {
                        i2 = i3;
                    } else {
                        int length4 = genericParameterTypes2.length;
                        int i7 = 1;
                        while (true) {
                            if (i7 < length4) {
                                int i8 = length4;
                                Type type2 = genericParameterTypes2[i7];
                                i2 = i3;
                                if ((type2 instanceof ParameterizedType) && ((ParameterizedType) type2).getRawType() == cls2) {
                                    i7++;
                                    length4 = i8;
                                    i3 = i2;
                                }
                            } else {
                                i2 = i3;
                                tcVar = new sc(genericReturnType2, setE3, o76Var, method, genericParameterTypes2.length, 1, true, 1);
                            }
                            ucVarB = vc.b(arrayList2, tcVar.a, tcVar.b);
                            if (ucVarB == null) {
                                StringBuilder sb3 = new StringBuilder("Conflicting @FromJson methods:\n    ");
                                sb3.append(ucVarB.d);
                                zq9.n(sb3, "\n    ", tcVar.d);
                                return;
                            }
                            arrayList2.add(tcVar);
                        }
                    }
                    if (genericParameterTypes2.length != 1 || genericReturnType2 == cls) {
                        mn5.y(str3, method, ".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
                        return;
                    }
                    Set setE4 = l1c.e(parameterAnnotations2[i]);
                    Annotation[] annotationArr2 = parameterAnnotations2[i];
                    int length5 = annotationArr2.length;
                    int i9 = i;
                    while (true) {
                        if (i9 >= length5) {
                            z = i;
                            break;
                        } else {
                            if (annotationArr2[i9].annotationType().getSimpleName().equals(obj)) {
                                z = 1;
                                break;
                            }
                            i9++;
                        }
                    }
                    tcVar = new tc(genericReturnType2, setE3, o76Var, method, genericParameterTypes2.length, z, genericParameterTypes2, genericReturnType2, setE4, setE3, 1);
                    ucVarB = vc.b(arrayList2, tcVar.a, tcVar.b);
                    if (ucVarB == null) {
                        StringBuilder sb4 = new StringBuilder("Conflicting @FromJson methods:\n    ");
                        sb4.append(ucVarB.d);
                        zq9.n(sb4, "\n    ", tcVar.d);
                        return;
                    }
                    arrayList2.add(tcVar);
                } else {
                    i2 = i3;
                }
                i3 = i2 + 1;
                superclass = superclass;
                declaredMethods = methodArr;
            }
            superclass = superclass.getSuperclass();
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            in3.n("Expected at least one @ToJson or @FromJson method on ".concat(o76Var.getClass().getName()));
            return;
        }
        vc vcVar = new vc(arrayList, arrayList2);
        ArrayList arrayList3 = (ArrayList) this.c;
        int i10 = this.b;
        this.b = i10 + 1;
        arrayList3.add(i10, vcVar);
    }

    public void f(jf9 jf9Var) {
        ArrayList arrayList = yl7.d;
        vl7 vl7Var = new vl7(jf9Var);
        ArrayList arrayList2 = (ArrayList) this.c;
        int i = this.b;
        this.b = i + 1;
        arrayList2.add(i, vl7Var);
    }

    @Override // defpackage.w5
    public boolean g(View view) {
        ((BottomSheetBehavior) this.c).J(this.b);
        return true;
    }

    public void h() {
        int i = this.b;
        this.b = i + 1;
        if (i >= 10) {
            this.b = 0;
            Iterator it = ((LinkedHashMap) this.c).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    y59 y59Var = (y59) zs2.J(arrayList);
                    if ((y59Var != null ? (wn5) y59Var.a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((y59) arrayList.get(i4)).a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public void i(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.c = Arrays.copyOf(cArr, i3);
        }
    }

    public void j(int i, u70 u70Var) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            u70 u70Var2 = ((u70[]) this.c)[i2];
            u70Var2.getClass();
            if (x16.f(0L, u70Var.g - u70Var2.g) <= 0) {
                break;
            }
            u70Var2.f = i;
            ((u70[]) this.c)[i] = u70Var2;
            i = i2;
        }
        ((u70[]) this.c)[i] = u70Var;
        u70Var.f = i;
    }

    public long k(yp3 yp3Var) {
        yc8 yc8Var = (yc8) this.c;
        int i = 0;
        yp3Var.i(yc8Var.a, 0, 1, false);
        int i2 = yc8Var.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        yp3Var.i(yc8Var.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (yc8Var.a[i] & 255) + (i5 << 8);
        }
        this.b = i4 + 1 + this.b;
        return i5;
    }

    public void l() {
        wo1 wo1Var = wo1.c;
        char[] cArr = (char[]) this.c;
        wo1Var.getClass();
        cArr.getClass();
        synchronized (wo1Var) {
            int i = wo1Var.b;
            if (cArr.length + i < a40.a) {
                wo1Var.b = i + cArr.length;
                wo1Var.a.addLast(cArr);
            }
        }
    }

    public void m(u70 u70Var) {
        u70 u70Var2;
        int i = u70Var.f;
        if (i == -1) {
            in3.n("Failed requirement.");
            return;
        }
        int i2 = this.b;
        u70 u70Var3 = ((u70[]) this.c)[i2];
        u70Var3.getClass();
        u70Var.f = -1;
        ((u70[]) this.c)[i2] = null;
        this.b = i2 - 1;
        if (u70Var == u70Var3) {
            return;
        }
        int iF = x16.f(0L, u70Var3.g - u70Var.g);
        if (iF == 0) {
            ((u70[]) this.c)[i] = u70Var3;
            u70Var3.f = i;
            return;
        }
        if (iF >= 0) {
            j(i, u70Var3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.b;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                u70Var2 = ((u70[]) this.c)[i3];
                u70Var2.getClass();
            } else {
                u70Var2 = ((u70[]) this.c)[i3];
                u70Var2.getClass();
                u70 u70Var4 = ((u70[]) this.c)[i4];
                u70Var4.getClass();
                if (x16.f(0L, u70Var4.g - u70Var2.g) >= 0) {
                    u70Var2 = u70Var4;
                }
            }
            if (x16.f(0L, u70Var2.g - u70Var3.g) <= 0) {
                break;
            }
            int i6 = u70Var2.f;
            u70Var2.f = i;
            ((u70[]) this.c)[i] = u70Var2;
            i = i6;
        }
        ((u70[]) this.c)[i] = u70Var3;
        u70Var3.f = i;
    }

    public void n(ag7 ag7Var, wn5 wn5Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        Object arrayList = linkedHashMap.get(ag7Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(ag7Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        y59 y59Var = new y59(new WeakReference(wn5Var), map, j);
        if (arrayList2.isEmpty()) {
            arrayList2.add(y59Var);
        } else {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                y59 y59Var2 = (y59) arrayList2.get(i);
                if (j >= y59Var2.c) {
                    if (y59Var2.a.get() == wn5Var) {
                        arrayList2.set(i, y59Var);
                        break;
                    } else {
                        arrayList2.add(i, y59Var);
                        break;
                    }
                }
            }
        }
        h();
    }

    public void p(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrC;
        int i = this.b;
        RSAPublicKey rSAPublicKey = (RSAPublicKey) this.c;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (iBitLength != bArr.length) {
            mn5.m("invalid signature's length");
            return;
        }
        BigInteger bigIntegerD = t9e.d(bArr);
        if (bigIntegerD.compareTo(modulus) >= 0) {
            mn5.m("signature out of range");
            return;
        }
        byte[] bArrF = t9e.f(iBitLength, bigIntegerD.modPow(publicExponent, modulus));
        m2c.e(i);
        MessageDigest messageDigest = (MessageDigest) xl4.e.a.C(ohe.d(i));
        messageDigest.update(bArr2);
        byte[] bArrDigest = messageDigest.digest();
        int iB = je3.B(i);
        int i2 = 2;
        if (iB == 2) {
            bArrC = uzc.c("3031300d060960864801650304020105000420");
        } else if (iB == 3) {
            bArrC = uzc.c("3041300d060960864801650304020205000430");
        } else {
            if (iB != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(qz3.v(i)));
            }
            bArrC = uzc.c("3051300d060960864801650304020305000440");
        }
        int length = bArrC.length + bArrDigest.length;
        if (iBitLength < length + 11) {
            mn5.m("intended encoded message length too short");
            return;
        }
        byte[] bArr3 = new byte[iBitLength];
        bArr3[0] = 0;
        bArr3[1] = 1;
        int i3 = 0;
        while (i3 < (iBitLength - length) - 3) {
            bArr3[i2] = -1;
            i3++;
            i2++;
        }
        int i4 = i2 + 1;
        bArr3[i2] = 0;
        System.arraycopy(bArrC, 0, bArr3, i4, bArrC.length);
        System.arraycopy(bArrDigest, 0, bArr3, i4 + bArrC.length, bArrDigest.length);
        if (MessageDigest.isEqual(bArrF, bArr3)) {
            return;
        }
        mn5.m("invalid signature");
    }

    public void q() {
        boolean z;
        synchronized (this.c) {
            z = false;
            while (this.b > 0) {
                try {
                    this.c.wait();
                } catch (InterruptedException e) {
                    Logging.a("HardwareVideoEncoder", "Interrupted while waiting on busy count", e);
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public void r(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        i(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    @Override // defpackage.h5c
    public void s() {
        boolean z;
        vp7 vp7Var = (vp7) this.c;
        int i = this.b;
        vt3 vt3Var = vp7Var.o;
        vt3Var.getClass();
        synchronized (vt3Var) {
            try {
                q4f.q(m1c.i(vt3Var.f, i));
                int i2 = 0;
                q4f.q(vt3Var.o != -1);
                ((ut3) vt3Var.f.get(i)).b = true;
                int i3 = 0;
                while (true) {
                    if (i3 >= vt3Var.f.size()) {
                        z = true;
                        break;
                    } else {
                        if (!((ut3) vt3Var.f.valueAt(i3)).b) {
                            z = false;
                            break;
                        }
                        i3++;
                    }
                }
                vt3Var.g = z;
                if (((ut3) vt3Var.f.get(vt3Var.o)).a.isEmpty()) {
                    if (i == vt3Var.o) {
                        vt3Var.c();
                    }
                    if (z) {
                        vt3Var.a.o();
                        return;
                    }
                }
                if (i != vt3Var.o && ((ut3) vt3Var.f.get(i)).a.size() == 1) {
                    vt3Var.e.f(new rt3(vt3Var, i2), true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String t(e eVar) {
        String str;
        h0e h0eVar = (h0e) this.c;
        int i = this.b;
        try {
            if (h0eVar.I == null) {
                throw null;
            }
            y1d y1dVar = h0eVar.I;
            String packageName = h0eVar.G.getPackageName();
            if (i == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i == 4) {
                str = "CONSUME_ASYNC";
            } else if (i != 5) {
                str = i != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            mzd mzdVar = new mzd(eVar);
            e0d e0dVar = (e0d) y1dVar;
            Parcel parcelL = e0dVar.l();
            parcelL.writeString(packageName);
            parcelL.writeString(str);
            int i2 = gzc.a;
            parcelL.writeStrongBinder(mzdVar);
            e0dVar.n(parcelL, 1);
            return "billingOverrideService.getBillingOverride";
        } catch (Exception e) {
            h0eVar.O(95, 28, b1e.t);
            pid.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            eVar.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        yee yeeVar = (yee) this.c;
        int i = this.b;
        ube ubeVar = (ube) yeeVar.a;
        ubeVar.getClass();
        k2d k2dVarP = l2d.p();
        k2dVarP.i();
        ((l2d) k2dVarP.b).q(2);
        l2d l2dVar = (l2d) k2dVarP.d();
        b1d b1dVarJ = v5f.j(ubeVar.b, i, uzd.a);
        b1dVarJ.n(5);
        b1dVarJ.i();
        ((c1d) b1dVarJ.b).s(l2dVar);
        b1dVarJ.m(ubeVar.c.a());
        ubeVar.a.b(b1dVarJ);
        "GetPhotoMedia".concat("Duration");
        "GetPhotoMedia".concat("Battery");
        return (y5e) task.getResult();
    }

    public String toString() {
        switch (this.a) {
            case 6:
                return new String((char[]) this.c, 0, this.b);
            case 20:
                or5 or5Var = (or5) this.c;
                int i = or5Var.b;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    int iA = or5Var.a(i2);
                    String str = m1c.a;
                    arrayList.add(new String(new byte[]{(byte) (iA >> 24), (byte) (iA >> 16), (byte) (iA >> 8), (byte) iA}, StandardCharsets.US_ASCII));
                }
                StringBuilder sb = new StringBuilder("UnsupportedBrands{major=");
                int i3 = this.b;
                String str2 = m1c.a;
                sb.append(new String(new byte[]{(byte) (i3 >> 24), (byte) (i3 >> 16), (byte) (i3 >> 8), (byte) i3}, StandardCharsets.US_ASCII));
                sb.append(", compatible=");
                sb.append(arrayList);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public float u(int i, int i2) {
        PlacesLightboxActivity placesLightboxActivity = (PlacesLightboxActivity) this.c;
        TypedArray typedArrayObtainStyledAttributes = placesLightboxActivity.obtainStyledAttributes(this.b, e29.a);
        float dimension = typedArrayObtainStyledAttributes.getDimension(i, placesLightboxActivity.getResources().getDimensionPixelSize(i2));
        typedArrayObtainStyledAttributes.recycle();
        return dimension;
    }

    public /* synthetic */ kwd(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ kwd(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    public /* synthetic */ kwd(yee yeeVar, a3e a3eVar, int i, qbe qbeVar) {
        this.a = 24;
        this.c = yeeVar;
        this.b = i;
    }

    public kwd(qa9 qa9Var, HashMap map) {
        char[][] cArr;
        this.a = 23;
        if (map.isEmpty()) {
            cArr = bpc.a;
        } else {
            cArr = new char[((Character) Collections.max(map.keySet())).charValue() + 1][];
            for (Character ch : map.keySet()) {
                cArr[ch.charValue()] = ((String) map.get(ch)).toCharArray();
            }
        }
        this.c = cArr;
        this.b = cArr.length;
    }

    public kwd(int[] iArr, int i) {
        this.a = 20;
        this.b = i;
        or5 or5Var = or5.c;
        if (iArr != null && iArr.length != 0) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            or5Var = new or5(iArrCopyOf, iArrCopyOf.length);
        }
        this.c = or5Var;
    }

    public kwd(te1 te1Var) {
        this.a = 18;
        this.c = te1Var;
        this.b = Math.max(4, Runtime.getRuntime().availableProcessors() - 2);
    }

    public kwd(RSAPublicKey rSAPublicKey, int i) throws GeneralSecurityException {
        this.a = 16;
        if (x7b.c(2)) {
            m2c.e(i);
            m2c.c(rSAPublicKey.getModulus().bitLength());
            m2c.d(rSAPublicKey.getPublicExponent());
            this.c = rSAPublicKey;
            this.b = i;
            return;
        }
        mn5.m("Can not use RSA-PKCS1.5 in FIPS-mode, as BoringCrypto module is not available.");
        throw null;
    }

    public /* synthetic */ kwd(int i, Object obj, int i2) {
        this.a = i2;
        this.b = i;
        this.c = obj;
    }

    public kwd(boolean z, boolean z2, boolean z3) {
        this.a = 7;
        this.b = (z || z2 || z3) ? 1 : 0;
    }
}
