package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class d8a {
    public final g8a a;
    public final g8a b;

    public d8a(g8a g8aVar, g8a g8aVar2) {
        this.a = g8aVar;
        this.b = g8aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d8a.class != obj.getClass()) {
            return false;
        }
        d8a d8aVar = (d8a) obj;
        return this.a.equals(d8aVar.a) && this.b.equals(d8aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        g8a g8aVar = this.a;
        sb.append(g8aVar);
        g8a g8aVar2 = this.b;
        if (g8aVar.equals(g8aVar2)) {
            str = "";
        } else {
            str = ", " + g8aVar2;
        }
        return ig0.l(sb, str, "]");
    }
}
