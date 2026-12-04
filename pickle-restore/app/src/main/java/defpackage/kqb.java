package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class kqb {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public kqb(int i, byte[] bArr, int i2, int i3) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kqb.class != obj.getClass()) {
            return false;
        }
        kqb kqbVar = (kqb) obj;
        return this.a == kqbVar.a && this.c == kqbVar.c && this.d == kqbVar.d && Arrays.equals(this.b, kqbVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
