package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ria extends m01 {
    public fo5 a;
    public long b = 9205357640488583168L;

    @Override // defpackage.m01
    public final void a(float f, long j, uqb uqbVar) {
        Paint paint = (Paint) uqbVar.c;
        fo5 fo5Var = this.a;
        if (fo5Var == null || !una.a(this.b, j)) {
            if (una.e(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                fo5Var = null;
            } else {
                fo5Var = this.a;
                if (fo5Var == null) {
                    fo5Var = new fo5();
                    this.a = fo5Var;
                }
                fo5Var.a = b(j);
                this.a = fo5Var;
                this.b = j;
            }
        }
        long jB = xqe.b(paint.getColor());
        long j2 = gt2.b;
        if (!pvb.a(jB, j2)) {
            uqbVar.J(j2);
        }
        if (!x16.d((Shader) uqbVar.d, fo5Var != null ? (Shader) fo5Var.a : null)) {
            uqbVar.N(fo5Var != null ? (Shader) fo5Var.a : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        uqbVar.H(f);
    }

    public abstract Shader b(long j);
}
