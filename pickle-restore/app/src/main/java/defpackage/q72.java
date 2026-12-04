package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q72 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a82 b;
    public final /* synthetic */ String c;

    public /* synthetic */ q72(a82 a82Var, String str, int i) {
        this.a = i;
        this.b = a82Var;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        String str = this.c;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        a82 a82Var = this.b;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                bz bzVar = a82Var.m;
                if (bzVar != null) {
                    bzVar.invoke(str, bool);
                }
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                za0 za0Var = a82Var.p;
                if (za0Var != null) {
                    String str3 = this.c;
                    str3.getClass();
                    q92 q92Var = za0Var.k;
                    if (q92Var != null) {
                        kotlinx.coroutines.CoroutineScope ye3Var = za0Var.a;
                        as3 as3Var = j54.a;
                        qce.f(ye3Var, z77.a, null, new ln(str3, str2, za0Var, q92Var, null, 4), 2);
                    }
                }
                break;
            default:
                String str4 = (String) obj;
                str4.getClass();
                za0 za0Var2 = a82Var.p;
                if (za0Var2 != null) {
                    str.getClass();
                    la0 la0Var = new la0(str, str4);
                    for (vb8 vb8Var : bb7.q(za0Var2.B)) {
                        String str5 = (String) vb8Var.a;
                        if (x16.d((la0) vb8Var.b, la0Var)) {
                            za0Var2.c(str5);
                        }
                    }
                }
                break;
        }
        return kxbVar;
    }
}
