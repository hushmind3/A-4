package defpackage;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes2.dex */
public final class y67 {
    public final int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public y67(int i) {
        char c;
        this.f = new cn9(256);
        int i2 = 4;
        if (i != 2) {
            if (i == 3) {
                this.b = 6;
                this.c = 5;
                this.d = 4;
                this.a = 128;
                i2 = 6;
            } else {
                if (i != 5) {
                    in3.n(xf6.f(i, "The mode ", "is not supported by Crystals Dilithium!"));
                    throw null;
                }
                i2 = 8;
                this.b = 8;
                this.c = 7;
                this.d = 2;
                this.a = 96;
            }
            c = 0;
        } else {
            this.b = 4;
            this.c = 4;
            this.d = 2;
            this.a = 96;
            c = 0;
        }
        this.g = new kr9(20);
        this.e = (i2 * 320) + 32;
        if (c == 0 || c == 0) {
            return;
        }
        cp4.h("Wrong Dilithium Gamma1!");
        throw null;
    }

    public String a() {
        String str;
        char[] cArr;
        char c;
        int i;
        char c2;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        String str2 = (String) this.f;
        this.g = str2.toCharArray();
        String strB = b();
        if (strB != null) {
            do {
                int i2 = this.b;
                int i3 = this.a;
                if (i2 != i3) {
                    char c3 = ((char[]) this.g)[i2];
                    if (c3 == '\"') {
                        int i4 = i2 + 1;
                        this.b = i4;
                        this.c = i4;
                        this.d = i4;
                        while (true) {
                            int i5 = this.b;
                            if (i5 != i3) {
                                char[] cArr2 = (char[]) this.g;
                                char c4 = cArr2[i5];
                                if (c4 == '\"') {
                                    this.b = i5 + 1;
                                    while (true) {
                                        int i6 = this.b;
                                        if (i6 >= i3 || ((char[]) this.g)[i6] != ' ') {
                                            break;
                                        }
                                        this.b = i6 + 1;
                                    }
                                    char[] cArr3 = (char[]) this.g;
                                    int i7 = this.c;
                                    str = new String(cArr3, i7, this.d - i7);
                                    break;
                                }
                                int i8 = this.d;
                                if (c4 == '\\') {
                                    cArr2[i8] = c();
                                } else {
                                    cArr2[i8] = c4;
                                }
                                this.b++;
                                this.d++;
                            } else {
                                in3.j("Unexpected end of DN: ".concat(str2));
                            }
                        }
                    } else if (c3 != '#') {
                        if (c3 == '+' || c3 == ',' || c3 == ';') {
                            str = "";
                        } else {
                            this.c = i2;
                            this.d = i2;
                            while (true) {
                                int i9 = this.b;
                                char[] cArr4 = (char[]) this.g;
                                if (i9 >= i3) {
                                    int i10 = this.c;
                                    str = new String(cArr4, i10, this.d - i10);
                                    break;
                                }
                                char c5 = cArr4[i9];
                                if (c5 != ' ') {
                                    if (c5 != ';') {
                                        if (c5 == '\\') {
                                            int i11 = this.d;
                                            this.d = i11 + 1;
                                            cArr4[i11] = c();
                                            this.b++;
                                        } else if (c5 != '+' && c5 != ',') {
                                            int i12 = this.d;
                                            this.d = i12 + 1;
                                            cArr4[i12] = c5;
                                            this.b = i9 + 1;
                                        }
                                    }
                                    int i13 = this.c;
                                    str = new String(cArr4, i13, this.d - i13);
                                    break;
                                }
                                int i14 = this.d;
                                this.e = i14;
                                this.b = i9 + 1;
                                this.d = i14 + 1;
                                cArr4[i14] = ' ';
                                while (true) {
                                    i = this.b;
                                    if (i >= i3) {
                                        break;
                                    }
                                    char[] cArr5 = (char[]) this.g;
                                    if (cArr5[i] != ' ') {
                                        break;
                                    }
                                    int i15 = this.d;
                                    this.d = i15 + 1;
                                    cArr5[i15] = ' ';
                                    this.b = i + 1;
                                }
                                if (i == i3 || (c2 = ((char[]) this.g)[i]) == ',' || c2 == '+' || c2 == ';') {
                                    char[] cArr6 = (char[]) this.g;
                                    int i16 = this.c;
                                    str = new String(cArr6, i16, this.e - i16);
                                    break;
                                }
                            }
                        }
                    } else {
                        if (i2 + 4 >= i3) {
                            in3.j("Unexpected end of DN: ".concat(str2));
                            return null;
                        }
                        this.c = i2;
                        this.b = i2 + 1;
                        while (true) {
                            int i17 = this.b;
                            if (i17 == i3 || (c = (cArr = (char[]) this.g)[i17]) == '+' || c == ',' || c == ';') {
                                this.d = i17;
                                break;
                            }
                            int i18 = i17 + 1;
                            if (c == ' ') {
                                this.d = i17;
                                this.b = i18;
                                while (true) {
                                    int i19 = this.b;
                                    if (i19 >= i3 || ((char[]) this.g)[i19] != ' ') {
                                        break;
                                    }
                                    this.b = i19 + 1;
                                }
                            } else {
                                if (c >= 'A' && c <= 'F') {
                                    cArr[i17] = (char) (c + ' ');
                                }
                                this.b = i18;
                            }
                        }
                        int i20 = this.d;
                        int i21 = this.c;
                        int i22 = i20 - i21;
                        if (i22 < 5 || (i22 & 1) == 0) {
                            in3.j("Unexpected end of DN: ".concat(str2));
                            return null;
                        }
                        int i23 = i22 >> 1;
                        int i24 = i21 + 1;
                        byte[] bArr = new byte[i23];
                        int i25 = 0;
                        while (i25 < i23) {
                            bArr[i25] = (byte) d(i24);
                            i25++;
                            i24 += 2;
                        }
                        str = new String((char[]) this.g, this.c, i22);
                    }
                    if ("cn".equalsIgnoreCase(strB)) {
                        return str;
                    }
                    int i26 = this.b;
                    if (i26 < i3) {
                        char c6 = ((char[]) this.g)[i26];
                        if (c6 != ',' && c6 != ';' && c6 != '+') {
                            in3.j("Malformed DN: ".concat(str2));
                            return null;
                        }
                        this.b = i26 + 1;
                        strB = b();
                    }
                }
            } while (strB != null);
            in3.j("Malformed DN: ".concat(str2));
            return null;
        }
        return null;
    }

