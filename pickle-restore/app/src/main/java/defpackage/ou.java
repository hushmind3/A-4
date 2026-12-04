package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ou implements CharSequence {
    public final List a;
    public final String b;
    public final ArrayList c;
    public final ArrayList d;

    static {
        ss9 ss9Var = ws9.a;
    }

    public ou(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.a = list;
        this.b = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                nu nuVar = (nu) list.get(i);
                Object obj = nuVar.a;
                if (obj instanceof ywa) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(nuVar);
                } else if (obj instanceof dc8) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(nuVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.c = arrayList;
        this.d = arrayList2;
        List listF0 = arrayList2 != null ? zs2.f0(arrayList2, new e25(7)) : null;
        if (listF0 == null || listF0.isEmpty()) {
            return;
        }
        int i2 = ((nu) zs2.H(listF0)).c;
        aq7 aq7Var = ew5.a;
        aq7 aq7Var2 = new aq7(1);
        aq7Var2.a(i2);
        int size2 = listF0.size();
        for (int i3 = 1; i3 < size2; i3++) {
            nu nuVar2 = (nu) listF0.get(i3);
            while (true) {
                int i4 = aq7Var2.b;
                if (i4 == 0) {
                    break;
                }
                if (i4 == 0) {
                    zq9.j("IntList is empty.");
                    throw null;
                }
                int i5 = aq7Var2.a[i4 - 1];
                int i6 = nuVar2.b;
                int i7 = nuVar2.c;
                if (i6 < i5) {
                    if (i7 > i5) {
                        hu5.a("Paragraph overlap not allowed, end " + i7 + " should be less than or equal to " + i5);
                        break;
                    }
                    break;
                }
                aq7Var2.d(i4 - 1);
            }
            aq7Var2.a(nuVar2.c);
        }
    }

    public final List a(int i) {
        List list = this.a;
        if (list == null) {
            return vj4.a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            nu nuVar = (nu) obj;
            if ((nuVar.a instanceof qp6) && pu.c(0, i, nuVar.b, nuVar.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List b(int i, String str) {
        List list = this.a;
        if (list == null) {
            return vj4.a;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            nu nuVar = (nu) list.get(i2);
            Object obj = nuVar.a;
            int i3 = nuVar.c;
            int i4 = nuVar.b;
            String str2 = nuVar.d;
            if ((obj instanceof t3b) && str.equals(str2) && pu.c(0, i, i4, i3)) {
                Object obj2 = nuVar.a;
                obj2.getClass();
                arrayList.add(new nu(i4, i3, ((t3b) obj2).a, str2));
            }
        }
        return arrayList;
    }

    public final ou c(Function1 function1) {
        mu muVar = new mu(this);
        ArrayList arrayList = muVar.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            nu nuVar = (nu) function1.invoke(((lu) arrayList.get(i)).a(Integer.MIN_VALUE));
            arrayList.set(i, new lu(nuVar.b, nuVar.c, nuVar.a, nuVar.d));
        }
        return muVar.l();
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.b.charAt(i);
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final ou subSequence(int i, int i2) {
        if (!(i <= i2)) {
            hu5.a("start (" + i + ") should be less or equal to end (" + i2 + ')');
        }
        String str = this.b;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        ou ouVar = pu.a;
        if (i > i2) {
            hu5.a("start (" + i + ") should be less than or equal to end (" + i2 + ')');
        }
        List list = this.a;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                nu nuVar = (nu) list.get(i3);
                int i4 = nuVar.b;
                int i5 = nuVar.c;
                if (pu.c(i, i2, i4, i5)) {
                    arrayList2.add(new nu(Math.max(i, nuVar.b) - i, Math.min(i2, i5) - i, nuVar.a, nuVar.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new ou(arrayList, strSubstring);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou)) {
            return false;
        }
        ou ouVar = (ou) obj;
        return x16.d(this.b, ouVar.b) && x16.d(this.a, ouVar.a);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        List list = this.a;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.b.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ou(String str, List list, List list2) {
        ou ouVar = pu.a;
        if (list.isEmpty() && list2.isEmpty()) {
            list = null;
        } else if (!list2.isEmpty()) {
            if (list.isEmpty()) {
                list = list2;
            } else {
                ArrayList arrayList = new ArrayList(list2.size() + list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add((nu) list.get(i));
                }
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList.add((nu) list2.get(i2));
                }
                list = arrayList;
            }
        }
        this(list, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ou(int i, String str, ArrayList arrayList) {
        int i2 = i & 2;
        vj4 vj4Var = vj4.a;
        this(str, i2 != 0 ? vj4Var : arrayList, vj4Var);
    }

    public /* synthetic */ ou(String str) {
        this(str, vj4.a);
    }

    public ou(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
