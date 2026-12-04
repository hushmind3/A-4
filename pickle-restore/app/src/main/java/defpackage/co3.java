package defpackage;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class co3 implements kwa {
    public int a;
    public int b;
    public int c;
    public final Object d;
    public Serializable e;
    public Serializable f;
    public Object g;
    public Object h;

    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Serializable, short[]] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.Serializable, short[]] */
    public co3(lwa lwaVar) {
        this.h = lwaVar;
        int i = lwaVar.h;
        this.d = new short[i];
        int i2 = i * lwaVar.b;
        this.e = new short[i2];
        this.f = new short[i2];
        this.g = new short[i2];
    }

    @Override // defpackage.kwa
    public Object a() {
        return (short[]) this.e;
    }

    @Override // defpackage.kwa
    public void b(int i, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = (short[]) this.e;
        lwa lwaVar = (lwa) this.h;
        shortBufferAsShortBuffer.get(sArr, lwaVar.j * lwaVar.b, i / 2);
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.kwa
    public void c(int i, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = (short[]) this.f;
        int i2 = ((lwa) this.h).b;
        shortBufferAsShortBuffer.put(sArr, 0, i * i2);
        byteBuffer.position((i * 2 * i2) + byteBuffer.position());
    }

    @Override // defpackage.kwa
    public void d(int i, int i2) {
        for (int i3 = 0; i3 < ((lwa) this.h).b * i2; i3++) {
            ((short[]) this.e)[i + i3] = 0;
        }
    }

    @Override // defpackage.kwa
    public void e(int i, int i2) {
        short[] sArr = (short[]) this.e;
        lwa lwaVar = (lwa) this.h;
        int i3 = lwaVar.h / i2;
        int i4 = lwaVar.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            ((short[]) this.d)[i7] = (short) (i8 / i5);
        }
    }

    @Override // defpackage.kwa
    public int f(int i, int i2, int i3) {
        return s((short[]) this.e, i, i2, i3);
    }

    @Override // defpackage.kwa
    public void flush() {
        this.c = 0;
        this.a = 0;
        this.b = 0;
    }

    @Override // defpackage.kwa
    public void g() {
        this.c = this.a;
    }

    @Override // defpackage.kwa
    public Object h() {
        return (short[]) this.f;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, short[]] */
    @Override // defpackage.kwa
    public void i(int i) {
        this.f = r((short[]) this.f, ((lwa) this.h).k, i);
    }

    @Override // defpackage.kwa
    public boolean j() {
        int i = this.a;
        return i != 0 && ((lwa) this.h).p != 0 && this.b <= i * 3 && i * 2 > this.c * 3;
    }

    @Override // defpackage.kwa
    public void k(long j, int i, long j2) {
        int i2 = 0;
        while (true) {
            lwa lwaVar = (lwa) this.h;
            int i3 = lwaVar.b;
            if (i2 >= i3) {
                return;
            }
            short[] sArr = (short[]) this.f;
            int i4 = (lwaVar.k * i3) + i2;
            short[] sArr2 = (short[]) this.g;
            int i5 = (i * i3) + i2;
            short s = sArr2[i5];
            short s2 = sArr2[i5 + i3];
            long j3 = ((long) lwaVar.n) * j;
            int i6 = lwaVar.m;
            long j4 = ((long) (i6 + 1)) * j2;
            long j5 = j4 - j3;
            long j6 = j4 - (((long) i6) * j2);
            sArr[i4] = (short) ((((j6 - j5) * ((long) s2)) + (((long) s) * j5)) / j6);
            i2++;
        }
    }

    @Override // defpackage.kwa
    public Object l() {
        return (short[]) this.g;
    }

    @Override // defpackage.kwa
    public void m(int i, int i2, int i3, int i4, int i5) {
        short[] sArr = (short[]) this.f;
        short[] sArr2 = (short[]) this.e;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i8] * i10) + ((i - i10) * sArr2[i9])) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }

    @Override // defpackage.kwa
    public void n(int i) {
        this.g = r((short[]) this.g, ((lwa) this.h).l, i);
    }

    @Override // defpackage.kwa
    public int o() {
        return 2;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, short[]] */
    @Override // defpackage.kwa
    public void p(int i) {
        this.e = r((short[]) this.e, ((lwa) this.h).j, i);
    }

    @Override // defpackage.kwa
    public int q(int i, int i2) {
        return s((short[]) this.d, 0, i, i2);
    }

    public short[] r(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = ((lwa) this.h).b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    public int s(short[] sArr, int i, int i2, int i3) {
        int i4 = i * ((lwa) this.h).b;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                iAbs += Math.abs(sArr[i4 + i9] - sArr[(i4 + i2) + i9]);
            }
            if (iAbs * i7 < i6 * i2) {
                i7 = i2;
                i6 = iAbs;
            }
            if (iAbs * i5 > i8 * i2) {
                i5 = i2;
                i8 = iAbs;
            }
            i2++;
        }
        this.a = i6 / i7;
        this.b = i8 / i5;
        return i7;
    }

    public co3(byte[] bArr, String str, ArrayList arrayList, String str2, int i, int i2, int i3) {
        this.d = bArr;
        this.e = str;
        this.g = arrayList;
        this.f = str2;
        this.a = i2;
        this.b = i;
        this.c = i3;
    }
}
