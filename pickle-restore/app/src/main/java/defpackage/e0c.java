package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0c implements seb, np5 {
    public static final gh0 a0 = new gh0("camerax.core.useCase.defaultSessionConfig", bea.class, null);
    public static final gh0 b0 = new gh0("camerax.core.useCase.defaultCaptureConfig", ci1.class, null);
    public static final gh0 c0 = new gh0("camerax.core.useCase.sessionConfigUnpacker", yg1.class, null);
    public static final gh0 d0 = new gh0("camerax.core.useCase.captureConfigUnpacker", xg1.class, null);
    public static final gh0 e0;
    public static final gh0 f0;
    public static final gh0 g0;
    public static final gh0 h0;
    public static final gh0 i0;
    public static final gh0 j0;
    public static final gh0 k0;
    public static final gh0 l0;
    public static final gh0 m0;
    public static final gh0 n0;
    public static final gh0 o0;
    public static final gh0 p0;
    public static final gh0 q0;

    static {
        Class cls = Integer.TYPE;
        e0 = new gh0("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        f0 = new gh0("camerax.core.useCase.sessionType", cls, null);
        g0 = new gh0("camerax.core.useCase.targetFrameRate", Range.class, null);
        h0 = new gh0("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        i0 = new gh0("camerax.core.useCase.resolutionToMaxFrameRate", Map.class, null);
        Class cls2 = Boolean.TYPE;
        j0 = new gh0("camerax.core.useCase.zslDisabled", cls2, null);
        k0 = new gh0("camerax.core.useCase.highResolutionDisabled", cls2, null);
        l0 = new gh0("camerax.core.useCase.captureType", g0c.class, null);
        m0 = new gh0("camerax.core.useCase.previewStabilizationMode", cls, null);
        n0 = new gh0("camerax.core.useCase.videoStabilizationMode", cls, null);
        o0 = new gh0("camerax.core.useCase.isVideoQualitySelectorDefault", Boolean.class, null);
        p0 = new gh0("camerax.core.useCase.takePictureManagerProvider", c0c.class, null);
        q0 = new gh0("camerax.core.useCase.streamUseCase", j3b.class, null);
    }

    default int B() {
        return ((Integer) a(m0, 0)).intValue();
    }

    default j3b v() {
        j3b j3bVar = (j3b) a(q0, j3b.DEFAULT);
        Objects.requireNonNull(j3bVar);
        return j3bVar;
    }

    default g0c w() {
        return (g0c) e(l0);
    }

    default int x() {
        return ((Integer) a(n0, 0)).intValue();
    }

    default int z(Size size) {
        Map map = (Map) a(i0, null);
        if (map == null || !map.containsKey(size)) {
            return Integer.MAX_VALUE;
        }
        Integer num = (Integer) map.get(size);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
