package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gnb {
    public static final dnb a = new dnb();

    static {
        m1c.C(0);
        m1c.C(1);
        m1c.C(2);
    }

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, enb enbVar, fnb fnbVar, int i2, boolean z) {
        int i3 = f(i, enbVar, false).c;
        if (m(i3, fnbVar, 0L).m != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, fnbVar, 0L).l;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        zq9.o();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this != obj) {
            if (obj instanceof gnb) {
                gnb gnbVar = (gnb) obj;
                if (gnbVar.o() == o() && gnbVar.h() == h()) {
                    fnb fnbVar = new fnb();
                    enb enbVar = new enb();
                    fnb fnbVar2 = new fnb();
                    enb enbVar2 = new enb();
                    for (int i = 0; i < o(); i++) {
                        if (m(i, fnbVar, 0L).equals(gnbVar.m(i, fnbVar2, 0L))) {
                        }
                    }
                    for (int i2 = 0; i2 < h(); i2++) {
                        if (f(i2, enbVar, true).equals(gnbVar.f(i2, enbVar2, true))) {
                        }
                    }
                    int iA = a(true);
                    if (iA == gnbVar.a(true) && (iC = c(true)) == gnbVar.c(true)) {
                        while (iA != iC) {
                            int iE = e(iA, 0, true);
                            if (iE == gnbVar.e(iA, 0, true)) {
                                iA = iE;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract enb f(int i, enb enbVar, boolean z);

    public enb g(Object obj, enb enbVar) {
        return f(b(obj), enbVar, true);
    }

    public abstract int h();

    public int hashCode() {
        fnb fnbVar = new fnb();
        enb enbVar = new enb();
        int iO = o() + 217;
        for (int i = 0; i < o(); i++) {
            iO = (iO * 31) + m(i, fnbVar, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i2 = 0; i2 < h(); i2++) {
            iH = (iH * 31) + f(i2, enbVar, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            iH = (iH * 31) + iA;
            iA = e(iA, 0, true);
        }
        return iH;
    }

    public final Pair i(fnb fnbVar, enb enbVar, int i, long j) {
        Pair pairJ = j(fnbVar, enbVar, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(fnb fnbVar, enb enbVar, int i, long j, long j2) {
        q4f.j(i, o());
        m(i, fnbVar, j2);
        if (j == -9223372036854775807L) {
            j = fnbVar.j;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = fnbVar.l;
        f(i2, enbVar, false);
        while (i2 < fnbVar.m && enbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, enbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, enbVar, true);
        long jMin = j - enbVar.e;
        long j3 = enbVar.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = enbVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        zq9.o();
        return 0;
    }

    public abstract Object l(int i);

    public abstract fnb m(int i, fnb fnbVar, long j);

    public final void n(int i, fnb fnbVar) {
        m(i, fnbVar, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
