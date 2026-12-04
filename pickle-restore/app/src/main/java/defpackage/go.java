package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class go {
    public final Path a;
    public RectF b;
    public float[] c;
    public Matrix d;

    public go(Path path) {
        this.a = path;
    }

    public static void a(go goVar, q69 q69Var) {
        RectF rectF = goVar.b;
        if (rectF == null) {
            rectF = new RectF();
            goVar.b = rectF;
        }
        rectF.set(q69Var.a, q69Var.b, q69Var.c, q69Var.d);
        Path path = goVar.a;
        RectF rectF2 = goVar.b;
        rectF2.getClass();
        path.addOval(rectF2, Path.Direction.CCW);
    }

    public static void b(go goVar, go goVar2) {
        Path path = goVar.a;
        if (goVar2 instanceof go) {
            path.addPath(goVar2.a, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
        } else {
            zq9.q("Unable to obtain android.graphics.Path");
        }
    }

    public static void c(go goVar, q69 q69Var) {
        o(q69Var);
        RectF rectF = goVar.b;
        if (rectF == null) {
            rectF = new RectF();
            goVar.b = rectF;
        }
        rectF.set(q69Var.a, q69Var.b, q69Var.c, q69Var.d);
        Path path = goVar.a;
        RectF rectF2 = goVar.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
    }

    public static void d(go goVar, gk9 gk9Var) {
        RectF rectF = goVar.b;
        if (rectF == null) {
            rectF = new RectF();
            goVar.b = rectF;
        }
        float f = gk9Var.a;
        long j = gk9Var.h;
        long j2 = gk9Var.g;
        long j3 = gk9Var.f;
        long j4 = gk9Var.e;
        rectF.set(f, gk9Var.b, gk9Var.c, gk9Var.d);
        float[] fArr = goVar.c;
        if (fArr == null) {
            fArr = new float[8];
            goVar.c = fArr;
        }
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = goVar.a;
        RectF rectF2 = goVar.b;
        rectF2.getClass();
        float[] fArr2 = goVar.c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, Path.Direction.CCW);
    }

    public static void o(q69 q69Var) {
        if (Float.isNaN(q69Var.a) || Float.isNaN(q69Var.b) || Float.isNaN(q69Var.c) || Float.isNaN(q69Var.d)) {
            ko.b("Invalid rectangle, make sure no value is NaN");
        }
    }

    public final void e(q69 q69Var, float f, float f2) {
        float f3 = q69Var.a;
        float f4 = q69Var.b;
        float f5 = q69Var.c;
        float f6 = q69Var.d;
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        rectF.set(f3, f4, f5, f6);
        RectF rectF2 = this.b;
        rectF2.getClass();
        this.a.arcTo(rectF2, f, f2, false);
    }

    public final void f() {
        this.a.close();
    }

    public final void g(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.cubicTo(f, f2, f3, f4, f5, f6);
    }

    public final q69 h() {
        RectF rectF = this.b;
        if (rectF == null) {
            rectF = new RectF();
            this.b = rectF;
        }
        this.a.computeBounds(rectF, true);
        return new q69(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void i(float f, float f2) {
        this.a.lineTo(f, f2);
    }

    public final void j(float f, float f2) {
        this.a.moveTo(f, f2);
    }

    public final boolean k(go goVar, go goVar2, int i) {
        Path.Op op;
        if (i == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i == 1) {
            op = Path.Op.INTERSECT;
        } else if (i == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(goVar instanceof go)) {
            zq9.q("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = goVar.a;
        if (goVar2 instanceof go) {
            return this.a.op(path, goVar2.a, op);
        }
        zq9.q("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void l() {
        this.a.reset();
    }

    public final void m(int i) {
        this.a.setFillType(i == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void n(long j) {
        Matrix matrix = this.d;
        if (matrix == null) {
            this.d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        Matrix matrix3 = this.d;
        matrix3.getClass();
        this.a.transform(matrix3);
    }
}
