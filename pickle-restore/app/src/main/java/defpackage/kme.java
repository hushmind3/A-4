package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kme {
    public static final void a(na2 na2Var, bn bnVar, androidx.compose.animation.core.FiniteAnimationSpec uw4Var, gi0 gi0Var, Composer composer, int i) {
        boolean z;
        boolean z2;
        gi0 gi0Var2 = gi0Var;
        f95 f95Var = (f95) composer;
        f95Var.g0(-303248709);
        int i2 = i | (f95Var.g(na2Var) ? 4 : 2) | (f95Var.g(bnVar) ? 32 : 16) | (f95Var.g(uw4Var) ? 256 : 128) | (f95Var.i(gi0Var2) ? 2048 : 1024);
        if (f95Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            dl7 dl7Var = dl7.b;
            Modifier modifierD = doa.d(dl7Var, 1.0f);
            sk9 sk9VarA = rk9.a(new i30(8.8f, true, new in3(14)), aj5.A1, f95Var, 54);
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
            jr jrVar = a23.f;
            gre.f(jrVar, f95Var, sk9VarA);
            jr jrVar2 = a23.e;
            gre.f(jrVar2, f95Var, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar3 = a23.g;
            gre.f(jrVar3, f95Var, numValueOf);
            t13 t13Var = a23.h;
            gre.e(f95Var, t13Var);
            jr jrVar4 = a23.d;
            gre.f(jrVar4, f95Var, modifierF);
            if (na2Var.b) {
                f95Var.e0(-1913087576);
                if (1.0f <= 0.0d) {
                    eu5.a("invalid weight; must be greater than zero");
                }
                wde.a(f95Var, new oh6(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                int i3 = i2 & 14;
                int i4 = i2 >> 3;
                int i5 = i3 | (i4 & 112);
                int i6 = i4 & 896;
                h(na2Var, uw4Var, gi0Var2, f95Var, i5 | i6);
                Modifier modifierL = doa.l(dl7Var, 20.6f);
                bd7 bd7VarC = sx0.c(aj5.b, false);
                int iHashCode2 = Long.hashCode(f95Var.T);
                qh8 qh8VarM2 = f95Var.m();
                Modifier modifierF2 = sxe.f(f95Var, modifierL);
                f95Var.i0();
                if (f95Var.S) {
                    f95Var.l(u33Var);
                } else {
                    f95Var.r0();
                }
                gre.f(jrVar, f95Var, bd7VarC);
                gre.f(jrVar2, f95Var, qh8VarM2);
                mg1.n(iHashCode2, f95Var, jrVar3, f95Var, t13Var);
                gre.f(jrVar4, f95Var, modifierF2);
                if (na2Var.f) {
                    z2 = false;
                    f95Var.e0(-1225263006);
                    f95Var.q(false);
                } else {
                    f95Var.e0(-1225560916);
                    z2 = false;
                    hyc.c(20.6d, bnVar != null ? new ek0(bnVar) : null, gi0Var, 0.1d, null, null, f95Var, i6 | 3078, 48);
                    gi0Var2 = gi0Var;
                    f95Var.q(false);
                }
                f95Var.q(true);
                f95Var.q(z2);
                z = true;
            } else {
                f95Var.e0(-1912560421);
                int i7 = i2 & 14;
                int i8 = i2 >> 3;
                h(na2Var, uw4Var, gi0Var2, f95Var, (i8 & 896) | i7 | (i8 & 112));
                if (1.0f <= 0.0d) {
                    eu5.a("invalid weight; must be greater than zero");
                }
                z = true;
                wde.a(f95Var, new oh6(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                f95Var.q(false);
            }
            f95Var.q(z);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new gg(na2Var, bnVar, uw4Var, gi0Var2, i, 8);
        }
    }

    public static final void b(j61 j61Var, gi0 gi0Var, double d, Composer composer, int i) {
        int i2;
        gi0 gi0Var2;
        double d2;
        f95 f95Var = (f95) composer;
        f95Var.g0(1593822161);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? f95Var.g(j61Var) : f95Var.i(j61Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= f95Var.i(gi0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= f95Var.c(d) ? 256 : 128;
        }
        int i3 = 0;
        if (!f95Var.V(i2 & 1, (i2 & 147) != 146)) {
            gi0Var2 = gi0Var;
            d2 = d;
            f95Var.Y();
        } else if (j61Var instanceof i61) {
            f95Var.e0(692706861);
            boolean z = ((fy5) f95Var.k(iz5.a)).d;
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = f95Var.h(z);
            Object objS = f95Var.S();
            if (zH || objS == h23.a) {
                objS = new la2(z, null, i3);
                f95Var.o0(objS);
            }
            int i4 = i2 << 3;
            gi0Var2 = gi0Var;
            d2 = d;
            d(Math.max(0, (int) ((((Number) tce.c(lValueOf, boolValueOf, (kotlin.jvm.functions.Function2<Object, Object, Object>) objS, f95Var, 0).getValue()).longValue() - ((i61) j61Var).a) / 1000.0d)), true, gi0Var2, d2, f95Var, (i4 & 896) | 48 | (i4 & 7168));
            f95Var.q(false);
        } else {
            gi0Var2 = gi0Var;
            d2 = d;
            if (!(j61Var instanceof h61)) {
                throw qz3.n(f95Var, -1640223991, false);
            }
            f95Var.e0(-1640201398);
            int i5 = i2 << 3;
            d(((h61) j61Var).a, false, gi0Var2, d2, f95Var, (i5 & 896) | 48 | (i5 & 7168));
            f95Var.q(false);
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ja2(j61Var, gi0Var2, d2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0102  */
    public static final void c(final u5b u5bVar, final ea2 ea2Var, final sh5 sh5Var, final bn bnVar, final double d, final gi0 gi0Var, final double d2, final k21 k21Var, en7 en7Var, final kotlin.jvm.functions.Function0<Object> b75Var, kotlin.jvm.functions.Function0<Object> b75Var2, Composer composer, final int i) {
        f95 f95Var;
        final kotlin.jvm.functions.Function0<Object> b75Var3;
        String str;
        String str2;
        androidx.compose.animation.core.FiniteAnimationSpec uw4VarA;
        boolean z;
        boolean z2;
        ea2 ea2Var2;
        j71 j71Var;
        f95 f95Var2;
        gi0 gi0Var2;
        Double d3;
        jn7 jn7Var;
        u5bVar.getClass();
        b75Var.getClass();
        b75Var2.getClass();
        f95 f95Var3 = (f95) composer;
        f95Var3.g0(-1458844819);
        int i2 = i | (f95Var3.i(u5bVar) ? 4 : 2) | (f95Var3.i(ea2Var) ? 32 : 16) | (f95Var3.e(sh5Var.ordinal()) ? 256 : 128) | (f95Var3.g(bnVar) ? 2048 : 1024) | (f95Var3.c(d) ? 16384 : 8192) | (f95Var3.i(gi0Var) ? 131072 : 65536) | (f95Var3.c(d2) ? 1048576 : 524288) | (f95Var3.i(k21Var) ? 8388608 : 4194304) | (f95Var3.i(en7Var) ? 67108864 : 33554432) | (f95Var3.i(b75Var) ? 536870912 : 268435456);
        int i3 = f95Var3.i(b75Var2) ? 4 : 2;
        if (f95Var3.V(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            long jB = c52.B(gi0Var, "textPrimary", gt2.b, rdc.a());
            long jB2 = c52.B(gi0Var, "chatBubbleIncoming", xqe.d(4294243572L), rdc.a());
            if (ea2Var != null) {
                str = ea2Var.b;
            } else {
                v89 v89Var = n52.a;
                str = n52.b(u5bVar.b).b;
            }
            if (ea2Var != null) {
                str2 = ea2Var.c;
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = " ";
                }
            } else {
                str2 = " ";
            }
            String str3 = str2;
            en7 en7Var2 = (en7) k21Var.a.get("chat-bubble-in");
            if (en7Var2 == null || (jn7Var = (jn7) en7Var2.b.get("main")) == null) {
                uw4VarA = x62.a.a();
            } else {
                androidx.compose.animation.core.CubicBezierEasing mh3Var = fm7.a;
                uw4VarA = fm7.b(jn7Var, null, 3);
            }
            float fA = (float) ri2.a(d);
            dl7 dl7Var = dl7.b;
            Modifier modifierA = ope.a(doa.p(dl7Var, fA), jk9.b(22.0f));
            rl5 rl5Var = hxe.a;
            Modifier modifierD = fzc.d(modifierA, jB2, rl5Var);
            ek5 ek5Var = new ek5(22.0d, 22.0d, 22.0d, 22.0d);
            String str4 = str;
            j61 h61Var = null;
            fy1 fy1VarZ = wv1.z(gi0Var, jB2, null, false, 6);
            int i4 = (i2 >> 21) & 112;
            int i5 = fy1.d;
            Modifier modifierB = wv1.B(modifierD, en7Var, ek5Var, false, null, fy1VarZ, b75Var, f95Var3, 12);
            boolean zG = f95Var3.g(str4);
            Object objS = f95Var3.S();
            if (zG || objS == h23.a) {
                objS = new ty(str4, 26);
                f95Var3.o0(objS);
            }
            Modifier modifierL = tpe.l(hba.b(modifierB, false, (Function1) objS), 4.0f);
            i30 i30Var = new i30(2.0f, true, new in3(14));
            jr0 jr0Var = aj5.B1;
            yt2 yt2VarA = xt2.a(i30Var, jr0Var, f95Var3, 6);
            int iHashCode = Long.hashCode(f95Var3.T);
            qh8 qh8VarM = f95Var3.m();
            Modifier modifierF = sxe.f(f95Var3, modifierL);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var);
            } else {
                f95Var3.r0();
            }
            jr jrVar = a23.f;
            gre.f(jrVar, f95Var3, yt2VarA);
            jr jrVar2 = a23.e;
            gre.f(jrVar2, f95Var3, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar3 = a23.g;
            gre.f(jrVar3, f95Var3, numValueOf);
            t13 t13Var = a23.h;
            gre.e(f95Var3, t13Var);
            androidx.compose.animation.core.FiniteAnimationSpec uw4Var = uw4VarA;
            jr jrVar4 = a23.d;
            gre.f(jrVar4, f95Var3, modifierF);
            Modifier modifierL2 = tpe.l(doa.d(dl7Var, 1.0f), 8.0f);
            kr0 kr0Var = aj5.z1;
            sk9 sk9VarA = rk9.a(new i30(8.0f, true, new in3(14)), kr0Var, f95Var3, 54);
            int iHashCode2 = Long.hashCode(f95Var3.T);
            qh8 qh8VarM2 = f95Var3.m();
            Modifier modifierF2 = sxe.f(f95Var3, modifierL2);
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var);
            } else {
                f95Var3.r0();
            }
            gre.f(jrVar, f95Var3, sk9VarA);
            gre.f(jrVar2, f95Var3, qh8VarM2);
            mg1.n(iHashCode2, f95Var3, jrVar3, f95Var3, t13Var);
            gre.f(jrVar4, f95Var3, modifierF2);
            oh6 oh6Var = new oh6(1.0f, true);
            sk9 sk9VarA2 = rk9.a(new i30(10.0f, true, new in3(14)), kr0Var, f95Var3, 54);
            int iHashCode3 = Long.hashCode(f95Var3.T);
            qh8 qh8VarM3 = f95Var3.m();
            Modifier modifierF3 = sxe.f(f95Var3, oh6Var);
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var);
            } else {
                f95Var3.r0();
            }
            gre.f(jrVar, f95Var3, sk9VarA2);
            gre.f(jrVar2, f95Var3, qh8VarM3);
            mg1.n(iHashCode3, f95Var3, jrVar3, f95Var3, t13Var);
            gre.f(jrVar4, f95Var3, modifierF3);
            Modifier modifierD2 = fzc.d(ope.a(doa.l(dl7Var, 38.0f), jk9.b(12.0f)), gt2.c(0.05f, jB), rl5Var);
            bd7 bd7VarC = sx0.c(aj5.f, false);
            int iHashCode4 = Long.hashCode(f95Var3.T);
            qh8 qh8VarM4 = f95Var3.m();
            Modifier modifierF4 = sxe.f(f95Var3, modifierD2);
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var);
            } else {
                f95Var3.r0();
            }
            gre.f(jrVar, f95Var3, bd7VarC);
            gre.f(jrVar2, f95Var3, qh8VarM4);
            mg1.n(iHashCode4, f95Var3, jrVar3, f95Var3, t13Var);
            gre.f(jrVar4, f95Var3, modifierF4);
            int i6 = 14;
            f50.a.a("chat-call-card-icon-phone", doa.l(dl7Var, 18.0f), new gt2(jB), null, null, f95Var3, 196662, 24);
            f95Var3.q(true);
            yt2 yt2VarA2 = xt2.a(new i30(3.0f, true, new in3(i6)), jr0Var, f95Var3, 6);
            int iHashCode5 = Long.hashCode(f95Var3.T);
            qh8 qh8VarM5 = f95Var3.m();
            Modifier modifierF5 = sxe.f(f95Var3, dl7Var);
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var);
            } else {
                f95Var3.r0();
            }
            gre.f(jrVar, f95Var3, yt2VarA2);
            gre.f(jrVar2, f95Var3, qh8VarM5);
            mg1.n(iHashCode5, f95Var3, jrVar3, f95Var3, t13Var);
            gre.f(jrVar4, f95Var3, modifierF5);
            gkb.d(str4, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, c52.D(15.0d * d2, m35.c, jB, d2 * 19.5d, f95Var3, 48, 0), f95Var3, 0, 24960, 110590);
            gkb.d(str3, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, c52.D(12.0d * d2, null, gt2.c(0.5f, jB), 0.0d, f95Var3, 0, 10), f95Var3, 0, 24960, 110590);
            f95Var3.q(true);
            f95Var3.q(true);
            if (ea2Var == null || (d3 = ea2Var.f) == null) {
                z = false;
            } else {
                double dDoubleValue = d3.doubleValue();
                if (ea2Var.d) {
                    h61Var = new i61(dDoubleValue);
                } else {
                    Double d4 = ea2Var.h;
                    if (d4 != null) {
                        z = false;
                        h61Var = new h61(Math.max(0, (int) ((d4.doubleValue() - dDoubleValue) / 1000.0d)));
                    }
                }
                z = false;
            }
            if (ea2Var == null || !ea2Var.d || ea2Var.e) {
                boolean z3 = z;
                en7Var = en7Var;
                b75Var3 = b75Var2;
                z2 = true;
                if (h61Var != null) {
                    f95Var3.e0(-501514084);
                    Modifier modifierP = tpe.p(dl7Var, 0.0f, 0.0f, 8.0f, 0.0f, 11);
                    bd7 bd7VarC2 = sx0.c(aj5.b, z3);
                    int iHashCode6 = Long.hashCode(f95Var3.T);
                    qh8 qh8VarM6 = f95Var3.m();
                    Modifier modifierF6 = sxe.f(f95Var3, modifierP);
                    f95Var3.i0();
                    if (f95Var3.S) {
                        f95Var3.l(u33Var);
                    } else {
                        f95Var3.r0();
                    }
                    gre.f(jrVar, f95Var3, bd7VarC2);
                    gre.f(jrVar2, f95Var3, qh8VarM6);
                    mg1.n(iHashCode6, f95Var3, jrVar3, f95Var3, t13Var);
                    gre.f(jrVar4, f95Var3, modifierF6);
                    b(h61Var, gi0Var, d2, f95Var3, (i2 >> 12) & 1008);
                    f95Var = f95Var3;
                    f95Var.q(true);
                    f95Var.q(false);
                } else {
                    f95Var = f95Var3;
                    f95Var.e0(-501372817);
                    f95Var.q(z3);
                }
            } else {
                f95Var3.e0(-501900406);
                z2 = true;
                sk9 sk9VarA3 = rk9.a(new i30(10.0f, true, new in3(i6)), kr0Var, f95Var3, 54);
                int iHashCode7 = Long.hashCode(f95Var3.T);
                qh8 qh8VarM7 = f95Var3.m();
                Modifier modifierF7 = sxe.f(f95Var3, dl7Var);
                f95Var3.i0();
                if (f95Var3.S) {
                    f95Var3.l(u33Var);
                } else {
                    f95Var3.r0();
                }
                gre.f(jrVar, f95Var3, sk9VarA3);
                gre.f(jrVar2, f95Var3, qh8VarM7);
                mg1.n(iHashCode7, f95Var3, jrVar3, f95Var3, t13Var);
                gre.f(jrVar4, f95Var3, modifierF7);
                if (h61Var != null) {
                    f95Var3.e0(-869933641);
                    f95Var2 = f95Var3;
                    b(h61Var, gi0Var, d2, f95Var2, (i2 >> 12) & 1008);
                    gi0Var2 = gi0Var;
                } else {
                    f95Var2 = f95Var3;
                    gi0Var2 = gi0Var;
                    f95Var2.e0(-1198105458);
                }
                f95Var2.q(z);
                b75Var3 = b75Var2;
                e(gi0Var2, en7Var, b75Var3, f95Var2, ((i2 >> 15) & 14) | i4 | ((i3 << 6) & 896));
                f95Var2.q(true);
                f95Var2.q(z);
                f95Var = f95Var2;
            }
            f95Var.q(z2);
            jz3 jz3Var = (jz3) f95Var.k(w33.h);
            int iZ0 = (jz3Var.z0((float) ri2.a(d)) - (jz3Var.z0(4.0f) * 2)) - (jz3Var.z0(14.0f) * 2);
            j71 h71Var = i71.a;
            g71 g71Var = g71.a;
            if (ea2Var == null) {
                switch (ma2.a[sh5Var.ordinal()]) {
                    case -1:
                    case 5:
                    case 6:
                    case 7:
                        ea2Var2 = ea2Var;
                        j71Var = h71Var;
                        break;
                    case 0:
                    default:
                        d21.g();
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        ea2Var2 = ea2Var;
                        j71Var = g71Var;
                        break;
                }
                return;
            }
            ea2Var2 = ea2Var;
            if (ea2Var2.g != null) {
                j71Var = g71Var;
            } else {
                if (!ea2Var2.d) {
                    h71Var = new h71(ea2Var2.i);
                }
                j71Var = h71Var;
            }
            f(ea2Var2, j71Var, bnVar, uw4Var, gi0Var, k21Var, iZ0, d2, f95Var, ((i2 >> 3) & 58254) | ((i2 >> 6) & 458752) | (29360128 & (i2 << 3)));
            f95Var.q(z2);
        } else {
            en7Var = en7Var;
            f95Var = f95Var3;
            b75Var3 = b75Var2;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            final en7 en7Var3 = en7Var;
            c69VarU.d = new kotlin.jvm.functions.Function2<Object, Object, Object>(ea2Var, sh5Var, bnVar, d, gi0Var, d2, k21Var, en7Var3, b75Var, b75Var3, i) { // from class: ga2
                public final /* synthetic */ k21 X;
                public final /* synthetic */ en7 Y;
                public final /* synthetic */ kotlin.jvm.functions.Function0<Object> Z;
                public final /* synthetic */ ea2 b;
                public final /* synthetic */ sh5 c;
                public final /* synthetic */ bn d;
                public final /* synthetic */ double e;
                public final /* synthetic */ gi0 f;
                public final /* synthetic */ double g;
                public final /* synthetic */ kotlin.jvm.functions.Function0<Object> y1;

                @Override // defpackage.q75
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC = j6f.c(65);
                    kme.c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.X, this.Y, this.Z, this.y1, (Composer) obj, iC);
                    return kotlin.Unit.INSTANCE;
                }
            };
        }
    }

    public static final void d(final int i, final boolean z, final gi0 gi0Var, final double d, Composer composer, final int i2) {
        int i3;
        long jB;
        f95 f95Var = (f95) composer;
        f95Var.g0(-1549403967);
        if ((i2 & 6) == 0) {
            i3 = (f95Var.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= f95Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= f95Var.i(gi0Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= f95Var.c(d) ? 2048 : 1024;
        }
        if (f95Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            if (z) {
                jB = c52.B(gi0Var, "accentBlue", xqe.d(4282882031L), rdc.a());
            } else {
                androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
                jB = rdc.b(xqe.d(4288980132L), xqe.d(4287731619L));
            }
            sk9 sk9VarA = rk9.a(new i30(4.0f, true, new in3(14)), aj5.z1, f95Var, 54);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            dl7 dl7Var = dl7.b;
            Modifier modifierF = sxe.f(f95Var, dl7Var);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            jr jrVar = a23.f;
            gre.f(jrVar, f95Var, sk9VarA);
            jr jrVar2 = a23.e;
            gre.f(jrVar2, f95Var, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar3 = a23.g;
            gre.f(jrVar3, f95Var, numValueOf);
            t13 t13Var = a23.h;
            gre.e(f95Var, t13Var);
            jr jrVar4 = a23.d;
            gre.f(jrVar4, f95Var, modifierF);
            Modifier modifierL = doa.l(dl7Var, 20.0f);
            bd7 bd7VarC = sx0.c(aj5.f, false);
            int iHashCode2 = Long.hashCode(f95Var.T);
            qh8 qh8VarM2 = f95Var.m();
            Modifier modifierF2 = sxe.f(f95Var, modifierL);
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(jrVar, f95Var, bd7VarC);
            gre.f(jrVar2, f95Var, qh8VarM2);
            mg1.n(iHashCode2, f95Var, jrVar3, f95Var, t13Var);
            gre.f(jrVar4, f95Var, modifierF2);
            f50.a.a("chat-call-card-icon-audio-lines", doa.l(dl7Var, 16.0f), new gt2(jB), null, null, f95Var, 196662, 24);
            f95Var.q(true);
            gkb.d(koe.h(i), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, mlb.a(c52.D(d * 15.0d, null, jB, 19.5d * d, f95Var, 0, 2), 0L, 0L, null, null, "tnum", 0L, 0, 0L, null, null, 16777151), f95Var, 0, 27648, 106494);
            f95Var = f95Var;
            f95Var.q(true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new kotlin.jvm.functions.Function2<Object, Object, Object>() { // from class: fa2
                @Override // defpackage.q75
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    kme.d(i, z, gi0Var, d, (Composer) obj, j6f.c(i2 | 1));
                    return kotlin.Unit.INSTANCE;
                }
            };
        }
    }

    public static final void e(gi0 gi0Var, en7 en7Var, kotlin.jvm.functions.Function0<Object> b75Var, Composer composer, int i) {
        int i2;
        en7 en7Var2;
        kotlin.jvm.functions.Function0<Object> b75Var2;
        f95 f95Var = (f95) composer;
        f95Var.g0(1327823363);
        if ((i & 6) == 0) {
            i2 = (f95Var.i(gi0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            en7Var2 = en7Var;
            i2 |= f95Var.i(en7Var2) ? 32 : 16;
        } else {
            en7Var2 = en7Var;
        }
        if ((i & 384) == 0) {
            b75Var2 = b75Var;
            i2 |= f95Var.i(b75Var2) ? 256 : 128;
        } else {
            b75Var2 = b75Var;
        }
        if (f95Var.V(i2 & 1, (i2 & 147) != 146)) {
            String strA = vv5.t.a();
            dl7 dl7Var = dl7.b;
            Modifier modifierD = fzc.d(ope.a(wv1.B(doa.l(dl7Var, 32.0f), en7Var2, xj5.b, false, null, null, b75Var2, f95Var, 28), jk9.a), c52.B(gi0Var, "surfaceScreen", gt2.e, rdc.a()), hxe.a);
            boolean zG = f95Var.g(strA);
            Object objS = f95Var.S();
            if (zG || objS == h23.a) {
                f95Var = f95Var;
                f95Var = f95Var;
                objS = new ty(strA, 25);
                f95Var.o0(objS);
            }
            f95Var = f95Var;
            Modifier modifierB = hba.b(modifierD, false, (Function1) objS);
            bd7 bd7VarC = sx0.c(aj5.f, false);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF = sxe.f(f95Var, modifierB);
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
            f50 f50Var = f50.a;
            Modifier modifierL = doa.l(dl7Var, 18.0f);
            androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
            f50Var.a("phone-call-icon-end", modifierL, new gt2(c52.B(gi0Var, "accentCallEnd", rdc.b(xqe.d(4293793559L), xqe.d(4294536814L)), rdc.a())), null, null, f95Var, 196662, 24);
            f95Var.q(true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new xg(gi0Var, en7Var, b75Var, i, 7);
        }
    }

    public static final void f(final ea2 ea2Var, final j71 j71Var, final bn bnVar, final androidx.compose.animation.core.FiniteAnimationSpec uw4Var, final gi0 gi0Var, final k21 k21Var, final int i, final double d, Composer composer, final int i2) {
        int i3;
        final double d2;
        f95 f95Var;
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(281536779);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? f95Var2.g(ea2Var) : f95Var2.i(ea2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? f95Var2.g(j71Var) : f95Var2.i(j71Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? f95Var2.g(bnVar) : f95Var2.i(bnVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? f95Var2.g(uw4Var) : f95Var2.i(uw4Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= f95Var2.i(gi0Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= f95Var2.i(k21Var) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= f95Var2.e(i) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            d2 = d;
            i3 |= f95Var2.c(d2) ? 8388608 : 4194304;
        } else {
            d2 = d;
        }
        int i4 = i3;
        if (f95Var2.V(i4 & 1, (4793491 & i4) != 4793490)) {
            en7 en7Var = (en7) k21Var.a.get("chat-card-answer");
            Map map = en7Var != null ? en7Var.b : null;
            jn7 jn7Var = map != null ? (jn7) map.get("morph") : null;
            jn7 jn7Var2 = map != null ? (jn7) map.get("content") : null;
            Modifier modifierD = fzc.d(ope.a(doa.d(dl7.b, 1.0f), jk9.b(20.0f)), c52.B(gi0Var, "surfaceScreen", gt2.e, rdc.a()), hxe.a);
            boolean zI = f95Var2.i(jn7Var) | f95Var2.i(jn7Var2);
            Object objS = f95Var2.S();
            if (zI || objS == h23.a) {
                objS = new lx1(7, jn7Var, jn7Var2);
                f95Var2.o0(objS);
            }
            f95Var = f95Var2;
            ml3.b(j71Var, modifierD, (Function1) objS, aj5.Y, "phone-call-window", null, i5e.g(19917155, new kotlin.jvm.functions.Function4<Object, Object, Object, Object, Object>() { // from class: ha2
                @Override // defpackage.s75
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    j71 j71Var2 = (j71) obj2;
                    Composer composer2 = (Composer) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((ss) obj).getClass();
                    j71Var2.getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= (iIntValue & 64) == 0 ? ((f95) composer2).g(j71Var2) : ((f95) composer2).i(j71Var2) ? 32 : 16;
                    }
                    f95 f95Var3 = (f95) composer2;
                    if (f95Var3.V(iIntValue & 1, (iIntValue & 145) != 144)) {
                        ea2 ea2Var2 = ea2Var;
                        int i5 = i;
                        double d3 = d2;
                        if (ea2Var2 == null) {
                            f95Var3.e0(646517842);
                            wde.a(f95Var3, doa.f(doa.d(dl7.b, 1.0f), (float) kme.t(j71Var2, i5, d3, f95Var3, (iIntValue >> 3) & 14)));
                            f95Var3.q(false);
                        } else {
                            f95Var3.e0(646652816);
                            boolean zEquals = j71Var2.equals(g71.a);
                            gi0 gi0Var2 = gi0Var;
                            if (zEquals) {
                                f95Var3.e0(1960523909);
                                kme.i(ea2Var2.j, bnVar, uw4Var, gi0Var2, f95Var3, 0);
                                f95Var3 = f95Var3;
                                f95Var3.q(false);
                            } else if (j71Var2.equals(i71.a)) {
                                f95Var3.e0(1960527225);
                                kme.k(gi0Var2, k21Var, i5, d3, f95Var3, 0);
                                f95Var3.q(false);
                            } else {
                                if (!(j71Var2 instanceof h71)) {
                                    throw qz3.n(f95Var3, 1960522418, false);
                                }
                                f95Var3.e0(1960530371);
                                kme.j(((h71) j71Var2).a, gi0Var2, i5, d3, f95Var3, 0);
                                f95Var3.q(false);
                            }
                            f95Var3.q(false);
                        }
                    } else {
                        f95Var3.Y();
                    }
                    return kotlin.Unit.INSTANCE;
                }
            }, f95Var2), f95Var, ((i4 >> 3) & 14) | 1600512, 32);
        } else {
            f95Var = f95Var2;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new kotlin.jvm.functions.Function2<Object, Object, Object>() { // from class: ia2
                @Override // defpackage.q75
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    kme.f(ea2Var, j71Var, bnVar, uw4Var, gi0Var, k21Var, i, d, (Composer) obj, j6f.c(i2 | 1));
                    return kotlin.Unit.INSTANCE;
                }
            };
        }
    }

    public static final void g(String str, long j, double d, Composer composer, int i) {
        int i2;
        f95 f95Var;
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(1392504228);
        if ((i & 6) == 0) {
            i2 = (f95Var2.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= f95Var2.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= f95Var2.c(d) ? 256 : 128;
        }
        int i3 = i2;
        if (f95Var2.V(i3 & 1, (i3 & 147) != 146)) {
            f95Var = f95Var2;
            gkb.d(str, tpe.n(dl7.b, 14.0f, 0.0f, 2), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, r(d, (i3 >> 3) & 126, j, f95Var2), f95Var, (i3 & 14) | 48, 0, 131068);
        } else {
            f95Var = f95Var2;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ka2(str, j, d, i);
        }
    }

    public static final void h(na2 na2Var, androidx.compose.animation.core.FiniteAnimationSpec uw4Var, gi0 gi0Var, Composer composer, int i) {
        ik9 ik9VarC;
        long jB;
        f95 f95Var = (f95) composer;
        f95Var.g0(1897340653);
        int i2 = (f95Var.g(na2Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? f95Var.g(uw4Var) : f95Var.i(uw4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= f95Var.i(gi0Var) ? 256 : 128;
        }
        if (f95Var.V(i2 & 1, (i2 & 147) != 146)) {
            long j = gt2.b;
            long jB2 = c52.B(gi0Var, "textPrimary", j, rdc.a());
            long jB3 = c52.B(gi0Var, "textTertiary", gt2.c(0.3f, j), rdc.a());
            boolean z = na2Var.b;
            boolean z2 = na2Var.e;
            boolean z3 = na2Var.f;
            double d = z ? 11.0d : 11.8d;
            double d2 = z ? 16.2d : 14.7d;
            if (z) {
                ik9VarC = jk9.c(14.0f, (float) (z2 ? 3.7d : 14.0d), (float) (z3 ? 3.7d : 14.0d), 14.0f);
            } else {
                ik9VarC = jk9.c((float) (z2 ? 3.7d : 14.7d), 14.7f, 14.7f, (float) (z3 ? 3.7d : 14.7d));
            }
            if (z) {
                androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
                jB = rdc.b(xqe.d(4293653242L), xqe.d(4280624942L));
            } else {
                jB = c52.B(gi0Var, "chatBubbleIncoming", xqe.d(4294243572L), rdc.a());
            }
            dl7 dl7Var = dl7.b;
            Modifier modifierQ = doa.q(dl7Var, 0.0f, 191.0f, 1);
            androidx.compose.animation.core.CubicBezierEasing mh3Var = fm7.a;
            Modifier modifierO = tpe.o(fzc.d(ope.a(ac5.a(modifierQ, fm7.m(uw4Var)), ik9VarC), jB, hxe.a), 8.8f, 6.6f, 8.8f, 8.1f);
            sk9 sk9VarA = rk9.a(new i30(1.5f, true, new in3(14)), aj5.y1, f95Var, 54);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF = sxe.f(f95Var, modifierO);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            jr jrVar = a23.f;
            gre.f(jrVar, f95Var, sk9VarA);
            jr jrVar2 = a23.e;
            gre.f(jrVar2, f95Var, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar3 = a23.g;
            gre.f(jrVar3, f95Var, numValueOf);
            t13 t13Var = a23.h;
            gre.e(f95Var, t13Var);
            jr jrVar4 = a23.d;
            gre.f(jrVar4, f95Var, modifierF);
            Modifier modifierL = doa.l(dl7Var, 15.4f);
            bd7 bd7VarC = sx0.c(aj5.f, false);
            int iHashCode2 = Long.hashCode(f95Var.T);
            qh8 qh8VarM2 = f95Var.m();
            Modifier modifierF2 = sxe.f(f95Var, modifierL);
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(jrVar, f95Var, bd7VarC);
            gre.f(jrVar2, f95Var, qh8VarM2);
            mg1.n(iHashCode2, f95Var, jrVar3, f95Var, t13Var);
            gre.f(jrVar4, f95Var, modifierF2);
            if (na2Var.d.length() == 0) {
                f95Var.e0(1222671282);
                f50.a.a("phone-transcript-icon-wave", doa.l(dl7Var, 12.5f), new gt2(jB3), null, null, f95Var, 196662, 24);
                f95Var.q(false);
            } else {
                f95Var.e0(1222909796);
                f50.a.c("circle.grid.3x3.fill", doa.l(dl7Var, 11.0f), jB3, f95Var, 24630);
                f95Var = f95Var;
                f95Var.q(false);
            }
            f95Var.q(true);
            String str = na2Var.c;
            if (z) {
                androidx.compose.runtime.MutableState<Object> lr7Var2 = rdc.a;
                jB2 = rdc.b(xqe.d(4279308561L), xqe.d(4294243831L));
            }
            f95 f95Var2 = f95Var;
            gkb.d(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, c52.D(d, null, jB2, d2, f95Var2, 0, 2), f95Var2, 0, 0, 131070);
            f95Var = f95Var2;
            f95Var.q(true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new xg(na2Var, uw4Var, gi0Var, i, 8);
        }
    }

    public static final void i(List list, bn bnVar, androidx.compose.animation.core.FiniteAnimationSpec uw4Var, gi0 gi0Var, Composer composer, int i) {
        double d;
        HashSet hashSet;
        androidx.compose.animation.core.FiniteAnimationSpec uw4Var2 = uw4Var;
        lr0 lr0Var = aj5.b;
        f95 f95Var = (f95) composer;
        f95Var.g0(1256703436);
        int i2 = i | (f95Var.g(list) ? 4 : 2) | (f95Var.g(bnVar) ? 32 : 16) | (f95Var.g(uw4Var2) ? 256 : 128) | (f95Var.i(gi0Var) ? 2048 : 1024);
        if (f95Var.V(i2 & 1, (i2 & 1171) != 1170)) {
            long jB = c52.B(gi0Var, "surfaceScreen", gt2.e, rdc.a());
            Object objS = f95Var.S();
            aj5 aj5Var = h23.a;
            if (objS == aj5Var) {
                ArrayList arrayList = new ArrayList(at2.e(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((na2) it.next()).a);
                }
                objS = zs2.m0(arrayList);
                f95Var.o0(objS);
            }
            HashSet hashSet2 = (HashSet) objS;
            dl7 dl7Var = dl7.b;
            Modifier modifierF = doa.f(doa.d(dl7Var, 1.0f), 165.0f);
            bd7 bd7VarC = sx0.c(aj5.X, false);
            HashSet hashSet3 = hashSet2;
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF2 = sxe.f(f95Var, modifierF);
            b23.r.getClass();
            u33 u33Var = a23.b;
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
            gre.f(jrVar4, f95Var, modifierF2);
            dl7 dl7Var2 = dl7Var;
            Modifier modifierR = doa.r(doa.d(dl7Var, 1.0f), aj5.A1, true);
            androidx.compose.animation.core.CubicBezierEasing mh3Var = fm7.a;
            Modifier modifierL = tpe.l(ac5.a(modifierR, fm7.m(uw4Var2)), 12.0f);
            yt2 yt2VarA = xt2.a(iwc.c, aj5.B1, f95Var, 0);
            int iHashCode2 = Long.hashCode(f95Var.T);
            qh8 qh8VarM2 = f95Var.m();
            Modifier modifierF3 = sxe.f(f95Var, modifierL);
            f95Var.i0();
            if (f95Var.S) {
                f95Var.l(u33Var);
            } else {
                f95Var.r0();
            }
            gre.f(jrVar, f95Var, yt2VarA);
            gre.f(jrVar2, f95Var, qh8VarM2);
            mg1.n(iHashCode2, f95Var, jrVar3, f95Var, t13Var);
            gre.f(jrVar4, f95Var, modifierF3);
            f95Var.e0(-1247791073);
            Iterator it2 = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    f95Var.q(false);
                    f95Var.q(true);
                    sx0.a(fzc.c(dy0.a.a(doa.f(doa.d(dl7Var2, 1.0f), 94.0f), lr0Var), wo7.p(at2.k(new gt2(gt2.c(0.8f, jB)), new gt2(gt2.c(0.0f, jB))), 0.0f, 0.0f, 14)), f95Var, 0);
                    f95Var.q(true);
                    break;
                }
                Object next = it2.next();
                int i4 = i3 + 1;
                kotlin.coroutines.Continuation lc3Var = null;
                if (i3 < 0) {
                    at2.p();
                    throw null;
                }
                na2 na2Var = (na2) next;
                if (i3 == 0) {
                    d = 0.0d;
                } else {
                    d = na2Var.e ? 1.5d : 8.8d;
                }
                f95Var.c0(1351206655, na2Var.a);
                Object objS2 = f95Var.S();
                if (objS2 == aj5Var) {
                    hashSet = hashSet3;
                    objS2 = qi3.b(hashSet.contains(na2Var.a) ? 0.0f : 1.0f);
                    f95Var.o0(objS2);
                } else {
                    hashSet = hashSet3;
                }
                ur urVar = (ur) objS2;
                boolean zI = f95Var.i(urVar) | ((i2 & 896) == 256);
                Object objS3 = f95Var.S();
                if (zI || objS3 == aj5Var) {
                    objS3 = new o62(urVar, uw4Var2, lc3Var, 1);
                    f95Var.o0(objS3);
                }
                jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) objS3, f95Var, kotlin.Unit.INSTANCE);
                Modifier modifierP = tpe.p(dl7Var2, 0.0f, (float) d, 0.0f, 0.0f, 13);
                dl7 dl7Var3 = dl7Var2;
                boolean zI2 = f95Var.i(urVar);
                Object objS4 = f95Var.S();
                if (zI2 || objS4 == aj5Var) {
                    objS4 = new ov1(urVar, 4);
                    f95Var.o0(objS4);
                }
                Modifier modifierD = khe.d(modifierP, (Function1) objS4);
                bd7 bd7VarC2 = sx0.c(lr0Var, false);
                int iHashCode3 = Long.hashCode(f95Var.T);
                qh8 qh8VarM3 = f95Var.m();
                Modifier modifierF4 = sxe.f(f95Var, modifierD);
                b23.r.getClass();
                u33 u33Var2 = a23.b;
                f95Var.i0();
                if (f95Var.S) {
                    f95Var.l(u33Var2);
                } else {
                    f95Var.r0();
                }
                gre.f(a23.f, f95Var, bd7VarC2);
                gre.f(a23.e, f95Var, qh8VarM3);
                gre.f(a23.g, f95Var, Integer.valueOf(iHashCode3));
                gre.e(f95Var, a23.h);
                gre.f(a23.d, f95Var, modifierF4);
                a(na2Var, bnVar, uw4Var2, gi0Var, f95Var, i2 & 8176);
                f95Var.q(true);
                f95Var.q(false);
                uw4Var2 = uw4Var;
                i3 = i4;
                hashSet3 = hashSet;
                dl7Var2 = dl7Var3;
            }
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new gg(list, bnVar, uw4Var, gi0Var, i, 7);
        }
    }

    public static final void j(oa2 oa2Var, gi0 gi0Var, int i, double d, Composer composer, int i2) {
        f95 f95Var = (f95) composer;
        f95Var.g0(-485349180);
        int i3 = i2 | (f95Var.e(oa2Var == null ? -1 : oa2Var.ordinal()) ? 4 : 2) | (f95Var.i(gi0Var) ? 32 : 16) | (f95Var.e(i) ? 256 : 128) | (f95Var.c(d) ? 2048 : 1024);
        if (f95Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            vb8 vb8VarS = s(oa2Var);
            String str = (String) vb8VarS.a;
            String str2 = (String) vb8VarS.b;
            int i4 = i3 >> 3;
            int i5 = i4 & 896;
            Modifier modifierF = doa.f(doa.d(dl7.b, 1.0f), (float) t(new h71(oa2Var), i, d, f95Var, i4 & 1008));
            yt2 yt2VarA = xt2.a(new i30(4.0f, false, new in3(13)), aj5.C1, f95Var, 54);
            int iHashCode = Long.hashCode(f95Var.T);
            qh8 qh8VarM = f95Var.m();
            Modifier modifierF2 = sxe.f(f95Var, modifierF);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var.i0();
            if (f95Var.S) {
                f95Var = f95Var;
                f95Var.l(u33Var);
            } else {
                f95Var = f95Var;
                f95Var.r0();
            }
            gre.f(a23.f, f95Var, yt2VarA);
            gre.f(a23.e, f95Var, qh8VarM);
            gre.f(a23.g, f95Var, Integer.valueOf(iHashCode));
            gre.e(f95Var, a23.h);
            gre.f(a23.d, f95Var, modifierF2);
            long j = gt2.b;
            g(str, c52.B(gi0Var, "textSecondary", gt2.c(0.5f, j), rdc.a()), d, f95Var, i5);
            g(str2, c52.B(gi0Var, "textTertiary", gt2.c(0.3f, j), rdc.a()), d, f95Var, i5);
            f95Var.q(true);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ja2(oa2Var, gi0Var, i, d, i2);
        }
    }

    public static final void k(gi0 gi0Var, k21 k21Var, int i, double d, Composer composer, int i2) {
        f95 f95Var;
        Object obj;
        f95 f95Var2 = (f95) composer;
        f95Var2.g0(1803235949);
        int i3 = i2 | (f95Var2.i(gi0Var) ? 4 : 2) | (f95Var2.i(k21Var) ? 32 : 16) | (f95Var2.e(i) ? 256 : 128) | (f95Var2.c(d) ? 2048 : 1024);
        if (f95Var2.V(i3 & 1, (i3 & 1171) != 1170)) {
            long jB = c52.B(gi0Var, "textPrimary", gt2.b, rdc.a());
            boolean zF = f95Var2.f(jB);
            Object objS = f95Var2.S();
            if (zF || objS == h23.a) {
                obj = objS;
                List listK = at2.k(Float.valueOf(0.3f), Float.valueOf(0.2f), Float.valueOf(0.1f));
                ArrayList arrayList = new ArrayList(at2.e(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(new gt2(gt2.c(((Number) it.next()).floatValue(), jB)));
                }
                f95Var2.o0(arrayList);
                obj = arrayList;
            }
            obj = objS;
            List list = (List) obj;
            dl7 dl7Var = dl7.b;
            int i4 = i3 >> 3;
            int i5 = (i4 & 112) | 6;
            int i6 = i4 & 896;
            Modifier modifierF = doa.f(doa.d(dl7Var, 1.0f), (float) t(i71.a, i, d, f95Var2, i5 | i6));
            i30 i30Var = new i30(4.0f, false, new in3(13));
            jr0 jr0Var = aj5.C1;
            yt2 yt2VarA = xt2.a(i30Var, jr0Var, f95Var2, 54);
            int iHashCode = Long.hashCode(f95Var2.T);
            qh8 qh8VarM = f95Var2.m();
            Modifier modifierF2 = sxe.f(f95Var2, modifierF);
            b23.r.getClass();
            u33 u33Var = a23.b;
            f95Var2.i0();
            if (f95Var2.S) {
                f95Var2.l(u33Var);
            } else {
                f95Var2.r0();
            }
            jr jrVar = a23.f;
            gre.f(jrVar, f95Var2, yt2VarA);
            jr jrVar2 = a23.e;
            gre.f(jrVar2, f95Var2, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar3 = a23.g;
            gre.f(jrVar3, f95Var2, numValueOf);
            t13 t13Var = a23.h;
            gre.e(f95Var2, t13Var);
            jr jrVar4 = a23.d;
            gre.f(jrVar4, f95Var2, modifierF2);
            yt2 yt2VarA2 = xt2.a(new i30(10.0f, true, new in3(14)), jr0Var, f95Var2, 54);
            int iHashCode2 = Long.hashCode(f95Var2.T);
            qh8 qh8VarM2 = f95Var2.m();
            Modifier modifierF3 = sxe.f(f95Var2, dl7Var);
            f95Var2.i0();
            if (f95Var2.S) {
                f95Var2.l(u33Var);
            } else {
                f95Var2.r0();
            }
            gre.f(jrVar, f95Var2, yt2VarA2);
            gre.f(jrVar2, f95Var2, qh8VarM2);
            mg1.n(iHashCode2, f95Var2, jrVar3, f95Var2, t13Var);
            gre.f(jrVar4, f95Var2, modifierF3);
            qqe.b(5.0d, 4.0d, list, (en7) k21Var.a.get("chat-typing"), null, f95Var2, 54, 16);
            f95 f95Var3 = f95Var2;
            String strA = vv5.O.a();
            long j = gt2.b;
            g(strA, c52.B(gi0Var, "textSecondary", gt2.c(0.5f, j), rdc.a()), d, f95Var3, i6);
            f95Var3.q(true);
            g(vv5.P.a(), c52.B(gi0Var, "textTertiary", gt2.c(0.3f, j), rdc.a()), d, f95Var3, i6);
            f95Var3.q(true);
            f95Var = f95Var3;
        } else {
            f95Var2.Y();
            f95Var = f95Var2;
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ja2(gi0Var, k21Var, i, d, i2);
        }
    }

    public static final androidx.compose.animation.core.FiniteAnimationSpec<Float> l(jn7 jn7Var) {
        if (jn7Var != null) {
            androidx.compose.animation.core.CubicBezierEasing mh3Var = fm7.a;
            return fm7.b(jn7Var, null, 3);
        }
        androidx.compose.animation.core.CubicBezierEasing mh3Var2 = fm7.a;
        return fm7.e();
    }

    public static final float m(jkb jkbVar, int i) {
        if (i < 0) {
            return 0.0f;
        }
        ikb ikbVar = jkbVar.a;
        zo7 zo7Var = jkbVar.b;
        if (ikbVar.a.b.length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(zo7Var.d(i), Math.min(zo7Var.b - 1, zo7Var.f - 1));
        if (i > zo7Var.c(iMin, false)) {
            return 0.0f;
        }
        zo7Var.l(iMin);
        ArrayList arrayList = zo7Var.h;
        zb8 zb8Var = (zb8) arrayList.get(rxe.c(iMin, arrayList));
        ao aoVar = zb8Var.a;
        int i2 = iMin - zb8Var.d;
        hkb hkbVar = aoVar.d;
        return hkbVar.e(i2) - hkbVar.h(i2);
    }

    public static final Modifier n(Modifier modifier, pa6 pa6Var, lk6 lk6Var, n78 n78Var, boolean z, boolean z2) {
        return modifier.e(new ok6(pa6Var, lk6Var, n78Var, z, z2));
    }

    public static String o(byte[] bArr) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        bArrDigest.getClass();
        return kotlin.collections.ArraysKt.joinToString(bArrDigest, "", "", "", -1, "...", new ui6(10));
    }

    public static final double p(List list, int i, double d, Composer composer, int i2) {
        qkb qkbVarC = ome.c(composer);
        long j = gt2.b;
        mlb mlbVarR = r(d, ((i2 >> 3) & 112) | 6, j, composer);
        mlb mlbVarR2 = r(1.0d, 54, j, composer);
        boolean z = true;
        f95 f95Var = (f95) composer;
        boolean zG = ((((i2 & 14) ^ 6) > 4 && ((f95) composer).g(list)) || (i2 & 6) == 4) | f95Var.g(mlbVarR) | f95Var.g(mlbVarR2) | ((((i2 & 112) ^ 48) > 32 && f95Var.e(i)) || (i2 & 48) == 32);
        if ((((i2 & 896) ^ 384) <= 256 || !f95Var.c(d)) && (i2 & 384) != 256) {
            z = false;
        }
        boolean z2 = zG | z;
        Object objS = f95Var.S();
        if (z2 || objS == h23.a) {
            long jB = ha3.b(0, i, 0, 0, 13);
            objS = Double.valueOf((((double) q(list, qkbVarC, jB, mlbVarR)) * d) - ((double) q(list, qkbVarC, jB, mlbVarR2)));
            f95Var.o0(objS);
        }
        return Math.max(0.0d, ((Number) objS).doubleValue()) * 17.5d;
    }

    public static final int q(List list, qkb qkbVar, long j, mlb mlbVar) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            qkb qkbVar2 = qkbVar;
            i += qkb.a(qkbVar2, (String) it.next(), mlbVar, j, 988).b.f;
            qkbVar = qkbVar2;
        }
        return i;
    }

    public static final mlb r(double d, int i, long j, Composer composer) {
        return mlb.a(c52.D(d * 14.0d, null, j, d * 17.5d, composer, (i << 6) & 896, 2), 0L, 0L, null, null, null, 0L, 3, 0L, null, null, 16744447);
    }

    public static final vb8 s(oa2 oa2Var) {
        int i = oa2Var == null ? -1 : ma2.b[oa2Var.ordinal()];
        r20 r20Var = vv5.N;
        switch (i) {
            case -1:
            case 5:
            case 6:
                return new vb8(vv5.K.a(), vv5.L.a());
            case 0:
            default:
                d21.g();
                return null;
            case 1:
                return new vb8(vv5.J.a(), r20Var.a());
            case 2:
                return new vb8(vv5.M.a(), r20Var.a());
            case 3:
                return new vb8(vv5.F.a(), vv5.G.a());
            case 4:
                return new vb8(vv5.H.a(), vv5.I.a());
        }
    }

    public static final double t(j71 j71Var, int i, double d, Composer composer, int i2) {
        if (j71Var.equals(g71.a)) {
            f95 f95Var = (f95) composer;
            f95Var.e0(719021081);
            f95Var.q(false);
            return 165.0d;
        }
        if (j71Var.equals(i71.a)) {
            f95 f95Var2 = (f95) composer;
            f95Var2.e0(-704390063);
            double dP = p(at2.k(vv5.O.a(), vv5.P.a()), i, d, f95Var2, i2 & 1008) + 106.0d;
            f95Var2.q(false);
            return dP;
        }
        if (!(j71Var instanceof h71)) {
            throw qz3.n((f95) composer, -704393704, false);
        }
        f95 f95Var3 = (f95) composer;
        f95Var3.e0(-704379853);
        vb8 vb8VarS = s(((h71) j71Var).a);
        double dP2 = p(at2.k(vb8VarS.a, vb8VarS.b), i, d, f95Var3, i2 & 1008) + 75.0d;
        f95Var3.q(false);
        return dP2;
    }
}
