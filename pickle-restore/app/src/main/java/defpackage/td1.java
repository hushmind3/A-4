package defpackage;

import android.content.res.TypedArray;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class td1 implements AutoCloseable, tc1 {
    public final kotlinx.coroutines.CoroutineScope A1;
    public final zc3 B1;
    public final l80 C1;
    public final ge0 X;
    public final rd1 Y;
    public final ud1 Z;
    public final pe5 a;
    public final pe5 b;
    public final u2b c;
    public final m8b d;
    public final x91 e;
    public final a65 f;
    public final v55 g;
    public final vd1 y1;
    public final se5 z1;

    public td1(ld1 ld1Var, le1 le1Var, pe5 pe5Var, pe5 pe5Var2, u2b u2bVar, m8b m8bVar, x91 x91Var, a65 a65Var, v55 v55Var, ge0 ge0Var, rd1 rd1Var, ud1 ud1Var, vd1 vd1Var, se5 se5Var, kotlinx.coroutines.CoroutineScope ye3Var, zc3 zc3Var) {
        String strA;
        ArrayList arrayList = ld1Var.d;
        int i = ld1Var.h;
        le1Var.getClass();
        pe5Var.getClass();
        pe5Var2.getClass();
        u2bVar.getClass();
        List list = u2bVar.f;
        m8bVar.getClass();
        x91Var.getClass();
        a65Var.getClass();
        v55Var.getClass();
        ge0Var.getClass();
        ud1Var.getClass();
        vd1Var.getClass();
        se5Var.getClass();
        ye3Var.getClass();
        zc3Var.getClass();
        this.a = pe5Var;
        this.b = pe5Var2;
        this.c = u2bVar;
        this.d = m8bVar;
        this.e = x91Var;
        this.f = a65Var;
        this.g = v55Var;
        this.X = ge0Var;
        this.Y = rd1Var;
        this.Z = ud1Var;
        this.y1 = vd1Var;
        this.z1 = se5Var;
        this.A1 = ye3Var;
        this.B1 = zc3Var;
        this.C1 = w5d.f(false);
        String str = ld1Var.a;
        CameraCharacteristics.Key key = CameraCharacteristics.LENS_FACING;
        key.getClass();
        da1 da1Var = (da1) le1Var;
        Integer num = (Integer) da1Var.d(key);
        String str2 = "External";
        String str3 = "Unknown";
        String str4 = (num != null && num.intValue() == 0) ? "Front" : (num != null && num.intValue() == 1) ? "Back" : (num != null && num.intValue() == 2) ? "External" : "Unknown";
        CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        key2.getClass();
        Integer num2 = (Integer) da1Var.d(key2);
        if (num2 != null && num2.intValue() == 0) {
            str2 = "Limited";
        } else if (num2 != null && num2.intValue() == 1) {
            str2 = "Full";
        } else if (num2 != null && num2.intValue() == 2) {
            str2 = "Legacy";
        } else if (num2 != null && num2.intValue() == 3) {
            str2 = "Level 3";
        } else if (num2 == null || num2.intValue() != 4) {
            str2 = "Unknown";
        }
        if (i == 1) {
            str3 = "High Speed";
        } else if (i == 0) {
            str3 = "Normal";
        } else if (i == 2) {
            str3 = "Extension";
        }
        CameraCharacteristics.Key key3 = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
        key3.getClass();
        int[] iArr = (int[]) da1Var.d(key3);
        String str5 = (iArr == null || !g40.m(iArr, 11)) ? "Physical" : "Logical";
        StringBuilder sb = new StringBuilder();
        sb.append(this + " (Camera " + str + ")\n");
        StringBuilder sbO = ig0.o("  Facing:    ", str4, " (", str5, ", ");
        sbO.append(str2);
        sbO.append(")\n");
        sb.append(sbO.toString());
        sb.append("  Mode:      " + str3 + '\n');
        sb.append("Outputs:\n");
        ArrayList arrayList2 = u2bVar.g;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ArrayList arrayList3 = ((og1) obj).b;
            int size2 = arrayList3.size();
            int i3 = 0;
            int i4 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                int i5 = i3 + 1;
                int i6 = i4 + 1;
                if (i4 < 0) {
                    at2.p();
                    throw null;
                }
                t2b t2bVar = (t2b) obj2;
                sb.append("  ");
                if (i4 == 0) {
                    og1 og1Var = t2bVar.j;
                    if (og1Var == null) {
                        x16.j("stream");
                        throw null;
                    }
                    strA = v2b.a(og1Var.a);
                } else {
                    strA = "";
                }
                ArrayList arrayList4 = arrayList2;
                sb.append(d4b.U(12, strA));
                int i7 = t2bVar.a;
                String str6 = t2bVar.d;
                ArrayList arrayList5 = arrayList;
                List list2 = list;
                sb.append(d4b.U(12, "Output-" + i7));
                String string = t2bVar.b.toString();
                string.getClass();
                sb.append(d4b.U(12, string));
                sb.append(d4b.U(16, o2b.a(t2bVar.c)));
                b98 b98Var = t2bVar.e;
                if (b98Var != null) {
                    sb.append(" [" + ((Object) b98.a(b98Var.a)) + ']');
                }
                a98 a98Var = t2bVar.f;
                int i8 = size;
                if (a98Var != null) {
                    sb.append(" [" + ((Object) a98.a(a98Var.a)) + ']');
                }
                c98 c98Var = t2bVar.g;
                if (c98Var != null) {
                    long j = c98Var.a;
                    StringBuilder sb2 = new StringBuilder(" [");
                    sb2.append((Object) ("StreamUseCase(value=" + j + ')'));
                    sb2.append(']');
                    sb.append(sb2.toString());
                }
                d98 d98Var = t2bVar.i;
                if (d98Var != null) {
                    long j2 = d98Var.a;
                    StringBuilder sb3 = new StringBuilder(" [");
                    sb3.append((Object) ("StreamUseHint(value=" + j2 + ')'));
                    sb3.append(']');
                    sb.append(sb3.toString());
                }
                if (!x16.d(str6, str)) {
                    sb.append(" [");
                    sb.append(new yd1(str6));
                    sb.append("]");
                }
                sb.append("\n");
                size = i8;
                i2 = i2;
                i3 = i5;
                arrayList2 = arrayList4;
                arrayList = arrayList5;
                i4 = i6;
                list = list2;
            }
        }
        ArrayList arrayList6 = arrayList;
        List<r2b> list3 = list;
        if (!list3.isEmpty()) {
            sb.append("Inputs:\n");
            for (r2b r2bVar : list3) {
                sb.append(" ");
                sb.append(d4b.U(12, "Input-" + r2bVar.a));
                sb.append(d4b.U(12, o2b.b(r2bVar.b)));
                sb.append(d4b.U(12, String.valueOf(1)));
                sb.append("\n");
            }
        }
        sb.append("Session Template: " + oc9.a(ld1Var.f) + '\n');
        f0f.a(sb, "Session Parameters", ld1Var.g);
        sb.append("Default Template: " + oc9.a(1) + '\n');
        f0f.a(sb, "Default Parameters", ld1Var.i);
        f0f.a(sb, "Required Parameters", ld1Var.l);
        Log.i("CXCP", sb.toString());
        if (i == 1) {
            if (this.c.X.isEmpty()) {
                in3.n("Cannot create a HIGH_SPEED CameraGraph without outputs.");
                throw null;
            }
            int size3 = this.c.X.size();
            u2b u2bVar2 = this.c;
            if (size3 > 2) {
                aw7.s(u2bVar2.X, "Cannot create a HIGH_SPEED CameraGraph with more than two outputs. Configured outputs are ");
                throw null;
            }
            ArrayList arrayList7 = u2bVar2.X;
            if (arrayList7 == null || !arrayList7.isEmpty()) {
                int size4 = arrayList7.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj3 = arrayList7.get(i9);
                    i9++;
                    if (!((t2b) obj3).a()) {
                        aw7.s(this.c.X, "HIGH_SPEED CameraGraph must only contain Preview and/or Video streams. Configured outputs are ");
                        throw null;
                    }
                }
            }
        }
        if (arrayList6 != null) {
            if (arrayList6.isEmpty()) {
                in3.n("At least one InputConfiguration is required for reprocessing");
                throw null;
            }
            if (Build.VERSION.SDK_INT < 31 && arrayList6.size() > 1) {
                in3.n("Multi resolution reprocessing not supported under Android S");
                throw null;
            }
        }
        if (this.c.e.isEmpty()) {
            return;
        }
        this.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(mc3 mc3Var) {
        sd1 sd1Var;
        if (mc3Var instanceof sd1) {
            sd1Var = (sd1) mc3Var;
            int i = sd1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                sd1Var.c = i - Integer.MIN_VALUE;
            } else {
                sd1Var = new sd1(this, mc3Var);
            }
        } else {
            sd1Var = new sd1(this, mc3Var);
        }
        Object objA = sd1Var.a;
        int i2 = sd1Var.c;
        if (i2 == 0) {
            ac5.d(objA);
            sd1Var.c = 1;
            objA = this.z1.a(sd1Var);
            af3 af3Var = af3.a;
            if (objA == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objA);
        }
        return new wd1((cs7) objA, this.a, this.B1, this.g, this.Z, this.y1);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kotlin.coroutines.Continuation<Object> lc3Var;
        if (this.C1.a()) {
            Trace.beginSection(this + "#close");
            StringBuilder sb = new StringBuilder("Closing ");
            sb.append(this);
            Log.i("CXCP", sb.toString());
            this.a.c.close();
            x91 x91Var = this.e;
            synchronized (x91Var.q) {
                try {
                    lc3Var = null;
                    if (!x91Var.c()) {
                        x91Var.s = rc1.d;
                        Log.d("CXCP", "Closed " + x91Var);
                        v9c v9cVar = x91Var.y;
                        yj1 yj1Var = x91Var.z;
                        x91Var.y = null;
                        x91Var.z = null;
                        kotlinx.coroutines.Job wzaVar = x91Var.w;
                        if (wzaVar != null) {
                            wzaVar.cancel(null);
                        }
                        kotlinx.coroutines.Job wzaVar2 = x91Var.B;
                        if (wzaVar2 != null) {
                            wzaVar2.cancel(null);
                        }
                        x91Var.B = null;
                        kotlinx.coroutines.Job wzaVar3 = x91Var.C;
                        if (wzaVar3 != null) {
                            wzaVar3.cancel(null);
                        }
                        x91Var.C = null;
                        kotlinx.coroutines.Job wzaVar4 = x91Var.D;
                        if (wzaVar4 != null) {
                            wzaVar4.cancel(null);
                        }
                        x91Var.D = null;
                        ig0.w(x91Var.g);
                        x91Var.b(yj1Var, v9cVar);
                        ld1 ld1Var = x91Var.d;
                        if (ld1Var.n.e || x91Var.l.a(ld1Var.a)) {
                            Log.d("CXCP", "Quirk: Closing " + ((Object) yd1.b(x91Var.d.a)) + " during " + x91Var + "#close");
                            x91Var.j.a(x91Var.d.a);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f.close();
            this.g.close();
            this.d.close();
            this.c.close();
            ge0 ge0Var = this.X;
            ge0Var.getClass();
            synchronized (ge0Var.c) {
                he0 he0VarA = ge0Var.a();
                ge0Var.d.remove(this);
                he0 he0VarA2 = ge0Var.a();
                if (he0VarA2 != null && !he0VarA2.equals(he0VarA)) {
                    wnc wncVar = ge0Var.b;
                    kotlinx.coroutines.CoroutineScope ec3Var = ge0Var.a;
                    m6 m6Var = new m6(ge0Var, he0VarA2, lc3Var, 13);
                    wncVar.getClass();
                    ec3Var.getClass();
                    qce.f(ec3Var, null, cf3.d, new vt5(wncVar, m6Var, lc3Var, 6), 1);
                }
            }
            zye.d(this.A1, null);
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0133  */
    public final void f(int i, Surface surface) throws Exception {
        String str;
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        Trace.beginSection(((Object) v2b.a(i)) + "#setSurface");
        if (surface != null && !surface.isValid()) {
            Log.w("CXCP", this + "#setSurface: " + surface + " is invalid");
        }
        m8b m8bVar = this.d;
        if (m8bVar.d.keySet().contains(new v2b(i))) {
            StringBuilder sb = new StringBuilder("Cannot configure surface for ");
            sb.append((Object) v2b.a(i));
            d21.o(sb, ", it is permanently assigned to ", m8bVar.d.get(new v2b(i)));
            return;
        }
        synchronized (m8bVar.e) {
            if (!m8bVar.Y) {
                if (surface != null) {
                    str = "Configured " + ((Object) v2b.a(i)) + " with " + surface;
                } else {
                    str = "Removed surface for " + ((Object) v2b.a(i));
                }
                Log.i("CXCP", str);
                LinkedHashMap linkedHashMap = m8bVar.f;
                if (surface == null) {
                    Surface surface2 = (Surface) linkedHashMap.remove(new v2b(i));
                    if (!m8bVar.X || surface2 == null) {
                        autoCloseable = null;
                    } else {
                        autoCloseable = (AutoCloseable) m8bVar.g.remove(surface2);
                    }
                } else {
                    Surface surface3 = (Surface) linkedHashMap.get(new v2b(i));
                    m8bVar.f.put(new v2b(i), surface);
                    if (!m8bVar.X || x16.d(surface3, surface)) {
                        autoCloseable = null;
                    } else {
                        if (m8bVar.g.containsKey(surface)) {
                            throw new IllegalStateException(("Surface (" + surface + ") is already in use!").toString());
                        }
                        autoCloseable = (AutoCloseable) iub.b(m8bVar.g).remove(surface3);
                        m8bVar.g.put(surface, m8bVar.c.a(surface));
                    }
                }
                m8bVar.a();
                if (autoCloseable != null) {
                    if (autoCloseable instanceof AutoCloseable) {
                        autoCloseable.close();
                    } else if (autoCloseable instanceof ExecutorService) {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            boolean z = false;
                            while (!zIsTerminated) {
                                try {
                                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else {
                        if (!(autoCloseable instanceof TypedArray)) {
                            zq9.b();
                            return;
                        }
                        ((TypedArray) autoCloseable).recycle();
                    }
                }
            } else if (surface != null) {
                Log.w("CXCP", "Refusing to configure " + ((Object) v2b.a(i)) + " with " + surface + " after close!");
            }
        }
        Trace.endSection();
    }

    public final String toString() {
        return this.Y.a;
    }
}
