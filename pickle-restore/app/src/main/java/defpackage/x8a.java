package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class x8a {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public x8a f;
    public x8a g;

    public x8a(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final x8a a() {
        x8a x8aVar = this.f;
        if (x8aVar == this) {
            x8aVar = null;
        }
        x8a x8aVar2 = this.g;
        x8aVar2.getClass();
        x8aVar2.f = this.f;
        x8a x8aVar3 = this.f;
        x8aVar3.getClass();
        x8aVar3.g = this.g;
        this.f = null;
        this.g = null;
        return x8aVar;
    }

    public final void b(x8a x8aVar) {
        x8aVar.getClass();
        x8aVar.g = this;
        x8aVar.f = this.f;
        x8a x8aVar2 = this.f;
        x8aVar2.getClass();
        x8aVar2.g = x8aVar;
        this.f = x8aVar;
    }

    public final x8a c() {
        this.d = true;
        return new x8a(this.a, this.b, this.c, true, false);
    }

    public final void d(x8a x8aVar, int i) {
        x8aVar.getClass();
        byte[] bArr = x8aVar.a;
        if (!x8aVar.e) {
            in3.j("only owner can write");
            return;
        }
        int i2 = x8aVar.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (x8aVar.d) {
                zq9.b();
                return;
            }
            int i4 = x8aVar.b;
            if (i3 - i4 > 8192) {
                zq9.b();
                return;
            }
            g40.p(0, i4, i2, bArr, bArr);
            i2 = x8aVar.c - x8aVar.b;
            x8aVar.c = i2;
            x8aVar.b = 0;
        }
        int i5 = this.b;
        g40.p(i2, i5, i5 + i, this.a, bArr);
        x8aVar.c += i;
        this.b += i;
    }

    public x8a() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
