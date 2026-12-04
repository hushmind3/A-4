package defpackage;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.drawable.AnimatedImageDrawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.pickle.client.interpreter.bundle.DefinitionDeliveryError;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import livekit.org.webrtc.RtpTransceiver;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class i90 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i90(Object obj, Object obj2, Object obj3, Object obj4, kotlin.coroutines.Continuation<?> continuationVar, int i) {
        super(2, continuationVar);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> continuationVar) {
        int i = this.a;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (i) {
            case 0:
                return new i90((k90) this.b, (byte[]) obj3, (String) obj4, (String) obj2, continuationVar, 0);
            case 1:
                return new i90((Map) this.b, (androidx.compose.runtime.MutableState<Object>) obj3, (androidx.compose.runtime.MutableState<Object>) obj4, (androidx.compose.runtime.MutableState<Object>) obj2, continuationVar, 1);
            case 2:
                i90 i90Var = new i90((c62) obj3, (u79) obj4, (t10) obj2, continuationVar, 2);
                i90Var.b = obj;
                return i90Var;
            case 3:
                i90 i90Var2 = new i90((Context) obj3, (String) obj4, (File) obj2, continuationVar, 3);
                i90Var2.b = obj;
                return i90Var2;
            case 4:
                return new i90((ti2) this.b, (dy5) obj3, (zl3) obj4, (zl3) obj2, continuationVar, 4);
            case 5:
                return new i90((Application) this.b, (cy3) obj3, (ywb) obj4, (mda) obj2, continuationVar, 5);
            case 6:
                i90 i90Var3 = new i90((androidx.compose.runtime.MutableState<Object>) obj3, (i87) obj4, (x80) obj2, continuationVar, 6);
                i90Var3.b = obj;
                return i90Var3;
            case 7:
                i90 i90Var4 = new i90((ip8) obj3, (phb) obj4, (rib) obj2, continuationVar, 7);
                i90Var4.b = obj;
                return i90Var4;
            case 8:
                return new i90((pv3) this.b, (iw3) obj3, (String) obj4, (String) obj2, continuationVar, 8);
            case 9:
                return new i90((h1f) this.b, (iw3) obj3, (String) obj4, (List) obj2, continuationVar, 9);
            case 10:
                return new i90((n03) this.b, (kz6) obj3, (jz6) obj4, (AnimatedImageDrawable) obj2, continuationVar, 10);
            case 11:
                return new i90((n03) this.b, (kz6) obj4, (byte[]) obj3, (byte[]) obj2, continuationVar, 11, false);
            case 12:
                return new i90((RtpTransceiver) this.b, (s6c) obj3, (r07) obj4, (oma) obj2, continuationVar, 12);
            case 13:
                return new i90((File) this.b, (String) obj4, (byte[]) obj3, (pwb) obj2, continuationVar, 13, false);
            default:
                return new i90((xwb) this.b, (String) obj4, (px3) obj3, (File) obj2, continuationVar, 14, false);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 1:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 2:
                ((i90) create((k1a) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 3:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 4:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 5:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 6:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 7:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 8:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 9:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            case 10:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 11:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 12:
                ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
                return kxbVar;
            case 13:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
            default:
                return ((i90) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0368  */
    /* JADX WARN: Code duplicated, block: B:23:0x009b  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [tx3] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation<?>] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v26 */
    @Override // defpackage.xo0
    public final Object invokeSuspend(Object obj) throws Throwable {
        v96 v96Var;
        String strE;
        Object ce9Var;
        Long l;
        byte[] bArrF;
        c cVarF;
        b bVar;
        a aVarC;
        Application application;
        zu3 zu3Var;
        Object ce9Var2;
        vb8 vb8Var;
        String strP;
        byte[] bArrF2;
        int i = this.a;
        int i2 = 13;
        kxb kxbVar = kxb.a;
        boolean z = false;
        boolean z2 = false;
        int r8 = 0;
        strH = null;
        String strH = null;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (i) {
            case 0:
                ac5.d(obj);
                File fileG = ((k90) this.b).g((String) obj4, (String) obj2);
                File file = new File(fileG.getParentFile(), x7b.p(fileG.getName(), ".tmp"));
                hw4.n(file, (byte[]) obj3);
                fileG.delete();
                if (!file.renameTo(fileG)) {
                    hw4.g(file, fileG);
                    file.delete();
                }
                return fileG;
            case 1:
                androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) obj4;
                ac5.d(obj);
                Map map = (Map) this.b;
                if (map != null && (v96Var = (v96) map.get("current_bio")) != null && (strE = v96Var.e()) != null) {
                    hc4 hc4Var = js1.a;
                    if (((Boolean) ((androidx.compose.runtime.MutableState<Object>) obj3).getValue()).booleanValue() && !strE.equals((String) lr7Var.getValue())) {
                        lr7Var.setValue(strE);
                        ((androidx.compose.runtime.MutableState<Object>) obj2).setValue(Boolean.FALSE);
                    }
                }
                return kxbVar;
            case 2:
                t10 t10Var = (t10) obj2;
                k1a k1aVar = (k1a) this.b;
                ac5.d(obj);
                c62 c62Var = (c62) obj3;
                el6 el6Var = c62Var.a;
                c62Var.z = true;
                for (int i3 = 0; i3 < 4; i3++) {
                    try {
                        Float fK = c62Var.k(el6Var.g(), (String) t10Var.a, a72.a);
                        if (fK != null) {
                            float fFloatValue = fK.floatValue();
                            if (Math.abs(fFloatValue) > 0.5f) {
                                k1aVar.a(fFloatValue);
                            }
                        }
                    } catch (Throwable th) {
                        c62Var.z = false;
                        throw th;
                    }
                }
                ((u79) obj4).a = c62Var.l(el6Var.g(), (String) t10Var.a);
                c62Var.z = false;
                return kxbVar;
            case 3:
                ac5.d(obj);
                ContentResolver contentResolver = ((Context) obj3).getContentResolver();
                ContentValues contentValues = new ContentValues();
                String str = (String) obj4;
                contentValues.put("_display_name", str.length() == 0 ? xf6.g(System.currentTimeMillis(), "pickle-", ".mp4") : str);
                Set set = pa2.j;
                contentValues.put("mime_type", ome.e(str).equals("mov") ? "video/quicktime" : "video/mp4");
                contentValues.put("relative_path", "Movies/Pickle");
                contentValues.put("is_pending", new Integer(1));
                Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                lb2 lb2Var = lb2.b;
                if (uriInsert != null) {
                    File file2 = (File) obj2;
                    try {
                        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(file2);
                                try {
                                    long jB = sde.b(fileInputStream, outputStreamOpenOutputStream);
                                    fileInputStream.close();
                                    l = new Long(jB);
                                    outputStreamOpenOutputStream.close();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        tpe.e(fileInputStream, th2);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } catch (Throwable th5) {
                                    tpe.e(outputStreamOpenOutputStream, th4);
                                    throw th5;
                                }
                            }
                        } else {
                            l = null;
                        }
                        ce9Var = Boolean.valueOf(l != null);
                    } catch (Throwable th6) {
                        ce9Var = new ce9(th6);
                    }
                    Boolean bool = Boolean.FALSE;
                    boolean z3 = ce9Var instanceof ce9;
                    Object obj5 = ce9Var;
                    if (z3) {
                        obj5 = bool;
                    }
                    if (((Boolean) obj5).booleanValue()) {
                        contentValues.clear();
                        contentValues.put("is_pending", new Integer(0));
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return null;
                    }
                    contentResolver.delete(uriInsert, null, null);
                }
                return lb2Var;
            case 4:
                ac5.d(obj);
                l12 l12VarF = ((ti2) this.b).f();
                if (l12VarF != null) {
                    zl3 zl3Var = (zl3) obj4;
                    zl3 zl3Var2 = (zl3) obj2;
                    bl2 bl2VarI = ((dy5) obj3).c.I();
                    if (((bl2VarI == null || !((Boolean) ((jra) bl2VarI.r).getValue()).booleanValue()) ? null : bl2VarI) != null) {
                        zl3Var = zl3Var2;
                    }
                    zl3Var.I(l12VarF.a, a72.b, true);
                }
                return kxbVar;
            case 5:
                ac5.d(obj);
                Application application2 = (Application) this.b;
                cy3 cy3Var = (cy3) obj3;
                ywb ywbVar = (ywb) obj4;
                mda mdaVar = (mda) obj2;
                iv3 iv3Var = cy3Var.c;
                String str2 = cy3Var.b;
                byte[] bArrF3 = iv3Var.f(str2.concat("/public.ndjson"));
                if (bArrF3 != null) {
                    uk7 uk7Var = new uk7(22, z ? 1 : 0);
                    String absolutePath = new File(application2.getFilesDir(), "ui-definitions").getAbsolutePath();
                    absolutePath.getClass();
                    try {
                        jw3 jw3VarG = a1f.g(bArrF3);
                        HashMap map2 = jw3VarG.b;
                        tx3 tx3Var = jw3VarG.a;
                        if (tx3Var.b == ey3.Public) {
                            ArrayList arrayList = tx3Var.d;
                            if (!arrayList.isEmpty()) {
                                int size = arrayList.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    Object obj6 = arrayList.get(i4);
                                    i4++;
                                    if (map2.containsKey(((rx3) obj6).b)) {
                                    }
                                }
                            }
                            qp2 qp2Var = new qp2(13, uk7Var, absolutePath, new jw3(tx3Var, map2));
                            qw3 qw3Var = new qw3(ywbVar.a, "462543");
                            byte[] bArr = zu3.e;
                            String strConcat = str2.concat("/account.seed");
                            iv3 iv3Var2 = cy3Var.c;
                            if (iv3Var2.g(strConcat) && (bArrF = iv3Var2.f(str2.concat("/account.seed.json"))) != null) {
                                try {
                                    cVarF = r5f.f(k76.d.e(new String(bArrF, rp1.a)));
                                } catch (SerializationException unused) {
                                    cVarF = null;
                                }
                                if (cVarF != null) {
                                    b bVar2 = (b) cVarF.get("version");
                                    if (!x16.b(1.0d, bVar2 != null ? r5f.e(bVar2) : null) || (bVar = (b) cVarF.get("recipients")) == null || (aVarC = r5f.c(bVar)) == null) {
                                        application = application2;
                                        zu3Var = null;
                                    } else {
                                        List list = aVarC.a;
                                        if (!list.isEmpty()) {
                                            Iterator it = list.iterator();
                                            while (it.hasNext()) {
                                                if (!(((b) it.next()) instanceof c)) {
                                                    aVarC = null;
                                                }
                                            }
                                        }
                                        if (aVarC == null) {
                                            application = application2;
                                            zu3Var = null;
                                        } else {
                                            Map mapSingletonMap = Collections.singletonMap("recipients", new a(aVarC));
                                            mapSingletonMap.getClass();
                                            byte[] bytes = new c(mapSingletonMap).toString().getBytes(rp1.a);
                                            bytes.getClass();
                                            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrF);
                                            char[] cArr = new char[bArrDigest.length * 2];
                                            int length = bArrDigest.length;
                                            int i5 = 0;
                                            while (i5 < length) {
                                                byte b = bArrDigest[i5];
                                                int i6 = i5 * 2;
                                                cArr[i6] = "0123456789abcdef".charAt((b & 255) >>> 4);
                                                cArr[i6 + 1] = "0123456789abcdef".charAt(b & 15);
                                                i5++;
                                                application2 = application2;
                                            }
                                            application = application2;
                                            zu3Var = new zu3(new String(cArr), bytes, iv3Var2, strConcat);
                                        }
                                    }
                                } else {
                                    application = application2;
                                    zu3Var = null;
                                }
                                break;
                            } else {
                                application = application2;
                                zu3Var = null;
                            }
                            return new pv3(qp2Var, qw3Var, zu3Var, new wnc(new File(application.getFilesDir(), "ui_seed_key.bin"), 18), cy3Var, new xb2(mdaVar, 13), new q1(1, xr2.l, wr2.class, "firstScreenEntries", "firstScreenEntries(Lcom/pickle/client/interpreter/vocabulary/CompiledBundle;)Ljava/util/List;", 0, 10));
                        }
                        in3.j("UI 정의 동봉 seed 형식 위반: 공개 매니페스트의 조각이 다 있지 않다");
                    } catch (DefinitionDeliveryError e) {
                        cp4.k(ig0.i("UI 정의 동봉 seed 해석 실패: ", e.getMessage()), e);
                    }
                } else {
                    in3.j(by8.m("UI 정의 동봉 스냅샷에 공개 seed가 없다: ", str2, "/public.ndjson"));
                }
                return null;
            case 6:
                ac5.d(obj);
                if (((u80) ((androidx.compose.runtime.MutableState<Object>) obj3).getValue()).b) {
                    try {
                        ((i87) obj4).a(new String[]{"*/*"}, null);
                        ce9Var2 = kxbVar;
                    } catch (Throwable th7) {
                        ce9Var2 = new ce9(th7);
                    }
                    x80 x80Var = (x80) obj2;
                    if (ee9.a(ce9Var2) != null) {
                        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = x80Var.h;
                        v0bVar.k(null, u80.a((u80) v0bVar.getValue(), false, false, 1));
                        x80Var.l();
                    }
                }
                return kxbVar;
            case 7:
                ac5.d(obj);
                kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) this.b;
                ip8 ip8Var = (ip8) obj3;
                be3 be3Var = new be3(ip8Var, (phb) obj4, r8, z2 ? 1 : 0);
                cf3 cf3Var = cf3.d;
                qce.f(ye3Var, null, cf3Var, be3Var, 1);
                qce.f(ye3Var, null, cf3Var, new e63(ip8Var, (rib) obj2, (kotlin.coroutines.Continuation<?>) r8, 6), 1);
                return kxbVar;
            case 8:
                ac5.d(obj);
                pv3 pv3Var = (pv3) this.b;
                ywb ywbVar2 = ((iw3) obj3).a;
                String str3 = (String) obj2;
                gv3 gv3VarF = u0f.f(pv3Var, str3, (String) obj4);
                zu3 zu3Var2 = pv3Var.c;
                pda pdaVarA = u0f.a(gv3VarF, pv3Var, ywbVar2, zu3Var2 != null ? new qp2(zu3Var2, pv3Var.d, str3) : null, null);
                u0f.b(gv3VarF, pv3Var, ywbVar2, str3, true);
                jw3 jw3Var = (jw3) gv3VarF.g;
                tx3 tx3Var2 = jw3Var != null ? jw3Var.a : null;
                jw3 jw3Var2 = (jw3) gv3VarF.h;
                return new bv3(pdaVarA, tx3Var2, jw3Var2 != null ? jw3Var2.a : 0, (ArrayList) gv3VarF.d, (String) gv3VarF.f);
            case 9:
                ac5.d(obj);
                String str4 = (String) obj4;
                sv2 sv2VarE = z0f.e(((h1f) this.b).e(str4), ((iw3) obj3).a, str4);
                for (Object obj7 : (List) obj2) {
                    obj7.getClass();
                    sv2VarE.f.a((en4) obj7);
                }
                return sv2VarE;
            case 10:
                ac5.d(obj);
                n03 n03Var = (n03) this.b;
                kz6 kz6Var = (kz6) obj3;
                ((ft7) n03Var.d).u(kz6Var, (jz6) obj4);
                if (kz6Var == null) {
                    b20 b20Var = (b20) n03Var.c;
                    ((jra) b20Var.d).setValue(gz6.b);
                    ((jra) b20Var.e).setValue((AnimatedImageDrawable) obj2);
                }
                return kxbVar;
            case 11:
                kz6 kz6Var2 = (kz6) obj4;
                n03 n03Var2 = (n03) this.b;
                Application application3 = (Application) n03Var2.a;
                ac5.d(obj);
                try {
                    fme.o(application3, kz6Var2, (byte[]) obj3, (byte[]) obj2);
                    jz6 jz6VarJ = fme.j(application3, kz6Var2);
                    qce.f((kotlinx.coroutines.CoroutineScope) n03Var2.b, null, null, new i90(n03Var2, (kz6) obj4, jz6VarJ, kz6Var2 == null ? qee.e(application3, jz6VarJ) : null, null, 10), 3);
                    break;
                } catch (Exception e2) {
                    Log.e("LoadingSplashSnapshotController", "loading splash snapshot write failed", e2);
                    qce.f((kotlinx.coroutines.CoroutineScope) n03Var2.b, null, null, new aw3(n03Var2, kz6Var2, r8, 11), 3);
                }
                return kxbVar;
            case 12:
                ac5.d(obj);
                RtpTransceiver rtpTransceiver = (RtpTransceiver) this.b;
                r07 r07Var = (r07) obj4;
                dm9.a(rtpTransceiver, ((s6c) obj3).d, r07Var.G);
                ((oma) obj2).c = rtpTransceiver.b;
                r07Var.z.k();
                return kxbVar;
            case 13:
                ac5.d(obj);
                File file3 = (File) this.b;
                File fileG2 = vqe.g(file3, (String) obj4, (byte[]) obj3);
                if (fileG2 == null) {
                    return null;
                }
                List list2 = pwb.l;
                File[] fileArrListFiles = file3.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file4 : fileArrListFiles) {
                        if (file4.isFile()) {
                            arrayList2.add(file4);
                        }
                    }
                    List<File> listF0 = zs2.f0(arrayList2, new wt8(i2));
                    Iterator it2 = listF0.iterator();
                    long length2 = 0;
                    while (it2.hasNext()) {
                        length2 += ((File) it2.next()).length();
                    }
                    for (File file5 : listF0) {
                        if (length2 > 33554432) {
                            length2 -= file5.length();
                            file5.delete();
                        }
                    }
                }
                return fileG2;
            default:
                ac5.d(obj);
                xwb xwbVar = (xwb) this.b;
                String str5 = (String) obj4;
                px3 px3Var = (px3) obj3;
                File file6 = (File) obj2;
                l50 l50Var = xwbVar.a;
                if (px3Var != null) {
                    File file7 = new File(file6, by8.m(px3Var.a, ".", px3Var.b));
                    if (file7.isFile()) {
                        return new vwb(ig0.i("file://", file7.getAbsolutePath()), false);
                    }
                }
                String str6 = px3Var != null ? px3Var.b : "mp4";
                Iterator it3 = xwbVar.b.iterator();
                do {
                    if (it3.hasNext()) {
                        vb8 vb8Var2 = (vb8) it3.next();
                        String str7 = ((String) vb8Var2.a) + "/videos/" + str5 + "." + str6;
                        vb8Var = l50Var.g(str7) ? new vb8(str7, (String) vb8Var2.b) : null;
                    } else {
                        vb8Var = null;
                    }
                    if (vb8Var != null) {
                        strP = x7b.p((String) vb8Var.b, (String) vb8Var.a);
                    } else {
                        strP = null;
                    }
                    if (px3Var == null) {
                        return new vwb(strP, false);
                    }
                    if (vb8Var != null && (bArrF2 = l50Var.f((String) vb8Var.a)) != null) {
                        byte[] bArrDigest2 = MessageDigest.getInstance("SHA-256").digest(bArrF2);
                        bArrDigest2.getClass();
                        strH = g40.H(bArrDigest2, "", new cib(20), 30);
                    }
                    return new vwb(strP, !x16.d(strH, px3Var.a));
                } while (vb8Var == null);
                if (vb8Var != null) {
                    strP = x7b.p((String) vb8Var.b, (String) vb8Var.a);
                } else {
                    strP = null;
                }
                if (px3Var == null) {
                    return new vwb(strP, false);
                }
                if (vb8Var != null) {
                    byte[] bArrDigest3 = MessageDigest.getInstance("SHA-256").digest(bArrF2);
                    bArrDigest3.getClass();
                    strH = g40.H(bArrDigest3, "", new cib(20), 30);
                }
                return new vwb(strP, !x16.d(strH, px3Var.a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i90(Object obj, Object obj2, Object obj3, kotlin.coroutines.Continuation<?> continuationVar, int i) {
        super(2, continuationVar);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i90(Object obj, Object obj2, Object obj3, Object obj4, kotlin.coroutines.Continuation<?> continuationVar, int i, boolean z) {
        super(2, continuationVar);
        this.a = i;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
