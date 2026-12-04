package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface fe1 extends eb1, fzb {
    @Override // defpackage.eb1
    default ae1 a() {
        return q();
    }

    t18 b();

    default boolean e() {
        return a().n() == 0;
    }

    pc1 g();

    default gc1 h() {
        return jc1.a;
    }

    default boolean l() {
        return false;
    }

    void m(ArrayList arrayList);

    void n(ArrayList arrayList);

    default boolean o() {
        return true;
    }

    de1 q();

    gr6 release();

    default void c() {
    }

    default void j(gc1 gc1Var) {
    }

    default void k(boolean z) {
    }

    default void p(boolean z) {
    }
}
