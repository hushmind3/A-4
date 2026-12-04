package defpackage;

import kotlin.jvm.KotlinReflectionNotSupportedError;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c85 extends p81 implements a85, ja6 {
    private final int arity;

    public c85(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
    }

    @Override // defpackage.p81
    public ga6 computeReflected() {
        j89.a.getClass();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c85) {
            c85 c85Var = (c85) obj;
            return getName().equals(c85Var.getName()) && getSignature().equals(c85Var.getSignature()) && x16.d(getBoundReceiver(), c85Var.getBoundReceiver()) && x16.d(getOwner(), c85Var.getOwner());
        }
        if (obj instanceof ja6) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.a85
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.p81
    public ja6 getReflected() {
        ga6 ga6VarCompute = compute();
        if (ga6VarCompute != this) {
            return (ja6) ga6VarCompute;
        }
        throw new KotlinReflectionNotSupportedError("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // defpackage.ja6
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.ja6
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.ja6
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.ja6
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // defpackage.ja6
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        ga6 ga6VarCompute = compute();
        if (ga6VarCompute != this) {
            return ga6VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }
}
