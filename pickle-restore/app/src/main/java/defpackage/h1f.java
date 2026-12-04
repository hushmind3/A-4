package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h1f {
    public static final Object a = new Object();

    public static ArrayList a(byte[] bArr) {
        long j = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * 1000000000) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static final Object b(fxa fxaVar, int i) {
        Object obj;
        fxaVar.getClass();
        int iA = cm6.a(fxaVar.d, i, fxaVar.b);
        if (iA < 0 || (obj = fxaVar.c[iA]) == a) {
            return null;
        }
        return obj;
    }

    public static final void c(fxa fxaVar) {
        int i = fxaVar.d;
        int[] iArr = fxaVar.b;
        Object[] objArr = fxaVar.c;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        fxaVar.a = false;
        fxaVar.d = i2;
    }

    public static long d(byte b, byte b2) {
        int i;
        int i2;
        int i3 = b & 255;
        int i4 = b & 3;
        if (i4 != 0) {
            i = 2;
            if (i4 != 1 && i4 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i5 = i3 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i2 = 2500 << i6;
        } else if (i5 >= 12) {
            i2 = ModuleDescriptor.MODULE_VERSION << (i5 & 1);
        } else {
            i2 = i6 == 3 ? 60000 : ModuleDescriptor.MODULE_VERSION << i6;
        }
        return ((long) i) * ((long) i2);
    }

    public static void f(int i, int i2) {
        String strK;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strK = m1f.k("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    in3.n(by8.j(i2, "negative size: "));
                    return;
                }
                strK = m1f.k("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strK);
        }
    }

    public static void g(int i, int i2, int i3) {
        String strH;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strH = h(i, i3, "start index");
            } else {
                strH = (i2 < 0 || i2 > i3) ? h(i2, i3, "end index") : m1f.k("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strH);
        }
    }

    public static String h(int i, int i2, String str) {
        if (i < 0) {
            return m1f.k("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return m1f.k("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        in3.n(by8.j(i2, "negative size: "));
        return null;
    }

    public qx3 e(String str) {
        str.getClass();
        f7a f7aVar = null;
        if (this instanceof ay3) {
            return new kp2(((ay3) this).b, str, null);
        }
        if (this instanceof dy3) {
            dy3 dy3Var = (dy3) this;
            return new kp2(dy3Var.b, str, dy3Var.c);
        }
        if (this instanceof by3) {
            return new k64(((by3) this).b, str);
        }
        if (!(this instanceof cy3)) {
            d21.g();
            return null;
        }
        cy3 cy3Var = (cy3) this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = cy3Var.b;
        String strConcat = str2.concat("/stage-objects");
        iv3 iv3Var = cy3Var.c;
        Iterator it = iv3Var.a(strConcat).iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (k4b.p(str3, ".wsob", false)) {
                byte[] bArrF = iv3Var.f(str2 + "/stage-objects/" + str3);
                if (bArrF != null) {
                    String strY = d4b.Y(str3, ".wsob");
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrF);
                    bArrDigest.getClass();
                    linkedHashMap.put(strY, g40.H(bArrDigest, "", new tw3(i), 30));
                }
            }
        }
        b bVarC = c1f.c(iv3Var, str2, "tokens");
        b bVarC2 = c1f.c(iv3Var, str2, "styles");
        b bVarC3 = c1f.c(iv3Var, str2, "motion");
        b bVarC4 = c1f.c(iv3Var, str2, "navigation");
        LinkedHashMap linkedHashMapA = c1f.a(iv3Var, str2, "images");
        LinkedHashMap linkedHashMapA2 = c1f.a(iv3Var, str2, "videos");
        byte[] bArrF2 = iv3Var.f(str2.concat("/stage-objects.json"));
        b bVarB = bArrF2 != null ? c1f.b(bArrF2) : null;
        LinkedHashMap linkedHashMapD = c1f.d(str2, iv3Var, "samples", false);
        byte[] bArrF3 = iv3Var.f(str2.concat("/secure-program.js"));
        if (bArrF3 != null) {
            String str4 = new String(bArrF3, rp1.a);
            f7aVar = str4.length() == 0 ? null : new f7a(str4, wj4.a, e7a.Bundle, null);
        }
        byte[] bArrF4 = iv3Var.f(str2.concat("/blocked-words.json"));
        b bVarB2 = bArrF4 != null ? c1f.b(bArrF4) : null;
        byte[] bArrF5 = iv3Var.f(str2.concat("/key-transfer-cover.json"));
        return new k64(new qp2(14, new xx3(bVarC, bVarC2, bVarC3, bVarC4, linkedHashMapA, linkedHashMapA2, bVarB, linkedHashMap, linkedHashMapD, f7aVar, bVarB2, bArrF5 != null ? c1f.b(bArrF5) : null, null), c1f.d(str2, iv3Var, "components", true), c1f.d(str2, iv3Var, "screens", false)), str);
    }
}
