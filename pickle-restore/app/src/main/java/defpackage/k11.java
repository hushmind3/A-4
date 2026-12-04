package defpackage;

import android.graphics.drawable.AnimatedImageDrawable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k11 implements Function3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k11(bs7 bs7Var, as7 as7Var) {
        this.a = 17;
        this.b = bs7Var;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0493  */
    /* JADX WARN: Code duplicated, block: B:250:0x06a9 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:257:0x06bd A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x06c6 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x06ca A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:264:0x06e3 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x06e7 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:273:0x06f6 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x0700 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x0705  */
    /* JADX WARN: Code duplicated, block: B:278:0x0710 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0721 A[Catch: all -> 0x0698, TryCatch #2 {all -> 0x0698, blocks: (B:231:0x0674, B:233:0x067a, B:236:0x0684, B:239:0x068c, B:241:0x0692, B:242:0x0695, B:250:0x06a9, B:252:0x06af, B:254:0x06b5, B:257:0x06bd, B:263:0x06db, B:284:0x072f, B:258:0x06c6, B:260:0x06ca, B:262:0x06d9, B:264:0x06e3, B:266:0x06e7, B:268:0x06eb, B:273:0x06f6, B:275:0x0700, B:277:0x0706, B:279:0x0712, B:281:0x0721, B:283:0x072c, B:278:0x0710, B:246:0x069d, B:285:0x0734, B:286:0x0739), top: B:345:0x0674 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x072b  */
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iMax;
        int iMin;
        Integer num;
        Integer numValueOf;
        int iIntValue;
        p12 p12Var;
        boolean z;
        Float fG;
        float fFloatValue;
        Integer numE;
        Integer num2;
        Integer numValueOf2;
        dv9 dv9Var;
        int i = 15;
        int i2 = 3;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                return new l11(false ? 1 : 0, obj3, (r11) this.b, (q9a) obj);
            case 1:
                String str = (String) this.b;
                Composer composer = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var = (f95) composer;
                if (f95Var.V(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    gkb.d(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var, 0, 0, 262142);
                } else {
                    f95Var.Y();
                }
                return kotlin.Unit.INSTANCE;
            case 2:
                ceb cebVar = (ceb) this.b;
                String str2 = cebVar.c;
                Composer composer2 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var2 = (f95) composer2;
                if (!f95Var2.V(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    f95Var2.Y();
                } else if (cebVar.e) {
                    f95Var2.e0(91995937);
                    gkb.d(str2, null, ((ot2) f95Var2.k(qt2.a)).w, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var2, 0, 0, 262138);
                    f95Var2.q(false);
                } else {
                    f95Var2.e0(92111722);
                    gkb.d(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var2, 0, 0, 262142);
                    f95Var2.q(false);
                }
                return kotlin.Unit.INSTANCE;
            case 3:
                ((Function1) this.b).invoke((Throwable) obj);
                return kotlin.Unit.INSTANCE;
            case 4:
                tk1 tk1Var = (tk1) this.b;
                dd7 dd7Var = (dd7) obj;
                xc7 xc7Var = (xc7) obj2;
                fa3 fa3Var = (fa3) obj3;
                dd7Var.getClass();
                xc7Var.getClass();
                zk8 zk8VarX = xc7Var.x(fa3.a(fa3Var.a, 0, Integer.MAX_VALUE, 0, 0, 12));
                long j = fa3Var.a;
                int iH = fa3.d(j) ? fa3.h(j) : zk8VarX.a;
                tk1Var.c = iH;
                tk1Var.b = Math.max(0, zk8VarX.a - iH);
                return dd7Var.w(iH, zk8VarX.b, wj4.a, new o1(20, zk8VarX, tk1Var));
            case 5:
                kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = (kotlin.jvm.functions.Function2<Object, Object, Object>) this.b;
                String str3 = (String) obj;
                Map map = (Map) obj3;
                str3.getClass();
                ((String) obj2).getClass();
                map.getClass();
                tl2.Companion.getClass();
                qu3 qu3Var = (qu3) q75Var.invoke(str3, sl2.a(map));
                return qu3Var == null ? n.a(Boolean.FALSE) : qu3Var;
            case 6:
                pa8 pa8Var = (pa8) this.b;
                dd7 dd7Var2 = (dd7) obj;
                xc7 xc7Var2 = (xc7) obj2;
                dd7Var2.getClass();
                xc7Var2.getClass();
                int iZ0 = dd7Var2.z0(tpe.d(pa8Var, dd7Var2.getLayoutDirection()));
                int iZ1 = dd7Var2.z0(tpe.c(pa8Var, dd7Var2.getLayoutDirection()));
                int iZ2 = dd7Var2.z0(pa8Var.d());
                int iZ3 = dd7Var2.z0(pa8Var.a());
                zk8 zk8VarX2 = xc7Var2.x(ha3.i(iZ0 + iZ1, ((fa3) obj3).a, iZ2 + iZ3));
                return dd7Var2.w((zk8VarX2.a - iZ0) - iZ1, (zk8VarX2.b - iZ2) - iZ3, wj4.a, new kr1(zk8VarX2, iZ0, iZ2, false ? 1 : 0));
            case 7:
                o23 o23Var = (o23) this.b;
                dd7 dd7Var3 = (dd7) obj;
                xc7 xc7Var3 = (xc7) obj2;
                fa3 fa3Var2 = (fa3) obj3;
                dd7Var3.getClass();
                xc7Var3.getClass();
                int i3 = o23Var.i;
                if (i3 < 0) {
                    i3 = 0;
                }
                return dd7Var3.w(fa3.h(fa3Var2.a), fa3.g(fa3Var2.a), wj4.a, new e2(xc7Var3.x(ha3.b(i3, i3, 0, 0, 12)), 8));
            case 8:
                c62 c62Var = (c62) this.b;
                el6 el6Var = c62Var.a;
                dd7 dd7Var4 = (dd7) obj;
                xc7 xc7Var4 = (xc7) obj2;
                fa3 fa3Var3 = (fa3) obj3;
                dd7Var4.getClass();
                xc7Var4.getClass();
                int iIntValue4 = ((Number) c62Var.f.invoke()).intValue();
                Integer num3 = c62Var.C;
                c62Var.C = Integer.valueOf(iIntValue4);
                if (num3 != null && num3.intValue() != iIntValue4 && c62Var.s) {
                    int iIntValue5 = iIntValue4 - num3.intValue();
                    rqa rqaVarD = mce.d();
                    Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
                    rqa rqaVarF = mce.f(rqaVarD);
                    try {
                        y52 y52Var = c62Var.x;
                        if (!(y52Var instanceof x52)) {
                            w52 w52Var = w52.a;
                            if (!x16.d(y52Var, w52Var)) {
                                if (y52Var != null) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!el6Var.i.a()) {
                                    if (iIntValue5 > 0) {
                                        numE = c62Var.e(iIntValue4);
                                        if (numE != null) {
                                            iIntValue = iIntValue5;
                                        } else {
                                            iIntValue = iIntValue5;
                                        }
                                        if (iIntValue < iIntValue5) {
                                            c62Var.F = true;
                                            c62Var.E = 0;
                                        } else {
                                            num2 = c62Var.E;
                                            if (num2 != null) {
                                                numValueOf2 = Integer.valueOf(Math.max(0, num2.intValue() - iIntValue));
                                            } else {
                                                numValueOf2 = null;
                                            }
                                            c62Var.E = numValueOf2;
                                        }
                                        c62Var.D = (iIntValue5 - iIntValue) + c62Var.D;
                                    } else {
                                        if (c62Var.F) {
                                            iMax = c62Var.D;
                                        } else {
                                            p12Var = c62Var.j;
                                            if (p12Var == null) {
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                fG = c62Var.g(el6Var.g(), w52Var, false);
                                                if (fG != null) {
                                                    fFloatValue = fG.floatValue();
                                                } else {
                                                    fFloatValue = 0.0f;
                                                }
                                                iMax = Math.max(0, -ic7.i(fFloatValue));
                                            } else {
                                                iMax = c62Var.D;
                                            }
                                        }
                                        int i4 = iMax + iIntValue5;
                                        iMin = Math.min(0, i4);
                                        c62Var.D = Math.max(0, i4);
                                        num = c62Var.E;
                                        if (num != null) {
                                            numValueOf = Integer.valueOf(num.intValue() - iMin);
                                        } else {
                                            numValueOf = null;
                                        }
                                        c62Var.E = numValueOf;
                                        iIntValue = iMin;
                                    }
                                    c62Var.m(iIntValue5 - iIntValue);
                                }
                            } else if (iIntValue5 > 0 && c62Var.e(iIntValue4) != null) {
                                c62Var.x = null;
                                kotlinx.coroutines.Job wzaVar = c62Var.w;
                                if (wzaVar != null) {
                                    wzaVar.cancel(null);
                                }
                                c62Var.w = null;
                                if (iIntValue5 > 0) {
                                    numE = c62Var.e(iIntValue4);
                                    if (numE != null || numE.intValue() >= iIntValue5) {
                                        iIntValue = iIntValue5;
                                    } else {
                                        iIntValue = numE.intValue();
                                    }
                                    if (iIntValue < iIntValue5) {
                                        c62Var.F = true;
                                        c62Var.E = 0;
                                    } else {
                                        num2 = c62Var.E;
                                        if (num2 != null) {
                                            numValueOf2 = Integer.valueOf(Math.max(0, num2.intValue() - iIntValue));
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        c62Var.E = numValueOf2;
                                    }
                                    c62Var.D = (iIntValue5 - iIntValue) + c62Var.D;
                                } else {
                                    if (c62Var.F) {
                                        p12Var = c62Var.j;
                                        if (p12Var == null && p12Var.a()) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            iMax = c62Var.D;
                                        } else {
                                            fG = c62Var.g(el6Var.g(), w52Var, false);
                                            if (fG != null) {
                                                fFloatValue = fG.floatValue();
                                            } else {
                                                fFloatValue = 0.0f;
                                            }
                                            iMax = Math.max(0, -ic7.i(fFloatValue));
                                        }
                                    } else {
                                        iMax = c62Var.D;
                                    }
                                    int i5 = iMax + iIntValue5;
                                    iMin = Math.min(0, i5);
                                    c62Var.D = Math.max(0, i5);
                                    num = c62Var.E;
                                    if (num != null) {
                                        numValueOf = Integer.valueOf(num.intValue() - iMin);
                                    } else {
                                        numValueOf = null;
                                    }
                                    c62Var.E = numValueOf;
                                    iIntValue = iMin;
                                }
                                c62Var.m(iIntValue5 - iIntValue);
                            }
                        }
                        mce.h(rqaVarD, rqaVarF, function1E);
                    } catch (Throwable th) {
                        mce.h(rqaVarD, rqaVarF, function1E);
                        throw th;
                    }
                }
                zk8 zk8VarX3 = xc7Var4.x(fa3Var3.a);
                int i6 = zk8VarX3.b;
                c62Var.H = null;
                HashSet hashSet = c62Var.t;
                if (!hashSet.isEmpty()) {
                    hashSet.clear();
                }
                if (i6 != c62Var.A) {
                    c62Var.A = i6;
                    c62Var.B = true;
                }
                return dd7Var4.w(zk8VarX3.a, zk8VarX3.b, wj4.a, new e2(zk8VarX3, 10));
            case 9:
                int[] iArr = (int[]) this.b;
                dd7 dd7Var5 = (dd7) obj;
                xc7 xc7Var5 = (xc7) obj2;
                dd7Var5.getClass();
                xc7Var5.getClass();
                zk8 zk8VarX4 = xc7Var5.x(((fa3) obj3).a);
                int i7 = zk8VarX4.a;
                iArr[0] = i7;
                return dd7Var5.w(i7, zk8VarX4.b, wj4.a, new e2(zk8VarX4, 11));
            case 10:
                t80 t80Var = (t80) this.b;
                Composer composer3 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var3 = (f95) composer3;
                if (f95Var3.V(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    Object objS = f95Var3.S();
                    if (objS == h23.a) {
                        objS = new t80[1];
                        f95Var3.o0(objS);
                    }
                    t80[] t80VarArr = (t80[]) objS;
                    if (t80Var != null) {
                        t80VarArr[0] = t80Var;
                    }
                    t80 t80Var2 = t80VarArr[0];
                    if (t80Var2 == null) {
                        f95Var3.e0(-662009986);
                    } else {
                        f95Var3.e0(-662009985);
                        kae.b(t80Var2, null, f95Var3, 0, 2);
                    }
                    f95Var3.q(false);
                } else {
                    f95Var3.Y();
                }
                return kotlin.Unit.INSTANCE;
            case 11:
                c53 c53Var = (c53) this.b;
                String str4 = (String) obj;
                String str5 = (String) obj2;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                str4.getClass();
                str5.getClass();
                qce.f(c53Var.a.c, null, null, new uf2(c53Var, str4, str5, zBooleanValue, (kotlin.coroutines.Continuation) null), 3);
                return kotlin.Unit.INSTANCE;
            case 12:
                f24 f24Var = (f24) this.b;
                short[] sArr = (short[]) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int iIntValue8 = ((Integer) obj3).intValue();
                sArr.getClass();
                synchronized (f24Var.l) {
                    try {
                        z14 z14Var = f24Var.m;
                        if (z14Var != z14.a) {
                            f24Var.n = true;
                            if (z14Var == z14.b && f24Var.r < 10.0d) {
                                f24Var.q.add(new a24(Arrays.copyOf(sArr, iIntValue7), iIntValue7, iIntValue8));
                                f24Var.r = (((double) iIntValue7) / ((double) iIntValue8)) + f24Var.r;
                            }
                            z14 z14Var2 = f24Var.m;
                            kotlinx.coroutines.CompletableDeferred<Object> yy2Var = f24Var.o;
                            f24Var.o = null;
                            if (yy2Var != null) {
                                yy2Var.complete(kotlin.Unit.INSTANCE);
                            }
                            int iOrdinal = z14Var2.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal == 1) {
                                    f24Var.d.b(sArr, iIntValue7, iIntValue8);
                                } else if (iOrdinal != 2) {
                                    if (iOrdinal != 3) {
                                        d21.g();
                                        return null;
                                    }
                                    f24Var.d.b(sArr, iIntValue7, iIntValue8);
                                    f24Var.c.a(sArr, iIntValue7, iIntValue8);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return kotlin.Unit.INSTANCE;
            case 13:
                kh5 kh5Var = kh5.a;
                fe3 fe3Var = (fe3) this.b;
                int iIntValue9 = ((Integer) obj).intValue();
                int iIntValue10 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue2) {
                    iIntValue9 = fe3Var.K1.transformedToOriginal(iIntValue9);
                }
                if (!zBooleanValue2) {
                    iIntValue10 = fe3Var.K1.transformedToOriginal(iIntValue10);
                }
                if (fe3Var.I1) {
                    long j2 = fe3Var.F1.b;
                    int i8 = ukb.c;
                    if (iIntValue9 == ((int) (j2 >> 32)) && iIntValue10 == ((int) (j2 & 4294967295L))) {
                        z2 = false;
                    } else if (Math.min(iIntValue9, iIntValue10) < 0 || Math.max(iIntValue9, iIntValue10) > fe3Var.F1.a.b.length()) {
                        rib ribVar = fe3Var.L1;
                        ribVar.u(false);
                        ribVar.r(kh5Var);
                        z2 = false;
                    } else {
                        if (zBooleanValue2 || iIntValue9 == iIntValue10) {
                            rib ribVar2 = fe3Var.L1;
                            ribVar2.u(false);
                            ribVar2.r(kh5Var);
                        } else {
                            fe3Var.L1.e(true);
                        }
                        fe3Var.G1.v.invoke(new zib(fe3Var.F1.a, wme.a(iIntValue9, iIntValue10), (ukb) null));
                    }
                } else {
                    z2 = false;
                }
                return Boolean.valueOf(z2);
            case 14:
                ((w57) this.b).b.a(((ep8) obj2).c, zyd.Y);
                return kotlin.Unit.INSTANCE;
            case 15:
                rz7 rz7Var = (rz7) this.b;
                Modifier modifier = (Modifier) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                modifier.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((f95) composer4).g(modifier) ? 4 : 2;
                }
                f95 f95Var4 = (f95) composer4;
                if (f95Var4.V(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    rz7Var.a(null, rz7Var.f.e(modifier), f95Var4, 0, 1);
                } else {
                    f95Var4.Y();
                }
                return kotlin.Unit.INSTANCE;
            case 16:
                iv5 iv5Var = (iv5) this.b;
                dd7 dd7Var6 = (dd7) obj;
                xc7 xc7Var6 = (xc7) obj2;
                fa3 fa3Var4 = (fa3) obj3;
                dd7Var6.getClass();
                xc7Var6.getClass();
                ig6 layoutDirection = dd7Var6.getLayoutDirection();
                iv5Var.getClass();
                dec decVar = iv5Var.a;
                layoutDirection.getClass();
                Set set = iv5Var.b;
                int iD = (!set.contains(hv5.a) || decVar == null) ? 0 : decVar.d(dd7Var6, layoutDirection);
                int iA = (!set.contains(hv5.b) || decVar == null) ? 0 : decVar.a(dd7Var6);
                ig6 layoutDirection2 = dd7Var6.getLayoutDirection();
                layoutDirection2.getClass();
                int iB = (!set.contains(hv5.c) || decVar == null) ? 0 : decVar.b(dd7Var6, layoutDirection2);
                int iA2 = iv5Var.a(dd7Var6);
                zk8 zk8VarX5 = xc7Var6.x(ha3.i(iD + iB, fa3Var4.a, iA + iA2));
                int iMax2 = Math.max((zk8VarX5.U() - iD) - iB, 0);
                long j3 = fa3Var4.a;
                int iJ = fa3.j(j3);
                if (iMax2 < iJ) {
                    iMax2 = iJ;
                }
                int iMax3 = Math.max((zk8VarX5.T() - iA) - iA2, 0);
                int i9 = fa3.i(j3);
                if (iMax3 < i9) {
                    iMax3 = i9;
                }
                return dd7Var6.w(iMax2, iMax3, wj4.a, new kr1(zk8VarX5, iD, iA, i2));
            case 17:
                bs7 bs7Var = (bs7) this.b;
                bs7.i.set(bs7Var, null);
                bs7Var.h(null);
                return kotlin.Unit.INSTANCE;
            case 18:
                String str6 = (String) obj;
                String str7 = (String) obj2;
                str6.getClass();
                str7.getClass();
                ((Function3) this.b).invoke(str6, str7, (String) obj3);
                return kotlin.Unit.INSTANCE;
            case 19:
                b20 b20Var = (b20) this.b;
                Composer composer5 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((ut) obj).getClass();
                f95 f95Var5 = (f95) composer5;
                if (f95Var5.V(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
                    mz6.a(rdc.b(b20Var.f, b20Var.g), (jz6) ((androidx.compose.runtime.MutableState<Object>) b20Var.d).getValue(), (AnimatedImageDrawable) ((androidx.compose.runtime.MutableState<Object>) b20Var.e).getValue(), ((Boolean) ((androidx.compose.runtime.MutableState<Object>) b20Var.h).getValue()).booleanValue(), f95Var5, 0);
                } else {
                    f95Var5.Y();
                }
                return kotlin.Unit.INSTANCE;
            case 20:
                hv9 hv9Var = (hv9) this.b;
                dd7 dd7Var7 = (dd7) obj;
                xc7 xc7Var7 = (xc7) obj2;
                fa3 fa3Var5 = (fa3) obj3;
                dd7Var7.getClass();
                xc7Var7.getClass();
                int iK = (!hv9Var.e || (dv9Var = hv9Var.b) == null) ? 0 : ((era) dv9Var.a).k();
                int iA3 = hv9Var.f ? hv9Var.d.a(dd7Var7) : 0;
                zk8 zk8VarX6 = xc7Var7.x(ha3.j(0, iK + iA3, 1, fa3Var5.a));
                int i10 = zk8VarX6.a;
                int i11 = (zk8VarX6.b - iK) - iA3;
                long j4 = fa3Var5.a;
                return dd7Var7.w(i10, h6f.c(i11, fa3.i(j4), fa3.g(j4)), wj4.a, new wt1(iK, 5, zk8VarX6));
            case 21:
                o1 o1Var = (o1) this.b;
                dd7 dd7Var8 = (dd7) obj;
                xc7 xc7Var8 = (xc7) obj2;
                fa3 fa3Var6 = (fa3) obj3;
                dd7Var8.getClass();
                xc7Var8.getClass();
                int iIntValue13 = ((Number) o1Var.invoke(dd7Var8)).intValue();
                zk8 zk8VarX7 = xc7Var8.x(ha3.j(0, iIntValue13, 1, fa3Var6.a));
                int i12 = zk8VarX7.a;
                int i13 = zk8VarX7.b - iIntValue13;
                long j5 = fa3Var6.a;
                return dd7Var8.w(i12, h6f.c(i13, fa3.i(j5), fa3.g(j5)), wj4.a, new e2(zk8VarX7, 23));
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                q0a q0aVar = (q0a) this.b;
                dd7 dd7Var9 = (dd7) obj;
                xc7 xc7Var9 = (xc7) obj2;
                dd7Var9.getClass();
                xc7Var9.getClass();
                zk8 zk8VarX8 = xc7Var9.x(((fa3) obj3).a);
                rqa rqaVarD2 = mce.d();
                Function1 function1E2 = rqaVarD2 != null ? rqaVarD2.e() : null;
                rqa rqaVarF2 = mce.f(rqaVarD2);
                try {
                    m1a m1aVar = q0aVar.a;
                    if (q0aVar.b && m1aVar.g() != m1aVar.f()) {
                        m1aVar.e(m1aVar.f() - m1aVar.g());
                        break;
                    }
                    return dd7Var9.w(zk8VarX8.a, zk8VarX8.b, wj4.a, new e2(zk8VarX8, 24));
                } finally {
                    mce.h(rqaVarD2, rqaVarF2, function1E2);
                }
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                yaa yaaVar = (yaa) this.b;
                Modifier modifier2 = (Modifier) obj;
                ((Integer) obj3).getClass();
                f95 f95Var6 = (f95) ((Composer) obj2);
                f95Var6.e0(-1914520728);
                jz3 jz3Var = (jz3) f95Var6.k(w33.h);
                Object objS2 = f95Var6.S();
                aj5 aj5Var = h23.a;
                Object obj4 = objS2;
                if (objS2 == aj5Var) {
                    androidx.compose.runtime.MutableState<Object> lr7VarF = j.f(new qw5(0L));
                    f95Var6.o0(lr7VarF);
                    obj4 = lr7VarF;
                }
                androidx.compose.runtime.MutableState<Object> lr7Var2 = (androidx.compose.runtime.MutableState<Object>) obj4;
                boolean zI = f95Var6.i(yaaVar);
                Object objS3 = f95Var6.S();
                Object obj5 = objS3;
                if (zI || objS3 == aj5Var) {
                    jl6 jl6Var = new jl6(28, yaaVar, lr7Var2);
                    f95Var6.o0(jl6Var);
                    obj5 = jl6Var;
                }
                kotlin.jvm.functions.Function0<Object> b75Var = (kotlin.jvm.functions.Function0<Object>) obj5;
                boolean zG = f95Var6.g(jz3Var);
                Object objS4 = f95Var6.S();
                Object obj6 = objS4;
                if (zG || objS4 == aj5Var) {
                    xh2 xh2Var = new xh2(jz3Var, lr7Var2, true ? 1 : 0);
                    f95Var6.o0(xh2Var);
                    obj6 = xh2Var;
                }
                fu fuVar = waa.a;
                Modifier modifierB = sxe.b(modifier2, new jo2(i, b75Var, (Function1) obj6));
                f95Var6.q(false);
                return modifierB;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((xba) this.b).d();
                return kotlin.Unit.INSTANCE;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                wj4 wj4Var = wj4.a;
                mkb mkbVar = (mkb) this.b;
                dd7 dd7Var10 = (dd7) obj;
                xc7 xc7Var10 = (xc7) obj2;
                fa3 fa3Var7 = (fa3) obj3;
                dd7Var10.getClass();
                xc7Var10.getClass();
                zk8 zk8VarX9 = xc7Var10.x(fa3Var7.a);
                jkb jkbVar = mkbVar.a;
                float fMin = Float.POSITIVE_INFINITY;
                float fMax = Float.NEGATIVE_INFINITY;
                if (jkbVar != null) {
                    int i14 = jkbVar.b.f;
                    for (int i15 = 0; i15 < i14; i15++) {
                        fMin = Math.min(fMin, jkbVar.f(i15));
                        fMax = Math.max(fMax, jkbVar.g(i15));
                    }
                }
                int iC = Math.abs(fMin) <= Float.MAX_VALUE ? h6f.c((int) Math.floor(fMin), 0, zk8VarX9.a) : 0;
                int iC2 = (Math.abs(fMax) <= Float.MAX_VALUE ? h6f.c((int) Math.ceil(fMax), iC, zk8VarX9.a) : zk8VarX9.a) - iC;
                return iC2 < fa3.j(fa3Var7.a) ? dd7Var10.w(zk8VarX9.a, zk8VarX9.b, wj4Var, new qgb(zk8VarX9, false ? 1 : 0)) : dd7Var10.w(iC2, zk8VarX9.b, wj4Var, new wt1(iC, 7, zk8VarX9));
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                rib ribVar3 = (rib) this.b;
                Modifier modifier3 = (Modifier) obj;
                ((Integer) obj3).getClass();
                f95 f95Var7 = (f95) ((Composer) obj2);
                f95Var7.e0(1980580247);
                jz3 jz3Var2 = (jz3) f95Var7.k(w33.h);
                Object objS5 = f95Var7.S();
                aj5 aj5Var2 = h23.a;
                Object obj7 = objS5;
                if (objS5 == aj5Var2) {
                    androidx.compose.runtime.MutableState<Object> lr7VarF2 = j.f(new qw5(0L));
                    f95Var7.o0(lr7VarF2);
                    obj7 = lr7VarF2;
                }
                androidx.compose.runtime.MutableState<Object> lr7Var3 = (androidx.compose.runtime.MutableState<Object>) obj7;
                boolean zI2 = f95Var7.i(ribVar3);
                Object objS6 = f95Var7.S();
                Object obj8 = objS6;
                if (zI2 || objS6 == aj5Var2) {
                    uha uhaVar = new uha(6, ribVar3, lr7Var3);
                    f95Var7.o0(uhaVar);
                    obj8 = uhaVar;
                }
                kotlin.jvm.functions.Function0<Object> b75Var2 = (kotlin.jvm.functions.Function0<Object>) obj8;
                boolean zG2 = f95Var7.g(jz3Var2);
                Object objS7 = f95Var7.S();
                Object obj9 = objS7;
                if (zG2 || objS7 == aj5Var2) {
                    xh2 xh2Var2 = new xh2(jz3Var2, lr7Var3, i2);
                    f95Var7.o0(xh2Var2);
                    obj9 = xh2Var2;
                }
                fu fuVar2 = waa.a;
                Modifier modifierB2 = sxe.b(modifier3, new jo2(i, b75Var2, (Function1) obj9));
                f95Var7.q(false);
                return modifierB2;
            default:
                jdc jdcVar = (jdc) this.b;
                String str8 = (String) obj;
                String str9 = (String) obj2;
                String str10 = (String) obj3;
                str8.getClass();
                str9.getClass();
                if (!jdcVar.n) {
                    ((f73) jdcVar.c.e).invoke(jdcVar.a, str8, str9, str10);
                }
                return kotlin.Unit.INSTANCE;
        }
    }

    public /* synthetic */ k11(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
