package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface e59 extends h43 {
    @Override // defpackage.h43
    default Object a(gh0 gh0Var, Object obj) {
        return o().a(gh0Var, obj);
    }

    @Override // defpackage.h43
    default Set c() {
        return o().c();
    }

    @Override // defpackage.h43
    default Object e(gh0 gh0Var) {
        return o().e(gh0Var);
    }

    @Override // defpackage.h43
    default Set f(gh0 gh0Var) {
        return o().f(gh0Var);
    }

    @Override // defpackage.h43
    default void g(l00 l00Var) {
        o().g(l00Var);
    }

    @Override // defpackage.h43
    default Object h(gh0 gh0Var, g43 g43Var) {
        return o().h(gh0Var, g43Var);
    }

    @Override // defpackage.h43
    default boolean i(gh0 gh0Var) {
        return o().i(gh0Var);
    }

    @Override // defpackage.h43
    default g43 j(gh0 gh0Var) {
        return o().j(gh0Var);
    }

    h43 o();
}
