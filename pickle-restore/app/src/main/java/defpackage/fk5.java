package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fk5 {
    public static final /* synthetic */ int a = 0;

    static {
        g40.T(new String[]{"shape", "long_press_menu", "hold_pull"});
    }

    public static boolean g(long j, long j2, float f, float f2, float f3, float f4) {
        int i = (int) (j >> 32);
        if (Float.intBitsToFloat(i) >= 0.0f) {
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i2) >= 0.0f) {
                int i3 = (int) (j2 >> 32);
                if (Float.intBitsToFloat(i) <= Float.intBitsToFloat(i3)) {
                    int i4 = (int) (j2 & 4294967295L);
                    if (Float.intBitsToFloat(i2) <= Float.intBitsToFloat(i4)) {
                        float fMin = Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4)) / 2.0f;
                        float fMin2 = Math.min(f, fMin);
                        float fMin3 = Math.min(f2, fMin);
                        float fMin4 = Math.min(f3, fMin);
                        float fMin5 = Math.min(f4, fMin);
                        boolean z = Float.intBitsToFloat(i) < fMin2;
                        boolean z2 = Float.intBitsToFloat(i2) < fMin2;
                        boolean z3 = Float.intBitsToFloat(i) > Float.intBitsToFloat(i3) - fMin3;
                        boolean z4 = Float.intBitsToFloat(i2) < fMin3;
                        boolean z5 = Float.intBitsToFloat(i) > Float.intBitsToFloat(i3) - fMin4;
                        boolean z6 = Float.intBitsToFloat(i2) > Float.intBitsToFloat(i4) - fMin4;
                        boolean z7 = Float.intBitsToFloat(i) < fMin5;
                        boolean z8 = Float.intBitsToFloat(i2) > Float.intBitsToFloat(i4) - fMin5;
                        if (h(fMin, j, fMin2, fMin2, fMin2, z, z2) && h(fMin, j, fMin3, Float.intBitsToFloat(i3) - fMin3, fMin3, z3, z4) && h(fMin, j, fMin4, Float.intBitsToFloat(i3) - fMin4, Float.intBitsToFloat(i4) - fMin4, z5, z6) && h(fMin, j, fMin5, fMin5, Float.intBitsToFloat(i4) - fMin5, z7, z8)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean h(float f, long j, float f2, float f3, float f4, boolean z, boolean z2) {
        float fMin = Math.min(f2, f);
        if (fMin <= 0.0f || !z || !z2) {
            return true;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - f3;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - f4;
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat) <= fMin * fMin;
    }

    public final bja a() {
        if (!equals(dk5.b)) {
            if (equals(xj5.b)) {
                return jk9.a;
            }
            if (equals(wj5.b)) {
                return jk9.a(50);
            }
            if (!(this instanceof ek5)) {
                if (this instanceof bk5) {
                    return new ak5((bk5) this);
                }
                if (this instanceof ck5) {
                    return new zj5((ck5) this, 0);
                }
                d21.g();
                return null;
            }
            if (!d()) {
                return new yj5((ek5) this);
            }
        }
        return hxe.a;
    }

    public final boolean b(long j, long j2, float f) {
        boolean z = this instanceof bk5;
        if (z) {
            bk5 bk5Var = (bk5) this;
            double d = bk5Var.c;
            float f2 = (float) (((double) f) * d);
            float f3 = 2.0f * f2;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) - f3;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) - f3;
            long jFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat);
            long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L;
            return bk5Var.b.c(d).b(b28.f(j, (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32)), jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), f);
        }
        int i = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i) > 0.0f) {
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) > 0.0f) {
                if (equals(dk5.b)) {
                    float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                    float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j >> 32));
                    if (0.0f <= fIntBitsToFloat4 && fIntBitsToFloat4 <= fIntBitsToFloat3) {
                        float fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j & 4294967295L));
                        if (0.0f <= fIntBitsToFloat6 && fIntBitsToFloat6 <= fIntBitsToFloat5) {
                            return true;
                        }
                    }
                } else if (equals(xj5.b)) {
                    float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
                    if (b28.e(b28.f(j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i2) / 2.0f)) & 4294967295L))) <= fMin * fMin) {
                        return true;
                    }
                } else {
                    if (equals(wj5.b)) {
                        float fMin2 = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)) / 2.0f;
                        return g(j, j2, fMin2, fMin2, fMin2, fMin2);
                    }
                    if (this instanceof ek5) {
                        ek5 ek5Var = (ek5) this;
                        double d2 = f;
                        return g(j, j2, (float) (ek5Var.b * d2), (float) (ek5Var.e * d2), (float) (ek5Var.d * d2), (float) (ek5Var.c * d2));
                    }
                    if (this instanceof ck5) {
                        float fDoubleValue = (float) (((Number) ((ck5) this).b.invoke()).doubleValue() * ((double) f));
                        return g(j, j2, fDoubleValue, fDoubleValue, fDoubleValue, fDoubleValue);
                    }
                    if (z) {
                        return false;
                    }
                    d21.g();
                }
            }
        }
        return false;
    }

    public final fk5 c(double d) {
        double d2;
        double d3;
        if (!(this instanceof ek5)) {
            return this instanceof ck5 ? new ck5(new yh2(this, d, 1)) : this;
        }
        ek5 ek5Var = (ek5) this;
        double d4 = ek5Var.b - d;
        if (d4 < 0.0d) {
            d4 = 0.0d;
        }
        double d5 = ek5Var.c - d;
        if (d5 < 0.0d) {
            d5 = 0.0d;
        }
        double d6 = ek5Var.d - d;
        if (d6 < 0.0d) {
            d6 = 0.0d;
        }
        double d7 = ek5Var.e - d;
        if (d7 < 0.0d) {
            double d8 = d6;
            d3 = 0.0d;
            d2 = d8;
        } else {
            d2 = d6;
            d3 = d7;
        }
        return new ek5(d4, d5, d2, d3);
    }

    public final boolean d() {
        if (this instanceof dk5) {
            return true;
        }
        ek5 ek5Var = (ek5) this;
        return ek5Var.b == 0.0d && ek5Var.c == 0.0d && ek5Var.d == 0.0d && ek5Var.e == 0.0d;
    }

    public final Double e() {
        if (this instanceof ck5) {
            return (Double) ((ck5) this).b.invoke();
        }
        if (this instanceof bk5) {
            return ((bk5) this).b.e();
        }
        return null;
    }

    public final go f(long j, float f, ig6 ig6Var) {
        ig6Var.getClass();
        if (this instanceof bk5) {
            bk5 bk5Var = (bk5) this;
            double d = bk5Var.c;
            float f2 = (float) (((double) f) * d);
            float f3 = 2.0f * f2;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - f3)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) - f3)) << 32);
            go goVarA = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) <= 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) <= 0.0f) ? ko.a() : bk5Var.b.c(d).f(jFloatToRawIntBits, f, ig6Var);
            goVarA.n((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            return goVarA;
        }
        if ((this instanceof ek5) && !d()) {
            return d0d.g((ek5) this, j, f);
        }
        m1f m1fVarA = a().a(j, ig6Var, p1f.a(f));
        if (m1fVarA instanceof f88) {
            go goVarA2 = ko.a();
            go.c(goVarA2, ((f88) m1fVarA).c);
            return goVarA2;
        }
        if (m1fVarA instanceof g88) {
            go goVarA3 = ko.a();
            go.d(goVarA3, ((g88) m1fVarA).c);
            return goVarA3;
        }
        if (m1fVarA instanceof e88) {
            return ((e88) m1fVarA).c;
        }
        d21.g();
        return null;
    }
}
