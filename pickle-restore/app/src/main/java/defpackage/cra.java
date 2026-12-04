package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cra extends g1b implements hra, r0b, lr7 {
    public bra b;

    public cra(float f) {
        rqa rqaVarH = xqa.h();
        bra braVar = new bra(f, rqaVarH.g());
        if (!(rqaVarH instanceof xc5)) {
            braVar.b = new bra(f, 1L);
        }
        this.b = braVar;
    }

    @Override // defpackage.lr7
    public final Function1 a() {
        return new c2a(this, 7);
    }

    @Override // defpackage.f1b
    public final i1b c() {
        return this.b;
    }

    @Override // defpackage.hra
    public final kra d() {
        return gr2.E1;
    }

    @Override // defpackage.lr7
    public final Object e() {
        return Float.valueOf(k());
    }

    @Override // defpackage.f1b
    public final i1b f(i1b i1bVar, i1b i1bVar2, i1b i1bVar3) {
        if (((bra) i1bVar2).c == ((bra) i1bVar3).c) {
            return i1bVar2;
        }
        return null;
    }

    @Override // defpackage.r0b
    public final Object getValue() {
        return Float.valueOf(k());
    }

    public final float k() {
        return ((bra) xqa.s(this.b, this)).c;
    }

    @Override // defpackage.f1b
    public final void l(i1b i1bVar) {
        this.b = (bra) i1bVar;
    }

    public final void m(float f) {
        rqa rqaVarH;
        bra braVar = (bra) xqa.f(this.b);
        if (braVar.c == f) {
            return;
        }
        bra braVar2 = this.b;
        synchronized (xqa.c) {
            rqaVarH = xqa.h();
            ((bra) xqa.n(braVar2, this, rqaVarH, braVar)).c = f;
        }
        xqa.l(rqaVarH, this);
    }

    @Override // defpackage.lr7
    public final void setValue(Object obj) {
        m(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((bra) xqa.f(this.b)).c + ")@" + hashCode();
    }
}
