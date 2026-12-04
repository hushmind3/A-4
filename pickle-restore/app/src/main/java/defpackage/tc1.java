package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface tc1 {
    static qu3 a(wd1 wd1Var, pd pdVar, zf zfVar, wk0 wk0Var, List list, List list2, List list3, int i) {
        pd pdVar2 = (i & 1) != 0 ? null : pdVar;
        zf zfVar2 = (i & 2) != 0 ? null : zfVar;
        wk0 wk0Var2 = (i & 4) != 0 ? null : wk0Var;
        List list4 = (i & 8) != 0 ? null : list;
        List list5 = (i & 16) != 0 ? null : list2;
        List list6 = (i & 32) != 0 ? null : list3;
        if (!wd1Var.a.a()) {
            return zc3.b(wd1Var.c, pdVar2, zfVar2, wk0Var2, null, list4, list5, list6, 8);
        }
        d21.n("Cannot call update3A on ", wd1Var, " after close.");
        return null;
    }
}
