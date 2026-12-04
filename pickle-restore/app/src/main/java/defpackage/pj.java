package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class pj extends qj0 implements j15 {
    public final cq7 X;
    public boolean Y;
    public final fo5 a;
    public final nba b;
    public final vk c;
    public final s69 d;
    public final String e;
    public final Rect f = new Rect();
    public final AutofillId g;

    public pj(fo5 fo5Var, nba nbaVar, vk vkVar, s69 s69Var, String str) {
        this.a = fo5Var;
        this.b = nbaVar;
        this.c = vkVar;
        this.d = s69Var;
        this.e = str;
        vkVar.setImportantForAutofill(1);
        AutofillId autofillId = vkVar.getAutofillId();
        if (autofillId == null) {
            throw je3.s("Required value was null.");
        }
        this.g = autofillId;
        this.X = new cq7();
    }

    @Override // defpackage.j15
    public final void a(a25 a25Var, a25 a25Var2) {
        yg6 yg6VarI;
        fba fbaVarY;
        yg6 yg6VarI2;
        fba fbaVarY2;
        if (a25Var != null && (yg6VarI2 = m1f.i(a25Var)) != null && (fbaVarY2 = yg6VarI2.y()) != null) {
            dr7 dr7Var = fbaVarY2.a;
            if (dr7Var.b(eba.g) || dr7Var.b(eba.h)) {
                ((AutofillManager) this.a.a).notifyViewExited(this.c, yg6VarI2.b);
            }
        }
        if (a25Var2 == null || (yg6VarI = m1f.i(a25Var2)) == null || (fbaVarY = yg6VarI.y()) == null) {
            return;
        }
        dr7 dr7Var2 = fbaVarY.a;
        if (dr7Var2.b(eba.g) || dr7Var2.b(eba.h)) {
            int i = yg6VarI.b;
            this.d.b.L(i, new nj(this, i, 0));
        }
    }
}
