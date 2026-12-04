package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class d54 implements AutoCloseable {
    public static final v89 F1 = new v89("[a-z0-9_-]{1,120}");
    public boolean A1;
    public boolean B1;
    public boolean C1;
    public boolean D1;
    public final b54 E1;
    public final Object X;
    public long Y;
    public int Z;
    public final ne8 a;
    public final long b;
    public final ne8 c;
    public final ne8 d;
    public final ne8 e;
    public final LinkedHashMap f;
    public final kotlinx.coroutines.CoroutineScope g;
    public j59 y1;
    public boolean z1;

    public d54(long j, xv4 xv4Var, ne8 ne8Var) {
        this.a = ne8Var;
        this.b = j;
        if (j <= 0) {
            in3.n("maxSize <= 0");
            throw null;
        }
        this.c = ne8Var.e("journal");
        this.d = ne8Var.e("journal.tmp");
        this.e = ne8Var.e("journal.bkp");
        this.f = new LinkedHashMap(0, 0.75f, true);
        k7b k7bVarB = uhe.b();
        as3 as3Var = j54.a;
        pq3 pq3Var = pq3.c;
        oe3 oe3Var = pe3.b;
        this.g = zye.a(nye.C(k7bVarB, pq3Var.t(1)));
        this.X = new Object();
        this.E1 = new b54(xv4Var);
    }

    public static void B(String str) {
        if (F1.e(str)) {
            return;
        }
        in3.m(by8.m("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    public final void C() {
        synchronized (this.X) {
            try {
                j59 j59Var = this.y1;
                if (j59Var != null) {
                    j59Var.close();
                }
                pna pnaVarB = this.E1.B(this.d, false);
                pnaVarB.getClass();
                j59 j59Var2 = new j59(pnaVarB);
                try {
                    j59Var2.L("libcore.io.DiskLruCache");
                    j59Var2.writeByte(10);
                    j59Var2.L("1");
                    j59Var2.writeByte(10);
                    j59Var2.c(3L);
                    j59Var2.writeByte(10);
                    j59Var2.c(2L);
                    j59Var2.writeByte(10);
                    j59Var2.writeByte(10);
                    for (z44 z44Var : this.f.values()) {
                        if (z44Var.g != null) {
                            j59Var2.L("DIRTY");
                            j59Var2.writeByte(32);
                            j59Var2.L(z44Var.a);
                            j59Var2.writeByte(10);
                        } else {
                            j59Var2.L("CLEAN");
                            j59Var2.writeByte(32);
                            j59Var2.L(z44Var.a);
                            for (long j : z44Var.b) {
                                j59Var2.writeByte(32);
                                j59Var2.c(j);
                            }
                            j59Var2.writeByte(10);
                        }
                    }
                    try {
                        j59Var2.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        j59Var2.close();
                    } catch (Throwable th3) {
                        a5f.b(th, th3);
                    }
                }
                if (th != null) {
                    throw th;
                }
                boolean zP = this.E1.p(this.c);
                b54 b54Var = this.E1;
                if (zP) {
                    b54Var.c.c(this.c, this.e);
                    this.E1.c.c(this.d, this.c);
                    this.E1.i(this.e);
                } else {
                    b54Var.c.c(this.d, this.c);
                }
                this.y1 = l();
                this.Z = 0;
                this.z1 = false;
                this.D1 = false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0116 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:24:0x0040, B:27:0x005a, B:29:0x006e, B:31:0x007e, B:33:0x0085, B:28:0x0063, B:37:0x00a5, B:39:0x00ac, B:42:0x00b1, B:44:0x00c2, B:47:0x00c7, B:52:0x0102, B:54:0x010d, B:58:0x0116, B:48:0x00df, B:50:0x00f4, B:51:0x00ff, B:36:0x0095, B:61:0x011b, B:62:0x0122), top: B:65:0x0003 }] */
    public final void a(v20 v20Var, boolean z) {
        synchronized (this.X) {
            z44 z44Var = (z44) v20Var.c;
            if (!x16.d(z44Var.g, v20Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || z44Var.f) {
                for (int i = 0; i < 2; i++) {
                    this.E1.l((ne8) z44Var.d.get(i));
                }
            } else {
                for (int i2 = 0; i2 < 2; i2++) {
                    if (((boolean[]) v20Var.d)[i2] && !this.E1.p((ne8) z44Var.d.get(i2))) {
                        v20Var.k(false);
                        return;
                    }
                }
                for (int i3 = 0; i3 < 2; i3++) {
                    ne8 ne8Var = (ne8) z44Var.d.get(i3);
                    ne8 ne8Var2 = (ne8) z44Var.c.get(i3);
                    boolean zP = this.E1.p(ne8Var);
                    b54 b54Var = this.E1;
                    if (zP) {
                        ne8Var2.getClass();
                        b54Var.c.c(ne8Var, ne8Var2);
                    } else {
                        a6f.G(b54Var, (ne8) z44Var.c.get(i3));
                    }
                    long j = z44Var.b[i3];
                    Long l = (Long) this.E1.t(ne8Var2).f;
                    long jLongValue = l != null ? l.longValue() : 0L;
                    z44Var.b[i3] = jLongValue;
                    this.Y = (this.Y - j) + jLongValue;
                }
            }
            z44Var.g = null;
            if (z44Var.f) {
                u(z44Var);
                return;
            }
            this.Z++;
            j59 j59Var = this.y1;
            j59Var.getClass();
            if (z || z44Var.e) {
                z44Var.e = true;
                j59Var.L("CLEAN");
                j59Var.writeByte(32);
                j59Var.L(z44Var.a);
                for (long j2 : z44Var.b) {
                    j59Var.writeByte(32);
                    j59Var.c(j2);
                }
                j59Var.writeByte(10);
            } else {
                this.f.remove(z44Var.a);
                j59Var.L("REMOVE");
                j59Var.writeByte(32);
                j59Var.L(z44Var.a);
                j59Var.writeByte(10);
            }
            j59Var.flush();
            if (this.Y > this.b) {
                i();
            } else if (this.Z >= 2000) {
                i();
            }
        }
    }

    public final v20 c(String str) {
        synchronized (this.X) {
            if (this.B1) {
                throw new IllegalStateException("cache is closed");
            }
            B(str);
            h();
            z44 z44Var = (z44) this.f.get(str);
            if ((z44Var != null ? z44Var.g : null) != null) {
                return null;
            }
            if (z44Var != null && z44Var.h != 0) {
                return null;
            }
            if (!this.C1 && !this.D1) {
                j59 j59Var = this.y1;
                j59Var.getClass();
                j59Var.L("DIRTY");
                j59Var.writeByte(32);
                j59Var.L(str);
                j59Var.writeByte(10);
                j59Var.flush();
                if (this.z1) {
                    return null;
                }
                if (z44Var == null) {
                    z44Var = new z44(this, str);
                    this.f.put(str, z44Var);
                }
                v20 v20Var = new v20(this, z44Var);
                z44Var.g = v20Var;
                return v20Var;
            }
            i();
            return null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.X) {
            try {
                if (this.A1 && !this.B1) {
                    for (z44 z44Var : (z44[]) this.f.values().toArray(new z44[0])) {
                        v20 v20Var = z44Var.g;
                        if (v20Var != null) {
                            z44 z44Var2 = (z44) v20Var.c;
                            if (x16.d(z44Var2.g, v20Var)) {
                                z44Var2.f = true;
                            }
                        }
                    }
                    z();
                    zye.d(this.g, null);
                    j59 j59Var = this.y1;
                    j59Var.getClass();
                    j59Var.close();
                    this.y1 = null;
                    this.B1 = true;
                    return;
                }
                this.B1 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final a54 f(String str) {
        a54 a54VarA;
        synchronized (this.X) {
            if (this.B1) {
                throw new IllegalStateException("cache is closed");
            }
            B(str);
            h();
            z44 z44Var = (z44) this.f.get(str);
            if (z44Var != null && (a54VarA = z44Var.a()) != null) {
                boolean z = true;
                this.Z++;
                j59 j59Var = this.y1;
                j59Var.getClass();
                j59Var.L("READ");
                j59Var.writeByte(32);
                j59Var.L(str);
                j59Var.writeByte(10);
                j59Var.flush();
                if (this.Z < 2000) {
                    z = false;
                }
                if (z) {
                    i();
                }
                return a54VarA;
            }
            return null;
        }
    }

    public final void h() {
        synchronized (this.X) {
            try {
                if (this.A1) {
                    return;
                }
                this.E1.i(this.d);
                if (this.E1.p(this.e)) {
                    boolean zP = this.E1.p(this.c);
                    b54 b54Var = this.E1;
                    ne8 ne8Var = this.e;
                    if (zP) {
                        b54Var.i(ne8Var);
                    } else {
                        b54Var.c.c(ne8Var, this.c);
                    }
                }
                if (this.E1.p(this.c)) {
                    try {
                        s();
                        p();
                        this.A1 = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            close();
                            a6f.I(this.E1, this.a);
                            this.B1 = false;
                            C();
                            this.A1 = true;
                        } catch (Throwable th) {
                            this.B1 = false;
                            throw th;
                        }
                    }
                }
                C();
                this.A1 = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void i() {
        qce.f(this.g, null, null, new g6(this, null, 15), 3);
    }

    public final j59 l() {
        return new j59(new fy3(this.E1.c.a(this.c), new xb2(this, 27), 1));
    }

    public final void p() {
        Iterator it = this.f.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            z44 z44Var = (z44) it.next();
            int i = 0;
            if (z44Var.g == null) {
                while (i < 2) {
                    j += z44Var.b[i];
                    i++;
                }
            } else {
                z44Var.g = null;
                while (i < 2) {
                    ne8 ne8Var = (ne8) z44Var.c.get(i);
                    b54 b54Var = this.E1;
                    b54Var.l(ne8Var);
                    b54Var.l((ne8) z44Var.d.get(i));
                    i++;
                }
                it.remove();
            }
        }
        this.Y = j;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    public final void s() throws Throwable {
        k59 k59VarB = r0f.b(this.E1.c.C(this.c));
        try {
            String strX = k59VarB.x(Long.MAX_VALUE);
            String strX2 = k59VarB.x(Long.MAX_VALUE);
            String strX3 = k59VarB.x(Long.MAX_VALUE);
            String strX4 = k59VarB.x(Long.MAX_VALUE);
            String strX5 = k59VarB.x(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strX) || !"1".equals(strX2) || !x16.d(String.valueOf(3), strX3) || !x16.d(String.valueOf(2), strX4) || strX5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strX + ", " + strX2 + ", " + strX3 + ", " + strX4 + ", " + strX5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    t(k59VarB.x(Long.MAX_VALUE));
                    i++;
                } catch (EOFException unused) {
                    this.Z = i - this.f.size();
                    if (k59VarB.q()) {
                        this.y1 = l();
                    } else {
                        C();
                    }
                    try {
                        k59VarB.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th == null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                k59VarB.close();
            } catch (Throwable th3) {
                a5f.b(th, th3);
            }
            if (th == null) {
                throw th;
            }
        }
    }

    public final void t(String str) throws IOException {
        String strSubstring;
        int iM = d4b.M(str, ' ', 0, 6);
        if (iM == -1) {
            cp4.n("unexpected journal line: ".concat(str));
            return;
        }
        int i = iM + 1;
        int iM2 = d4b.M(str, ' ', i, 4);
        LinkedHashMap linkedHashMap = this.f;
        if (iM2 == -1) {
            strSubstring = str.substring(i);
            if (iM == 6 && k4b.y(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iM2);
        }
        Object z44Var = linkedHashMap.get(strSubstring);
        if (z44Var == null) {
            z44Var = new z44(this, strSubstring);
            linkedHashMap.put(strSubstring, z44Var);
        }
        z44 z44Var2 = (z44) z44Var;
        if (iM2 == -1 || iM != 5 || !k4b.y(str, "CLEAN", false)) {
            if (iM2 == -1 && iM == 5 && k4b.y(str, "DIRTY", false)) {
                z44Var2.g = new v20(this, z44Var2);
                return;
            } else {
                if (iM2 == -1 && iM == 4 && k4b.y(str, "READ", false)) {
                    return;
                }
                cp4.n("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listC0 = d4b.c0(str.substring(iM2 + 1), new char[]{' '}, 6);
        z44Var2.e = true;
        z44Var2.g = null;
        if (listC0.size() != 2) {
            o1c.h(listC0, "unexpected journal line: ");
            return;
        }
        try {
            int size = listC0.size();
            for (int i2 = 0; i2 < size; i2++) {
                z44Var2.b[i2] = Long.parseLong((String) listC0.get(i2));
            }
        } catch (NumberFormatException unused) {
            o1c.h(listC0, "unexpected journal line: ");
        }
    }

    public final void u(z44 z44Var) {
        j59 j59Var;
        int i = z44Var.h;
        String str = z44Var.a;
        if (i > 0 && (j59Var = this.y1) != null) {
            j59Var.L("DIRTY");
            j59Var.writeByte(32);
            j59Var.L(str);
            j59Var.writeByte(10);
            j59Var.flush();
        }
        if (z44Var.h > 0 || z44Var.g != null) {
            z44Var.f = true;
            return;
        }
        for (int i2 = 0; i2 < 2; i2++) {
            this.E1.l((ne8) z44Var.c.get(i2));
            long j = this.Y;
            long[] jArr = z44Var.b;
            this.Y = j - jArr[i2];
            jArr[i2] = 0;
        }
        this.Z++;
        j59 j59Var2 = this.y1;
        if (j59Var2 != null) {
            j59Var2.L("REMOVE");
            j59Var2.writeByte(32);
            j59Var2.L(str);
            j59Var2.writeByte(10);
            j59Var2.flush();
        }
        this.f.remove(str);
        if (this.Z >= 2000) {
            i();
        }
    }

    public final void z() {
        while (this.Y > this.b) {
            for (z44 z44Var : this.f.values()) {
                if (!z44Var.f) {
                    u(z44Var);
                }
            }
            return;
        }
        this.C1 = false;
    }
}
