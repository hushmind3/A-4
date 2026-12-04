package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface l8c {
    default f8c create(Class cls) {
        cls.getClass();
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default f8c create(Class cls, tf3 tf3Var) {
        tf3Var.getClass();
        return create(cls);
    }

    default f8c create(ha6 ha6Var, tf3 tf3Var) {
        return create(sde.e(ha6Var), tf3Var);
    }
}
