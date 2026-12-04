package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Surface;
import android.view.View;
import androidx.concurrent.futures.b;
import androidx.media3.transformer.ExportException;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.mlkit.common.MlKitException;
import com.linecorp.linesdk.LineApiError;
import com.pickle.client.platform.media.VideoTranscodeException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l00 implements v28, g03, lr6, kr6, tp3, w8b, OnCompleteListener, yn5, lo6, nmb, na3, dq5, ela, Continuation, t81, jab, y60 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l00(cv5 cv5Var, jr4 jr4Var, ExportException exportException) {
        this.a = 21;
        this.b = cv5Var;
        this.c = exportException;
    }

    @Override // defpackage.tp3
    public int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.b;
        jt2 jt2Var = (jt2) this.c;
        jt2Var.getClass();
        return nk4.h(mediaCodecInfo, str, jt2Var) ? 0 : Integer.MAX_VALUE;
    }

    @Override // defpackage.na3
    public void accept(Object obj) {
        xa4 xa4Var = (xa4) this.b;
        ((kf7) obj).d(xa4Var.a, xa4Var.b, (re7) this.c);
    }

    @Override // defpackage.y60
    public gr6 apply(Object obj) {
        mc mcVar = (mc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        m65 m65Var = (m65) mcVar.d;
        int i = 0;
        Integer num = (Integer) ((ci1) arrayList.get(0)).b.a(ci1.g, 100);
        Objects.requireNonNull(num);
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ((ci1) arrayList.get(0)).b.a(ci1.f, 0);
        Objects.requireNonNull(num2);
        int iIntValue2 = num2.intValue();
        tz9 tz9Var = ((f3b) m65Var.b).v;
        if (tz9Var == null) {
            return new gr5(new Exception("Failed to take picture: pipeline is not ready."), 1);
        }
        ss3 ss3Var = (ss3) tz9Var.b;
        b bVar = new b();
        bVar.c = new xc9();
        v81 v81Var = new v81(bVar);
        bVar.b = v81Var;
        bVar.a = je3.class;
        try {
            ss3Var.d(new ps3(i, ss3Var, new ih0(iIntValue, iIntValue2, bVar)), new b2(bVar, 26));
            bVar.a = "DefaultSurfaceProcessor#snapshot";
        } catch (Exception e) {
            v81Var.c(e);
        }
        return bhe.g(v81Var);
    }

    @Override // defpackage.ela
    public boolean b() {
        jr8 jr8Var = (jr8) this.b;
        gk0 gk0Var = (gk0) this.c;
        boolean z = jr8Var.q;
        if (z) {
            return z;
        }
        jr8Var.h();
        long jA = gk0.a(jr8Var.o, gk0Var.a);
        gk0Var.a = jA;
        boolean z2 = !jr8Var.g(jr8Var.n, jA + gk0Var.b);
        jr8Var.q = z2;
        return z2;
    }

    @Override // defpackage.jab
    public Object c() {
        int i = this.a;
        Object obj = this.c;
        gi0 gi0Var = (gi0) this.b;
        switch (i) {
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ArrayList arrayList = (ArrayList) obj;
                go9 go9Var = (go9) gi0Var.c;
                go9Var.getClass();
                if (arrayList.iterator().hasNext()) {
                    go9Var.a().compileStatement("DELETE FROM events WHERE _id in ".concat(go9.p(arrayList))).execute();
                }
                break;
            default:
                for (Map.Entry entry : ((HashMap) obj).entrySet()) {
                    ((go9) gi0Var.i).i(((Integer) entry.getValue()).intValue(), v27.INVALID_PAYLOD, (String) entry.getKey());
                }
                break;
        }
        return null;
    }

    @Override // defpackage.w8b
    public void d(gj0 gj0Var) {
        ss3 ss3Var = (ss3) this.b;
        q85 q85Var = (((x8b) this.c).c.a() && gj0Var.d) ? q85.c : q85.b;
        r58 r58Var = ss3Var.a;
        t85.d((AtomicBoolean) r58Var.c, true);
        t85.c((Thread) r58Var.e);
        if (((q85) r58Var.A1) != q85Var) {
            r58Var.A1 = q85Var;
            r58Var.u(r58Var.a);
        }
    }

    @Override // defpackage.t81
    public Object e(b bVar) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 18:
                ((AtomicReference) obj).set(bVar);
                return "SurfaceRequest-surface-recreation(" + ((x8b) obj2).hashCode() + ")";
            default:
                vlb vlbVar = (vlb) obj2;
                Surface surface = (Surface) obj;
                sme.d("TextureViewImpl", "Surface set on Preview.");
                vlbVar.h.a(surface, h44.a(), new qy1(bVar, 3));
                return "provideSurface[request=" + vlbVar.h + " surface=" + surface + "]";
        }
    }

    @Override // defpackage.lr6
    public void f(Object obj, iy4 iy4Var) {
        ue7 ue7Var = (ue7) ((ni) obj);
        ue7Var.d((un8) this.c, new tu5(iy4Var, ((oo3) this.b).e));
    }

    @Override // defpackage.lo6
    public no6 g(nx5 nx5Var) {
        String string;
        no6 no6VarA;
        mo6 mo6Var = (mo6) this.b;
        vp vpVar = (vp) this.c;
        aeb aebVar = mo6Var.c;
        Uri uriD = mre.d(aebVar.a, "openchat/v1", "openchats");
        tu5 tu5Var = aebVar.b;
        LinkedHashMap linkedHashMapA = aeb.a(nx5Var);
        vpVar.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", (String) vpVar.b);
            jSONObject.put("description", (String) vpVar.c);
            jSONObject.put("creatorDisplayName", (String) vpVar.d);
            jSONObject.put("category", ((f58) vpVar.e).a);
            jSONObject.put("allowSearch", vpVar.a);
            string = jSONObject.toString();
            string.getClass();
        } catch (JSONException unused) {
            string = "{}";
        }
        k36 k36Var = aeb.e;
        byte[] bytes = string.getBytes();
        HttpURLConnection httpURLConnectionZ = null;
        try {
            try {
                httpURLConnectionZ = tu5Var.z(uriD, bytes.length);
                tu5.G(httpURLConnectionZ, linkedHashMapA);
                httpURLConnectionZ.connect();
                OutputStream outputStream = httpURLConnectionZ.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                no6VarA = tu5.q(httpURLConnectionZ, k36Var, (h76) tu5Var.c);
            } catch (IOException e) {
                no6VarA = no6.a(oo6.c, new LineApiError(e));
                if (httpURLConnectionZ != null) {
                }
                return no6VarA;
            }
            httpURLConnectionZ.disconnect();
            return no6VarA;
        } catch (Throwable th) {
            if (httpURLConnectionZ != null) {
                httpURLConnectionZ.disconnect();
            }
            throw th;
        }
    }

    @Override // defpackage.dq5
    public void h(eq5 eq5Var) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 13:
                ((dq5) obj).h((zk7) obj2);
                break;
            default:
                ((dq5) obj).h((fz5) obj2);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0151  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0162  */
    /* JADX WARN: Code duplicated, block: B:60:0x0167  */
    /* JADX WARN: Code duplicated, block: B:62:0x016b  */
    /* JADX WARN: Code duplicated, block: B:64:0x016f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0172  */
    /* JADX WARN: Code duplicated, block: B:66:0x0175  */
    /* JADX WARN: Code duplicated, block: B:67:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ee A[Catch: all -> 0x01fd, TRY_LEAVE, TryCatch #2 {, blocks: (B:77:0x01e6, B:79:0x01ee, B:84:0x01ff, B:86:0x0205, B:88:0x0209, B:91:0x0220), top: B:108:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ff A[Catch: all -> 0x01fd, TRY_ENTER, TryCatch #2 {, blocks: (B:77:0x01e6, B:79:0x01ee, B:84:0x01ff, B:86:0x0205, B:88:0x0209, B:91:0x0220), top: B:108:0x01e6 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220 A[Catch: all -> 0x01fd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {, blocks: (B:77:0x01e6, B:79:0x01ee, B:84:0x01ff, B:86:0x0205, B:88:0x0209, B:91:0x0220), top: B:108:0x01e6 }] */
    @Override // defpackage.yn5
    public void i(qia qiaVar) {
        int i;
        su5 su5Var;
        int iLimit;
        lte lteVar;
        long jElapsedRealtime;
        zie zieVar;
        Task task;
        long jElapsedRealtime2;
        HashMap map;
        rhe rheVar;
        String strA;
        ede edeVar;
        Task taskForException;
        Bitmap bitmapCreateBitmap;
        o65 o65Var = (o65) this.b;
        Function1 function1 = (Function1) this.c;
        Image imageB0 = qiaVar.b.b0();
        if (imageB0 == null || o65Var.c.get()) {
            qiaVar.close();
            return;
        }
        int iA = qiaVar.e.a();
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        su5.b(iA);
        int i2 = 0;
        p4f.a("Only JPEG and YUV_420_888 are supported now", imageB0.getFormat() == 256 || imageB0.getFormat() == 35);
        Image.Plane[] planes = imageB0.getPlanes();
        if (imageB0.getFormat() == 256) {
            iLimit = imageB0.getPlanes()[0].getBuffer().limit();
            p4f.a("Only JPEG is supported now", imageB0.getFormat() == 256);
            Image.Plane[] planes2 = imageB0.getPlanes();
            if (planes2 == null || planes2.length != 1) {
                in3.n("Unexpected image format, JPEG should have exactly 1 image plane");
                return;
            }
            ByteBuffer buffer = planes2[0].getBuffer();
            buffer.rewind();
            int iRemaining = buffer.remaining();
            byte[] bArr = new byte[iRemaining];
            buffer.get(bArr);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            if (iA == 0) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height);
                i = 3;
            } else {
                i = 3;
                Matrix matrix = new Matrix();
                matrix.postRotate(iA);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, true);
            }
            su5Var = new su5(bitmapCreateBitmap);
        } else {
            i = 3;
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            su5Var = new su5(imageB0, imageB0.getWidth(), imageB0.getHeight(), iA);
            iLimit = (imageB0.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int format = imageB0.getFormat();
        int height2 = imageB0.getHeight();
        int width2 = imageB0.getWidth();
        synchronized (aue.class) {
            vse vseVar = new vse();
            synchronized (aue.class) {
                try {
                    yte yteVar = aue.a;
                    if (yteVar == null) {
                        yteVar = new yte(i2);
                        aue.a = yteVar;
                    }
                    lteVar = (lte) yteVar.n(vseVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            zieVar = zie.INPUT_IMAGE_CONSTRUCTION;
            task = lteVar.e;
            jElapsedRealtime2 = SystemClock.elapsedRealtime();
            map = lteVar.i;
            if (map.get(zieVar) != null || jElapsedRealtime2 - ((Long) map.get(zieVar)).longValue() > 30000) {
                map.put(zieVar, Long.valueOf(jElapsedRealtime2));
                n03 n03Var = new n03();
                if (format == -1) {
                    rheVar = rhe.BITMAP;
                } else if (format == 35) {
                    rheVar = rhe.YUV_420_888;
                } else if (format == 842094169) {
                    rheVar = rhe.YV12;
                } else if (format == 16) {
                    rheVar = rhe.NV16;
                } else if (format != 17) {
                    rheVar = rhe.UNKNOWN_FORMAT;
                } else {
                    rheVar = rhe.NV21;
                }
                n03Var.c = rheVar;
                n03Var.b = iie.ANDROID_MEDIA_IMAGE;
                n03Var.d = Integer.valueOf(iLimit & Integer.MAX_VALUE);
                n03Var.f = Integer.valueOf(height2 & Integer.MAX_VALUE);
                n03Var.e = Integer.valueOf(width2 & Integer.MAX_VALUE);
                n03Var.a = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
                n03Var.g = Integer.valueOf(iA & Integer.MAX_VALUE);
                lie lieVar = new lie(n03Var);
                ijd ijdVar = new ijd(7);
                ijdVar.d = lieVar;
                f2e f2eVar = new f2e(ijdVar);
                if (task.isSuccessful()) {
                    strA = (String) task.getResult();
                } else {
                    strA = um6.c.a(lteVar.g);
                }
                tad.a(1, new ti5(lteVar, f2eVar, strA));
            }
            edeVar = o65Var.b;
            synchronized (edeVar) {
                if (edeVar.a.get()) {
                    taskForException = Tasks.forException(new MlKitException("This detector is already closed!", 14));
                } else if (su5Var.c >= 32 || su5Var.d < 32) {
                    taskForException = Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
                } else {
                    taskForException = edeVar.b.a(edeVar.d, new m07(i, edeVar, su5Var), edeVar.c.getToken());
                }
            }
            taskForException.onSuccessTask(new h76(edeVar, su5Var.c, su5Var.d)).addOnSuccessListener(new ie3(new cd3(15, o65Var, function1), 29)).addOnCompleteListener(new m65(qiaVar, 0));
        }
        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
        zieVar = zie.INPUT_IMAGE_CONSTRUCTION;
        task = lteVar.e;
        jElapsedRealtime2 = SystemClock.elapsedRealtime();
        map = lteVar.i;
        if (map.get(zieVar) != null) {
            map.put(zieVar, Long.valueOf(jElapsedRealtime2));
            n03 n03Var2 = new n03();
            if (format == -1) {
                rheVar = rhe.BITMAP;
            } else if (format == 35) {
                rheVar = rhe.YUV_420_888;
            } else if (format == 842094169) {
                rheVar = rhe.YV12;
            } else if (format == 16) {
                rheVar = rhe.NV16;
            } else if (format != 17) {
                rheVar = rhe.UNKNOWN_FORMAT;
            } else {
                rheVar = rhe.NV21;
            }
            n03Var2.c = rheVar;
            n03Var2.b = iie.ANDROID_MEDIA_IMAGE;
            n03Var2.d = Integer.valueOf(iLimit & Integer.MAX_VALUE);
            n03Var2.f = Integer.valueOf(height2 & Integer.MAX_VALUE);
            n03Var2.e = Integer.valueOf(width2 & Integer.MAX_VALUE);
            n03Var2.a = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
            n03Var2.g = Integer.valueOf(iA & Integer.MAX_VALUE);
            lie lieVar2 = new lie(n03Var2);
            ijd ijdVar2 = new ijd(7);
            ijdVar2.d = lieVar2;
            f2e f2eVar2 = new f2e(ijdVar2);
            if (task.isSuccessful()) {
                strA = (String) task.getResult();
            } else {
                strA = um6.c.a(lteVar.g);
            }
            tad.a(1, new ti5(lteVar, f2eVar2, strA));
        } else {
            map.put(zieVar, Long.valueOf(jElapsedRealtime2));
            n03 n03Var3 = new n03();
            if (format == -1) {
                rheVar = rhe.BITMAP;
            } else if (format == 35) {
                rheVar = rhe.YUV_420_888;
            } else if (format == 842094169) {
                rheVar = rhe.YV12;
            } else if (format == 16) {
                rheVar = rhe.NV16;
            } else if (format != 17) {
                rheVar = rhe.UNKNOWN_FORMAT;
            } else {
                rheVar = rhe.NV21;
            }
            n03Var3.c = rheVar;
            n03Var3.b = iie.ANDROID_MEDIA_IMAGE;
            n03Var3.d = Integer.valueOf(iLimit & Integer.MAX_VALUE);
            n03Var3.f = Integer.valueOf(height2 & Integer.MAX_VALUE);
            n03Var3.e = Integer.valueOf(width2 & Integer.MAX_VALUE);
            n03Var3.a = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
            n03Var3.g = Integer.valueOf(iA & Integer.MAX_VALUE);
            lie lieVar3 = new lie(n03Var3);
            ijd ijdVar3 = new ijd(7);
            ijdVar3.d = lieVar3;
            f2e f2eVar3 = new f2e(ijdVar3);
            if (task.isSuccessful()) {
                strA = (String) task.getResult();
            } else {
                strA = um6.c.a(lteVar.g);
            }
            tad.a(1, new ti5(lteVar, f2eVar3, strA));
        }
        edeVar = o65Var.b;
        synchronized (edeVar) {
            if (edeVar.a.get()) {
                taskForException = Tasks.forException(new MlKitException("This detector is already closed!", 14));
            } else if (su5Var.c >= 32) {
                taskForException = Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
            } else {
                taskForException = Tasks.forException(new MlKitException("InputImage width and height should be at least 32!", 3));
            }
            taskForException.onSuccessTask(new h76(edeVar, su5Var.c, su5Var.d)).addOnSuccessListener(new ie3(new cd3(15, o65Var, function1), 29)).addOnCompleteListener(new m65(qiaVar, 0));
        }
    }

    @Override // defpackage.kr6
    public void invoke(Object obj) {
        int i = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 4:
                mi miVar = (mi) obj3;
                re7 re7Var = (re7) obj2;
                ue7 ue7Var = (ue7) ((ni) obj);
                ue7Var.getClass();
                ef7 ef7Var = miVar.d;
                if (ef7Var != null) {
                    androidx.media3.common.b bVar = re7Var.b;
                    bVar.getClass();
                    vr3 vr3Var = ue7Var.c;
                    gnb gnbVar = miVar.b;
                    ef7Var.getClass();
                    q45 q45Var = new q45(24, bVar, vr3Var.c(gnbVar, ef7Var));
                    int i2 = re7Var.a;
                    if (i2 != 0) {
                        if (i2 == 1) {
                            ue7Var.q = q45Var;
                            break;
                        } else if (i2 != 2) {
                            if (i2 == 3) {
                                ue7Var.r = q45Var;
                                break;
                            }
                        }
                    }
                    ue7Var.p = q45Var;
                    break;
                }
                break;
            default:
                ExportException exportException = (ExportException) obj2;
                d7c d7cVar = (d7c) obj;
                ((xrb) ((cv5) obj3).b).p.getClass();
                d7cVar.getClass();
                d7cVar.b.delete();
                oh1 oh1Var = d7cVar.a;
                if (oh1Var.t() instanceof c08) {
                    String message = exportException.getMessage();
                    if (message == null) {
                        message = "export";
                    }
                    oh1Var.resumeWith(new ce9(new VideoTranscodeException(new t6c(message))));
                }
                break;
        }
    }

    @Override // defpackage.v28
    public efc n(View view, efc efcVar) {
        b1 b1Var = (b1) this.b;
        o10 o10Var = (o10) this.c;
        view.getClass();
        double dFloatValue = ((Number) b1Var.invoke()).floatValue();
        bfc bfcVar = efcVar.a;
        jv5 jv5VarI = bfcVar.i(647);
        jv5VarI.getClass();
        double d = ((double) jv5VarI.b) / dFloatValue;
        double d2 = ((double) jv5VarI.d) / dFloatValue;
        double d3 = ((double) jv5VarI.a) / dFloatValue;
        double d4 = ((double) jv5VarI.c) / dFloatValue;
        k00 k00Var = o10Var.u1;
        boolean z = (d == k00Var.a && d2 == k00Var.b && d3 == k00Var.c && d4 == k00Var.d) ? false : true;
        k00Var.a = d;
        k00Var.b = d2;
        k00Var.c = d3;
        k00Var.d = d4;
        k00Var.e = ((double) bfcVar.i(8).d) / dFloatValue;
        hd6 hd6Var = o10Var.T0;
        double d5 = k00Var.e;
        if (!hd6Var.g && !hd6Var.j) {
            hd6Var.l = d5;
            if (hd6Var.k == null) {
                jd6 jd6Var = (jd6) ((jra) hd6Var.c).getValue();
                if (d5 != (jd6Var != null ? jd6Var.b : ((Number) hd6Var.a.getValue()).doubleValue())) {
                    hd6Var.c(d5);
                }
            }
        }
        if (z) {
            o10Var.m();
        }
        return efcVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        int i = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 7:
                ((FirebaseMessagingService) obj2).a((Intent) obj);
                break;
            default:
                v7 v7Var = (v7) obj2;
                task.getClass();
                if (x16.d((String) v7Var.f, (String) obj)) {
                    v7Var.f = null;
                }
                break;
        }
    }

    @Override // defpackage.g03
    public Object r(v7 v7Var) {
        int i = this.a;
        Object obj = this.c;
        String str = (String) this.b;
        switch (i) {
            case 2:
                jz2 jz2Var = (jz2) obj;
                try {
                    Trace.beginSection(str);
                    return jz2Var.f.r(v7Var);
                } finally {
                    Trace.endSection();
                }
            default:
                Context context = (Context) v7Var.a(Context.class);
                int i2 = ((cp4) obj).a;
                String strValueOf = "";
                switch (i2) {
                    case 9:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            strValueOf = String.valueOf(applicationInfo.targetSdkVersion);
                        }
                        break;
                    case 10:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null) {
                            strValueOf = String.valueOf(applicationInfo2.minSdkVersion);
                        }
                        break;
                    case 11:
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            strValueOf = "tv";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            strValueOf = "watch";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            strValueOf = "auto";
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            strValueOf = "embedded";
                        }
                        break;
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            strValueOf = FirebaseCommonRegistrar.a(installerPackageName);
                        }
                        break;
                }
                return new ei0(str, strValueOf);
        }
    }

    @Override // defpackage.nmb
    public void run() {
        ud7 ud7Var = (ud7) this.b;
        ud7Var.Q1.set(ud7Var.y((bp3) this.c, ud7Var.K1, 0));
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        zk7 zk7Var = (zk7) this.b;
        String str = (String) this.c;
        synchronized (zk7Var) {
            ((z30) zk7Var.c).remove(str);
        }
        return task;
    }

    public /* synthetic */ l00(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
