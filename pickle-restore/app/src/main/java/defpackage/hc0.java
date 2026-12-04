package defpackage;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hc0 {
    public static final hc0 d = new hc0(0, 1);
    public final int a;
    public final int b;
    public AudioAttributes c;

    static {
        je3.t(0, 1, 2, 3, 4);
        m1c.C(5);
        m1c.C(6);
    }

    public hc0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final AudioAttributes a() {
        AudioAttributes audioAttributes = this.c;
        if (audioAttributes != null) {
            return audioAttributes;
        }
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(0).setUsage(this.b);
        usage.setAllowedCapturePolicy(1);
        usage.setHapticChannelsMuted(true);
        if (Build.VERSION.SDK_INT >= 32) {
            usage.setSpatializationBehavior(0);
            usage.setIsContentSpatialized(false);
        }
        AudioAttributes audioAttributesBuild = usage.build();
        this.c = audioAttributesBuild;
        return audioAttributesBuild;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hc0.class != obj.getClass()) {
            return false;
        }
        hc0 hc0Var = (hc0) obj;
        return this.a == hc0Var.a && this.b == hc0Var.b;
    }

    public final int hashCode() {
        return ((((((527 + this.a) * 961) + this.b) * 31) + 1) * 29791) + 1;
    }
}
