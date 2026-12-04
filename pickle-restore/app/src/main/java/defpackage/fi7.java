package defpackage;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class fi7 {
    public static final AtomicInteger c = new AtomicInteger(((int) (System.currentTimeMillis() & 65535)) + 5000);
    public final Context a;
    public final NotificationManager b;

    public fi7(Context context) {
        this.a = context;
        this.b = (NotificationManager) context.getSystemService(NotificationManager.class);
    }

    public static String b(Bundle bundle) {
        String string = bundle.getString("pickle.room_id");
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            return string;
        }
        String string2 = bundle.getString("pickle.thread_id");
        String str = string2 != null ? string2 : "";
        if (str.length() == 0 || str.equals("social")) {
            return null;
        }
        return str;
    }

    public final void a(long j, Function1 function1) {
        Object ce9Var;
        Object ce9Var2;
        Bundle bundle;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null) {
            return;
        }
        try {
            ce9Var = notificationManager.getActiveNotifications();
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        if (ce9Var instanceof ce9) {
            ce9Var = null;
        }
        StatusBarNotification[] statusBarNotificationArr = (StatusBarNotification[]) ce9Var;
        if (statusBarNotificationArr == null) {
            return;
        }
        for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
            Bundle bundle2 = statusBarNotification.getNotification().extras;
            if (bundle2 != null && bundle2.containsKey("pickle.delivered_at") && bundle2.getLong("pickle.delivered_at") < j && ((Boolean) function1.invoke(bundle2)).booleanValue()) {
                notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
            }
        }
        try {
            ce9Var2 = notificationManager.getActiveNotifications();
        } catch (Throwable th2) {
            ce9Var2 = new ce9(th2);
        }
        StatusBarNotification[] statusBarNotificationArr2 = (StatusBarNotification[]) (ce9Var2 instanceof ce9 ? null : ce9Var2);
        if (statusBarNotificationArr2 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification2 : statusBarNotificationArr2) {
            if (!x16.d(statusBarNotification2.getTag(), "pickle.group_summary") && (bundle = statusBarNotification2.getNotification().extras) != null && bundle.containsKey("pickle.delivered_at")) {
                arrayList.add(statusBarNotification2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String group = ((StatusBarNotification) obj).getNotification().getGroup();
            if (group != null) {
                arrayList2.add(group);
            }
        }
        Set setT0 = zs2.t0(arrayList2);
        for (StatusBarNotification statusBarNotification3 : statusBarNotificationArr2) {
            if (x16.d(statusBarNotification3.getTag(), "pickle.group_summary") && !setT0.contains(statusBarNotification3.getNotification().getGroup())) {
                notificationManager.cancel(statusBarNotification3.getTag(), statusBarNotification3.getId());
            }
        }
    }

    public final PendingIntent c(String str) {
        Object ce9Var;
        try {
            ce9Var = Uri.parse(str);
        } catch (Throwable th) {
            ce9Var = new ce9(th);
        }
        if (ce9Var instanceof ce9) {
            ce9Var = null;
        }
        Uri uri = (Uri) ce9Var;
        if (uri == null || !x16.d(uri.getScheme(), "pickle")) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        Context context = this.a;
        Intent intentAddFlags = intent.setPackage(context.getPackageName()).addFlags(268435456);
        intentAddFlags.getClass();
        return PendingIntent.getActivity(context, c.incrementAndGet(), intentAddFlags, 201326592);
    }
}
