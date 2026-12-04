package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.b;
import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.resource.bitmap.a;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.pickle.client.R;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.zip.Adler32;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class aq5 implements bq5, t18, g6a, com.google.common.util.concurrent.FutureCallback<Object>, androidx.camera.core.impl.utils.futures.FutureCallback<Object>, xs8, wr9, dagger.internal.Factory<Object> {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public aq5(v20 v20Var, d4c d4cVar, mj7 mj7Var) {
        rk7 rk7Var;
        int i;
        int i2;
        this.a = 12;
        this.b = v20Var;
        this.c = new ArrayList();
        mj7 mj7Var2 = mj7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            rk7Var = rk7.ECI;
            i = 1;
            if (mj7Var2 == null) {
                break;
            }
            int i5 = mj7Var2.c;
            int i6 = i3 + mj7Var2.d;
            mj7 mj7Var3 = mj7Var2.e;
            int i7 = i4;
            rk7 rk7Var2 = mj7Var2.a;
            boolean z = (rk7Var2 == rk7.BYTE && mj7Var3 == null && i5 != 0) || !(mj7Var3 == null || i5 == mj7Var3.c);
            i = z ? 1 : i7;
            if (mj7Var3 == null || mj7Var3.a != rk7Var2 || z) {
                ((ArrayList) this.c).add(0, new nj7(this, rk7Var2, mj7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.c).add(0, new nj7(this, rk7Var, mj7Var2.b, mj7Var2.c, 0));
            }
            i4 = i;
            mj7Var2 = mj7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = v20Var.b;
        in4 in4Var = (in4) v20Var.e;
        if (z2) {
            nj7 nj7Var = (nj7) ((ArrayList) this.c).get(0);
            if (nj7Var != null && nj7Var.a != rk7Var && i8 != 0) {
                ((ArrayList) this.c).add(0, new nj7(this, rk7Var, 0, 0, 0));
            }
            ((ArrayList) this.c).add(((nj7) ((ArrayList) this.c).get(0)).a == rk7Var ? 1 : 0, new nj7(this, rk7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i9 = d4cVar.a;
        int i10 = 26;
        int iB = je3.B(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (iB == 0) {
            i10 = 9;
        } else if (iB != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int iV = v(d4cVar);
        while (i9 < i10 && !gk4.c(iV, d4c.c(i9), in4Var)) {
            i9++;
        }
        while (i9 > i && gk4.c(iV, d4c.c(i9 - 1), in4Var)) {
            i9--;
        }
        this.d = d4c.c(i9);
    }

    public static final aq5 A(ri9 ri9Var, gf gfVar) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) ri9Var.b;
        try {
            sk4 sk4VarZ = sk4.z(byteArrayInputStream, xr4.a());
            byteArrayInputStream.close();
            if (sk4VarZ.x().size() == 0) {
                mn5.m("empty keyset");
                return null;
            }
            try {
                ce6 ce6VarE = ce6.E(gfVar.b(sk4VarZ.x().i(), bArr), xr4.a());
                if (ce6VarE.z() > 0) {
                    return m(ce6VarE);
                }
                throw new GeneralSecurityException("empty keyset");
            } catch (InvalidProtocolBufferException unused) {
                mn5.m("invalid keyset, corrupted key material");
                return null;
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static int B(aq5 aq5Var, int i, int i2, byte[] bArr, int i3, int i4) {
        int[] iArr = (int[]) aq5Var.d;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2 && i6 < i3) {
            byte b = bArr[i6];
            int i7 = b & 15;
            i6++;
            int i8 = (b & 255) >> 4;
            if (i4 == 2) {
                if (i7 < 15) {
                    iArr[i + i5] = 2 - (i7 - (((i7 * 205) >> 10) * 5));
                    i5++;
                }
                if (i8 < 15 && i5 < i2) {
                    iArr[i + i5] = 2 - (i8 - (((i8 * 205) >> 10) * 5));
                    i5++;
                }
            } else if (i4 == 4) {
                if (i7 < 9) {
                    iArr[i + i5] = 4 - i7;
                    i5++;
                }
                if (i8 < 9 && i5 < i2) {
                    iArr[i + i5] = 4 - i8;
                    i5++;
                }
            }
        }
        return i5;
    }

    public static int C(aq5 aq5Var, int i, int i2, byte[] bArr, int i3) {
        int[] iArr = (int[]) aq5Var.d;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = i5 + 3;
            if (i6 > i3) {
                break;
            }
            int i7 = (((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255)) & 8388607;
            if (i7 < 8380417) {
                iArr[i + i4] = i7;
                i4++;
            }
            i5 = i6;
        }
        return i4;
    }

    public static byte[] c(BigInteger bigInteger) {
        List listM;
        byte[] byteArray = bigInteger.toByteArray();
        byteArray.getClass();
        int length = byteArray.length;
        if (32 >= length) {
            listM = kotlin.collections.ArraysKt.toList(byteArray);
        } else {
            ArrayList arrayList = new ArrayList(32);
            for (int i = length - 32; i < length; i++) {
                arrayList.add(Byte.valueOf(byteArray[i]));
            }
            listM = arrayList;
        }
        byte[] bArrJ0 = zs2.j0(listM);
        return kotlin.collections.ArraysKt.plus(new byte[32 - bArrJ0.length], bArrJ0);
    }

    public static final aq5 m(ce6 ce6Var) throws GeneralSecurityException {
        if (ce6Var.z() <= 0) {
            mn5.m("empty keyset");
            return null;
        }
        ArrayList arrayList = new ArrayList(ce6Var.z());
        for (be6 be6Var : ce6Var.A()) {
            be6Var.getClass();
            try {
                try {
                    cee ceeVarA = fr7.b.a(tx8.a(be6Var.x().z(), be6Var.x().A(), be6Var.x().y(), be6Var.z(), be6Var.z() == t88.RAW ? null : Integer.valueOf(be6Var.y())));
                    int iOrdinal = be6Var.A().ordinal();
                    if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new de6(ceeVarA));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            } catch (GeneralSecurityException e) {
                throw new TinkBugException("Creating a protokey serialization failed", e);
            }
        }
        return new aq5(ce6Var, Collections.unmodifiableList(arrayList));
    }

    public void D(l16 l16Var) {
        l16 l16Var2 = l16Var.h;
        l16 l16Var3 = l16Var2.g;
        l16Var.h = l16Var3;
        l16 l16Var4 = (l16) this.d;
        if (l16Var3 != l16Var4) {
            l16Var3.i = l16Var;
        }
        l16Var2.i = l16Var.i;
        l16 l16Var5 = l16Var.i;
        if (l16Var5 == l16Var4) {
            this.b = l16Var2;
        } else if (l16Var5.g == l16Var) {
            l16Var5.g = l16Var2;
        } else {
            l16Var5.h = l16Var2;
        }
        l16Var2.g = l16Var;
        l16Var.i = l16Var2;
        I(l16Var);
    }

    public void E(l16 l16Var) {
        l16 l16Var2 = l16Var.g;
        l16 l16Var3 = l16Var2.h;
        l16Var.g = l16Var3;
        l16 l16Var4 = (l16) this.d;
        if (l16Var3 != l16Var4) {
            l16Var3.i = l16Var;
        }
        l16Var2.i = l16Var.i;
        l16 l16Var5 = l16Var.i;
        if (l16Var5 == l16Var4) {
            this.b = l16Var2;
        } else if (l16Var5.h == l16Var) {
            l16Var5.h = l16Var2;
        } else {
            l16Var5.g = l16Var2;
        }
        l16Var2.h = l16Var;
        l16Var.i = l16Var2;
        I(l16Var);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0110  */
    /* JADX WARN: Code duplicated, block: B:30:0x0116  */
    /* JADX WARN: Code duplicated, block: B:33:0x0122  */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Code duplicated, block: B:42:0x017f  */
    public void F(lj0 lj0Var, int i, boolean z) {
        long j;
        JobInfo.Builder builder;
        Set set;
        boolean z2;
        PersistableBundle persistableBundle;
        Object[] objArr;
        String strConcat;
        go9 go9Var = (go9) this.b;
        Context context = (Context) this.d;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = lj0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ut8 ut8Var = lj0Var.c;
        adler32.update(byteBufferAllocate.putInt(yt8.a(ut8Var)).array());
        byte[] bArr = lj0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    wme.c("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", lj0Var);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = go9Var.a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(yt8.a(ut8Var))});
        try {
            long jValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            Long l = jValueOf;
            long jLongValue = l.longValue();
            if (z) {
                j = jLongValue;
                boolean z3 = ((Boolean) go9Var.f(new co9(go9Var, lj0Var, 0))).booleanValue();
                ui0 ui0Var = (ui0) this.c;
                builder = new JobInfo.Builder(value, componentName);
                ut8 ut8Var2 = lj0Var.c;
                boolean z4 = z3;
                long j2 = j;
                builder.setMinimumLatency(ui0Var.a(ut8Var2, j2, i, z4));
                set = ((vi0) ui0Var.b.get(ut8Var2)).c;
                if (set.contains(rt9.a)) {
                    builder.setRequiredNetworkType(2);
                    z2 = true;
                } else {
                    z2 = true;
                    builder.setRequiredNetworkType(1);
                }
                if (set.contains(rt9.c)) {
                    builder.setRequiresCharging(z2);
                }
                if (set.contains(rt9.b)) {
                    builder.setRequiresDeviceIdle(z2);
                }
                persistableBundle = new PersistableBundle();
                persistableBundle.putInt("attemptNumber", i);
                persistableBundle.putString("backendName", str);
                persistableBundle.putInt("priority", yt8.a(ut8Var));
                if (bArr != null) {
                    persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
                }
                builder.setExtras(persistableBundle);
                objArr = new Object[]{lj0Var, Integer.valueOf(value), Long.valueOf(((ui0) this.c).a(lj0Var.c, j2, i, z4)), l, Integer.valueOf(i)};
                strConcat = "TRuntime.".concat("JobInfoScheduler");
                if (Log.isLoggable(strConcat, 3)) {
                    Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
                }
                jobScheduler.schedule(builder.build());
            }
            j = jLongValue;
            ui0 ui0Var2 = (ui0) this.c;
            builder = new JobInfo.Builder(value, componentName);
            ut8 ut8Var3 = lj0Var.c;
            boolean z5 = z3;
            long j3 = j;
            builder.setMinimumLatency(ui0Var2.a(ut8Var3, j3, i, z5));
            set = ((vi0) ui0Var2.b.get(ut8Var3)).c;
            if (set.contains(rt9.a)) {
                builder.setRequiredNetworkType(2);
                z2 = true;
            } else {
                z2 = true;
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(rt9.c)) {
                builder.setRequiresCharging(z2);
            }
            if (set.contains(rt9.b)) {
                builder.setRequiresDeviceIdle(z2);
            }
            persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", yt8.a(ut8Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            objArr = new Object[]{lj0Var, Integer.valueOf(value), Long.valueOf(((ui0) this.c).a(lj0Var.c, j3, i, z5)), l, Integer.valueOf(i)};
            strConcat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(strConcat, 3)) {
                Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void H() {
        dr7 dr7Var = (dr7) this.d;
        String str = (String) this.b;
        List list = (List) dr7Var.k(str);
        if (list != null) {
            list.remove((kotlin.jvm.functions.Function0<Object>) this.c);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        dr7Var.m(str, list);
    }

    public void I(l16 l16Var) {
        while (l16Var != ((l16) this.d)) {
            l16Var.e = Math.min(l16Var.a, Math.min(l16Var.g.e, l16Var.h.e));
            l16Var.f = Math.max(l16Var.b, Math.max(l16Var.g.f, l16Var.h.f));
            l16Var = l16Var.i;
        }
    }

    @Override // defpackage.g6a
    public void a(yc8 yc8Var) {
        long jD;
        long j;
        ((qnb) this.b).getClass();
        String str = m1c.a;
        qnb qnbVar = (qnb) this.b;
        synchronized (qnbVar) {
            try {
                long j2 = qnbVar.c;
                jD = j2 != -9223372036854775807L ? j2 + qnbVar.b : qnbVar.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        qnb qnbVar2 = (qnb) this.b;
        synchronized (qnbVar2) {
            j = qnbVar2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        b bVar = (b) this.d;
        if (j != bVar.u) {
            u35 u35VarA = bVar.a();
            u35VarA.t = j;
            b bVar2 = new b(u35VarA);
            this.d = bVar2;
            ((lqb) this.c).g(bVar2);
        }
        int iA = yc8Var.a();
        ((lqb) this.c).e(iA, yc8Var);
        ((lqb) this.c).a(jD, 1, iA, 0, null);
    }

    @Override // defpackage.xs8
    public byte[] b(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] bArrE;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!x7b.b(1)) {
            mn5.m("Can not use AES-CMAC in FIPS-mode.");
            return null;
        }
        Cipher cipher = (Cipher) xl4.b.a.C("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.d);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrE = wde.e((iMax - 1) * 16, 0, 16, bArr, (byte[]) this.b);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                in3.n("x must be smaller than a block.");
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            byte[] bArr2 = (byte[]) this.c;
            if (bArrCopyOf.length != bArr2.length) {
                in3.n("The lengths of x and y should match.");
                return null;
            }
            bArrE = wde.e(0, 0, bArrCopyOf.length, bArrCopyOf, bArr2);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i2 = 0; i2 < iMax - 1; i2++) {
            bArrDoFinal = cipher.doFinal(wde.e(0, i2 * 16, 16, bArrDoFinal, bArr));
        }
        if (bArrE.length == bArrDoFinal.length) {
            return Arrays.copyOf(cipher.doFinal(wde.e(0, 0, bArrE.length, bArrE, bArrDoFinal)), i);
        }
        in3.n("The lengths of x and y should match.");
        return null;
    }

    @Override // defpackage.g6a
    public void d(qnb qnbVar, ys4 ys4Var, bm9 bm9Var) {
        this.b = qnbVar;
        bm9Var.a();
        bm9Var.b();
        lqb lqbVarV = ys4Var.v(bm9Var.c, 5);
        this.c = lqbVarV;
        lqbVarV.g((b) this.d);
    }

    @Override // defpackage.t18
    public void e(Executor executor, s18 s18Var) {
        synchronized (((HashMap) this.b)) {
            boolean zIsEmpty = ((HashMap) this.b).isEmpty();
            ((HashMap) this.b).put(s18Var, executor);
            if (zIsEmpty) {
                ((rh5) g87.b()).execute(new yr6(this, 1));
            } else {
                executor.execute(new ps3(28, this, s18Var));
            }
        }
    }

    @Override // defpackage.bq5
    public int f() throws Throwable {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                a aVar = (a) ((cv5) this.d).b;
                aVar.reset();
                return l7d.c(arrayList, aVar, (ki6) this.b);
            default:
                ArrayList arrayList2 = (ArrayList) this.c;
                com.bumptech.glide.load.data.a aVar2 = (com.bumptech.glide.load.data.a) this.d;
                ki6 ki6Var = (ki6) this.b;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    lp5 lp5Var = (lp5) arrayList2.get(i);
                    a aVar3 = null;
                    try {
                        a aVar4 = new a(new FileInputStream(aVar2.a().getFileDescriptor()), ki6Var);
                        try {
                            int iB = lp5Var.b(aVar4, ki6Var);
                            aVar4.c();
                            aVar2.a();
                            if (iB != -1) {
                                return iB;
                            }
                        } catch (Throwable th) {
                            th = th;
                            aVar3 = aVar4;
                            if (aVar3 != null) {
                                aVar3.c();
                            }
                            aVar2.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return -1;
        }
    }

    public boolean g() {
        Object ce9Var;
        AudioManager audioManager = (AudioManager) this.d;
        int streamVolume = audioManager.getStreamVolume(0);
        try {
            ce9Var = Integer.valueOf(audioManager.getStreamMinVolume(0));
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        if (ce9Var instanceof ce9) {
            ce9Var = 0;
        }
        return streamVolume <= ((Number) ce9Var).intValue();
    }

    @Override // defpackage.my8
    public Object get() {
        return new aq5(7, (Context) ((dagger.internal.Factory<Object>) this.d).get(), (go9) ((dagger.internal.Factory<Object>) this.b).get(), (ui0) ((g76) this.c).get());
    }

    @Override // defpackage.bq5
    public Bitmap h(BitmapFactory.Options options) {
        switch (this.a) {
            case 0:
                a aVar = (a) ((cv5) this.d).b;
                aVar.reset();
                return BitmapFactory.decodeStream(aVar, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.a) this.d).a().getFileDescriptor(), null, options);
        }
    }

    @Override // defpackage.t18
    public void i(s18 s18Var) {
        synchronized (((HashMap) this.b)) {
            ((HashMap) this.b).remove(s18Var);
            if (((HashMap) this.b).isEmpty()) {
                ((rh5) g87.b()).execute(new yr6(this, 0));
            }
        }
    }

    public j16 j(float f, float f2) {
        l16 l16Var = (l16) this.b;
        l16 l16Var2 = (l16) this.d;
        if (l16Var != l16Var2 && l16Var != l16Var2) {
            ArrayList arrayList = (ArrayList) this.c;
            arrayList.add(l16Var);
            while (arrayList.size() > 0) {
                l16 l16Var3 = (l16) arrayList.remove(arrayList.size() - 1);
                if (l16Var3.a <= f2 && l16Var3.b >= f) {
                    return l16Var3;
                }
                l16 l16Var4 = l16Var3.g;
                if (l16Var4 != l16Var2 && l16Var4.f >= f) {
                    arrayList.add(l16Var4);
                }
                l16 l16Var5 = l16Var3.h;
                if (l16Var5 != l16Var2 && l16Var5.e <= f2) {
                    arrayList.add(l16Var5);
                }
            }
            arrayList.clear();
        }
        return bke.a;
    }

    @Override // defpackage.f85
    public void onFailure(Throwable th) {
        switch (this.a) {
            case 20:
                ((View) this.d).setVisibility(8);
                break;
            default:
                ((ps8) this.b).e = null;
                ArrayList arrayList = (ArrayList) this.c;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((de1) ((ae1) this.d)).I((ob1) obj);
                    }
                    arrayList.clear();
                }
                break;
        }
    }

    @Override // defpackage.bq5
    public void l() {
        switch (this.a) {
            case 0:
                a aVar = (a) ((cv5) this.d).b;
                synchronized (aVar) {
                    aVar.c = aVar.a.length;
                }
                return;
            default:
                return;
        }
    }

    @Override // defpackage.bq5
    public ImageType n() throws Throwable {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                a aVar = (a) ((cv5) this.d).b;
                aVar.reset();
                return l7d.e(arrayList, aVar, (ki6) this.b);
            default:
                ArrayList arrayList2 = (ArrayList) this.c;
                com.bumptech.glide.load.data.a aVar2 = (com.bumptech.glide.load.data.a) this.d;
                ki6 ki6Var = (ki6) this.b;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    lp5 lp5Var = (lp5) arrayList2.get(i);
                    a aVar3 = null;
                    try {
                        a aVar4 = new a(new FileInputStream(aVar2.a().getFileDescriptor()), ki6Var);
                        try {
                            ImageType imageHeaderParser$ImageTypeC = lp5Var.c(aVar4);
                            aVar4.c();
                            aVar2.a();
                            if (imageHeaderParser$ImageTypeC != ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeC;
                            }
                        } catch (Throwable th) {
                            th = th;
                            aVar3 = aVar4;
                            if (aVar3 != null) {
                                aVar3.c();
                            }
                            aVar2.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageType.UNKNOWN;
        }
    }

    public int o() {
        if (r().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((id7) zs2.H(r().a)).a) - ((long) r().h);
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    @Override // defpackage.f85
    public void onSuccess(Object obj) {
        switch (this.a) {
            case 20:
                View view = (View) obj;
                ViewGroup viewGroup = (ViewGroup) this.b;
                View view2 = (View) this.d;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    in3.j("The media route button placeholder missing layout params.");
                } else {
                    view.setId(R.id.exo_media_route_button_placeholder);
                    view.setLayoutParams(layoutParams);
                    int iIndexOfChild = viewGroup.indexOfChild(view2);
                    viewGroup.removeView(view2);
                    viewGroup.addView(view, iIndexOfChild);
                    view.setVisibility(0);
                    ((fo8) this.c).a.h(view, true);
                }
                break;
            default:
                ((ps8) this.b).e = null;
                break;
        }
    }

    public boolean p() {
        return !r().a.isEmpty();
    }

    public int q() {
        if (r().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((id7) zs2.Q(r().a)).a) + ((long) r().h);
        long jW = ((long) w()) - 1;
        if (j > jW) {
            j = jW;
        }
        return (int) j;
    }

    public fb8 r() {
        fb8 fb8Var = (fb8) this.b;
        if (fb8Var != null) {
            return fb8Var;
        }
        x16.j("layoutInfo");
        throw null;
    }

    public int s() {
        if (r().a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((id7) zs2.Q(r().a)).j + r().b) + r().c) - r().g);
    }

    public int t() {
        if (r().a.isEmpty()) {
            return 0;
        }
        int i = ((id7) zs2.H(r().a)).j + (-r().f);
        return Math.abs(i <= 0 ? i : 0);
    }

    public String toString() {
        int i = 0;
        switch (this.a) {
            case 8:
                return j1c.a((ce6) this.d).toString();
            case 12:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                nj7 nj7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    nj7 nj7Var2 = (nj7) obj;
                    if (nj7Var != null) {
                        sb.append(",");
                    }
                    sb.append(nj7Var2.toString());
                    nj7Var = nj7Var2;
                }
                return sb.toString();
            case 15:
                String str = (String) this.c;
                String str2 = (String) this.b;
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.d;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb2.append(" action=");
                    sb2.append(str2);
                }
                if (str != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str);
                }
                sb2.append(" }");
                return sb2.toString();
            case 21:
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("[");
                while (i < iArr.length) {
                    sb3.append(iArr[i]);
                    if (i != iArr.length - 1) {
                        sb3.append(", ");
                    }
                    i++;
                }
                sb3.append("]");
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public List u(byte[] bArr) {
        List list = (List) ((ConcurrentMap) this.d).get(new rt8(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public int v(d4c d4cVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            nj7 nj7Var = (nj7) obj;
            int i3 = nj7Var.d;
            rk7 rk7Var = nj7Var.a;
            int iA = rk7Var.a(d4cVar);
            int iQ = iA + 4;
            int iOrdinal = rk7Var.ordinal();
            int i4 = 4;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    iQ = xf6.q(i3, 2, 11, iQ) + (i3 % 2 != 1 ? 0 : 6);
                } else if (iOrdinal == 4) {
                    iQ += nj7Var.a() * 8;
                } else if (iOrdinal == 5) {
                    iQ = iA + 12;
                } else if (iOrdinal == 6) {
                    iQ += i3 * 13;
                }
            } else {
                int iQ2 = xf6.q(i3, 3, 10, iQ);
                int i5 = i3 % 3;
                if (i5 != 1) {
                    i4 = i5 == 2 ? 7 : 0;
                }
                iQ = iQ2 + i4;
            }
            i += iQ;
        }
        return i;
    }

    public int w() {
        return ((Number) ((kl1) this.d).invoke()).intValue();
    }

    public String x(v96 v96Var, String str) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        java.util.Base64.Decoder decoder = java.util.Base64.getDecoder();
        v96 v96VarH = v96Var.h("public_key");
        String strE = v96VarH != null ? v96VarH.e() : null;
        if (strE == null) {
            in3.n("Required value was null.");
            return null;
        }
        byte[] bArrDecode = decoder.decode(strE);
        if (bArrDecode.length != 65 || bArrDecode[0] != 4) {
            in3.n("Failed requirement.");
            return null;
        }
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, kotlin.collections.ArraysKt.copyOfRange(bArrDecode, 1, 33)), new BigInteger(1, kotlin.collections.ArraysKt.copyOfRange(bArrDecode, 33, 65))), ((ECPublicKey) this.b).getParams()));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(((KeyPair) this.d).getPrivate());
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        byte[] bArrO = k4b.o("pickle-room-key-v1\n".concat(str));
        bArrGenerateSecret.getClass();
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(new byte[32], "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArrGenerateSecret);
        bArrDoFinal.getClass();
        byte[] bArrJ = kotlin.collections.ArraysKt.plus(bArrO, new byte[]{1});
        Mac mac2 = Mac.getInstance("HmacSHA256");
        mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
        byte[] bArrDoFinal2 = mac2.doFinal(bArrJ);
        bArrDoFinal2.getClass();
        java.util.Base64.Decoder decoder2 = java.util.Base64.getDecoder();
        v96 v96VarH2 = v96Var.h("sealed");
        String strE2 = v96VarH2 != null ? v96VarH2.e() : null;
        if (strE2 == null) {
            in3.n("Required value was null.");
            return null;
        }
        byte[] bArrDecode2 = decoder2.decode(strE2);
        if (bArrDecode2.length < 28) {
            in3.n("Failed requirement.");
            return null;
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArrDoFinal2, "AES"), new GCMParameterSpec(128, kotlin.collections.ArraysKt.copyOfRange(bArrDecode2, 0, 12)));
        cipher.updateAAD(bArrO);
        byte[] bArrDoFinal3 = cipher.doFinal(kotlin.collections.ArraysKt.copyOfRange(bArrDecode2, 12, bArrDecode2.length));
        bArrDoFinal3.getClass();
        String strN = k4b.n(bArrDoFinal3);
        if (strN.length() == 64) {
            return strN;
        }
        in3.n("Failed requirement.");
        return null;
    }

    public void y(byte[] bArr, int i) {
        int[] iArr = (int[]) this.d;
        int i2 = ((y67) this.b).d;
        byte[] bArr2 = new byte[8];
        if (i2 != 2) {
            if (i2 != 4) {
                cp4.h("Eta needs to be 2 or 4!");
                return;
            }
            for (int i3 = 0; i3 < 128; i3++) {
                int i4 = i3 * 2;
                byte b = (byte) (i2 - iArr[i4]);
                bArr2[0] = b;
                byte b2 = (byte) (i2 - iArr[i4 + 1]);
                bArr2[1] = b2;
                bArr[i + i3] = (byte) ((b2 << 4) | b);
            }
            return;
        }
        for (int i5 = 0; i5 < 32; i5++) {
            int i6 = i5 * 8;
            byte b3 = (byte) (i2 - iArr[i6]);
            bArr2[0] = b3;
            byte b4 = (byte) (i2 - iArr[i6 + 1]);
            bArr2[1] = b4;
            byte b5 = (byte) (i2 - iArr[i6 + 2]);
            bArr2[2] = b5;
            bArr2[3] = (byte) (i2 - iArr[i6 + 3]);
            bArr2[4] = (byte) (i2 - iArr[i6 + 4]);
            bArr2[5] = (byte) (i2 - iArr[i6 + 5]);
            bArr2[6] = (byte) (i2 - iArr[i6 + 6]);
            bArr2[7] = (byte) (i2 - iArr[i6 + 7]);
            int i7 = (i5 * 3) + i;
            bArr[i7] = (byte) (b3 | (b4 << 3) | (b5 << 6));
            bArr[i7 + 1] = (byte) ((bArr2[2] >> 2) | (bArr2[3] << 1) | (bArr2[4] << 4) | (bArr2[5] << 7));
            bArr[i7 + 2] = (byte) ((bArr2[5] >> 1) | (bArr2[6] << 2) | (bArr2[7] << 5));
        }
    }

    public void z(byte[] bArr, int i) {
        int[] iArr = (int[]) this.d;
        int i2 = ((y67) this.b).d;
        int i3 = 0;
        if (i2 != 2) {
            if (i2 == 4) {
                while (i3 < 128) {
                    int i4 = i3 * 2;
                    byte b = bArr[i + i3];
                    iArr[i4] = b & 15;
                    int i5 = i4 + 1;
                    iArr[i5] = (b & 255) >> 4;
                    iArr[i4] = i2 - iArr[i4];
                    iArr[i5] = i2 - iArr[i5];
                    i3++;
                }
                return;
            }
            return;
        }
        while (i3 < 32) {
            int i6 = (i3 * 3) + i;
            int i7 = i3 * 8;
            byte b2 = bArr[i6];
            iArr[i7] = b2 & 7;
            int i8 = i7 + 1;
            int i9 = b2 & 255;
            iArr[i8] = (i9 >> 3) & 7;
            int i10 = i7 + 2;
            int i11 = bArr[i6 + 1] & 255;
            iArr[i10] = (i9 >> 6) | ((i11 << 2) & 7);
            int i12 = i7 + 3;
            iArr[i12] = (i11 >> 1) & 7;
            int i13 = i7 + 4;
            iArr[i13] = (i11 >> 4) & 7;
            int i14 = i7 + 5;
            int i15 = bArr[i6 + 2] & 255;
            iArr[i14] = (i11 >> 7) | ((i15 << 1) & 7);
            int i16 = i7 + 6;
            iArr[i16] = (i15 >> 2) & 7;
            int i17 = i7 + 7;
            iArr[i17] = (i15 >> 5) & 7;
            iArr[i7] = i2 - iArr[i7];
            iArr[i8] = i2 - iArr[i8];
            iArr[i10] = i2 - iArr[i10];
            iArr[i12] = i2 - iArr[i12];
            iArr[i13] = i2 - iArr[i13];
            iArr[i14] = i2 - iArr[i14];
            iArr[i16] = i2 - iArr[i16];
            iArr[i17] = i2 - iArr[i17];
            i3++;
        }
    }

    private final void G() {
    }

    public aq5(y67 y67Var) {
        this.a = 21;
        this.d = new int[256];
        this.b = y67Var;
        this.c = (kr9) y67Var.g;
    }

    public aq5(Context context) {
        this.a = 17;
        Object systemService = context.getSystemService((Class<Object>) AudioManager.class);
        systemService.getClass();
        this.d = (AudioManager) systemService;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Boolean.valueOf(g()));
        this.b = v0bVarA;
        this.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0bVarA);
        xw xwVar = new xw(this, 3);
        IntentFilter intentFilter = new IntentFilter("android.media.VOLUME_CHANGED_ACTION");
        if (Build.VERSION.SDK_INT >= 33) {
            context.getApplicationContext().registerReceiver(xwVar, intentFilter, 4);
        } else {
            context.getApplicationContext().registerReceiver(xwVar, intentFilter);
        }
    }

    public aq5(d69 d69Var) {
        this.a = 16;
        this.d = new p80(0);
        this.b = new v7(2);
        this.c = new jl6(7, this, d69Var);
    }

    public aq5(String str) {
        this.a = 19;
        u35 u35Var = new u35();
        u35Var.n = ij7.l("video/mp2t");
        u35Var.o = ij7.l(str);
        this.d = new b(u35Var);
    }

    public aq5(sb7 sb7Var, View view) {
        Object tb7Var;
        this.a = 11;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            tb7Var = new vb7();
        } else {
            tb7Var = i >= 33 ? new tb7() : null;
        }
        this.d = tb7Var;
        this.b = sb7Var;
        this.c = view;
    }

    public aq5(Intent intent) {
        this.a = 15;
        Uri data = intent.getData();
        String action = intent.getAction();
        String type = intent.getType();
        this.d = data;
        this.b = action;
        this.c = type;
    }

    public aq5(byte[] bArr) throws GeneralSecurityException {
        this.a = 24;
        m2c.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.d = secretKeySpec;
        if (x7b.b(1)) {
            Cipher cipher = (Cipher) xl4.b.a.C("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] bArrC = ui1.c(cipher.doFinal(new byte[16]));
            this.b = bArrC;
            this.c = ui1.c(bArrC);
            return;
        }
        mn5.m("Can not use AES-CMAC in FIPS-mode.");
        throw null;
    }

    public aq5(View view) {
        this.a = 2;
        this.d = view;
        this.b = ohe.a(tl6.b, new mo(this, 15));
        this.c = new e96(view);
    }

    public aq5(kl1 kl1Var) {
        this.a = 18;
        this.d = kl1Var;
    }

    public aq5(int i) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        this.a = i;
        switch (i) {
            case 9:
                this.d = new gq7();
                this.b = new HashMap();
                break;
            case 14:
                break;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                long[] jArr = kt9.a;
                this.d = new dr7();
                break;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
                keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                keyPairGenerateKeyPair.getClass();
                this.d = keyPairGenerateKeyPair;
                PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
                publicKey.getClass();
                ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                this.b = eCPublicKey;
                java.util.Base64.Encoder encoder = java.util.Base64.getEncoder();
                BigInteger affineX = eCPublicKey.getW().getAffineX();
                affineX.getClass();
                byte[] bArrJ = kotlin.collections.ArraysKt.plus(new byte[]{4}, c(affineX));
                BigInteger affineY = eCPublicKey.getW().getAffineY();
                affineY.getClass();
                String strEncodeToString = encoder.encodeToString(kotlin.collections.ArraysKt.plus(bArrJ, c(affineY)));
                strEncodeToString.getClass();
                this.c = strEncodeToString;
                break;
            default:
                l16 l16Var = new l16(this, Float.MAX_VALUE, Float.MIN_VALUE, null, 1);
                this.d = l16Var;
                this.b = l16Var;
                this.c = new ArrayList();
                break;
        }
    }

    public aq5(ps8 ps8Var, ArrayList arrayList, ae1 ae1Var) {
        this.a = 23;
        this.b = ps8Var;
        this.c = arrayList;
        this.d = ae1Var;
    }

    public aq5(db7 db7Var, ArrayList arrayList, ki6 ki6Var) {
        this.a = 0;
        n4f.d(ki6Var, "Argument must not be null");
        this.b = ki6Var;
        this.c = arrayList;
        this.d = new cv5(db7Var, ki6Var);
    }

    public aq5(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, ki6 ki6Var) {
        this.a = 1;
        n4f.d(ki6Var, "Argument must not be null");
        this.b = ki6Var;
        this.c = arrayList;
        this.d = new com.bumptech.glide.load.data.a(parcelFileDescriptor);
    }

    public aq5(ConcurrentMap concurrentMap, qt8 qt8Var, jl7 jl7Var, Class cls) {
        this.a = 25;
        this.d = concurrentMap;
        this.b = qt8Var;
        this.c = jl7Var;
    }

    public /* synthetic */ aq5(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public aq5(ce6 ce6Var, List list) {
        this.a = 8;
        this.d = ce6Var;
        this.b = list;
        this.c = jl7.b;
    }

    public aq5(fo8 fo8Var, View view, ViewGroup viewGroup) {
        this.a = 20;
        this.c = fo8Var;
        this.d = view;
        this.b = viewGroup;
    }
}
