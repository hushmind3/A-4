package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class x06 extends h9b implements Function3 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public /* synthetic */ Object f;
    public /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x06(ny2 ny2Var, LinkedHashMap linkedHashMap, Function3 function3, kotlin.coroutines.Continuation lc3Var) {
        super(3, lc3Var);
        this.a = 0;
        this.e = ny2Var;
        this.f = linkedHashMap;
        this.g = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        int i2 = 3;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        switch (i) {
            case 0:
                x06 x06Var = new x06((ny2) this.e, (LinkedHashMap) this.f, (Function3) this.g, (kotlin.coroutines.Continuation) obj3);
                x06Var.c = (b) obj;
                x06Var.d = (kotlin.jvm.functions.Function0<Object>) obj2;
                return x06Var.invokeSuspend(kxbVar);
            case 1:
                x06 x06Var2 = new x06(i2, (kotlin.coroutines.Continuation) obj3, 1);
                x06Var2.f = (aia) obj;
                x06Var2.g = (Map) obj2;
                return x06Var2.invokeSuspend(kxbVar);
            default:
                x06 x06Var3 = new x06(i2, (kotlin.coroutines.Continuation) obj3, 2);
                x06Var3.f = (aia) obj;
                x06Var3.g = (Map) obj2;
                return x06Var3.invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:110:0x0202  */
    /* JADX WARN: Code duplicated, block: B:113:0x020b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0215  */
    /* JADX WARN: Code duplicated, block: B:117:0x021a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0223  */
    /* JADX WARN: Code duplicated, block: B:127:0x024d  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d5  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v27 java.lang.Object, still in use, count: 2, list:
          (r4v27 java.lang.Object) from 0x00b6: PHI (r4 I:??) = (r4v24 java.lang.Object), (r4v27 java.lang.Object) binds: [B:40:0x00b5, B:143:0x00b6] A[DONT_GENERATE, DONT_INLINE]
          (r4v27 java.lang.Object) from 0x00aa: CHECK_CAST (esa) (r4v27 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.xo0
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x06.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x06(int i, kotlin.coroutines.Continuation lc3Var, int i2) {
        super(i, lc3Var);
        this.a = i2;
    }
}
