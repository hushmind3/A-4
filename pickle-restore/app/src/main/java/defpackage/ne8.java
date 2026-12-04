package defpackage;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ne8 implements Comparable {
    public static final String b;
    public final j41 a;

    static {
        String str = File.separator;
        str.getClass();
        b = str;
    }

    public ne8(j41 j41Var) {
        j41Var.getClass();
        this.a = j41Var;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int iC = f.c(this);
        j41 j41Var = this.a;
        if (iC == -1) {
            iC = 0;
        } else if (iC < j41Var.d() && j41Var.i(iC) == 92) {
            iC++;
        }
        int iD = j41Var.d();
        int i = iC;
        while (iC < iD) {
            if (j41Var.i(iC) == 47 || j41Var.i(iC) == 92) {
                arrayList.add(j41Var.o(i, iC));
                i = iC + 1;
            }
            iC++;
        }
        if (i < j41Var.d()) {
            arrayList.add(j41Var.o(i, j41Var.d()));
        }
        return arrayList;
    }

    public final String b() {
        j41 j41Var = f.a;
        j41 j41VarP = this.a;
        int iK = j41.k(j41VarP, j41Var);
        if (iK == -1) {
            iK = j41.k(j41VarP, f.b);
        }
        if (iK != -1) {
            j41VarP = j41.p(j41VarP, iK + 1, 0, 2);
        } else if (f() != null && j41VarP.d() == 2) {
            j41VarP = j41.d;
        }
        return j41VarP.s();
    }

    public final ne8 c() {
        j41 j41Var = f.d;
        j41 j41Var2 = this.a;
        if (x16.d(j41Var2, j41Var)) {
            return null;
        }
        j41 j41Var3 = f.a;
        if (x16.d(j41Var2, j41Var3)) {
            return null;
        }
        j41 j41Var4 = f.b;
        if (x16.d(j41Var2, j41Var4)) {
            return null;
        }
        j41 j41Var5 = f.e;
        j41Var2.getClass();
        j41Var5.getClass();
        int iD = j41Var2.d();
        byte[] bArr = j41Var5.a;
        if (j41Var2.l(iD - bArr.length, j41Var5, bArr.length) && (j41Var2.d() == 2 || j41Var2.l(j41Var2.d() - 3, j41Var3, 1) || j41Var2.l(j41Var2.d() - 3, j41Var4, 1))) {
            return null;
        }
        int iK = j41.k(j41Var2, j41Var3);
        if (iK == -1) {
            iK = j41.k(j41Var2, j41Var4);
        }
        if (iK == 2 && f() != null) {
            if (j41Var2.d() == 3) {
                return null;
            }
            return new ne8(j41.p(j41Var2, 0, 3, 1));
        }
        if (iK == 1) {
            j41Var4.getClass();
            if (j41Var2.l(0, j41Var4, j41Var4.d())) {
                return null;
            }
        }
        if (iK != -1 || f() == null) {
            if (iK == -1) {
                return new ne8(j41Var);
            }
            return iK == 0 ? new ne8(j41.p(j41Var2, 0, 1, 1)) : new ne8(j41.p(j41Var2, 0, iK, 1));
        }
        if (j41Var2.d() == 2) {
            return null;
        }
        return new ne8(j41.p(j41Var2, 0, 2, 1));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ne8 ne8Var = (ne8) obj;
        ne8Var.getClass();
        return this.a.compareTo(ne8Var.a);
    }

    public final ne8 d(ne8 ne8Var) {
        ne8Var.getClass();
        j41 j41Var = ne8Var.a;
        int iC = f.c(this);
        j41 j41Var2 = this.a;
        ne8 ne8Var2 = iC == -1 ? null : new ne8(j41Var2.o(0, iC));
        int iC2 = f.c(ne8Var);
        if (!x16.d(ne8Var2, iC2 == -1 ? null : new ne8(j41Var.o(0, iC2)))) {
            aw7.u("Paths of different roots cannot be relative to each other: ", this, " and ", ne8Var);
            return null;
        }
        ArrayList arrayListA = a();
        ArrayList arrayListA2 = ne8Var.a();
        int iMin = Math.min(arrayListA.size(), arrayListA2.size());
        int i = 0;
        while (i < iMin && x16.d(arrayListA.get(i), arrayListA2.get(i))) {
            i++;
        }
        if (i == iMin && j41Var2.d() == j41Var.d()) {
            return tb6.b(".");
        }
        if (arrayListA2.subList(i, arrayListA2.size()).indexOf(f.e) != -1) {
            aw7.u("Impossible relative path to resolve: ", this, " and ", ne8Var);
            return null;
        }
        if (x16.d(j41Var, f.d)) {
            return this;
        }
        f11 f11Var = new f11();
        j41 j41VarB = f.b(ne8Var);
        if (j41VarB == null && (j41VarB = f.b(this)) == null) {
            j41VarB = f.f(b);
        }
        int size = arrayListA2.size();
        for (int i2 = i; i2 < size; i2++) {
            f11Var.x0(f.e);
            f11Var.x0(j41VarB);
        }
        int size2 = arrayListA.size();
        while (i < size2) {
            f11Var.x0((j41) arrayListA.get(i));
            f11Var.x0(j41VarB);
            i++;
        }
        return f.d(f11Var, false);
    }

    public final ne8 e(String str) {
        str.getClass();
        f11 f11Var = new f11();
        f11Var.G0(str);
        return f.a(this, f.d(f11Var, false), false);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ne8) && x16.d(((ne8) obj).a, this.a);
    }

    public final Character f() {
        j41 j41Var = f.a;
        j41 j41Var2 = this.a;
        if (j41.g(j41Var2, j41Var) != -1 || j41Var2.d() < 2 || j41Var2.i(1) != 58) {
            return null;
        }
        char cI = (char) j41Var2.i(0);
        if (('a' > cI || cI >= '{') && ('A' > cI || cI >= '[')) {
            return null;
        }
        return Character.valueOf(cI);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final File toFile() {
        return new File(this.a.s());
    }

    public final String toString() {
        return this.a.s();
    }
}
