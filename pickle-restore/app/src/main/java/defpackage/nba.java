package defpackage;

import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nba {
    public final yg6 a;
    public final xj4 b;
    public final gw5 c;
    public final tq7 d = new tq7(2);

    public nba(yg6 yg6Var, xj4 xj4Var, bq7 bq7Var) {
        this.a = yg6Var;
        this.b = xj4Var;
        this.c = bq7Var;
    }

    public final kba a() {
        return new kba(this.b, false, this.a, new fba());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public final void b(yg6 yg6Var, fba fbaVar) {
        String str;
        String strK0;
        bob bobVar;
        bob bobVar2;
        qm qmVar;
        qm qmVar2;
        tq7 tq7Var = this.d;
        Object[] objArr = tq7Var.a;
        int i = tq7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            pj pjVar = (pj) objArr[i2];
            fo5 fo5Var = pjVar.a;
            AutofillManager autofillManager = (AutofillManager) fo5Var.a;
            vk vkVar = pjVar.c;
            fba fbaVarY = yg6Var.y();
            int i3 = yg6Var.b;
            if (fbaVar != null) {
                Object objG = fbaVar.a.g(pba.F);
                if (objG == null) {
                    objG = null;
                }
                ou ouVar = (ou) objG;
                if (ouVar != null) {
                    str = ouVar.b;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (fbaVarY != null) {
                Object objG2 = fbaVarY.a.g(pba.F);
                if (objG2 == null) {
                    objG2 = null;
                }
                ou ouVar2 = (ou) objG2;
                if (ouVar2 != null) {
                    strK0 = ouVar2.b;
                } else {
                    strK0 = null;
                }
            } else {
                strK0 = null;
            }
            if (str != strK0) {
                if (str == null) {
                    fo5Var.C(vkVar, i3, true);
                } else if (strK0 == null) {
                    fo5Var.C(vkVar, i3, false);
                } else if (x16.d((rl) i5e.e(fbaVarY, pba.s), gr2.c)) {
                    if (strK0.length() >= 5000) {
                        strK0 = (Character.isHighSurrogate(strK0.charAt(4999)) && Character.isLowSurrogate(strK0.charAt(5000))) ? d4b.k0(4999, strK0) : d4b.k0(5000, strK0);
                    }
                    autofillManager.notifyValueChanged(vkVar, i3, AutofillValue.forText(strK0));
                }
            }
            if (fbaVar != null) {
                Object objG3 = fbaVar.a.g(pba.K);
                if (objG3 == null) {
                    objG3 = null;
                }
                bobVar = (bob) objG3;
            } else {
                bobVar = null;
            }
            if (fbaVarY != null) {
                Object objG4 = fbaVarY.a.g(pba.K);
                if (objG4 == null) {
                    objG4 = null;
                }
                bobVar2 = (bob) objG4;
            } else {
                bobVar2 = null;
            }
            if (bobVar != bobVar2) {
                if (bobVar == null) {
                    fo5Var.C(vkVar, i3, true);
                } else if (bobVar2 == null) {
                    fo5Var.C(vkVar, i3, false);
                } else if (x16.d((rl) i5e.e(fbaVarY, pba.s), gr2.d)) {
                    int iOrdinal = bobVar2.ordinal();
                    Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                    if (bool != null) {
                        autofillManager.notifyValueChanged(vkVar, i3, AutofillValue.forToggle(bool.booleanValue()));
                    }
                }
            }
            if (fbaVar != null) {
                Object objG5 = fbaVar.a.g(pba.t);
                if (objG5 == null) {
                    objG5 = null;
                }
                qmVar = (qm) objG5;
            } else {
                qmVar = null;
            }
            if (fbaVarY != null) {
                Object objG6 = fbaVarY.a.g(pba.t);
                if (objG6 == null) {
                    objG6 = null;
                }
                qmVar2 = (qm) objG6;
            } else {
                qmVar2 = null;
            }
            if (!x16.d(qmVar, qmVar2)) {
                if (qmVar == null) {
                    fo5Var.C(vkVar, i3, true);
                } else if (qmVar2 == null) {
                    fo5Var.C(vkVar, i3, false);
                } else {
                    autofillManager.notifyValueChanged(vkVar, i3, qmVar2.a);
                }
            }
            boolean z = fbaVar != null && fbaVar.a.b(pba.r);
            boolean z2 = fbaVarY != null && fbaVarY.a.b(pba.r);
            if (z != z2) {
                cq7 cq7Var = pjVar.X;
                if (z2) {
                    cq7Var.a(i3);
                } else {
                    cq7Var.f(i3);
                }
            }
        }
    }
}
