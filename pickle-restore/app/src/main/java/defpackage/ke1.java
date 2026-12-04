package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ke1 {
    public static final /* synthetic */ ke1 a = new ke1();
    public static final int[] b;

    static {
        HashMap map = mi7.c;
        xqe.h(j89.a(pg1.class), "androidx.camera.camera2.pipe.scalar.streamConfigurationMap");
        xqe.h(j89.a(pe1.class), "androidx.camera.camera2.pipe.scalar.multiResolutionStreamConfigurationMap");
        xqe.h(j89.a(fc1.class), "androidx.camera.camera2.pipe.request.availableColorSpaceProfilesMap");
        b = new int[0];
    }

    public static boolean a(le1 le1Var) {
        le1Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
        key.getClass();
        da1 da1Var = (da1) le1Var;
        Float f = (Float) da1Var.d(key);
        if (f == null) {
            CameraCharacteristics.Key key2 = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
            key2.getClass();
            int[] iArr = (int[]) da1Var.d(key2);
            if (iArr == null) {
                return false;
            }
            if (!g40.m(iArr, 1) && !g40.m(iArr, 2) && !g40.m(iArr, 4) && !g40.m(iArr, 3)) {
                return false;
            }
        } else if (f.floatValue() <= 0.0f) {
            return false;
        }
        return true;
    }

    public static boolean b(le1 le1Var) {
        le1Var.getClass();
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        le1.o.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
        key.getClass();
        int[] iArr = (int[]) ((da1) le1Var).d(key);
        if (iArr == null) {
            iArr = b;
        }
        return g40.m(iArr, 2);
    }

    public static boolean c(le1 le1Var) {
        le1Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key.getClass();
        Integer num = (Integer) ((da1) le1Var).d(key);
        return num != null && num.intValue() == 2;
    }
}
