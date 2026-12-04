package defpackage;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class o30 extends s3 {
    public static final Object[] d = new Object[0];
    public int a;
    public Object[] b;
    public int c;

    public o30(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = d;
        } else {
            if (i <= 0) {
                in3.n(by8.j(i, "Illegal Capacity: "));
                throw null;
            }
            objArr = new Object[i];
        }
        this.b = objArr;
    }

    @Override // defpackage.s3
    public final int a() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        int i2 = this.c;
        if (i < 0 || i > i2) {
            lo3.g(xf6.h("index: ", i, i2, ", size: "));
            return;
        }
        if (i == i2) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        r();
        h(this.c + 1);
        int iQ = q(this.a + i);
        int i3 = this.c;
        if (i < ((i3 + 1) >> 1)) {
            if (iQ == 0) {
                Object[] objArr = this.b;
                objArr.getClass();
                length = objArr.length - 1;
            } else {
                length = iQ - 1;
            }
            int length2 = this.a;
            if (length2 == 0) {
                Object[] objArr2 = this.b;
                objArr2.getClass();
                length2 = objArr2.length;
            }
            int i4 = length2 - 1;
            int i5 = this.a;
            Object[] objArr3 = this.b;
            if (length >= i5) {
                objArr3[i4] = objArr3[i5];
                g40.s(i5, i5 + 1, length + 1, objArr3, objArr3);
            } else {
                g40.s(i5 - 1, i5, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.b;
                objArr4[objArr4.length - 1] = objArr4[0];
                g40.s(0, 1, length + 1, objArr4, objArr4);
            }
            this.b[length] = obj;
            this.a = i4;
        } else {
            int iQ2 = q(i3 + this.a);
            Object[] objArr5 = this.b;
            if (iQ < iQ2) {
                g40.s(iQ + 1, iQ, iQ2, objArr5, objArr5);
            } else {
                g40.s(1, 0, iQ2, objArr5, objArr5);
                Object[] objArr6 = this.b;
                objArr6[0] = objArr6[objArr6.length - 1];
                g40.s(iQ + 1, iQ, objArr6.length - 1, objArr6, objArr6);
            }
            this.b[iQ] = obj;
        }
        this.c++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.c;
        if (i < 0 || i > i2) {
            lo3.g(xf6.h("index: ", i, i2, ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.c) {
            return addAll(collection);
        }
        r();
        h(collection.size() + this.c);
        int iQ = q(this.c + this.a);
        int iQ2 = q(this.a + i);
        int size = collection.size();
        if (i >= ((this.c + 1) >> 1)) {
            int i3 = iQ2 + size;
            Object[] objArr = this.b;
            if (iQ2 < iQ) {
                int i4 = size + iQ;
                if (i4 <= objArr.length) {
                    g40.s(i3, iQ2, iQ, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    g40.s(i3 - objArr.length, iQ2, iQ, objArr, objArr);
                } else {
                    int length = iQ - (i4 - objArr.length);
                    g40.s(0, length, iQ, objArr, objArr);
                    Object[] objArr2 = this.b;
                    g40.s(i3, iQ2, length, objArr2, objArr2);
                }
            } else {
                g40.s(size, 0, iQ, objArr, objArr);
                Object[] objArr3 = this.b;
                if (i3 >= objArr3.length) {
                    g40.s(i3 - objArr3.length, iQ2, objArr3.length, objArr3, objArr3);
                } else {
                    g40.s(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.b;
                    g40.s(i3, iQ2, objArr4.length - size, objArr4, objArr4);
                }
            }
            f(iQ2, collection);
            return true;
        }
        int i5 = this.a;
        int length2 = i5 - size;
        Object[] objArr5 = this.b;
        if (iQ2 < i5) {
            g40.s(length2, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.b;
            if (size >= iQ2) {
                g40.s(objArr6.length - size, 0, iQ2, objArr6, objArr6);
            } else {
                g40.s(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.b;
                g40.s(0, size, iQ2, objArr7, objArr7);
            }
        } else if (length2 >= 0) {
            g40.s(length2, i5, iQ2, objArr5, objArr5);
        } else {
            length2 += objArr5.length;
            int i6 = iQ2 - i5;
            int length3 = objArr5.length - length2;
            if (length3 >= i6) {
                g40.s(length2, i5, iQ2, objArr5, objArr5);
            } else {
                g40.s(length2, i5, i5 + length3, objArr5, objArr5);
                Object[] objArr8 = this.b;
                g40.s(0, this.a + length3, iQ2, objArr8, objArr8);
            }
        }
        this.a = length2;
        f(o(iQ2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        r();
        h(this.c + 1);
        int length = this.a;
        if (length == 0) {
            Object[] objArr = this.b;
            objArr.getClass();
            length = objArr.length;
        }
        int i = length - 1;
        this.a = i;
        this.b[i] = obj;
        this.c++;
    }

    public final void addLast(Object obj) {
        r();
        h(a() + 1);
        this.b[q(a() + this.a)] = obj;
        this.c = a() + 1;
    }

    @Override // defpackage.s3
    public final Object c(int i) {
        int i2 = this.c;
        if (i < 0 || i >= i2) {
            lo3.g(xf6.h("index: ", i, i2, ", size: "));
            return null;
        }
        if (i == a() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        r();
        int iQ = q(this.a + i);
        Object[] objArr = this.b;
        Object obj = objArr[iQ];
        int i3 = this.c >> 1;
        int i4 = this.a;
        if (i < i3) {
            if (iQ >= i4) {
                g40.s(i4 + 1, i4, iQ, objArr, objArr);
            } else {
                g40.s(1, 0, iQ, objArr, objArr);
                Object[] objArr2 = this.b;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.a;
                g40.s(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.b;
            int i6 = this.a;
            objArr3[i6] = null;
            this.a = l(i6);
        } else {
            int iQ2 = q((a() - 1) + i4);
            Object[] objArr4 = this.b;
            if (iQ <= iQ2) {
                g40.s(iQ, iQ + 1, iQ2 + 1, objArr4, objArr4);
            } else {
                g40.s(iQ, iQ + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.b;
                objArr5[objArr5.length - 1] = objArr5[0];
                g40.s(0, 1, iQ2 + 1, objArr5, objArr5);
            }
            this.b[iQ2] = null;
        }
        this.c--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            r();
            p(this.a, q(a() + this.a));
        }
        this.a = 0;
        this.c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void f(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.b.length;
        while (i < length && it.hasNext()) {
            this.b[i] = it.next();
            i++;
        }
        int i2 = this.a;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.b[i3] = it.next();
        }
        this.c = collection.size() + this.c;
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.b[this.a];
        }
        zq9.j("ArrayDeque is empty.");
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int iA = a();
        if (i >= 0 && i < iA) {
            return this.b[q(this.a + i)];
        }
        lo3.g(xf6.h("index: ", i, iA, ", size: "));
        return null;
    }

    public final void h(int i) {
        if (i < 0) {
            in3.j("Deque is too big.");
            return;
        }
        Object[] objArr = this.b;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == d) {
            if (i < 10) {
                i = 10;
            }
            this.b = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        g40.s(0, this.a, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.b;
        int length2 = objArr3.length;
        int i3 = this.a;
        g40.s(length2 - i3, 0, i3, objArr3, objArr2);
        this.a = 0;
        this.b = objArr2;
    }

    public final Object i() {
        if (isEmpty()) {
            return null;
        }
        return this.b[this.a];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iQ = q(a() + this.a);
        int length = this.a;
        if (length < iQ) {
            while (length < iQ) {
                if (x16.d(obj, this.b[length])) {
                    i = this.a;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (isEmpty() || (length = this.a) < iQ) {
            return -1;
        }
        int length2 = this.b.length;
        while (length < length2) {
            if (x16.d(obj, this.b[length])) {
                i = this.a;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iQ; i2++) {
            if (x16.d(obj, this.b[i2])) {
                length = i2 + this.b.length;
                i = this.a;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    public final int l(int i) {
        Object[] objArr = this.b;
        objArr.getClass();
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            zq9.j("ArrayDeque is empty.");
            return null;
        }
        return this.b[q((size() - 1) + this.a)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr;
        int length;
        int i;
        int iQ = q(this.c + this.a);
        int i2 = this.a;
        if (i2 < iQ) {
            length = iQ - 1;
            if (i2 <= length) {
                while (!x16.d(obj, this.b[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.a;
                return length - i;
            }
            return -1;
        }
        if (!isEmpty() && this.a >= iQ) {
            do {
                iQ--;
                objArr = this.b;
                if (-1 >= iQ) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.a;
                    if (i3 <= length) {
                        while (!x16.d(obj, this.b[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.a;
                    }
                }
                return length - i;
            } while (!x16.d(obj, objArr[iQ]));
            length = iQ + this.b.length;
            i = this.a;
            return length - i;
        }
        return -1;
    }

    public final Object n() {
        if (isEmpty()) {
            return null;
        }
        return this.b[q((size() - 1) + this.a)];
    }

    public final int o(int i) {
        return i < 0 ? i + this.b.length : i;
    }

    public final void p(int i, int i2) {
        Object[] objArr = this.b;
        if (i < i2) {
            g40.x(i, i2, null, objArr);
        } else {
            g40.x(i, objArr.length, null, objArr);
            g40.x(0, i2, null, this.b);
        }
    }

    public final int q(int i) {
        Object[] objArr = this.b;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final void r() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        c(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iQ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iQ2 = q(a() + this.a);
            int i = this.a;
            if (i < iQ2) {
                iQ = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iQ2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.b[iQ] = obj;
                        iQ++;
                    }
                    i++;
                }
                g40.x(iQ, iQ2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.b[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iQ = q(i2);
                for (int i3 = 0; i3 < iQ2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.b[iQ] = obj3;
                        iQ = l(iQ);
                    }
                }
                z = z2;
            }
            if (z) {
                r();
                this.c = o(iQ - this.a);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            zq9.j("ArrayDeque is empty.");
            return null;
        }
        r();
        Object[] objArr = this.b;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = l(i);
        this.c = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            zq9.j("ArrayDeque is empty.");
            return null;
        }
        r();
        int iQ = q((size() - 1) + this.a);
        Object[] objArr = this.b;
        Object obj = objArr[iQ];
        objArr[iQ] = null;
        this.c = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        g6f.c(i, i2, this.c);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.c) {
            clear();
            return;
        }
        if (i3 == 1) {
            c(i);
            return;
        }
        r();
        int i4 = this.c - i2;
        int i5 = this.a;
        if (i < i4) {
            int iQ = q((i - 1) + i5);
            int iQ2 = q(this.a + (i2 - 1));
            while (i > 0) {
                int i6 = iQ + 1;
                int iMin = Math.min(i, Math.min(i6, iQ2 + 1));
                Object[] objArr = this.b;
                int i7 = iQ2 - iMin;
                int i8 = iQ - iMin;
                g40.s(i7 + 1, i8 + 1, i6, objArr, objArr);
                iQ = o(i8);
                iQ2 = o(i7);
                i -= iMin;
            }
            int iQ3 = q(this.a + i3);
            p(this.a, iQ3);
            this.a = iQ3;
        } else {
            int iQ4 = q(i5 + i2);
            int iQ5 = q(this.a + i);
            int i9 = this.c;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.b;
                i2 = Math.min(i9, Math.min(objArr2.length - iQ4, objArr2.length - iQ5));
                Object[] objArr3 = this.b;
                int i10 = iQ4 + i2;
                g40.s(iQ5, iQ4, i10, objArr3, objArr3);
                iQ4 = q(i10);
                iQ5 = q(iQ5 + i2);
            }
            int iQ6 = q(this.c + this.a);
            p(o(iQ6 - i3), iQ6);
        }
        this.c -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iQ;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.b.length != 0) {
            int iQ2 = q(a() + this.a);
            int i = this.a;
            if (i < iQ2) {
                iQ = i;
                while (true) {
                    objArr = this.b;
                    if (i >= iQ2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.b[iQ] = obj;
                        iQ++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                g40.x(iQ, iQ2, null, objArr);
            } else {
                int length = this.b.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.b;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.b[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iQ = q(i2);
                for (int i3 = 0; i3 < iQ2; i3++) {
                    Object[] objArr3 = this.b;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.b[iQ] = obj3;
                        iQ = l(iQ);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                r();
                this.c = o(iQ - this.a);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iA = a();
        if (i < 0 || i >= iA) {
            lo3.g(xf6.h("index: ", i, iA, ", size: "));
            return null;
        }
        int iQ = q(this.a + i);
        Object[] objArr = this.b;
        Object obj2 = objArr[iQ];
        objArr[iQ] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.c;
        if (length < i) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            objNewInstance.getClass();
            objArr = (Object[]) objNewInstance;
        }
        int iQ = q(this.c + this.a);
        int i2 = this.a;
        if (i2 < iQ) {
            g40.u(i2, iQ, 2, this.b, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.b;
            g40.s(0, this.a, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.b;
            g40.s(objArr3.length - this.a, 0, iQ, objArr3, objArr);
        }
        int i3 = this.c;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public o30() {
        this.b = d;
    }

    public o30(Collection collection) {
        collection.getClass();
        Object[] array = collection.toArray(new Object[0]);
        this.b = array;
        this.c = array.length;
        if (array.length == 0) {
            this.b = d;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        r();
        h(collection.size() + a());
        f(q(a() + this.a), collection);
        return true;
    }
}
