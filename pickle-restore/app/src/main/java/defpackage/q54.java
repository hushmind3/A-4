package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class q54 {
    public final p54 a;

    static {
        new q54("", 0, 0);
    }

    public q54(String str, int i, int i2) {
        this.a = new p54(str, i, i2);
    }

    public static q54 a(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        String string;
        if (z) {
            int i7 = i / 2;
            int i8 = i2 / 2;
            StringBuilder sbN = ig0.n("M0,", i8, " A", i7, ",");
            qz3.t(sbN, i8, " 0 1,1 ", i, ",");
            qz3.t(sbN, i8, " A", i7, ",");
            sbN.append(i8);
            sbN.append(" 0 1,1 0,");
            sbN.append(i8);
            sbN.append(" Z");
            string = sbN.toString();
        } else {
            StringBuilder sb = new StringBuilder("M ");
            int iMin = Math.min(i / 2, i2 / 2);
            int iMin2 = Math.min(iMin, i3);
            int iMin3 = Math.min(iMin, i4);
            int iMin4 = Math.min(iMin, i5);
            int iMin5 = Math.min(iMin, i6);
            sb.append(iMin2);
            sb.append(",0 L ");
            sb.append(i - iMin3);
            sb.append(",0");
            if (iMin3 > 0) {
                qz3.u(sb, " A ", iMin3, ",", iMin3);
                qz3.u(sb, " 0 0,1 ", i, ",", iMin3);
            }
            sb.append(" L ");
            sb.append(i);
            sb.append(",");
            sb.append(i2 - iMin4);
            if (iMin4 > 0) {
                qz3.u(sb, " A ", iMin4, ",", iMin4);
                sb.append(" 0 0,1 ");
                sb.append(i - iMin4);
                sb.append(",");
                sb.append(i2);
            }
            qz3.u(sb, " L ", iMin5, ",", i2);
            if (iMin5 > 0) {
                qz3.u(sb, " A ", iMin5, ",", iMin5);
                sb.append(" 0 0,1 0,");
                sb.append(i2 - iMin5);
            }
            if (iMin2 > 0) {
                qz3.u(sb, " L 0,", iMin2, " A ", iMin2);
                qz3.u(sb, ",", iMin2, " 0 0,1 ", iMin2);
                sb.append(",0");
            }
            sb.append(" Z");
            string = sb.toString();
        }
        return new q54(string, i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q54) {
            return this.a.equals(((q54) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
