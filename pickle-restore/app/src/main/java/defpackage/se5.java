package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class se5 {
    public final bs7 a = new bs7();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(mc3 mc3Var) {
        re5 re5Var;
        bs7 bs7Var;
        if (mc3Var instanceof re5) {
            re5Var = (re5) mc3Var;
            int i = re5Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                re5Var.d = i - Integer.MIN_VALUE;
            } else {
                re5Var = new re5(this, mc3Var);
            }
        } else {
            re5Var = new re5(this, mc3Var);
        }
        Object obj = re5Var.b;
        int i2 = re5Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            bs7Var = this.a;
            re5Var.a = bs7Var;
            re5Var.d = 1;
            Object objF = bs7Var.f(re5Var);
            af3 af3Var = af3.a;
            if (objF == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bs7Var = re5Var.a;
            ac5.d(obj);
        }
        return new cs7(bs7Var);
    }
}
