package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class d4c {
    public static final int[] e = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    public static final d4c[] f = a();
    public final int a;
    public final int[] b;
    public final kwd[] c;
    public final int d;

    public d4c(int i, int[] iArr, kwd... kwdVarArr) {
        this.a = i;
        this.b = iArr;
        this.c = kwdVarArr;
        kwd kwdVar = kwdVarArr[0];
        int i2 = kwdVar.b;
        int i3 = 0;
        for (om0 om0Var : (om0[]) kwdVar.c) {
            i3 += (om0Var.b + i2) * om0Var.a;
        }
        this.d = i3;
    }

    public static d4c[] a() {
        int i = 21;
        int i2 = 10;
        d4c d4cVar = new d4c(1, new int[0], new kwd(7, new om0[]{new om0(1, 19)}, i), new kwd(i2, new om0[]{new om0(1, 16)}, i), new kwd(13, new om0[]{new om0(1, 13)}, i), new kwd(17, new om0[]{new om0(1, 9)}, i));
        int i3 = 22;
        d4c d4cVar2 = new d4c(2, new int[]{6, 18}, new kwd(i2, new om0[]{new om0(1, 34)}, i), new kwd(16, new om0[]{new om0(1, 28)}, i), new kwd(i3, new om0[]{new om0(1, 22)}, i), new kwd(28, new om0[]{new om0(1, 16)}, i));
        kwd kwdVar = new kwd(15, new om0[]{new om0(1, 55)}, i);
        int i4 = 26;
        d4c d4cVar3 = new d4c(3, new int[]{6, 22}, kwdVar, new kwd(i4, new om0[]{new om0(1, 44)}, i), new kwd(18, new om0[]{new om0(2, 17)}, i), new kwd(i3, new om0[]{new om0(2, 13)}, i));
        d4c d4cVar4 = new d4c(4, new int[]{6, 26}, new kwd(20, new om0[]{new om0(1, 80)}, i), new kwd(18, new om0[]{new om0(2, 32)}, i), new kwd(i4, new om0[]{new om0(2, 24)}, i), new kwd(16, new om0[]{new om0(4, 9)}, i));
        d4c d4cVar5 = new d4c(5, new int[]{6, 30}, new kwd(i4, new om0[]{new om0(1, 108)}, i), new kwd(24, new om0[]{new om0(2, 43)}, i), new kwd(18, new om0[]{new om0(2, 15), new om0(2, 16)}, i), new kwd(22, new om0[]{new om0(2, 11), new om0(2, 12)}, i));
        d4c d4cVar6 = new d4c(6, new int[]{6, 34}, new kwd(18, new om0[]{new om0(2, 68)}, i), new kwd(16, new om0[]{new om0(4, 27)}, i), new kwd(24, new om0[]{new om0(4, 19)}, i), new kwd(28, new om0[]{new om0(4, 15)}, i));
        int i5 = 18;
        int i6 = 21;
        d4c d4cVar7 = new d4c(7, new int[]{6, 22, 38}, new kwd(20, new om0[]{new om0(2, 78)}, i), new kwd(i5, new om0[]{new om0(4, 31)}, i), new kwd(i5, new om0[]{new om0(2, 14), new om0(4, 15)}, 21), new kwd(26, new om0[]{new om0(4, 13), new om0(1, 14)}, i6));
        d4c d4cVar8 = new d4c(8, new int[]{6, 24, 42}, new kwd(24, new om0[]{new om0(2, 97)}, i6), new kwd(22, new om0[]{new om0(2, 38), new om0(2, 39)}, i6), new kwd(22, new om0[]{new om0(4, 18), new om0(2, 19)}, 21), new kwd(26, new om0[]{new om0(4, 14), new om0(2, 15)}, 21));
        int i7 = 21;
        d4c d4cVar9 = new d4c(9, new int[]{6, 26, 46}, new kwd(30, new om0[]{new om0(2, 116)}, i7), new kwd(22, new om0[]{new om0(3, 36), new om0(2, 37)}, i7), new kwd(20, new om0[]{new om0(4, 16), new om0(4, 17)}, 21), new kwd(24, new om0[]{new om0(4, 12), new om0(4, 13)}, 21));
        int i8 = 21;
        int i9 = 21;
        d4c d4cVar10 = new d4c(10, new int[]{6, 28, 50}, new kwd(18, new om0[]{new om0(2, 68), new om0(2, 69)}, i8), new kwd(26, new om0[]{new om0(4, 43), new om0(1, 44)}, i8), new kwd(24, new om0[]{new om0(6, 19), new om0(2, 20)}, 21), new kwd(28, new om0[]{new om0(6, 15), new om0(2, 16)}, i9));
        d4c d4cVar11 = new d4c(11, new int[]{6, 30, 54}, new kwd(20, new om0[]{new om0(4, 81)}, i9), new kwd(30, new om0[]{new om0(1, 50), new om0(4, 51)}, i9), new kwd(28, new om0[]{new om0(4, 22), new om0(4, 23)}, 21), new kwd(24, new om0[]{new om0(3, 12), new om0(8, 13)}, 21));
        int i10 = 21;
        int i11 = 21;
        d4c d4cVar12 = new d4c(12, new int[]{6, 32, 58}, new kwd(24, new om0[]{new om0(2, 92), new om0(2, 93)}, i10), new kwd(22, new om0[]{new om0(6, 36), new om0(2, 37)}, i10), new kwd(26, new om0[]{new om0(4, 20), new om0(6, 21)}, i10), new kwd(28, new om0[]{new om0(7, 14), new om0(4, 15)}, i11));
        d4c d4cVar13 = new d4c(13, new int[]{6, 34, 62}, new kwd(26, new om0[]{new om0(4, 107)}, i11), new kwd(22, new om0[]{new om0(8, 37), new om0(1, 38)}, i11), new kwd(24, new om0[]{new om0(8, 20), new om0(4, 21)}, i11), new kwd(22, new om0[]{new om0(12, 11), new om0(4, 12)}, 21));
        int i12 = 21;
        d4c d4cVar14 = new d4c(14, new int[]{6, 26, 46, 66}, new kwd(30, new om0[]{new om0(3, 115), new om0(1, 116)}, i12), new kwd(24, new om0[]{new om0(4, 40), new om0(5, 41)}, i12), new kwd(20, new om0[]{new om0(11, 16), new om0(5, 17)}, 21), new kwd(24, new om0[]{new om0(11, 12), new om0(5, 13)}, 21));
        int i13 = 21;
        d4c d4cVar15 = new d4c(15, new int[]{6, 26, 48, 70}, new kwd(22, new om0[]{new om0(5, 87), new om0(1, 88)}, i13), new kwd(24, new om0[]{new om0(5, 41), new om0(5, 42)}, i13), new kwd(30, new om0[]{new om0(5, 24), new om0(7, 25)}, 21), new kwd(24, new om0[]{new om0(11, 12), new om0(7, 13)}, 21));
        int i14 = 21;
        d4c d4cVar16 = new d4c(16, new int[]{6, 26, 50, 74}, new kwd(24, new om0[]{new om0(5, 98), new om0(1, 99)}, i14), new kwd(28, new om0[]{new om0(7, 45), new om0(3, 46)}, i14), new kwd(24, new om0[]{new om0(15, 19), new om0(2, 20)}, 21), new kwd(30, new om0[]{new om0(3, 15), new om0(13, 16)}, 21));
        int i15 = 21;
        d4c d4cVar17 = new d4c(17, new int[]{6, 30, 54, 78}, new kwd(28, new om0[]{new om0(1, 107), new om0(5, 108)}, i15), new kwd(28, new om0[]{new om0(10, 46), new om0(1, 47)}, i15), new kwd(28, new om0[]{new om0(1, 22), new om0(15, 23)}, 21), new kwd(28, new om0[]{new om0(2, 14), new om0(17, 15)}, 21));
        int i16 = 21;
        d4c d4cVar18 = new d4c(18, new int[]{6, 30, 56, 82}, new kwd(30, new om0[]{new om0(5, 120), new om0(1, 121)}, i16), new kwd(26, new om0[]{new om0(9, 43), new om0(4, 44)}, i16), new kwd(28, new om0[]{new om0(17, 22), new om0(1, 23)}, 21), new kwd(28, new om0[]{new om0(2, 14), new om0(19, 15)}, 21));
        int i17 = 21;
        d4c d4cVar19 = new d4c(19, new int[]{6, 30, 58, 86}, new kwd(28, new om0[]{new om0(3, 113), new om0(4, 114)}, i17), new kwd(26, new om0[]{new om0(3, 44), new om0(11, 45)}, i17), new kwd(26, new om0[]{new om0(17, 21), new om0(4, 22)}, 21), new kwd(26, new om0[]{new om0(9, 13), new om0(16, 14)}, 21));
        int i18 = 21;
        int i19 = 28;
        d4c d4cVar20 = new d4c(20, new int[]{6, 34, 62, 90}, new kwd(28, new om0[]{new om0(3, 107), new om0(5, 108)}, i18), new kwd(26, new om0[]{new om0(3, 41), new om0(13, 42)}, i18), new kwd(30, new om0[]{new om0(15, 24), new om0(5, 25)}, 21), new kwd(i19, new om0[]{new om0(15, 15), new om0(10, 16)}, 21));
        int i20 = 21;
        d4c d4cVar21 = new d4c(21, new int[]{6, 28, 50, 72, 94}, new kwd(i19, new om0[]{new om0(4, 116), new om0(4, 117)}, i20), new kwd(26, new om0[]{new om0(17, 42)}, i20), new kwd(28, new om0[]{new om0(17, 22), new om0(6, 23)}, 21), new kwd(30, new om0[]{new om0(19, 16), new om0(6, 17)}, 21));
        int i21 = 21;
        int i22 = 28;
        d4c d4cVar22 = new d4c(22, new int[]{6, 26, 50, 74, 98}, new kwd(i22, new om0[]{new om0(2, 111), new om0(7, 112)}, i21), new kwd(i22, new om0[]{new om0(17, 46)}, i21), new kwd(30, new om0[]{new om0(7, 24), new om0(16, 25)}, 21), new kwd(24, new om0[]{new om0(34, 13)}, 21));
        d4c d4cVar23 = new d4c(23, new int[]{6, 30, 54, 78, 102}, new kwd(30, new om0[]{new om0(4, 121), new om0(5, 122)}, 21), new kwd(28, new om0[]{new om0(4, 47), new om0(14, 48)}, 21), new kwd(30, new om0[]{new om0(11, 24), new om0(14, 25)}, 21), new kwd(30, new om0[]{new om0(16, 15), new om0(14, 16)}, 21));
        int i23 = 21;
        d4c d4cVar24 = new d4c(24, new int[]{6, 28, 54, 80, 106}, new kwd(30, new om0[]{new om0(6, 117), new om0(4, 118)}, i23), new kwd(28, new om0[]{new om0(6, 45), new om0(14, 46)}, i23), new kwd(30, new om0[]{new om0(11, 24), new om0(16, 25)}, 21), new kwd(30, new om0[]{new om0(30, 16), new om0(2, 17)}, 21));
        int i24 = 21;
        d4c d4cVar25 = new d4c(25, new int[]{6, 32, 58, 84, 110}, new kwd(26, new om0[]{new om0(8, 106), new om0(4, 107)}, i24), new kwd(28, new om0[]{new om0(8, 47), new om0(13, 48)}, i24), new kwd(30, new om0[]{new om0(7, 24), new om0(22, 25)}, 21), new kwd(30, new om0[]{new om0(22, 15), new om0(13, 16)}, 21));
        int i25 = 28;
        d4c d4cVar26 = new d4c(26, new int[]{6, 30, 58, 86, 114}, new kwd(i25, new om0[]{new om0(10, 114), new om0(2, 115)}, 21), new kwd(i25, new om0[]{new om0(19, 46), new om0(4, 47)}, 21), new kwd(28, new om0[]{new om0(28, 22), new om0(6, 23)}, 21), new kwd(30, new om0[]{new om0(33, 16), new om0(4, 17)}, 21));
        int i26 = 21;
        d4c d4cVar27 = new d4c(27, new int[]{6, 34, 62, 90, 118}, new kwd(30, new om0[]{new om0(8, 122), new om0(4, 123)}, i26), new kwd(28, new om0[]{new om0(22, 45), new om0(3, 46)}, i26), new kwd(30, new om0[]{new om0(8, 23), new om0(26, 24)}, 21), new kwd(30, new om0[]{new om0(12, 15), new om0(28, 16)}, 21));
        int i27 = 21;
        d4c d4cVar28 = new d4c(28, new int[]{6, 26, 50, 74, 98, 122}, new kwd(30, new om0[]{new om0(3, 117), new om0(10, 118)}, i27), new kwd(28, new om0[]{new om0(3, 45), new om0(23, 46)}, i27), new kwd(30, new om0[]{new om0(4, 24), new om0(31, 25)}, 21), new kwd(30, new om0[]{new om0(11, 15), new om0(31, 16)}, 21));
        int i28 = 21;
        d4c d4cVar29 = new d4c(29, new int[]{6, 30, 54, 78, 102, 126}, new kwd(30, new om0[]{new om0(7, 116), new om0(7, 117)}, i28), new kwd(28, new om0[]{new om0(21, 45), new om0(7, 46)}, i28), new kwd(30, new om0[]{new om0(1, 23), new om0(37, 24)}, 21), new kwd(30, new om0[]{new om0(19, 15), new om0(26, 16)}, 21));
        int i29 = 21;
        int i30 = 30;
        d4c d4cVar30 = new d4c(30, new int[]{6, 26, 52, 78, 104, 130}, new kwd(30, new om0[]{new om0(5, 115), new om0(10, 116)}, i29), new kwd(28, new om0[]{new om0(19, 47), new om0(10, 48)}, i29), new kwd(30, new om0[]{new om0(15, 24), new om0(25, 25)}, i29), new kwd(i30, new om0[]{new om0(23, 15), new om0(25, 16)}, 21));
        int i31 = 21;
        int i32 = 21;
        int i33 = 30;
        d4c d4cVar31 = new d4c(31, new int[]{6, 30, 56, 82, 108, 134}, new kwd(i30, new om0[]{new om0(13, 115), new om0(3, 116)}, i31), new kwd(28, new om0[]{new om0(2, 46), new om0(29, 47)}, i31), new kwd(30, new om0[]{new om0(42, 24), new om0(1, 25)}, 21), new kwd(i33, new om0[]{new om0(23, 15), new om0(28, 16)}, i32));
        d4c d4cVar32 = new d4c(32, new int[]{6, 34, 60, 86, 112, 138}, new kwd(i33, new om0[]{new om0(17, 115)}, i32), new kwd(28, new om0[]{new om0(10, 46), new om0(23, 47)}, i32), new kwd(30, new om0[]{new om0(10, 24), new om0(35, 25)}, 21), new kwd(30, new om0[]{new om0(19, 15), new om0(35, 16)}, 21));
        int i34 = 21;
        d4c d4cVar33 = new d4c(33, new int[]{6, 30, 58, 86, 114, 142}, new kwd(30, new om0[]{new om0(17, 115), new om0(1, 116)}, i34), new kwd(28, new om0[]{new om0(14, 46), new om0(21, 47)}, i34), new kwd(30, new om0[]{new om0(29, 24), new om0(19, 25)}, 21), new kwd(30, new om0[]{new om0(11, 15), new om0(46, 16)}, 21));
        int i35 = 21;
        d4c d4cVar34 = new d4c(34, new int[]{6, 34, 62, 90, 118, 146}, new kwd(30, new om0[]{new om0(13, 115), new om0(6, 116)}, i35), new kwd(28, new om0[]{new om0(14, 46), new om0(23, 47)}, i35), new kwd(30, new om0[]{new om0(44, 24), new om0(7, 25)}, 21), new kwd(30, new om0[]{new om0(59, 16), new om0(1, 17)}, 21));
        int i36 = 21;
        d4c d4cVar35 = new d4c(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new kwd(30, new om0[]{new om0(12, 121), new om0(7, 122)}, i36), new kwd(28, new om0[]{new om0(12, 47), new om0(26, 48)}, i36), new kwd(30, new om0[]{new om0(39, 24), new om0(14, 25)}, 21), new kwd(30, new om0[]{new om0(22, 15), new om0(41, 16)}, 21));
        int i37 = 21;
        d4c d4cVar36 = new d4c(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new kwd(30, new om0[]{new om0(6, 121), new om0(14, 122)}, i37), new kwd(28, new om0[]{new om0(6, 47), new om0(34, 48)}, i37), new kwd(30, new om0[]{new om0(46, 24), new om0(10, 25)}, 21), new kwd(30, new om0[]{new om0(2, 15), new om0(64, 16)}, 21));
        int i38 = 21;
        d4c d4cVar37 = new d4c(37, new int[]{6, 28, 54, 80, 106, 132, 158}, new kwd(30, new om0[]{new om0(17, 122), new om0(4, 123)}, i38), new kwd(28, new om0[]{new om0(29, 46), new om0(14, 47)}, i38), new kwd(30, new om0[]{new om0(49, 24), new om0(10, 25)}, 21), new kwd(30, new om0[]{new om0(24, 15), new om0(46, 16)}, 21));
        int i39 = 21;
        d4c d4cVar38 = new d4c(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new kwd(30, new om0[]{new om0(4, 122), new om0(18, 123)}, i39), new kwd(28, new om0[]{new om0(13, 46), new om0(32, 47)}, i39), new kwd(30, new om0[]{new om0(48, 24), new om0(14, 25)}, 21), new kwd(30, new om0[]{new om0(42, 15), new om0(32, 16)}, 21));
        int i40 = 21;
        d4c d4cVar39 = new d4c(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new kwd(30, new om0[]{new om0(20, 117), new om0(4, 118)}, i40), new kwd(28, new om0[]{new om0(40, 47), new om0(7, 48)}, i40), new kwd(30, new om0[]{new om0(43, 24), new om0(22, 25)}, 21), new kwd(30, new om0[]{new om0(10, 15), new om0(67, 16)}, 21));
        int i41 = 21;
        return new d4c[]{d4cVar, d4cVar2, d4cVar3, d4cVar4, d4cVar5, d4cVar6, d4cVar7, d4cVar8, d4cVar9, d4cVar10, d4cVar11, d4cVar12, d4cVar13, d4cVar14, d4cVar15, d4cVar16, d4cVar17, d4cVar18, d4cVar19, d4cVar20, d4cVar21, d4cVar22, d4cVar23, d4cVar24, d4cVar25, d4cVar26, d4cVar27, d4cVar28, d4cVar29, d4cVar30, d4cVar31, d4cVar32, d4cVar33, d4cVar34, d4cVar35, d4cVar36, d4cVar37, d4cVar38, d4cVar39, new d4c(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new kwd(30, new om0[]{new om0(19, 118), new om0(6, 119)}, i41), new kwd(28, new om0[]{new om0(18, 47), new om0(31, 48)}, i41), new kwd(30, new om0[]{new om0(34, 24), new om0(34, 25)}, 21), new kwd(30, new om0[]{new om0(20, 15), new om0(61, 16)}, 21))};
    }

    public static d4c b(int i) {
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        for (int i4 = 0; i4 < 34; i4++) {
            int i5 = e[i4];
            if (i5 == i) {
                return c(i4 + 7);
            }
            int iBitCount = Integer.bitCount(i5 ^ i);
            if (iBitCount < i2) {
                i3 = i4 + 7;
                i2 = iBitCount;
            }
        }
        if (i2 <= 3) {
            return c(i3);
        }
        return null;
    }

    public static d4c c(int i) {
        if (i >= 1 && i <= 40) {
            return f[i - 1];
        }
        zq9.b();
        return null;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
