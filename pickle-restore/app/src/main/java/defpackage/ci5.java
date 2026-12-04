package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ci5 {
    public final View a;
    public final Vibrator b;

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public ci5(Context context, View view) {
        Vibrator defaultVibrator;
        context.getClass();
        this.a = view;
        Vibrator vibrator = null;
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService = context.getSystemService("vibrator_manager");
            VibratorManager vibratorManagerJ = mb3.w(systemService) ? mb3.j(systemService) : null;
            if (vibratorManagerJ != null) {
                defaultVibrator = vibratorManagerJ.getDefaultVibrator();
            } else {
                defaultVibrator = null;
            }
        } else {
            Object systemService2 = context.getSystemService("vibrator");
            if (systemService2 instanceof Vibrator) {
                defaultVibrator = (Vibrator) systemService2;
            } else {
                defaultVibrator = null;
            }
        }
        if (defaultVibrator != null && defaultVibrator.hasVibrator()) {
            vibrator = defaultVibrator;
        }
        this.b = vibrator;
    }

    public static vb8 c(long j, double d, double d2) {
        if (j <= 0) {
            vj4 vj4Var = vj4.a;
            return new vb8(vj4Var, vj4Var);
        }
        long j2 = j / 8;
        if (j2 < 1) {
            j2 = 1;
        }
        ArrayList arrayList = new ArrayList(8);
        for (int i = 0; i < 8; i++) {
            arrayList.add(Double.valueOf((((((double) i) + 0.5d) * (d2 - d)) / 8.0d) + d));
        }
        ArrayList arrayList2 = new ArrayList(8);
        for (int i2 = 0; i2 < 8; i2++) {
            arrayList2.add(Long.valueOf(j2));
        }
        return new vb8(arrayList2, arrayList);
    }

    public final void a(double d, String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode == -2024947238 ? !str.equals("rigid_impact") : !(iHashCode == 1123172495 ? str.equals("light_impact") : iHashCode == 1263357264 && str.equals("medium_impact"))) {
            b(str);
            return;
        }
        Vibrator vibrator = this.b;
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(VibrationEffect.createOneShot(10L, h6f.c((int) (h6f.a(d, 0.0d, 1.0d) * 255.0d), 1, 255)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(String str) {
        om0 om0Var;
        str.getClass();
        switch (str.hashCode()) {
            case -2024947238:
                if (!str.equals("rigid_impact")) {
                    om0Var = null;
                } else {
                    om0Var = new om0(0, 5);
                }
                break;
            case -1715965556:
                if (!str.equals("selection")) {
                    om0Var = null;
                } else {
                    om0Var = new om0(4, 2);
                }
                break;
            case -1148842073:
                if (!str.equals("success_notification")) {
                    om0Var = null;
                } else if (Build.VERSION.SDK_INT < 30) {
                    om0Var = new om0(1, 0);
                } else {
                    om0Var = new om0(16, 0);
                }
                break;
            case 1123172495:
                if (!str.equals("light_impact")) {
                    om0Var = null;
                } else {
                    om0Var = new om0(8, 2);
                }
                break;
            case 1263357264:
                if (!str.equals("medium_impact")) {
                    om0Var = null;
                } else {
                    om0Var = new om0(1, 0);
                }
                break;
            default:
                om0Var = null;
                break;
        }
        if (om0Var == null) {
            return;
        }
        View view = this.a;
        if (view != null) {
            view.performHapticFeedback(om0Var.a);
            return;
        }
        int i = om0Var.b;
        Vibrator vibrator = this.b;
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(VibrationEffect.createPredefined(i));
    }

    public final void d(ArrayList arrayList, ArrayList arrayList2) {
        Vibrator vibrator = this.b;
        if (vibrator == null) {
            return;
        }
        if (!arrayList.isEmpty() && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                if (((Number) obj).doubleValue() > 0.0d) {
                    ArrayList arrayList3 = new ArrayList(at2.e(arrayList2, 10));
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        arrayList3.add(Integer.valueOf((int) (h6f.a(((Number) obj2).doubleValue(), 0.0d, 1.0d) * 255.0d)));
                    }
                    vibrator.vibrate(VibrationEffect.createWaveform(zs2.p0(arrayList), zs2.n0(arrayList3), -1));
                    return;
                }
            }
        }
        vibrator.cancel();
    }
}
