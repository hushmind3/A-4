package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.util.Log;
import androidx.fragment.app.j;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.security.MessageDigest;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class wn6 implements jc9, b78, sf3, n28, dr2, r4c, Continuation, g03, qc4, OnFailureListener {
    public static final /* synthetic */ wn6 b = new wn6(16);
    public static final /* synthetic */ wn6 c = new wn6(21);
    public final /* synthetic */ int a;

    public wn6(Context context) {
        this.a = 15;
    }

    @Override // defpackage.dr2
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.n28
    public long c(xs4 xs4Var) {
        return -1L;
    }

    @Override // defpackage.qc4
    public r4 d(Context context, String str, pc4 pc4Var) {
        r4 r4Var = new r4();
        int iC = pc4Var.c(context, str, true);
        r4Var.b = iC;
        if (iC != 0) {
            r4Var.c = 1;
            return r4Var;
        }
        int iF = pc4Var.f(context, str);
        r4Var.a = iF;
        if (iF != 0) {
            r4Var.c = -1;
        }
        return r4Var;
    }

    @Override // defpackage.n28
    public e8a e() {
        return new ik0(-9223372036854775807L);
    }

    @Override // defpackage.r4c
    public void g(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // defpackage.r4c
    public void h(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // defpackage.g03
    public Object r(v7 v7Var) {
        switch (this.a) {
            case 17:
                return new tj7();
            case 18:
                return new qa9(v7Var.c(l19.a(pa9.class)));
            default:
                jq2 jq2Var = new jq2();
                di4 di4Var = new di4(3);
                ReferenceQueue referenceQueue = jq2Var.a;
                Set set = jq2Var.b;
                set.add(new xzd(jq2Var, referenceQueue, set, di4Var));
                Thread thread = new Thread(new q0e(13, referenceQueue, set), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return jq2Var;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        switch (this.a) {
            case 16:
                Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
                if (intent != null) {
                    return new CloudMessage(intent);
                }
                return null;
            default:
                return yee.a(task);
        }
    }

    public wn6(xn6 xn6Var, j jVar) {
        this.a = 0;
    }

    public /* synthetic */ wn6(int i) {
        this.a = i;
    }

    @Override // defpackage.n28
    public void f(long j) {
    }

    @Override // defpackage.b78
    public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }
}
