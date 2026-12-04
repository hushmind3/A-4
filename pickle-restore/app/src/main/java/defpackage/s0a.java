package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import androidx.compose.runtime.j;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class s0a {
    public final androidx.compose.runtime.MutableState<Object> a = j.f(Boolean.FALSE);

    public final void a(vk vkVar, nba nbaVar, kotlin.coroutines.CoroutineContext ne3Var, Consumer consumer) {
        qr7 qr7Var = new qr7(new t0a[16]);
        tyc.h(nbaVar.a(), 0, new r0a(1, 8, qr7.class, qr7Var, "add", "add(Ljava/lang/Object;)Z"));
        Arrays.sort(qr7Var.a, 0, qr7Var.c, rre.g(z98.z1, z98.A1));
        int i = qr7Var.c;
        t0a t0aVar = (t0a) (i == 0 ? null : qr7Var.a[i - 1]);
        if (t0aVar == null) {
            return;
        }
        mw5 mw5Var = t0aVar.c;
        v13 v13Var = new v13(t0aVar.a, mw5Var, zye.a(ne3Var), this, vkVar);
        kz7 kz7Var = t0aVar.d;
        q69 q69VarM = bge.f(kz7Var).M(kz7Var, true);
        long jC = mw5Var.c();
        ScrollCaptureTarget scrollCaptureTarget = new ScrollCaptureTarget(vkVar, s6f.c(z7e.h(q69VarM)), new Point((int) (jC >> 32), (int) (jC & 4294967295L)), v13Var);
        scrollCaptureTarget.setScrollBounds(s6f.c(mw5Var));
        consumer.accept(scrollCaptureTarget);
    }
}
