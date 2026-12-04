package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class xq3 {
    public int a;
    public boolean b;
    public int c;
    public float d;
    public Object e;

    public static int a(zk6 zk6Var, boolean z) {
        return z ? ((al6) zs2.Q(zk6Var.k)).a + 1 : ((al6) zs2.H(zk6Var.k)).a - 1;
    }

    public static int b(oi6 oi6Var, boolean z) {
        n78 n78Var = n78.a;
        if (z) {
            pi6 pi6Var = (pi6) zs2.Q(oi6Var.m);
            return (oi6Var.q == n78Var ? pi6Var.u : pi6Var.v) + 1;
        }
        pi6 pi6Var2 = (pi6) zs2.H(oi6Var.m);
        return (oi6Var.q == n78Var ? pi6Var2.u : pi6Var2.v) - 1;
    }
}