    public String b() {
        int i;
        int i2;
        int i3;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        String str = (String) this.f;
        while (true) {
            i = this.b;
            i2 = this.a;
            if (i >= i2 || ((char[]) this.g)[i] != ' ') {
                break;
            }
            this.b = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.c = i;
        this.b = i + 1;
        while (true) {
            i3 = this.b;
            if (i3 >= i2 || (c5 = ((char[]) this.g)[i3]) == '=' || c5 == ' ') {
                break;
            }
            this.b = i3 + 1;
        }
        if (i3 >= i2) {
            in3.j("Unexpected end of DN: ".concat(String.valueOf(str)));
            return null;
        }
        this.d = i3;
        if (((char[]) this.g)[i3] == ' ') {
            while (true) {
                i3 = this.b;
                if (i3 >= i2 || (c4 = ((char[]) this.g)[i3]) == '=' || c4 != ' ') {
                    break;
                }
                this.b = i3 + 1;
            }
            if (((char[]) this.g)[i3] != '=' || i3 == i2) {
                in3.j("Unexpected end of DN: ".concat(String.valueOf(str)));
                return null;
            }
        }
        this.b = i3 + 1;
        while (true) {
            int i4 = this.b;
            if (i4 >= i2 || ((char[]) this.g)[i4] != ' ') {
                break;
            }
            this.b = i4 + 1;
        }
        int i5 = this.d;
        int i6 = this.c;
        if (i5 - i6 > 4) {
            char[] cArr = (char[]) this.g;
            if (cArr[i6 + 3] == '.' && (((c = cArr[i6]) == 'O' || c == 'o') && (((c2 = cArr[i6 + 1]) == 'I' || c2 == 'i') && ((c3 = cArr[i6 + 2]) == 'D' || c3 == 'd')))) {
                i6 += 4;
                this.c = i6;
            }
        }
        return new String((char[]) this.g, i6, i5 - i6);
    }

    public char c() {
        int i;
        int i2;
        int i3 = this.b + 1;
        this.b = i3;
        int i4 = 0;
        int i5 = this.a;
        if (i3 == i5) {
            in3.j("Unexpected end of DN: ".concat(String.valueOf((String) this.f)));
            return (char) 0;
        }
        char c = ((char[]) this.g)[i3];
        if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
            switch (c) {
                default:
                    switch (c) {
                        case ';':
                        case '<':
                        case '=':
                        case '>':
                            break;
                        default:
                            int iD = d(i3);
                            this.b++;
                            if (iD >= 128) {
                                if (iD < 192 || iD > 247) {
                                    iD = 63;
                                } else {
                                    if (iD <= 223) {
                                        i = iD & 31;
                                        i2 = 1;
                                    } else if (iD <= 239) {
                                        i = iD & 15;
                                        i2 = 2;
                                    } else {
                                        i = iD & 7;
                                        i2 = 3;
                                    }
                                    while (true) {
                                        if (i4 < i2) {
                                            int i6 = this.b;
                                            int i7 = i6 + 1;
                                            this.b = i7;
                                            if (i7 != i5 && ((char[]) this.g)[i7] == '\\') {
                                                int i8 = i6 + 2;
                                                this.b = i8;
                                                int iD2 = d(i8);
                                                this.b++;
                                                if ((iD2 & 192) == 128) {
                                                    i = (i << 6) + (iD2 & 63);
                                                    i4++;
                                                }
                                            }
                                            iD = 63;
                                        } else {
                                            iD = (char) i;
                                        }
                                    }
                                }
                            }
                            return (char) iD;
                    }
                case '*':
                case '+':
                case ',':
                    return c;
            }
        }
        return c;
    }

    public int d(int i) {
        int i2;
        int i3;
        String str = (String) this.f;
        int i4 = i + 1;
        if (i4 >= this.a) {
            in3.j("Malformed DN: ".concat(String.valueOf(str)));
            return 0;
        }
        char[] cArr = (char[]) this.g;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                in3.j("Malformed DN: ".concat(String.valueOf(str)));
                return 0;
            }
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                in3.j("Malformed DN: ".concat(String.valueOf(str)));
                return 0;
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }

    public y67(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.f = name;
        this.a = name.length();
    }
}
