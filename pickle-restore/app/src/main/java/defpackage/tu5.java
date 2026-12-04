package defpackage;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.Range;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.container.ObuParser.NotYetImplementedException;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.zxing.NotFoundException;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.linecorp.linesdk.LineApiError;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.GZIPInputStream;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.functions.Function1;
import livekit.org.webrtc.FrameCryptorFactory;
import livekit.org.webrtc.FrameCryptorKeyProvider;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class tu5 implements pp2, wjc, qeb, jd9 {
    public static qgc X;
    public static final tu5 Y;
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final byte[] e = new byte[0];
    public static final tu5 f;
    public static final Object g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    static {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        f = new tu5(3, new wb8(fValueOf2, fValueOf2), new wb8(fValueOf, fValueOf));
        g = new Object();
        Object obj = null;
        Y = new tu5(5, obj, obj);
    }

    public tu5(int i) {
        this.a = i;
        switch (i) {
            case 16:
                this.b = new Rect();
                this.c = new Rect();
                return;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return;
            default:
                ApplicationContextInfo applicationContextInfoA = za6.a();
                this.c = new SecureRandom();
                char[] charArray = applicationContextInfoA.d().substring(0, Math.min(applicationContextInfoA.d().length(), 16)).toCharArray();
                charArray.getClass();
                PBEKeySpec pBEKeySpec = new PBEKeySpec(charArray, applicationContextInfoA.f(), ModuleDescriptor.MODULE_VERSION, 256);
                try {
                    this.b = new SecretKeySpec(SecretKeyFactory.getInstance("PBKDF2withHmacSHA1").generateSecret(pBEKeySpec).getEncoded(), "AES");
                    return;
                } finally {
                    pBEKeySpec.clearPassword();
                }
        }
    }

    public static HttpURLConnection B(Uri uri) throws IOException {
        URLConnection uRLConnectionOpenConnection = new URL(uri.toString()).openConnection();
        if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
            return (HttpURLConnection) uRLConnectionOpenConnection;
        }
        cp4.m(uri, "The scheme of the server url must be https.");
        return null;
    }

    public static void G(HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    public static Task g(Context context, Intent intent, boolean z) {
        qgc qgcVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        synchronized (g) {
            try {
                qgcVar = X;
                if (qgcVar == null) {
                    qgcVar = new qgc(context);
                    X = qgcVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            return qgcVar.b(intent).continueWith(new l71(0), new cp4(7));
        }
        if (pda.y().A(context)) {
            synchronized (e3f.a) {
                try {
                    e3f.a(context);
                    boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                    if (!booleanExtra) {
                        e3f.b.a();
                    }
                    qgcVar.b(intent).addOnCompleteListener(new vrb(intent, 4));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            qgcVar.b(intent);
        }
        return Tasks.forResult(-1);
    }

    public static tu5 l(tu5 tu5Var, kz7 kz7Var, jkb jkbVar, int i) {
        hg6 hg6Var = kz7Var;
        if ((i & 1) != 0) {
            hg6Var = (hg6) tu5Var.b;
        }
        if ((i & 2) != 0) {
            jkbVar = (jkb) tu5Var.c;
        }
        tu5Var.getClass();
        return new tu5(5, hg6Var, jkbVar);
    }

    public static bt n(ImageDecoder.Source source, int i, int i2, g78 g78Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new pr3(i, i2, g78Var));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new bt((AnimatedImageDrawable) drawableDecodeDrawable, 0);
        }
        o1c.h(drawableDecodeDrawable, "Received unexpected drawable type for animated image, failing: ");
        return null;
    }

    public static no6 q(HttpURLConnection httpURLConnection, yd9 yd9Var, yd9 yd9Var2) throws IOException {
        InputStream inputStream = httpURLConnection.getResponseCode() < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
        List<String> list = httpURLConnection.getHeaderFields().get("Content-Encoding");
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equalsIgnoreCase("gzip")) {
                    inputStream = new GZIPInputStream(inputStream);
                    break;
                }
            }
        }
        int responseCode = httpURLConnection.getResponseCode();
        try {
            if (responseCode == 200 || responseCode == 204) {
                return yd9Var == null ? no6.d : no6.b(yd9Var.m(inputStream));
            }
            return no6.a(oo6.d, new LineApiError(responseCode, 3, (String) yd9Var2.m(inputStream)));
        } catch (IOException e2) {
            return no6.a(oo6.f, new LineApiError(e2, 2));
        }
    }

    public HttpURLConnection A(Uri uri) throws IOException {
        HttpURLConnection httpURLConnectionB = B(uri);
        httpURLConnectionB.setInstanceFollowRedirects(true);
        httpURLConnectionB.setRequestProperty("User-Agent", ((tz9) this.b).y());
        httpURLConnectionB.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnectionB.setConnectTimeout(90000);
        httpURLConnectionB.setReadTimeout(90000);
        httpURLConnectionB.setRequestMethod("GET");
        return httpURLConnectionB;
    }

    public HttpURLConnection C(Uri uri, int i) throws IOException {
        HttpURLConnection httpURLConnectionB = B(uri);
        httpURLConnectionB.setInstanceFollowRedirects(true);
        httpURLConnectionB.setRequestProperty("User-Agent", ((tz9) this.b).y());
        httpURLConnectionB.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnectionB.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        httpURLConnectionB.setRequestProperty("Content-Length", String.valueOf(i));
        httpURLConnectionB.setConnectTimeout(90000);
        httpURLConnectionB.setReadTimeout(90000);
        httpURLConnectionB.setRequestMethod("POST");
        httpURLConnectionB.setDoOutput(true);
        return httpURLConnectionB;
    }

    public no6 D(Uri uri, LinkedHashMap linkedHashMap, yd9 yd9Var) {
        byte[] bytes;
        Map map = Collections.EMPTY_MAP;
        HttpURLConnection httpURLConnectionC = null;
        if (linkedHashMap.isEmpty()) {
            bytes = e;
        } else {
            Uri.Builder builderBuildUpon = Uri.parse("").buildUpon();
            mre.b(builderBuildUpon, linkedHashMap);
            try {
                bytes = builderBuildUpon.build().getEncodedQuery().getBytes("UTF-8");
            } catch (UnsupportedEncodingException e2) {
                cp4.l(e2);
                return null;
            }
        }
        try {
            try {
                httpURLConnectionC = C(uri, bytes.length);
                G(httpURLConnectionC, map);
                httpURLConnectionC.connect();
                OutputStream outputStream = httpURLConnectionC.getOutputStream();
                outputStream.write(bytes);
                outputStream.flush();
                no6 no6VarQ = q(httpURLConnectionC, yd9Var, (h76) this.c);
                httpURLConnectionC.disconnect();
                return no6VarQ;
            } catch (IOException e3) {
                no6 no6VarA = no6.a(oo6.c, new LineApiError(e3));
                if (httpURLConnectionC != null) {
                    httpURLConnectionC.disconnect();
                }
                return no6VarA;
            }
        } catch (Throwable th) {
            if (httpURLConnectionC != null) {
                httpURLConnectionC.disconnect();
            }
            throw th;
        }
    }

    public Task E(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        final Context context = (Context) this.b;
        l71 l71Var = (l71) this.c;
        boolean z = context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? Tasks.call(l71Var, new em3(2, context, intent)).continueWithTask(l71Var, new Continuation() { // from class: zt4
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return ((Integer) task.getResult()).intValue() != 402 ? task : tu5.g(context, intent, z2).continueWith(new l71(0), new cp4(6));
            }
        }) : g(context, intent, z2);
    }

    public void F(boolean z) {
        jj4 jj4Var = (jj4) ((bp3) this.c).c;
        if (jj4Var.c != z) {
            if (jj4Var.b != null) {
                ai4 ai4VarA = ai4.a();
                ij4 ij4Var = jj4Var.b;
                c40 c40Var = ai4VarA.b;
                u4f.d(ij4Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = ai4VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    ArrayList arrayList = new ArrayList();
                    c40Var.getClass();
                    v30 v30Var = new v30(c40Var);
                    while (v30Var.hasNext()) {
                        yh4 yh4Var = (yh4) v30Var.next();
                        if (yh4Var.a == ij4Var) {
                            arrayList.add(yh4Var);
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        c40Var.remove((yh4) obj);
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            jj4Var.c = z;
            if (z) {
                jj4.a(jj4Var.a, ai4.a().c());
            }
        }
    }

    public Drawable H(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = H(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public void I(ArrayList arrayList) {
        z18 z18Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((y18) arrayList.get(i)).a == 1) {
                try {
                    z18Var = new z18((y18) arrayList.get(i));
                } catch (ObuParser$NotYetImplementedException unused) {
                    z18Var = null;
                }
                this.c = z18Var;
            }
        }
    }

    @Override // defpackage.wjc
    public float a() {
        Object upper = ((Range) this.c).getUpper();
        upper.getClass();
        return ((Number) upper).floatValue();
    }

    @Override // defpackage.qeb
    public void b(wn5 wn5Var) {
        sb8 sb8VarJ;
        lq5 lq5Var = (lq5) this.b;
        i70 i70Var = (i70) this.c;
        sb8 sb8VarA = wn5Var != null ? w8d.a(wn5Var, lq5Var.a) : null;
        if (sb8VarA == null && ((Boolean) w5f.c(lq5Var, sie.a)).booleanValue() && (sb8VarJ = i70Var.j()) != null) {
            sb8VarA = sb8VarJ;
        }
        i70Var.n(new f70(sb8VarA));
    }

    @Override // defpackage.pp2
    public String c(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        str.getClass();
        byte[] bArr = new byte[12];
        ((SecureRandom) this.c).nextBytes(bArr);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (SecretKeySpec) this.b, new GCMParameterSpec(128, bArr));
        byte[] bytes = str.getBytes(rp1.a);
        bytes.getClass();
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        bArrDoFinal.getClass();
        String strEncodeToString = Base64.encodeToString(g40.J(bArr, bArrDoFinal), 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    @Override // defpackage.wjc
    public float d() {
        Object lower = ((Range) this.c).getLower();
        lower.getClass();
        return ((Number) lower).floatValue();
    }

    @Override // defpackage.pp2
    public String e(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(str, 2);
        if (bArrDecode.length < 28) {
            in3.n("Invalid encrypted payload.");
            return null;
        }
        byte[] bArrV = g40.v(bArrDecode, 0, 12);
        byte[] bArrV2 = g40.v(bArrDecode, 12, bArrDecode.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKeySpec) this.b, new GCMParameterSpec(128, bArrV));
        byte[] bArrDoFinal = cipher.doFinal(bArrV2);
        bArrDoFinal.getClass();
        return new String(bArrDoFinal, rp1.a);
    }

    @Override // defpackage.jd9
    public int f(g78 g78Var) {
        return 2;
    }

    public boolean h(int i) {
        return ((iy4) this.b).a.get(i);
    }

    @Override // defpackage.hk4
    public boolean i(Object obj, File file, g78 g78Var) {
        return ((gt0) this.c).i(new vt0((ut0) this.b, ((BitmapDrawable) ((dd9) obj).get()).getBitmap()), file, g78Var);
    }

    @Override // defpackage.wjc
    public Rect j() {
        le1 le1Var = ((ue1) this.b).b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Object objD = ((da1) le1Var).d(key);
        objD.getClass();
        return (Rect) objD;
    }

    @Override // defpackage.wjc
    public qu3 k(ozb ozbVar) {
        ozbVar.getClass();
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        key.getClass();
        ArrayList arrayListM = at2.m(key);
        if (Build.VERSION.SDK_INT >= 34) {
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
            key2.getClass();
            arrayListM.add(key2);
        }
        return ozbVar.h(arrayListM);
    }

    @Override // defpackage.wjc
    public qu3 m(ozb ozbVar) {
        ozbVar.getClass();
        float fD = d();
        if (1.0f > a() || fD > 1.0f) {
            in3.n("Failed requirement.");
            return null;
        }
        LinkedHashMap linkedHashMapL = bb7.l(new vb8(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(1.0f)));
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ke1 ke1Var = le1.o;
            le1 le1Var = ((ue1) this.b).b;
            ke1Var.getClass();
            le1Var.getClass();
            if (i >= 34) {
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
                key.getClass();
                int[] iArr = (int[]) ((da1) le1Var).d(key);
                if (iArr != null && g40.m(iArr, 1)) {
                    linkedHashMapL.put(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1);
                }
            }
        }
        return ozbVar.k(linkedHashMapL, mzb.b);
    }

    public no6 o(Uri uri, Map map, Map map2, yd9 yd9Var) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        mre.b(builderBuildUpon, map2);
        HttpURLConnection httpURLConnectionA = null;
        try {
            try {
                httpURLConnectionA = A(builderBuildUpon.build());
                G(httpURLConnectionA, map);
                httpURLConnectionA.connect();
                no6 no6VarQ = q(httpURLConnectionA, yd9Var, (h76) this.c);
                httpURLConnectionA.disconnect();
                return no6VarQ;
            } catch (IOException e2) {
                no6 no6VarA = no6.a(oo6.c, new LineApiError(e2));
                if (httpURLConnectionA != null) {
                    httpURLConnectionA.disconnect();
                }
                return no6VarA;
            }
        } catch (Throwable th) {
            if (httpURLConnectionA != null) {
                httpURLConnectionA.disconnect();
            }
            throw th;
        }
    }

    public dt0 p() throws NotFoundException {
        int[] iArr;
        dt0 dt0Var = (dt0) this.c;
        if (dt0Var != null) {
            return dt0Var;
        }
        pda pdaVar = (pda) this.b;
        dt0 dt0Var2 = (dt0) pdaVar.e;
        if (dt0Var2 == null) {
            zc8 zc8Var = (zc8) pdaVar.b;
            int i = zc8Var.b;
            int i2 = zc8Var.c;
            int i3 = 0;
            boolean z = true;
            if (i < 40 || i2 < 40) {
                dt0 dt0Var3 = new dt0(i, i2);
                if (((byte[]) pdaVar.c).length < i) {
                    pdaVar.c = new byte[i];
                }
                int i4 = 0;
                while (true) {
                    iArr = (int[]) pdaVar.d;
                    if (i4 >= 32) {
                        break;
                    }
                    iArr[i4] = 0;
                    i4++;
                }
                for (int i5 = 1; i5 < 5; i5++) {
                    byte[] bArrE = zc8Var.e((byte[]) pdaVar.c, (i2 * i5) / 5);
                    int i6 = (i * 4) / 5;
                    for (int i7 = i / 5; i7 < i6; i7++) {
                        int i8 = (bArrE[i7] & 255) >> 3;
                        iArr[i8] = iArr[i8] + 1;
                    }
                }
                int length = iArr.length;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                for (int i12 = 0; i12 < length; i12++) {
                    int i13 = iArr[i12];
                    if (i13 > i9) {
                        i11 = i12;
                        i9 = i13;
                    }
                    if (i13 > i10) {
                        i10 = i13;
                    }
                }
                int i14 = 0;
                int i15 = 0;
                for (int i16 = 0; i16 < length; i16++) {
                    int i17 = i16 - i11;
                    int i18 = iArr[i16] * i17 * i17;
                    if (i18 > i15) {
                        i14 = i16;
                        i15 = i18;
                    }
                }
                if (i11 <= i14) {
                    int i19 = i11;
                    i11 = i14;
                    i14 = i19;
                }
                if (i11 - i14 <= length / 16) {
                    throw NotFoundException.a();
                }
                int i20 = i11 - 1;
                int i21 = -1;
                int i22 = i20;
                while (i20 > i14) {
                    int i23 = i20 - i14;
                    int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                    if (i24 > i21) {
                        i22 = i20;
                        i21 = i24;
                    }
                    i20--;
                }
                int i25 = i22 << 3;
                byte[] bArrD = zc8Var.d();
                for (int i26 = 0; i26 < i2; i26++) {
                    int i27 = i26 * i;
                    for (int i28 = 0; i28 < i; i28++) {
                        if ((bArrD[i27 + i28] & 255) < i25) {
                            dt0Var3.e(i28, i26);
                        }
                    }
                }
                pdaVar.e = dt0Var3;
                dt0Var2 = dt0Var3;
            } else {
                byte[] bArrD2 = zc8Var.d();
                int i29 = i >> 3;
                if ((i & 7) != 0) {
                    i29++;
                }
                int i30 = i2 >> 3;
                if ((i2 & 7) != 0) {
                    i30++;
                }
                int i31 = i2 - 8;
                int i32 = i - 8;
                int i33 = 2;
                int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i30, i29);
                int i34 = 0;
                while (true) {
                    int i35 = 8;
                    if (i34 >= i30) {
                        break;
                    }
                    int i36 = i3;
                    int i37 = i34 << 3;
                    if (i37 > i31) {
                        i37 = i31;
                    }
                    boolean z2 = z;
                    int i38 = i36;
                    while (i38 < i29) {
                        int i39 = i33;
                        int i40 = i38 << 3;
                        if (i40 > i32) {
                            i40 = i32;
                        }
                        int i41 = (i37 * i) + i40;
                        int i42 = i36;
                        int i43 = i42;
                        int i44 = i43;
                        int i45 = 255;
                        while (i42 < i35) {
                            byte[] bArr = bArrD2;
                            int i46 = i37;
                            int i47 = i36;
                            int i48 = i44;
                            int i49 = i45;
                            while (i47 < i35) {
                                int i50 = i47;
                                int i51 = bArr[i41 + i47] & 255;
                                i43 += i51;
                                if (i51 < i49) {
                                    i49 = i51;
                                }
                                if (i51 > i48) {
                                    i48 = i51;
                                }
                                i47 = i50 + 1;
                                i35 = 8;
                            }
                            if (i48 - i49 > 24) {
                                while (true) {
                                    i42++;
                                    i41 += i;
                                    if (i42 < 8) {
                                        int i52 = i36;
                                        for (int i53 = 8; i52 < i53; i53 = 8) {
                                            i43 += bArr[i41 + i52] & 255;
                                            i52++;
                                            i49 = i49;
                                        }
                                    }
                                }
                            }
                            i42++;
                            i41 += i;
                            i45 = i49;
                            bArrD2 = bArr;
                            i37 = i46;
                            i35 = 8;
                            i44 = i48;
                        }
                        byte[] bArr2 = bArrD2;
                        int i54 = i37;
                        int i55 = i43 >> 6;
                        int i56 = i45;
                        if (i44 - i56 <= 24) {
                            i55 = i56 / 2;
                            if (i34 > 0 && i38 > 0) {
                                int[] iArr3 = iArr2[i34 - 1];
                                int i57 = i38 - 1;
                                int i58 = (((iArr2[i34][i57] * 2) + iArr3[i38]) + iArr3[i57]) / 4;
                                if (i56 < i58) {
                                    i55 = i58;
                                }
                            }
                        }
                        iArr2[i34][i38] = i55;
                        i38++;
                        i33 = i39;
                        bArrD2 = bArr2;
                        i37 = i54;
                        i35 = 8;
                    }
                    i34++;
                    i3 = i36;
                    z = z2;
                }
                byte[] bArr3 = bArrD2;
                int i59 = i3;
                int i60 = i33;
                dt0Var2 = new dt0(i, i2);
                int i61 = i59;
                while (i61 < i30) {
                    int i62 = i61 << 3;
                    if (i62 > i31) {
                        i62 = i31;
                    }
                    int iMin = i61 < i60 ? 2 : Math.min(i61, i30 - 3);
                    int i63 = i59;
                    while (i63 < i29) {
                        int i64 = i63 << 3;
                        if (i64 > i32) {
                            i64 = i32;
                        }
                        int iMin2 = i63 < 2 ? 2 : Math.min(i63, i29 - 3);
                        int i65 = i61;
                        int i66 = -2;
                        int i67 = i59;
                        for (int i68 = 2; i66 <= i68; i68 = 2) {
                            int[] iArr4 = iArr2[iMin + i66];
                            i67 = iArr4[iMin2 - 2] + iArr4[iMin2 - 1] + iArr4[iMin2] + iArr4[iMin2 + 1] + iArr4[iMin2 + 2] + i67;
                            i66++;
                        }
                        int i69 = i67 / 25;
                        int i70 = (i62 * i) + i64;
                        int i71 = i29;
                        int i72 = i59;
                        while (true) {
                            if (i72 < 8) {
                                int i73 = i62;
                                int i74 = i59;
                                for (int i75 = 8; i74 < i75; i75 = 8) {
                                    int i76 = i74;
                                    if ((bArr3[i70 + i74] & 255) <= i69) {
                                        dt0Var2.e(i64 + i76, i73 + i72);
                                    }
                                    i74 = i76 + 1;
                                }
                                i72++;
                                i70 += i;
                                i62 = i73;
                            }
                        }
                        i63++;
                        i61 = i65;
                        i29 = i71;
                    }
                    i60 = 2;
                    i61++;
                }
                pdaVar.e = dt0Var2;
            }
        }
        this.c = dt0Var2;
        return dt0Var2;
    }

    public InputMethodManager r() {
        return (InputMethodManager) ((rh6) this.c).getValue();
    }

    public KeyListener s(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof ji4)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new ji4(keyListener);
    }

    public int t(String str) {
        Integer num = (Integer) ((LinkedHashMap) this.b).get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public String toString() {
        switch (this.a) {
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                try {
                    return p().toString();
                } catch (NotFoundException unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public ri7 u(String str) {
        if (!((ConcurrentHashMap) this.c).containsKey(str)) {
            synchronized (this) {
                try {
                    if (!((ConcurrentHashMap) this.c).containsKey(str)) {
                        try {
                            for (jj8 jj8Var : yi7.a(cq2.a(str))) {
                                wy0 wy0Var = (wy0) this.b;
                                q45 q45Var = (q45) wy0Var.c;
                                if (((String) ((u87) q45Var.c).c(jj8Var)).equals("001")) {
                                    ((q45) wy0Var.b).e(jj8Var);
                                } else {
                                    q45Var.e(jj8Var);
                                }
                            }
                            ((ConcurrentHashMap) this.c).put(str, str);
                        } catch (IllegalArgumentException | IllegalStateException e2) {
                            throw new IllegalStateException("Failed to read file ".concat(str), e2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (wy0) this.b;
    }

    public void v(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                tz9 tz9VarC = tz9.C(absSeekBar.getContext(), attributeSet, d, i);
                Drawable drawableS = tz9VarC.s(0);
                if (drawableS != null) {
                    if (drawableS instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableS;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableH = H(animationDrawable.getFrame(i2), true);
                            drawableH.setLevel(ModuleDescriptor.MODULE_VERSION);
                            animationDrawable2.addFrame(drawableH, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(ModuleDescriptor.MODULE_VERSION);
                        drawableS = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableS);
                }
                Drawable drawableS2 = tz9VarC.s(1);
                if (drawableS2 != null) {
                    absSeekBar.setProgressDrawable(H(drawableS2, false));
                }
                tz9VarC.G();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, p29.i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    F(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public gi4 w(InputConnection inputConnection, EditorInfo editorInfo) {
        bp3 bp3Var = (bp3) this.c;
        if (inputConnection == null) {
            return null;
        }
        return inputConnection instanceof gi4 ? (gi4) inputConnection : new gi4(editorInfo, inputConnection, (EditText) bp3Var.b);
    }

    public void x(ya yaVar) {
        ft7 ft7Var = (ft7) this.b;
        ((ActionMode.Callback) ft7Var.b).onDestroyActionMode(ft7Var.v(yaVar));
        ax axVar = (ax) this.c;
        if (axVar.J1 != null) {
            axVar.z1.getDecorView().removeCallbacks(axVar.K1);
        }
        if (axVar.I1 != null) {
            d9c d9cVar = axVar.L1;
            if (d9cVar != null) {
                d9cVar.b();
            }
            d9c d9cVarA = s7c.a(axVar.I1);
            d9cVarA.a(0.0f);
            axVar.L1 = d9cVarA;
            d9cVarA.d(new rw(this, 2));
        }
        axVar.H1 = null;
        ViewGroup viewGroup = axVar.N1;
        WeakHashMap weakHashMap = s7c.a;
        viewGroup.requestApplyInsets();
        axVar.I();
    }

    public boolean y(ya yaVar, Menu menu) {
        ViewGroup viewGroup = ((ax) this.c).N1;
        WeakHashMap weakHashMap = s7c.a;
        viewGroup.requestApplyInsets();
        ft7 ft7Var = (ft7) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ft7Var.b;
        o7b o7bVarV = ft7Var.v(yaVar);
        kma kmaVar = (kma) ft7Var.e;
        Menu sh7Var = (Menu) kmaVar.get(menu);
        if (sh7Var == null) {
            sh7Var = new sh7((Context) ft7Var.c, (gg7) menu);
            kmaVar.put(menu, sh7Var);
        }
        return callback.onPrepareActionMode(o7bVarV, sh7Var);
    }

    public HttpURLConnection z(Uri uri, int i) throws IOException {
        HttpURLConnection httpURLConnectionB = B(uri);
        httpURLConnectionB.setInstanceFollowRedirects(true);
        httpURLConnectionB.setRequestProperty("User-Agent", ((tz9) this.b).y());
        httpURLConnectionB.setRequestProperty("Accept-Encoding", "gzip");
        httpURLConnectionB.setRequestProperty("Content-Type", "application/json");
        httpURLConnectionB.setRequestProperty("Content-Length", String.valueOf(i));
        httpURLConnectionB.setConnectTimeout(90000);
        httpURLConnectionB.setReadTimeout(90000);
        httpURLConnectionB.setRequestMethod("POST");
        httpURLConnectionB.setDoOutput(true);
        return httpURLConnectionB;
    }

    public /* synthetic */ tu5(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public tu5(String str, plc plcVar, aj5 aj5Var) {
        this.a = 15;
        this.c = str;
        this.b = plcVar;
    }

    public /* synthetic */ tu5(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public tu5(ConstraintLayout constraintLayout, ProgressBar progressBar, Toolbar toolbar) {
        this.a = 9;
        this.b = progressBar;
        this.c = toolbar;
    }

    public tu5(cq2 cq2Var, yi7 yi7Var, wy0 wy0Var) {
        this.a = 29;
        this.b = wy0Var;
        this.c = new ConcurrentHashMap();
    }

    public tu5(int i, int i2) {
        this.a = 24;
        if (i2 != 0) {
            this.b = new LinkedHashMap();
            Charset charset = rp1.a;
            byte[] bytes = "LKFrameEncryptionKey".getBytes(charset);
            bytes.getClass();
            byte[] bytes2 = "LK-ROCKS".getBytes(charset);
            bytes2.getClass();
            FrameCryptorKeyProvider frameCryptorKeyProviderC = FrameCryptorFactory.c(i, i2, bytes, bytes2);
            frameCryptorKeyProviderC.getClass();
            this.c = frameCryptorKeyProviderC;
            return;
        }
        throw null;
    }

    public tu5(EditText editText) {
        this.a = 18;
        this.b = editText;
        this.c = new bp3(editText);
    }

    public tu5(View view) {
        this.a = 0;
        this.b = view;
        this.c = ohe.a(tl6.b, new og2(this, 25));
    }

    public tu5(Context context, int i) {
        this.a = i;
        switch (i) {
            case 4:
                this.b = context;
                this.c = new l71(0);
                break;
            default:
                this.b = new tz9(context, 21);
                this.c = new h76(11);
                break;
        }
    }

    public tu5(zs0 zs0Var) {
        this.a = 22;
        this.c = zs0Var;
    }

    public tu5(iy4 iy4Var, SparseArray sparseArray) {
        this.a = 10;
        this.b = iy4Var;
        SparseBooleanArray sparseBooleanArray = iy4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            q4f.j(i, sparseBooleanArray.size());
            int iKeyAt = sparseBooleanArray.keyAt(i);
            mi miVar = (mi) sparseArray.get(iKeyAt);
            miVar.getClass();
            sparseArray2.append(iKeyAt, miVar);
        }
        this.c = sparseArray2;
    }

    public tu5(Map map, LinkedHashMap linkedHashMap) {
        this.a = 27;
        map.getClass();
        this.b = map;
        this.c = linkedHashMap;
    }

    public tu5(mv2 mv2Var, Function1 function1) {
        this.a = 8;
        function1.getClass();
        this.b = mv2Var;
        this.c = function1;
    }

    public tu5(List list) {
        this.a = 7;
        list.getClass();
        this.b = at2.m(new ka(list, null));
    }

    public tu5(ej ejVar) {
        this.a = 11;
        this.c = ejVar;
        this.b = new dj(ejVar);
    }

    public tu5(ax axVar, ft7 ft7Var) {
        this.a = 17;
        this.c = axVar;
        this.b = ft7Var;
    }
}
