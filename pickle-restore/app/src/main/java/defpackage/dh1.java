package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;
import java.util.Map;
import org.bouncycastle.crypto.DataLengthException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dh1 {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public static String d(cx4 cx4Var) {
        cx4Var.a();
        lx4 lx4Var = cx4Var.c;
        String str = lx4Var.e;
        if (str != null) {
            return str;
        }
        cx4Var.a();
        String str2 = lx4Var.b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public int a(long j) {
        int i = this.a + 1;
        long[] jArr = (long[]) this.c;
        int length = jArr.length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            System.arraycopy(jArr, 0, jArr2, 0, (jArr.length) - (0));
            System.arraycopy((int[]) this.d, 0, iArr, 0, ((int[]) this.d).length);
            this.c = jArr2;
            this.d = iArr;
        }
        int i3 = this.a;
        this.a = i3 + 1;
        int[] iArr2 = (int[]) this.e;
        int length2 = iArr2.length;
        if (this.b >= length2) {
            int i4 = length2 * 2;
            iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            System.arraycopy((int[]) this.e, 0, iArr2, 0, ((int[]) this.e).length);
            this.e = iArr2;
        }
        int[] iArr3 = iArr2;
        int i7 = this.b;
        this.b = iArr2[i7];
        long[] jArr3 = (long[]) this.c;
        jArr3[i3] = j;
        ((int[]) this.d)[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (x16.f(jArr3[i8], j) <= 0) {
                break;
            }
            j(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    public void b() {
        wg5 wg5Var = (wg5) this.c;
        int i = this.b;
        int i2 = this.a;
        int i3 = (i / i2) + 1;
        if (i3 >= 256) {
            throw new DataLengthException("HKDF cannot generate more than 255 blocks of HashLen size");
        }
        if (i != 0) {
            wg5Var.c((byte[]) this.e, 0, i2);
        }
        byte[] bArr = (byte[]) this.d;
        wg5Var.c(bArr, 0, bArr.length);
        wg5Var.a.c((byte) i3);
        wg5Var.a((byte[]) this.e);
    }

    public synchronized String c() {
        try {
            if (((String) this.d) == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) this.d;
    }

    public synchronized int e() {
        PackageInfo packageInfoF;
        try {
            if (this.a == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.a = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    public PackageInfo f(String str) {
        try {
            return ((Context) this.c).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Failed to find package " + e);
            return null;
        }
    }

    public boolean g() {
        int i;
        synchronized (this) {
            i = this.b;
            if (i == 0) {
                PackageManager packageManager = ((Context) this.c).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i = 0;
                } else {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        this.b = 2;
                    } else {
                        this.b = 2;
                    }
                    i = 2;
                }
            }
        }
        return i != 0;
    }

    public synchronized void h() {
        PackageInfo packageInfoF = f(((Context) this.c).getPackageName());
        if (packageInfoF != null) {
            this.d = Integer.toString(packageInfoF.versionCode);
            this.e = packageInfoF.versionName;
        }
    }

    public void i(String str, Map map) {
        map.getClass();
        tfb tfbVar = new tfb(str, ((Number) ((kotlin.jvm.functions.Function0<?>) this.e).invoke()).doubleValue(), map);
        int iA = tfbVar.a();
        synchronized (this.c) {
            kotlin.collections.ArrayDeque<Object> o30Var = (kotlin.collections.ArrayDeque<Object>) this.d;
            if (o30Var.size() < 4096 && this.a + iA <= 1048576) {
                o30Var.addLast(tfbVar);
                this.a += iA;
                return;
            }
            this.b++;
        }
    }

    public void j(int i, int i2) {
        long[] jArr = (long[]) this.c;
        int[] iArr = (int[]) this.d;
        int[] iArr2 = (int[]) this.e;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }
}
