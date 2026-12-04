package defpackage;

import com.kakao.sdk.auth.model.Prompt;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class z98 extends wf6 implements Function1 {
    public static final z98 A1;
    public static final z98 B1;
    public static final z98 C1;
    public static final z98 D1;
    public static final z98 E1;
    public static final z98 F1;
    public static final z98 X;
    public static final z98 Y;
    public static final z98 Z;
    public static final z98 b;
    public static final z98 c;
    public static final z98 d;
    public static final z98 e;
    public static final z98 f;
    public static final z98 g;
    public static final z98 y1;
    public static final z98 z1;
    public final /* synthetic */ int a;

    static {
        int i = 1;
        b = new z98(i, 0);
        c = new z98(i, 1);
        d = new z98(i, 2);
        e = new z98(i, 3);
        f = new z98(i, 4);
        g = new z98(i, 5);
        X = new z98(i, 6);
        Y = new z98(i, 7);
        Z = new z98(i, 8);
        y1 = new z98(i, 9);
        z1 = new z98(i, 10);
        A1 = new z98(i, 11);
        B1 = new z98(i, 12);
        C1 = new z98(i, 13);
        D1 = new z98(i, 14);
        E1 = new z98(i, 15);
        F1 = new z98(i, 16);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z98(z79 z79Var) {
        super(1);
        this.a = 21;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        switch (i) {
            case 0:
                yg6 yg6Var = (yg6) obj;
                if (yg6Var.I()) {
                    yg6Var.V(false);
                }
                return kxbVar;
            case 1:
                yg6 yg6Var2 = (yg6) obj;
                if (yg6Var2.I()) {
                    yg6Var2.T(false);
                }
                return kxbVar;
            case 2:
                yg6 yg6Var3 = (yg6) obj;
                if (yg6Var3.I()) {
                    yg6Var3.T(false);
                }
                return kxbVar;
            case 3:
                yg6 yg6Var4 = (yg6) obj;
                if (yg6Var4.I()) {
                    yg6.U(yg6Var4, false, 7);
                }
                return kxbVar;
            case 4:
                yg6 yg6Var5 = (yg6) obj;
                if (yg6Var5.I()) {
                    yg6.W(yg6Var5, false, 7);
                }
                return kxbVar;
            case 5:
                yg6 yg6Var6 = (yg6) obj;
                if (yg6Var6.I()) {
                    yg6Var6.G();
                }
                return kxbVar;
            case 6:
                return kxbVar;
            case 7:
                bq8 bq8Var = (bq8) obj;
                if (bq8Var.isAttachedToWindow()) {
                    bq8Var.r();
                }
                return kxbVar;
            case 8:
                return kxbVar;
            case 9:
                ((gd8) obj).a.getClass();
                return 0;
            case 10:
                return Integer.valueOf(((t0a) obj).b);
            case 11:
                return Integer.valueOf(((t0a) obj).c.b());
            case 12:
                return kxbVar;
            case 13:
                int i2 = ((cr5) obj).a;
                return kxbVar;
            case 14:
                return kxbVar;
            case 15:
                int i3 = ((cr5) obj).a;
                return kxbVar;
            case 16:
                Prompt prompt = (Prompt) obj;
                prompt.getClass();
                Annotation annotation = Prompt.class.getField(prompt.name()).getAnnotation(yca.class);
                annotation.getClass();
                return ((yca) annotation).value();
            case 17:
                return new qw5((((long) ((int) (((qw5) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
            case 18:
                return new qw5((((long) ((int) (((qw5) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
            case 19:
                return new qw5((((long) ((int) (((qw5) obj).a & 4294967295L))) & 4294967295L) | (((long) 0) << 32));
            case 20:
                return new qw5((((long) ((int) (((qw5) obj).a >> 32))) << 32) | (((long) 0) & 4294967295L));
            case 21:
                ((zl5) obj).getClass();
                return Boolean.TRUE;
            default:
                qu7 qu7Var = ((cu7) ((zs) obj).c()).b;
                qu7Var.getClass();
                int i4 = qu7.Y;
                for (qu7 qu7Var2 : oca.j(t13.K1, (m13) qu7Var)) {
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z98(int i, int i2) {
        super(i);
        this.a = i2;
    }
}
