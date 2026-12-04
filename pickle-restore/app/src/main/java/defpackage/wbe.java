package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wbe {
    public static final e25 a = new e25(19);

    public static final void a(Modifier modifier, zh zhVar, androidx.compose.runtime.internal.ComposableLambda p03Var, Composer composer, int i, int i2) {
        int i3;
        f95 f95Var = (f95) composer;
        f95Var.g0(380139498);
        if ((i & 6) == 0) {
            i3 = (f95Var.g(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= f95Var.g(zhVar) ? 32 : 16;
        }
        int i5 = i3 | 384;
        if ((i & 3072) == 0) {
            i5 |= f95Var.i(p03Var) ? 2048 : 1024;
        }
        if (f95Var.V(i5 & 1, (i5 & 1171) != 1170)) {
            if (i4 != 0) {
                zhVar = aj5.b;
            }
            bd7 bd7VarC = sx0.c(zhVar, false);
            boolean zG = f95Var.g(bd7VarC) | ((i5 & 7168) == 2048);
            Object objS = f95Var.S();
            if (zG || objS == h23.a) {
                objS = new el1(6, bd7VarC, p03Var);
                f95Var.o0(objS);
            }
            p1f.d(modifier, (kotlin.jvm.functions.Function2<Object, Object, Object>) objS, f95Var, i5 & 14);
        } else {
            f95Var.Y();
        }
        zh zhVar2 = zhVar;
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ey0(modifier, zhVar2, p03Var, i, i2);
        }
    }

    public static final void b(final i80 i80Var, final hpa hpaVar, Modifier modifier, Composer composer, int i) {
        int i2;
        double dDoubleValue;
        float fDoubleValue;
        final wb5 wb5VarB;
        final hz5 hz5Var = i80Var.d;
        f95 f95Var = (f95) composer;
        f95Var.g0(572328171);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? f95Var.g(i80Var) : f95Var.i(i80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= f95Var.i(hpaVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= f95Var.g(modifier) ? 256 : 128;
        }
        if (f95Var.V(i2 & 1, (i2 & 147) != 146)) {
            final yw2 yw2Var = i80Var.a;
            final eo4 eo4Var = i80Var.c;
            final long j = ((gt2) f95Var.k(zb5.a)).a;
            Double d = hpaVar.n;
            double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
            Double d2 = hpaVar.m;
            double dDoubleValue3 = d2 != null ? d2.doubleValue() : 100.0d;
            final qe6 qe6VarJ = j(hpaVar);
            Object objS = f95Var.S();
            aj5 aj5Var = h23.a;
            if (objS == aj5Var) {
                objS = j.f(null);
                f95Var.o0(objS);
            }
            final androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) objS;
            Double d3 = (Double) lr7Var.getValue();
            if (d3 != null) {
                dDoubleValue = d3.doubleValue();
            } else {
                Double dC = hpaVar.x.c(eo4Var);
                dDoubleValue = dC != null ? dC.doubleValue() : dDoubleValue2;
            }
            double dA = dDoubleValue3 > dDoubleValue2 ? h6f.a((dDoubleValue - dDoubleValue2) / (dDoubleValue3 - dDoubleValue2), 0.0d, 1.0d) : 0.0d;
            qv2 qv2Var = hpaVar.b;
            if ((qv2Var != null ? qv2Var.a(eo4Var) : false) && ((Double) lr7Var.getValue()) == null) {
                Double d4 = hpaVar.a;
                fDoubleValue = (float) (d4 != null ? d4.doubleValue() : 1.0d);
            } else {
                fDoubleValue = 1.0f;
            }
            boolean zI = f95Var.i(hz5Var) | f95Var.i(hpaVar);
            Object objS2 = f95Var.S();
            if (zI || objS2 == aj5Var) {
                objS2 = new q19(21, hz5Var, hpaVar);
                f95Var.o0(objS2);
            }
            final Function1 function1 = (Function1) objS2;
            if (x16.d(hpaVar.i, Boolean.TRUE)) {
                f95Var.e0(251587757);
                wb5VarB = fkc.b((en7) hz5Var.d.a.get("glass-interactive"), f95Var);
                f95Var.q(false);
            } else {
                f95Var.e0(-790644622);
                f95Var.q(false);
                wb5VarB = null;
            }
            Modifier modifierF = doa.f(modifier, (float) qe6VarJ.b);
            boolean zD = f95Var.d(fDoubleValue);
            Object objS3 = f95Var.S();
            if (zD || objS3 == aj5Var) {
                objS3 = new ha4(2, fDoubleValue);
                f95Var.o0(objS3);
            }
            Modifier modifierD = khe.d(modifierF, (Function1) objS3);
            lr0 lr0Var = aj5.e;
            final double d5 = dA;
            final double d6 = dDoubleValue3;
            final double d7 = dDoubleValue2;
            Function3 function3 = new Function3() { // from class: bpa
                /* JADX WARN: Failed to calculate best type for var: r13v1 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 6 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r13v1 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 7 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r13v2 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 6 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r13v2 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 7 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r13v3 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 6 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r13v3 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 7 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r13v5 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: jz3
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 7 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r3v8 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: float
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 6 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r3v8 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: float
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 7 more
                 */
                /* JADX WARN: Failed to calculate best type for var: r3v9 ??
                jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v9 ??, new type: float
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                	... 7 more
                 */
                /*  JADX ERROR: Types fix failed
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: float
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 5 more
                    */
                @Override // kotlin.jvm.functions.Function3
                public final java.lang.Object invoke(java.lang.Object r37, java.lang.Object r38, java.lang.Object r39) {
                    /*
                        Method dump skipped, instruction units count: 588
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.bpa.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            };
            f95Var = f95Var;
            a(modifierD, lr0Var, i5e.g(-353659967, function3, f95Var), f95Var, 3120, 4);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new xg(i80Var, hpaVar, modifier, i, 27);
        }
    }

    public static final void c(i80 i80Var, Composer composer, int i) {
        int i2;
        f95 f95Var = (f95) composer;
        f95Var.g0(721205995);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? f95Var.g(i80Var) : f95Var.i(i80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (f95Var.V(i2 & 1, (i2 & 3) != 2)) {
            int i3 = i2;
            hpa hpaVar = new hpa(i80Var.a);
            Modifier modifier = i80Var.f;
            en7 en7Var = t4b.a;
            Modifier modifierE = modifier.e(t4b.d(i80Var.b, i80Var.c, i80Var.d.c, null, null, null, null, null, f95Var, 805306368, 504));
            double[] dArr = hpaVar.o;
            if (dArr != null) {
                f95Var.e0(2021610615);
                e(i80Var, hpaVar, kotlin.collections.ArraysKt.toList(dArr), modifierE, f95Var, 8 | (i3 & 14));
                f95Var.q(false);
            } else {
                f95Var.e0(2021679745);
                b(i80Var, hpaVar, modifierE, f95Var, (i3 & 14) | 8);
                f95Var.q(false);
            }
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new bd5(i80Var, i, 27);
        }
    }

    public static final void d(final hpa hpaVar, final qe6 qe6Var, final gi0 gi0Var, long j, final wb5 wb5Var, final Modifier modifier, Composer composer, final int i) {
        Modifier modifierD;
        List list;
        long j2 = j;
        f95 f95Var = (f95) composer;
        f95Var.g0(-1276693508);
        int i2 = i | (f95Var.i(hpaVar) ? 4 : 2) | (f95Var.g(qe6Var) ? 32 : 16) | (f95Var.i(gi0Var) ? 256 : 128) | (f95Var.f(j2) ? 2048 : 1024) | (f95Var.i(wb5Var) ? 16384 : 8192) | (f95Var.g(modifier) ? 131072 : 65536);
        if (f95Var.V(i2 & 1, (74899 & i2) != 74898)) {
            fk5 fk5Var = qe6Var.c ? wj5.b : xj5.b;
            Modifier modifierM = doa.m(modifier, (float) qe6Var.a, (float) qe6Var.b);
            String str = hpaVar.k;
            if (str != null && (list = (List) ((LinkedHashMap) gi0Var.g).get(str)) != null) {
                modifierM.getClass();
                if (!list.isEmpty()) {
                    modifierM = kde.d(modifierM, new uia(false, zs2.g0(list, 4), fk5Var, j2, 1.0f));
                }
            }
            iob iobVar = x16.d(hpaVar.i, Boolean.TRUE) ? (iob) ((LinkedHashMap) gi0Var.h).get("buttonCircleSystem") : null;
            hob hobVar = hpaVar.g.a;
            if (iobVar != null) {
                j2 = j;
                modifierD = aj5.n(modifierM, iobVar, gi0Var, fk5Var, hobVar, j2, (96 & 32) != 0 ? null : wb5Var, true);
                fk5Var = fk5Var;
            } else {
                j2 = j;
                modifierD = fzc.d(modifierM, zb5.a(hobVar, j2), fk5Var.a());
            }
            tv2 tv2Var = hpaVar.e;
            hob hobVar2 = tv2Var != null ? tv2Var.a : null;
            Double d = hpaVar.f;
            if (hobVar2 != null && d != null) {
                modifierD = mbe.b(modifierD, (float) d.doubleValue(), zb5.a(hobVar2, j2), fk5Var.a());
            }
            sx0.a(modifierD, f95Var, 0);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            final long j3 = j2;
            c69VarU.d = new kotlin.jvm.functions.Function2<Object, Object, Object>(qe6Var, gi0Var, j3, wb5Var, modifier, i) { // from class: apa
                public final /* synthetic */ qe6 b;
                public final /* synthetic */ gi0 c;
                public final /* synthetic */ long d;
                public final /* synthetic */ wb5 e;
                public final /* synthetic */ Modifier f;

                @Override // defpackage.q75
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC = j6f.c(32769);
                    wbe.d(this.a, this.b, this.c, this.d, this.e, this.f, (Composer) obj, iC);
                    return kotlin.Unit.INSTANCE;
                }
            };
        }
    }

    public static final void e(final i80 i80Var, final hpa hpaVar, final List list, Modifier modifier, Composer composer, int i) {
        int i2;
        f95 f95Var;
        Double d;
        androidx.compose.animation.core.FiniteAnimationSpec uw4VarF;
        final wb5 wb5VarB;
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(-2118198744);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? f95Var2.g(i80Var) : f95Var2.i(i80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= f95Var2.i(hpaVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? f95Var2.g(list) : f95Var2.i(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= f95Var2.g(modifier) ? 2048 : 1024;
        }
        int i3 = i2;
        int i4 = 0;
        if (f95Var2.V(i3 & 1, (i3 & 1171) != 1170)) {
            final yw2 yw2Var = i80Var.a;
            final hz5 hz5Var = i80Var.d;
            k21 k21Var = hz5Var.d;
            final eo4 eo4Var = i80Var.c;
            final ci5 ci5VarD = nxc.d(f95Var2);
            final long j = ((gt2) f95Var2.k(zb5.a)).a;
            final qe6 qe6VarJ = j(hpaVar);
            Double dC = hpaVar.x.c(eo4Var);
            if (!list.isEmpty()) {
                double dDoubleValue = dC != null ? dC.doubleValue() : ((Number) list.get(0)).doubleValue();
                Iterator it = list.iterator();
                int i5 = 0;
                while (it.hasNext()) {
                    int i6 = i5 + 1;
                    if (Math.abs(((Number) it.next()).doubleValue() - dDoubleValue) < Math.abs(((Number) list.get(i4)).doubleValue() - dDoubleValue)) {
                        i4 = i5;
                    }
                    i5 = i6;
                }
            }
            final androidx.compose.runtime.MutableState<Object> lr7VarG = j.g(Integer.valueOf(i4), f95Var2);
            en7 en7Var = (en7) k21Var.a.get("popover-in");
            jn7 jn7Var = en7Var != null ? (jn7) en7Var.b.get("main") : null;
            if (jn7Var != null) {
                androidx.compose.animation.core.CubicBezierEasing mh3Var = fm7.a;
                d = null;
                uw4VarF = fm7.b(jn7Var, null, 3);
            } else {
                d = null;
                androidx.compose.animation.core.CubicBezierEasing mh3Var2 = fm7.a;
                uw4VarF = apc.f();
            }
            final androidx.compose.animation.core.FiniteAnimationSpec uw4VarB = jn7Var != null ? fm7.b(jn7Var, d, 3) : apc.f();
            final r0b r0bVarB = wr.b(i4, uw4VarF, "slider_snap", f95Var2, 3072, 20);
            Double d2 = i80Var.b.O;
            double d3 = -(d2 != null ? d2.doubleValue() : 0.0d);
            double d4 = d3 >= 0.0d ? d3 : 0.0d;
            if (x16.d(hpaVar.i, Boolean.TRUE)) {
                f95Var2.e0(225535530);
                wb5VarB = fkc.b((en7) k21Var.a.get("glass-interactive"), f95Var2);
                f95Var2.q(false);
            } else {
                f95Var2.e0(-1598263659);
                f95Var2.q(false);
                wb5VarB = null;
            }
            final int i7 = i4;
            final double d5 = d4;
            f95Var = f95Var2;
            a(modifier, aj5.e, i5e.g(1177066642, new Function3() { // from class: cpa
                /* JADX WARN: Code duplicated, block: B:90:0x0304  */
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    aj5 aj5Var;
                    hz5 hz5Var2;
                    yw2 yw2Var2;
                    eo4 eo4Var2;
                    boolean zI;
                    Object objS;
                    qe6 qe6Var = qe6VarJ;
                    double d6 = qe6Var.b;
                    fy0 fy0Var = (fy0) obj;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    fy0Var.getClass();
                    long j2 = fy0Var.b;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((f95) composer2).g(fy0Var) ? 4 : 2;
                    }
                    f95 f95Var3 = (f95) composer2;
                    if (f95Var3.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                        jz3 jz3Var = (jz3) f95Var3.k(w33.h);
                        float fH = fa3.d(j2) ? fa3.h(j2) : 0.0f;
                        float fS = fa3.c(j2) ? jz3Var.S(fa3.g(j2)) : (float) d6;
                        final hpa hpaVar2 = hpaVar;
                        Double d7 = hpaVar2.w;
                        Double d8 = hpaVar2.t;
                        float fK0 = fH - jz3Var.k0((float) (d7 != null ? d7.doubleValue() : 0.0d));
                        final List list2 = list;
                        final float fMax = fK0 / Math.max(list2.size() - 1, 1);
                        final float fK1 = jz3Var.k0((float) qe6Var.a);
                        float f = (float) hpaVar2.v;
                        dl7 dl7Var = dl7.b;
                        Modifier modifierF = doa.f(doa.d(dl7Var, 1.0f), f);
                        hob hobVar = hpaVar2.u.a;
                        float f2 = fH;
                        long j3 = j;
                        long jA = zb5.a(hobVar, j3);
                        wj5 wj5Var = wj5.b;
                        sx0.a(fzc.d(modifierF, jA, wj5Var.a()), f95Var3, 0);
                        tv2 tv2Var = hpaVar2.c;
                        final r0b r0bVar = r0bVarB;
                        aj5 aj5Var2 = h23.a;
                        if (tv2Var == null) {
                            f95Var3.e0(1880144594);
                            f95Var3.q(false);
                        } else {
                            f95Var3.e0(1880144595);
                            Modifier modifierF2 = doa.f(dl7Var, f);
                            boolean zG = f95Var3.g(r0bVar) | f95Var3.d(fMax);
                            Object objS2 = f95Var3.S();
                            if (zG || objS2 == aj5Var2) {
                                objS2 = new Function3() { // from class: woa
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                                        dd7 dd7Var = (dd7) obj4;
                                        xc7 xc7Var = (xc7) obj5;
                                        fa3 fa3Var = (fa3) obj6;
                                        dd7Var.getClass();
                                        xc7Var.getClass();
                                        float fFloatValue = ((Number) r0bVar.getValue()).floatValue() * fMax;
                                        if (fFloatValue < 0.0f) {
                                            fFloatValue = 0.0f;
                                        }
                                        int i8 = ic7.i(fFloatValue);
                                        zk8 zk8VarX = xc7Var.x(fa3.a(fa3Var.a, i8, i8, 0, 0, 12));
                                        return dd7Var.w(zk8VarX.a, zk8VarX.b, wj4.a, new e2(zk8VarX, 28));
                                    }
                                };
                                f95Var3.o0(objS2);
                            }
                            sx0.a(fzc.d(zle.c(modifierF2, (Function3) objS2), zb5.a(tv2Var.a, j3), wj5Var.a()), f95Var3, 0);
                            f95Var3.q(false);
                        }
                        final float fK2 = jz3Var.k0((float) (d8 != null ? d8.doubleValue() : 0.0d));
                        tv2 tv2Var2 = hpaVar2.p;
                        long jA2 = tv2Var2 != null ? zb5.a(tv2Var2.a, j3) : gt2.i;
                        tv2 tv2Var3 = hpaVar2.q;
                        long jA3 = tv2Var3 != null ? zb5.a(tv2Var3.a, j3) : jA2;
                        f95Var3.e0(1584697446);
                        double[] dArr = hpaVar2.s;
                        Iterator it2 = (dArr != null ? kotlin.collections.ArraysKt.toList(dArr) : vj4.a).iterator();
                        while (it2.hasNext()) {
                            double dDoubleValue2 = ((Number) it2.next()).doubleValue();
                            jz3Var = jz3Var;
                            f95Var3.e0(1881034388);
                            final int iIndexOf = list2.indexOf(Double.valueOf(dDoubleValue2));
                            if (iIndexOf < 0) {
                                f95Var3.q(false);
                            } else {
                                long j4 = j3;
                                r0b r0bVarA = hna.a(iIndexOf <= i7 ? jA3 : jA2, uw4VarB, "slider_tick", f95Var3, 384, 8);
                                boolean zE = f95Var3.e(iIndexOf) | f95Var3.d(fMax) | f95Var3.d(fK2);
                                Object objS3 = f95Var3.S();
                                if (zE || objS3 == aj5Var2) {
                                    objS3 = new Function1() { // from class: xoa
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj4) {
                                            ((jz3) obj4).getClass();
                                            return new iw5(((long) ic7.i((iIndexOf * fMax) - (fK2 / 2.0f))) << 32);
                                        }
                                    };
                                    f95Var3.o0(objS3);
                                }
                                Modifier modifierG = xoe.g(dl7Var, (Function1) objS3);
                                float fDoubleValue = (float) (d8 != null ? d8.doubleValue() : 0.0d);
                                Double d9 = hpaVar2.r;
                                sx0.a(fzc.d(doa.m(modifierG, fDoubleValue, (float) (d9 != null ? d9.doubleValue() : 0.0d)), ((gt2) r0bVarA.getValue()).a, hxe.a), f95Var3, 0);
                                f95Var3.q(false);
                                aj5Var2 = aj5Var2;
                                j3 = j4;
                            }
                        }
                        jz3 jz3Var2 = jz3Var;
                        long j5 = j3;
                        aj5 aj5Var3 = aj5Var2;
                        f95Var3.q(false);
                        i80 i80Var2 = i80Var;
                        gi0 gi0Var = i80Var2.d.c;
                        boolean zG2 = f95Var3.g(r0bVar) | f95Var3.d(fMax) | f95Var3.d(fK1);
                        Object objS4 = f95Var3.S();
                        if (zG2 || objS4 == aj5Var3) {
                            objS4 = new Function1() { // from class: yoa
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    ((jz3) obj4).getClass();
                                    return new iw5(((long) ic7.i((((Number) r0bVar.getValue()).floatValue() * fMax) - (fK1 / 2.0f))) << 32);
                                }
                            };
                            f95Var3.o0(objS4);
                        }
                        Modifier modifierG2 = xoe.g(dl7Var, (Function1) objS4);
                        wb5 wb5Var = wb5VarB;
                        wbe.d(hpaVar2, qe6Var, gi0Var, j5, wb5Var, modifierG2, f95Var3, 32768);
                        float f3 = (float) d5;
                        final float fK3 = jz3Var2.k0(f3);
                        float f4 = f3 * 2.0f;
                        Modifier modifierI = doa.i(dl7Var, jz3Var2.V(f2) + f4, fS + f4);
                        boolean zI2 = wbe.i(i80Var2, f95Var3);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fK1 / 2.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(jz3Var2.k0((float) d6) / 2.0f)));
                        boolean zD = f95Var3.d(fK3) | f95Var3.d(fMax) | f95Var3.i(list2);
                        final androidx.compose.runtime.MutableState<Object> lr7Var = lr7VarG;
                        boolean zG3 = zD | f95Var3.g(lr7Var);
                        final hz5 hz5Var3 = hz5Var;
                        boolean zI3 = zG3 | f95Var3.i(hz5Var3) | f95Var3.i(hpaVar2);
                        final ci5 ci5Var = ci5VarD;
                        boolean zI4 = zI3 | f95Var3.i(ci5Var);
                        final yw2 yw2Var3 = yw2Var;
                        boolean zI5 = zI4 | f95Var3.i(yw2Var3);
                        final eo4 eo4Var3 = eo4Var;
                        boolean zI6 = zI5 | f95Var3.i(eo4Var3);
                        Object objS5 = f95Var3.S();
                        if (zI6) {
                            aj5Var = aj5Var3;
                        } else {
                            aj5Var = aj5Var3;
                            if (objS5 != aj5Var) {
                                eo4Var2 = eo4Var3;
                                hz5Var2 = hz5Var3;
                                yw2Var2 = yw2Var3;
                            }
                            Function1 function1 = (Function1) objS5;
                            zI = f95Var3.i(hz5Var2) | f95Var3.i(yw2Var2) | f95Var3.i(eo4Var2);
                            objS = f95Var3.S();
                            if (zI || objS == aj5Var) {
                                objS = new wk5(hz5Var2, yw2Var2, eo4Var2, 1);
                                f95Var3.o0(objS);
                            }
                            sx0.a(wbe.k(modifierI, zI2, wb5Var, jFloatToRawIntBits, function1, (Function1) objS, f95Var3), f95Var3, 0);
                        }
                        objS5 = new Function1() { // from class: zoa
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i8 = ic7.i((((Float) obj4).floatValue() - fK3) / fMax);
                                List list3 = list2;
                                int iC = h6f.c(i8, 0, list3.size() - 1);
                                if (iC != ((Number) lr7Var.getValue()).intValue()) {
                                    hz5 hz5Var4 = hz5Var3;
                                    js0 js0Var = hz5Var4.a;
                                    hpa hpaVar3 = hpaVar2;
                                    js0Var.h(hpaVar3.y, f86.b((Number) list3.get(iC)), null);
                                    gpa gpaVar = hpaVar3.d;
                                    if (gpaVar != null) {
                                        ci5Var.b(gpaVar.a);
                                    }
                                    ma maVar = hz5Var4.b;
                                    List list4 = (List) yw2Var3.i.get("change");
                                    if (list4 == null) {
                                        list4 = vj4.a;
                                    }
                                    maVar.i(list4, eo4Var3);
                                }
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        hz5Var2 = hz5Var3;
                        yw2Var2 = yw2Var3;
                        eo4Var2 = eo4Var3;
                        f95Var3.o0(objS5);
                        Function1 function2 = (Function1) objS5;
                        zI = f95Var3.i(hz5Var2) | f95Var3.i(yw2Var2) | f95Var3.i(eo4Var2);
                        objS = f95Var3.S();
                        if (zI) {
                            objS = new wk5(hz5Var2, yw2Var2, eo4Var2, 1);
                            f95Var3.o0(objS);
                        } else {
                            objS = new wk5(hz5Var2, yw2Var2, eo4Var2, 1);
                            f95Var3.o0(objS);
                        }
                        sx0.a(wbe.k(modifierI, zI2, wb5Var, jFloatToRawIntBits, function2, (Function1) objS, f95Var3), f95Var3, 0);
                    } else {
                        f95Var3.Y();
                    }
                    return kotlin.Unit.INSTANCE;
                }
            }, f95Var), f95Var, ((i3 >> 9) & 14) | 3120, 4);
        } else {
            f95Var = f95Var2;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new lq0(i80Var, hpaVar, list, modifier, i, 12);
        }
    }

    public static s46 f(b56 b56Var) {
        float[] fArr;
        int i;
        b56Var.getClass();
        xy4 xy4VarB = b56Var.b();
        float f = xy4VarB.d;
        float[] fArr2 = new float[16384];
        float[] fArr3 = new float[16384];
        for (int i2 = 0; i2 < 128; i2++) {
            for (int i3 = 0; i3 < 128; i3++) {
                fArr2[(i2 * 128) + i3] = b56Var.a(new uy4(((i3 + 0.5f) * f) + xy4VarB.a, xy4VarB.b - ((i2 + 0.5f) * f)));
            }
        }
        float f2 = f * f;
        for (int i4 = 0; i4 < 320; i4++) {
            int i5 = 0;
            while (true) {
                int i6 = 2;
                if (i5 < 2) {
                    int i7 = 1;
                    while (true) {
                        if (i7 < 127) {
                            int i8 = i7 + 1;
                            int i9 = (i8 & 1) == i5 ? 1 : i6;
                            for (int i10 = 127; i9 < i10; i10 = 127) {
                                int i11 = (i7 * 128) + i9;
                                float f3 = fArr2[i11];
                                if (f3 >= 0.0f) {
                                    fArr3[i11] = 0.0f;
                                } else {
                                    int i12 = i11 + 1;
                                    float f4 = fArr2[i12];
                                    int i13 = i11 - 1;
                                    float f5 = fArr2[i13];
                                    int i14 = i11 + 128;
                                    float f6 = fArr2[i14];
                                    int i15 = i11 - 128;
                                    float f7 = fArr2[i15];
                                    float fL = l(f3, f4);
                                    float fL2 = l(f3, f5);
                                    float fL3 = l(f3, f6);
                                    float fL4 = l(f3, f7);
                                    float f8 = f4 < 0.0f ? fArr3[i12] : 0.0f;
                                    float f9 = f5 < 0.0f ? fArr3[i13] : 0.0f;
                                    float f10 = f6 < 0.0f ? fArr3[i14] : 0.0f;
                                    float f11 = f7 < 0.0f ? fArr3[i15] : 0.0f;
                                    float f12 = fL + fL2;
                                    float f13 = 2.0f / (fL * f12);
                                    float f14 = 2.0f / (fL2 * f12);
                                    float f15 = fL3 + fL4;
                                    float f16 = 2.0f / (fL3 * f15);
                                    float f17 = 2.0f / (fL4 * f15);
                                    float f18 = (((f11 * f17) + ((f10 * f16) + ((f9 * f14) + (f8 * f13)))) + f2) / (((f13 + f14) + f16) + f17);
                                    float f19 = fArr3[i11];
                                    fArr3[i11] = je3.c(f18, f19, 1.92f, f19);
                                }
                                i9 += 2;
                                f = f;
                                i6 = 2;
                            }
                            i7 = i8;
                        }
                    }
                    i5++;
                }
            }
        }
        float f20 = f;
        short[] sArr = new short[65536];
        int i16 = 0;
        while (true) {
            if (i16 >= 128) {
                return new s46(xy4VarB, sArr);
            }
            int i17 = 0;
            for (int i18 = 128; i17 < i18; i18 = 128) {
                float fG = g(i17, i16, fArr2);
                int i19 = i17 + 1;
                float fG2 = g(i19, i16, fArr2);
                int i20 = i17 - 1;
                float fG3 = g(i20, i16, fArr2);
                int i21 = i16 + 1;
                float fG4 = g(i17, i21, fArr2);
                int i22 = i16 - 1;
                float fG5 = g(i17, i22, fArr2);
                int i23 = ((i16 * 128) + i17) * 4;
                if (fG < 0.0f) {
                    float fG6 = g(i17, i16, fArr3);
                    float fL5 = l(fG, fG2);
                    float fL6 = l(fG, fG3);
                    float fL7 = l(fG, fG4);
                    float fL8 = l(fG, fG5);
                    float fG7 = fG2 < 0.0f ? g(i19, i16, fArr3) : 0.0f;
                    float fG8 = fG3 < 0.0f ? g(i20, i16, fArr3) : 0.0f;
                    float fG9 = fG4 < 0.0f ? g(i17, i21, fArr3) : 0.0f;
                    float fG10 = fG5 < 0.0f ? g(i17, i22, fArr3) : 0.0f;
                    float fC = je3.c(fG6, fG8, fL5 * fL5, (fG7 - fG6) * (fL6 * fL6)) / (((fL5 + fL6) * (fL5 * fL6)) * f20);
                    float fC2 = je3.c(fG6, fG9, fL8 * fL8, (fG10 - fG6) * (fL7 * fL7)) / (((fL8 + fL7) * (fL8 * fL7)) * f20);
                    sArr[i23] = h(fG6);
                    sArr[i23 + 1] = h(fC);
                    sArr[i23 + 2] = h(fC2);
                    sArr[i23 + 3] = 0;
                    fArr = fArr2;
                    i = i16;
                } else {
                    float f21 = 0.0f;
                    float fG11 = 0.0f;
                    int i24 = -2;
                    while (true) {
                        if (i24 >= 3) {
                            break;
                        }
                        int i25 = i16;
                        int i26 = -2;
                        for (int i27 = 3; i26 < i27; i27 = 3) {
                            int i28 = i17 + i26;
                            int i29 = i26;
                            int i30 = i25 + i24;
                            int i31 = i17;
                            float fG12 = g(i28, i30, fArr2);
                            if (fG12 < (-0.25f) * f20) {
                                float f22 = 1.0f / ((i24 * i24) + (i29 * i29));
                                f21 += f22;
                                fG11 = ((g(i28, i30, fArr3) * f22) / (-fG12)) + fG11;
                            }
                            i26 = i29 + 1;
                            i17 = i31;
                            fArr2 = fArr2;
                        }
                        i24++;
                        i16 = i25;
                    }
                    fArr = fArr2;
                    i = i16;
                    float f23 = f21 > 0.0f ? fG11 / f21 : 0.0f;
                    float f24 = fG2 - fG3;
                    float f25 = fG5 - fG4;
                    float fMax = Math.max((float) Math.sqrt((f25 * f25) + (f24 * f24)), 1.0E-6f);
                    sArr[i23] = h((-f23) * fG);
                    sArr[i23 + 1] = h(((-f24) / fMax) * f23);
                    sArr[i23 + 2] = h(f23 * ((-f25) / fMax));
                    sArr[i23 + 3] = 0;
                }
                i17 = i19;
                i16 = i;
                fArr2 = fArr;
            }
            i16++;
        }
    }

    public static final float g(int i, int i2, float[] fArr) {
        return fArr[Math.min(Math.max(i, 0), 127) + (Math.min(Math.max(i2, 0), 127) * 128)];
    }

    public static short h(float f) {
        int i;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i2 = (iFloatToRawIntBits >>> 16) & 32768;
        int i3 = (iFloatToRawIntBits >>> 23) & 255;
        int i4 = i3 - 112;
        int i5 = 8388607 & iFloatToRawIntBits;
        if (i3 == 255) {
            i = i2 | 31744 | (i5 != 0 ? 512 : 0);
        } else if (i4 >= 31) {
            i = i2 | 31744;
        } else if (i4 > 0) {
            int i6 = (i4 << 10) | (i5 >>> 13);
            int i7 = iFloatToRawIntBits & 8191;
            if (i7 > 4096 || (i7 == 4096 && (i6 & 1) == 1)) {
                i6++;
            }
            i = i2 | i6;
        } else {
            if (i4 < -10) {
                return (short) i2;
            }
            int i8 = 8388608 | i5;
            int i9 = 14 - i4;
            int i10 = i8 >>> i9;
            int i11 = i8 & ((1 << i9) - 1);
            int i12 = 1 << (13 - i4);
            if (i11 > i12 || (i11 == i12 && (i10 & 1) == 1)) {
                i10++;
            }
            i = i2 | i10;
        }
        return (short) i;
    }

    public static final boolean i(i80 i80Var, f95 f95Var) {
        return ((fy5) f95Var.k(iz5.a)).q || x16.d(i80Var.b.S, Boolean.TRUE);
    }

    public static final qe6 j(hpa hpaVar) {
        Double d = hpaVar.l;
        Double d2 = hpaVar.j;
        if (d != null && d2 != null) {
            return new qe6(d.doubleValue(), d2.doubleValue(), true);
        }
        double d3 = hpaVar.h;
        return new qe6(d3, d3, false);
    }

    public static final Modifier k(Modifier modifier, boolean z, wb5 wb5Var, long j, Function1 function1, Function1 function2, f95 f95Var) {
        f95Var.e0(-83799176);
        androidx.compose.runtime.MutableState<Object> lr7VarG = j.g(function1, f95Var);
        androidx.compose.runtime.MutableState<Object> lr7VarG2 = j.g(function2, f95Var);
        androidx.compose.runtime.MutableState<Object> lr7VarG3 = j.g(new b28(j), f95Var);
        androidx.compose.runtime.MutableState<Object> lr7VarG4 = j.g(wb5Var, f95Var);
        if (z) {
            f95Var.q(false);
            return modifier;
        }
        boolean zG = f95Var.g(lr7VarG) | f95Var.g(lr7VarG4) | f95Var.g(lr7VarG3) | f95Var.g(lr7VarG2);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new fpa(lr7VarG, lr7VarG4, lr7VarG3, lr7VarG2);
            f95Var.o0(objS);
        }
        Modifier modifierA = j9b.a(modifier, kotlin.Unit.INSTANCE, (PointerInputEventHandler) objS);
        f95Var.q(false);
        return modifierA;
    }

    public static float l(float f, float f2) {
        if (f2 < 0.0f) {
            return 1.0f;
        }
        return Math.min(Math.max(f / (f - f2), 0.02f), 1.0f);
    }
}
