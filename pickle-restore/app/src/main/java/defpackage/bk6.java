package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bk6 implements dd7 {
    public final xj6 a;
    public final f6b b;
    public final yj6 c;
    public final bq7 d;

    public bk6(xj6 xj6Var, f6b f6bVar) {
        this.a = xj6Var;
        this.b = f6bVar;
        this.c = (yj6) xj6Var.b.invoke();
        hw5.a();
        this.d = new bq7();
    }

    @Override // defpackage.jz3
    public final float A(long j) {
        return this.b.A(j);
    }

    @Override // defpackage.jz3
    public final long E0(long j) {
        return this.b.E0(j);
    }

    @Override // defpackage.jz3
    public final float H0(long j) {
        return this.b.H0(j);
    }

    @Override // defpackage.jz3
    public final long O(float f) {
        return this.b.O(f);
    }

    @Override // defpackage.jz3
    public final float S(int i) {
        return this.b.S(i);
    }

    @Override // defpackage.jz3
    public final float V(float f) {
        return this.b.V(f);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final List a(int i) {
        bq7 bq7Var = this.d;
        List list = (List) bq7Var.b(i);
        if (list != null) {
            return list;
        }
        yj6 yj6Var = this.c;
        Object objB = yj6Var.b(i);
        List listP = this.b.p(objB, this.a.a(i, objB, yj6Var.c(i)));
        bq7Var.i(i, listP);
        return listP;
    }

    @Override // defpackage.jz3
    public final float c() {
        return this.b.c();
    }

    @Override // defpackage.jz3
    public final float d0() {
        return this.b.d0();
    }

    @Override // defpackage.o16
    public final boolean f0() {
        return this.b.f0();
    }

    @Override // defpackage.o16
    public final ig6 getLayoutDirection() {
        return this.b.getLayoutDirection();
    }

    @Override // defpackage.jz3
    public final float k0(float f) {
        return this.b.k0(f);
    }

    @Override // defpackage.jz3
    public final long s(float f) {
        return this.b.s(f);
    }

    @Override // defpackage.jz3
    public final long t(long j) {
        return this.b.t(j);
    }

    @Override // defpackage.dd7
    public final cd7 u0(int i, int i2, Map map, Function1 function1, Function1 function2) {
        return this.b.u0(i, i2, map, function1, function2);
    }

    @Override // defpackage.dd7
    public final cd7 w(int i, int i2, Map map, Function1 function1) {
        return this.b.w(i, i2, map, function1);
    }

    @Override // defpackage.jz3
    public final int z0(float f) {
        return this.b.z0(f);
    }
}
