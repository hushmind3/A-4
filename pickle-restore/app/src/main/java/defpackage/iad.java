package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.Display;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class iad {
    /* JADX WARN: Code duplicated, block: B:103:0x0334  */
    /* JADX WARN: Code duplicated, block: B:117:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:120:0x0415  */
    /* JADX WARN: Code duplicated, block: B:122:0x041d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0449  */
    /* JADX WARN: Code duplicated, block: B:130:0x0483  */
    /* JADX WARN: Code duplicated, block: B:96:0x0324  */
    /* JADX WARN: Code duplicated, block: B:97:0x0326  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9, types: [androidx.compose.runtime.Composer, f95] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2, types: [f95] */
    /* JADX WARN: Type inference failed for: r14v7, types: [androidx.compose.runtime.Composer, f95] */
    /* JADX WARN: Type inference failed for: r14v9, types: [f95] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r3v24, types: [f50] */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(oc0 oc0Var, kotlinx.coroutines.CoroutineScope ye3Var, gi0 gi0Var, en7 en7Var, en7 en7Var2, Composer composer, int i) {
        oc0 oc0Var2;
        gi0 gi0Var2;
        f95 r14;
        Object obj;
        boolean z;
        jr jrVar;
        u33 u33Var;
        jr jrVar2;
        jr jrVar3;
        jr jrVar4;
        int r1;
        boolean z2;
        f95 r15;
        u33 u33Var2;
        oc0 oc0Var3;
        int r13;
        int i2;
        Object obj2;
        jr jrVar5;
        jr jrVar6;
        jr jrVar7;
        u33 u33Var3;
        jr jrVar8;
        t13 t13Var;
        aj5 aj5Var;
        f95 r10;
        boolean zH;
        Object obj3;
        boolean zG;
        Object obj4;
        boolean zG2;
        Object obj5;
        lr0 lr0Var = aj5.b;
        f95 f95Var = (f95) composer;
        f95Var.g0(1719343431);
        int i3 = i | (f95Var.i(oc0Var) ? 4 : 2) | (f95Var.g(ye3Var) ? 32 : 16) | (f95Var.i(gi0Var) ? 256 : 128) | (f95Var.i(en7Var) ? 2048 : 1024) | (f95Var.i(en7Var2) ? 16384 : 8192);
        if (f95Var.V(i3 & 1, (i3 & 9363) != 9362)) {
            Boolean bool = (Boolean) ((androidx.compose.runtime.MutableState<Object>) ((androidx.compose.runtime.MutableState<Object>) oc0Var.f)).getValue();
            boolean zBooleanValue = bool.booleanValue();
            wb5 wb5VarB = fkc.b(en7Var2, f95Var);
            yt2 yt2VarA = xt2.a(new i30(15.0f, true, new in3(14)), aj5.C1, f95Var, 54);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            dl7 dl7Var = dl7.b;
            Modifier modifierF = sxe.f(f95Var, dl7Var);
            b23.r.getClass();
            u33 u33Var4 = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var4);
            } else {
                f95Var.r0();
            }
            jr jrVar9 = a23.f;
            gre.f(jrVar9, f95Var, yt2VarA);
            jr jrVar10 = a23.e;
            gre.f(jrVar10, f95Var, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar11 = a23.g;
            gre.f(jrVar11, f95Var, numValueOf);
            t13 t13Var2 = a23.h;
            gre.e(f95Var, t13Var2);
            jr jrVar12 = a23.d;
            gre.f(jrVar12, f95Var, modifierF);
            Object objS = f95Var.S();
            aj5 aj5Var2 = h23.a;
            Object obj6 = objS;
            if (objS == aj5Var2) {
                ur urVarB = qi3.b(0.0f);
                f95Var.o0(urVarB);
                obj6 = urVarB;
            }
            ur urVar = (ur) obj6;
            Object objS2 = f95Var.S();
            Object obj7 = objS2;
            if (objS2 == aj5Var2) {
                ur urVarB2 = qi3.b(0.0f);
                f95Var.o0(urVarB2);
                obj7 = urVarB2;
            }
            ur urVar2 = (ur) obj7;
            Object objS3 = f95Var.S();
            Object obj8 = objS3;
            if (objS3 == aj5Var2) {
                xz3 xz3VarB = lra.b(new nt1(urVar, 2));
                f95Var.o0(xz3VarB);
                obj8 = xz3VarB;
            }
            r0b r0bVar = (r0b) obj8;
            Object objS4 = f95Var.S();
            if (objS4 == aj5Var2) {
                xz3 xz3VarB2 = lra.b(new nt1(urVar2, 3));
                f95Var.o0(xz3VarB2);
                obj = xz3VarB2;
            } else {
                obj = objS4;
            }
            r0b r0bVar2 = (r0b) obj;
            boolean zH2 = f95Var.h(zBooleanValue) | f95Var.i(urVar2) | f95Var.i(urVar);
            Object objS5 = f95Var.S();
            Object obj9 = objS5;
            if (zH2 || objS5 == aj5Var2) {
                uf2 uf2Var = new uf2(zBooleanValue, urVar2, urVar, null);
                f95Var.o0(uf2Var);
                obj9 = uf2Var;
            }
            jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) obj9, f95Var, bool);
            if (zBooleanValue || ((Boolean) r0bVar.getValue()).booleanValue()) {
                f95Var.e0(-45492477);
                boolean zI = f95Var.i(urVar);
                Object objS6 = f95Var.S();
                Object obj10 = objS6;
                if (zI || objS6 == aj5Var2) {
                    nt1 nt1Var = new nt1(urVar, 4);
                    f95Var.o0(nt1Var);
                    obj10 = nt1Var;
                }
                int i4 = 2;
                Modifier modifierD = khe.d(dl7Var, new i81((kotlin.jvm.functions.Function0<Object>) obj10, i4, i4));
                bd7 bd7VarC = sx0.c(lr0Var, false);
                int iHashCode2 = Long.hashCode(f95Var.T);
                qh8 qh8VarM2 = f95Var.m();
                Modifier modifierF2 = sxe.f(f95Var, modifierD);
                f95Var.i0();
                if (f95Var.S) {
                    f95Var.l(u33Var4);
                } else {
                    f95Var.r0();
                }
                gre.f(jrVar9, f95Var, bd7VarC);
                gre.f(jrVar10, f95Var, qh8VarM2);
                mg1.n(iHashCode2, f95Var, jrVar11, f95Var, t13Var2);
                gre.f(jrVar12, f95Var, modifierF2);
                String strA = (oc0Var.e() ? x16.l : x16.k).a();
                boolean zI2 = f95Var.i(oc0Var);
                Object objS7 = f95Var.S();
                Object obj11 = objS7;
                if (zI2 || objS7 == aj5Var2) {
                    b1 b1Var = new b1(oc0Var, 29);
                    f95Var.o0(b1Var);
                    obj11 = b1Var;
                }
                int i5 = i3 >> 6;
                f95 f95Var2 = f95Var;
                z = zBooleanValue;
                jrVar = jrVar9;
                u33Var = u33Var4;
                jrVar2 = jrVar11;
                jrVar3 = jrVar12;
                jrVar4 = jrVar10;
                r1 = 1;
                d(gi0Var, en7Var, en7Var2, strA, (kotlin.jvm.functions.Function0<Object>) obj11, null, 0.0d, false, false, i5e.g(-1467438095, new zn(oc0Var, 10), f95Var), f95Var2, (i5 & 14) | 805306368 | (i5 & 112) | (i5 & 896), 480);
                f95Var2.q(true);
                z2 = false;
                f95Var2.q(false);
                r15 = f95Var2;
            } else {
                f95Var.e0(-44956239);
                f95Var.q(false);
                z2 = false;
                jrVar = jrVar9;
                jrVar4 = jrVar10;
                u33Var = u33Var4;
                jrVar3 = jrVar12;
                z = zBooleanValue;
                jrVar2 = jrVar11;
                r1 = 1;
                r15 = f95Var;
            }
            if (z || ((Boolean) r0bVar2.getValue()).booleanValue()) {
                r15.e0(-44899168);
                boolean zI3 = r15.i(urVar2);
                Object objS8 = r15.S();
                Object obj12 = objS8;
                if (zI3 || objS8 == aj5Var2) {
                    nt1 nt1Var2 = new nt1(urVar2, 5);
                    r15.o0(nt1Var2);
                    obj12 = nt1Var2;
                }
                Modifier modifierD2 = khe.d(dl7Var, new i81((kotlin.jvm.functions.Function0<Object>) obj12, (int) r1, 2));
                bd7 bd7VarC2 = sx0.c(lr0Var, false);
                int iHashCode3 = Long.hashCode(r15.T);
                qh8 qh8VarM3 = r15.m();
                Modifier modifierF3 = sxe.f(r15, modifierD2);
                r15.i0();
                if (r15.S) {
                    u33Var2 = u33Var;
                    r15.l(u33Var2);
                } else {
                    u33Var2 = u33Var;
                    r15.r0();
                }
                jr jrVar13 = jrVar;
                gre.f(jrVar13, r15, bd7VarC2);
                jr jrVar14 = jrVar4;
                gre.f(jrVar14, r15, qh8VarM3);
                jr jrVar15 = jrVar2;
                mg1.n(iHashCode3, r15, jrVar15, r15, t13Var2);
                jr jrVar16 = jrVar3;
                gre.f(jrVar16, r15, modifierF3);
                String strA2 = x16.v.a();
                if (oc0Var.g() == bw1.b) {
                    oc0Var3 = oc0Var;
                    int r11 = ((Boolean) ((androidx.compose.runtime.MutableState<Object>) ((androidx.compose.runtime.MutableState<Object>) oc0Var3.h)).getValue()).booleanValue() ? 0 : r1;
                    boolean zI4 = r15.i(oc0Var3);
                    if ((i3 & 112) != 32) {
                        r13 = 0;
                    } else {
                        r13 = r1;
                    }
                    i2 = (zI4 ? 1 : 0) | r13;
                    Object objS9 = r15.S();
                    if (i2 == 0 || objS9 == aj5Var2) {
                        uu1 uu1Var = new uu1(7, oc0Var3, ye3Var);
                        r15.o0(uu1Var);
                        obj2 = uu1Var;
                    } else {
                        obj2 = objS9;
                    }
                    int i6 = i3 >> 6;
                    jrVar5 = jrVar14;
                    jrVar6 = jrVar16;
                    jrVar7 = jrVar15;
                    u33Var3 = u33Var2;
                    jrVar8 = jrVar13;
                    t13Var = t13Var2;
                    d(gi0Var, en7Var, en7Var2, strA2, (kotlin.jvm.functions.Function0<Object>) obj2, "material-refresh", 20.0d, r11, false, null, r15, (i6 & 14) | 1769472 | (i6 & 112) | (i6 & 896), 768);
                    gi0Var2 = gi0Var;
                    r15.q(r1);
                    r15.q(false);
                } else {
                    oc0Var3 = oc0Var;
                }
                boolean zI5 = r15.i(oc0Var3);
                if ((i3 & 112) != 32) {
                    r13 = 0;
                } else {
                    r13 = r1;
                }
                i2 = (zI5 ? 1 : 0) | r13;
                Object objS10 = r15.S();
                if (i2 == 0) {
                    uu1 uu1Var2 = new uu1(7, oc0Var3, ye3Var);
                    r15.o0(uu1Var2);
                    obj2 = uu1Var2;
                } else {
                    uu1 uu1Var3 = new uu1(7, oc0Var3, ye3Var);
                    r15.o0(uu1Var3);
                    obj2 = uu1Var3;
                }
                int i7 = i3 >> 6;
                jrVar5 = jrVar14;
                jrVar6 = jrVar16;
                jrVar7 = jrVar15;
                u33Var3 = u33Var2;
                jrVar8 = jrVar13;
                t13Var = t13Var2;
                d(gi0Var, en7Var, en7Var2, strA2, (kotlin.jvm.functions.Function0<Object>) obj2, "material-refresh", 20.0d, r11, false, null, r15, (i7 & 14) | 1769472 | (i7 & 112) | (i7 & 896), 768);
                gi0Var2 = gi0Var;
                r15.q(r1);
                r15.q(false);
            } else {
                r15.e0(-44298543);
                r15.q(z2);
                gi0Var2 = gi0Var;
                u33Var3 = u33Var;
                jrVar8 = jrVar;
                jrVar5 = jrVar4;
                jrVar7 = jrVar2;
                t13Var = t13Var2;
                jrVar6 = jrVar3;
            }
            r0b r0bVarB = wr.b(z != 0 ? 90.0f : 0.0f, vf2.a.a(), "options-toggle", r15, 3072, 20);
            Modifier modifierK = k(doa.l(dl7Var, 44.0f), gi0Var2, jk9.a, wb5VarB, 8);
            xj5 xj5Var = xj5.b;
            oc0Var2 = oc0Var;
            boolean zI6 = r15.i(oc0Var2) | r15.h(z);
            Object objS11 = r15.S();
            if (zI6) {
                aj5Var = aj5Var2;
            } else {
                aj5Var = aj5Var2;
                if (objS11 == aj5Var) {
                }
                obj = objS11;
                r10 = r15;
                aj5 aj5Var3 = aj5Var;
                Modifier modifierB = wv1.B(modifierK, en7Var, xj5Var, false, wb5VarB, null, (kotlin.jvm.functions.Function0<Object>) obj, r10, 20);
                zH = r10.h(z);
                Object objS12 = r10.S();
                obj3 = objS12;
                if (zH || objS12 == aj5Var3) {
                    zr1 zr1Var = new zr1(z, 9);
                    r10.o0(zr1Var);
                    obj3 = zr1Var;
                }
                Modifier modifierB2 = hba.b(modifierB, false, (Function1) obj3);
                bd7 bd7VarC3 = sx0.c(aj5.f, false);
                int iHashCode4 = Long.hashCode(r10.T);
                qh8 qh8VarM4 = r10.m();
                Modifier modifierF4 = sxe.f(r10, modifierB2);
                r10.i0();
                if (r10.S) {
                    r10.l(u33Var3);
                } else {
                    r10.r0();
                }
                gre.f(jrVar8, r10, bd7VarC3);
                gre.f(jrVar5, r10, qh8VarM4);
                mg1.n(iHashCode4, r10, jrVar7, r10, t13Var);
                gre.f(jrVar6, r10, modifierF4);
                f50 r3 = f50.a;
                Modifier modifierL = doa.l(dl7Var, 18.0f);
                zG = r10.g(r0bVarB);
                Object objS13 = r10.S();
                obj4 = objS13;
                if (zG || objS13 == aj5Var3) {
                    iu0 iu0Var = new iu0(r0bVarB, 13);
                    r10.o0(iu0Var);
                    obj4 = iu0Var;
                }
                Modifier modifierD3 = khe.d(modifierL, (Function1) obj4);
                long j = gt2.e;
                r3.a("chat-icon-more", modifierD3, new gt2(j), null, null, r10, 196998, 24);
                Modifier modifierL2 = doa.l(dl7Var, 16.0f);
                zG2 = r10.g(r0bVarB);
                Object objS14 = r10.S();
                obj5 = objS14;
                if (zG2 || objS14 == aj5Var3) {
                    iu0 iu0Var2 = new iu0(r0bVarB, 12);
                    r10.o0(iu0Var2);
                    obj5 = iu0Var2;
                }
                r3.a("chat-icon-close", khe.d(modifierL2, (Function1) obj5), new gt2(j), null, null, r10, 196998, 24);
                f95 r16 = r10;
                r16.q(true);
                r16.q(true);
                r14 = r16;
            }
            obj = objS11;
            pw1 pw1Var = new pw1(oc0Var2, z, (int) r1);
            r15.o0(pw1Var);
            Object obj13 = pw1Var;
            obj13 = objS11;
            r10 = r15;
            aj5 aj5Var4 = aj5Var;
            Modifier modifierB3 = wv1.B(modifierK, en7Var, xj5Var, false, wb5VarB, null, (kotlin.jvm.functions.Function0<Object>) obj13, r10, 20);
            zH = r10.h(z);
            Object objS15 = r10.S();
            obj3 = objS15;
            if (zH) {
                zr1 zr1Var2 = new zr1(z, 9);
                r10.o0(zr1Var2);
                obj3 = zr1Var2;
            } else {
                zr1 zr1Var3 = new zr1(z, 9);
                r10.o0(zr1Var3);
                obj3 = zr1Var3;
            }
            Modifier modifierB4 = hba.b(modifierB3, false, (Function1) obj3);
            bd7 bd7VarC4 = sx0.c(aj5.f, false);
            int iHashCode5 = Long.hashCode(r10.T);
            qh8 qh8VarM5 = r10.m();
            Modifier modifierF5 = sxe.f(r10, modifierB4);
            r10.i0();
            if (r10.S) {
                r10.l(u33Var3);
            } else {
                r10.r0();
            }
            gre.f(jrVar8, r10, bd7VarC4);
            gre.f(jrVar5, r10, qh8VarM5);
            mg1.n(iHashCode5, r10, jrVar7, r10, t13Var);
            gre.f(jrVar6, r10, modifierF5);
            f50 r4 = f50.a;
            Modifier modifierL3 = doa.l(dl7Var, 18.0f);
            zG = r10.g(r0bVarB);
            Object objS16 = r10.S();
            obj4 = objS16;
            if (zG) {
                iu0 iu0Var3 = new iu0(r0bVarB, 13);
                r10.o0(iu0Var3);
                obj4 = iu0Var3;
            } else {
                iu0 iu0Var4 = new iu0(r0bVarB, 13);
                r10.o0(iu0Var4);
                obj4 = iu0Var4;
            }
            Modifier modifierD4 = khe.d(modifierL3, (Function1) obj4);
            long j2 = gt2.e;
            r4.a("chat-icon-more", modifierD4, new gt2(j2), null, null, r10, 196998, 24);
            Modifier modifierL4 = doa.l(dl7Var, 16.0f);
            zG2 = r10.g(r0bVarB);
            Object objS17 = r10.S();
            obj5 = objS17;
            if (zG2) {
                iu0 iu0Var5 = new iu0(r0bVarB, 12);
                r10.o0(iu0Var5);
                obj5 = iu0Var5;
            } else {
                iu0 iu0Var6 = new iu0(r0bVarB, 12);
                r10.o0(iu0Var6);
                obj5 = iu0Var6;
            }
            r4.a("chat-icon-close", khe.d(modifierL4, (Function1) obj5), new gt2(j2), null, null, r10, 196998, 24);
            f95 r17 = r10;
            r17.q(true);
            r17.q(true);
            r14 = r17;
        } else {
            oc0Var2 = oc0Var;
            gi0Var2 = gi0Var;
            f95 f95Var3 = f95Var;
            f95Var3.Y();
            r14 = f95Var3;
        }
        c69 c69VarU = r14.u();
        if (c69VarU != null) {
            c69VarU.d = new wk1(oc0Var2, ye3Var, gi0Var2, en7Var, en7Var2, i, 6);
        }
    }

    public static final void b(int i, long j, kotlin.jvm.functions.Function0<Object> b75Var, Composer composer) {
        ur urVar;
        f95 f95Var = (f95) composer;
        f95Var.g0(-1462128249);
        int i2 = (f95Var.f(j) ? 4 : 2) | i | (f95Var.i(b75Var) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (f95Var.V(i2 & 1, (i2 & 19) != 18)) {
            jz3 jz3Var = (jz3) f95Var.k(w33.h);
            Object objS = f95Var.S();
            aj5 aj5Var = h23.a;
            if (objS == aj5Var) {
                objS = qi3.b(0.0f);
                f95Var.o0(objS);
            }
            ur urVar2 = (ur) objS;
            Object objS2 = f95Var.S();
            if (objS2 == aj5Var) {
                objS2 = qi3.b(0.0f);
                f95Var.o0(objS2);
            }
            ur urVar3 = (ur) objS2;
            boolean zI = ((i2 & 112) == 32) | f95Var.i(urVar2) | f95Var.i(urVar3);
            Object objS3 = f95Var.S();
            if (zI || objS3 == aj5Var) {
                urVar = urVar2;
                mn mnVar = new mn(urVar3, b75Var, urVar, (kotlin.coroutines.Continuation) null, 14);
                f95Var.o0(mnVar);
                objS3 = mnVar;
            } else {
                urVar = urVar2;
            }
            jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) objS3, f95Var, kotlin.Unit.INSTANCE);
            float fK0 = jz3Var.k0(72.0f);
            boolean zD = ((i2 & 14) == 4) | f95Var.d(fK0);
            Object objS4 = f95Var.S();
            if (zD || objS4 == aj5Var) {
                objS4 = new by1(j, fK0, i4);
                f95Var.o0(objS4);
            }
            Modifier modifierL = doa.l(xoe.g(dl7.b, (Function1) objS4), 72.0f);
            boolean zI2 = f95Var.i(urVar) | f95Var.i(urVar3);
            Object objS5 = f95Var.S();
            if (zI2 || objS5 == aj5Var) {
                objS5 = new of2(urVar, urVar3, i3);
                f95Var.o0(objS5);
            }
            Modifier modifierD = khe.d(modifierL, (Function1) objS5);
            bd7 bd7VarC = sx0.c(aj5.b, false);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF = sxe.f(f95Var, modifierD);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(a23.f, f95Var, bd7VarC);
            gre.f(a23.e, f95Var, qh8VarM);
            gre.f(a23.g, f95Var, Integer.valueOf(iHashCode));
            gre.e(f95Var, a23.h);
            gre.f(a23.d, f95Var, modifierF);
            jw4 jw4Var = doa.c;
            Object objS6 = f95Var.S();
            if (objS6 == aj5Var) {
                objS6 = new q82(27);
                f95Var.o0(objS6);
            }
            sx0.a(kde.d(jw4Var, (Function1) objS6), f95Var, 0);
            f95Var.q(true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new cy1(j, b75Var, i);
        }
    }

    public static final void c(final oc0 oc0Var, final kotlin.jvm.functions.Function0<Object> b75Var, final kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, final gi0 gi0Var, final en7 en7Var, final en7 en7Var2, Composer composer, int i) {
        f95 f95Var;
        b75Var.getClass();
        q75Var.getClass();
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(162973966);
        int i2 = i | (f95Var2.i(oc0Var) ? 4 : 2) | (f95Var2.i(b75Var) ? 32 : 16) | (f95Var2.i(q75Var) ? 256 : 128) | (f95Var2.i(gi0Var) ? 2048 : 1024) | (f95Var2.i(en7Var) ? 16384 : 8192) | (f95Var2.i(en7Var2) ? 131072 : 65536);
        int i3 = 0;
        if (f95Var2.V(i2 & 1, (74899 & i2) != 74898)) {
            final Context context = (Context) f95Var2.k(AndroidCompositionLocals_androidKt.b);
            rn6 rn6Var = (rn6) f95Var2.k(a07.a);
            Object objS = f95Var2.S();
            aj5 aj5Var = h23.a;
            if (objS == aj5Var) {
                objS = jee.k(f95Var2);
                f95Var2.o0(objS);
            }
            final kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) objS;
            Object objS2 = f95Var2.S();
            if (objS2 == aj5Var) {
                objS2 = j.f(Boolean.FALSE);
                f95Var2.o0(objS2);
            }
            final androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) objS2;
            final wb5 wb5VarB = fkc.b(en7Var2, f95Var2);
            boolean zI = f95Var2.i(oc0Var) | f95Var2.i(context) | f95Var2.i(rn6Var);
            Object objS3 = f95Var2.S();
            if (zI || objS3 == aj5Var) {
                uq1 uq1Var = new uq1(oc0Var, context, rn6Var, (kotlin.coroutines.Continuation) null, 13);
                f95Var2.o0(uq1Var);
                objS3 = uq1Var;
            }
            jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) objS3, f95Var2, oc0Var);
            boolean zI2 = f95Var2.i(oc0Var);
            Object objS4 = f95Var2.S();
            if (zI2 || objS4 == aj5Var) {
                objS4 = new nf2(oc0Var, i3);
                f95Var2.o0(objS4);
            }
            jee.c(oc0Var, (Function1) objS4, f95Var2);
            f95Var = f95Var2;
            dbd.a(gt2.b, null, i5e.g(924191761, new Function3() { // from class: pf2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    int i4;
                    t13 t13Var;
                    int i5;
                    bw1 bw1Var;
                    jr jrVar;
                    aj5 aj5Var2;
                    kotlinx.coroutines.CoroutineScope ye3Var2;
                    f95 f95Var3;
                    lr0 lr0Var;
                    en7 en7Var3;
                    dl7 dl7Var;
                    t13 t13Var2;
                    bw1 bw1Var2;
                    aj5 aj5Var3;
                    boolean z;
                    pf2 pf2Var;
                    dy0 dy0Var;
                    f95 f95Var4;
                    jr jrVar2;
                    kotlinx.coroutines.CoroutineScope ye3Var3;
                    aj5 aj5Var4;
                    Composer composer2 = (Composer) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    lr0 lr0Var2 = aj5.f;
                    ((cy0) obj).getClass();
                    f95 f95Var5 = (f95) composer2;
                    if (f95Var5.V(iIntValue & 1, (iIntValue & 17) != 16)) {
                        jw4 jw4Var = doa.c;
                        long j = gt2.b;
                        Modifier modifierD = fzc.d(jw4Var, j, hxe.a);
                        lr0 lr0Var3 = aj5.b;
                        bd7 bd7VarC = sx0.c(lr0Var3, false);
                        int iHashCode = Long.hashCode(f95Var5.T);
                        qh8 qh8VarM = f95Var5.m();
                        Modifier modifierF = sxe.f(f95Var5, modifierD);
                        b23.r.getClass();
                        u33 u33Var = a23.b;
                        f95Var5.i0();
                        if (f95Var5.S) {
                            f95Var5.l(u33Var);
                        } else {
                            f95Var5.r0();
                        }
                        jr jrVar3 = a23.f;
                        gre.f(jrVar3, f95Var5, bd7VarC);
                        jr jrVar4 = a23.e;
                        gre.f(jrVar4, f95Var5, qh8VarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        jr jrVar5 = a23.g;
                        gre.f(jrVar5, f95Var5, numValueOf);
                        t13 t13Var3 = a23.h;
                        gre.e(f95Var5, t13Var3);
                        jr jrVar6 = a23.d;
                        gre.f(jrVar6, f95Var5, modifierF);
                        oc0 oc0Var2 = oc0Var;
                        bw1 bw1VarG = oc0Var2.g();
                        bw1 bw1Var3 = bw1.a;
                        bw1 bw1Var4 = bw1.b;
                        kotlinx.coroutines.CoroutineScope ye3Var4 = ye3Var;
                        aj5 aj5Var5 = h23.a;
                        if (bw1VarG == bw1Var3 || oc0Var2.g() == bw1Var4) {
                            f95Var5.e0(1778724887);
                            boolean zI3 = f95Var5.i(oc0Var2);
                            Object objS5 = f95Var5.S();
                            if (zI3 || objS5 == aj5Var5) {
                                objS5 = new nf2(oc0Var2, 1);
                                f95Var5.o0(objS5);
                            }
                            Function1 function1 = (Function1) objS5;
                            boolean zI4 = f95Var5.i(oc0Var2) | f95Var5.i(ye3Var4);
                            Object objS6 = f95Var5.S();
                            if (zI4 || objS6 == aj5Var5) {
                                i4 = 2;
                                objS6 = new zw1(i4, oc0Var2, ye3Var4);
                                f95Var5.o0(objS6);
                            } else {
                                i4 = 2;
                            }
                            t13Var = t13Var3;
                            i5 = i4;
                            bw1Var = bw1Var4;
                            jrVar = jrVar4;
                            aj5Var2 = aj5Var5;
                            ye3Var2 = ye3Var4;
                            f93.a(function1, j9b.a(jw4Var, oc0Var2, (PointerInputEventHandler) objS6), null, f95Var5, 0, 4);
                            f95Var3 = f95Var5;
                            f95Var3.q(false);
                        } else {
                            f95Var5.e0(1779370679);
                            f95Var5.q(false);
                            jrVar = jrVar4;
                            ye3Var2 = ye3Var4;
                            aj5Var2 = aj5Var5;
                            f95Var3 = f95Var5;
                            t13Var = t13Var3;
                            bw1Var = bw1Var4;
                            i5 = 2;
                        }
                        int iOrdinal = oc0Var2.g().ordinal();
                        en7 en7Var4 = en7Var;
                        dl7 dl7Var2 = dl7.b;
                        dy0 dy0Var2 = dy0.a;
                        if (iOrdinal == 0 || iOrdinal == 1) {
                            lr0Var = lr0Var3;
                            en7Var3 = en7Var4;
                            dl7Var = dl7Var2;
                            t13Var2 = t13Var;
                            bw1Var2 = bw1Var;
                            aj5Var3 = aj5Var2;
                            z = false;
                            pf2Var = this;
                            dy0Var = dy0Var2;
                            f95Var4 = f95Var3;
                            jrVar2 = jrVar5;
                            f95Var4.e0(1027309551);
                            f95Var4.q(false);
                        } else if (iOrdinal == i5) {
                            dl7Var = dl7Var2;
                            dy0Var = dy0Var2;
                            t13Var2 = t13Var;
                            bw1Var2 = bw1Var;
                            en7Var3 = en7Var4;
                            f95 f95Var6 = f95Var3;
                            f95Var6.e0(1779541582);
                            Modifier modifierN = tpe.n(dy0Var.a(dl7Var, lr0Var2), 32.0f, 0.0f, i5);
                            yt2 yt2VarA = xt2.a(new i30(14.0f, true, new in3(14)), aj5.C1, f95Var6, 54);
                            int iHashCode2 = Long.hashCode(f95Var6.T);
                            qh8 qh8VarM2 = f95Var6.m();
                            Modifier modifierF2 = sxe.f(f95Var6, modifierN);
                            f95Var6.i0();
                            if (f95Var6.S) {
                                f95Var6.l(u33Var);
                            } else {
                                f95Var6.r0();
                            }
                            gre.f(r17, f95Var6, yt2VarA);
                            gre.f(jrVar, f95Var6, qh8VarM2);
                            mg1.n(iHashCode2, f95Var6, jrVar5, f95Var6, t13Var2);
                            gre.f(r18, f95Var6, modifierF2);
                            String strA = x16.d.a();
                            m35 m35Var = m35.c;
                            long j2 = gt2.e;
                            lr0Var = lr0Var3;
                            jrVar2 = jrVar5;
                            gkb.d(strA, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, c52.D(16.0d, m35Var, j2, 0.0d, f95Var6, 438, 8), f95Var6, 0, 0, 131070);
                            gkb.d(x16.c.a(), null, 0L, 0L, null, null, 0L, new igb(3), 0L, 0, false, 0, 0, c52.D(13.0d, m35.b, gt2.c(0.7f, j2), 0.0d, f95Var6, 438, 8), f95Var6, 0, 0, 130046);
                            long jC = gt2.c(0.18f, j2);
                            String strA2 = w16.E1.a();
                            mlb mlbVarD = c52.D(14.0d, m35Var, j2, 0.0d, f95Var6, 438, 8);
                            ik9 ik9Var = jk9.a;
                            Modifier modifierA = ope.a(fzc.d(dl7Var, jC, ik9Var), ik9Var);
                            wj5 wj5Var = wj5.b;
                            fy1 fy1Var = new fy1(jC, j, null);
                            pf2Var = this;
                            Context context2 = context;
                            boolean zI5 = f95Var6.i(context2);
                            Object objS7 = f95Var6.S();
                            if (zI5) {
                                aj5Var4 = aj5Var2;
                            } else {
                                aj5Var4 = aj5Var2;
                                if (objS7 == aj5Var4) {
                                }
                                int i6 = fy1.d;
                                aj5Var3 = aj5Var4;
                                gkb.d(strA2, tpe.m(wv1.B(modifierA, en7Var3, wj5Var, false, null, fy1Var, (kotlin.jvm.functions.Function0<Object>) objS7, f95Var6, 12), 16.0f, 9.0f), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, mlbVarD, f95Var6, 0, 0, 131068);
                                f95Var4 = f95Var6;
                                f95Var4.q(true);
                                z = false;
                                f95Var4.q(false);
                            }
                            objS7 = new gz0(context2, 2);
                            f95Var6.o0(objS7);
                            int i7 = fy1.d;
                            aj5Var3 = aj5Var4;
                            gkb.d(strA2, tpe.m(wv1.B(modifierA, en7Var3, wj5Var, false, null, fy1Var, (kotlin.jvm.functions.Function0<Object>) objS7, f95Var6, 12), 16.0f, 9.0f), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, mlbVarD, f95Var6, 0, 0, 131068);
                            f95Var4 = f95Var6;
                            f95Var4.q(true);
                            z = false;
                            f95Var4.q(false);
                        } else {
                            if (iOrdinal != 3) {
                                throw qz3.n(f95Var3, 1027233274, false);
                            }
                            f95Var3.e0(1781481965);
                            f95 f95Var7 = f95Var3;
                            en7Var3 = en7Var4;
                            dy0Var = dy0Var2;
                            bw1Var2 = bw1Var;
                            dl7Var = dl7Var2;
                            t13Var2 = t13Var;
                            gkb.d(x16.e.a(), dy0Var.a(dl7Var, lr0Var2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, c52.D(16.0d, m35.c, gt2.c(0.7f, gt2.e), 0.0d, f95Var7, 438, 8), f95Var7, 0, 0, 131068);
                            f95Var4 = f95Var7;
                            z = false;
                            f95Var4.q(false);
                            aj5Var3 = aj5Var2;
                            lr0Var = lr0Var3;
                            pf2Var = this;
                            jrVar2 = jrVar5;
                        }
                        b28 b28Var = (b28) ((androidx.compose.runtime.MutableState<Object>) ((androidx.compose.runtime.MutableState<Object>) oc0Var2.i)).getValue();
                        if (b28Var == null) {
                            f95Var4.e0(1781886080);
                            f95Var4.q(z);
                        } else {
                            f95Var4.e0(1781886081);
                            long j3 = b28Var.a;
                            int iIntValue2 = ((Number) ((androidx.compose.runtime.MutableState<Object>) ((androidx.compose.runtime.MutableState<Object>) oc0Var2.j)).getValue()).intValue();
                            f95Var4.c0(-2076492370, Integer.valueOf(iIntValue2));
                            boolean zI6 = f95Var4.i(oc0Var2) | f95Var4.e(iIntValue2);
                            Object objS8 = f95Var4.S();
                            if (zI6 || objS8 == aj5Var3) {
                                objS8 = new ec2(oc0Var2, iIntValue2, 1);
                                f95Var4.o0(objS8);
                            }
                            iad.b(0, j3, (kotlin.jvm.functions.Function0<Object>) objS8, f95Var4);
                            f95Var4.q(false);
                            f95Var4.q(false);
                        }
                        bw1 bw1VarG2 = oc0Var2.g();
                        androidx.compose.runtime.MutableState<Object> lr7Var2 = lr7Var;
                        boolean z2 = (bw1VarG2 != bw1Var2 || ((Boolean) ((androidx.compose.runtime.MutableState<Object>) ((androidx.compose.runtime.MutableState<Object>) oc0Var2.g)).getValue()).booleanValue() || ((Boolean) lr7Var2.getValue()).booleanValue()) ? false : true;
                        Modifier modifierL = doa.l(tpe.p(dy0Var.a(dl7Var, aj5.Y), 0.0f, 0.0f, 0.0f, 9.5f, 7), 65.0f);
                        ik9 ik9Var2 = jk9.a;
                        gi0 gi0Var2 = gi0Var;
                        wb5 wb5Var = wb5VarB;
                        Modifier modifierK = iad.k(modifierL, gi0Var2, ik9Var2, wb5Var, 8);
                        xj5 xj5Var = xj5.b;
                        kotlinx.coroutines.CoroutineScope ye3Var5 = ye3Var2;
                        boolean zI7 = f95Var4.i(ye3Var5) | f95Var4.i(oc0Var2);
                        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var2 = q75Var;
                        boolean zG = zI7 | f95Var4.g(q75Var2);
                        Object objS9 = f95Var4.S();
                        if (zG || objS9 == aj5Var3) {
                            objS9 = new t9(ye3Var5, lr7Var2, oc0Var2, q75Var2, 9);
                            ye3Var3 = ye3Var5;
                            f95Var4.o0(objS9);
                        } else {
                            ye3Var3 = ye3Var5;
                        }
                        en7 en7Var5 = en7Var3;
                        Modifier modifierB = wv1.B(modifierK, en7Var5, xj5Var, z2, wb5Var, null, (kotlin.jvm.functions.Function0<Object>) objS9, f95Var4, 16);
                        Object objS10 = f95Var4.S();
                        if (objS10 == aj5Var3) {
                            objS10 = new q82(26);
                            f95Var4.o0(objS10);
                        }
                        Modifier modifierB2 = hba.b(modifierB, false, (Function1) objS10);
                        bd7 bd7VarC2 = sx0.c(lr0Var2, false);
                        int iHashCode3 = Long.hashCode(f95Var4.T);
                        qh8 qh8VarM3 = f95Var4.m();
                        Modifier modifierF3 = sxe.f(f95Var4, modifierB2);
                        f95Var4.i0();
                        if (f95Var4.S) {
                            f95Var4.l(u33Var);
                        } else {
                            f95Var4.r0();
                        }
                        gre.f(jrVar3, f95Var4, bd7VarC2);
                        jr jrVar7 = jrVar;
                        gre.f(jrVar7, f95Var4, qh8VarM3);
                        jr jrVar8 = jrVar2;
                        mg1.n(iHashCode3, f95Var4, jrVar8, f95Var4, t13Var2);
                        gre.f(jrVar6, f95Var4, modifierF3);
                        sx0.a(fzc.d(ml3.c(doa.l(dl7Var, 51.0f), z2 ? 1.0f : 0.5f), gt2.e, ik9Var2), f95Var4, 0);
                        f95Var4.q(true);
                        Modifier modifierL2 = tpe.l(dy0Var.a(dl7Var, aj5.X), 20.0f);
                        lr0 lr0Var4 = lr0Var;
                        bd7 bd7VarC3 = sx0.c(lr0Var4, false);
                        int iHashCode4 = Long.hashCode(f95Var4.T);
                        qh8 qh8VarM4 = f95Var4.m();
                        Modifier modifierF4 = sxe.f(f95Var4, modifierL2);
                        f95Var4.i0();
                        if (f95Var4.S) {
                            f95Var4.l(u33Var);
                        } else {
                            f95Var4.r0();
                        }
                        gre.f(jrVar3, f95Var4, bd7VarC3);
                        gre.f(jrVar7, f95Var4, qh8VarM4);
                        mg1.n(iHashCode4, f95Var4, jrVar8, f95Var4, t13Var2);
                        gre.f(jrVar6, f95Var4, modifierF4);
                        String strA3 = x16.h.a();
                        en7 en7Var6 = en7Var2;
                        f95 f95Var8 = f95Var4;
                        t13 t13Var4 = t13Var2;
                        iad.d(gi0Var2, en7Var5, en7Var6, strA3, b75Var, "chat-icon-chevron-left", 17.0d, false, true, null, f95Var8, 102432768, 640);
                        f95Var8.q(true);
                        Modifier modifierL3 = tpe.l(dy0Var.a(dl7Var, aj5.Z), 20.0f);
                        bd7 bd7VarC4 = sx0.c(lr0Var4, false);
                        int iHashCode5 = Long.hashCode(f95Var8.T);
                        qh8 qh8VarM5 = f95Var8.m();
                        Modifier modifierF5 = sxe.f(f95Var8, modifierL3);
                        f95Var8.i0();
                        if (f95Var8.S) {
                            f95Var8.l(u33Var);
                        } else {
                            f95Var8.r0();
                        }
                        gre.f(jrVar3, f95Var8, bd7VarC4);
                        gre.f(jrVar7, f95Var8, qh8VarM5);
                        mg1.n(iHashCode5, f95Var8, jrVar8, f95Var8, t13Var4);
                        gre.f(jrVar6, f95Var8, modifierF5);
                        iad.a(oc0Var2, ye3Var3, gi0Var2, en7Var5, en7Var6, f95Var8, 0);
                        f95Var8.q(true);
                        f95Var8.q(true);
                    } else {
                        f95Var5.Y();
                    }
                    return kotlin.Unit.INSTANCE;
                }
            }, f95Var2), f95Var, 390);
        } else {
            f95Var = f95Var2;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new e60(oc0Var, b75Var, q75Var, gi0Var, en7Var, en7Var2, i, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x0137  */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:107:0x013e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0140  */
    /* JADX WARN: Code duplicated, block: B:110:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x0146  */
    /* JADX WARN: Code duplicated, block: B:114:0x0171  */
    /* JADX WARN: Code duplicated, block: B:115:0x0174  */
    /* JADX WARN: Code duplicated, block: B:118:0x0182  */
    /* JADX WARN: Code duplicated, block: B:119:0x0185  */
    /* JADX WARN: Code duplicated, block: B:122:0x018f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0191  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:130:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:140:0x021d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0220  */
    /* JADX WARN: Code duplicated, block: B:144:0x0246  */
    /* JADX WARN: Code duplicated, block: B:145:0x024a  */
    /* JADX WARN: Code duplicated, block: B:148:0x025b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0275 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0277  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:154:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x011d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(gi0 gi0Var, en7 en7Var, en7 en7Var2, String str, kotlin.jvm.functions.Function0<Object> b75Var, String str2, double d, boolean z, boolean z2, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, Composer composer, int i, int i2) {
        int i3;
        String str3;
        int i4;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z4;
        f95 f95Var;
        double d2;
        kotlin.jvm.functions.Function2<Object, Object, Object> q75Var2;
        String str4;
        boolean z5;
        c69 c69VarU;
        double d3;
        boolean z6;
        boolean z7;
        xb5 xb5VarC;
        String str5;
        dl7 dl7Var;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objS;
        boolean z11;
        boolean z12;
        Object objS2;
        boolean z13;
        u33 u33Var;
        float f;
        String str6;
        str.getClass();
        b75Var.getClass();
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(-982690006);
        if ((i & 6) == 0) {
            i3 = (f95Var2.i(gi0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= f95Var2.i(en7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= f95Var2.i(en7Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= f95Var2.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= f95Var2.i(b75Var) ? 16384 : 8192;
        }
        int i14 = i2 & 32;
        if (i14 == 0) {
            if ((196608 & i) == 0) {
                str3 = str2;
                i3 |= f95Var2.g(str3) ? 131072 : 65536;
            }
            i4 = i2 & 64;
            if (i4 != 0) {
                if ((1572864 & i) == 0) {
                    if (f95Var2.c(d)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 128;
                if (i6 != 0) {
                    i3 |= 12582912;
                    z3 = z;
                } else {
                    z3 = z;
                    if ((i & 12582912) == 0) {
                        if (f95Var2.h(z3)) {
                            i7 = 8388608;
                        } else {
                            i7 = 4194304;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i3;
                i9 = i2 & 256;
                if (i9 != 0) {
                    i8 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (f95Var2.h(z2)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i8 |= i10;
                }
                i11 = i2 & 512;
                if (i11 != 0) {
                    i8 |= 805306368;
                } else if ((i & 805306368) != 0) {
                    if (f95Var2.i(q75Var)) {
                        i12 = 536870912;
                    } else {
                        i12 = 268435456;
                    }
                    i8 |= i12;
                }
                i13 = i8;
                if ((i13 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (f95Var2.V(i13 & 1, z4)) {
                    if (i14 != 0) {
                        str3 = null;
                    }
                    if (i4 != 0) {
                        d3 = 20.0d;
                    } else {
                        d3 = d;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i9 != 0) {
                        z7 = false;
                    } else {
                        z7 = z2;
                    }
                    if (i11 != 0) {
                        q75Var2 = null;
                    } else {
                        q75Var2 = q75Var;
                    }
                    wb5 wb5VarB = fkc.b(en7Var2, f95Var2);
                    xb5VarC = fkc.c(f95Var2);
                    str5 = str3;
                    dl7Var = dl7.b;
                    Modifier modifierJ = j(doa.l(dl7Var, 44.0f), gi0Var, jk9.a, wb5VarB, !xb5VarC.b());
                    xj5 xj5Var = xj5.b;
                    if ((234881024 & i13) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean zI = z8 | f95Var2.i(xb5VarC);
                    if ((57344 & i13) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | zI;
                    objS = f95Var2.S();
                    aj5 aj5Var = h23.a;
                    if (z10 || objS == aj5Var) {
                        objS = new ua2(z7, xb5VarC, b75Var, 2);
                        f95Var2.o0(objS);
                    }
                    Modifier modifierB = wv1.B(modifierJ, en7Var, xj5Var, z6, wb5VarB, null, (kotlin.jvm.functions.Function0<Object>) objS, f95Var2, 16);
                    z11 = z6;
                    f95Var = f95Var2;
                    if ((i13 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objS2 = f95Var.S();
                    if (!z12 || objS2 == aj5Var) {
                        z13 = false;
                        objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                        f95Var.o0(objS2);
                    } else {
                        z13 = false;
                    }
                    Modifier modifierB2 = hba.b(modifierB, z13, (Function1) objS2);
                    bd7 bd7VarC = sx0.c(aj5.f, z13);
                    int iHashCode = Long.hashCode(f95Var.T);
                    qh8 qh8VarM = f95Var.m();
                    Modifier modifierF = sxe.f(f95Var, modifierB2);
                    b23.r.getClass();
                    u33Var = a23.b;
                    f95Var.i0();
                    if (f95Var.S) {
                        f95Var.l(u33Var);
                    } else {
                        f95Var.r0();
                    }
                    jr jrVar = a23.f;
                    gre.f(jrVar, f95Var, bd7VarC);
                    jr jrVar2 = a23.e;
                    gre.f(jrVar2, f95Var, qh8VarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    jr jrVar3 = a23.g;
                    gre.f(jrVar3, f95Var, numValueOf);
                    t13 t13Var = a23.h;
                    gre.e(f95Var, t13Var);
                    jr jrVar4 = a23.d;
                    gre.f(jrVar4, f95Var, modifierF);
                    if (z11) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    Modifier modifierC = ml3.c(dl7Var, f);
                    bd7 bd7VarC2 = sx0.c(aj5.b, false);
                    int iHashCode2 = Long.hashCode(f95Var.T);
                    qh8 qh8VarM2 = f95Var.m();
                    Modifier modifierF2 = sxe.f(f95Var, modifierC);
                    f95Var.i0();
                    boolean z14 = z7;
                    if (f95Var.S) {
                        f95Var.l(u33Var);
                    } else {
                        f95Var.r0();
                    }
                    gre.f(jrVar, f95Var, bd7VarC2);
                    gre.f(jrVar2, f95Var, qh8VarM2);
                    mg1.n(iHashCode2, f95Var, jrVar3, f95Var, t13Var);
                    gre.f(jrVar4, f95Var, modifierF2);
                    if (q75Var2 != null) {
                        f95Var.e0(-709836355);
                        q75Var2.invoke(f95Var, Integer.valueOf((i13 >> 27) & 14));
                        f95Var.q(false);
                        str6 = str5;
                    } else if (str5 != null) {
                        f95Var.e0(-709770790);
                        str6 = str5;
                        f50.a.a(str6, doa.l(dl7Var, (float) d3), new gt2(gt2.e), null, null, f95Var, ((i13 >> 15) & 14) | 196992, 24);
                        f95Var.q(false);
                    } else {
                        str6 = str5;
                        f95Var.e0(-709668924);
                        f95Var.q(false);
                    }
                    f95Var.q(true);
                    f95Var.q(true);
                    z3 = z11;
                    d2 = d3;
                    str4 = str6;
                    z5 = z14;
                } else {
                    f95Var = f95Var2;
                    f95Var.Y();
                    d2 = d;
                    q75Var2 = q75Var;
                    str4 = str3;
                    z5 = z2;
                }
                c69VarU = f95Var.u();
                if (c69VarU != null) {
                    c69VarU.d = new nu1(gi0Var, en7Var, en7Var2, str, b75Var, str4, d2, z3, z5, q75Var2, i, i2);
                }
            }
            i3 |= 1572864;
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                z3 = z;
            } else {
                z3 = z;
                if ((i & 12582912) == 0) {
                    if (f95Var2.h(z3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            i8 = i3;
            i9 = i2 & 256;
            if (i9 != 0) {
                i8 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (f95Var2.h(z2)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            i11 = i2 & 512;
            if (i11 != 0) {
                i8 |= 805306368;
            } else if ((i & 805306368) != 0) {
                if (f95Var2.i(q75Var)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i8 |= i12;
            }
            i13 = i8;
            if ((i13 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (f95Var2.V(i13 & 1, z4)) {
                if (i14 != 0) {
                    str3 = null;
                }
                if (i4 != 0) {
                    d3 = 20.0d;
                } else {
                    d3 = d;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i9 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i11 != 0) {
                    q75Var2 = null;
                } else {
                    q75Var2 = q75Var;
                }
                wb5 wb5VarB2 = fkc.b(en7Var2, f95Var2);
                xb5VarC = fkc.c(f95Var2);
                str5 = str3;
                dl7Var = dl7.b;
                Modifier modifierJ2 = j(doa.l(dl7Var, 44.0f), gi0Var, jk9.a, wb5VarB2, !xb5VarC.b());
                xj5 xj5Var2 = xj5.b;
                if ((234881024 & i13) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zI2 = z8 | f95Var2.i(xb5VarC);
                if ((57344 & i13) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | zI2;
                objS = f95Var2.S();
                aj5 aj5Var2 = h23.a;
                if (z10) {
                    objS = new ua2(z7, xb5VarC, b75Var, 2);
                    f95Var2.o0(objS);
                } else {
                    objS = new ua2(z7, xb5VarC, b75Var, 2);
                    f95Var2.o0(objS);
                }
                Modifier modifierB3 = wv1.B(modifierJ2, en7Var, xj5Var2, z6, wb5VarB2, null, (kotlin.jvm.functions.Function0<Object>) objS, f95Var2, 16);
                z11 = z6;
                f95Var = f95Var2;
                if ((i13 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objS2 = f95Var.S();
                if (z12) {
                    z13 = false;
                    objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                    f95Var.o0(objS2);
                } else {
                    z13 = false;
                    objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                    f95Var.o0(objS2);
                }
                Modifier modifierB4 = hba.b(modifierB3, z13, (Function1) objS2);
                bd7 bd7VarC3 = sx0.c(aj5.f, z13);
                int iHashCode3 = Long.hashCode(f95Var.T);
                qh8 qh8VarM3 = f95Var.m();
                Modifier modifierF3 = sxe.f(f95Var, modifierB4);
                b23.r.getClass();
                u33Var = a23.b;
                f95Var.i0();
                if (f95Var.S) {
                    f95Var.l(u33Var);
                } else {
                    f95Var.r0();
                }
                jr jrVar5 = a23.f;
                gre.f(jrVar5, f95Var, bd7VarC3);
                jr jrVar6 = a23.e;
                gre.f(jrVar6, f95Var, qh8VarM3);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                jr jrVar7 = a23.g;
                gre.f(jrVar7, f95Var, numValueOf2);
                t13 t13Var2 = a23.h;
                gre.e(f95Var, t13Var2);
                jr jrVar8 = a23.d;
                gre.f(jrVar8, f95Var, modifierF3);
                if (z11) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                Modifier modifierC2 = ml3.c(dl7Var, f);
                bd7 bd7VarC4 = sx0.c(aj5.b, false);
                int iHashCode4 = Long.hashCode(f95Var.T);
                qh8 qh8VarM4 = f95Var.m();
                Modifier modifierF4 = sxe.f(f95Var, modifierC2);
                f95Var.i0();
                boolean z15 = z7;
                if (f95Var.S) {
                    f95Var.l(u33Var);
                } else {
                    f95Var.r0();
                }
                gre.f(jrVar5, f95Var, bd7VarC4);
                gre.f(jrVar6, f95Var, qh8VarM4);
                mg1.n(iHashCode4, f95Var, jrVar7, f95Var, t13Var2);
                gre.f(jrVar8, f95Var, modifierF4);
                if (q75Var2 != null) {
                    f95Var.e0(-709836355);
                    q75Var2.invoke(f95Var, Integer.valueOf((i13 >> 27) & 14));
                    f95Var.q(false);
                    str6 = str5;
                } else if (str5 != null) {
                    f95Var.e0(-709770790);
                    str6 = str5;
                    f50.a.a(str6, doa.l(dl7Var, (float) d3), new gt2(gt2.e), null, null, f95Var, ((i13 >> 15) & 14) | 196992, 24);
                    f95Var.q(false);
                } else {
                    str6 = str5;
                    f95Var.e0(-709668924);
                    f95Var.q(false);
                }
                f95Var.q(true);
                f95Var.q(true);
                z3 = z11;
                d2 = d3;
                str4 = str6;
                z5 = z15;
            } else {
                f95Var = f95Var2;
                f95Var.Y();
                d2 = d;
                q75Var2 = q75Var;
                str4 = str3;
                z5 = z2;
            }
            c69VarU = f95Var.u();
            if (c69VarU != null) {
                c69VarU.d = new nu1(gi0Var, en7Var, en7Var2, str, b75Var, str4, d2, z3, z5, q75Var2, i, i2);
            }
        }
        i3 |= 196608;
        str3 = str2;
        i4 = i2 & 64;
        if (i4 != 0) {
            if ((1572864 & i) == 0) {
                if (f95Var2.c(d)) {
                    i5 = 1048576;
                } else {
                    i5 = 524288;
                }
                i3 |= i5;
            }
            i6 = i2 & 128;
            if (i6 != 0) {
                i3 |= 12582912;
                z3 = z;
            } else {
                z3 = z;
                if ((i & 12582912) == 0) {
                    if (f95Var2.h(z3)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
            }
            i8 = i3;
            i9 = i2 & 256;
            if (i9 != 0) {
                i8 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (f95Var2.h(z2)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i8 |= i10;
            }
            i11 = i2 & 512;
            if (i11 != 0) {
                i8 |= 805306368;
            } else if ((i & 805306368) != 0) {
                if (f95Var2.i(q75Var)) {
                    i12 = 536870912;
                } else {
                    i12 = 268435456;
                }
                i8 |= i12;
            }
            i13 = i8;
            if ((i13 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (f95Var2.V(i13 & 1, z4)) {
                if (i14 != 0) {
                    str3 = null;
                }
                if (i4 != 0) {
                    d3 = 20.0d;
                } else {
                    d3 = d;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i9 != 0) {
                    z7 = false;
                } else {
                    z7 = z2;
                }
                if (i11 != 0) {
                    q75Var2 = null;
                } else {
                    q75Var2 = q75Var;
                }
                wb5 wb5VarB3 = fkc.b(en7Var2, f95Var2);
                xb5VarC = fkc.c(f95Var2);
                str5 = str3;
                dl7Var = dl7.b;
                Modifier modifierJ3 = j(doa.l(dl7Var, 44.0f), gi0Var, jk9.a, wb5VarB3, !xb5VarC.b());
                xj5 xj5Var3 = xj5.b;
                if ((234881024 & i13) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean zI3 = z8 | f95Var2.i(xb5VarC);
                if ((57344 & i13) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | zI3;
                objS = f95Var2.S();
                aj5 aj5Var3 = h23.a;
                if (z10) {
                    objS = new ua2(z7, xb5VarC, b75Var, 2);
                    f95Var2.o0(objS);
                } else {
                    objS = new ua2(z7, xb5VarC, b75Var, 2);
                    f95Var2.o0(objS);
                }
                Modifier modifierB5 = wv1.B(modifierJ3, en7Var, xj5Var3, z6, wb5VarB3, null, (kotlin.jvm.functions.Function0<Object>) objS, f95Var2, 16);
                z11 = z6;
                f95Var = f95Var2;
                if ((i13 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objS2 = f95Var.S();
                if (z12) {
                    z13 = false;
                    objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                    f95Var.o0(objS2);
                } else {
                    z13 = false;
                    objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                    f95Var.o0(objS2);
                }
                Modifier modifierB6 = hba.b(modifierB5, z13, (Function1) objS2);
                bd7 bd7VarC5 = sx0.c(aj5.f, z13);
                int iHashCode5 = Long.hashCode(f95Var.T);
                qh8 qh8VarM5 = f95Var.m();
                Modifier modifierF5 = sxe.f(f95Var, modifierB6);
                b23.r.getClass();
                u33Var = a23.b;
                f95Var.i0();
                if (f95Var.S) {
                    f95Var.l(u33Var);
                } else {
                    f95Var.r0();
                }
                jr jrVar9 = a23.f;
                gre.f(jrVar9, f95Var, bd7VarC5);
                jr jrVar10 = a23.e;
                gre.f(jrVar10, f95Var, qh8VarM5);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                jr jrVar11 = a23.g;
                gre.f(jrVar11, f95Var, numValueOf3);
                t13 t13Var3 = a23.h;
                gre.e(f95Var, t13Var3);
                jr jrVar12 = a23.d;
                gre.f(jrVar12, f95Var, modifierF5);
                if (z11) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                Modifier modifierC3 = ml3.c(dl7Var, f);
                bd7 bd7VarC6 = sx0.c(aj5.b, false);
                int iHashCode6 = Long.hashCode(f95Var.T);
                qh8 qh8VarM6 = f95Var.m();
                Modifier modifierF6 = sxe.f(f95Var, modifierC3);
                f95Var.i0();
                boolean z16 = z7;
                if (f95Var.S) {
                    f95Var.l(u33Var);
                } else {
                    f95Var.r0();
                }
                gre.f(jrVar9, f95Var, bd7VarC6);
                gre.f(jrVar10, f95Var, qh8VarM6);
                mg1.n(iHashCode6, f95Var, jrVar11, f95Var, t13Var3);
                gre.f(jrVar12, f95Var, modifierF6);
                if (q75Var2 != null) {
                    f95Var.e0(-709836355);
                    q75Var2.invoke(f95Var, Integer.valueOf((i13 >> 27) & 14));
                    f95Var.q(false);
                    str6 = str5;
                } else if (str5 != null) {
                    f95Var.e0(-709770790);
                    str6 = str5;
                    f50.a.a(str6, doa.l(dl7Var, (float) d3), new gt2(gt2.e), null, null, f95Var, ((i13 >> 15) & 14) | 196992, 24);
                    f95Var.q(false);
                } else {
                    str6 = str5;
                    f95Var.e0(-709668924);
                    f95Var.q(false);
                }
                f95Var.q(true);
                f95Var.q(true);
                z3 = z11;
                d2 = d3;
                str4 = str6;
                z5 = z16;
            } else {
                f95Var = f95Var2;
                f95Var.Y();
                d2 = d;
                q75Var2 = q75Var;
                str4 = str3;
                z5 = z2;
            }
            c69VarU = f95Var.u();
            if (c69VarU != null) {
                c69VarU.d = new nu1(gi0Var, en7Var, en7Var2, str, b75Var, str4, d2, z3, z5, q75Var2, i, i2);
            }
        }
        i3 |= 1572864;
        i6 = i2 & 128;
        if (i6 != 0) {
            i3 |= 12582912;
            z3 = z;
        } else {
            z3 = z;
            if ((i & 12582912) == 0) {
                if (f95Var2.h(z3)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
        }
        i8 = i3;
        i9 = i2 & 256;
        if (i9 != 0) {
            i8 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (f95Var2.h(z2)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i8 |= i10;
        }
        i11 = i2 & 512;
        if (i11 != 0) {
            i8 |= 805306368;
        } else if ((i & 805306368) != 0) {
            if (f95Var2.i(q75Var)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i8 |= i12;
        }
        i13 = i8;
        if ((i13 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (f95Var2.V(i13 & 1, z4)) {
            if (i14 != 0) {
                str3 = null;
            }
            if (i4 != 0) {
                d3 = 20.0d;
            } else {
                d3 = d;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (i9 != 0) {
                z7 = false;
            } else {
                z7 = z2;
            }
            if (i11 != 0) {
                q75Var2 = null;
            } else {
                q75Var2 = q75Var;
            }
            wb5 wb5VarB4 = fkc.b(en7Var2, f95Var2);
            xb5VarC = fkc.c(f95Var2);
            str5 = str3;
            dl7Var = dl7.b;
            Modifier modifierJ4 = j(doa.l(dl7Var, 44.0f), gi0Var, jk9.a, wb5VarB4, !xb5VarC.b());
            xj5 xj5Var4 = xj5.b;
            if ((234881024 & i13) == 67108864) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean zI4 = z8 | f95Var2.i(xb5VarC);
            if ((57344 & i13) == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | zI4;
            objS = f95Var2.S();
            aj5 aj5Var4 = h23.a;
            if (z10) {
                objS = new ua2(z7, xb5VarC, b75Var, 2);
                f95Var2.o0(objS);
            } else {
                objS = new ua2(z7, xb5VarC, b75Var, 2);
                f95Var2.o0(objS);
            }
            Modifier modifierB7 = wv1.B(modifierJ4, en7Var, xj5Var4, z6, wb5VarB4, null, (kotlin.jvm.functions.Function0<Object>) objS, f95Var2, 16);
            z11 = z6;
            f95Var = f95Var2;
            if ((i13 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            objS2 = f95Var.S();
            if (z12) {
                z13 = false;
                objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                f95Var.o0(objS2);
            } else {
                z13 = false;
                objS2 = new sf2(str, (int) (0 == true ? 1 : 0));
                f95Var.o0(objS2);
            }
            Modifier modifierB8 = hba.b(modifierB7, z13, (Function1) objS2);
            bd7 bd7VarC7 = sx0.c(aj5.f, z13);
            int iHashCode7 = Long.hashCode(f95Var.T);
            qh8 qh8VarM7 = f95Var.m();
            Modifier modifierF7 = sxe.f(f95Var, modifierB8);
            b23.r.getClass();
            u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            jr jrVar13 = a23.f;
            gre.f(jrVar13, f95Var, bd7VarC7);
            jr jrVar14 = a23.e;
            gre.f(jrVar14, f95Var, qh8VarM7);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            jr jrVar15 = a23.g;
            gre.f(jrVar15, f95Var, numValueOf4);
            t13 t13Var4 = a23.h;
            gre.e(f95Var, t13Var4);
            jr jrVar16 = a23.d;
            gre.f(jrVar16, f95Var, modifierF7);
            if (z11) {
                f = 1.0f;
            } else {
                f = 0.5f;
            }
            Modifier modifierC4 = ml3.c(dl7Var, f);
            bd7 bd7VarC8 = sx0.c(aj5.b, false);
            int iHashCode8 = Long.hashCode(f95Var.T);
            qh8 qh8VarM8 = f95Var.m();
            Modifier modifierF8 = sxe.f(f95Var, modifierC4);
            f95Var.i0();
            boolean z17 = z7;
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(jrVar13, f95Var, bd7VarC8);
            gre.f(jrVar14, f95Var, qh8VarM8);
            mg1.n(iHashCode8, f95Var, jrVar15, f95Var, t13Var4);
            gre.f(jrVar16, f95Var, modifierF8);
            if (q75Var2 != null) {
                f95Var.e0(-709836355);
                q75Var2.invoke(f95Var, Integer.valueOf((i13 >> 27) & 14));
                f95Var.q(false);
                str6 = str5;
            } else if (str5 != null) {
                f95Var.e0(-709770790);
                str6 = str5;
                f50.a.a(str6, doa.l(dl7Var, (float) d3), new gt2(gt2.e), null, null, f95Var, ((i13 >> 15) & 14) | 196992, 24);
                f95Var.q(false);
            } else {
                str6 = str5;
                f95Var.e0(-709668924);
                f95Var.q(false);
            }
            f95Var.q(true);
            f95Var.q(true);
            z3 = z11;
            d2 = d3;
            str4 = str6;
            z5 = z17;
        } else {
            f95Var = f95Var2;
            f95Var.Y();
            d2 = d;
            q75Var2 = q75Var;
            str4 = str3;
            z5 = z2;
        }
        c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new nu1(gi0Var, en7Var, en7Var2, str, b75Var, str4, d2, z3, z5, q75Var2, i, i2);
        }
    }

    public static final void e(boolean z, Composer composer, int i) {
        f95 f95Var = (f95) composer;
        f95Var.g0(2082047948);
        int i2 = (f95Var.h(z) ? 4 : 2) | i;
        if (f95Var.V(i2 & 1, (i2 & 3) != 2)) {
            Modifier modifierL = doa.l(dl7.b, 20.0f);
            boolean z2 = (i2 & 14) == 4;
            Object objS = f95Var.S();
            if (z2 || objS == h23.a) {
                objS = new zr1(z, 10);
                f95Var.o0(objS);
            }
            sx0.a(kde.d(modifierL, (Function1) objS), f95Var, 0);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new qf2(z, i);
        }
    }

    public static jv4 f(ne8 ne8Var, xv4 xv4Var, String str, m59 m59Var, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            m59Var = null;
        }
        return new jv4(ne8Var, xv4Var, str, m59Var);
    }

    public static uwa g(w11 w11Var, xv4 xv4Var) {
        return new uwa(w11Var, xv4Var, null);
    }

    public static final void h(i80 i80Var, Composer composer, int i) {
        f95 f95Var;
        b9a b9aVar;
        hz5 hz5Var = i80Var.d;
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(-1471293163);
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? f95Var2.g(i80Var) : f95Var2.i(i80Var) ? 4 : 2) : i;
        if (f95Var2.V(i2 & 1, (i2 & 3) != 2)) {
            yw2 yw2Var = i80Var.a;
            eo4 eo4Var = i80Var.c;
            LinkedHashMap linkedHashMap = yw2Var.b;
            tv2 tv2VarC = ((hy2) bb7.h("indicator_fill", linkedHashMap)).c();
            tv2VarC.getClass();
            xre xreVarE = ((hy2) bb7.h("progress", linkedHashMap)).e();
            xreVarE.getClass();
            hy2 hy2Var = (hy2) linkedHashMap.get("spacing");
            Double dH = hy2Var != null ? hy2Var.h() : null;
            en7 en7Var = (en7) hz5Var.d.a.get("segment-slide");
            Display display = ((View) f95Var2.k(AndroidCompositionLocals_androidKt.f)).getDisplay();
            float refreshRate = display != null ? display.getRefreshRate() : 60.0f;
            boolean zG = f95Var2.g(en7Var);
            Object objS = f95Var2.S();
            aj5 aj5Var = h23.a;
            if (zG || objS == aj5Var) {
                objS = new b9a(en7Var);
                f95Var2.o0(objS);
            }
            final b9a b9aVar2 = (b9a) objS;
            final boolean zE = e3f.e(f95Var2);
            Double dC = xreVarE.c(eo4Var);
            double dDoubleValue = dC != null ? dC.doubleValue() : 0.0d;
            boolean zI = f95Var2.i(b9aVar2) | f95Var2.d(refreshRate) | f95Var2.h(zE) | f95Var2.c(dDoubleValue);
            Object objS2 = f95Var2.S();
            if (zI || objS2 == aj5Var) {
                final double d = dDoubleValue;
                final float f = refreshRate;
                objS2 = new kotlin.jvm.functions.Function0<Object>() { // from class: d9a
                    @Override // defpackage.b75
                    public final Object invoke() {
                        double d2 = 1.0d / ((double) f);
                        b9a b9aVar3 = b9aVar2;
                        b9aVar3.d = d2;
                        b9aVar3.c = zE;
                        double d3 = b9aVar3.k;
                        double d4 = d;
                        if (d3 != d4) {
                            b9aVar3.k = d4;
                            b9aVar3.b();
                        }
                        return kotlin.Unit.INSTANCE;
                    }
                };
                b9aVar = b9aVar2;
                f95Var2.o0(objS2);
            } else {
                b9aVar = b9aVar2;
            }
            jee.i((kotlin.jvm.functions.Function0<Object>) objS2, f95Var2);
            boolean zI2 = f95Var2.i(b9aVar);
            Object objS3 = f95Var2.S();
            if (zI2 || objS3 == aj5Var) {
                objS3 = new c2a(b9aVar, 2);
                f95Var2.o0(objS3);
            }
            jee.c(b9aVar, (Function1) objS3, f95Var2);
            final float fC = ((jz3) f95Var2.k(w33.h)).c();
            long jA = zb5.a(tv2VarC.a, ((gt2) f95Var2.k(zb5.a)).a);
            float fDoubleValue = (float) (dH != null ? dH.doubleValue() : 0.0d);
            Modifier modifier = i80Var.f;
            en7 en7Var2 = t4b.a;
            final b9a b9aVar3 = b9aVar;
            f95Var = f95Var2;
            Modifier modifierE = modifier.e(t4b.d(i80Var.b, eo4Var, hz5Var.c, null, null, null, null, null, f95Var, 805306368, 504));
            boolean zI3 = f95Var.i(b9aVar3) | f95Var.d(fC) | f95Var.f(jA);
            Object objS4 = f95Var.S();
            if (zI3 || objS4 == aj5Var) {
                objS4 = new zd2(b9aVar3, fC, jA, 2);
                f95Var.o0(objS4);
            }
            Modifier modifierC = kde.c(modifierE, (Function1) objS4);
            sk9 sk9VarA = rk9.a(new i30(fDoubleValue, true, new in3(14)), aj5.z1, f95Var, 48);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF = sxe.f(f95Var, modifierC);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(a23.f, f95Var, sk9VarA);
            gre.f(a23.e, f95Var, qh8VarM);
            gre.f(a23.g, f95Var, Integer.valueOf(iHashCode));
            gre.e(f95Var, a23.h);
            gre.f(a23.d, f95Var, modifierF);
            f95Var.e0(428576622);
            final int i3 = 0;
            for (yw2 yw2Var2 : yw2Var.e) {
                int i4 = i3 + 1;
                String str = yw2Var2.a;
                m7f m7fVar = e80.b;
                Modifier oh6Var = (x16.d(str, "spacer") || yw2Var2.d.j) ? new oh6(1.0f, true) : dl7.b;
                boolean zI4 = f95Var.i(b9aVar3) | f95Var.e(i3) | f95Var.d(fC);
                Object objS5 = f95Var.S();
                if (zI4 || objS5 == aj5Var) {
                    objS5 = new Function1() { // from class: e9a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            hg6 hg6Var = (hg6) obj;
                            hg6Var.getClass();
                            long jH = bge.h(hg6Var);
                            long jL = hg6Var.l();
                            int i5 = (int) (jH >> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat(i5);
                            float f2 = fC;
                            int i6 = (int) (jH & 4294967295L);
                            q69 q69Var = new q69(fIntBitsToFloat / f2, Float.intBitsToFloat(i6) / f2, (Float.intBitsToFloat(i5) + ((int) (jL >> 32))) / f2, (Float.intBitsToFloat(i6) + ((int) (jL & 4294967295L))) / f2);
                            b9a b9aVar4 = b9aVar3;
                            b9aVar4.getClass();
                            LinkedHashMap linkedHashMap2 = b9aVar4.j;
                            int i7 = i3;
                            if (!x16.d(linkedHashMap2.get(Integer.valueOf(i7)), q69Var)) {
                                linkedHashMap2.put(Integer.valueOf(i7), q69Var);
                                b9aVar4.b();
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    f95Var.o0(objS5);
                }
                ez5.f(yw2Var2, cpe.c(oh6Var, (Function1) objS5), null, f95Var, 0, 4);
                i3 = i4;
            }
            f95Var.q(false);
            f95Var.q(true);
        } else {
            f95Var = f95Var2;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new bd5(i80Var, i, 21);
        }
    }

    public static final void i(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    x7b.u(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    a5f.b(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else {
                    zq9.b();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static final Modifier j(Modifier modifier, gi0 gi0Var, bja bjaVar, wb5 wb5Var, boolean z) {
        modifier.getClass();
        bjaVar.getClass();
        iob iobVar = (iob) ((LinkedHashMap) gi0Var.h).get("buttonCircleMedia");
        if (iobVar == null) {
            return ope.a(fzc.d(modifier, gt2.c(0.35f, gt2.b), bjaVar), bjaVar);
        }
        return ope.a(aj5.n(modifier, iobVar, gi0Var, bjaVar.equals(jk9.a) ? xj5.b : new ek5(22.0d, 22.0d, 22.0d, 22.0d), null, gt2.e, wb5Var, z), bjaVar);
    }

    public static /* synthetic */ Modifier k(Modifier modifier, gi0 gi0Var, bja bjaVar, wb5 wb5Var, int i) {
        if ((i & 4) != 0) {
            wb5Var = null;
        }
        return j(modifier, gi0Var, bjaVar, wb5Var, true);
    }
}
