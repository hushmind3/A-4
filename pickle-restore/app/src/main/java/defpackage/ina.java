package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ina implements g93 {
    public final /* synthetic */ jna a;

    public ina(jna jnaVar) {
        this.a = jnaVar;
    }

    @Override // defpackage.g93
    public final void a(boolean z) {
        ArrayList arrayList;
        i1c.a();
        synchronized (this.a) {
            arrayList = new ArrayList((HashSet) this.a.d);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g93) obj).a(z);
        }
    }
}
