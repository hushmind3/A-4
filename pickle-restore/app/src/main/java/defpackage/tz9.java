package defpackage;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.crypto.tink.shaded.protobuf.n;
import com.google.firebase.messaging.FirebaseMessaging;
import com.pickle.client.R;
import com.pickle.client.platform.push.TaskProgressDismissReceiver;
import com.pickle.client.protocol.account.AccountApiRequestError;
import java.io.IOException;
import java.net.URI;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.serialization.KSerializer;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class tz9 implements retrofit2.Converter<Object, Object>, dagger.internal.Factory<Object>, androidx.media3.extractor.text.Subtitle, OnCompleteListener {
    public static tz9 e;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public tz9(de1 de1Var, Size size) {
        Rational rational;
        this.a = 9;
        this.b = de1Var;
        de1Var.d();
        de1Var.n();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listA = de1Var.A(256);
            if (listA.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listA, new hv2(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.c = rational;
        hg5 hg5Var = new hg5();
        hg5Var.a = de1Var.d();
        hg5Var.b = de1Var.n();
        hg5Var.d = rational;
        hg5Var.c = rational == null || rational.getNumerator() >= rational.getDenominator();
        this.d = hg5Var;
    }

    public static tz9 C(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new tz9(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0), 13);
    }

    public static /* synthetic */ Object J(tz9 tz9Var, String str, String str2, String str3, adc adcVar, String str4, String str5, String str6, h9b h9bVar, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            adcVar = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            str5 = null;
        }
        if ((i & 64) != 0) {
            str6 = null;
        }
        return tz9Var.I(str, str2, str3, adcVar, str4, str5, str6, h9bVar);
    }

    public static void L(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void M(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Size size2 = (Size) list.get(i);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static KeyGenParameterSpec N(String str, boolean z, boolean z2) {
        KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(str, 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256");
        digests.getClass();
        if (z) {
            digests.setIsStrongBoxBacked(true);
        }
        if (z2) {
            digests.setUserAuthenticationRequired(true);
            if (Build.VERSION.SDK_INT >= 30) {
                digests.setUserAuthenticationParameters(10, 3);
            } else {
                digests.setUserAuthenticationValidityDurationSeconds(10);
            }
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = digests.build();
        keyGenParameterSpecBuild.getClass();
        return keyGenParameterSpecBuild;
    }

    public static Object i(Task task) throws IOException {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e2) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e3);
        }
    }

    public static tz9 n(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        tz9 tz9Var = new tz9(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) tz9Var.c)) {
            try {
                ((ArrayDeque) tz9Var.c).clear();
                String string = ((SharedPreferences) tz9Var.b).getString("topic_operation_queue", "");
                if (!TextUtils.isEmpty(string) && string.contains(",")) {
                    String[] strArrSplit = string.split(",", -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) tz9Var.c).add(str);
                        }
                    }
                    return tz9Var;
                }
                return tz9Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ArrayList v(ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(t40.a);
        arrayList2.add(t40.c);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size2 = (Size) obj2;
            Rational rational = new Rational(size2.getWidth(), size2.getHeight());
            if (!arrayList2.contains(rational)) {
                int size3 = arrayList2.size();
                int i2 = 0;
                do {
                    if (i2 >= size3) {
                        arrayList2.add(rational);
                        break;
                    }
                    obj = arrayList2.get(i2);
                    i2++;
                } while (!t40.a((Rational) obj, size2));
            }
        }
        return arrayList2;
    }

    public static Rational x(int i, boolean z) {
        if (i == -1 || i == 0) {
            return z ? t40.a : t40.b;
        }
        if (i == 1) {
            return z ? t40.c : t40.d;
        }
        androidx.camera.core.Logger.e("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i);
        return null;
    }

    public static HashMap z(ArrayList arrayList) {
        HashMap map = new HashMap();
        ArrayList arrayListV = v(arrayList);
        int size = arrayListV.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListV.get(i2);
            i2++;
            map.put((Rational) obj, new ArrayList());
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Size size3 = (Size) obj2;
            for (Rational rational : map.keySet()) {
                if (t40.a(rational, size3)) {
                    ((List) map.get(rational)).add(size3);
                }
            }
        }
        return map;
    }

    public boolean A() {
        if (((r0b) this.b).getValue() != this.d) {
            return true;
        }
        tz9 tz9Var = (tz9) this.c;
        return tz9Var != null && tz9Var.A();
    }

    public Map B() {
        Map mapD;
        String string = ((SharedPreferences) this.d).getString("stamps", null);
        if (string != null) {
            v96.Companion.getClass();
            v96 v96VarB = q96.b(string);
            if (v96VarB != null && (mapD = v96VarB.d()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : mapD.entrySet()) {
                    String str = (String) entry.getKey();
                    Double dC = ((v96) entry.getValue()).c();
                    vb8 vb8Var = dC != null ? new vb8(str, Long.valueOf((long) dC.doubleValue())) : null;
                    if (vb8Var != null) {
                        arrayList.add(vb8Var);
                    }
                }
                return bb7.r(arrayList);
            }
        }
        return wj4.a;
    }

    public void D(Activity activity, nfc nfcVar) {
        WeakHashMap weakHashMap = (WeakHashMap) this.d;
        activity.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) this.c;
        reentrantLock.lock();
        try {
            if (nfcVar.equals((nfc) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            Iterator it = ((vla) ((r87) this.b).b).b.iterator();
            it.getClass();
            while (it.hasNext()) {
                ula ulaVar = (ula) it.next();
                if (ulaVar.a.equals(activity)) {
                    ulaVar.d = nfcVar;
                    ulaVar.b.execute(new u77(23, ulaVar, nfcVar));
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00e8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void E(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz9.E(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object F(Map map, mc3 mc3Var) throws AccountApiRequestError {
        wcc wccVar;
        e6 e6Var = (e6) this.b;
        if (mc3Var instanceof wcc) {
            wccVar = (wcc) mc3Var;
            int i = wccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wccVar.c = i - Integer.MIN_VALUE;
            } else {
                wccVar = new wcc(this, mc3Var);
            }
        } else {
            wccVar = new wcc(this, mc3Var);
        }
        Object objF = wccVar.a;
        int i2 = wccVar.c;
        if (i2 == 0) {
            ac5.d(objF);
            List list = e6.e;
            HttpUrl httpUrlG = e6Var.g("api/widgets/messages", wj4.a);
            byte[] bArrA = e6.a(map);
            wccVar.c = 1;
            objF = e6Var.f("POST", httpUrlG, bArrA, wccVar);
            af3 af3Var = af3.a;
            if (objF == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        v96.Companion.getClass();
        v96 v96VarC = q96.c((byte[]) objF);
        if (v96VarC != null) {
            if (v96VarC.d() == null) {
                v96VarC = null;
            }
            if (v96VarC != null) {
                return v96VarC;
            }
        }
        throw new AccountApiRequestError("invalid_response", null);
    }

    public void G() {
        ((TypedArray) this.c).recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object H(String str, int i, Map map, mc3 mc3Var) throws AccountApiRequestError {
        xcc xccVar;
        String strE;
        Double dC;
        if (mc3Var instanceof xcc) {
            xccVar = (xcc) mc3Var;
            int i2 = xccVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xccVar.c = i2 - Integer.MIN_VALUE;
            } else {
                xccVar = new xcc(this, mc3Var);
            }
        } else {
            xccVar = new xcc(this, mc3Var);
        }
        Object objF = xccVar.a;
        int i3 = xccVar.c;
        if (i3 == 0) {
            ac5.d(objF);
            Map mapJ = bb7.j(new vb8("v", new s96(1.0d)), new vb8("kind", new u96("save")), new vb8("widget", new u96(str)), new vb8("revision", new s96(i)), new vb8("data", new t96(map)));
            xccVar.c = 1;
            objF = F(mapJ, xccVar);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        v96 v96Var = (v96) objF;
        v96 v96VarH = v96Var.h("revision");
        if (v96VarH != null && (dC = v96VarH.c()) != null) {
            return new Integer((int) dC.doubleValue());
        }
        v96 v96VarH2 = v96Var.h("error");
        if (v96VarH2 == null || (strE = v96VarH2.e()) == null) {
            strE = "invalid_response";
        }
        throw new AccountApiRequestError(strE, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public Object I(String str, String str2, String str3, adc adcVar, String str4, String str5, String str6, mc3 mc3Var) throws AccountApiRequestError {
        ycc yccVar;
        String strE;
        if (mc3Var instanceof ycc) {
            yccVar = (ycc) mc3Var;
            int i = yccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yccVar.c = i - Integer.MIN_VALUE;
            } else {
                yccVar = new ycc(this, mc3Var);
            }
        } else {
            yccVar = new ycc(this, mc3Var);
        }
        Object objF = yccVar.a;
        int i2 = yccVar.c;
        if (i2 == 0) {
            ac5.d(objF);
            LinkedHashMap linkedHashMapI = bb7.i(new vb8("v", new s96(1.0d)), new vb8("kind", new u96(str)), new vb8("widget", new u96(str2)), new vb8("seq", new s96(((AtomicInteger) this.d).incrementAndGet())));
            if (!str.equals("command_result")) {
                linkedHashMapI.put("in_call", new p96(((m80) this.c).a.get()));
            }
            if (str3 != null) {
                mg1.t(str3, linkedHashMapI, "text");
            }
            if (adcVar != null) {
                linkedHashMapI.put("origin", new u96(adcVar.a));
            }
            if (str4 != null) {
                mg1.t(str4, linkedHashMapI, "command_id");
            }
            if (str5 != null) {
                mg1.t(str5, linkedHashMapI, "status");
            }
            if (str6 != null) {
                mg1.t(str6, linkedHashMapI, "reason");
            }
            yccVar.c = 1;
            objF = F(linkedHashMapI, yccVar);
            Object obj = af3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objF);
        }
        v96 v96Var = (v96) objF;
        v96 v96VarH = v96Var.h("status");
        if (x16.d(v96VarH != null ? v96VarH.e() : null, "ok")) {
            return kotlin.Unit.INSTANCE;
        }
        v96 v96VarH2 = v96Var.h("error");
        if (v96VarH2 == null || (strE = v96VarH2.e()) == null) {
            strE = "invalid_response";
        }
        throw new AccountApiRequestError(strE, null);
    }

    public void K(Object obj) {
        long jF = xne.f();
        if (jF == imb.a) {
            this.d = obj;
            return;
        }
        synchronized (this.c) {
            cmb cmbVar = (cmb) ((AtomicReference) this.b).get();
            int iA = cmbVar.a(jF);
            if (iA < 0) {
                ((AtomicReference) this.b).set(cmbVar.b(obj, jF));
            } else {
                cmbVar.c[iA] = obj;
            }
        }
    }

    public void O(Map map, LinkedHashSet linkedHashSet) {
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.d).edit();
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new s96(((Number) entry.getValue()).longValue()));
        }
        editorEdit.putString("stamps", new t96(linkedHashMap).i()).putStringSet("dismissed", zs2.M(linkedHashSet, map.keySet())).apply();
    }

    public void P(Object obj, String str) {
        tz9 tz9Var = new tz9(27);
        ((tz9) this.d).d = tz9Var;
        this.d = tz9Var;
        tz9Var.c = obj;
        tz9Var.b = str;
    }

    @Override
    public int getNextEventTimeIndex(long j) {
        long[] jArr = (long[]) this.d;
        int iA = m1c.a(jArr, j, false);
        if (iA < jArr.length) {
            return iA;
        }
        return -1;
    }

    @Override
    public long getEventTime(int i) {
        long[] jArr = (long[]) this.d;
        q4f.f(i >= 0);
        q4f.f(i < jArr.length);
        return jArr[i];
    }

    @Override
    public List getCues(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                wbc wbcVar = (wbc) list.get(i);
                oh3 oh3Var = wbcVar.a;
                if (oh3Var.e == -3.4028235E38f) {
                    arrayList2.add(wbcVar);
                } else {
                    arrayList.add(oh3Var);
                }
            }
        }
        Collections.sort(arrayList2, new yo(25));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            nh3 nh3VarA = ((wbc) arrayList2.get(i3)).a.a();
            nh3VarA.e = (-1) - i3;
            nh3VarA.f = 1;
            arrayList.add(nh3VarA.a());
        }
        return arrayList;
    }

    @Override
    public Object convert(Object obj) {
        fo5 fo5Var = (fo5) this.d;
        MediaType mediaType = (MediaType) this.b;
        String strD = ((kotlinx.serialization.json.Json) fo5Var.a).encodeToString((KSerializer) this.c, obj);
        return RequestBody.Companion.create(strD, mediaType);
    }

    @Override
    public int getEventTimeCount() {
        return ((long[]) this.d).length;
    }

    public void f(gfb gfbVar, int i, boolean z, boolean z2) {
        Map mapSingletonMap;
        gfbVar.getClass();
        boolean z3 = gfbVar.c;
        long j = gfbVar.d;
        String str = gfbVar.b;
        NotificationManager notificationManager = (NotificationManager) this.c;
        if (notificationManager == null) {
            return;
        }
        Map mapB = B();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapB.entrySet()) {
            if (((Number) entry.getValue()).longValue() >= j - 172800) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Long l = (Long) linkedHashMap.get(str);
        if (l != null) {
            if (j < l.longValue()) {
                return;
            }
            if (j == l.longValue()) {
                if (!z2 || z3) {
                    return;
                }
                StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                activeNotifications.getClass();
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (statusBarNotification.getId() == 4003 && x16.d(statusBarNotification.getTag(), str)) {
                        return;
                    }
                }
            }
        }
        Set<String> stringSet = ((SharedPreferences) this.d).getStringSet("dismissed", null);
        if (stringSet == null) {
            stringSet = zj4.a;
        }
        LinkedHashSet linkedHashSetM = zs2.M(stringSet, linkedHashMap.keySet());
        if (z3) {
            if (l == null || linkedHashSetM.contains(str) || gfbVar.g <= 0 || !p()) {
                notificationManager.cancel(str, 4003);
            } else {
                notificationManager.notify(str, 4003, j(gfbVar, i, z));
            }
        } else if (!linkedHashSetM.contains(str)) {
            if (!p()) {
                return;
            } else {
                notificationManager.notify(str, 4003, j(gfbVar, i, z));
            }
        }
        Long lValueOf = Long.valueOf(j);
        if (linkedHashMap.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, lValueOf);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
            linkedHashMap2.put(str, lValueOf);
            mapSingletonMap = linkedHashMap2;
        }
        O(mapSingletonMap, linkedHashSetM);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(String str, String str2, boolean z, mc3 mc3Var) {
        y7a y7aVar;
        kr9 kr9Var;
        CancellationException e2;
        boolean zBooleanValue;
        if (mc3Var instanceof y7a) {
            y7aVar = (y7a) mc3Var;
            int i = y7aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                y7aVar.e = i - Integer.MIN_VALUE;
            } else {
                y7aVar = new y7a(this, mc3Var);
            }
        } else {
            y7aVar = new y7a(this, mc3Var);
        }
        Object obj = y7aVar.c;
        af3 af3Var = af3.a;
        int i2 = y7aVar.e;
        if (i2 == 0) {
            ac5.d(obj);
            kr9 kr9Var2 = new kr9(kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null), str2);
            synchronized (this.c) {
                try {
                    kr9 kr9Var3 = (kr9) this.d;
                    if (kr9Var3 != null) {
                        ((kotlinx.coroutines.CompletableDeferred<Object>) kr9Var3.c).complete(null);
                    }
                    this.d = kr9Var2;
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                try {
                    yz yzVar = (yz) this.b;
                    try {
                        Boolean boolValueOf = Boolean.valueOf(z);
                        y7aVar.a = kr9Var2;
                        y7aVar.b = z;
                        y7aVar.e = 1;
                        Object objInvoke = yzVar.invoke(str, boolValueOf, y7aVar);
                        if (objInvoke != af3Var) {
                            obj = objInvoke;
                            kr9Var = kr9Var2;
                        }
                    } catch (CancellationException e3) {
                        e2 = e3;
                        kr9Var = kr9Var2;
                        o(kr9Var, null);
                        throw e2;
                    }
                } catch (CancellationException e4) {
                    e2 = e4;
                }
            } catch (Exception unused) {
                kr9Var = kr9Var2;
                zBooleanValue = false;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ac5.d(obj);
                return obj;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = y7aVar.b;
        kr9Var = y7aVar.a;
        try {
            ac5.d(obj);
        } catch (CancellationException e5) {
            e2 = e5;
            o(kr9Var, null);
            throw e2;
        } catch (Exception unused2) {
            zBooleanValue = false;
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            o(kr9Var, null);
            return null;
        }
        kotlinx.coroutines.CompletableDeferred<Object> yy2Var = (kotlinx.coroutines.CompletableDeferred<Object>) kr9Var.c;
        y7aVar.a = null;
        y7aVar.b = z;
        y7aVar.e = 2;
        Object objW = yy2Var.await(y7aVar);
        return objW == af3Var ? af3Var : objW;
    }

    @Override // defpackage.my8
    public Object get() {
        switch (this.a) {
            case 8:
                long jF = xne.f();
                if (jF == imb.a) {
                    return this.d;
                }
                cmb cmbVar = (cmb) ((AtomicReference) this.b).get();
                int iA = cmbVar.a(jF);
                if (iA >= 0) {
                    return cmbVar.c[iA];
                }
                return null;
            default:
                return new ysb(new ub6(15), new wn6(13), (bs3) ((v7) this.b).get(), (com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader) ((dagger.internal.Factory<Object>) this.c).get(), (ft7) ((rgc) this.d).get());
        }
    }

    public boolean h() {
        Boolean bool = (Boolean) this.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            boolean zIsInsideSecureHardware = true;
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("pickle.secure.device.probe", 4).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256").build());
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(keyPairGenerateKeyPair.getPrivate().getAlgorithm(), "AndroidKeyStore").getKeySpec(keyPairGenerateKeyPair.getPrivate(), KeyInfo.class);
            if (Build.VERSION.SDK_INT < 31) {
                zIsInsideSecureHardware = keyInfo.isInsideSecureHardware();
            } else if (keyInfo.getSecurityLevel() != 1 && keyInfo.getSecurityLevel() != 2 && keyInfo.getSecurityLevel() != -1) {
                zIsInsideSecureHardware = false;
            }
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("pickle.secure.device.probe");
            z = zIsInsideSecureHardware;
        } catch (Exception unused) {
        }
        this.d = Boolean.valueOf(z);
        return z;
    }

    public Notification j(gfb gfbVar, int i, boolean z) {
        IconCompat iconCompatA;
        IconCompat iconCompat;
        Context context = (Context) this.b;
        zeb zebVar = gfbVar.e;
        boolean z2 = gfbVar.c;
        String str = gfbVar.b;
        String str2 = zebVar.c;
        String str3 = zebVar.d;
        String str4 = zebVar.b;
        Integer num = x16.d(str2, "attention") ? -12085265 : x16.d(str2, "failure") ? -38878 : null;
        s08 s08Var = new s08();
        s08Var.a = 0;
        if (num != null) {
            s08Var.a = num.intValue();
        }
        t08 t08Var = new t08();
        t08Var.b = new ArrayList();
        t08Var.c = new ArrayList();
        t08Var.d = 0;
        t08Var.e = true;
        List<s08> listJ = at2.j(s08Var);
        ArrayList arrayList = t08Var.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            t08Var.b = arrayList;
        }
        arrayList.clear();
        for (s08 s08Var2 : listJ) {
            ArrayList arrayList2 = t08Var.b;
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                t08Var.b = arrayList2;
            }
            s08Var2.getClass();
            arrayList2.add(s08Var2);
        }
        t08Var.d = zebVar.i ? 1000 : ic7.h(h6f.a(zebVar.g, 0.0d, 1.0d) * 1000.0d);
        t08Var.e = true;
        PorterDuff.Mode mode = IconCompat.k;
        t08Var.f = IconCompat.a(context.getResources(), context.getPackageName(), R.drawable.ic_task_progress_end);
        Iterator it = zebVar.h.iterator();
        while (it.hasNext()) {
            int iH = ic7.h(((Number) it.next()).doubleValue() * 1000.0d);
            if (iH > 0 && iH < 1000) {
                r08 r08Var = new r08();
                r08Var.b = 0;
                r08Var.a = iH;
                if (num != null) {
                    r08Var.b = num.intValue();
                }
                ArrayList arrayList3 = t08Var.c;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    t08Var.c = arrayList3;
                }
                if (iH > 0) {
                    arrayList3.add(r08Var);
                }
            }
        }
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", f20.b.a).setPackage(context.getPackageName()).addFlags(268435456);
        intentAddFlags.getClass();
        PendingIntent activity = PendingIntent.getActivity(context, str.hashCode(), intentAddFlags, 201326592);
        activity.getClass();
        long j = z2 ? gfbVar.g : 28800000L;
        j08 j08Var = new j08(context, "task_progress");
        Notification notification = j08Var.z;
        notification.icon = i;
        j08Var.e = j08.c(zebVar.a);
        j08Var.e(t08Var);
        j08Var.r = "progress";
        j08Var.l = false;
        boolean z3 = !z;
        j08Var.d(8, z3);
        j08Var.A = z3;
        j08Var.h = activity;
        int i2 = TaskProgressDismissReceiver.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, str.hashCode(), new Intent(context, (Class<?>) TaskProgressDismissReceiver.class).putExtra("display_id", str).putExtra("expires_at", SystemClock.elapsedRealtime() + j), 201326592);
        broadcast.getClass();
        notification.deleteIntent = broadcast;
        if (str4.length() > 0) {
            j08Var.f = j08.c(str4);
        }
        String str5 = zebVar.e;
        Integer numValueOf = x16.d(str5, "approval") ? Integer.valueOf(R.drawable.ic_task_progress_approval) : x16.d(str5, "input") ? Integer.valueOf(R.drawable.ic_task_progress_input) : null;
        if (numValueOf != null) {
            Icon iconN = i4d.n(IconCompat.a(context.getResources(), context.getPackageName(), numValueOf.intValue()), context);
            if (iconN == null) {
                iconCompatA = null;
            } else {
                int type = iconN.getType();
                if (type != 2) {
                    if (type == 4) {
                        Uri uri = iconN.getUri();
                        uri.getClass();
                        String string = uri.toString();
                        string.getClass();
                        iconCompat = new IconCompat(4);
                        iconCompat.b = string;
                    } else if (type != 6) {
                        iconCompat = new IconCompat(-1);
                        iconCompat.b = iconN;
                    } else {
                        Uri uri2 = iconN.getUri();
                        uri2.getClass();
                        String string2 = uri2.toString();
                        string2.getClass();
                        iconCompat = new IconCompat(6);
                        iconCompat.b = string2;
                    }
                    iconCompatA = iconCompat;
                } else {
                    iconCompatA = IconCompat.a(null, iconN.getResPackage(), iconN.getResId());
                }
            }
            j08Var.i = iconCompatA;
        }
        j08Var.w = j;
        if (z2) {
            j08Var.d(2, false);
            j08Var.d(16, true);
        } else {
            j08Var.d(2, true);
            j08Var.b().putBoolean("android.requestPromotedOngoing", true);
            if (str3.length() > 0) {
                j08Var.g = str3;
                if (Build.VERSION.SDK_INT < 36) {
                    j08Var.b().putString("android.shortCriticalText", str3);
                }
            }
            if (x16.d(zebVar.c, "attention")) {
                j08Var.b.add(new f08(0, gpc.a.a(), activity));
            }
        }
        Notification notificationA = j08Var.a();
        notificationA.getClass();
        return notificationA;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object k(String str, String str2, mc3 mc3Var) throws AccountApiRequestError {
        vcc vccVar;
        if (mc3Var instanceof vcc) {
            vccVar = (vcc) mc3Var;
            int i = vccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vccVar.c = i - Integer.MIN_VALUE;
            } else {
                vccVar = new vcc(this, mc3Var);
            }
        } else {
            vccVar = new vcc(this, mc3Var);
        }
        vcc vccVar2 = vccVar;
        Object objC = vccVar2.a;
        int i2 = vccVar2.c;
        if (i2 == 0) {
            ac5.d(objC);
            HashMap map = new HashMap();
            if (str2 != null) {
                map.put("If-None-Match", "\"" + str2 + "\"");
            }
            e6 e6Var = (e6) this.b;
            Map mapSingletonMap = Collections.singletonMap("path", str);
            mapSingletonMap.getClass();
            HttpUrl httpUrlG = e6Var.g("api/widget-bundle", mapSingletonMap);
            vccVar2.c = 1;
            objC = e6.c(e6Var, "GET", httpUrlG, null, map, null, vccVar2, 20);
            af3 af3Var = af3.a;
            if (objC == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objC);
        }
        z5 z5Var = (z5) objC;
        int i3 = z5Var.a;
        byte[] bArr = z5Var.c;
        if (i3 == 304) {
            return occ.a;
        }
        if (200 > i3 || i3 >= 300) {
            List list = e6.e;
            throw k6f.b(bArr, i3);
        }
        String strA = z5Var.b.a("ETag");
        if (strA == null) {
            strA = "";
        }
        String strQ0 = d4b.q0(strA, '\"');
        if (strQ0.length() != 0) {
            return new ncc(bArr, strQ0);
        }
        throw new AccountApiRequestError("invalid_response", null);
    }

    public boolean l(String str) {
        kr9 kr9Var;
        synchronized (this.c) {
            kr9Var = (kr9) this.d;
        }
        if (kr9Var != null) {
            if (k4b.y(str, ((String) kr9Var.b) + ":", false)) {
                o(kr9Var, str);
                return true;
            }
        }
        return false;
    }

    public void m(k8b k8bVar, Map.Entry entry) {
        k8b k8bVar2 = (k8b) entry.getValue();
        androidx.camera.core.Logger.d("SurfaceProcessorNode", "     -> outputEdge = " + k8bVar2);
        dj0 dj0Var = null;
        dj0 dj0Var2 = new dj0(k8bVar.g.a, ((li0) entry.getKey()).d, k8bVar.c ? (fe1) this.c : null, ((li0) entry.getKey()).f, ((li0) entry.getKey()).g);
        int i = ((li0) entry.getKey()).c;
        k8bVar2.getClass();
        aoe.h();
        k8bVar2.a();
        u4f.e("Consumer can only be linked once.", !k8bVar2.j);
        k8bVar2.j = true;
        j8b j8bVar = k8bVar2.l;
        rn1 rn1VarI = bhe.i(j8bVar.c(), new i8b(k8bVar2, j8bVar, i, dj0Var2, dj0Var), g87.b());
        rn1VarI.a(new j85(0, rn1VarI, new kr9(19, this, k8bVar2)), g87.b());
    }

    public void o(kr9 kr9Var, String str) {
        synchronized (this.c) {
            if (((kr9) this.d) == kr9Var) {
                this.d = null;
            }
        }
        ((kotlinx.coroutines.CompletableDeferred<Object>) kr9Var.c).complete(str);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public /* synthetic */ void onComplete(Task task) {
        vk9 vk9Var = (vk9) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        kma kmaVar = vk9Var.a;
        synchronized (kmaVar) {
            kmaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public boolean p() {
        NotificationManager notificationManager = (NotificationManager) this.c;
        if (notificationManager == null || !notificationManager.areNotificationsEnabled()) {
            return false;
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("task_progress");
        return notificationChannel == null || notificationChannel.getImportance() != 0;
    }

    public ColorStateList q(int i) {
        int resourceId;
        ColorStateList colorStateListF;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListF = nd0.f((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListF;
    }

    public Drawable r(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : hyc.e((Context) this.b, resourceId);
    }

    public Drawable s(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        ex exVarA = ex.a();
        Context context = (Context) this.b;
        synchronized (exVarA) {
            drawableE = exVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface t(int i, int i2, w0 w0Var) {
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedValue typedValue = (TypedValue) this.d;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.d = typedValue;
        }
        TypedValue typedValue2 = typedValue;
        Context context = (Context) this.b;
        ThreadLocal threadLocal = vd9.a;
        if (context.isRestricted()) {
            return null;
        }
        return vd9.b(context, resourceId, typedValue2, i2, w0Var, true);
    }

    public String toString() {
        String str = "";
        switch (this.a) {
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                dxb dxbVar = (dxb) ((dxb) this.c).c;
                while (dxbVar != null) {
                    Object obj = dxbVar.b;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    dxbVar = (dxb) dxbVar.c;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                tz9 tz9Var = (tz9) ((tz9) this.c).d;
                while (tz9Var != null) {
                    Object obj2 = tz9Var.c;
                    sb2.append(str);
                    String str2 = (String) tz9Var.b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        String strDeepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) strDeepToString2, 1, strDeepToString2.length() - 1);
                    }
                    tz9Var = (tz9) tz9Var.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(vd5 vd5Var) {
        try {
            aqe aqeVar = (aqe) this.c;
            coc cocVar = new coc(this, vd5Var);
            Parcel parcelI = aqeVar.i();
            mid.d(parcelI, cocVar);
            aqeVar.k(parcelI, 9);
        } catch (RemoteException e2) {
            o1c.l(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    public ArrayList w(e0c e0cVar) {
        Size[] sizeArr;
        Rational rational;
        de1 de1Var = (de1) this.b;
        sp5 sp5Var = (sp5) e0cVar;
        List list = (List) sp5Var.a(sp5.N, null);
        ArrayList arrayList = list != null ? new ArrayList(list) : null;
        if (arrayList != null) {
            return arrayList;
        }
        uc9 uc9Var = (uc9) sp5Var.a(sp5.M, null);
        List list2 = (List) sp5Var.a(sp5.L, null);
        int iQ = e0cVar.q();
        if (list2 == null) {
            sizeArr = null;
            break;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it.next();
            if (((Integer) pair.first).intValue() == iQ) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        if (listAsList == null) {
            listAsList = de1Var.A(iQ);
        }
        ArrayList arrayList2 = new ArrayList(listAsList);
        Collections.sort(arrayList2, new hv2(true));
        if (arrayList2.isEmpty()) {
            androidx.camera.core.Logger.w("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iQ + ".");
        }
        int i = 0;
        if (uc9Var != null) {
            Size size = (Size) ((sp5) e0cVar).a(sp5.K, null);
            sp5Var.F(0);
            if (!((Boolean) e0cVar.a(e0c.k0, Boolean.FALSE)).booleanValue()) {
                e0cVar.q();
            }
            androidx.camera.core.Logger.d("SupportedOutputSizesCollector", "useCaseConfig = " + e0cVar + ", candidateSizes = " + arrayList2);
            uc9 uc9Var2 = (uc9) sp5Var.e(sp5.M);
            Rational rational2 = (Rational) this.c;
            zyd zydVar = uc9Var2.a;
            HashMap mapZ = z(arrayList2);
            boolean z = rational2 == null || rational2.getNumerator() >= rational2.getDenominator();
            zydVar.getClass();
            Rational rationalX = x(0, z);
            ArrayList arrayList3 = new ArrayList(mapZ.keySet());
            Collections.sort(arrayList3, new s40(rationalX, rational2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size2 = arrayList3.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList3.get(i2);
                i2++;
                Rational rational3 = (Rational) obj;
                linkedHashMap.put(rational3, (List) mapZ.get(rational3));
            }
            if (size != null) {
                Size size3 = hoa.a;
                int height = size.getHeight() * size.getWidth();
                Iterator it2 = linkedHashMap.keySet().iterator();
                while (it2.hasNext()) {
                    List<Size> list3 = (List) linkedHashMap.get((Rational) it2.next());
                    ArrayList arrayList4 = new ArrayList();
                    for (Size size4 : list3) {
                        if (hoa.a(size4) <= height) {
                            arrayList4.add(size4);
                        }
                    }
                    list3.clear();
                    list3.addAll(arrayList4);
                }
            }
            vc9 vc9Var = uc9Var2.b;
            if (vc9Var != null) {
                Iterator it3 = linkedHashMap.keySet().iterator();
                while (it3.hasNext()) {
                    List list4 = (List) linkedHashMap.get((Rational) it3.next());
                    if (!list4.isEmpty()) {
                        int i3 = vc9Var.b;
                        if (vc9Var != vc9.c) {
                            Size size5 = vc9Var.a;
                            if (i3 == 0) {
                                boolean zContains = list4.contains(size5);
                                list4.clear();
                                if (zContains) {
                                    list4.add(size5);
                                }
                            } else if (i3 == 1) {
                                L(list4, size5, true);
                            } else if (i3 == 2) {
                                L(list4, size5, false);
                            } else if (i3 == 3) {
                                M(list4, size5, true);
                            } else if (i3 == 4) {
                                M(list4, size5, false);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = linkedHashMap.values().iterator();
            while (it4.hasNext()) {
                for (Size size6 : (List) it4.next()) {
                    if (!arrayList5.contains(size6)) {
                        arrayList5.add(size6);
                    }
                }
            }
            return arrayList5;
        }
        hg5 hg5Var = (hg5) this.d;
        if (arrayList2.isEmpty()) {
            return arrayList2;
        }
        ArrayList arrayList6 = new ArrayList(arrayList2);
        Collections.sort(arrayList6, new hv2(true));
        ArrayList arrayList7 = new ArrayList();
        sp5 sp5Var2 = (sp5) e0cVar;
        Size size7 = (Size) sp5Var2.a(sp5.K, null);
        Size size8 = (Size) arrayList6.get(0);
        if (size7 == null) {
            size7 = size8;
        } else if (hoa.a(size8) < size7.getHeight() * size7.getWidth()) {
            size7 = size8;
        }
        Size sizeA = hg5Var.a(sp5Var2);
        Size size9 = hoa.b;
        int iA = hoa.a(size9);
        if (hoa.a(size7) < iA) {
            size9 = hoa.a;
        } else if (sizeA != null) {
            if (sizeA.getHeight() * sizeA.getWidth() < iA) {
                size9 = sizeA;
            }
        }
        int size10 = arrayList6.size();
        int i4 = 0;
        while (i4 < size10) {
            Object obj2 = arrayList6.get(i4);
            i4++;
            Size size11 = (Size) obj2;
            if (hoa.a(size11) <= size7.getHeight() * size7.getWidth()) {
                if (size11.getHeight() * size11.getWidth() >= hoa.a(size9) && !arrayList7.contains(size11)) {
                    arrayList7.add(size11);
                }
            }
        }
        if (arrayList7.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size9 + "\nmaxSize = " + size7 + "\ninitial size list: " + arrayList6);
        }
        gh0 gh0Var = sp5.E;
        if (sp5Var2.i(gh0Var)) {
            rational = x(((Integer) sp5Var2.e(gh0Var)).intValue(), hg5Var.c);
        } else {
            Size sizeA2 = hg5Var.a(sp5Var2);
            if (sizeA2 != null) {
                ArrayList arrayListV = v(arrayList7);
                int size12 = arrayListV.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size12) {
                        rational = new Rational(sizeA2.getWidth(), sizeA2.getHeight());
                        break;
                    }
                    Object obj3 = arrayListV.get(i5);
                    i5++;
                    Rational rational4 = (Rational) obj3;
                    if (t40.a(rational4, sizeA2)) {
                        rational = rational4;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeA == null) {
            sizeA = (Size) sp5Var2.a(sp5.J, null);
        }
        ArrayList arrayList8 = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList8.addAll(arrayList7);
            if (sizeA != null) {
                L(arrayList8, sizeA, true);
                return arrayList8;
            }
        } else {
            HashMap mapZ2 = z(arrayList7);
            if (sizeA != null) {
                Iterator it5 = mapZ2.keySet().iterator();
                while (it5.hasNext()) {
                    L((List) mapZ2.get((Rational) it5.next()), sizeA, true);
                }
            }
            ArrayList arrayList9 = new ArrayList(mapZ2.keySet());
            Collections.sort(arrayList9, new s40(rational, (Rational) hg5Var.d));
            int size13 = arrayList9.size();
            while (i < size13) {
                Object obj4 = arrayList9.get(i);
                i++;
                for (Size size14 : (List) mapZ2.get((Rational) obj4)) {
                    if (!arrayList8.contains(size14)) {
                        arrayList8.add(size14);
                    }
                }
            }
        }
        return arrayList8;
    }

    public String y() {
        String str = (String) this.d;
        if (str != null) {
            return str;
        }
        PackageInfo packageInfo = (PackageInfo) this.b;
        String str2 = packageInfo == null ? "UNK" : packageInfo.packageName;
        String str3 = packageInfo != null ? packageInfo.versionName : "UNK";
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("/");
        sb.append(str3);
        sb.append(" ChannelSDK/");
        sb.append((String) this.c);
        sb.append(" (Linux; U; Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append("; ");
        sb.append(locale.getLanguage());
        sb.append("-");
        sb.append(locale.getCountry());
        sb.append("; ");
        sb.append(Build.MODEL);
        sb.append(" Build/");
        String strL = ig0.l(sb, Build.ID, ")");
        this.d = strL;
        return strL;
    }

    public /* synthetic */ tz9(Context context, Object obj, int i) {
        this.a = i;
        this.b = context;
        this.c = obj;
    }

    public tz9(kgd kgdVar, okd okdVar, String str) {
        this.a = 26;
        this.c = kgdVar;
        this.b = okdVar;
        this.d = str;
    }

    public tz9(va7 va7Var, aqe aqeVar) {
        this.a = 25;
        this.c = aqeVar;
        p4f.h(va7Var);
        this.b = va7Var;
    }

    public tz9(String str, int i) {
        this.a = i;
        switch (i) {
            case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                tz9 tz9Var = new tz9(27);
                this.c = tz9Var;
                this.d = tz9Var;
                this.b = str;
                break;
            default:
                dxb dxbVar = new dxb(17, false);
                this.c = dxbVar;
                this.d = dxbVar;
                this.b = str;
                break;
        }
    }

    public tz9(Context context, int i) {
        this.a = i;
        switch (i) {
            case 21:
                try {
                    this.b = context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
                    this.c = "5.13.0";
                    return;
                } catch (PackageManager.NameNotFoundException unused) {
                    throw null;
                }
            default:
                this.b = context;
                this.c = (NotificationManager) context.getSystemService(NotificationManager.class);
                SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("task_progress_notifications", 0);
                sharedPreferences.getClass();
                this.d = sharedPreferences;
                return;
        }
    }

    public tz9(e6 e6Var, m80 m80Var) {
        this.a = 23;
        m80Var.getClass();
        this.b = e6Var;
        this.c = m80Var;
        this.d = new AtomicInteger(0);
    }

    public tz9(int i) {
        this.a = i;
        switch (i) {
            case 12:
                this.b = new jpa(8);
                break;
            case 19:
                this.b = new WeakHashMap();
                this.c = new WeakHashMap();
                this.d = new WeakHashMap();
                break;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                break;
            default:
                this.b = new AtomicReference(e1f.a);
                this.c = new Object();
                break;
        }
    }

    public tz9(r88 r88Var) {
        this.a = 6;
        this.b = r88Var;
        this.c = w5d.g(1);
        this.d = w5d.h(or2.a);
    }

    public tz9(URI uri, i00 i00Var, kotlinx.coroutines.CoroutineScope ec3Var) {
        this.a = 20;
        ec3Var.getClass();
        this.b = uri;
        this.c = i00Var;
        this.d = ec3Var;
    }

    public tz9(ArrayList arrayList) {
        this.a = 22;
        this.b = Collections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() * 2];
        for (int i = 0; i < arrayList.size(); i++) {
            wbc wbcVar = (wbc) arrayList.get(i);
            int i2 = i * 2;
            long[] jArr = (long[]) this.c;
            jArr[i2] = wbcVar.b;
            jArr[i2 + 1] = wbcVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    public tz9(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = 5;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public tz9(Context context, LocationManager locationManager) {
        this.a = 17;
        this.d = new e7b();
        this.b = context;
        this.c = locationManager;
    }

    public tz9(cx4 cx4Var, FirebaseMessaging firebaseMessaging, gx4 gx4Var) {
        this.a = 14;
        this.b = gx4Var;
        this.c = cx4Var;
        this.d = firebaseMessaging;
    }

    public /* synthetic */ tz9(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public tz9(fe1 fe1Var, ss3 ss3Var) {
        this.a = 10;
        this.c = fe1Var;
        this.b = ss3Var;
    }

    public tz9(vub vubVar, tz9 tz9Var) {
        this.a = 18;
        this.b = vubVar;
        this.c = tz9Var;
        this.d = vubVar.getValue();
    }

    public tz9(r87 r87Var) {
        this.a = 7;
        this.b = r87Var;
        this.c = new ReentrantLock();
        this.d = new WeakHashMap();
    }

    public tz9(yz yzVar) {
        this.a = 2;
        this.b = yzVar;
        this.c = new Object();
    }

    public tz9(bd9 bd9Var, bd9 bd9Var2, kotlin.jvm.functions.Function0<Object> b75Var) {
        this.a = 15;
        bd9Var.getClass();
        this.b = bd9Var;
        this.c = bd9Var2;
        this.d = b75Var;
    }

    public tz9(yw2 yw2Var) {
        this.a = 3;
        LinkedHashMap linkedHashMap = yw2Var.b;
        hy2 hy2Var = (hy2) bb7.h("segments", linkedHashMap);
        hy2Var.getClass();
        dy2 dy2Var = hy2Var instanceof dy2 ? (dy2) hy2Var : null;
        qy2 qy2Var = dy2Var != null ? dy2Var.a : null;
        qy2Var.getClass();
        this.b = qy2Var;
        sy2 sy2VarJ = ((hy2) bb7.h("value", linkedHashMap)).j();
        sy2VarJ.getClass();
        this.c = sy2VarJ;
        String strI = ((hy2) bb7.h("value_local", linkedHashMap)).i();
        strI.getClass();
        this.d = strI;
    }
}
