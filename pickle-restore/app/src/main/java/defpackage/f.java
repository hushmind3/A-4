package defpackage;

import java.io.EOFException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final j41 a;
    public static final j41 b;
    public static final j41 c;
    public static final j41 d;
    public static final j41 e;

    static {
        j41 j41Var = j41.d;
        a = e2f.m("/");
        b = e2f.m("\\");
        c = e2f.m("/\\");
        d = e2f.m(".");
        e = e2f.m("..");
    }

    public static final ne8 a(ne8 ne8Var, ne8 ne8Var2, boolean z) {
        ne8Var2.getClass();
        if (c(ne8Var2) != -1 || ne8Var2.f() != null) {
            return ne8Var2;
        }
        j41 j41VarB = b(ne8Var);
        if (j41VarB == null && (j41VarB = b(ne8Var2)) == null) {
            j41VarB = f(ne8.b);
        }
        f11 f11Var = new f11();
        f11Var.x0(ne8Var.a);
        if (f11Var.b > 0) {
            f11Var.x0(j41VarB);
        }
        f11Var.x0(ne8Var2.a);
        return d(f11Var, z);
    }

    public static final j41 b(ne8 ne8Var) {
        j41 j41Var = ne8Var.a;
        j41 j41Var2 = a;
        if (j41.g(j41Var, j41Var2) != -1) {
            return j41Var2;
        }
        j41 j41Var3 = ne8Var.a;
        j41 j41Var4 = b;
        if (j41.g(j41Var3, j41Var4) != -1) {
            return j41Var4;
        }
        return null;
    }

    public static final int c(ne8 ne8Var) {
        j41 j41Var = ne8Var.a;
        if (j41Var.d() != 0) {
            if (j41Var.i(0) != 47) {
                if (j41Var.i(0) == 92) {
                    if (j41Var.d() > 2 && j41Var.i(1) == 92) {
                        j41 j41Var2 = b;
                        j41Var2.getClass();
                        int iF = j41Var.f(j41Var2.h(), 2);
                        return iF == -1 ? j41Var.d() : iF;
                    }
                } else if (j41Var.d() > 2 && j41Var.i(1) == 58 && j41Var.i(2) == 92) {
                    char cI = (char) j41Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0119  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0110 A[EDGE_INSN: B:98:0x0110->B:81:0x0110 BREAK  A[LOOP:1: B:53:0x00ab->B:112:0x00ab], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00fe A[SYNTHETIC] */
    public static final ne8 d(f11 f11Var, boolean z) throws EOFException {
        j41 j41Var;
        long j;
        char cU;
        boolean z2;
        ArrayList arrayList;
        boolean zQ;
        j41 j41Var2;
        int size;
        int i;
        long jW;
        j41 j41VarJ;
        j41 j41Var3;
        f11 f11Var2 = new f11();
        j41 j41VarE = null;
        int i2 = 0;
        while (true) {
            if (!f11Var.n(0L, a)) {
                j41Var = b;
                if (!f11Var.n(0L, j41Var)) {
                    break;
                }
            }
            byte b2 = f11Var.readByte();
            if (j41VarE == null) {
                j41VarE = e(b2);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && x16.d(j41VarE, j41Var);
        j41 j41Var4 = c;
        if (z3) {
            j41VarE.getClass();
            f11Var2.x0(j41VarE);
            f11Var2.x0(j41VarE);
        } else {
            if (i2 <= 0) {
                long jW2 = f11Var.w(j41Var4);
                if (j41VarE == null) {
                    j41VarE = jW2 == -1 ? f(ne8.b) : e(f11Var.u(jW2));
                }
                if (x16.d(j41VarE, j41Var) && f11Var.b >= 2) {
                    j = -1;
                    if (f11Var.u(1L) == 58 && (('a' <= (cU = (char) f11Var.u(0L)) && cU < '{') || ('A' <= cU && cU < '['))) {
                        if (jW2 == 2) {
                            f11Var2.i0(f11Var, 3L);
                        } else {
                            f11Var2.i0(f11Var, 2L);
                        }
                    }
                }
                if (f11Var2.b > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList = new ArrayList();
                while (true) {
                    zQ = f11Var.q();
                    j41Var2 = d;
                    if (!zQ) {
                        break;
                    }
                    jW = f11Var.w(j41Var4);
                    if (jW == j) {
                        j41VarJ = f11Var.j(f11Var.b);
                    } else {
                        j41VarJ = f11Var.j(jW);
                        f11Var.readByte();
                    }
                    j41Var3 = e;
                    if (x16.d(j41VarJ, j41Var3)) {
                        if (z2 || !arrayList.isEmpty()) {
                            if (z || (!z2 && (arrayList.isEmpty() || x16.d(zs2.Q(arrayList), j41Var3)))) {
                                arrayList.add(j41VarJ);
                            } else if (!z3 || arrayList.size() != 1) {
                                et2.B(arrayList);
                            }
                        }
                    } else if (x16.d(j41VarJ, j41Var2) && !x16.d(j41VarJ, j41.d)) {
                        arrayList.add(j41VarJ);
                    }
                }
                size = arrayList.size();
                for (i = 0; i < size; i++) {
                    if (i > 0) {
                        f11Var2.x0(j41VarE);
                    }
                    f11Var2.x0((j41) arrayList.get(i));
                }
                if (f11Var2.b == 0) {
                    f11Var2.x0(j41Var2);
                }
                return new ne8(f11Var2.j(f11Var2.b));
            }
            j41VarE.getClass();
            f11Var2.x0(j41VarE);
        }
        j = -1;
        if (f11Var2.b > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zQ = f11Var.q();
            j41Var2 = d;
            if (!zQ) {
                break;
                break;
            }
            jW = f11Var.w(j41Var4);
            if (jW == j) {
                j41VarJ = f11Var.j(f11Var.b);
            } else {
                j41VarJ = f11Var.j(jW);
                f11Var.readByte();
            }
            j41Var3 = e;
            if (x16.d(j41VarJ, j41Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(j41VarJ);
            } else if (x16.d(j41VarJ, j41Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                f11Var2.x0(j41VarE);
            }
            f11Var2.x0((j41) arrayList.get(i));
        }
        if (f11Var2.b == 0) {
            f11Var2.x0(j41Var2);
        }
        return new ne8(f11Var2.j(f11Var2.b));
    }

    public static final j41 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        in3.n(by8.j(b2, "not a directory separator: "));
        return null;
    }

    public static final j41 f(String str) {
        if (x16.d(str, "/")) {
            return a;
        }
        if (x16.d(str, "\\")) {
            return b;
        }
        in3.n(ig0.i("not a directory separator: ", str));
        return null;
    }
}
