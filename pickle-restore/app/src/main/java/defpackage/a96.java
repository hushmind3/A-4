package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class a96 {
    public final String[] a;
    public final h78 b;

    public a96(String[] strArr, h78 h78Var) {
        this.a = strArr;
        this.b = h78Var;
    }

    public static a96 a(String... strArr) {
        try {
            j41[] j41VarArr = new j41[strArr.length];
            f11 f11Var = new f11();
            for (int i = 0; i < strArr.length; i++) {
                m96.n0(f11Var, strArr[i]);
                f11Var.readByte();
                j41VarArr[i] = f11Var.j(f11Var.b);
            }
            return new a96((String[]) strArr.clone(), g1f.b(j41VarArr));
        } catch (IOException e) {
            in3.h(e);
            return null;
        }
    }
}
