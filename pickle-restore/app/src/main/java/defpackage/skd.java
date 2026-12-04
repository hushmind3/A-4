package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface skd {
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    default void a(akd akdVar, List list, List list2) {
        boolean z;
        if (list != null) {
            if (list.size() == akdVar.b.size()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        tr5 tr5Var = akdVar.b;
        tr5 tr5Var2 = akdVar.c;
        q4f.d("Incorrect number of required labels provided. Expected: %s", tr5Var.size(), z);
        q4f.d("Incorrect number of optional labels provided. Expected: %s", tr5Var2.size(), list2 != null && list2.size() == tr5Var2.size());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    default void c(akd akdVar, long j, List list, List list2) {
        boolean z;
        if (list != null) {
            if (list.size() == akdVar.b.size()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        tr5 tr5Var = akdVar.b;
        tr5 tr5Var2 = akdVar.c;
        q4f.d("Incorrect number of required labels provided. Expected: %s", tr5Var.size(), z);
        q4f.d("Incorrect number of optional labels provided. Expected: %s", tr5Var2.size(), list2 != null && list2.size() == tr5Var2.size());
    }
}
