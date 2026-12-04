package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class mc0 extends AudioDeviceCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mc0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((oc0) obj).p();
                break;
            default:
                audioDeviceInfoArr.getClass();
                ((ne0) obj).b();
                break;
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                oc0 oc0Var = (oc0) obj;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) oc0Var.j;
                String str = m1c.a;
                for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfoArr) {
                    if (Objects.equals(audioDeviceInfo2, audioDeviceInfo)) {
                        oc0Var.j = null;
                        oc0Var.p();
                    }
                    break;
                }
                oc0Var.p();
                break;
            default:
                audioDeviceInfoArr.getClass();
                ((ne0) obj).b();
                break;
        }
    }
}
