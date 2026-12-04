package defpackage;

import android.os.Build;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ hh(jj0 jj0Var, int i) {
        this.a = 6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                tq7 tq7Var = vk.f3;
                synchronized (tq7Var) {
                    try {
                        int i2 = Build.VERSION.SDK_INT;
                        Object[] objArr = tq7Var.a;
                        int i3 = tq7Var.b;
                        int i4 = 0;
                        if (i2 < 30) {
                            while (i4 < i3) {
                                vk vkVar = (vk) objArr[i4];
                                boolean showLayoutBounds = vkVar.getShowLayoutBounds();
                                Class cls = vk.c3;
                                vkVar.setShowLayoutBounds(bc5.d());
                                if (showLayoutBounds != vkVar.getShowLayoutBounds()) {
                                    vkVar.post(new fk(vkVar, 2));
                                }
                                i4++;
                            }
                        } else {
                            while (i4 < i3) {
                                vk vkVar2 = (vk) objArr[i4];
                                vkVar2.post(new fk(vkVar2, 3));
                                i4++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            default:
                return;
        }
    }

    public /* synthetic */ hh(int i, Object obj, Object obj2) {
        this.a = i;
    }

    public /* synthetic */ hh(int i) {
        this.a = i;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }
}
