package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class i3b {
    public final String a;
    public final Map b;
    public final String c;
    public final List d;
    public final clb e;
    public final List f;

    public i3b(Map map, List list) {
        String strE = ig0.e();
        this.a = "lk.rpc_response";
        this.b = map;
        this.c = strE;
        this.d = list;
        this.e = clb.b;
        this.f = vj4.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3b)) {
            return false;
        }
        i3b i3bVar = (i3b) obj;
        return this.a.equals(i3bVar.a) && this.b.equals(i3bVar.b) && this.c.equals(i3bVar.c) && this.d.equals(i3bVar.d) && this.e == i3bVar.e && this.f.equals(i3bVar.f);
    }

    public final int hashCode() {
        return ig0.b(qz3.c(0, (this.e.hashCode() + ig0.b(x7b.h(x7b.j(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d)) * 31, 31), 961, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamTextOptions(topic=");
        sb.append(this.a);
        sb.append(", attributes=");
        sb.append(this.b);
        sb.append(", streamId=");
        sb.append(this.c);
        sb.append(", destinationIdentities=");
        sb.append(this.d);
        sb.append(", operationType=");
        sb.append(this.e);
        sb.append(", version=0, attachedStreamIds=");
        return mg1.k(sb, this.f, ", replyToStreamId=null, totalSize=null)");
    }
}
