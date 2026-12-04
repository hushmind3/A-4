package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class gh6 implements f6b {
    public ig6 a = ig6.b;
    public float b;
    public float c;
    public final /* synthetic */ mh6 d;

    public gh6(mh6 mh6Var) {
        this.d = mh6Var;
    }

    @Override // defpackage.jz3
    public final float c() {
        return this.b;
    }

    @Override // defpackage.jz3
    public final float d0() {
        return this.c;
    }

    @Override // defpackage.o16
    public final boolean f0() {
        ug6 ug6Var = this.d.a.U1.d;
        return ug6Var == ug6.d || ug6Var == ug6.b;
    }

    @Override // defpackage.o16
    public final ig6 getLayoutDirection() {
        return this.a;
    }

    @Override // defpackage.f6b
    public final List p(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        mh6 mh6Var = this.d;
        mh6Var.h();
        yg6 yg6Var = mh6Var.a;
        ug6 ug6Var = yg6Var.U1.d;
        ug6 ug6Var2 = ug6.c;
        ug6 ug6Var3 = ug6.a;
        if (ug6Var != ug6Var3 && ug6Var != ug6Var2 && ug6Var != ug6.b && ug6Var != ug6.d) {
            gu5.b("subcompose can only be used inside the measure or layout blocks");
        }
        dr7 dr7Var = mh6Var.g;
        Object objG = dr7Var.g(obj);
        if (objG == null) {
            objG = (yg6) mh6Var.Z.k(obj);
            if (objG != null) {
                if (mh6Var.C1 <= 0) {
                    gu5.b("Check failed.");
                }
                mh6Var.C1--;
            } else {
                objG = mh6Var.o(obj);
                if (objG == null) {
                    int i = mh6Var.d;
                    yg6 yg6Var2 = new yg6(2);
                    yg6Var.E1 = true;
                    yg6Var.C(i, yg6Var2);
                    yg6Var.E1 = false;
                    objG = yg6Var2;
                }
            }
            dr7Var.m(obj, objG);
        }
        yg6 yg6Var3 = (yg6) objG;
        if (zs2.K(mh6Var.d, yg6Var.p()) != yg6Var3) {
            int iJ = ((qr7) ((rq7) yg6Var.p()).b).j(yg6Var3);
            if (iJ < mh6Var.d) {
                gu5.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i2 = mh6Var.d;
            if (i2 != iJ) {
                mh6Var.k(iJ, i2);
            }
        }
        mh6Var.d++;
        mh6Var.n(yg6Var3, obj, false, q75Var);
        return (ug6Var == ug6Var3 || ug6Var == ug6Var2) ? yg6Var3.n() : yg6Var3.m();
    }

    @Override // defpackage.dd7
    public final cd7 u0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            gu5.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new fh6(i, i2, map, function1, this, this.d, function2);
    }
}
