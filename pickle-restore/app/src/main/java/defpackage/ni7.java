package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ni7 {
    public final li7[] a;
    public final long b;

    public ni7(List list) {
        this((li7[]) list.toArray(new li7[0]));
    }

    public final ni7 a(li7... li7VarArr) {
        if (li7VarArr.length == 0) {
            return this;
        }
        String str = m1c.a;
        li7[] li7VarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(li7VarArr2, li7VarArr2.length + li7VarArr.length);
        System.arraycopy(li7VarArr, 0, objArrCopyOf, li7VarArr2.length, li7VarArr.length);
        return new ni7(this.b, (li7[]) objArrCopyOf);
    }

    public final ni7 b(ni7 ni7Var) {
        return ni7Var == null ? this : a(ni7Var.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ni7.class == obj.getClass()) {
            ni7 ni7Var = (ni7) obj;
            if (Arrays.equals(this.a, ni7Var.a) && this.b == ni7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return pne.i(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    public ni7(long j, li7... li7VarArr) {
        this.b = j;
        this.a = li7VarArr;
    }

    public ni7(li7... li7VarArr) {
        this(-9223372036854775807L, li7VarArr);
    }
}
