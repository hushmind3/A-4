package defpackage;

import android.content.Context;
import android.content.Intent;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import com.bumptech.glide.a;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jna implements eq5, nd7, hc5, on7, z99, a2e, urd {
    public static volatile jna e;
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;
    public Object d;

    public jna(le1 le1Var) {
        this.a = 6;
        le1Var.getClass();
        this.c = le1Var;
        CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key.getClass();
        int[] iArr = (int[]) ((da1) le1Var).d(key);
        this.b = iArr != null ? g40.m(iArr, 18) : false;
        this.d = i3f.b(le1Var);
    }

    public static final /* synthetic */ String D(qld qldVar) {
        int iOrdinal;
        if (qldVar == null || (iOrdinal = qldVar.ordinal()) == 0) {
            return "none";
        }
        if (iOrdinal == 1) {
            return "integrity_only";
        }
        if (iOrdinal == 2) {
            return "privacy_and_integrity";
        }
        in3.n("Unknown SecurityLevel: ".concat(qldVar.toString()));
        return null;
    }

    public static final String E(hgd hgdVar) {
        String str = (String) hgdVar.a.get(qhd.f);
        if (str == null) {
            str = (String) hgdVar.a.get(hld.a);
        }
        return str == null ? "" : str;
    }

    public static boolean o(ic4 ic4Var, ic4 ic4Var2) {
        int i;
        boolean zB = ic4Var2.b();
        int i2 = ic4Var2.a;
        if (zB) {
            int i3 = ic4Var.a;
            return !(i3 == 2 && i2 == 1) && (i3 == 2 || i3 == 0 || i3 == i2) && ((i = ic4Var.b) == 0 || i == ic4Var2.b);
        }
        d21.n("Fully specified range ", ic4Var2, " not actually fully specified.");
        return false;
    }

    public static boolean q(ic4 ic4Var, ic4 ic4Var2, Set set) {
        if (set.contains(ic4Var2)) {
            return o(ic4Var, ic4Var2);
        }
        if (!sme.l(3, "CXCP")) {
            return false;
        }
        Log.d("CXCP", "DynamicRangeResolver: Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + ic4Var + "\nCandidate dynamic range:\n  " + ic4Var2);
        return false;
    }

    public static ic4 u(ic4 ic4Var, LinkedHashSet linkedHashSet, Set set) {
        if (ic4Var.a != 1) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ic4 ic4Var2 = (ic4) it.next();
                int i = ic4Var2.a;
                if (!ic4Var2.b()) {
                    in3.j("Fully specified DynamicRange must have fully defined encoding.");
                    break;
                }
                if (i != 1 && q(ic4Var, ic4Var2, set)) {
                    return ic4Var2;
                }
            }
        }
        return null;
    }

    public static jna v(Context context) {
        if (e == null) {
            synchronized (jna.class) {
                try {
                    if (e == null) {
                        e = new jna(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public static void y(Set set, ic4 ic4Var, zl3 zl3Var) {
        Set set2 = set;
        u4f.e("Cannot update already-empty constraints.", !set2.isEmpty());
        zl3Var.getClass();
        ic4Var.getClass();
        Set setB = ((lc4) zl3Var.b).b(ic4Var);
        Set set3 = setB;
        if (set3.isEmpty()) {
            return;
        }
        Set setT0 = zs2.t0(set);
        set.retainAll(set3);
        if (set2.isEmpty()) {
            mn5.p("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  ", ic4Var, "\nConstraints:\n  ", setB, "\nExisting constraints:\n  ", setT0);
        }
    }

    public void A(ScheduledFuture scheduledFuture) {
        boolean z;
        synchronized (this.c) {
            try {
                z = this.b;
                if (!z) {
                    this.d = scheduledFuture;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            scheduledFuture.cancel(false);
        }
    }

    public void B(rwd... rwdVarArr) {
        String[] strArr = new String[rwdVarArr.length];
        for (int i = 0; i < rwdVarArr.length; i++) {
            strArr[i] = rwdVarArr[i].a;
        }
        this.c = strArr;
    }

    public void C(bxd... bxdVarArr) {
        String[] strArr = new String[bxdVarArr.length];
        for (int i = 0; i < bxdVarArr.length; i++) {
            strArr[i] = bxdVarArr[i].a;
        }
        this.d = strArr;
    }

    @Override // defpackage.a2e
    public synchronized void a(ul4 ul4Var) {
        ul4 ul4Var2 = (ul4) this.c;
        if (ul4Var2 != ul4Var) {
            ul4Var2.a = null;
            this.c = ul4Var;
        }
    }

    @Override // defpackage.z99
    public void accept(Object obj, Object obj2) {
        ir6 ir6Var;
        boolean z;
        l3e l3eVar = (l3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            ir6Var = (ir6) ((ul4) this.c).a;
            z = this.b;
            ((ul4) this.c).a = null;
        }
        if (ir6Var == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            l3eVar.u(ir6Var, z, taskCompletionSource);
        }
    }

    @Override // defpackage.eq5
    public zp5 b() {
        Image imageAcquireLatestImage;
        synchronized (this.d) {
            try {
                imageAcquireLatestImage = ((ImageReader) this.c).acquireLatestImage();
            } catch (RuntimeException e2) {
                if (!"ImageReaderContext is not initialized".equals(e2.getMessage())) {
                    throw e2;
                }
                imageAcquireLatestImage = null;
            }
            if (imageAcquireLatestImage == null) {
                return null;
            }
            return new cn(imageAcquireLatestImage);
        }
    }

    @Override // defpackage.eq5
    public int c() {
        int imageFormat;
        synchronized (this.d) {
            imageFormat = ((ImageReader) this.c).getImageFormat();
        }
        return imageFormat;
    }

    @Override // defpackage.eq5
    public void close() {
        synchronized (this.d) {
            ((ImageReader) this.c).close();
        }
    }

    @Override // defpackage.on7
    public boolean d(long j) {
        km6 km6Var;
        rib ribVar = (rib) this.d;
        if (!ribVar.i() || ribVar.l().a.b.length() == 0 || (km6Var = ribVar.d) == null || km6Var.d() == null) {
            return false;
        }
        z(ribVar.l(), j, false, zyd.Y);
        return true;
    }

    @Override // defpackage.eq5
    public void e() {
        synchronized (this.d) {
            this.b = true;
            ((ImageReader) this.c).setOnImageAvailableListener(null, null);
        }
    }

    @Override // defpackage.urd
    public void f(vld vldVar, nod nodVar) {
        Object[] objArr = {((bqd) this.c).zzc(), iqd.e(vldVar)};
        iqd iqdVar = (iqd) this.d;
        iqdVar.j.b(2, "{0} SHUTDOWN with {1}", objArr);
        this.b = true;
        ti5 ti5Var = new ti5(10, this, nodVar, vldVar);
        cmd cmdVar = iqdVar.m;
        cmdVar.b(ti5Var);
        cmdVar.a();
    }

    @Override // defpackage.urd
    public void g(boolean z) {
        iqd iqdVar = (iqd) this.d;
        ypd ypdVar = new ypd(iqdVar, (bqd) this.c, z);
        cmd cmdVar = iqdVar.m;
        cmdVar.b(ypdVar);
        cmdVar.a();
    }

    @Override // defpackage.hc5
    public Object get() {
        if (this.b) {
            in3.j("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            return null;
        }
        moe.a("Glide registry");
        this.b = true;
        try {
            return y11.b((a) this.c, (ArrayList) this.d);
        } finally {
            this.b = false;
            Trace.endSection();
        }
    }

    @Override // defpackage.eq5
    public int getHeight() {
        int height;
        synchronized (this.d) {
            height = ((ImageReader) this.c).getHeight();
        }
        return height;
    }

    @Override // defpackage.eq5
    public Surface getSurface() {
        Surface surface;
        synchronized (this.d) {
            surface = ((ImageReader) this.c).getSurface();
        }
        return surface;
    }

    @Override // defpackage.eq5
    public int getWidth() {
        int width;
        synchronized (this.d) {
            width = ((ImageReader) this.c).getWidth();
        }
        return width;
    }

    @Override // defpackage.on7
    public void h() {
        if (this.b) {
            ((rib) this.d).n((ukb) this.c);
        }
    }

    @Override // defpackage.on7
    public boolean j(long j, baa baaVar, int i) {
        km6 km6Var;
        rib ribVar = (rib) this.d;
        if (!ribVar.i() || ribVar.l().a.b.length() == 0 || (km6Var = ribVar.d) == null || km6Var.d() == null) {
            return false;
        }
        s15 s15Var = ribVar.l;
        if (s15Var != null) {
            s15 s15Var2 = s15.b;
            s15Var.a();
        }
        ribVar.o = j;
        ribVar.t = -1;
        ribVar.e(true);
        long jZ = z(ribVar.l(), ribVar.o, true, baaVar);
        if (i >= 2) {
            this.b = true;
            this.c = new ukb(jZ);
        }
        return true;
    }

    public boolean k(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((zk7) this.d).b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            if (dp8.b(((gp8) obj).a, j)) {
                break;
            }
            i++;
        }
        gp8 gp8Var = (gp8) obj;
        if (gp8Var != null) {
            return gp8Var.h;
        }
        return false;
    }

    @Override // defpackage.eq5
    public void l(final dq5 dq5Var, final Executor executor) {
        Handler handler;
        synchronized (this.d) {
            this.b = false;
            ImageReader.OnImageAvailableListener onImageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: dn
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    jna jnaVar = this.a;
                    Executor executor2 = executor;
                    dq5 dq5Var2 = dq5Var;
                    synchronized (jnaVar.d) {
                        try {
                            if (!jnaVar.b) {
                                executor2.execute(new ml(1, jnaVar, dq5Var2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            };
            ImageReader imageReader = (ImageReader) this.c;
            if (f87.a != null) {
                handler = f87.a;
            } else {
                synchronized (f87.class) {
                    try {
                        if (f87.a == null) {
                            f87.a = Handler.createAsync(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                handler = f87.a;
            }
            imageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
        }
    }

    @Override // defpackage.on7
    public boolean m(long j, baa baaVar) {
        km6 km6Var;
        rib ribVar = (rib) this.d;
        if (!ribVar.i() || ribVar.l().a.b.length() == 0 || (km6Var = ribVar.d) == null || km6Var.d() == null) {
            return false;
        }
        z(ribVar.l(), j, false, baaVar);
        return true;
    }

    @Override // defpackage.on7
    public boolean n(long j) {
        rib ribVar = (rib) this.d;
        km6 km6Var = ribVar.d;
        if (km6Var == null || km6Var.d() == null || !ribVar.i()) {
            return false;
        }
        ribVar.t = -1;
        s15 s15Var = ribVar.l;
        if (s15Var != null) {
            s15 s15Var2 = s15.b;
            s15Var.a();
        }
        z(ribVar.l(), j, false, zyd.Y);
        return true;
    }

    @Override // defpackage.eq5
    public int p() {
        int maxImages;
        synchronized (this.d) {
            maxImages = ((ImageReader) this.c).getMaxImages();
        }
        return maxImages;
    }

    public boolean r(rb9 rb9Var) {
        boolean z = true;
        if (rb9Var == null) {
            return true;
        }
        boolean zRemove = ((Set) this.c).remove(rb9Var);
        if (!((HashSet) this.d).remove(rb9Var) && !zRemove) {
            z = false;
        }
        if (z) {
            rb9Var.clear();
        }
        return z;
    }

    @Override // defpackage.eq5
    public zp5 s() {
        Image imageAcquireNextImage;
        synchronized (this.d) {
            try {
                imageAcquireNextImage = ((ImageReader) this.c).acquireNextImage();
            } catch (RuntimeException e2) {
                if (!"ImageReaderContext is not initialized".equals(e2.getMessage())) {
                    throw e2;
                }
                imageAcquireNextImage = null;
            }
            if (imageAcquireNextImage == null) {
                return null;
            }
            return new cn(imageAcquireNextImage);
        }
    }

    @Override // defpackage.nd7
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public z70 i(qq9 qq9Var) throws Exception {
        MediaCodec mediaCodecCreateByCodecName;
        rd7 b80Var;
        int i;
        String str = ((sd7) qq9Var.a).a;
        z70 z70Var = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (!this.b || Build.VERSION.SDK_INT < 36) {
                    b80Var = new b80(mediaCodecCreateByCodecName, (HandlerThread) ((y70) this.d).get());
                    i = 0;
                } else {
                    b80Var = new e96(mediaCodecCreateByCodecName, 25);
                    i = 4;
                }
                z70 z70Var2 = new z70(mediaCodecCreateByCodecName, (HandlerThread) ((y70) this.c).get(), b80Var, (q45) qq9Var.f);
                try {
                    Trace.endSection();
                    Surface surface = (Surface) qq9Var.d;
                    if (surface == null && ((sd7) qq9Var.a).h && Build.VERSION.SDK_INT >= 35) {
                        i |= 8;
                    }
                    z70Var2.t((MediaFormat) qq9Var.b, surface, (MediaCrypto) qq9Var.e, i);
                    return z70Var2;
                } catch (Exception e2) {
                    e = e2;
                    z70Var = z70Var2;
                    if (z70Var != null) {
                        z70Var.release();
                    } else if (mediaCodecCreateByCodecName != null) {
                        mediaCodecCreateByCodecName.release();
                    }
                    throw e;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            mediaCodecCreateByCodecName = null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 10:
                StringBuilder sb = new StringBuilder();
                sb.append(super.toString());
                sb.append("{numRequests=");
                sb.append(((Set) this.c).size());
                sb.append(", isPaused=");
                return je3.m(sb, this.b, "}");
            default:
                return super.toString();
        }
    }

    public void w() {
        if (this.b || ((HashSet) this.d).isEmpty()) {
            return;
        }
        v20 v20Var = (v20) this.c;
        ul4 ul4Var = (ul4) v20Var.d;
        boolean z = false;
        v20Var.b = ((ConnectivityManager) ul4Var.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) ul4Var.get()).registerDefaultNetworkCallback((c10) v20Var.e);
            z = true;
        } catch (RuntimeException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e2);
            }
        }
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0215  */
    /* JADX WARN: Code duplicated, block: B:79:0x021f  */
    /* JADX WARN: Code duplicated, block: B:81:0x022b  */
    /* JADX WARN: Code duplicated, block: B:88:0x023e  */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x023e, please report this as an issue */
    public LinkedHashMap x(ArrayList arrayList, List list, List list2) {
        ic4 ic4Var;
        int i;
        int i2;
        ic4 ic4Var2;
        ic4 ic4Var3;
        Set set;
        ArrayList arrayList2;
        LinkedHashSet linkedHashSet;
        Iterator it;
        ic4 ic4VarU;
        ic4 ic4VarF;
        zl3 zl3Var = (zl3) this.d;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ic4 ic4Var4 = ((xg0) obj).d;
            ic4Var4.getClass();
            linkedHashSet2.add(ic4Var4);
        }
        Set setC = ((lc4) zl3Var.b).c();
        Set setS0 = zs2.s0(setC);
        Iterator it2 = linkedHashSet2.iterator();
        while (it2.hasNext()) {
            y(setS0, (ic4) it2.next(), zl3Var);
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = list2.iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            ic4Var = ic4.c;
            if (!zHasNext) {
                break;
            }
            e0c e0cVar = (e0c) list.get(((Number) it3.next()).intValue());
            ic4 ic4Var5 = (ic4) e0cVar.a(np5.D, ic4Var);
            ic4Var5.getClass();
            if (ic4Var5.equals(ic4Var)) {
                arrayList5.add(e0cVar);
            } else {
                int i5 = ic4Var5.a;
                int i6 = ic4Var5.b;
                if (i5 == 2 || ((i5 != 0 && i6 == 0) || (i5 == 0 && i6 != 0))) {
                    arrayList4.add(e0cVar);
                } else {
                    arrayList3.add(e0cVar);
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll(arrayList3);
        arrayList6.addAll(arrayList4);
        arrayList6.addAll(arrayList5);
        int size2 = arrayList6.size();
        while (i3 < size2) {
            Object obj2 = arrayList6.get(i3);
            int i7 = i3 + 1;
            e0c e0cVar2 = (e0c) obj2;
            ic4 ic4Var6 = (ic4) e0cVar2.a(np5.D, ic4Var);
            ic4Var6.getClass();
            String str = (String) e0cVar2.e(seb.U);
            str.getClass();
            if (ic4Var6.b()) {
                linkedHashSet = linkedHashSet2;
                i = size2;
                i2 = i7;
                if (setS0.contains(ic4Var6)) {
                    ic4Var2 = ic4Var6;
                    ic4Var3 = ic4Var;
                    set = setC;
                    arrayList2 = arrayList6;
                } else {
                    ic4Var3 = ic4Var;
                    set = setC;
                    arrayList2 = arrayList6;
                    ic4Var2 = null;
                }
            } else {
                int i8 = ic4Var6.a;
                int i9 = ic4Var6.b;
                i = size2;
                i2 = i7;
                ic4Var2 = ic4.d;
                if (i8 == 1 && i9 == 0) {
                    linkedHashSet = linkedHashSet2;
                    ic4Var3 = ic4Var;
                    set = setC;
                    arrayList2 = arrayList6;
                    if (!setS0.contains(ic4Var2)) {
                        ic4Var2 = null;
                    }
                } else {
                    ic4 ic4VarU2 = u(ic4Var6, linkedHashSet2, setS0);
                    ic4Var3 = ic4Var;
                    set = setC;
                    arrayList2 = arrayList6;
                    linkedHashSet = linkedHashSet2;
                    if (ic4VarU2 == null) {
                        ic4VarU2 = u(ic4Var6, linkedHashSet3, setS0);
                        if (ic4VarU2 != null) {
                            if (sme.l(3, "CXCP")) {
                                Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from concurrently bound use case.\n" + ic4Var6 + "\n->\n" + ic4VarU2);
                            }
                        } else if (!q(ic4Var6, ic4Var2, setS0)) {
                            if (i8 == 2 && (i9 == 10 || i9 == 0)) {
                                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                                if (Build.VERSION.SDK_INT >= 33) {
                                    ic4VarF = k5.f((le1) this.c);
                                    if (ic4VarF != null) {
                                        linkedHashSet4.add(ic4VarF);
                                    }
                                } else {
                                    ic4VarF = null;
                                }
                                linkedHashSet4.add(ic4.e);
                                ic4VarU = u(ic4Var6, linkedHashSet4, setS0);
                                if (ic4VarU == null) {
                                    it = setS0.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            ic4VarU = (ic4) it.next();
                                            if (ic4VarU.b()) {
                                                in3.j("Candidate dynamic range must be fully specified.");
                                                return null;
                                            }
                                            if (!ic4VarU.equals(ic4Var2)) {
                                                if (sme.l(3, "CXCP")) {
                                                    Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + ic4Var6 + "\n->\n" + ic4VarU);
                                                }
                                            }
                                        } else {
                                            ic4Var2 = null;
                                        }
                                    }
                                } else if (sme.l(3, "CXCP")) {
                                    StringBuilder sbR = je3.r("DynamicRangeResolver: Resolved dynamic range for use case ", str, "from ");
                                    sbR.append(ic4VarU.equals(ic4VarF) ? "recommended" : "required");
                                    sbR.append(" 10-bit supported dynamic range.\n");
                                    sbR.append(ic4Var6);
                                    sbR.append("\n->\n");
                                    sbR.append(ic4VarU);
                                    Log.d("CXCP", sbR.toString());
                                }
                            } else {
                                it = setS0.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ic4VarU = (ic4) it.next();
                                        if (ic4VarU.b()) {
                                            in3.j("Candidate dynamic range must be fully specified.");
                                            return null;
                                        }
                                        if (!ic4VarU.equals(ic4Var2) && o(ic4Var6, ic4VarU)) {
                                            if (sme.l(3, "CXCP")) {
                                                Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from validated dynamic range constraints or supported HDR dynamic ranges.\n" + ic4Var6 + "\n->\n" + ic4VarU);
                                            }
                                        }
                                    } else {
                                        ic4Var2 = null;
                                    }
                                }
                            }
                            ic4Var2 = ic4VarU;
                        } else if (sme.l(3, "CXCP")) {
                            Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " to no compatible HDR dynamic ranges.\n" + ic4Var6 + "\n->\n" + ic4Var2);
                        }
                    } else if (sme.l(3, "CXCP")) {
                        Log.d("CXCP", "DynamicRangeResolver: Resolved dynamic range for use case " + str + " from existing attached surface.\n" + ic4Var6 + "\n->\n" + ic4VarU2);
                    }
                    ic4Var2 = ic4VarU2;
                }
            }
            if (ic4Var2 == null) {
                mn5.q("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  ", (String) e0cVar2.e(seb.U), "\nRequested dynamic range:\n  ", ic4Var6, "\nSupported dynamic ranges:\n  ", set, "\nConstrained set of concurrent dynamic ranges:\n  ", setS0);
                return null;
            }
            y(setS0, ic4Var2, zl3Var);
            linkedHashMap.put(e0cVar2, ic4Var2);
            linkedHashSet2 = linkedHashSet;
            if (!linkedHashSet2.contains(ic4Var2)) {
                linkedHashSet3.add(ic4Var2);
            }
            size2 = i;
            i3 = i2;
            ic4Var = ic4Var3;
            setC = set;
            arrayList6 = arrayList2;
        }
        return linkedHashMap;
    }

    public long z(zib zibVar, long j, boolean z, baa baaVar) {
        rib ribVar = (rib) this.d;
        long jV = ribVar.v(zibVar, j, z, false, baaVar, false, null);
        if (!ukb.a((ukb) this.c, jV)) {
            this.b = false;
        }
        ribVar.r(ukb.c(jV) ? kh5.c : kh5.b);
        return jV;
    }

    @Override // defpackage.a2e
    public synchronized ul4 zza() {
        return (ul4) this.c;
    }

    @Override // defpackage.a2e
    public void zzc() {
        ir6 ir6Var;
        synchronized (this) {
            this.b = false;
            ir6Var = (ir6) ((ul4) this.c).a;
        }
        if (ir6Var != null) {
            ((ou4) this.d).b(ir6Var, 2441);
        }
    }

    @Override // defpackage.urd
    public void zze() {
        q4f.o("transportShutdown() must be called before transportTerminated().", this.b);
        bqd bqdVar = (bqd) this.c;
        Object[] objArr = {bqdVar.zzc()};
        iqd iqdVar = (iqd) this.d;
        iqdVar.j.b(2, "{0} Terminated", objArr);
        ypd ypdVar = new ypd(iqdVar, bqdVar, false);
        cmd cmdVar = iqdVar.m;
        cmdVar.b(ypdVar);
        cmdVar.a();
        Iterator it = iqdVar.l.iterator();
        if (it.hasNext()) {
            bqdVar.zze();
            throw null;
        }
        cmdVar.b(new gqd(this, 1));
        cmdVar.a();
    }

    public jna(swd swdVar) {
        this.a = 15;
        this.c = swdVar.a;
        this.d = swdVar.b;
        this.b = swdVar.c;
    }

    public jna(ou4 ou4Var, ul4 ul4Var) {
        this.a = 12;
        Objects.requireNonNull(ou4Var);
        this.d = ou4Var;
        this.b = true;
        this.c = ul4Var;
    }

    public jna(iqd iqdVar, bqd bqdVar) {
        this.a = 13;
        this.d = iqdVar;
        this.b = false;
        this.c = bqdVar;
    }

    public jna(int i) {
        this.a = i;
        switch (i) {
            case 15:
                break;
            default:
                this.c = Collections.newSetFromMap(new WeakHashMap());
                this.d = new HashSet();
                break;
        }
    }

    public jna(a67 a67Var, zk7 zk7Var) {
        this.a = 7;
        this.c = a67Var;
        this.d = zk7Var;
    }

    public jna(Object obj) {
        this.a = 14;
        this.c = obj;
    }

    public jna(ImageReader imageReader) {
        this.a = 1;
        this.d = new Object();
        this.b = true;
        this.c = imageReader;
    }

    public jna(Context context) {
        this.a = 0;
        this.d = new HashSet();
        this.c = new v20(new ul4(new ae5(context, false)), new ina(this));
    }

    public jna(y70 y70Var, y70 y70Var2) {
        this.a = 2;
        this.c = y70Var;
        this.d = y70Var2;
        this.b = true;
    }

    public jna(a aVar, ArrayList arrayList, tyc tycVar) {
        this.a = 9;
        this.c = aVar;
        this.d = arrayList;
    }

    public jna(Set set) {
        this.a = 8;
        set.getClass();
        this.c = set;
        this.d = new LinkedHashSet();
    }

    public jna(String str, v7 v7Var, boolean z) {
        this.a = 5;
        str.getClass();
        this.c = str;
        this.d = v7Var;
        this.b = z;
    }

    public jna(String str, a72 a72Var, boolean z) {
        this.a = 4;
        str.getClass();
        this.c = str;
        this.d = a72Var;
        this.b = z;
    }

    public jna(Intent intent, Bundle bundle, boolean z) {
        this.a = 3;
        this.c = intent;
        this.d = bundle;
        this.b = z;
    }

    public jna(rib ribVar) {
        this.a = 11;
        this.d = ribVar;
        this.b = true;
    }
}
