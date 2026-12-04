package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class m11 implements vac {
    public Object a = t11.p;
    public oh1 b;
    public final /* synthetic */ r11 c;

    public m11(r11 r11Var) {
        this.c = r11Var;
    }

    @Override // defpackage.vac
    public final void a(y8a y8aVar, int i) {
        oh1 oh1Var = this.b;
        if (oh1Var != null) {
            oh1Var.a(y8aVar, i);
        }
    }

    public final Object b(mc3 mc3Var) throws Throwable {
        qo1 qo1VarI;
        Boolean bool;
        Object obj = this.a;
        boolean z = true;
        if (obj == t11.p || obj == t11.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r11.Y;
            r11 r11Var = this.c;
            qo1 qo1Var = (qo1) atomicReferenceFieldUpdater.get(r11Var);
            while (!r11Var.y()) {
                long andIncrement = r11.e.getAndIncrement(r11Var);
                long j = t11.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (qo1Var.d != j2) {
                    qo1VarI = r11Var.i(j2, qo1Var);
                    if (qo1VarI == null) {
                        continue;
                    }
                } else {
                    qo1VarI = qo1Var;
                }
                Object objK = r11Var.K(qo1VarI, i, andIncrement, null);
                bf bfVar = t11.m;
                jo2 jo2Var = null;
                if (objK == bfVar) {
                    in3.j("unreachable");
                    return null;
                }
                bf bfVar2 = t11.o;
                if (objK == bfVar2) {
                    if (andIncrement < r11Var.t()) {
                        qo1VarI.a();
                    }
                    qo1Var = qo1VarI;
                } else {
                    if (objK == t11.n) {
                        r11 r11Var2 = this.c;
                        oh1 oh1VarC = gge.c(pia.c(mc3Var));
                        try {
                            this.b = oh1VarC;
                            Object objK2 = r11Var2.K(qo1VarI, i, andIncrement, this);
                            Function1 function1 = r11Var2.b;
                            if (objK2 != bfVar) {
                                if (objK2 == bfVar2) {
                                    if (andIncrement < r11Var2.t()) {
                                        qo1VarI.a();
                                    }
                                    qo1 qo1Var2 = (qo1) r11.Y.get(r11Var2);
                                    while (true) {
                                        if (r11Var2.y()) {
                                            oh1 oh1Var = this.b;
                                            oh1Var.getClass();
                                            this.b = null;
                                            this.a = t11.l;
                                            Throwable thN = r11Var.n();
                                            if (thN != null) {
                                                oh1Var.resumeWith(new ce9(thN));
                                                break;
                                            }
                                            oh1Var.resumeWith(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = r11.e.getAndIncrement(r11Var2);
                                        long j3 = t11.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (qo1Var2.d != j4) {
                                            qo1 qo1VarI2 = r11Var2.i(j4, qo1Var2);
                                            if (qo1VarI2 != null) {
                                                qo1Var2 = qo1VarI2;
                                            }
                                        }
                                        Object objK3 = r11Var2.K(qo1Var2, i2, andIncrement2, this);
                                        if (objK3 == t11.m) {
                                            a(qo1Var2, i2);
                                            break;
                                        }
                                        if (objK3 == t11.o) {
                                            if (andIncrement2 < r11Var2.t()) {
                                                qo1Var2.a();
                                            }
                                        } else {
                                            if (objK3 == t11.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            qo1Var2.a();
                                            this.a = objK3;
                                            this.b = null;
                                            bool = Boolean.TRUE;
                                            if (function1 != null) {
                                                jo2Var = new jo2(2, function1, objK3);
                                            }
                                        }
                                    }
                                } else {
                                    qo1VarI.a();
                                    this.a = objK2;
                                    this.b = null;
                                    bool = Boolean.TRUE;
                                    if (function1 != null) {
                                        jo2Var = new jo2(2, function1, objK2);
                                    }
                                }
                                oh1VarC.k(bool, jo2Var);
                                break;
                            }
                            a(qo1VarI, i);
                            return oh1VarC.s();
                        } catch (Throwable th) {
                            oh1VarC.B();
                            throw th;
                        }
                    }
                    qo1VarI.a();
                    this.a = objK;
                }
            }
            this.a = t11.l;
            Throwable thN2 = r11Var.n();
            if (thN2 != null) {
                int i3 = pza.a;
                throw thN2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() throws Throwable {
        Object obj = this.a;
        bf bfVar = t11.p;
        if (obj == bfVar) {
            in3.j("`hasNext()` has not been invoked");
            return null;
        }
        this.a = bfVar;
        if (obj != t11.l) {
            return obj;
        }
        Throwable thQ = this.c.q();
        int i = pza.a;
        throw thQ;
    }
}
