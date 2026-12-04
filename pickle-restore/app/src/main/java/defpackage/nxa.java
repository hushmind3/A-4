package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nxa extends GLSurfaceView {
    public static final /* synthetic */ int C1 = 0;
    public boolean A1;
    public boolean B1;
    public final CopyOnWriteArrayList a;
    public final SensorManager b;
    public final Sensor c;
    public final q78 d;
    public final Handler e;
    public final qt9 f;
    public SurfaceTexture g;
    public Surface y1;
    public boolean z1;

    public nxa(Context context) {
        super(context, null);
        this.a = new CopyOnWriteArrayList();
        this.e = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        qt9 qt9Var = new qt9();
        this.f = qt9Var;
        mxa mxaVar = new mxa(this, qt9Var);
        View.OnTouchListener opbVar = new opb(context, mxaVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.d = new q78(windowManager.getDefaultDisplay(), opbVar, mxaVar);
        this.z1 = true;
        setEGLContextClientVersion(2);
        setRenderer(mxaVar);
        setOnTouchListener(opbVar);
    }

    public final void a() {
        boolean z = this.z1 && this.A1;
        Sensor sensor = this.c;
        if (sensor == null || z == this.B1) {
            return;
        }
        q78 q78Var = this.d;
        SensorManager sensorManager = this.b;
        if (z) {
            sensorManager.registerListener(q78Var, sensor, 0);
        } else {
            sensorManager.unregisterListener(q78Var);
        }
        this.B1 = z;
    }

    public me1 getCameraMotionListener() {
        return this.f;
    }

    public z4c getVideoFrameMetadataListener() {
        return this.f;
    }

    public Surface getVideoSurface() {
        return this.y1;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.post(new hs8(this, 11));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.A1 = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.A1 = true;
        a();
    }

    public void setDefaultStereoMode(int i) {
        this.f.y1 = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.z1 = z;
        a();
    }
}
