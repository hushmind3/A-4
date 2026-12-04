package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tx3 {
    public final String a;
    public final ey3 b;
    public final String c;
    public final ArrayList d;
    public final byte[] e;

    public tx3(String str, ey3 ey3Var, String str2, ArrayList arrayList, byte[] bArr) {
        this.a = str;
        this.b = ey3Var;
        this.c = str2;
        this.d = arrayList;
        this.e = bArr;
    }

    public final sx3 a() {
        return new sx3(this.a, this.c);
    }
}
