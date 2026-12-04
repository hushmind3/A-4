package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tr0 {
    public int a;
    public int b;
    public String c;

    public static z0 a() {
        z0 z0Var = new z0();
        z0Var.b = 0;
        z0Var.c = "";
        return z0Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = pid.a;
        hwc hwcVar = k1d.c;
        Integer numValueOf = Integer.valueOf(i);
        return ig0.j("Response Code: ", (!hwcVar.containsKey(numValueOf) ? k1d.RESPONSE_CODE_UNSPECIFIED : (k1d) hwcVar.get(numValueOf)).toString(), ", Debug Message: ", this.c);
    }
}
