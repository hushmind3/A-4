package defpackage;

import android.app.Application;
import java.util.List;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class lz6 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 1;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz6(n03 n03Var, v36 v36Var, float f, kp1 kp1Var, String str, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.e = n03Var;
        this.f = v36Var;
        this.d = f;
        this.g = kp1Var;
        this.X = str;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        int i = this.a;
        Object obj2 = this.X;
        Object obj3 = this.g;
        switch (i) {
            case 0:
                lz6 lz6Var = new lz6((n03) this.e, (v36) this.f, this.d, (kp1) obj3, (String) obj2, lc3Var);
                lz6Var.c = obj;
                return lz6Var;
            default:
                float f = this.d;
                lz6 lz6Var2 = new lz6(this.e, this.f, (o8a) obj3, (isb) obj2, f, lc3Var);
                lz6Var2.c = obj;
                return lz6Var2;
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) obj;
        kotlin.coroutines.Continuation<?> lc3Var = (kotlin.coroutines.Continuation<?>) obj2;
        switch (i) {
        }
        return ((lz6) create(ye3Var, lc3Var)).invokeSuspend(kxbVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (defpackage.x16.d(((defpackage.jra) r5.c).getValue(), r6) != false) goto L14;
     */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object g;
        int i = this.a;
        af3 af3Var = af3.a;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.X;
        Object obj5 = this.f;
        kxb kxbVar = kxb.a;
        float f = this.d;
        kotlin.coroutines.Continuation<?> lc3Var = null;
        switch (i) {
            case 0:
                v36 v36Var = (v36) obj5;
                n03 n03Var = (n03) obj3;
                kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
                int i2 = this.b;
                if (i2 == 0) {
                    ac5.d(obj);
                    v56 o = v56.B.o((Application) n03Var.a);
                    this.c = ye3Var;
                    this.b = 1;
                    g = qce.g(j54.a, new ez6(f, v36Var, o, null), this);
                    if (g == af3Var) {
                    }
                } else if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ac5.d(obj);
                    g = obj;
                }
                dz6 dz6Var = (dz6) g;
                zye.f(ye3Var);
                n03Var.f = null;
                if (dz6Var == null) {
                    n03Var.e = null;
                } else {
                    String str = ((kp1) obj2).a;
                    String str2 = (String) obj4;
                    Integer num = new Integer(5);
                    List list = dz6Var.c;
                    Integer num2 = new Integer(22);
                    a56 a56Var = v36Var.a;
                    String str3 = a56Var.a;
                    String str4 = v36Var.b.a;
                    q46 q46Var = v36Var.c;
                    if (q46Var != null) {
                        a56Var = q46Var.a();
                    }
                    qce.f((kotlinx.coroutines.CoroutineScope) n03Var.g, null, null, new i90(n03Var, new kz6(str, str2, num, list, num2, str3, str4, a56Var.a), dz6Var.a, dz6Var.b, null, 11, false), 3);
                }
                break;
            default:
                isb isbVar = (isb) obj4;
                o8a o8aVar = (o8a) obj2;
                int i3 = this.b;
                if (i3 == 0) {
                    ac5.d(obj);
                    kotlinx.coroutines.CoroutineScope ye3Var2 = (kotlinx.coroutines.CoroutineScope) this.c;
                    if (x16.d(obj3, obj5)) {
                        o8aVar.C1 = null;
                        break;
                    } else {
                        o8aVar.C0();
                    }
                    if (!x16.d(obj3, obj5)) {
                        isbVar.p(obj3);
                        isbVar.n(0L);
                        ((jra) o8aVar.b).setValue(obj3);
                        isbVar.j(f);
                    }
                    o8aVar.H0(f);
                    if (o8aVar.B1.i()) {
                        qce.f(ye3Var2, null, null, new q25(o8aVar, lc3Var, 23), 3);
                    } else {
                        o8aVar.A1 = Long.MIN_VALUE;
                    }
                    this.b = 1;
                    if (o8aVar.K0(this) == af3Var) {
                    }
                } else if (i3 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    ac5.d(obj);
                }
                o8aVar.G0();
                break;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz6(Object obj, Object obj2, o8a o8aVar, isb isbVar, float f, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.e = obj;
        this.f = obj2;
        this.g = o8aVar;
        this.X = isbVar;
        this.d = f;
    }
}
