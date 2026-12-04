package defpackage;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p81 implements ga6, Serializable {
    public static final Object NO_RECEIVER = o81.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient ga6 reflected;
    private final String signature;

    public p81(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // defpackage.ga6
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // defpackage.ga6
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public ga6 compute() {
        ga6 ga6Var = this.reflected;
        if (ga6Var != null) {
            return ga6Var;
        }
        ga6 ga6VarComputeReflected = computeReflected();
        this.reflected = ga6VarComputeReflected;
        return ga6VarComputeReflected;
    }

    public abstract ga6 computeReflected();

    public GenericDeclaration findJavaDeclaration() {
        ia6 owner = getOwner();
        String signature = getSignature();
        signature.getClass();
        if (!(owner instanceof up2)) {
            return null;
        }
        String strI0 = d4b.i0(signature, '(');
        if (strI0.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + owner + '/' + signature);
        }
        Method[] declaredMethods = ((up2) owner).e().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (x16.d(method.getName(), strI0)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    rfe.a(cls, sb);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                rfe.a(returnType, sb);
                if (sb.toString().equals(signature)) {
                    return method;
                }
            }
        }
        return null;
    }

    @Override // defpackage.fa6
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // defpackage.ga6
    public String getName() {
        return this.name;
    }

    public ia6 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return j89.a(cls);
        }
        j89.a.getClass();
        return new ha8(cls);
    }

    @Override // defpackage.ga6
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract ga6 getReflected();

    @Override // defpackage.ga6
    public sa6 getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // defpackage.ga6
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // defpackage.ga6
    public va6 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // defpackage.ga6
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // defpackage.ga6
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // defpackage.ga6
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
