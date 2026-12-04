package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jt3 extends tqb {
    public static final jt3 H = new jt3(new it3());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final SparseArray F;
    public final SparseBooleanArray G;
    public final boolean y;
    public final boolean z;

    static {
        je3.t(1000, 1001, 1002, 1003, 1004);
        je3.t(1005, 1006, 1007, 1008, 1009);
        je3.t(1010, 1011, 1012, 1013, 1014);
        m1c.C(1015);
        m1c.C(1016);
        m1c.C(1017);
        m1c.C(1018);
    }

    public jt3(it3 it3Var) {
        super(it3Var);
        this.y = it3Var.y;
        this.z = it3Var.z;
        this.A = it3Var.A;
        this.B = it3Var.B;
        this.C = it3Var.C;
        this.D = it3Var.D;
        this.E = it3Var.E;
        this.F = it3Var.F;
        this.G = it3Var.G;
    }

    @Override // defpackage.tqb
    public final sqb a() {
        return new it3(this);
    }

    @Override // defpackage.tqb
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jt3.class == obj.getClass()) {
            jt3 jt3Var = (jt3) obj;
            if (super.equals(jt3Var) && this.y == jt3Var.y && this.z == jt3Var.z && this.A == jt3Var.A && this.B == jt3Var.B && this.C == jt3Var.C && this.D == jt3Var.D && this.E == jt3Var.E) {
                SparseBooleanArray sparseBooleanArray = jt3Var.G;
                SparseBooleanArray sparseBooleanArray2 = this.G;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = jt3Var.F;
                    SparseArray sparseArray2 = this.F;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i2);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        jqb jqbVar = (jqb) entry.getKey();
                                        if (!map2.containsKey(jqbVar) || !Objects.equals(entry.getValue(), map2.get(jqbVar))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.tqb
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.y ? 1 : 0)) * 961) + (this.z ? 1 : 0)) * 961) + (this.A ? 1 : 0)) * 28629151) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 961) + (this.E ? 1 : 0)) * 31;
    }
}
