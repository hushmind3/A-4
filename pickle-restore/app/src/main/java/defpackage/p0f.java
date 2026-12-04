package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0f {
    public static final bf a = new bf("NO_VALUE", 5);

    public static final zja a(int i, int i2, j11 j11Var) {
        if (i < 0) {
            in3.m(by8.j(i, "replay cannot be negative, but was "));
            return null;
        }
        if (i2 < 0) {
            in3.m(by8.j(i2, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i <= 0 && i2 <= 0 && j11Var != j11.a) {
            aw7.s(j11Var, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new zja(i, i3, j11Var);
    }

    public static /* synthetic */ zja b(int i, int i2, j11 j11Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            j11Var = j11.a;
        }
        return a(i, i2, j11Var);
    }

    public static x25 c(Context context) {
        ProviderInfo providerInfo;
        v25 v25Var;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        u4f.d(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            v25Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                v25Var = new v25(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                v25Var = null;
            }
        }
        if (v25Var == null) {
            return null;
        }
        return new x25(new w25(context, v25Var));
    }

    public static final jz4 d(wja wjaVar, kotlin.coroutines.CoroutineContext ne3Var, int i, j11 j11Var) {
        return ((i == 0 || i == -3) && j11Var == j11.a) ? wjaVar : new fo1(i, j11Var, ne3Var, wjaVar);
    }

    public static boolean e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = Build.MODEL;
            str2.getClass();
            String upperCase = str2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (k4b.y(upperCase, str, false)) {
                return true;
            }
        }
        return false;
    }

    public static final void f(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static final t70 g(InputStream inputStream) {
        inputStream.getClass();
        return new t70(inputStream, new jnb());
    }
}
