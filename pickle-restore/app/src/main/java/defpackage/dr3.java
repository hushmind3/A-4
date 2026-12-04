package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dr3 {
    public static final f99 p;
    public final fnb a;
    public final enb b;
    public final y32 c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final wr5 m;
    public final ConcurrentHashMap n;
    public long o;

    static {
        u05 u05Var = tr5.b;
        Object[] objArr = {"file", "content", "data", "android.resource", "rawresource", "asset"};
        qze.c(6, objArr);
        p = tr5.n(6, objArr);
    }

    public dr3() {
        y32 y32Var = new y32(1);
        y32Var.d = 0;
        y32Var.e = new ji[100];
        a("bufferForPlaybackMs", 1000, 0, "0");
        a("bufferForPlaybackForLocalPlaybackMs", 1000, 0, "0");
        a("bufferForPlaybackAfterRebufferMs", 2000, 0, "0");
        a("bufferForPlaybackAfterRebufferForLocalPlaybackMs", 1000, 0, "0");
        a("minBufferMs", 50000, 1000, "bufferForPlaybackMs");
        a("minBufferForLocalPlaybackMs", 1000, 1000, "bufferForPlaybackForLocalPlaybackMs");
        a("minBufferMs", 50000, 2000, "bufferForPlaybackAfterRebufferMs");
        a("minBufferForLocalPlaybackMs", 1000, 1000, "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        a("maxBufferMs", 50000, 50000, "minBufferMs");
        a("maxBufferForLocalPlaybackMs", 50000, 1000, "minBufferForLocalPlaybackMs");
        a("backBufferDurationMs", 0, 0, "0");
        this.a = new fnb();
        this.b = new enb();
        this.c = y32Var;
        long jI = m1c.I(50000L);
        this.d = jI;
        long jI2 = m1c.I(1000L);
        this.e = jI2;
        this.f = jI;
        this.g = jI;
        this.h = jI2;
        this.i = jI2;
        this.j = m1c.I(2000L);
        this.k = jI2;
        this.l = m1c.I(0L);
        this.n = new ConcurrentHashMap();
        this.m = wr5.b(k99.g);
        this.o = -1L;
    }

    public static void a(String str, int i, int i2, String str2) {
        q4f.i(i >= i2, "%s cannot be less than %s", str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    public final boolean b(py6 py6Var) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        lo8 lo8Var = py6Var.a;
        cr3 cr3Var = (cr3) this.n.get(lo8Var);
        cr3Var.getClass();
        cr3 cr3Var2 = (cr3) this.n.get(lo8Var);
        cr3Var2.getClass();
        synchronized (cr3Var2) {
            i = cr3Var2.d;
        }
        int i3 = i * 65536;
        cr3 cr3Var3 = (cr3) this.n.get(lo8Var);
        cr3Var3.getClass();
        boolean z3 = i3 >= cr3Var3.c;
        if (lo8Var.equals(lo8.c)) {
            return !z3;
        }
        gnb gnbVar = py6Var.b;
        me7 me7Var = gnbVar.m(gnbVar.g(py6Var.c.a, this.b).c, this.a, 0L).b.b;
        if (me7Var == null) {
            z = false;
        } else {
            String scheme = me7Var.a.getScheme();
            if (TextUtils.isEmpty(scheme) || p.contains(scheme)) {
                z = true;
            } else {
                z = false;
            }
        }
        long jMin = z ? this.e : this.d;
        long j = z ? this.g : this.f;
        float f = py6Var.e;
        if (f > 1.0f) {
            jMin = Math.min(m1c.t(f, jMin), j);
        }
        long jMax = Math.max(jMin, 500000L);
        boolean z4 = z3;
        long j2 = py6Var.d;
        if (j2 < jMax) {
            Runtime runtime = Runtime.getRuntime();
            long jMaxMemory = runtime.maxMemory();
            if (runtime.totalMemory() >= jMaxMemory) {
                long jFreeMemory = runtime.freeMemory();
                y32 y32Var = this.c;
                synchronized (y32Var) {
                    i2 = y32Var.d * 65536;
                }
                if (jFreeMemory + ((long) i2) >= jMaxMemory / 25) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = true;
            }
            boolean z5 = (z && z2) || !z4;
            cr3Var.b = z5;
            if (!z5 && z && !z2) {
                sme.j("DefaultLoadControl", "Stopped loading before minBufferUs reached due to memory pressure, despite prioritizeTimeOverSizeThresholds=true.");
            }
            if (!cr3Var.b && py6Var.d < 500000) {
                sme.m("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= j || z4) {
            cr3Var.b = false;
        }
        return cr3Var.b;
    }

    public final void c() {
        boolean zIsEmpty = this.n.isEmpty();
        y32 y32Var = this.c;
        int i = 0;
        if (zIsEmpty) {
            synchronized (y32Var) {
                y32Var.h(0);
            }
        } else {
            Iterator it = this.n.values().iterator();
            while (it.hasNext()) {
                i += ((cr3) it.next()).c;
            }
            y32Var.h(i);
        }
    }
}
