package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bg3 extends d85 implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bg3(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.a = i3;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:64:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0102  */
    /* JADX WARN: Code duplicated, block: B:66:0x0104  */
    /* JADX WARN: Code duplicated, block: B:78:0x0129  */
    /* JADX WARN: Code duplicated, block: B:80:0x0131  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [lc3] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        boolean zB;
        boolean zB2;
        i25 i25VarE1;
        int size;
        int size2;
        int i;
        Object objL;
        b bVar;
        int i2 = this.a;
        kxb kxbVar = kxb.a;
        fk6 fk6Var = 0;
        strF = null;
        String strF = null;
        switch (i2) {
            case 0:
                ((zf3) this.receiver).getClass();
                return zf3.b((String) obj, (String) obj2);
            case 1:
                ((zf3) this.receiver).getClass();
                return zf3.a((String) obj, (String) obj2);
            case 2:
                ((zf3) this.receiver).getClass();
                return zf3.a((String) obj, (String) obj2);
            case 3:
                ((zf3) this.receiver).getClass();
                return zf3.b((String) obj, (String) obj2);
            case 4:
                w15 w15Var = (w15) obj;
                w15 w15Var2 = (w15) obj2;
                y15 y15Var = (y15) this.receiver;
                if (y15Var.B1 && (zB = w15Var2.b()) != w15Var.b()) {
                    if (zB) {
                        z79 z79Var = new z79();
                        g0f.h(y15Var, new nk(16, z79Var, y15Var));
                        fk6 fk6Var2 = (fk6) z79Var.a;
                        if (fk6Var2 != null) {
                            fk6Var2.a();
                            fk6Var = fk6Var2;
                        }
                        y15Var.F1 = fk6Var;
                    } else {
                        fk6 fk6Var3 = y15Var.F1;
                        if (fk6Var3 != null) {
                            fk6Var3.b();
                        }
                        y15Var.F1 = null;
                    }
                }
                return kxbVar;
            case 5:
                w15 w15Var3 = (w15) obj;
                w15 w15Var4 = (w15) obj2;
                g25 g25Var = (g25) this.receiver;
                if (g25Var.B1 && (zB2 = w15Var4.b()) != w15Var3.b()) {
                    Function1 function1 = g25Var.F1;
                    if (function1 != null) {
                        function1.invoke(Boolean.valueOf(zB2));
                    }
                    if (zB2) {
                        qce.f(g25Var.O0(), null, null, new db(g25Var, (kotlin.coroutines.Continuation<Object>) fk6Var, 29), 3);
                        z79 z79Var2 = new z79();
                        g0f.h(g25Var, new v53(10, z79Var2, g25Var));
                        fk6 fk6Var4 = (fk6) z79Var2.a;
                        if (fk6Var4 != null) {
                            fk6Var4.a();
                        } else {
                            fk6Var4 = null;
                        }
                        g25Var.H1 = fk6Var4;
                        kz7 kz7Var = g25Var.I1;
                        if (kz7Var != null && kz7Var.b1().B1 && (i25VarE1 = g25Var.e1()) != null) {
                            i25VarE1.a1(g25Var.I1);
                        }
                    } else {
                        fk6 fk6Var5 = g25Var.H1;
                        if (fk6Var5 != null) {
                            fk6Var5.b();
                        }
                        g25Var.H1 = null;
                        i25 i25VarE2 = g25Var.e1();
                        if (i25VarE2 != null) {
                            i25VarE2.a1(null);
                        }
                    }
                    m7e.d(g25Var);
                    eq7 eq7Var = g25Var.E1;
                    if (eq7Var != null) {
                        f15 f15Var = g25Var.G1;
                        if (zB2) {
                            if (f15Var != null) {
                                g25Var.d1(eq7Var, new g15(f15Var));
                                g25Var.G1 = null;
                            }
                            f15 f15Var2 = new f15();
                            g25Var.d1(eq7Var, f15Var2);
                            g25Var.G1 = f15Var2;
                        } else if (f15Var != null) {
                            g25Var.d1(eq7Var, new g15(f15Var));
                            g25Var.G1 = null;
                        }
                    }
                }
                return kxbVar;
            case 6:
                List list = (List) obj;
                kotlin.coroutines.Continuation<Object> lc3Var = (kotlin.coroutines.Continuation<Object>) obj2;
                oe5 oe5Var = (oe5) this.receiver;
                oe5Var.getClass();
                be5 be5Var = be5.c;
                be5 be5Var2 = be5.b;
                be5 be5Var3 = be5.a;
                be5 be5Var4 = be5.d;
                if (list.size() != 1) {
                    size = list.size() - 1;
                    if (size >= 0) {
                        int i3 = -1;
                        while (true) {
                            int i4 = size - 1;
                            ie5 ie5Var = (ie5) list.get(size);
                            if (!x16.d(ie5Var, be5Var3) && !x16.d(ie5Var, be5Var2) && !x16.d(ie5Var, be5Var4) && !x16.d(ie5Var, be5Var)) {
                                if ((ie5Var instanceof ge5) && i3 < 0) {
                                    i3 = size;
                                }
                                if (i4 < 0) {
                                    size = i3;
                                } else {
                                    size = i4;
                                }
                            }
                        }
                    } else {
                        size = -1;
                    }
                    if (size < 0) {
                        int size3 = list.size();
                        int i5 = -1;
                        int i6 = -1;
                        for (int i7 = 0; i7 < size3; i7++) {
                            ie5 ie5Var2 = (ie5) list.get(i7);
                            if (ie5Var2 instanceof ee5) {
                                i5 = i7;
                            } else if (ie5Var2 instanceof de5) {
                                i6 = i7;
                            } else if (!(ie5Var2 instanceof fe5)) {
                                if (i5 >= 0) {
                                    size = i5;
                                } else if (i6 >= 0) {
                                    size = i6;
                                } else if (oe5Var.D1 == null && oe5Var.C1.b()) {
                                    int size4 = list.size();
                                    size = 0;
                                    while (true) {
                                        if (size < size4) {
                                            ie5 ie5Var3 = (ie5) list.get(size);
                                            if (!(ie5Var3 instanceof ce5) && !(ie5Var3 instanceof he5)) {
                                                size++;
                                            }
                                        } else {
                                            size2 = list.size();
                                            size = -1;
                                            i = 0;
                                            while (i < size2) {
                                                int i8 = i;
                                                i++;
                                                size = i8;
                                            }
                                            if (size < 0) {
                                                size = 0;
                                            }
                                        }
                                    }
                                } else {
                                    size2 = list.size();
                                    size = -1;
                                    i = 0;
                                    while (i < size2 && (((ie5) list.get(i)) instanceof fe5)) {
                                        int i9 = i;
                                        i++;
                                        size = i9;
                                    }
                                    if (size < 0) {
                                        size = 0;
                                    }
                                }
                            }
                        }
                        if (i5 >= 0) {
                            size = i5;
                        } else if (i6 >= 0) {
                            size = i6;
                        } else if (oe5Var.D1 == null) {
                            size2 = list.size();
                            size = -1;
                            i = 0;
                            while (i < size2) {
                                int i10 = i;
                                i++;
                                size = i10;
                            }
                            if (size < 0) {
                                size = 0;
                            }
                        } else {
                            size2 = list.size();
                            size = -1;
                            i = 0;
                            while (i < size2) {
                                int i11 = i;
                                i++;
                                size = i11;
                            }
                            if (size < 0) {
                                size = 0;
                            }
                        }
                    }
                } else {
                    size = 0;
                }
                ie5 ie5Var4 = (ie5) list.get(size);
                if (x16.d(ie5Var4, be5Var2)) {
                    list.remove(size);
                    return kxbVar;
                }
                boolean zD = x16.d(ie5Var4, be5Var);
                af3 af3Var = af3.a;
                if (zD) {
                    objL = oe5Var.p(list, lc3Var);
                    if (objL != af3Var) {
                        return kxbVar;
                    }
                } else {
                    if (x16.d(ie5Var4, be5Var3)) {
                        uqb uqbVar = oe5Var.I1;
                        if (uqbVar != null) {
                            uqbVar.c();
                        }
                        oe5Var.D1 = null;
                        list.remove(size);
                        int i12 = 0;
                        while (i12 < size) {
                            ie5 ie5Var5 = (ie5) list.get(i12);
                            if (!x16.d(ie5Var5, be5Var4) && !x16.d(ie5Var5, be5Var3) && !(ie5Var5 instanceof fe5) && !(ie5Var5 instanceof he5)) {
                                if (ie5Var5 instanceof ce5) {
                                    oe5Var.a(((ce5) ie5Var5).a);
                                } else {
                                    i12++;
                                }
                            }
                            list.remove(i12);
                            size--;
                        }
                        return kxbVar;
                    }
                    if (x16.d(ie5Var4, be5Var4)) {
                        uqb uqbVar2 = oe5Var.I1;
                        if (uqbVar2 != null) {
                            uqbVar2.W();
                        }
                        oe5Var.D1 = null;
                        list.remove(size);
                        int i13 = 0;
                        while (i13 < size) {
                            ie5 ie5Var6 = (ie5) list.get(i13);
                            if (x16.d(ie5Var6, be5Var4) || (ie5Var6 instanceof fe5)) {
                                list.remove(i13);
                                size--;
                            } else {
                                i13++;
                            }
                        }
                        return kxbVar;
                    }
                    if (!(ie5Var4 instanceof ge5)) {
                        if (ie5Var4 instanceof ce5) {
                            oe5Var.h(list, size, (ce5) ie5Var4, true);
                            return kxbVar;
                        }
                        if (ie5Var4 instanceof he5) {
                            oe5Var.s(list, size, (he5) ie5Var4);
                            return kxbVar;
                        }
                        if (!(ie5Var4 instanceof ee5)) {
                            if (ie5Var4 instanceof de5) {
                                throw null;
                            }
                            if (ie5Var4 instanceof fe5) {
                                oe5Var.i(size, list, true);
                                return kxbVar;
                            }
                            d21.g();
                            return null;
                        }
                        ee5 ee5Var = (ee5) ie5Var4;
                        Map mapB = oe5Var.c;
                        oe5Var.E1 = ee5Var.a;
                        Map map = ee5Var.b;
                        oe5Var.F1 = map;
                        if (!map.isEmpty()) {
                            y87 y87Var = new y87();
                            y87Var.putAll(map);
                            y87Var.putAll(mapB);
                            mapB = y87Var.b();
                        }
                        oe5Var.G1 = mapB;
                        list.remove(size);
                        int i14 = 0;
                        while (i14 < size) {
                            if (((ie5) list.get(i14)) instanceof ee5) {
                                list.remove(i14);
                                size--;
                            } else {
                                i14++;
                            }
                        }
                        oe5Var.t();
                        return kxbVar;
                    }
                    objL = oe5Var.l(list, size, (ge5) ie5Var4, lc3Var);
                    if (objL != af3Var) {
                        return kxbVar;
                    }
                }
                return objL;
            case 7:
                b bVar2 = (b) obj;
                b bVar3 = (b) obj2;
                bVar2.getClass();
                bVar3.getClass();
                ((mv9) this.receiver).getClass();
                c cVarE = iz5.e(bVar2);
                if (cVarE != null && (bVar = (b) cVarE.get("cursor")) != null) {
                    strF = iz5.f(bVar);
                }
                return Boolean.valueOf(strF == null || mv9.a(bVar2) >= mv9.a(bVar3));
            default:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                int iIntValue = ((Number) obj2).intValue();
                serialDescriptor.getClass();
                g86 g86Var = (g86) this.receiver;
                g86Var.getClass();
                boolean z = !serialDescriptor.j(iIntValue) && serialDescriptor.i(iIntValue).d();
                g86Var.b = z;
                return Boolean.valueOf(z);
        }
    }
}
