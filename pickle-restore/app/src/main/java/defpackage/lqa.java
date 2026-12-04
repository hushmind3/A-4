package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lqa implements ueb {
    public final bl6 a;
    public final ln3 b;
    public final gya c;
    public final n44 d = t1a.c;

    public lqa(bl6 bl6Var, ln3 ln3Var, gya gyaVar) {
        this.a = bl6Var;
        this.b = ln3Var;
        this.c = gyaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(k1a k1aVar, float f, Function1 function1, mc3 mc3Var) {
        hqa hqaVar;
        Function1 function2;
        if (mc3Var instanceof hqa) {
            hqaVar = (hqa) mc3Var;
            int i = hqaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hqaVar.d = i - Integer.MIN_VALUE;
            } else {
                hqaVar = new hqa(this, mc3Var);
            }
        } else {
            hqaVar = new hqa(this, mc3Var);
        }
        Object objG = hqaVar.b;
        int i2 = hqaVar.d;
        if (i2 == 0) {
            ac5.d(objG);
            aq3 aq3Var = new aq3(this, f, function1, k1aVar, null);
            hqaVar.a = function1;
            hqaVar.d = 1;
            objG = qce.g(this.d, aq3Var, hqaVar);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
            }
            function2 = function1;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function2 = hqaVar.a;
            ac5.d(objG);
        }
        yt ytVar = (yt) objG;
        function2.invoke(new Float(0.0f));
        return ytVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(k1a k1aVar, float f, float f2, iqa iqaVar, mc3 mc3Var) {
        kqa kqaVar;
        if (mc3Var instanceof kqa) {
            kqaVar = (kqa) mc3Var;
            int i = kqaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                kqaVar.c = i - Integer.MIN_VALUE;
            } else {
                kqaVar = new kqa(this, mc3Var);
            }
        } else {
            kqaVar = new kqa(this, mc3Var);
        }
        kqa kqaVar2 = kqaVar;
        Object objB = kqaVar2.a;
        int i2 = kqaVar2.c;
        if (i2 == 0) {
            ac5.d(objB);
            if (Math.abs(f) == 0.0f || Math.abs(f2) == 0.0f) {
                return gpc.a(f, f2, 28);
            }
            kqaVar2.c = 1;
            ln3 ln3Var = this.b;
            objB = (Math.abs(h0f.a(ln3Var, f2)) >= Math.abs(f) ? new zl3(ln3Var, 19) : new fo5(this.c)).b(k1aVar, new Float(f), new Float(f2), iqaVar, kqaVar2);
            af3 af3Var = af3.a;
            if (objB == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objB);
        }
        return ((yt) objB).b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lqa)) {
            return false;
        }
        lqa lqaVar = (lqa) obj;
        return lqaVar.c.equals(this.c) && x16.d(lqaVar.b, this.b) && x16.d(lqaVar.a, this.a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ueb
    public final Object h(k1a k1aVar, float f, Function1 function1, mc3 mc3Var) {
        jqa jqaVar;
        if (mc3Var instanceof jqa) {
            jqaVar = (jqa) mc3Var;
            int i = jqaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                jqaVar.c = i - Integer.MIN_VALUE;
            } else {
                jqaVar = new jqa(this, mc3Var);
            }
        } else {
            jqaVar = new jqa(this, mc3Var);
        }
        Object objB = jqaVar.a;
        int i2 = jqaVar.c;
        if (i2 == 0) {
            ac5.d(objB);
            jqaVar.c = 1;
            objB = b(k1aVar, f, function1, jqaVar);
            Object obj = af3.a;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(objB);
        }
        yt ytVar = (yt) objB;
        return new Float(ytVar.a.floatValue() != 0.0f ? ((Number) ytVar.b.c()).floatValue() : 0.0f);
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + (this.c.hashCode() * 31)) * 31);
    }
}
