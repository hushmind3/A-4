package defpackage;

import android.graphics.Rect;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface de1 extends ae1 {
    List A(int i);

    Set E();

    Set F();

    boolean H();

    void I(ob1 ob1Var);

    Set c();

    boolean f();

    String g();

    Rect k();

    default void m(pda pdaVar) {
        pdaVar.getClass();
        ore.b = pdaVar;
    }

    Object w();

    void x(Executor executor, os8 os8Var);

    c29 y();

    default de1 j() {
        return this;
    }
}
