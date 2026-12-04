package defpackage;

import io.livekit.android.room.a;
import livekit.org.webrtc.ExternalAudioProcessingFactory;
import livekit.org.webrtc.audio.JavaAudioDeviceModule;
import livekit.org.webrtc.h;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ny3 implements ly8 {
    public final /* synthetic */ int a;
    public ly8 b;

    public ny3(ly8 ly8Var, nu3 nu3Var) {
        this.a = 5;
        this.b = ly8Var;
    }

    @Override // defpackage.my8
    public final Object get() {
        switch (this.a) {
            case 0:
                ly8 ly8Var = this.b;
                if (ly8Var != null) {
                    return ly8Var.get();
                }
                zq9.o();
                return null;
            case 1:
                return new d88((a) this.b.get());
            case 2:
                boolean zBooleanValue = Boolean.FALSE.booleanValue();
                JavaAudioDeviceModule javaAudioDeviceModule = (JavaAudioDeviceModule) this.b.get();
                javaAudioDeviceModule.getClass();
                return zBooleanValue ? new ys6(3) : new p87(javaAudioDeviceModule, 29);
            case 3:
                ji3 ji3Var = (ji3) this.b.get();
                ji3Var.getClass();
                return ji3Var;
            case 4:
                ji3 ji3Var2 = (ji3) this.b.get();
                ji3Var2.getClass();
                ExternalAudioProcessingFactory externalAudioProcessingFactory = ji3Var2.a;
                s4f.a(externalAudioProcessingFactory);
                return externalAudioProcessingFactory;
            case 5:
                ((tm6) this.b.get()).getClass();
                return new ji3(new ae0());
            case 6:
                kr2 kr2Var = (kr2) this.b.get();
                kr2Var.getClass();
                h hVarL = h.l(null, h.b);
                kr2Var.a(new kd0(hVarL, 2));
                return hVarL;
            case 7:
                h hVar = (h) this.b.get();
                hVar.getClass();
                return hVar.d();
            case 8:
                fg8 fg8Var = (fg8) this.b.get();
                fg8Var.getClass();
                return fg8Var.a;
            default:
                fg8 fg8Var2 = (fg8) this.b.get();
                fg8Var2.getClass();
                return new i49(fg8Var2);
        }
    }

    public /* synthetic */ ny3(ly8 ly8Var, int i) {
        this.a = i;
        this.b = ly8Var;
    }

    public /* synthetic */ ny3(ly8 ly8Var, ly8 ly8Var2, int i) {
        this.a = i;
        this.b = ly8Var2;
    }

    public /* synthetic */ ny3() {
        this.a = 0;
    }
}
