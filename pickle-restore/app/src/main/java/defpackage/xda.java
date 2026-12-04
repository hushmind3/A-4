package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class xda extends wda {
    public static xda d(e0c e0cVar, Size size) {
        if (((yg1) e0cVar.a(e0c.c0, null)) == null) {
            aw7.v((String) e0cVar.a(seb.U, e0cVar.toString()), "Implementation is missing option unpacker for ");
            return null;
        }
        xda xdaVar = new xda();
        size.getClass();
        bea beaVar = (bea) e0cVar.a(e0c.a0, null);
        j78 j78Var = j78.c;
        j78Var.getClass();
        int i = bea.a().g.c;
        ArrayList arrayList = xdaVar.d;
        ArrayList arrayList2 = xdaVar.c;
        uqb uqbVar = xdaVar.b;
        if (beaVar != null) {
            ci1 ci1Var = beaVar.g;
            i = ci1Var.c;
            for (CameraDevice.StateCallback stateCallback : beaVar.c) {
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : beaVar.d) {
                if (!arrayList.contains(stateCallback2)) {
                    arrayList.add(stateCallback2);
                }
            }
            uqbVar.e(ci1Var.d);
            j78Var = ci1Var.b;
        }
        uqbVar.d = uq7.k(j78Var);
        int i2 = 16;
        if (e0cVar instanceof ls8) {
            Rational rational = ms8.a;
            if (((PreviewPixelHDRnetQuirk) o04.a().b(PreviewPixelHDRnetQuirk.class)) != null && !x16.d(ms8.a, new Rational(size.getWidth(), size.getHeight()))) {
                uq7 uq7VarD = uq7.d();
                CaptureRequest.Key key = CaptureRequest.TONEMAP_MODE;
                key.getClass();
                uq7VarD.m(mee.b(key), 2);
                uqbVar.g(new ya1(j78.b(uq7VarD), i2));
            }
        }
        Object objA = e0cVar.a(ya1.g, Integer.valueOf(i));
        objA.getClass();
        uqbVar.b = ((Number) objA).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) e0cVar.a(ya1.X, null);
        if (stateCallback3 != null && !arrayList2.contains(stateCallback3)) {
            arrayList2.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) e0cVar.a(ya1.Y, null);
        if (stateCallback4 != null && !arrayList.contains(stateCallback4)) {
            arrayList.add(stateCallback4);
        }
        CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) e0cVar.a(ya1.Z, null);
        if (captureCallback != null) {
            vg1 vg1Var = new vg1(captureCallback);
            uqbVar.f(vg1Var);
            ArrayList arrayList3 = xdaVar.e;
            if (!arrayList3.contains(vg1Var)) {
                arrayList3.add(vg1Var);
            }
        }
        int iB = e0cVar.B();
        if (iB != 0 && iB != 0) {
            ((uq7) uqbVar.d).m(e0c.m0, Integer.valueOf(iB));
        }
        int iX = e0cVar.x();
        if (iX != 0 && iX != 0) {
            ((uq7) uqbVar.d).m(e0c.n0, Integer.valueOf(iX));
        }
        uq7 uq7VarD2 = uq7.d();
        gh0 gh0Var = ya1.A1;
        String str = (String) e0cVar.a(gh0Var, null);
        if (str != null) {
            uq7VarD2.m(gh0Var, str);
        }
        gh0 gh0Var2 = ya1.y1;
        Long l = (Long) e0cVar.a(gh0Var2, null);
        if (l != null) {
            uq7VarD2.m(gh0Var2, Long.valueOf(l.longValue()));
        }
        uqbVar.g(uq7VarD2);
        xa1 xa1Var = new xa1(1);
        e0cVar.g(new l00(1, xa1Var, e0cVar));
        uqbVar.g(new ri9(j78.b(xa1Var.b), i2));
        return xdaVar;
    }

    public final void a(h43 h43Var) {
        this.b.g(h43Var);
    }

    public final void b(pu3 pu3Var, ic4 ic4Var, int i) {
        v7 v7VarA = zi0.a(pu3Var);
        if (ic4Var == null) {
            mn5.u("Null dynamicRange");
            return;
        }
        v7VarA.f = ic4Var;
        v7VarA.d = Integer.valueOf(i);
        this.a.add(v7VarA.q());
        ((HashSet) this.b.c).add(pu3Var);
    }

    public final bea c() {
        return new bea(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.l(), this.f, this.g, this.h, this.i);
    }
}
