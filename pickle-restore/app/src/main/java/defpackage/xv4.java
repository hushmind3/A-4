package defpackage;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xv4 implements Closeable {
    public static final ea6 a;
    public static final ne8 b;

    static {
        ea6 ea6Var;
        try {
            Class.forName("java.nio.file.Files");
            ea6Var = new wy7();
        } catch (ClassNotFoundException unused) {
            ea6Var = new ea6();
        }
        a = ea6Var;
        String str = ne8.b;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        b = tb6.b(property);
        ClassLoader classLoader = ld9.class.getClassLoader();
        classLoader.getClass();
        new ld9(classLoader);
    }

    public abstract pna B(ne8 ne8Var, boolean z);

    public abstract owa C(ne8 ne8Var);

    public abstract pna a(ne8 ne8Var);

    public abstract void c(ne8 ne8Var, ne8 ne8Var2);

    public final void f(ne8 ne8Var) {
        o30 o30Var = new o30();
        while (ne8Var != null && !p(ne8Var)) {
            o30Var.addFirst(ne8Var);
            ne8Var = ne8Var.c();
        }
        Iterator<E> it = o30Var.iterator();
        while (it.hasNext()) {
            h((ne8) it.next());
        }
    }

    public abstract void h(ne8 ne8Var);

    public abstract void i(ne8 ne8Var);

    public final void l(ne8 ne8Var) {
        ne8Var.getClass();
        i(ne8Var);
    }

    public final boolean p(ne8 ne8Var) {
        ne8Var.getClass();
        return u(ne8Var) != null;
    }

    public abstract List s(ne8 ne8Var);

    public final gv3 t(ne8 ne8Var) throws FileNotFoundException {
        ne8Var.getClass();
        gv3 gv3VarU = u(ne8Var);
        if (gv3VarU != null) {
            return gv3VarU;
        }
        cp4.g(ne8Var, "no such file: ");
        return null;
    }

    public abstract gv3 u(ne8 ne8Var);

    public abstract da6 z(ne8 ne8Var);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
