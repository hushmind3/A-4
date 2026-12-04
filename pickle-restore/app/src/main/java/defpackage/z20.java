package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface z20 {
    void c(int i, Object obj);

    void d(Object obj);

    default void e() {
        Object objN = n();
        p13 p13Var = objN instanceof p13 ? (p13) objN : null;
        if (p13Var != null) {
            p13Var.i();
        }
    }

    void f(int i, int i2, int i3);

    void g(int i, int i2);

    void j();

    void l(int i, Object obj);

    Object n();

    default void s(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        q75Var.invoke(n(), obj);
    }

    default void m() {
    }
}
