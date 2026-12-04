package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tr5 extends mr5 implements List, RandomAccess {
    public static final u05 b = new u05(f99.e, 0);

    public static f99 n(int i, Object[] objArr) {
        return i == 0 ? f99.e : new f99(i, objArr);
    }

    public static pr5 o() {
        return new pr5(4);
    }

    public static pr5 p(int i) {
        oqe.a(i, "expectedSize");
        return new pr5(i);
    }

    public static tr5 q(Collection collection) {
        if (!(collection instanceof mr5)) {
            Object[] array = collection.toArray();
            qze.c(array.length, array);
            return n(array.length, array);
        }
        tr5 tr5VarA = ((mr5) collection).a();
        if (!tr5VarA.j()) {
            return tr5VarA;
        }
        Object[] array2 = tr5VarA.toArray(mr5.a);
        return n(array2.length, array2);
    }

    public static f99 r(Object[] objArr) {
        if (objArr.length == 0) {
            return f99.e;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        qze.c(objArr2.length, objArr2);
        return n(objArr2.length, objArr2);
    }

    public static f99 t(Long l, Long l2, Long l3, Long l4, Long l5) {
        Object[] objArr = {l, l2, l3, l4, l5};
        qze.c(5, objArr);
        return n(5, objArr);
    }

    public static f99 u(Object obj) {
        Object[] objArr = {obj};
        qze.c(1, objArr);
        return n(1, objArr);
    }

    public static f99 v(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        qze.c(2, objArr);
        return n(2, objArr);
    }

    public static f99 w(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        qze.c(3, objArr);
        return n(3, objArr);
    }

    public static f99 x(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11, Object obj12, Object... objArr) {
        q4f.c("the total number of elements must fit in an int", objArr.length <= 2147483635);
        int length = objArr.length + 12;
        Object[] objArr2 = new Object[length];
        objArr2[0] = obj;
        objArr2[1] = obj2;
        objArr2[2] = obj3;
        objArr2[3] = obj4;
        objArr2[4] = obj5;
        objArr2[5] = obj6;
        objArr2[6] = obj7;
        objArr2[7] = obj8;
        objArr2[8] = obj9;
        objArr2[9] = obj10;
        objArr2[10] = obj11;
        objArr2[11] = obj12;
        System.arraycopy(objArr, 0, objArr2, 12, objArr.length);
        qze.c(length, objArr2);
        return n(length, objArr2);
    }

    public static f99 z(Iterable iterable, Comparator comparator) {
        comparator.getClass();
        Object[] array = (iterable instanceof Collection ? (Collection) iterable : ple.d(iterable.iterator())).toArray();
        qze.c(array.length, array);
        Arrays.sort(array, comparator);
        return n(array.length, array);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public tr5 subList(int i, int i2) {
        q4f.n(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        return i3 == 0 ? f99.e : new rr5(this, i, i3);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.mr5
    public int c(int i, Object[] objArr) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // defpackage.mr5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                int size = size();
                if (size == list.size()) {
                    if (!(list instanceof RandomAccess)) {
                        Iterator it = iterator();
                        Iterator it2 = list.iterator();
                        while (it.hasNext()) {
                            if (it2.hasNext() && d0f.k(it.next(), it2.next())) {
                            }
                        }
                        return !it2.hasNext();
                    }
                    for (int i = 0; i < size; i++) {
                        if (d0f.k(get(i), list.get(i))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.mr5, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.mr5
    /* JADX INFO: renamed from: l */
    public final qxb iterator() {
        return listIterator(0);
    }

    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final u05 listIterator(int i) {
        q4f.m(i, size());
        return isEmpty() ? b : new u05(this, i);
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        throw new UnsupportedOperationException();
    }

    public tr5 y() {
        return size() <= 1 ? this : new qr5(this);
    }

    @Override // defpackage.mr5
    public final tr5 a() {
        return this;
    }
}
