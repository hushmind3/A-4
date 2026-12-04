package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface vb1 {
    default void c(hp4 hp4Var) {
        int i;
        String str;
        ArrayList arrayList = hp4Var.a;
        int iF = f();
        if (iF == 1) {
            return;
        }
        int iB = je3.B(iF);
        if (iB == 1) {
            i = 32;
        } else if (iB == 2) {
            i = 0;
        } else {
            if (iB != 3) {
                if (iF == 1) {
                    str = "UNKNOWN";
                } else if (iF == 2) {
                    str = "NONE";
                } else if (iF != 3) {
                    str = iF != 4 ? "null" : "FIRED";
                } else {
                    str = "READY";
                }
                sme.o("ExifData", "Unknown flash state: ".concat(str));
                return;
            }
            i = 1;
        }
        if ((i & 1) == 1) {
            hp4Var.c("LightSource", String.valueOf(4), arrayList);
        }
        hp4Var.c("Flash", String.valueOf(i), arrayList);
    }

    tdb d();

    int f();

    long g();

    tb1 k();

    rb1 o();

    sb1 q();
}
