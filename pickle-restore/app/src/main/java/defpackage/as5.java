package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class as5 extends mr5 implements Set {
    public static final /* synthetic */ int c = 0;
    public transient tr5 b;

    public static int n(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            q4f.c("collection too large", iMax < 1073741824);
            return 1073741824;
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static as5 o(int i, Object... objArr) {
        if (i == 0) {
            return m99.Z;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new ona(obj);
        }
        int iN = n(i);
        Object[] objArr2 = new Object[iN];
        int i2 = iN - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                mn5.u(by8.j(i5, "at index "));
                return null;
            }
            int iHashCode = obj2.hashCode();
            int iD = yxc.d(iHashCode);
            while (true) {
                int i6 = iD & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iD++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new ona(obj4);
        }
        if (n(i4) < iN / 2) {
            return o(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new m99(i3, i2, i4, objArr, objArr2);
    }

    public static as5 p(Collection collection) {
        if ((collection instanceof as5) && !(collection instanceof SortedSet)) {
            as5 as5Var = (as5) collection;
            if (!as5Var.j()) {
                return as5Var;
            }
        }
        Object[] array = collection.toArray();
        return o(array.length, array);
    }

    public static as5 s(Object obj, Object obj2) {
        return o(2, obj, obj2);
    }

    public static as5 t(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object... objArr) {
        q4f.c("the total number of elements must fit in an int", objArr.length <= 2147483641);
        int length = objArr.length + 6;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        System.arraycopy(objArr, 0, objArr2, 6, objArr.length);
        return o(length, objArr2);
    }

    public static void u(String str) {
        new ona(str);
    }

    @Override // defpackage.mr5
    public tr5 a() {
        tr5 tr5Var = this.b;
        if (tr5Var != null) {
            return tr5Var;
        }
        tr5 tr5VarQ = q();
        this.b = tr5VarQ;
        return tr5VarQ;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof as5) && r() && ((as5) obj).r() && hashCode() != obj.hashCode()) {
            return false;
        }
        return aae.b(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return aae.d(this);
    }

    public tr5 q() {
        Object[] array = toArray(mr5.a);
        u05 u05Var = tr5.b;
        return tr5.n(array.length, array);
    }

    public boolean r() {
        return this instanceof m99;
    }
}
