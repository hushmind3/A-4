package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executors;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class gh4 {
    public static final long[] e = new long[0];
    public long a;
    public final Object b;
    public final Object c;
    public Object d;

    public gh4(SerialDescriptor serialDescriptor, bg3 bg3Var) {
        serialDescriptor.getClass();
        this.b = serialDescriptor;
        this.c = bg3Var;
        int iF = serialDescriptor.f();
        if (iF <= 64) {
            this.a = iF != 64 ? (-1) << iF : 0L;
            this.d = e;
            return;
        }
        this.a = 0L;
        int i = (iF - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iF & 63) != 0) {
            jArr[i - 1] = (-1) << iF;
        }
        this.d = jArr;
    }

    public gh4(long j, m65 m65Var) {
        this.a = j;
        this.b = m65Var;
        String str = m1c.a;
        this.c = Executors.newSingleThreadScheduledExecutor(new b43("WatchdogTimer", 2));
    }

    public gh4(gh4 gh4Var) {
        this.b = Collections.unmodifiableList((ArrayList) gh4Var.b);
        this.c = Collections.unmodifiableList((ArrayList) gh4Var.c);
        this.d = Collections.unmodifiableList((ArrayList) gh4Var.d);
        this.a = gh4Var.a;
    }

    public gh4(cj7 cj7Var) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        this.d = new ArrayList();
        this.a = 5000L;
        arrayList.add(cj7Var);
        arrayList2.add(cj7Var);
    }
}
