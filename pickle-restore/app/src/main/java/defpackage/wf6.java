package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wf6 implements a85, Serializable {
    private final int arity;

    public wf6(int i) {
        this.arity = i;
    }

    @Override // defpackage.a85
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        j89.a.getClass();
        return k89.a(this);
    }
}
