package defpackage;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ihd implements Comparable {
    public static final ghd d = new ghd();
    public static final long e = 3153600000000000000L;
    public static final long f = -3153600000000000000L;
    public static final long g = 1000000000;
    public final hhd a;
    public final long b;
    public volatile boolean c;

    public ihd(hhd hhdVar, long j, long j2) {
        this.a = hhdVar;
        long jMin = Math.min(e, Math.max(f, j2));
        this.b = j + jMin;
        this.c = jMin <= 0;
    }

    public final long a() {
        long jNanoTime = System.nanoTime();
        if (!this.c && this.b - jNanoTime <= 0) {
            this.c = true;
        }
        return this.b - jNanoTime;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ihd ihdVar) {
        hhd hhdVar = ihdVar.a;
        hhd hhdVar2 = this.a;
        if (hhdVar2 == hhdVar) {
            return Long.compare(this.b, ihdVar.b);
        }
        String string = hhdVar2.toString();
        String string2 = hhdVar.toString();
        StringBuilder sb = new StringBuilder(string2.length() + string.length() + 14 + 58);
        xf6.o(sb, "Tickers (", string, " and ", string2);
        sb.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ihd)) {
            return false;
        }
        ihd ihdVar = (ihd) obj;
        return this.a == ihdVar.a && this.b == ihdVar.b;
    }

    public final int hashCode() {
        return Objects.hash(this.a, Long.valueOf(this.b));
    }

    public final String toString() {
        long jA = a();
        long jAbs = Math.abs(jA);
        long j = g;
        long j2 = jAbs / j;
        long jAbs2 = Math.abs(jA) % j;
        StringBuilder sb = new StringBuilder();
        if (jA < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        ghd ghdVar = d;
        hhd hhdVar = this.a;
        if (hhdVar != ghdVar) {
            String string = hhdVar.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 10);
            sb2.append(" (ticker=");
            sb2.append(string);
            sb2.append(')');
            sb.append(sb2.toString());
        }
        return sb.toString();
    }
}
