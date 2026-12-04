package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface jz3 {
    default float A(long j) {
        if (!plb.a(olb.b(j), 4294967296L)) {
            iu5.b("Only Sp can convert to Px");
        }
        float[] fArr = g35.a;
        if (d0() < 1.03f) {
            return d0() * olb.c(j);
        }
        f35 f35VarA = g35.a(d0());
        if (f35VarA != null) {
            return f35VarA.b(olb.c(j));
        }
        return d0() * olb.c(j);
    }

    default long E0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fK0 = k0(g74.b(j));
        float fK1 = k0(g74.a(j));
        return (((long) Float.floatToRawIntBits(fK0)) << 32) | (((long) Float.floatToRawIntBits(fK1)) & 4294967295L);
    }

    default float H0(long j) {
        if (!plb.a(olb.b(j), 4294967296L)) {
            iu5.b("Only Sp can convert to Px");
        }
        return k0(A(j));
    }

    default long O(float f) {
        return s(V(f));
    }

    default float S(int i) {
        return i / c();
    }

    default float V(float f) {
        return f / c();
    }

    float c();

    float d0();

    default float k0(float f) {
        return c() * f;
    }

    default long s(float f) {
        float[] fArr = g35.a;
        if (d0() < 1.03f) {
            return pne.j(f / d0(), 4294967296L);
        }
        f35 f35VarA = g35.a(d0());
        return pne.j(f35VarA != null ? f35VarA.a(f) : f / d0(), 4294967296L);
    }

    default long t(long j) {
        if (j != 9205357640488583168L) {
            return x2f.a(V(Float.intBitsToFloat((int) (j >> 32))), V(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default int z0(float f) {
        float fK0 = k0(f);
        if (Float.isInfinite(fK0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fK0);
    }
}
