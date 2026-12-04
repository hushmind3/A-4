package defpackage;

import androidx.concurrent.futures.b;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class kc1 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;
    public Object f;
    public /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(oa9 oa9Var, String str, int i, aa9 aa9Var, String str2, int i2, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 5;
        this.f = oa9Var;
        this.g = str;
        this.c = i;
        this.X = aa9Var;
        this.Y = str2;
        this.d = i2;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        Object obj2 = this.Y;
        switch (i) {
            case 0:
                return new kc1((b) this.f, lc3Var, (lzb) this.g, this.c, (mc1) obj2);
            case 1:
                return new kc1((androidx.activity.ComponentActivity) this.g, (List) this.X, (gi0) obj2, lc3Var, 1);
            case 2:
                kc1 kc1Var = new kc1((fm2) this.X, (bo2) obj2, this.d, lc3Var);
                kc1Var.g = obj;
                return kc1Var;
            case 3:
                return new kc1((wn2) this.g, (bo2) this.X, (z79) obj2, lc3Var, 3);
            case 4:
                kc1 kc1Var2 = new kc1((yh5) this.X, (ci5) obj2, lc3Var);
                kc1Var2.g = obj;
                return kc1Var2;
            default:
                return new kc1((oa9) this.f, (String) this.g, this.c, (aa9) this.X, (String) obj2, this.d, lc3Var);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) obj;
        kotlin.coroutines.Continuation lc3Var = (kotlin.coroutines.Continuation) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((kc1) create(ye3Var, lc3Var)).invokeSuspend(kxbVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:185|186|273|187|(1:189)(1:190)|196|299) */
    /* JADX WARN: Code duplicated, block: B:121:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:124:0x0202  */
    /* JADX WARN: Code duplicated, block: B:132:0x0219  */
    /* JADX WARN: Code duplicated, block: B:134:0x021d  */
    /* JADX WARN: Code duplicated, block: B:137:0x0223  */
    /* JADX WARN: Code duplicated, block: B:138:0x0227  */
    /* JADX WARN: Code duplicated, block: B:139:0x0229  */
    /* JADX WARN: Code duplicated, block: B:143:0x0231  */
    /* JADX WARN: Code duplicated, block: B:185:0x02d1 A[Catch: Exception -> 0x0287, CancellationException -> 0x0361, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0361, blocks: (B:179:0x02ae, B:182:0x02ca, B:185:0x02d1, B:187:0x02d6, B:190:0x02e9, B:163:0x0280, B:168:0x0292, B:171:0x029a), top: B:262:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e9 A[Catch: Exception -> 0x0289, CancellationException -> 0x0361, PHI: r4 r7 r11 r12 r14 r19
  0x02e9: PHI (r4v23 int) = (r4v25 int), (r4v30 int) binds: [B:188:0x02e6, B:169:0x0295] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r7v7 i72) = (r7v9 i72), (r7v17 i72) binds: [B:188:0x02e6, B:169:0x0295] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r11v7 ??) = (r11v18 ??), (r11v15 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) binds: [B:188:0x02e6, B:169:0x0295] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r12v5 java.lang.String) = (r12v6 java.lang.String), (r12v0 java.lang.String) binds: [B:188:0x02e6, B:169:0x0295] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r14v12 ye3) = (r14v13 ye3), (r14v1 ye3) binds: [B:188:0x02e6, B:169:0x0295] A[DONT_GENERATE, DONT_INLINE]
  0x02e9: PHI (r19v4 int) = (r19v5 int), (r19v7 int) binds: [B:188:0x02e6, B:169:0x0295] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0361, blocks: (B:179:0x02ae, B:182:0x02ca, B:185:0x02d1, B:187:0x02d6, B:190:0x02e9, B:163:0x0280, B:168:0x0292, B:171:0x029a), top: B:262:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x036a  */
    /* JADX WARN: Code duplicated, block: B:208:0x0370  */
    /* JADX WARN: Code duplicated, block: B:284:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff A[LOOP:0: B:42:0x00d4->B:53:0x00ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0198 A[Catch: all -> 0x0145, CancellationException -> 0x014d, Exception -> 0x01f3, TryCatch #5 {CancellationException -> 0x014d, blocks: (B:68:0x013b, B:107:0x01de, B:109:0x01e6, B:80:0x015e, B:104:0x01bf, B:83:0x016b, B:92:0x0194, B:94:0x0198, B:98:0x019f, B:100:0x01a3, B:88:0x017b), top: B:266:0x012b, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x019c  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01da, code lost:
    
        if (r0 == r8) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f5, code lost:
    
        if (r1.a(r12, r7, r23) == r8) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0350, code lost:
    
        if (r15.join(r23) == r8) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0492, code lost:
    
        if (r0 == r8) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0119, code lost:
    
        if (defpackage.k1f.c(r14, r23) == r8) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v10, types: [cf3, java.lang.Object, ne3] */
    /* JADX WARN: Type inference failed for: r14v15, types: [wza] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v3, types: [wza] */
    /* JADX WARN: Type inference failed for: r16v4, types: [lc3] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x0350 -> B:197:0x0354). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0119 -> B:39:0x00c5). Please report as a decompilation issue!!! */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1192
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(yh5 yh5Var, ci5 ci5Var, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 4;
        this.X = yh5Var;
        this.Y = ci5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(fm2 fm2Var, bo2 bo2Var, int i, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 2;
        this.X = fm2Var;
        this.Y = bo2Var;
        this.d = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(b bVar, kotlin.coroutines.Continuation lc3Var, lzb lzbVar, int i, mc1 mc1Var) {
        super(2, lc3Var);
        this.a = 0;
        this.f = bVar;
        this.g = lzbVar;
        this.c = i;
        this.Y = mc1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kc1(Object obj, Object obj2, Object obj3, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.g = obj;
        this.X = obj2;
        this.Y = obj3;
    }
}
