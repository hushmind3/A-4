package defpackage;

import android.media.MediaFormat;
import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class pq4 implements z4c, me1, mo8 {
    public z4c a;
    public me1 b;
    public z4c c;
    public me1 d;

    @Override // defpackage.me1
    public final void a(long j, float[] fArr) {
        me1 me1Var = this.d;
        if (me1Var != null) {
            me1Var.a(j, fArr);
        }
        me1 me1Var2 = this.b;
        if (me1Var2 != null) {
            me1Var2.a(j, fArr);
        }
    }

    @Override // defpackage.me1
    public final void b() {
        me1 me1Var = this.d;
        if (me1Var != null) {
            me1Var.b();
        }
        me1 me1Var2 = this.b;
        if (me1Var2 != null) {
            me1Var2.b();
        }
    }

    @Override // defpackage.z4c
    public final void c(long j, long j2, b bVar, MediaFormat mediaFormat) {
        z4c z4cVar = this.c;
        if (z4cVar != null) {
            z4cVar.c(j, j2, bVar, mediaFormat);
        }
        z4c z4cVar2 = this.a;
        if (z4cVar2 != null) {
            z4cVar2.c(j, j2, bVar, mediaFormat);
        }
    }

    @Override // defpackage.mo8
    public final void d(int i, Object obj) {
        if (i == 7) {
            this.a = (z4c) obj;
            return;
        }
        if (i == 8) {
            this.b = (me1) obj;
            return;
        }
        if (i != 10000) {
            return;
        }
        nxa nxaVar = (nxa) obj;
        if (nxaVar == null) {
            this.c = null;
            this.d = null;
        } else {
            this.c = nxaVar.getVideoFrameMetadataListener();
            this.d = nxaVar.getCameraMotionListener();
        }
    }
}
