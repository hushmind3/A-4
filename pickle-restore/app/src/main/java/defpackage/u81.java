package defpackage;

import androidx.concurrent.futures.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class u81 extends g4 {
    public final /* synthetic */ v81 X;

    public u81(v81 v81Var) {
        this.X = v81Var;
    }

    @Override // defpackage.g4
    public final String i() {
        b bVar = (b) this.X.a.get();
        if (bVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + bVar.a + "]";
    }
}
