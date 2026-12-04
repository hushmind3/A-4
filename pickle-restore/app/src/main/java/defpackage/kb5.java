package defpackage;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface kb5 {
    EGLContext g(EGLDisplay eGLDisplay, int i, int[] iArr);

    EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z);

    tb5 m(int i, int i2, int i3);

    EGLSurface n(EGLContext eGLContext, EGLDisplay eGLDisplay);

    void t(EGLDisplay eGLDisplay);
}
