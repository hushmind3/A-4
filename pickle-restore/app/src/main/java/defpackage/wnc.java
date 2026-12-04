package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.camera.camera2.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.core.impl.utils.InterruptedRuntimeException;
import androidx.camera.core.internal.CameraUseCaseAdapter.CameraException;
import androidx.compose.runtime.j;
import androidx.concurrent.futures.b;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Base64;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.json.c;
import org.json.JSONException;
import retrofit2.HttpException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wnc implements fb3, xk7, k50, v28, q81, j18, wl4, ny8, y60, z9c, g85, t81 {
    public static wnc c;
    public static final r95 d = new r95(1);
    public static final tb6 e = new tb6(20);
    public final /* synthetic */ int a;
    public Object b;

    public wnc(int i) {
        bi7 bi7Var;
        this.a = i;
        switch (i) {
            case 3:
                n8e n8eVar = n8e.c;
                x8c x8cVar = new x8c(new j7e[]{m7f.A1, e}, 10);
                Charset charset = t4e.a;
                this.b = x8cVar;
                break;
            case 7:
                this.b = new AtomicInteger(0);
                break;
            case 9:
                break;
            case 12:
                this.b = j.f(null);
                break;
            case 16:
                this.b = new bs7();
                break;
            case 19:
                c29 c29Var = o04.a;
                this.b = (SmallDisplaySizeQuirk) o04.a().b(SmallDisplaySizeQuirk.class);
                break;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                this.b = new HashMap();
                new HashMap();
                break;
            default:
                try {
                    bi7Var = (bi7) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    bi7Var = d;
                }
                bi7[] bi7VarArr = {r95.b, bi7Var};
                n87 n87Var = new n87();
                n87Var.a = bi7VarArr;
                Charset charset2 = lx5.a;
                this.b = n87Var;
                break;
        }
    }

    public static byte[] a(qp2 qp2Var) {
        return k4b.o(new c(bb7.j(new vb8("user_id", f86.c((String) qp2Var.c)), new vb8("seed_id", f86.c((String) qp2Var.d)), new vb8("key", f86.c(Base64.getEncoder().encodeToString((byte[]) qp2Var.b))))).toString());
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    public static gu4 f(zf5 zf5Var, List list) {
        boolean z;
        boolean z2;
        boolean z3;
        String string;
        boolean z4 = false;
        if (list != null && list.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((gzb) it.next()) instanceof cp5) {
                z = true;
                break;
            }
        }
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    gzb gzbVar = (gzb) it2.next();
                    if ((gzbVar instanceof ks8) || rre.l(gzbVar)) {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            }
        } else {
            z2 = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    gzb gzbVar2 = (gzb) it3.next();
                    if ((gzbVar2 instanceof ks8) || (gzbVar2 instanceof co5) || rre.l(gzbVar2)) {
                        z3 = true;
                    }
                } else {
                    z3 = false;
                }
            }
        } else {
            z3 = false;
        }
        if (list == null || !list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                if (rre.l((gzb) it4.next())) {
                    z4 = true;
                    break;
                }
            }
        }
        int iOrdinal = zf5Var.a().ordinal();
        q0c q0cVar = q0c.PREVIEW;
        q0c q0cVar2 = q0c.VIDEO_CAPTURE;
        if (iOrdinal != 0) {
            q0c q0cVar3 = q0c.IMAGE_ANALYSIS;
            if (iOrdinal == 1) {
                string = q0cVar + " or " + q0cVar2 + " or " + q0cVar3;
                if (z3) {
                    string = null;
                }
            } else if (iOrdinal == 2) {
                int iOrdinal2 = ((n6c) zf5Var).a.ordinal();
                if (iOrdinal2 == 2) {
                    string = q0cVar2.toString();
                    if (z4) {
                        string = null;
                    }
                } else if (iOrdinal2 != 3) {
                    string = null;
                } else {
                    string = q0cVar + " or " + q0cVar2 + " or " + q0cVar3;
                    if (z3) {
                        string = null;
                    }
                }
            } else if (iOrdinal == 3) {
                string = q0c.IMAGE_CAPTURE.toString();
                if (z) {
                    string = null;
                }
            } else {
                if (iOrdinal != 4) {
                    d21.g();
                    return null;
                }
                string = q0cVar2.toString();
                if (z4) {
                    string = null;
                }
            }
        } else {
            string = q0cVar + " or " + q0cVar2;
            if (z2) {
                string = null;
            }
        }
        if (string != null) {
            return new gu4(string, zf5Var);
        }
        return null;
    }

    public static synchronized wnc g(Context context) {
        wnc wncVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (wnc.class) {
            wncVar = c;
            if (wncVar == null) {
                wncVar = new wnc(applicationContext);
                c = wncVar;
            }
        }
        return wncVar;
        return wncVar;
    }

    @Override // defpackage.wl4
    public Object C(String str) {
        km4 km4Var = (km4) this.b;
        ArrayList arrayListA = xl4.a("GmsCore_OpenSSL", "AndroidOpenSSL");
        int size = arrayListA.size();
        int i = 0;
        Exception exc = null;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            try {
                return km4Var.h(str, (Provider) obj);
            } catch (Exception e2) {
                if (exc == null) {
                    exc = e2;
                }
            }
        }
        return km4Var.h(str, null);
    }

    @Override // defpackage.y60
    public gr6 apply(Object obj) {
        return bhe.e(((y75) this.b).mo126apply(obj));
    }

    @Override // defpackage.q81
    public void b(c61 c61Var, Throwable th) {
        ((az2) this.b).completeExceptionally(th);
    }

    public hu4 c(k04 k04Var, ArrayList arrayList, int i, List list) {
        if (i < arrayList.size()) {
            int i2 = i + 1;
            hu4 hu4VarC = c(k04Var, arrayList, i2, zs2.Y(list, arrayList.get(i)));
            return hu4VarC instanceof du4 ? hu4VarC : c(k04Var, arrayList, i2, list);
        }
        LinkedHashSet<zf5> linkedHashSetF = pia.f((Set) k04Var.e, list);
        sme.d("DefaultFeatureGroupResolver", "getFeatureListResolvedByPriority: features = " + linkedHashSetF + ", useCases = " + ((List) k04Var.g));
        ArrayList arrayList2 = new ArrayList(at2.e(linkedHashSetF, 10));
        Iterator it = linkedHashSetF.iterator();
        while (it.hasNext()) {
            arrayList2.add(((zf5) it.next()).a());
        }
        for (iu4 iu4Var : zs2.o0(zs2.s0(arrayList2))) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : linkedHashSetF) {
                if (((zf5) obj).a() == iu4Var) {
                    arrayList3.add(obj);
                }
            }
            if (arrayList3.size() > 1) {
                return eu4.a;
            }
        }
        de1 de1Var = (de1) this.b;
        int i3 = 2;
        wnc wncVar = new wnc(linkedHashSetF, i3);
        for (zf5 zf5Var : linkedHashSetF) {
            if (!zf5Var.b(de1Var, k04Var)) {
                sme.d("CameraInfoInternal", zf5Var + " is not supported.");
                return eu4.a;
            }
        }
        try {
            ore.f(de1Var, k04Var, wncVar);
            return new du4(new wnc(linkedHashSetF, i3));
        } catch (CameraUseCaseAdapter$CameraException | IllegalArgumentException e2) {
            if (sme.l(3, "CameraInfoInternal")) {
                Log.d("CameraInfoInternal", "CameraInfoInternal.isResolvedFeatureGroupSupported failed", e2);
            }
        }
    }

    @Override // defpackage.k50
    public ol3 d(AssetManager assetManager, String str) {
        return new hv4(assetManager, str, 1);
    }

    @Override // defpackage.t81
    public Object e(b bVar) {
        qq6 qq6Var = (qq6) this.b;
        u4f.e("The result can only set once!", qq6Var.f == null);
        qq6Var.f = bVar;
        return "ListFuture[" + this + "]";
    }

    @Override // defpackage.z9c
    public trb filter(ou ouVar) {
        ouVar.getClass();
        String str = ouVar.b;
        Set set = (Set) this.b;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue >= 0 && iIntValue < str.length() - 1) {
                arrayList.add(obj);
            }
        }
        List listE0 = zs2.e0(arrayList);
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            sb.append(str.charAt(i));
            if (listE0.contains(Integer.valueOf(i))) {
                sb.append(' ');
            }
        }
        return new trb(new ou(sb.toString()), new q45(7, listE0, str));
    }

    @Override // defpackage.my8
    public Object get() {
        String packageName = ((Context) ((ny8) this.b).get()).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        mn5.u("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public synchronized void h() {
        c2b c2bVar = (c2b) this.b;
        ReentrantLock reentrantLock = c2bVar.a;
        reentrantLock.lock();
        try {
            c2bVar.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.g85
    public void k(Throwable th) {
        Object obj;
        fg1 fg1Var = (fg1) this.b;
        ct3 ct3Var = new ct3(fg1Var, 22);
        int i = 2;
        if (aoe.j()) {
            ct3Var.run();
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            u4f.e("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new tlb(i, ct3Var, countDownLatch)));
            try {
                if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                    throw new IllegalStateException("Timeout to wait main thread execution");
                }
            } catch (InterruptedException e2) {
                throw new InterruptedRuntimeException(e2);
            }
        }
        fh1 fh1Var = (fh1) fg1Var.d;
        if (fh1Var != null) {
            fh1Var.getClass();
            mf1 mf1Var = fh1Var.n;
            mf1Var.getClass();
            et2.x(mf1Var.n, new y1(fg1Var, 16));
            fh1 fh1Var2 = (fh1) fg1Var.d;
            fh1Var2.getClass();
            synchronized (fh1Var2.b) {
                try {
                    fh1Var2.e.removeCallbacksAndMessages("retry_token");
                    int iB = je3.B(fh1Var2.p);
                    if (iB == 0) {
                        fh1Var2.p = 5;
                        obj = gr5.c;
                    } else {
                        if (iB == 1) {
                            throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                        }
                        if (iB == 2 || iB == 3) {
                            fh1Var2.p = 5;
                            fh1.a(fh1Var2.r);
                            fh1Var2.q = fee.b(new ie3(fh1Var2, 7));
                        }
                        obj = fh1Var2.q;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            obj = gr5.c;
        }
        obj.getClass();
        synchronized (fg1Var.a) {
            fg1Var.b = null;
            fg1Var.c = obj;
            ((HashMap) fg1Var.g).clear();
            ((HashSet) fg1Var.h).clear();
        }
        fg1Var.f(null, null);
    }

    @Override // defpackage.q81
    public void l(c61 c61Var, xd9 xd9Var) {
        boolean z = xd9Var.a.D1;
        az2 az2Var = (az2) this.b;
        if (z) {
            az2Var.complete(xd9Var.b);
        } else {
            az2Var.completeExceptionally(new HttpException(xd9Var));
        }
    }

    @Override // defpackage.v28
    public efc n(View view, efc efcVar) {
        ax0 ax0Var = (ax0) this.b;
        zw0 zw0Var = ax0Var.B1;
        if (zw0Var != null) {
            ax0Var.g.W.remove(zw0Var);
        }
        zw0 zw0Var2 = new zw0(ax0Var.Z, efcVar);
        ax0Var.B1 = zw0Var2;
        zw0Var2.e(ax0Var.getWindow());
        BottomSheetBehavior bottomSheetBehavior = ax0Var.g;
        zw0 zw0Var3 = ax0Var.B1;
        ArrayList arrayList = bottomSheetBehavior.W;
        if (!arrayList.contains(zw0Var3)) {
            arrayList.add(zw0Var3);
        }
        return efcVar;
    }

    @Override // defpackage.g85
    public void onSuccess(Object obj) {
    }

    @Override // defpackage.wl4
    public Object p(String str, ArrayList arrayList) {
        return C(str);
    }

    @Override // defpackage.xk7
    public wk7 q(t10 t10Var) {
        return new m50(0, (AssetManager) this.b, this);
    }

    @Override // defpackage.j18
    public Object t() {
        Type type = (Type) this.b;
        if (!(type instanceof ParameterizedType)) {
            d21.r(type, "Invalid EnumSet type: ");
            return null;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        d21.r(type, "Invalid EnumSet type: ");
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "ResolvedFeatureGroup(features=" + ((LinkedHashSet) this.b) + ')';
            default:
                return super.toString();
        }
    }

    public wnc(Context context) {
        String strE;
        this.a = 0;
        c2b c2bVarA = c2b.a(context);
        this.b = c2bVarA;
        c2bVarA.b();
        String strE2 = c2bVarA.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strE2) || (strE = c2bVarA.e(c2b.f("googleSignInOptions", strE2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.a(strE);
        } catch (JSONException unused) {
        }
    }

    public wnc(va7 va7Var, cg4 cg4Var) {
        this.a = 14;
        va7Var.getClass();
        this.b = cg4Var;
    }

    public /* synthetic */ wnc(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
