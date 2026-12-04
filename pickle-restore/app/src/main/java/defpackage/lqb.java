package defpackage;

import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface lqb {
    void a(long j, int i, int i2, int i3, kqb kqbVar);

    void b(yc8 yc8Var, int i, int i2);

    default int c(vl3 vl3Var, int i, boolean z) {
        return f(vl3Var, i, z);
    }

    default void e(int i, yc8 yc8Var) {
        b(yc8Var, i, 0);
    }

    int f(vl3 vl3Var, int i, boolean z);

    void g(b bVar);

    default void d(long j) {
    }
}
