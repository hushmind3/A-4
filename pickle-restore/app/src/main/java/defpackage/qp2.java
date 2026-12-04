package defpackage;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Process;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil.GlException;
import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.pickle.client.R;
import com.pickle.client.interpreter.bundle.DefinitionDeliveryError;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.ProviderException;
import java.security.spec.ECPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import livekit.org.webrtc.SoftwareVideoDecoderFactory;
import livekit.org.webrtc.SoftwareVideoEncoderFactory;
import livekit.org.webrtc.VideoCodecInfo;
import livekit.org.webrtc.VideoDecoder;
import livekit.org.webrtc.VideoDecoderFactory;
import livekit.org.webrtc.VideoEncoder;
import livekit.org.webrtc.VideoEncoderFactory;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qp2 implements wjc, VideoDecoderFactory, VideoEncoderFactory, sd9, up8, cu4, t81, bq5 {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public qp2(mg4 mg4Var, int i) {
        this.a = i;
        switch (i) {
            case 6:
                this.b = at2.j("VP9");
                this.c = new SoftwareVideoEncoderFactory();
                this.d = new cv5(mg4Var);
                break;
            default:
                this.b = at2.j("VP9");
                this.c = new SoftwareVideoDecoderFactory();
                rgc rgcVar = new rgc();
                rgcVar.b = new hi5(null);
                rgcVar.c = new SoftwareVideoDecoderFactory();
                rgcVar.a = new hi5(mg4Var);
                rgcVar.d = new hi5(mg4Var, hi5.d);
                this.d = rgcVar;
                break;
        }
    }

    public static boolean C(gi4 gi4Var, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                        loop0: while (true) {
                            boolean z2 = false;
                            while (true) {
                                if (iMax == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart < 0) {
                                    if (!z2) {
                                        selectionStart = 0;
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                char cCharAt = editable.charAt(selectionStart);
                                if (z2) {
                                    if (Character.isHighSurrogate(cCharAt)) {
                                        iMax--;
                                    }
                                } else if (!Character.isSurrogate(cCharAt)) {
                                    iMax--;
                                } else if (!Character.isHighSurrogate(cCharAt)) {
                                    z2 = true;
                                }
                                selectionStart = -1;
                                break loop0;
                            }
                        }
                    }
                    selectionStart = -1;
                    break loop0;
                    int iMax2 = Math.max(i2, 0);
                    iMin = editable.length();
                    if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                        loop2: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax2 != 0) {
                                    if (selectionEnd >= iMin) {
                                        if (!z3) {
                                            break loop2;
                                        }
                                        break loop2;
                                    }
                                    char cCharAt2 = editable.charAt(selectionEnd);
                                    if (z3) {
                                        if (Character.isLowSurrogate(cCharAt2)) {
                                            iMax2--;
                                            selectionEnd++;
                                        }
                                    } else if (!Character.isSurrogate(cCharAt2)) {
                                        iMax2--;
                                        selectionEnd++;
                                    } else if (!Character.isLowSurrogate(cCharAt2)) {
                                        selectionEnd++;
                                        z3 = true;
                                    }
                                    iMin = -1;
                                    break loop2;
                                }
                                iMin = selectionEnd;
                                break loop2;
                            }
                        }
                    }
                    iMin = -1;
                    break loop2;
                    if (selectionStart != -1 && iMin != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    iMin = Math.min(selectionEnd + i2, editable.length());
                }
                rub[] rubVarArr = (rub[]) editable.getSpans(selectionStart, iMin, rub.class);
                if (rubVarArr != null && rubVarArr.length > 0) {
                    for (rub rubVar : rubVarArr) {
                        int spanStart = editable.getSpanStart(rubVar);
                        int spanEnd = editable.getSpanEnd(rubVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        iMin = Math.max(spanEnd, iMin);
                    }
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin2 = Math.min(iMin, editable.length());
                    gi4Var.beginBatchEdit();
                    editable.delete(iMax3, iMin2);
                    gi4Var.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static qw3 I(JsonObject cVar) {
        String strG;
        JsonElement bVar;
        String strG2;
        JsonElement bVar2 = (JsonElement) cVar.get("vocabulary");
        if (bVar2 == null || (strG = r5f.g(bVar2)) == null || (bVar = (JsonElement) cVar.get("build")) == null || (strG2 = r5f.g(bVar)) == null) {
            return null;
        }
        return new qw3(strG, strG2);
    }

    public static JsonObject N(qw3 qw3Var) {
        return new JsonObject(bb7.j(new vb8("vocabulary", f86.c(qw3Var.a)), new vb8("build", f86.c(qw3Var.b))));
    }

    public static boolean v(Editable editable, KeyEvent keyEvent, boolean z) {
        rub[] rubVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (rubVarArr = (rub[]) editable.getSpans(selectionStart, selectionEnd, rub.class)) != null && rubVarArr.length > 0) {
                for (rub rubVar : rubVarArr) {
                    int spanStart = editable.getSpanStart(rubVar);
                    int spanEnd = editable.getSpanEnd(rubVar);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void y(qp2 qp2Var, ze4 ze4Var) {
        long[] jArr = (long[]) qp2Var.b;
        qp2 qp2Var2 = ze4Var.a;
        long[] jArr2 = (long[]) qp2Var2.b;
        long[] jArr3 = ze4Var.b;
        ofe.i(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) qp2Var.c;
        long[] jArr5 = (long[]) qp2Var2.c;
        long[] jArr6 = (long[]) qp2Var2.d;
        ofe.i(jArr4, jArr5, jArr6);
        ofe.i((long[]) qp2Var.d, jArr6, jArr3);
    }

    public bp3 A() {
        return new bp3(10, (uk7) this.b, (String) this.c);
    }

    public String B() {
        return ((String) this.c).concat("/account.owner");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0264  */
    /* JADX WARN: Code duplicated, block: B:101:0x0281  */
    /* JADX WARN: Code duplicated, block: B:104:0x028f  */
    /* JADX WARN: Code duplicated, block: B:105:0x029d  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:113:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:120:0x02de  */
    /* JADX WARN: Code duplicated, block: B:123:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:129:0x031a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0329  */
    /* JADX WARN: Code duplicated, block: B:137:0x0342  */
    /* JADX WARN: Code duplicated, block: B:138:0x0344  */
    /* JADX WARN: Code duplicated, block: B:140:0x0372  */
    /* JADX WARN: Code duplicated, block: B:146:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:156:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:159:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:166:0x0416  */
    /* JADX WARN: Code duplicated, block: B:169:0x0426  */
    /* JADX WARN: Code duplicated, block: B:170:0x0428  */
    /* JADX WARN: Code duplicated, block: B:176:0x0450  */
    /* JADX WARN: Code duplicated, block: B:179:0x045e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0460  */
    /* JADX WARN: Code duplicated, block: B:182:0x0466  */
    /* JADX WARN: Code duplicated, block: B:184:0x047f  */
    /* JADX WARN: Code duplicated, block: B:190:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:192:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:195:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:198:0x04db A[Catch: NumberFormatException | JSONException -> 0x04f5, TryCatch #2 {NumberFormatException | JSONException -> 0x04f5, blocks: (B:196:0x04d4, B:198:0x04db, B:200:0x04e4, B:201:0x04ed, B:202:0x04f4), top: B:268:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x04e4 A[Catch: NumberFormatException | JSONException -> 0x04f5, LOOP:1: B:199:0x04e2->B:200:0x04e4, LOOP_END, TryCatch #2 {NumberFormatException | JSONException -> 0x04f5, blocks: (B:196:0x04d4, B:198:0x04db, B:200:0x04e4, B:201:0x04ed, B:202:0x04f4), top: B:268:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x04ed A[Catch: NumberFormatException | JSONException -> 0x04f5, TryCatch #2 {NumberFormatException | JSONException -> 0x04f5, blocks: (B:196:0x04d4, B:198:0x04db, B:200:0x04e4, B:201:0x04ed, B:202:0x04f4), top: B:268:0x04d4 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x050e  */
    /* JADX WARN: Code duplicated, block: B:208:0x051e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0520  */
    /* JADX WARN: Code duplicated, block: B:212:0x0529 A[Catch: IllegalArgumentException -> 0x0546, JSONException -> 0x0577, TryCatch #12 {IllegalArgumentException -> 0x0546, JSONException -> 0x0577, blocks: (B:210:0x0523, B:212:0x0529, B:214:0x0535, B:217:0x0548, B:218:0x054f, B:219:0x0550, B:220:0x0557), top: B:281:0x0523 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0535 A[Catch: IllegalArgumentException -> 0x0546, JSONException -> 0x0577, TryCatch #12 {IllegalArgumentException -> 0x0546, JSONException -> 0x0577, blocks: (B:210:0x0523, B:212:0x0529, B:214:0x0535, B:217:0x0548, B:218:0x054f, B:219:0x0550, B:220:0x0557), top: B:281:0x0523 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0548 A[Catch: IllegalArgumentException -> 0x0546, JSONException -> 0x0577, TryCatch #12 {IllegalArgumentException -> 0x0546, JSONException -> 0x0577, blocks: (B:210:0x0523, B:212:0x0529, B:214:0x0535, B:217:0x0548, B:218:0x054f, B:219:0x0550, B:220:0x0557), top: B:281:0x0523 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0550 A[Catch: IllegalArgumentException -> 0x0546, JSONException -> 0x0577, TryCatch #12 {IllegalArgumentException -> 0x0546, JSONException -> 0x0577, blocks: (B:210:0x0523, B:212:0x0529, B:214:0x0535, B:217:0x0548, B:218:0x054f, B:219:0x0550, B:220:0x0557), top: B:281:0x0523 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x058c  */
    /* JADX WARN: Code duplicated, block: B:228:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:232:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:235:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:238:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:242:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:247:0x060a  */
    /* JADX WARN: Code duplicated, block: B:248:0x060c A[Catch: ExecutionException -> 0x0634, TimeoutException -> 0x0636, InterruptedException -> 0x063f, TryCatch #11 {InterruptedException -> 0x063f, ExecutionException -> 0x0634, TimeoutException -> 0x0636, blocks: (B:245:0x05f9, B:249:0x0614, B:253:0x0628, B:252:0x0620, B:248:0x060c), top: B:282:0x05f9 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x061d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0620 A[Catch: ExecutionException -> 0x0634, TimeoutException -> 0x0636, InterruptedException -> 0x063f, TryCatch #11 {InterruptedException -> 0x063f, ExecutionException -> 0x0634, TimeoutException -> 0x0636, blocks: (B:245:0x05f9, B:249:0x0614, B:253:0x0628, B:252:0x0620, B:248:0x060c), top: B:282:0x05f9 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x066b  */
    /* JADX WARN: Code duplicated, block: B:268:0x04d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0382 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x03a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0491 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x05f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:55:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x015e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0222  */
    /* JADX WARN: Code duplicated, block: B:91:0x022f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0231  */
    /* JADX WARN: Code duplicated, block: B:97:0x025c  */
    /* JADX WARN: Instruction removed from duplicated block: B:182:0x0466, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:242:0x05e3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107, types: [int] */
    /* JADX WARN: Type inference failed for: r0v190 */
    /* JADX WARN: Type inference failed for: r0v191 */
    /* JADX WARN: Type inference failed for: r0v192 */
    /* JADX WARN: Type inference failed for: r0v193 */
    public boolean D() {
        hp5 hp5Var;
        Bundle bundle;
        int identifier;
        String strW;
        Uri defaultUri;
        String strW2;
        String strW3;
        Uri uri;
        Intent launchIntentForPackage;
        Bundle bundle2;
        PendingIntent activity;
        PendingIntent broadcast;
        String strW4;
        Integer numValueOf;
        String strW5;
        Integer numS;
        Integer numS2;
        Integer numS3;
        String strW6;
        Long lValueOf;
        JSONArray jSONArrayT;
        int length;
        long[] jArr;
        int i;
        JSONArray jSONArrayT2;
        int[] iArr;
        int color;
        boolean zQ;
        int r0;
        int r1;
        Notification notification;
        String strW7;
        Bitmap bitmap;
        IconCompat iconCompat;
        IconCompat iconCompat2;
        boolean z;
        int i2;
        int i3;
        int i4;
        int identifier2;
        String string;
        int i5 = 1;
        if (((fo5) this.d).q("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.c;
        int i6 = 0;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strW8 = ((fo5) this.d).w("gcm.n.image");
        if (TextUtils.isEmpty(strW8)) {
            hp5Var = null;
        } else {
            try {
                hp5Var = new hp5(new URL(strW8));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strW8);
                hp5Var = null;
            }
        }
        if (hp5Var != null) {
            ExecutorService executorService = (ExecutorService) this.b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            hp5Var.b = executorService.submit(new ps3(21, hp5Var, taskCompletionSource));
            hp5Var.c = taskCompletionSource.getTask();
        }
        FirebaseMessagingService firebaseMessagingService2 = (FirebaseMessagingService) this.c;
        fo5 fo5Var = (fo5) this.d;
        AtomicInteger atomicInteger = uu2.a;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                bundle = Bundle.EMPTY;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        Bundle bundle3 = bundle;
        String strW9 = fo5Var.w("gcm.n.android_channel_id");
        try {
            if (firebaseMessagingService2.getPackageManager().getApplicationInfo(firebaseMessagingService2.getPackageName(), 0).targetSdkVersion < 26) {
                strW9 = null;
            } else {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService2.getSystemService(NotificationManager.class);
                if (TextUtils.isEmpty(strW9)) {
                    strW9 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strW9)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strW9) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strW9 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                } else if (notificationManager.getNotificationChannel(strW9) == null) {
                    Log.w("FirebaseMessaging", "Notification Channel requested (" + strW9 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    strW9 = bundle3.getString("com.google.firebase.messaging.default_notification_channel_id");
                    if (!TextUtils.isEmpty(strW9)) {
                        Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                    } else if (notificationManager.getNotificationChannel(strW9) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    strW9 = "fcm_fallback_notification_channel";
                    if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                        identifier2 = firebaseMessagingService2.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService2.getPackageName());
                        if (identifier2 == 0) {
                            Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                            string = "Misc";
                        } else {
                            string = firebaseMessagingService2.getString(identifier2);
                        }
                        notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        AtomicInteger atomicInteger2 = uu2.a;
        String packageName = firebaseMessagingService2.getPackageName();
        Resources resources = firebaseMessagingService2.getResources();
        PackageManager packageManager = firebaseMessagingService2.getPackageManager();
        j08 j08Var = new j08(firebaseMessagingService2, strW9);
        String strV = fo5Var.v(resources, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(strV)) {
            j08Var.e = j08.c(strV);
        }
        String strV2 = fo5Var.v(resources, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(strV2)) {
            j08Var.f = j08.c(strV2);
            i08 i08Var = new i08(i6);
            i08Var.c = j08.c(strV2);
            j08Var.e(i08Var);
        }
        String strW10 = fo5Var.w("gcm.n.icon");
        if (!TextUtils.isEmpty(strW10)) {
            identifier = resources.getIdentifier(strW10, "drawable", packageName);
            if (identifier == 0 && (identifier = resources.getIdentifier(strW10, "mipmap", packageName)) == 0) {
                Log.w("FirebaseMessaging", "Icon resource " + strW10 + " not found. Notification will use default icon.");
            } else {
                i5 = 1;
            }
            j08Var.z.icon = identifier;
            strW = fo5Var.w("gcm.n.sound2");
            if (TextUtils.isEmpty(strW)) {
                strW = fo5Var.w("gcm.n.sound");
            }
            if (TextUtils.isEmpty(strW)) {
                defaultUri = null;
            } else if (!"default".equals(strW) || resources.getIdentifier(strW, "raw", packageName) == 0) {
                defaultUri = RingtoneManager.getDefaultUri(2);
            } else {
                defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + strW);
            }
            if (defaultUri != null) {
                Notification notification2 = j08Var.z;
                notification2.sound = defaultUri;
                notification2.audioStreamType = -1;
                notification2.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
            }
            strW2 = fo5Var.w("gcm.n.click_action");
            if (TextUtils.isEmpty(strW2)) {
                strW3 = fo5Var.w("gcm.n.link_android");
                if (TextUtils.isEmpty(strW3)) {
                    strW3 = fo5Var.w("gcm.n.link");
                }
                if (TextUtils.isEmpty(strW3)) {
                    uri = null;
                } else {
                    uri = Uri.parse(strW3);
                }
                if (uri != null) {
                    launchIntentForPackage = new Intent("android.intent.action.VIEW");
                    launchIntentForPackage.setPackage(packageName);
                    launchIntentForPackage.setData(uri);
                } else {
                    launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                    if (launchIntentForPackage == null) {
                        Log.w("FirebaseMessaging", "No activity found to launch app");
                    }
                }
            } else {
                launchIntentForPackage = new Intent(strW2);
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setFlags(268435456);
            }
            if (launchIntentForPackage == null) {
                activity = null;
            } else {
                launchIntentForPackage.addFlags(67108864);
                Bundle bundle4 = (Bundle) fo5Var.a;
                bundle2 = new Bundle(bundle4);
                for (String str : bundle4.keySet()) {
                    if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                        bundle2.remove(str);
                    }
                }
                launchIntentForPackage.putExtras(bundle2);
                if (fo5Var.q("google.c.a.e")) {
                    launchIntentForPackage.putExtra("gcm.n.analytics_data", fo5Var.F());
                }
                activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
            }
            j08Var.h = activity;
            if (fo5Var.q("google.c.a.e")) {
                broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(fo5Var.F())), 1140850688);
            } else {
                broadcast = null;
            }
            if (broadcast != null) {
                j08Var.z.deleteIntent = broadcast;
            }
            strW4 = fo5Var.w("gcm.n.color");
            if (TextUtils.isEmpty(strW4)) {
                i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i4 != 0) {
                    numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i4));
                } else {
                    numValueOf = null;
                }
            } else {
                try {
                    numValueOf = Integer.valueOf(Color.parseColor(strW4));
                } catch (IllegalArgumentException unused3) {
                    Log.w("FirebaseMessaging", "Color is invalid: " + strW4 + ". Notification will use default color.");
                    i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i4 != 0) {
                        try {
                            numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i4));
                        } catch (Resources.NotFoundException unused4) {
                            Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                }
            }
            if (numValueOf != null) {
                j08Var.t = numValueOf.intValue();
            }
            j08Var.d(16, !fo5Var.q("gcm.n.sticky"));
            j08Var.q = fo5Var.q("gcm.n.local_only");
            strW5 = fo5Var.w("gcm.n.ticker");
            if (strW5 != null) {
                j08Var.z.tickerText = j08.c(strW5);
            }
            numS = fo5Var.s("gcm.n.notification_priority");
            if (numS == null) {
                numS = null;
            } else if (numS.intValue() >= -2 || numS.intValue() > 2) {
                Log.w("FirebaseMessaging", "notificationPriority is invalid " + numS + ". Skipping setting notificationPriority.");
                numS = null;
            }
            if (numS != null) {
                j08Var.k = numS.intValue();
            }
            numS2 = fo5Var.s("gcm.n.visibility");
            if (numS2 == null) {
                numS2 = null;
            } else if (numS2.intValue() >= -1 || numS2.intValue() > i5) {
                Log.w("NotificationParams", "visibility is invalid: " + numS2 + ". Skipping setting visibility.");
                numS2 = null;
            }
            if (numS2 != null) {
                j08Var.u = numS2.intValue();
            }
            numS3 = fo5Var.s("gcm.n.notification_count");
            if (numS3 != null) {
                numS3 = null;
            } else if (numS3.intValue() < 0) {
                Log.w("FirebaseMessaging", "notificationCount is invalid: " + numS3 + ". Skipping setting notificationCount.");
                numS3 = null;
            }
            if (numS3 != null) {
                j08Var.j = numS3.intValue();
            }
            strW6 = fo5Var.w("gcm.n.event_time");
            if (TextUtils.isEmpty(strW6)) {
                lValueOf = null;
            } else {
                try {
                    lValueOf = Long.valueOf(Long.parseLong(strW6));
                } catch (NumberFormatException unused5) {
                    Log.w("NotificationParams", "Couldn't parse value of " + fo5.R("gcm.n.event_time") + "(" + strW6 + ") into a long");
                    lValueOf = null;
                }
            }
            if (lValueOf != null) {
                j08Var.l = true;
                j08Var.z.when = lValueOf.longValue();
            }
            jSONArrayT = fo5Var.t("gcm.n.vibrate_timings");
            if (jSONArrayT == null) {
                jArr = null;
            } else {
                try {
                    if (jSONArrayT.length() > 1) {
                        throw new JSONException("vibrateTimings have invalid length");
                    }
                    length = jSONArrayT.length();
                    jArr = new long[length];
                    for (i = 0; i < length; i++) {
                        jArr[i] = jSONArrayT.optLong(i);
                    }
                } catch (NumberFormatException | JSONException unused6) {
                    Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayT + ". Skipping setting vibrateTimings.");
                    jArr = null;
                }
            }
            if (jArr != null) {
                j08Var.z.vibrate = jArr;
            }
            jSONArrayT2 = fo5Var.t("gcm.n.light_settings");
            if (jSONArrayT2 == null) {
                iArr = null;
            } else {
                iArr = new int[3];
                try {
                    if (jSONArrayT2.length() == 3) {
                        throw new JSONException("lightSettings don't have all three fields");
                    }
                    color = Color.parseColor(jSONArrayT2.optString(0));
                    if (color != -16777216) {
                        throw new IllegalArgumentException("Transparent color is invalid");
                    }
                    iArr[0] = color;
                    iArr[1] = jSONArrayT2.optInt(1);
                    iArr[2] = jSONArrayT2.optInt(2);
                } catch (IllegalArgumentException e2) {
                    Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayT2 + ". " + e2.getMessage() + ". Skipping setting LightSettings");
                    iArr = null;
                } catch (JSONException unused7) {
                    Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayT2 + ". Skipping setting LightSettings");
                    iArr = null;
                }
            }
            if (iArr != null) {
                int i7 = iArr[0];
                i2 = iArr[1];
                int i8 = iArr[2];
                Notification notification3 = j08Var.z;
                notification3.ledARGB = i7;
                notification3.ledOnMS = i2;
                notification3.ledOffMS = i8;
                if (i2 != 0 || i8 == 0) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                notification3.flags = i3 | ((-2) & notification3.flags);
            }
            zQ = fo5Var.q("gcm.n.default_sound");
            r0 = zQ ? 1 : 0;
            if (fo5Var.q("gcm.n.default_vibrate_timings")) {
                r0 = (zQ ? 1 : 0) | 2;
            }
            r1 = r0;
            if (fo5Var.q("gcm.n.default_light_settings")) {
                r1 = r0 | 4;
            }
            notification = j08Var.z;
            notification.defaults = r1;
            if ((r1 & 4) != 0) {
                notification.flags |= 1;
            }
            strW7 = fo5Var.w("gcm.n.tag");
            if (TextUtils.isEmpty(strW7)) {
                strW7 = "FCM-Notification:" + SystemClock.uptimeMillis();
            }
            String str2 = strW7;
            if (hp5Var != null) {
                try {
                    Task task = hp5Var.c;
                    p4f.h(task);
                    bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    if (bitmap == null) {
                        iconCompat = null;
                    } else {
                        iconCompat = new IconCompat(1);
                        iconCompat.b = bitmap;
                    }
                    j08Var.i = iconCompat;
                    h08 h08Var = new h08();
                    if (bitmap == null) {
                        iconCompat2 = null;
                        z = true;
                    } else {
                        z = true;
                        iconCompat2 = new IconCompat(1);
                        iconCompat2.b = bitmap;
                    }
                    h08Var.b = iconCompat2;
                    h08Var.c = null;
                    h08Var.d = z;
                    j08Var.e(h08Var);
                } catch (InterruptedException unused8) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    hp5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e3) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e3.getCause());
                } catch (TimeoutException unused9) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    hp5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify(str2, 0, j08Var.a());
            return true;
        }
        int i9 = bundle3.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i9 == 0) {
            try {
                i9 = packageManager.getApplicationInfo(packageName, 0).icon;
            } catch (PackageManager.NameNotFoundException e4) {
                Log.w("FirebaseMessaging", "Couldn't get own application info: " + e4);
            }
        }
        identifier = i9 != 0 ? i9 : 17301651;
        j08Var.z.icon = identifier;
        strW = fo5Var.w("gcm.n.sound2");
        if (TextUtils.isEmpty(strW)) {
            strW = fo5Var.w("gcm.n.sound");
        }
        if (TextUtils.isEmpty(strW)) {
            defaultUri = null;
        } else if ("default".equals(strW)) {
            defaultUri = RingtoneManager.getDefaultUri(2);
        } else {
            defaultUri = RingtoneManager.getDefaultUri(2);
        }
        if (defaultUri != null) {
            Notification notification4 = j08Var.z;
            notification4.sound = defaultUri;
            notification4.audioStreamType = -1;
            notification4.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        }
        strW2 = fo5Var.w("gcm.n.click_action");
        if (TextUtils.isEmpty(strW2)) {
            launchIntentForPackage = new Intent(strW2);
            launchIntentForPackage.setPackage(packageName);
            launchIntentForPackage.setFlags(268435456);
        } else {
            strW3 = fo5Var.w("gcm.n.link_android");
            if (TextUtils.isEmpty(strW3)) {
                strW3 = fo5Var.w("gcm.n.link");
            }
            if (TextUtils.isEmpty(strW3)) {
                uri = Uri.parse(strW3);
            } else {
                uri = null;
            }
            if (uri != null) {
                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                launchIntentForPackage.setPackage(packageName);
                launchIntentForPackage.setData(uri);
            } else {
                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                if (launchIntentForPackage == null) {
                    Log.w("FirebaseMessaging", "No activity found to launch app");
                }
            }
        }
        if (launchIntentForPackage == null) {
            activity = null;
        } else {
            launchIntentForPackage.addFlags(67108864);
            Bundle bundle5 = (Bundle) fo5Var.a;
            bundle2 = new Bundle(bundle5);
            while (r14.hasNext()) {
                if (str.startsWith("google.c.")) {
                    bundle2.remove(str);
                } else {
                    bundle2.remove(str);
                }
            }
            launchIntentForPackage.putExtras(bundle2);
            if (fo5Var.q("google.c.a.e")) {
                launchIntentForPackage.putExtra("gcm.n.analytics_data", fo5Var.F());
            }
            activity = PendingIntent.getActivity(firebaseMessagingService2, atomicInteger2.incrementAndGet(), launchIntentForPackage, 1140850688);
        }
        j08Var.h = activity;
        if (fo5Var.q("google.c.a.e")) {
            broadcast = null;
        } else {
            broadcast = PendingIntent.getBroadcast(firebaseMessagingService2, atomicInteger2.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService2.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(fo5Var.F())), 1140850688);
        }
        if (broadcast != null) {
            j08Var.z.deleteIntent = broadcast;
        }
        strW4 = fo5Var.w("gcm.n.color");
        if (TextUtils.isEmpty(strW4)) {
            numValueOf = Integer.valueOf(Color.parseColor(strW4));
        } else {
            i4 = bundle3.getInt("com.google.firebase.messaging.default_notification_color", 0);
            if (i4 != 0) {
                numValueOf = Integer.valueOf(firebaseMessagingService2.getColor(i4));
            } else {
                numValueOf = null;
            }
        }
        if (numValueOf != null) {
            j08Var.t = numValueOf.intValue();
        }
        j08Var.d(16, !fo5Var.q("gcm.n.sticky"));
        j08Var.q = fo5Var.q("gcm.n.local_only");
        strW5 = fo5Var.w("gcm.n.ticker");
        if (strW5 != null) {
            j08Var.z.tickerText = j08.c(strW5);
        }
        numS = fo5Var.s("gcm.n.notification_priority");
        if (numS == null) {
            if (numS.intValue() >= -2) {
            }
            Log.w("FirebaseMessaging", "notificationPriority is invalid " + numS + ". Skipping setting notificationPriority.");
            numS = null;
        } else {
            numS = null;
        }
        if (numS != null) {
            j08Var.k = numS.intValue();
        }
        numS2 = fo5Var.s("gcm.n.visibility");
        if (numS2 == null) {
            if (numS2.intValue() >= -1) {
            }
            Log.w("NotificationParams", "visibility is invalid: " + numS2 + ". Skipping setting visibility.");
            numS2 = null;
        } else {
            numS2 = null;
        }
        if (numS2 != null) {
            j08Var.u = numS2.intValue();
        }
        numS3 = fo5Var.s("gcm.n.notification_count");
        if (numS3 != null) {
            numS3 = null;
        } else if (numS3.intValue() < 0) {
            Log.w("FirebaseMessaging", "notificationCount is invalid: " + numS3 + ". Skipping setting notificationCount.");
            numS3 = null;
        }
        if (numS3 != null) {
            j08Var.j = numS3.intValue();
        }
        strW6 = fo5Var.w("gcm.n.event_time");
        if (TextUtils.isEmpty(strW6)) {
            lValueOf = Long.valueOf(Long.parseLong(strW6));
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            j08Var.l = true;
            j08Var.z.when = lValueOf.longValue();
        }
        jSONArrayT = fo5Var.t("gcm.n.vibrate_timings");
        if (jSONArrayT == null) {
            jArr = null;
        } else {
            if (jSONArrayT.length() > 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            length = jSONArrayT.length();
            jArr = new long[length];
            while (i < length) {
                jArr[i] = jSONArrayT.optLong(i);
            }
        }
        if (jArr != null) {
            j08Var.z.vibrate = jArr;
        }
        jSONArrayT2 = fo5Var.t("gcm.n.light_settings");
        if (jSONArrayT2 == null) {
            iArr = null;
        } else {
            iArr = new int[3];
            if (jSONArrayT2.length() == 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            color = Color.parseColor(jSONArrayT2.optString(0));
            if (color != -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayT2.optInt(1);
            iArr[2] = jSONArrayT2.optInt(2);
        }
        if (iArr != null) {
            int i10 = iArr[0];
            i2 = iArr[1];
            int i11 = iArr[2];
            Notification notification5 = j08Var.z;
            notification5.ledARGB = i10;
            notification5.ledOnMS = i2;
            notification5.ledOffMS = i11;
            if (i2 != 0) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            notification5.flags = i3 | ((-2) & notification5.flags);
        }
        zQ = fo5Var.q("gcm.n.default_sound");
        r0 = zQ ? 1 : 0;
        if (fo5Var.q("gcm.n.default_vibrate_timings")) {
            r0 = (zQ ? 1 : 0) | 2;
        }
        r1 = r0;
        if (fo5Var.q("gcm.n.default_light_settings")) {
            r1 = r0 | 4;
        }
        notification = j08Var.z;
        notification.defaults = r1;
        if ((r1 & 4) != 0) {
            notification.flags |= 1;
        }
        strW7 = fo5Var.w("gcm.n.tag");
        if (TextUtils.isEmpty(strW7)) {
            strW7 = "FCM-Notification:" + SystemClock.uptimeMillis();
        }
        String str3 = strW7;
        if (hp5Var != null) {
            Task task2 = hp5Var.c;
            p4f.h(task2);
            bitmap = (Bitmap) Tasks.await(task2, 5L, TimeUnit.SECONDS);
            if (bitmap == null) {
                iconCompat = null;
            } else {
                iconCompat = new IconCompat(1);
                iconCompat.b = bitmap;
            }
            j08Var.i = iconCompat;
            h08 h08Var2 = new h08();
            if (bitmap == null) {
                iconCompat2 = null;
                z = true;
            } else {
                z = true;
                iconCompat2 = new IconCompat(1);
                iconCompat2.b = bitmap;
            }
            h08Var2.b = iconCompat2;
            h08Var2.c = null;
            h08Var2.d = z;
            j08Var.e(h08Var2);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify(str3, 0, j08Var.a());
        return true;
    }

    public boolean E(CharSequence charSequence, int i, int i2, qub qubVar) {
        if ((qubVar.c & 3) == 0) {
            dq3 dq3Var = (dq3) this.d;
            ui7 ui7VarC = qubVar.c();
            int iA = ui7VarC.a(8);
            if (iA != 0) {
                ((ByteBuffer) ui7VarC.d).getShort(iA + ui7VarC.a);
            }
            dq3Var.getClass();
            ThreadLocal threadLocal = dq3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = dq3Var.a.hasGlyph(sb.toString());
            int i3 = qubVar.c & 4;
            qubVar.c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (qubVar.c & 3) == 2;
    }

    public boolean F() {
        return !(((nwa) ((jc5) this.b).b).isEmpty() && ((nwa) ((jc5) this.d).b).isEmpty() && ((nwa) ((jc5) this.c).b).isEmpty());
    }

    public pw3 G(ey3 ey3Var) {
        tx3 tx3VarC;
        qp2 qp2Var = this;
        ey3Var.getClass();
        String str = ey3Var.a;
        String strH = H(ey3Var);
        uk7 uk7Var = (uk7) qp2Var.b;
        if (!new File(strH).exists()) {
            return mw3.a;
        }
        byte[] bArrF = uk7Var.f(strH);
        boolean z = false;
        if (bArrF == null) {
            return new nw3(str.concat(" manifest: unreadable"), false);
        }
        tx3 tx3Var = null;
        try {
            tx3VarC = d1f.c(bArrF);
        } catch (DefinitionDeliveryError unused) {
            tx3VarC = null;
        }
        if (tx3VarC != null && tx3VarC.b == ey3Var) {
            tx3Var = tx3VarC;
        }
        boolean z2 = true;
        if (tx3Var == null) {
            w(ey3Var);
            return new nw3(str.concat(" manifest: schema mismatch"), true);
        }
        HashMap map = new HashMap();
        ArrayList arrayList = tx3Var.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rx3 rx3Var = (rx3) obj;
            String str2 = rx3Var.b;
            String str3 = rx3Var.a;
            String strT = qp2Var.t(str2);
            if (!new File(strT).exists()) {
                w(ey3Var);
                return new nw3(ig0.j(str, " manifest: chunk ", str3, " is missing"), z2);
            }
            byte[] bArrF2 = uk7Var.f(strT);
            if (bArrF2 == null) {
                return new nw3(ig0.j(str, " manifest: chunk ", str3, ": unreadable"), z);
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrF2);
            boolean z3 = z2;
            char[] cArr = new char[bArrDigest.length * 2];
            int length = bArrDigest.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = length;
                byte b = bArrDigest[i2];
                int i4 = i2;
                int i5 = i4 * 2;
                cArr[i5] = "0123456789abcdef".charAt((b & 255) >>> 4);
                cArr[i5 + 1] = "0123456789abcdef".charAt(b & 15);
                i2 = i4 + 1;
                length = i3;
            }
            if (!new String(cArr).equals(str2)) {
                hw4.h(new File(strT));
                w(ey3Var);
                return new nw3(ig0.j(str, " manifest: chunk ", str3, " bytes differ from its hash"), z3);
            }
            z2 = z3;
            map.put(str2, bArrF2);
            z = false;
            qp2Var = this;
        }
        return new ow3(new jw3(tx3Var, map));
    }

    public String H(ey3 ey3Var) {
        return ig0.j((String) this.c, "/", ey3Var.a, ".json");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:6:0x0018
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:590)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:82)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public java.lang.Object J(java.lang.CharSequence r9, int r10, int r11, int r12, boolean r13, defpackage.cj4 r14) {
        /*
            r8 = this;
            ej4 r0 = new ej4
            java.lang.Object r1 = r8.c
            pda r1 = (defpackage.pda) r1
            java.lang.Object r1 = r1.d
            aj7 r1 = (defpackage.aj7) r1
            r0.<init>(r1)
            int r1 = java.lang.Character.codePointAt(r9, r10)
            r2 = 0
            r3 = 1
            r4 = r2
            r5 = r3
        L15:
            r2 = r1
        L16:
            r1 = r10
        L17:
            r6 = 2
            if (r10 >= r11) goto L63
            if (r4 >= r12) goto L63
            if (r5 == 0) goto L63
            int r7 = r0.a(r2)
            if (r7 == r3) goto L53
            if (r7 == r6) goto L45
            r6 = 3
            if (r7 == r6) goto L2a
            goto L17
        L2a:
            if (r13 != 0) goto L38
            java.lang.Object r6 = r0.g
            aj7 r6 = (defpackage.aj7) r6
            qub r6 = r6.b
            boolean r6 = r8.E(r9, r1, r10, r6)
            if (r6 != 0) goto L16
        L38:
            java.lang.Object r5 = r0.g
            aj7 r5 = (defpackage.aj7) r5
            qub r5 = r5.b
            boolean r5 = r14.o(r9, r1, r10, r5)
            int r4 = r4 + 1
            goto L16
        L45:
            int r6 = java.lang.Character.charCount(r2)
            int r6 = r6 + r10
            if (r6 >= r11) goto L51
            int r10 = java.lang.Character.codePointAt(r9, r6)
            r2 = r10
        L51:
            r10 = r6
            goto L17
        L53:
            int r10 = java.lang.Character.codePointAt(r9, r1)
            int r10 = java.lang.Character.charCount(r10)
            int r10 = r10 + r1
            if (r10 >= r11) goto L16
            int r1 = java.lang.Character.codePointAt(r9, r10)
            goto L15
        L63:
            int r11 = r0.b
            if (r11 != r6) goto L94
            java.lang.Object r11 = r0.f
            aj7 r11 = (defpackage.aj7) r11
            qub r11 = r11.b
            if (r11 == 0) goto L94
            int r11 = r0.d
            if (r11 > r3) goto L79
            boolean r11 = r0.c()
            if (r11 == 0) goto L94
        L79:
            if (r4 >= r12) goto L94
            if (r5 == 0) goto L94
            if (r13 != 0) goto L8b
            java.lang.Object r11 = r0.f
            aj7 r11 = (defpackage.aj7) r11
            qub r11 = r11.b
            boolean r8 = r8.E(r9, r1, r10, r11)
            if (r8 != 0) goto L94
        L8b:
            java.lang.Object r8 = r0.f
            aj7 r8 = (defpackage.aj7) r8
            qub r8 = r8.b
            r14.o(r9, r1, r10, r8)
        L94:
            java.lang.Object r8 = r14.i()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qp2.J(java.lang.CharSequence, int, int, int, boolean, cj4):java.lang.Object");
    }

    public void K(ji jiVar) {
        lo8 lo8Var = (lo8) ((HashMap) this.b).remove(jiVar);
        lo8Var.getClass();
        cr3 cr3Var = (cr3) ((dr3) this.d).n.get(lo8Var);
        if (cr3Var != null) {
            synchronized (cr3Var) {
                cr3Var.d--;
            }
        }
    }

    public void L() {
        tx3 tx3VarC;
        uk7 uk7Var = (uk7) this.b;
        HashSet hashSet = new HashSet();
        hn4 hn4Var = ey3.f;
        x2 x2VarK = x7b.k(hn4Var, hn4Var);
        while (x2VarK.hasNext()) {
            String strH = H((ey3) x2VarK.next());
            if (new File(strH).exists()) {
                byte[] bArrF = uk7Var.f(strH);
                if (bArrF == null) {
                    return;
                }
                try {
                    tx3VarC = d1f.c(bArrF);
                } catch (DefinitionDeliveryError unused) {
                    tx3VarC = null;
                }
                if (tx3VarC != null) {
                    ArrayList arrayList = tx3VarC.d;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        hashSet.add(((rx3) obj).b);
                    }
                }
            }
        }
        for (String str : uk7Var.a(z())) {
            if (!hashSet.contains(str)) {
                hw4.h(new File(t(str)));
            }
        }
    }

    public void M(int i) {
        if (i < 0 || i > 2) {
            in3.n("Invalid value for the colorScheme argument");
        } else {
            ((Intent) this.b).putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ed  */
    public qp2 O() {
        Object a8aVar;
        byte[] bArr;
        c cVar;
        String strA;
        String strA2;
        String strA3;
        qp2 qp2Var;
        File file = (File) ((wnc) this.c).b;
        if (file.isFile()) {
            try {
                byte[] bArrK = hw4.k(file);
                int length = bArrK.length;
                c8a c8aVar = c8a.a;
                b8a b8aVar = b8a.a;
                if (length <= 12) {
                    a8aVar = c8aVar;
                } else {
                    try {
                        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                        cipher.init(2, m9d.q(), new GCMParameterSpec(128, bArrK, 0, 12));
                        byte[] bArrDoFinal = cipher.doFinal(bArrK, 12, bArrK.length - 12);
                        bArrDoFinal.getClass();
                        a8aVar = new a8a(bArrDoFinal);
                    } catch (AEADBadTagException unused) {
                        a8aVar = c8aVar;
                    } catch (GeneralSecurityException | ProviderException unused2) {
                        a8aVar = b8aVar;
                    }
                }
                if (a8aVar instanceof a8a) {
                    bArr = ((a8a) a8aVar).a;
                } else if (a8aVar.equals(b8aVar)) {
                    qp2Var = null;
                } else {
                    if (!a8aVar.equals(c8aVar)) {
                        d21.g();
                        return null;
                    }
                    bArr = null;
                }
                if (bArr != null) {
                    try {
                        b bVarE = k76.d.e(k4b.n(bArr));
                        cVar = bVarE instanceof c ? (c) bVarE : null;
                    } catch (SerializationException unused3) {
                    }
                    if (cVar == null) {
                        qp2Var = null;
                    } else {
                        Object obj = cVar.get("user_id");
                        d dVar = obj instanceof d ? (d) obj : null;
                        if (dVar == null) {
                            qp2Var = null;
                        } else {
                            if (!dVar.c()) {
                                dVar = null;
                            }
                            if (dVar == null || (strA = dVar.a()) == null) {
                                qp2Var = null;
                            } else {
                                Object obj2 = cVar.get("seed_id");
                                d dVar2 = obj2 instanceof d ? (d) obj2 : null;
                                if (dVar2 == null) {
                                    qp2Var = null;
                                } else {
                                    if (!dVar2.c()) {
                                        dVar2 = null;
                                    }
                                    if (dVar2 == null || (strA2 = dVar2.a()) == null) {
                                        qp2Var = null;
                                    } else {
                                        Object obj3 = cVar.get("key");
                                        d dVar3 = obj3 instanceof d ? (d) obj3 : null;
                                        if (dVar3 == null) {
                                            qp2Var = null;
                                        } else {
                                            if (!dVar3.c()) {
                                                dVar3 = null;
                                            }
                                            if (dVar3 == null || (strA3 = dVar3.a()) == null) {
                                                qp2Var = null;
                                            } else {
                                                try {
                                                    byte[] bArrDecode = Base64.getDecoder().decode(strA3);
                                                    bArrDecode.getClass();
                                                    qp2Var = new qp2((Object) strA, (Object) strA2, (Object) bArrDecode, false, 16);
                                                } catch (IllegalArgumentException unused4) {
                                                    qp2Var = null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    qp2Var = null;
                }
                if (qp2Var == null) {
                    file.delete();
                }
            } catch (IOException unused5) {
            }
        } else {
            qp2Var = null;
        }
        if (qp2Var == null) {
            return null;
        }
        if (!((String) qp2Var.c).equals((String) this.d)) {
            file.delete();
            return null;
        }
        if (((String) qp2Var.d).equals(((zu3) this.b).a)) {
            return qp2Var;
        }
        return null;
    }

    public void P(jw3 jw3Var, String str) throws DefinitionDeliveryError, IOException {
        new File(z()).mkdirs();
        tx3 tx3Var = jw3Var.a;
        ey3 ey3Var = tx3Var.b;
        ArrayList arrayList = tx3Var.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rx3 rx3Var = (rx3) obj;
            String strT = t(rx3Var.b);
            if (!new File(strT).exists()) {
                byte[] bArr = (byte[]) jw3Var.b.get(rx3Var.b);
                if (bArr == null) {
                    throw new DefinitionDeliveryError(by8.m("chunk ", rx3Var.a, " is not in the chunk set"));
                }
                R(bArr, strT);
            }
        }
        if (ey3Var == ey3.Account) {
            if (str == null) {
                throw new DefinitionDeliveryError("an account manifest is written with its owner");
            }
            String strB = B();
            byte[] bytes = str.getBytes(rp1.a);
            bytes.getClass();
            R(bytes, strB);
        }
        R(tx3Var.e, H(ey3Var));
        L();
    }

    public void Q(lw3 lw3Var, qw3 qw3Var) throws IOException {
        lw3Var.getClass();
        String str = (String) this.c;
        new File(str).mkdirs();
        LinkedHashMap linkedHashMapI = bb7.i(new vb8("stamp", N(qw3Var)));
        kw3 kw3Var = lw3Var.a;
        if (kw3Var != null) {
            linkedHashMapI.put("launch", new c(bb7.j(new vb8("tier", f86.c(kw3Var.a.a)), new vb8("generation", f86.c(kw3Var.b)), new vb8("unproven", f86.b(Integer.valueOf(kw3Var.c))))));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        hn4 hn4Var = ey3.f;
        x2 x2VarK = x7b.k(hn4Var, hn4Var);
        while (x2VarK.hasNext()) {
            ey3 ey3Var = (ey3) x2VarK.next();
            sx3 sx3Var = (sx3) lw3Var.b.get(ey3Var);
            if (sx3Var != null) {
                LinkedHashMap linkedHashMapI2 = bb7.i(new vb8("generation", f86.c(sx3Var.a)));
                String str2 = sx3Var.b;
                if (str2 != null) {
                    linkedHashMapI2.put("order", f86.c(str2));
                }
                linkedHashMap.put(ey3Var.a, new c(linkedHashMapI2));
            }
        }
        linkedHashMapI.put("discarded", new c(linkedHashMap));
        String strConcat = str.concat("/launch-health.json");
        byte[] bytes = new c(linkedHashMapI).toString().getBytes(rp1.a);
        bytes.getClass();
        R(bytes, strConcat);
    }

    public void R(byte[] bArr, String str) throws IOException {
        String strConcat = str.concat(".tmp");
        bArr.getClass();
        File file = new File(strConcat);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        hw4.n(file, bArr);
        if (new File(strConcat).renameTo(new File(str))) {
            return;
        }
        cp4.n(ig0.j("rename failed: ", strConcat, " -> ", str));
    }

    @Override // defpackage.wjc
    public float a() {
        le1 le1Var = ((ue1) this.b).b;
        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM;
        key.getClass();
        Object objValueOf = Float.valueOf(1.0f);
        da1 da1Var = (da1) le1Var;
        da1Var.getClass();
        Object objD = da1Var.d(key);
        if (objD != null) {
            objValueOf = objD;
        }
        Float f = (Float) objValueOf;
        float fFloatValue = f.floatValue();
        if (Math.abs(fFloatValue) >= ((double) Math.ulp(Math.abs(fFloatValue))) * 2.0d) {
            return f.floatValue();
        }
        if (sme.l(5, "CXCP")) {
            Log.w("CXCP", "Invalid max zoom ratio of " + f + " detected, defaulting to 1.0f");
        }
        return 1.0f;
    }

    @Override // defpackage.cu4
    public boolean b(bea beaVar) {
        nb1 nb1Var = new nb1();
        ou2 ou2Var = new ou2();
        le1 le1Var = (le1) this.b;
        bf bfVar = new bf(((da1) le1Var).a);
        qf1 qf1Var = (qf1) this.d;
        qd1 qd1Var = new qd1(nb1Var, ou2Var, bfVar, qf1Var, new ekc(), new nh8(qf1Var.a()), le1Var, null, null);
        wj4 wj4Var = wj4.a;
        return ((Boolean) tce.d(tj4.a, new e63(this, qd1Var.a(0, beaVar, true, null, null, wj4Var, wj4Var), (kotlin.coroutines.Continuation<Object>) null, 20))).booleanValue();
    }

    @Override // defpackage.up8
    public boolean c(Object obj) {
        if (obj instanceof ft4) {
            ((ft4) obj).d().a = true;
        }
        ((gt4) this.c).n(obj);
        return ((wp8) this.d).c(obj);
    }

    @Override // livekit.org.webrtc.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        List list = (List) this.b;
        SoftwareVideoDecoderFactory softwareVideoDecoderFactory = (SoftwareVideoDecoderFactory) this.c;
        videoCodecInfo.getClass();
        return (list.isEmpty() || !list.contains(videoCodecInfo.a)) ? ((rgc) this.d).createDecoder(videoCodecInfo) : softwareVideoDecoderFactory.createDecoder(videoCodecInfo);
    }

    @Override // livekit.org.webrtc.VideoEncoderFactory
    public VideoEncoder createEncoder(VideoCodecInfo videoCodecInfo) {
        List list = (List) this.b;
        SoftwareVideoEncoderFactory softwareVideoEncoderFactory = (SoftwareVideoEncoderFactory) this.c;
        videoCodecInfo.getClass();
        return (list.isEmpty() || !list.contains(videoCodecInfo.a)) ? ((kr9) ((cv5) this.d).b).createEncoder(videoCodecInfo) : softwareVideoEncoderFactory.createEncoder(videoCodecInfo);
    }

    @Override // defpackage.wjc
    public float d() {
        return 1.0f;
    }

    @Override // defpackage.t81
    public Object e(androidx.concurrent.futures.b bVar) {
        i6 i6Var = new i6(this, 16);
        h44 h44VarA = h44.a();
        xc9 xc9Var = bVar.c;
        if (xc9Var != null) {
            xc9Var.a(i6Var, h44VarA);
        }
        ((qh5) this.d).a.set(bVar);
        return "HandlerScheduledFuture-" + ((Callable) this.c).toString();
    }

    @Override // defpackage.bq5
    public int f() {
        ArrayList arrayList = (ArrayList) this.c;
        ByteBuffer byteBufferC = p31.c((ByteBuffer) this.b);
        ki6 ki6Var = (ki6) this.d;
        if (byteBufferC != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    int iD = ((lp5) arrayList.get(i)).d(byteBufferC, ki6Var);
                    if (iD != -1) {
                        return iD;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return -1;
    }

    @Override // defpackage.up8
    public Object g() {
        Object objG = ((wp8) this.d).g();
        if (objG == null) {
            objG = ((et4) this.b).f();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objG.getClass());
            }
        }
        if (objG instanceof ft4) {
            ((ft4) objG).d().a = false;
        }
        return objG;
    }

    @Override // livekit.org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        switch (this.a) {
            case 5:
                VideoCodecInfo[] supportedCodecs = ((rgc) this.d).getSupportedCodecs();
                supportedCodecs.getClass();
                return supportedCodecs;
            default:
                return ((cv5) this.d).getSupportedCodecs();
        }
    }

    @Override // defpackage.bq5
    public Bitmap h(BitmapFactory.Options options) {
        return BitmapFactory.decodeStream(new o31(p31.c((ByteBuffer) this.b)), null, options);
    }

    @Override // defpackage.sd9
    public dd9 i(dd9 dd9Var, g78 g78Var) {
        Drawable drawable = (Drawable) dd9Var.get();
        if (drawable instanceof BitmapDrawable) {
            return ((gr2) this.c).i(vt0.d((ut0) this.b, ((BitmapDrawable) drawable).getBitmap()), g78Var);
        }
        if (drawable instanceof wa5) {
            return ((uk7) this.d).i(dd9Var, g78Var);
        }
        return null;
    }

    @Override // defpackage.wjc
    public Rect j() {
        Rect rect = (Rect) this.c;
        return rect == null ? (Rect) this.d : rect;
    }

    @Override // defpackage.wjc
    public qu3 k(ozb ozbVar) {
        ozbVar.getClass();
        return ozbVar.h(at2.j(CaptureRequest.SCALER_CROP_REGION));
    }

    @Override // defpackage.wjc
    public qu3 m(ozb ozbVar) {
        ozbVar.getClass();
        Rect rect = (Rect) this.d;
        if (Math.abs(1.0f) < ((double) Math.ulp(Math.abs(1.0f))) * 2.0d && sme.l(5, "CXCP")) {
            Log.w("CXCP", "ZoomCompat: Invalid zoom ratio of 0.0f passed in, defaulting to 1.0f");
        }
        float fWidth = rect.width() / 1.0f;
        float fHeight = rect.height() / 1.0f;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        Rect rect2 = new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
        this.c = rect2;
        Map mapSingletonMap = Collections.singletonMap(CaptureRequest.SCALER_CROP_REGION, rect2);
        mapSingletonMap.getClass();
        return ozbVar.k(mapSingletonMap, mzb.b);
    }

    @Override // defpackage.bq5
    public ImageType n() {
        return l7d.f((ArrayList) this.c, p31.c((ByteBuffer) this.b));
    }

    public void o(yg6 yg6Var, f26 f26Var) {
        jc5 jc5Var = (jc5) this.b;
        jc5 jc5Var2 = (jc5) this.c;
        jc5 jc5Var3 = (jc5) this.d;
        int iOrdinal = f26Var.ordinal();
        if (iOrdinal == 0) {
            jc5Var.j(yg6Var);
            jc5Var3.j(yg6Var);
            return;
        }
        if (iOrdinal == 1) {
            jc5Var2.j(yg6Var);
            jc5Var3.j(yg6Var);
            return;
        }
        if (iOrdinal == 2) {
            if (yg6Var.X != null) {
                jc5Var3.j(yg6Var);
                return;
            } else {
                jc5Var.j(yg6Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            d21.g();
        } else if (yg6Var.X != null) {
            jc5Var3.j(yg6Var);
        } else {
            jc5Var2.j(yg6Var);
        }
    }

    public jw3 p(jw3 jw3Var) {
        jw3 jw3Var2;
        jw3 jw3Var3 = jw3Var;
        HashMap map = new HashMap();
        tx3 tx3Var = jw3Var3.a;
        ArrayList arrayList = tx3Var.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = ((rx3) obj).b;
            byte[] bArr = (byte[]) jw3Var3.b.get(str);
            if (bArr == null) {
                String strT = t(str);
                byte[] bArrF = ((uk7) this.b).f(strT);
                if (bArrF == null) {
                    bArr = null;
                    jw3Var2 = null;
                } else {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrF);
                    char[] cArr = new char[bArrDigest.length * 2];
                    int length = bArrDigest.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        byte b = bArrDigest[i2];
                        int i3 = i2 * 2;
                        cArr[i3] = "0123456789abcdef".charAt((b & 255) >>> 4);
                        cArr[i3 + 1] = "0123456789abcdef".charAt(b & 15);
                    }
                    jw3Var2 = null;
                    if (new String(cArr).equals(str)) {
                        bArr = bArrF;
                    } else {
                        hw4.h(new File(strT));
                        bArr = null;
                    }
                }
                if (bArr == null && (bArr = (byte[]) ((jw3) this.d).b.get(str)) == null) {
                    return jw3Var2;
                }
            }
            map.put(str, bArr);
            jw3Var3 = jw3Var;
        }
        return new jw3(tx3Var, map);
    }

    public wy0 q() {
        Intent intent = (Intent) this.b;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        Integer num = (Integer) ((jc5) this.c).b;
        Bundle bundle2 = new Bundle();
        if (num != null) {
            bundle2.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        intent.putExtras(bundle2);
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ActivityOptions activityOptionsMakeBasic = (ActivityOptions) this.d;
            if (activityOptionsMakeBasic == null) {
                activityOptionsMakeBasic = ActivityOptions.makeBasic();
                this.d = activityOptionsMakeBasic;
            }
            z4.p(activityOptionsMakeBasic);
        }
        if (i >= 36) {
            if (((ActivityOptions) this.d) == null) {
                this.d = ActivityOptions.makeBasic();
            }
            l5.e((ActivityOptions) this.d, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.d;
        return new wy0(26, intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public ue4 r() {
        me4 me4Var = (me4) this.b;
        if (me4Var == null) {
            mn5.m("Cannot build without parameters");
            return null;
        }
        ECPoint eCPoint = (ECPoint) this.c;
        if (eCPoint == null) {
            mn5.m("Cannot build without public point");
            return null;
        }
        mh4.b(eCPoint, me4Var.c.b.getCurve());
        hn1 hn1Var = ((me4) this.b).e;
        hn1 hn1Var2 = hn1.Y;
        if (hn1Var != hn1Var2 && ((Integer) this.d) == null) {
            mn5.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (hn1Var == hn1Var2 && ((Integer) this.d) != null) {
            mn5.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (hn1Var == hn1Var2) {
            k41.a(new byte[0]);
        } else if (hn1Var == hn1.X || hn1Var == hn1.g) {
            k41.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.d).intValue()).array());
        } else {
            if (hn1Var != hn1.f) {
                aw7.v(((me4) this.b).e, "Unknown EcdsaParameters.Variant: ");
                return null;
            }
            k41.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.d).intValue()).array());
        }
        return new ue4((me4) this.b, (ECPoint) this.c);
    }

    public ok5 s() throws GeneralSecurityException {
        r87 r87Var;
        k41 k41VarA;
        rk5 rk5Var = (rk5) this.b;
        if (rk5Var == null || (r87Var = (r87) this.c) == null) {
            mn5.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (rk5Var.b != ((k41) r87Var.b).a.length) {
            mn5.m("Key size mismatch");
            return null;
        }
        hn1 hn1Var = rk5Var.d;
        hn1 hn1Var2 = hn1.A1;
        if (hn1Var != hn1Var2 && ((Integer) this.d) == null) {
            mn5.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (hn1Var == hn1Var2 && ((Integer) this.d) != null) {
            mn5.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (hn1Var == hn1Var2) {
            k41VarA = k41.a(new byte[0]);
        } else if (hn1Var == hn1.z1 || hn1Var == hn1.y1) {
            k41VarA = k41.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.d).intValue()).array());
        } else {
            if (hn1Var != hn1.Z) {
                aw7.v(((rk5) this.b).d, "Unknown HmacParameters.Variant: ");
                return null;
            }
            k41VarA = k41.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.d).intValue()).array());
        }
        return new ok5((rk5) this.b, k41VarA);
    }

    public String t(String str) {
        return by8.m(z(), "/", str);
    }

    public boolean u(yg6 yg6Var) {
        return !(yg6Var.X == null) && (((nwa) ((jc5) this.b).b).contains(yg6Var) || ((nwa) ((jc5) this.c).b).contains(yg6Var));
    }

    public void w(ey3 ey3Var) {
        hw4.h(new File(H(ey3Var)));
        if (ey3Var == ey3.Account) {
            hw4.h(new File(B()));
        }
    }

    public void x(f99 f99Var, tb5 tb5Var) throws VideoFrameProcessingException, GlException {
        qp2 qp2Var = this;
        f99 f99Var2 = f99Var;
        i9 i9Var = (i9) qp2Var.c;
        float[] fArr = (float[]) i9Var.i;
        float[] fArr2 = (float[]) i9Var.h;
        float[] fArr3 = (float[]) i9Var.e;
        float[] fArr4 = (float[]) i9Var.f;
        float[] fArr5 = (float[]) i9Var.b;
        float[] fArr6 = (float[]) i9Var.c;
        float[] fArr7 = (float[]) i9Var.g;
        float[] fArr8 = (float[]) i9Var.d;
        float[] fArr9 = (float[]) i9Var.j;
        if (((z70) qp2Var.d) == null) {
            try {
                z70 z70Var = new z70((Context) qp2Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                qp2Var.d = z70Var;
                z70Var.A(new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f});
                ((z70) qp2Var.d).C("uTexTransformationMatrix", hhe.j());
            } catch (IOException e) {
                throw new VideoFrameProcessingException(e);
            }
        }
        int i = tb5Var.b;
        int i2 = tb5Var.d;
        int i3 = tb5Var.c;
        hhe.r(i, i3, i2);
        i9Var.k = new rna(i3, i2);
        hhe.g();
        z70 z70Var2 = (z70) qp2Var.d;
        z70Var2.getClass();
        GLES20.glUseProgram(z70Var2.b);
        hhe.e();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        hhe.e();
        int i5 = f99Var2.d - 1;
        while (i5 >= 0) {
            gb5 gb5Var = (gb5) f99Var2.get(i5);
            z70 z70Var3 = (z70) qp2Var.d;
            z70Var3.getClass();
            tb5 tb5Var2 = gb5Var.a;
            int i6 = i4;
            z70Var3.E(tb5Var2.a, 0, "uTexSampler");
            rna rnaVar = new rna(tb5Var2.c, tb5Var2.d);
            Matrix.setIdentityM(fArr6, 0);
            Matrix.setIdentityM(fArr5, 0);
            Matrix.setIdentityM(fArr4, 0);
            Matrix.setIdentityM(fArr8, 0);
            Matrix.setIdentityM(fArr3, 0);
            Matrix.setIdentityM(fArr7, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr, 0);
            float[] fArr10 = fArr9;
            Matrix.setIdentityM(fArr10, 0);
            Pair pair = k98.P;
            int i7 = i5;
            Matrix.translateM(fArr5, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((rna) i9Var.k).getClass();
            float f = rnaVar.a;
            rna rnaVar2 = (rna) i9Var.k;
            float f2 = f / rnaVar2.a;
            float f3 = rnaVar.b;
            float[] fArr11 = fArr5;
            Matrix.scaleM(fArr6, 0, f2, f3 / rnaVar2.b, 1.0f);
            Pair pair2 = k98.R;
            Matrix.scaleM(fArr8, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            Matrix.invertM(fArr3, 0, fArr8, 0);
            Pair pair3 = k98.Q;
            Matrix.translateM(fArr4, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            Matrix.rotateM(fArr7, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            float[] fArr12 = fArr7;
            Matrix.scaleM(fArr2, 0, f3 / f, 1.0f, 1.0f);
            Matrix.invertM(fArr, 0, fArr2, 0);
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr11, 0);
            float[] fArr13 = fArr6;
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr13, 0);
            float[] fArr14 = fArr8;
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr14, 0);
            float[] fArr15 = fArr4;
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr15, 0);
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr3, 0);
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr2, 0);
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr12, 0);
            fArr7 = fArr12;
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr, 0);
            Matrix.multiplyMM(fArr10, 0, fArr10, 0, fArr14, 0);
            z70Var3.C("uTransformationMatrix", fArr10);
            z70Var3.B("uAlphaScale", 1.0f);
            z70Var3.k();
            GLES20.glDrawArrays(5, 0, 4);
            hhe.e();
            i5 = i7 - 1;
            i4 = i6;
            fArr5 = fArr11;
            fArr6 = fArr13;
            fArr9 = fArr10;
            fArr8 = fArr14;
            fArr4 = fArr15;
            qp2Var = this;
            f99Var2 = f99Var;
        }
        GLES20.glDisable(i4);
        hhe.e();
    }

    public String z() {
        return ((String) this.c).concat("/chunks");
    }

    @Override // defpackage.bq5
    public void l() {
    }

    public /* synthetic */ qp2(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ qp2(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = i;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ qp2(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ qp2(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public qp2(String str, Map map, byte[] bArr) {
        this.a = 15;
        map.getClass();
        this.c = str;
        this.d = map;
        this.b = bArr;
    }

    public qp2(Context context) {
        this.a = 10;
        this.b = context;
        this.c = new i9(6);
    }

    public qp2(ue1 ue1Var) {
        this.a = 3;
        this.b = ue1Var;
        le1 le1Var = ue1Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
        key.getClass();
        Object objD = ((da1) le1Var).d(key);
        objD.getClass();
        this.d = (Rect) objD;
    }

    public qp2(qp2 qp2Var) {
        this.a = 21;
        this.b = Arrays.copyOf((long[]) qp2Var.b, 10);
        this.c = Arrays.copyOf((long[]) qp2Var.c, 10);
        this.d = Arrays.copyOf((long[]) qp2Var.d, 10);
    }

    public qp2(pda pdaVar, iue iueVar, dq3 dq3Var, Set set) {
        this.a = 22;
        this.b = iueVar;
        this.c = pdaVar;
        this.d = dq3Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            J(str, 0, str.length(), 1, true, new ee(str, 5));
        }
    }

    public qp2(zd0[] zd0VarArr) {
        this.a = 9;
        jma jmaVar = new jma();
        jmaVar.m = 0;
        jmaVar.o = 0;
        jmaVar.p = 0;
        byte[] bArr = m1c.b;
        jmaVar.n = bArr;
        jmaVar.q = bArr;
        mwa mwaVar = new mwa(false);
        zd0[] zd0VarArr2 = new zd0[zd0VarArr.length + 2];
        this.b = zd0VarArr2;
        System.arraycopy(zd0VarArr, 0, zd0VarArr2, 0, zd0VarArr.length);
        this.c = jmaVar;
        this.d = mwaVar;
        zd0VarArr2[zd0VarArr.length] = jmaVar;
        zd0VarArr2[zd0VarArr.length + 1] = mwaVar;
    }

    public qp2(vl4 vl4Var, cna cnaVar, hm4 hm4Var) {
        this.a = 23;
        this.d = vl4Var;
        this.c = cnaVar;
        this.b = hm4Var;
    }

    public qp2(zu3 zu3Var, wnc wncVar, String str) {
        this.a = 12;
        zu3Var.getClass();
        this.b = zu3Var;
        this.c = wncVar;
        this.d = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public qp2(int i) {
        this(21, new long[10], new long[10], new long[10]);
        this.a = i;
        switch (i) {
            case 17:
                this.b = new jc5(22);
                this.c = new jc5(22);
                this.d = new jc5(22);
                break;
            case 21:
                break;
            default:
                this.b = new Intent("android.intent.action.VIEW");
                this.c = new jc5(20, false);
                break;
        }
    }

    public qp2(dr3 dr3Var, lo8 lo8Var) {
        this.a = 11;
        this.d = dr3Var;
        this.b = new HashMap();
        this.c = lo8Var;
    }

    public qp2(sq4 sq4Var, Context context) {
        this.a = 24;
        this.d = sq4Var;
        this.b = new WeakReference(context);
        kv0 kv0Var = new kv0(this, 1);
        this.c = kv0Var;
        context.registerDeviceIdChangeListener(new rq4(sq4Var.J1.a(sq4Var.H1, null), 0), kv0Var);
    }
}
