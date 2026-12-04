package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface h43 {
    static void r(uq7 uq7Var, h43 h43Var, h43 h43Var2, gh0 gh0Var) {
        if (!Objects.equals(gh0Var, sp5.M)) {
            uq7Var.l(gh0Var, h43Var2.j(gh0Var), h43Var2.e(gh0Var));
            return;
        }
        uc9 uc9Var = (uc9) h43Var2.a(gh0Var, null);
        uc9 uc9Var2 = (uc9) h43Var.a(gh0Var, null);
        g43 g43VarJ = h43Var2.j(gh0Var);
        if (uc9Var == null) {
            uc9Var = uc9Var2;
        } else if (uc9Var2 != null) {
            zyd zydVar = uc9Var2.a;
            vc9 vc9Var = uc9Var2.b;
            zyd zydVar2 = uc9Var.a;
            if (zydVar2 != null) {
                zydVar = zydVar2;
            }
            vc9 vc9Var2 = uc9Var.b;
            if (vc9Var2 != null) {
                vc9Var = vc9Var2;
            }
            uc9Var = new uc9(zydVar, vc9Var);
        }
        uq7Var.l(gh0Var, g43VarJ, uc9Var);
    }

    static j78 t(h43 h43Var, h43 h43Var2) {
        if (h43Var == null && h43Var2 == null) {
            return j78.c;
        }
        uq7 uq7VarK = h43Var2 != null ? uq7.k(h43Var2) : uq7.d();
        if (h43Var != null) {
            Iterator it = h43Var.c().iterator();
            while (it.hasNext()) {
                r(uq7VarK, h43Var2, h43Var, (gh0) it.next());
            }
        }
        return j78.b(uq7VarK);
    }

    Object a(gh0 gh0Var, Object obj);

    Set c();

    Object e(gh0 gh0Var);

    Set f(gh0 gh0Var);

    void g(l00 l00Var);

    Object h(gh0 gh0Var, g43 g43Var);

    boolean i(gh0 gh0Var);

    g43 j(gh0 gh0Var);
}
