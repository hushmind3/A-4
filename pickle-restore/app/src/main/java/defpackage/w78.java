package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class w78 {
    public final gp0 a;
    public final List b;
    public final AtomicLong c;

    public w78(gp0 gp0Var, List list) {
        AtomicLong atomicLong = new AtomicLong(0L);
        gp0Var.getClass();
        list.getClass();
        this.a = gp0Var;
        this.b = list;
        this.c = atomicLong;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w78)) {
            return false;
        }
        w78 w78Var = (w78) obj;
        return x16.d(this.a, w78Var.a) && x16.d(this.b, w78Var.b) && this.c.equals(w78Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + je3.f(ig0.b(this.a.hashCode() * 31, 31, this.b), 0L, 31);
    }

    public final String toString() {
        return "Descriptor(info=" + this.a + ", destinationIdentityStrings=" + this.b + ", writtenLength=0, nextChunkIndex=" + this.c + ')';
    }
}
