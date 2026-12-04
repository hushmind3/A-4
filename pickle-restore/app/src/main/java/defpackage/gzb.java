package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gzb {
    public e0c f;
    public final e0c g;
    public HashSet h;
    public e0c i;
    public cj0 j;
    public e0c k;
    public Rect l;
    public fe1 n;
    public fe1 o;
    public bea p;
    public bea q;
    public boolean a = false;
    public final HashSet b = new HashSet();
    public final Object c = new Object();
    public final Object d = new Object();
    public int e = 2;
    public Matrix m = new Matrix();

    public gzb(e0c e0cVar) {
        new zq9(this);
        this.p = bea.a();
        this.q = bea.a();
        this.g = e0cVar;
        this.i = e0cVar;
    }

    public void A(Matrix matrix) {
        this.m = new Matrix(matrix);
    }

    public void B(Rect rect) {
        this.l = rect;
    }

    public final void C(fe1 fe1Var) {
        z();
        synchronized (this.c) {
            try {
                fe1 fe1Var2 = this.n;
                if (fe1Var == fe1Var2) {
                    this.b.remove(fe1Var2);
                    this.n = null;
                }
                fe1 fe1Var3 = this.o;
                if (fe1Var == fe1Var3) {
                    this.b.remove(fe1Var3);
                    this.o = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
        }
        this.j = null;
        this.l = null;
        this.i = this.g;
        this.f = null;
        this.k = null;
    }

    public final void D(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.p = (bea) list.get(0);
        if (list.size() > 1) {
            this.q = (bea) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (pu3 pu3Var : ((bea) it.next()).b()) {
                if (pu3Var.j == null) {
                    pu3Var.j = getClass();
                }
            }
        }
    }

    public final void E(cj0 cj0Var, cj0 cj0Var2) {
        this.j = y(cj0Var, cj0Var2);
    }

    public final void a(xda xdaVar, cj0 cj0Var) {
        Range range = cj0.h;
        if (!range.equals(cj0Var.e)) {
            ((uq7) xdaVar.b.d).m(ci1.h, cj0Var.e);
            return;
        }
        synchronized (this.c) {
            try {
                fe1 fe1Var = this.n;
                fe1Var.getClass();
                ArrayList arrayListC = fe1Var.q().y().c(AeFpsRangeQuirk.class);
                boolean z = true;
                if (arrayListC.size() > 1) {
                    z = false;
                }
                u4f.a("There should not have more than one AeFpsRangeQuirk.", z);
                if (!arrayListC.isEmpty()) {
                    Range range2 = (Range) ((AeFpsRangeLegacyQuirk) ((AeFpsRangeQuirk) arrayListC.get(0))).a.getValue();
                    if (range2 != null) {
                        range = range2;
                    }
                    ((uq7) xdaVar.b.d).m(ci1.h, range);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(fe1 fe1Var, fe1 fe1Var2, e0c e0cVar, e0c e0cVar2) {
        synchronized (this.c) {
            this.n = fe1Var;
            this.o = fe1Var2;
            this.b.add(fe1Var);
            if (fe1Var2 != null) {
                this.b.add(fe1Var2);
            }
        }
        this.f = e0cVar;
        this.k = e0cVar2;
        this.i = p(fe1Var.q(), this.f, this.k);
        synchronized (this.d) {
        }
        s();
    }

    public final Size c() {
        cj0 cj0Var = this.j;
        if (cj0Var != null) {
            return cj0Var.a;
        }
        return null;
    }

    public final fe1 d() {
        fe1 fe1Var;
        synchronized (this.c) {
            fe1Var = this.n;
        }
        return fe1Var;
    }

    public final pc1 e() {
        synchronized (this.c) {
            try {
                fe1 fe1Var = this.n;
                if (fe1Var == null) {
                    return pc1.a;
                }
                return fe1Var.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String f() {
        fe1 fe1VarD = d();
        u4f.d(fe1VarD, "No camera attached to use case: " + this);
        return fe1VarD.q().g();
    }

    public abstract e0c g(boolean z, h0c h0cVar);

    public final String h() {
        String str = (String) this.i.a(seb.U, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int i(fe1 fe1Var, boolean z) {
        int iV = fe1Var.q().v(((sp5) this.i).F(0));
        return (fe1Var.o() || !z) ? iV : mrb.i(-iV);
    }

    public final fe1 j() {
        fe1 fe1Var;
        synchronized (this.c) {
            fe1Var = this.o;
        }
        return fe1Var;
    }

    public Set k(de1 de1Var) {
        return null;
    }

    public Set l() {
        return Collections.EMPTY_SET;
    }

    public abstract d0c m(h43 h43Var);

    public boolean n() {
        return this instanceof co5;
    }

    public final boolean o(fe1 fe1Var) {
        int iIntValue = ((Integer) ((sp5) this.i).a(sp5.H, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return fe1Var.e();
        }
        in3.h(by8.j(iIntValue, "Unknown mirrorMode: "));
        return false;
    }

    public final e0c p(de1 de1Var, e0c e0cVar, e0c e0cVar2) {
        uq7 uq7VarD;
        if (e0cVar2 != null) {
            uq7VarD = uq7.k(e0cVar2);
            uq7VarD.n(seb.U);
        } else {
            uq7VarD = uq7.d();
        }
        TreeMap treeMap = uq7VarD.a;
        gh0 gh0Var = sp5.E;
        e0c e0cVar3 = this.g;
        if (e0cVar3.i(gh0Var) || e0cVar3.i(sp5.I)) {
            gh0 gh0Var2 = sp5.M;
            if (treeMap.containsKey(gh0Var2)) {
                uq7VarD.n(gh0Var2);
            }
        }
        gh0 gh0Var3 = sp5.M;
        if (e0cVar3.i(gh0Var3)) {
            gh0 gh0Var4 = sp5.K;
            if (treeMap.containsKey(gh0Var4) && ((uc9) e0cVar3.e(gh0Var3)).b != null) {
                uq7VarD.n(gh0Var4);
            }
        }
        Iterator it = e0cVar3.c().iterator();
        while (it.hasNext()) {
            h43.r(uq7VarD, uq7VarD, e0cVar3, (gh0) it.next());
        }
        if (e0cVar != null) {
            for (gh0 gh0Var5 : e0cVar.c()) {
                if (!gh0Var5.a.equals(seb.U.a)) {
                    h43.r(uq7VarD, uq7VarD, e0cVar, gh0Var5);
                }
            }
        }
        if (treeMap.containsKey(sp5.I)) {
            gh0 gh0Var6 = sp5.E;
            if (treeMap.containsKey(gh0Var6)) {
                uq7VarD.n(gh0Var6);
            }
        }
        gh0 gh0Var7 = sp5.M;
        if (treeMap.containsKey(gh0Var7)) {
            ((uc9) uq7VarD.e(gh0Var7)).getClass();
        }
        sme.d("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.h + ", this = " + this);
        HashSet<zf5> hashSet = this.h;
        if (hashSet != null) {
            int i = kc4.c;
            Range range = cj0.h;
            m6c m6cVar = n6c.c;
            ic4 ic4Var = ic4.d;
            for (zf5 zf5Var : hashSet) {
                if (zf5Var instanceof kc4) {
                    ic4Var = ((kc4) zf5Var).a;
                } else if (zf5Var instanceof m45) {
                    m45 m45Var = (m45) zf5Var;
                    range = new Range(Integer.valueOf(m45Var.a), Integer.valueOf(m45Var.b));
                } else if (zf5Var instanceof n6c) {
                    m6cVar = ((n6c) zf5Var).a;
                }
            }
            if ((this instanceof ks8) || rre.l(this)) {
                uq7VarD.m(np5.D, ic4Var);
            }
            uq7VarD.m(e0c.g0, range);
            int iOrdinal = m6cVar.ordinal();
            if (iOrdinal == 0) {
                uq7VarD.m(e0c.m0, 0);
                uq7VarD.m(e0c.n0, 0);
            } else if (iOrdinal == 1) {
                uq7VarD.m(e0c.m0, 1);
                uq7VarD.m(e0c.n0, 1);
            } else if (iOrdinal == 2) {
                uq7VarD.m(e0c.m0, 0);
                uq7VarD.m(e0c.n0, 2);
            } else if (iOrdinal == 3) {
                uq7VarD.m(e0c.m0, 2);
                uq7VarD.m(e0c.n0, 0);
            }
        }
        return u(de1Var, m(uq7VarD));
    }

    public final void q() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((fzb) it.next()).d(this);
        }
    }

    public final void r() {
        int iB = je3.B(this.e);
        HashSet hashSet = this.b;
        if (iB == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((fzb) it.next()).f(this);
            }
        } else {
            if (iB != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((fzb) it2.next()).r(this);
            }
        }
    }

    public e0c u(de1 de1Var, d0c d0cVar) {
        return d0cVar.b();
    }

    public void v() {
        this.a = true;
    }

    public void w() {
        this.a = false;
    }

    public cj0 x(h43 h43Var) {
        cj0 cj0Var = this.j;
        if (cj0Var == null) {
            zq9.q("Attempt to update the implementation options for a use case without attached stream specifications.");
            return null;
        }
        n03 n03VarB = cj0Var.b();
        n03VarB.f = h43Var;
        return n03VarB.i();
    }

    public abstract cj0 y(cj0 cj0Var, cj0 cj0Var2);

    public abstract void z();

    public void s() {
    }

    public void t() {
    }
}
