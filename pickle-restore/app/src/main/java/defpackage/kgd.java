package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class kgd {
    public static final kgd h;
    public final ihd a;
    public final Executor b;
    public final Object[][] c;
    public final List d;
    public final Boolean e;
    public final Integer f;
    public final Integer g;

    static {
        igd igdVar = new igd();
        igdVar.c = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        igdVar.d = Collections.EMPTY_LIST;
        h = new kgd(igdVar);
    }

    public /* synthetic */ kgd(igd igdVar) {
        this.a = igdVar.a;
        this.b = igdVar.b;
        this.c = igdVar.c;
        this.d = igdVar.d;
        this.e = igdVar.e;
        this.f = igdVar.f;
        this.g = igdVar.g;
    }

    public static igd d(kgd kgdVar) {
        igd igdVar = new igd();
        igdVar.a = kgdVar.a;
        igdVar.b = kgdVar.b;
        igdVar.c = kgdVar.c;
        igdVar.d = kgdVar.d;
        igdVar.e = kgdVar.e;
        igdVar.f = kgdVar.f;
        igdVar.g = kgdVar.g;
        return igdVar;
    }

    public final kgd a(jgd jgdVar, Object obj) {
        Object[][] objArr;
        int length;
        q4f.l(jgdVar, "key");
        igd igdVarD = d(this);
        int i = 0;
        while (true) {
            objArr = this.c;
            length = objArr.length;
            if (i >= length) {
                i = -1;
                break;
            }
            if (jgdVar == objArr[i][0]) {
                break;
            }
            i++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, (i == -1 ? 1 : 0) + length, 2);
        igdVarD.c = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, length);
        Object[][] objArr3 = igdVarD.c;
        if (i == -1) {
            objArr3[length] = new Object[]{jgdVar, obj};
        } else {
            objArr3[i] = new Object[]{jgdVar, obj};
        }
        return new kgd(igdVarD);
    }

    public final Object b(jgd jgdVar) {
        q4f.l(jgdVar, "key");
        int i = 0;
        while (true) {
            Object[][] objArr = this.c;
            if (i >= objArr.length) {
                return jgdVar.c;
            }
            Object[] objArr2 = objArr[i];
            if (jgdVar == objArr2[0]) {
                return objArr2[1];
            }
            i++;
        }
    }

    public final boolean c() {
        return Boolean.TRUE.equals(this.e);
    }

    public final String toString() {
        v20 v20VarD = xre.d(this);
        v20VarD.f(this.a, "deadline");
        v20VarD.f(null, "authority");
        v20VarD.f(null, "callCredentials");
        Executor executor = this.b;
        v20VarD.f(executor != null ? executor.getClass() : null, "executor");
        v20VarD.f(null, "compressorName");
        v20VarD.f(Arrays.deepToString(this.c), "customOptions");
        v20VarD.c("waitForReady", c());
        v20VarD.f(this.f, "maxInboundMessageSize");
        v20VarD.f(this.g, "maxOutboundMessageSize");
        v20VarD.f(null, "onReadyThreshold");
        v20VarD.f(this.d, "streamTracerFactories");
        return v20VarD.toString();
    }
}
