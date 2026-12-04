package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hm implements View.OnDragListener, k74 {
    public final l74 a = new l74(null, 3);
    public final c40 b = new c40(0);
    public final gm c = new gm(this);

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        j74 j74Var = new j74(dragEvent);
        int action = dragEvent.getAction();
        c40 c40Var = this.b;
        l74 l74Var = this.a;
        switch (action) {
            case 1:
                u79 u79Var = new u79();
                cr crVar = new cr(3, j74Var, l74Var, u79Var);
                if (crVar.invoke(l74Var) == zsb.a) {
                    ape.j(l74Var, crVar);
                }
                boolean z = u79Var.a;
                v30 v30Var = new v30(c40Var);
                while (v30Var.hasNext()) {
                    ((m74) v30Var.next()).s0(j74Var);
                }
                return z;
            case 2:
                l74Var.v0(j74Var);
                return false;
            case 3:
                return l74Var.M0(j74Var);
            case 4:
                l74Var.D(j74Var);
                c40Var.clear();
                return false;
            case 5:
                l74Var.u(j74Var);
                return false;
            case 6:
                l74Var.l0(j74Var);
                return false;
            default:
                return false;
        }
    }
}
