package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class b11 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ int c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b11(xu3 xu3Var, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = 9;
        this.d = xu3Var;
        this.c = i;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new b11((el6) obj2, this.c, lc3Var, 0);
            case 1:
                return new b11((a81) obj2, this.c, lc3Var, 1);
            case 2:
                b11 b11Var = new b11((wl1) obj2, lc3Var);
                b11Var.c = ((Number) obj).intValue();
                return b11Var;
            case 3:
                return new b11((hu1) obj2, this.c, lc3Var, 3);
            case 4:
                return new b11((a82) obj2, this.c, lc3Var, 4);
            case 5:
                return new b11((ur) obj2, this.c, lc3Var, 5);
            case 6:
                return new b11((sr3) obj2, this.c, lc3Var, 6);
            case 7:
                return new b11((fm2) obj2, this.c, lc3Var, 7);
            case 8:
                return new b11((kotlinx.coroutines.Deferred<Object>) obj2, this.c, lc3Var, 8);
            case 9:
                return new b11((xu3) obj2, lc3Var, this.c);
            case 10:
                return new b11((rk6) obj2, this.c, lc3Var, 10);
            case 11:
                return new b11((nb8) obj2, this.c, lc3Var, 11);
            case 12:
                return new b11((Function1) obj2, this.c, lc3Var, 12);
            case 13:
                return new b11((e0a) obj2, this.c, lc3Var, 13);
            case 14:
                return new b11((tea) obj2, this.c, lc3Var, 14);
            case 15:
                return new b11((mza) obj2, this.c, lc3Var, 15);
            default:
                return new b11((fz5) obj2, this.c, lc3Var, 16);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        switch (i) {
            case 0:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 1:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 2:
                return ((b11) create(Integer.valueOf(((Number) obj).intValue()), (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 3:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 4:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 5:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 6:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 7:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 8:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 9:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 10:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 11:
                return ((b11) create((k1a) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 12:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 13:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 14:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 15:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            default:
                return ((b11) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:195:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x02d7 -> B:209:0x02f8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:201:0x02e6 -> B:203:0x02ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.xo0
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b11.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b11(wl1 wl1Var, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 2;
        this.d = wl1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b11(Object obj, int i, kotlin.coroutines.Continuation lc3Var, int i2) {
        super(2, lc3Var);
        this.a = i2;
        this.d = obj;
        this.c = i;
    }
}
