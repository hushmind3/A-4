package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dsb implements r0b {
    public final hsb a;
    public Function1 b;
    public Function1 c;
    public final /* synthetic */ esb d;

    public dsb(esb esbVar, hsb hsbVar, Function1 function1, Function1 function2) {
        this.d = esbVar;
        this.a = hsbVar;
        this.b = function1;
        this.c = function2;
    }

    public final void c(fsb fsbVar) {
        Object objInvoke = this.c.invoke(fsbVar.c());
        boolean zG = this.d.c.g();
        hsb hsbVar = this.a;
        if (zG) {
            hsbVar.i(this.c.invoke(fsbVar.a()), objInvoke, (uw4) this.b.invoke(fsbVar));
        } else {
            hsbVar.j(objInvoke, (uw4) this.b.invoke(fsbVar));
        }
    }

    @Override // defpackage.r0b
    public final Object getValue() {
        c(this.d.c.f());
        return ((jra) this.a.Z).getValue();
    }
}
