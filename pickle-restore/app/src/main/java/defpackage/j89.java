package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j89 {
    public static final k89 a;

    static {
        k89 k89Var = null;
        try {
            k89Var = (k89) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (k89Var == null) {
            k89Var = new k89();
        }
        a = k89Var;
    }

    public static dq2 a(Class cls) {
        a.getClass();
        return new dq2(cls);
    }

    public static jub b() {
        dq2 dq2VarA = a(Object.class);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        return new jub(dq2VarA, list, true);
    }

    public static jub c(Class cls) {
        dq2 dq2VarA = a(cls);
        List list = Collections.EMPTY_LIST;
        a.getClass();
        return new jub(dq2VarA, list, false);
    }

    public static jub d(Class cls, ta6 ta6Var) {
        dq2 dq2VarA = a(cls);
        List listSingletonList = Collections.singletonList(ta6Var);
        a.getClass();
        return new jub(dq2VarA, listSingletonList, false);
    }
}
