package defpackage;

import io.livekit.android.room.d;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class er extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public int b;
    public long c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er(long j, Object obj, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.c = j;
        this.d = obj;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new er((gr) obj2, this.c, lc3Var, 0);
            case 1:
                return new er(this.c, (tz0) obj2, lc3Var, 1);
            case 2:
                return new er(this.c, (x91) obj2, lc3Var, 2);
            case 3:
                return new er((oc0) obj2, this.c, lc3Var, 3);
            case 4:
                return new er(this.c, (iw3) obj2, lc3Var, 4);
            case 5:
                return new er(this.c, (nx3) obj2, lc3Var, 5);
            case 6:
                return new er((xy2) obj2, this.c, lc3Var, 6);
            case 7:
                return new er(this.c, (androidx.compose.runtime.MutableLongState) obj2, lc3Var, 7);
            case 8:
                return new er((zz6) obj2, lc3Var);
            case 9:
                return new er((u47) obj2, this.c, lc3Var, 9);
            case 10:
                return new er((ur) obj2, this.c, lc3Var, 10);
            case 11:
                return new er((d) obj2, this.c, lc3Var, 11);
            default:
                return new er(this.c, (m9b) obj2, lc3Var, 12);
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
        return ((er) create(ye3Var, lc3Var)).invokeSuspend(kxbVar);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x02ec -> B:65:0x02f0). Please report as a decompilation issue!!! */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er(zz6 zz6Var, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.a = 8;
        this.d = zz6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er(Object obj, long j, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.d = obj;
        this.c = j;
    }
}
