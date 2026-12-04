package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ax1 {
    public final String a;
    public final int b;
    public final boolean c;
    public final Integer d;
    public final List e;

    public ax1(String str, int i, boolean z, Integer num, List list) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = num;
        this.e = list;
    }

    public final vb8 a(List list) {
        vb8 vb8Var;
        iw1 iw1VarD;
        list.getClass();
        String str = this.a;
        str.getClass();
        Iterator it = list.iterator();
        do {
            vb8Var = null;
            if (!it.hasNext()) {
                break;
            }
            nk2 nk2Var = (nk2) it.next();
            mk2 mk2Var = nk2Var.d;
            bk2 bk2Var = mk2Var instanceof bk2 ? (bk2) mk2Var : null;
            j32 j32Var = bk2Var != null ? (j32) zs2.d0(bk2Var.a) : null;
            x22 x22Var = j32Var instanceof x22 ? (x22) j32Var : null;
            if (x16.d(nk2Var.b, str) && x22Var != null) {
                List list2 = x22Var.b;
                Integer num = (Integer) zs2.J(list2);
                if (num != null && num.intValue() == this.b && (iw1VarD = lke.d(x22Var.a, list2)) != null) {
                    vb8Var = new vb8(nk2Var, iw1VarD);
                }
            }
        } while (vb8Var == null);
        return vb8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax1)) {
            return false;
        }
        ax1 ax1Var = (ax1) obj;
        return x16.d(this.a, ax1Var.a) && this.b == ax1Var.b && this.c == ax1Var.c && x16.d(this.d, ax1Var.d) && x16.d(this.e, ax1Var.e);
    }

    public final int hashCode() {
        int i = x7b.i(qz3.c(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Integer num = this.d;
        return this.e.hashCode() + ((i + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM = ig0.m(this.b, "ChatCardBundleCoverTarget(entryId=", this.a, ", firstItemIndex=", ", list=");
        sbM.append(this.c);
        sbM.append(", itemIndex=");
        sbM.append(this.d);
        sbM.append(", descendants=");
        return mg1.k(sbM, this.e, ")");
    }
}
