package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i1c {
    public static volatile Handler c;
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final char[] b = new char[64];
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void a() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        in3.n("You must call this method on the main thread");
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static jz4 c(jz4 jz4Var, int i) {
        j11 j11Var;
        if (i < 0 && i != -2 && i != -1) {
            in3.m(by8.j(i, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        j11 j11Var2 = j11.a;
        if (i == -1) {
            i = 0;
            j11Var = j11.b;
        } else {
            j11Var = j11Var2;
        }
        if (jz4Var instanceof e85) {
            return e85.e((e85) jz4Var, null, i, j11Var, 1);
        }
        tj4 tj4Var = (2 & 2) != 0 ? tj4.a : null;
        if ((2 & 4) != 0) {
            i = -3;
        }
        if ((2 & 8) == 0) {
            j11Var2 = j11Var;
        }
        return new fo1(i, j11Var2, tj4Var, jz4Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    public static k8 d(v96 v96Var) {
        Map mapD;
        v96 v96Var2;
        String strE;
        v96 v96Var3;
        Double dC;
        String strE2;
        u7 s7Var;
        v96 v96Var4;
        Map mapD2;
        String strE3;
        Double dC2;
        if (v96Var != null && (mapD = v96Var.d()) != null && (v96Var2 = (v96) mapD.get("user_id")) != null && (strE = v96Var2.e()) != null) {
            String str = strE.length() > 0 ? strE : null;
            if (str != null && (v96Var3 = (v96) mapD.get("account_rev")) != null && (dC = v96Var3.c()) != null) {
                double dDoubleValue = dC.doubleValue();
                v96 v96Var5 = (v96) mapD.get("entry");
                if (v96Var5 != null && (strE2 = v96Var5.e()) != null) {
                    if (strE2.equals("session")) {
                        s7Var = t7.a;
                    } else if (k4b.y(strE2, "flow:", false)) {
                        String strX = d4b.X(strE2, "flow:");
                        if (strX.length() == 0) {
                            s7Var = null;
                        } else {
                            s7Var = new s7(strX);
                        }
                    } else {
                        s7Var = null;
                    }
                    if (s7Var != null && (v96Var4 = (v96) mapD.get("onboarding")) != null && (mapD2 = v96Var4.d()) != null) {
                        v96 v96Var6 = (v96) mapD.get("account_lineage");
                        Long lValueOf = (v96Var6 == null || (dC2 = v96Var6.c()) == null) ? null : Long.valueOf((long) dC2.doubleValue());
                        int i = (int) dDoubleValue;
                        u38 u38VarC = u0f.c(mapD2);
                        v96 v96Var7 = (v96) mapD.get("market");
                        String strE4 = v96Var7 != null ? v96Var7.e() : null;
                        v96 v96Var8 = (v96) mapD.get("character_room_id");
                        if (v96Var8 == null || (strE3 = v96Var8.e()) == null) {
                            strE3 = "";
                        }
                        return new k8(str, lValueOf, i, s7Var, u38VarC, strE4, strE3);
                    }
                }
            }
        }
        return null;
    }

    public static int e(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    public static int f(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = d1c.a[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    public static ArrayList g(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Handler h() {
        if (c == null) {
            synchronized (i1c.class) {
                try {
                    if (c == null) {
                        c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static int i(int i, int i2) {
        return (i2 * 31) + i;
    }

    public static int j(int i, Object obj) {
        return i(obj == null ? 0 : obj.hashCode(), i);
    }

    public static boolean k(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }
        return false;
    }

    public static short l(int i) {
        return (short) ((i - (((short) (62209 * i)) * 3329)) >> 16);
    }
}
