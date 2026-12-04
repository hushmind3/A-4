package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.webkit.WebView;
import com.pickle.client.R;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wo7 implements qbc, me3, h6b, kx0, dq8, wrb, pb5, ub3, ys4, jd9 {
    public static List c;
    public static LinkedHashMap d;
    public static final wo7 a = new wo7();
    public static final wo7 b = new wo7();
    public static final wo7 e = new wo7();
    public static final wo7 f = new wo7();
    public static final String[] g = new String[0];
    public static final /* synthetic */ wo7 X = new wo7();
    public static final wo7 Y = new wo7();
    public static final wo7 Z = new wo7();
    public static final wo7 y1 = new wo7();
    public static final wo7 z1 = new wo7();
    public static final wo7 A1 = new wo7();
    public static final /* synthetic */ wo7 B1 = new wo7();

    public static vx3 l(String str) {
        Object next;
        str.getClass();
        hn4 hn4Var = vx3.Y;
        x2 x2VarK = x7b.k(hn4Var, hn4Var);
        while (x2VarK.hasNext()) {
            next = x2VarK.next();
            if (((vx3) next).a.equals(str)) {
                return (vx3) next;
            }
        }
        next = null;
        return (vx3) next;
    }

    public static gp6 m(List list, float f2) {
        return new gp6(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    public static gp6 p(List list, float f2, float f3, int i) {
        return new gp6(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f2)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f3)) & 4294967295L));
    }

    public static gp6 q(vb8[] vb8VarArr, float f2, float f3, int i) {
        float f4 = (i & 2) != 0 ? 0.0f : f2;
        float f5 = (i & 4) != 0 ? Float.POSITIVE_INFINITY : f3;
        vb8[] vb8VarArr2 = (vb8[]) Arrays.copyOf(vb8VarArr, vb8VarArr.length);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        ArrayList arrayList = new ArrayList(vb8VarArr2.length);
        for (vb8 vb8Var : vb8VarArr2) {
            gt2 gt2Var = (gt2) vb8Var.b;
            long j = gt2Var.a;
            arrayList.add(gt2Var);
        }
        ArrayList arrayList2 = new ArrayList(vb8VarArr2.length);
        for (vb8 vb8Var2 : vb8VarArr2) {
            arrayList2.add(Float.valueOf(((Number) vb8Var2.a).floatValue()));
        }
        return new gp6(arrayList, arrayList2, jFloatToRawIntBits, jFloatToRawIntBits2);
    }

    @Override // defpackage.ub3
    public long a(long j, long j2) {
        float fMax = Math.max(Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L)));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        int i = ht9.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.wrb
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.h6b
    public void c(g6b g6bVar) {
        g6bVar.clear();
    }

    @Override // defpackage.qbc
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.h6b
    public boolean d(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.qbc
    public String[] e() {
        return g;
    }

    @Override // defpackage.jd9
    public int f(g78 g78Var) {
        return 1;
    }

    @Override // defpackage.dq8
    public long g(mw5 mw5Var, long j, ig6 ig6Var, long j2) {
        mw5Var.getClass();
        ig6Var.getClass();
        return (((long) ((((int) (j >> 32)) - ((int) (j2 >> 32))) / 2)) << 32) | (((long) (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    @Override // defpackage.qbc
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.qbc
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.hk4
    public boolean i(Object obj, File file, g78 g78Var) throws Throwable {
        try {
            p31.d(((cb5) ((wa5) ((dd9) obj).get()).a.b).a.d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e2);
            return false;
        }
    }

    @Override // defpackage.kx0
    public long j(t9a t9aVar, int i) {
        return t9aVar.f.k(i);
    }

    @Override // defpackage.ys4
    public void n() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(Context context, mc3 mc3Var) {
        f21 f21Var;
        TypedArray typedArray;
        if (mc3Var instanceof f21) {
            f21Var = (f21) mc3Var;
            int i = f21Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                f21Var.d = i - Integer.MIN_VALUE;
            } else {
                f21Var = new f21(this, mc3Var);
            }
        } else {
            f21Var = new f21(this, mc3Var);
        }
        Object objE = f21Var.b;
        af3 af3Var = af3.a;
        int i2 = f21Var.d;
        int i3 = 0;
        if (i2 == 0) {
            ac5.d(objE);
            String[] stringArray = context.getResources().getStringArray(R.array.category_names);
            stringArray.getClass();
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.emoji_categories_icons);
            typedArrayObtainTypedArray.getClass();
            int length = typedArrayObtainTypedArray.length();
            int[] iArr = new int[length];
            for (int i4 = 0; i4 < length; i4++) {
                iArr[i4] = typedArrayObtainTypedArray.getResourceId(i4, 0);
            }
            typedArrayObtainTypedArray.recycle();
            int i5 = gxb.a("🥱") ? R.array.emoji_by_category_raw_resources_gender_inclusive : R.array.emoji_by_category_raw_resources;
            m7f m7fVar = t10.f;
            t10 t10Var = t10.g;
            if (t10Var == null) {
                synchronized (m7fVar) {
                    t10Var = t10.g;
                    if (t10Var == null) {
                        t10Var = new t10(context, 1);
                        t10.g = t10Var;
                    }
                }
            }
            t10 t10Var2 = t10Var;
            TypedArray typedArrayObtainTypedArray2 = context.getResources().obtainTypedArray(i5);
            typedArrayObtainTypedArray2.getClass();
            f21Var.a = typedArrayObtainTypedArray2;
            f21Var.d = 1;
            objE = zye.e(new vr(typedArrayObtainTypedArray2, t10Var2, context, iArr, stringArray, null, 3), f21Var);
            if (objE == af3Var) {
                return af3Var;
            }
            typedArray = typedArrayObtainTypedArray2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            typedArray = f21Var.a;
            ac5.d(objE);
        }
        List list = (List) objE;
        typedArray.recycle();
        c = list;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            et2.v(arrayList, ((e21) it.next()).c);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            if (!((pj4) obj).b.isEmpty()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj2 = arrayList2.get(i7);
            i7++;
            pj4 pj4Var = (pj4) obj2;
            List list2 = pj4Var.b;
            ArrayList arrayList4 = new ArrayList(at2.e(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new pj4((String) it2.next(), pj4Var.b));
            }
            et2.v(arrayList3, arrayList4);
        }
        int iD = cb7.d(at2.e(arrayList3, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            pj4 pj4Var2 = (pj4) obj3;
            linkedHashMap.put(pj4Var2.a, pj4Var2.b);
        }
        d = linkedHashMap;
        return kxb.a;
    }

    @Override // defpackage.ys4
    public lqb v(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ys4
    public void y(e8a e8aVar) {
        throw new UnsupportedOperationException();
    }
}
