package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class tea {
    public final cv5 a;
    public final kotlinx.coroutines.CoroutineScope b;
    public final qea c;
    public final HashMap d;
    public s66 e;
    public int f;
    public int g;
    public int h;
    public double i;
    public final ok9 j;
    public final d6 k;
    public final ArrayList l;

    public tea(cv5 cv5Var, kotlinx.coroutines.CoroutineScope ye3Var) {
        this.a = cv5Var;
        this.b = ye3Var;
        Double dValueOf = Double.valueOf(8.0d);
        Double dValueOf2 = Double.valueOf(2.0d);
        List listK = at2.k(Double.valueOf(1.0d), dValueOf2, Double.valueOf(4.0d), dValueOf, Double.valueOf(15.0d), Double.valueOf(30.0d));
        List listK2 = at2.k(dValueOf2, Double.valueOf(3.0d), Double.valueOf(5.0d), dValueOf);
        eha ehaVar = new eha(listK, listK2, 20.0d, 150.0d, 30.0d, 30.0d, 300.0d);
        qea qeaVar = new qea();
        qeaVar.a = oga.a;
        qeaVar.b = on4.a;
        yg9 yg9Var = yg9.NONE;
        qeaVar.f = yg9Var;
        qeaVar.g = yg9Var;
        qeaVar.o = ehaVar;
        qeaVar.q = true;
        qeaVar.t = new o35(listK);
        qeaVar.u = new o35(listK2);
        qeaVar.v = new ok9(16);
        this.c = qeaVar;
        this.d = new HashMap();
        this.j = new ok9(17);
        this.k = new d6(2, null, 8);
        this.l = new ArrayList();
    }

    public final void a(kfa kfaVar) {
        dha dhaVar = (dha) this.a.b;
        boolean z = kfaVar instanceof gfa;
        kotlinx.coroutines.CoroutineScope ye3Var = this.b;
        int i = 1;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (z) {
            int i2 = this.f + 1;
            this.f = i2;
            qce.f(ye3Var, null, null, new rea(this, kfaVar, i2, lc3Var, 0), 3);
            return;
        }
        if (kfaVar instanceof wea) {
            int i3 = this.g + 1;
            this.g = i3;
            qce.f(ye3Var, null, null, new rea(this, kfaVar, i3, lc3Var, 1), 3);
            return;
        }
        if (x16.d(kfaVar, xea.a)) {
            this.f++;
            this.g++;
            qce.f(ye3Var, null, null, new sea(this, lc3Var, 0), 3);
            return;
        }
        if (x16.d(kfaVar, ifa.a)) {
            ((o43) dhaVar.d.f).invoke();
            return;
        }
        if (x16.d(kfaVar, bfa.a)) {
            qce.f(ye3Var, null, null, new sea(this, lc3Var, i), 3);
            return;
        }
        if (x16.d(kfaVar, cfa.a)) {
            int i4 = this.h + 1;
            this.h = i4;
            qce.f(ye3Var, null, null, new b11(this, i4, lc3Var, 14), 3);
            return;
        }
        if (kfaVar instanceof hfa) {
            boolean z2 = ((hfa) kfaVar).a;
            if (dhaVar.h) {
                return;
            }
            ((bi2) dhaVar.d.b).invoke(Boolean.valueOf(z2));
            return;
        }
        boolean z3 = kfaVar instanceof jfa;
        HashMap map = this.d;
        if (z3) {
            fia fiaVar = ((jfa) kfaVar).a;
            s66 s66Var = (s66) map.remove(fiaVar);
            if (s66Var != null) {
                s66Var.cancel(null);
            }
            z79 z79Var = new z79();
            kotlinx.coroutines.Job wzaVarF = qce.f(ye3Var, null, cf3.b, new v09(this, kfaVar, z79Var, lc3Var, 14), 1);
            z79Var.a = wzaVarF;
            map.put(fiaVar, wzaVarF);
            Object obj = z79Var.a;
            if (obj != null) {
                ((s66) obj).start();
                return;
            } else {
                x16.j("job");
                throw null;
            }
        }
        if (kfaVar instanceof vea) {
            s66 s66Var2 = (s66) map.remove(((vea) kfaVar).a);
            if (s66Var2 != null) {
                s66Var2.cancel(null);
                return;
            }
            return;
        }
        if (x16.d(kfaVar, uea.a)) {
            Collection collectionValues = map.values();
            collectionValues.getClass();
            List listO0 = zs2.o0(collectionValues);
            map.clear();
            for (Object obj2 : listO0) {
                obj2.getClass();
                ((s66) obj2).cancel(null);
            }
            return;
        }
        boolean zD = x16.d(kfaVar, zea.a);
        ok9 ok9Var = this.j;
        if (zD) {
            this.i = ((Number) ok9Var.invoke()).doubleValue();
            return;
        }
        if (kfaVar instanceof dfa) {
            double dDoubleValue = ((Number) ok9Var.invoke()).doubleValue() - this.i;
            dfa dfaVar = (dfa) kfaVar;
            Double d = dfaVar.a;
            if (d != null) {
                a(new jfa(fia.c, Math.max(d.doubleValue() - dDoubleValue, 0.0d)));
            }
            a(new jfa(fia.d, Math.max(dfaVar.b - dDoubleValue, 0.0d)));
            return;
        }
        if (kfaVar instanceof ffa) {
            ffa ffaVar = (ffa) kfaVar;
            pn4 pn4Var = ffaVar.a;
            xn4 xn4Var = ffaVar.b;
            double dMax = Math.max(((Number) ok9Var.invoke()).doubleValue() - this.i, 0.0d);
            xn4Var.getClass();
            dhaVar.c.i("session_establishment", bb7.j(new vb8("kind", new xfb(pn4Var.a)), new vb8("cause", new xfb(xn4Var.a)), new vb8("waited_s", new vfb(((double) ic7.h(dMax * 10.0d)) / 10.0d))));
            return;
        }
        if (x16.d(kfaVar, afa.a)) {
            ((o43) dhaVar.d.d).invoke();
            return;
        }
        if (kfaVar instanceof yea) {
            ((rs1) dhaVar.d.e).invoke(Boolean.valueOf(((yea) kfaVar).a));
            return;
        }
        if (!(kfaVar instanceof efa)) {
            d21.g();
            return;
        }
        Map map2 = ((efa) kfaVar).a;
        dh1 dh1Var = dhaVar.c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cb7.d(map2.size()));
        for (Map.Entry entry : map2.entrySet()) {
            linkedHashMap.put(entry.getKey(), new xfb((String) entry.getValue()));
        }
        dh1Var.i("session_lifecycle", linkedHashMap);
        StringBuilder sb = new StringBuilder("session_lifecycle");
        for (Map.Entry entry2 : map2.entrySet()) {
            String str = (String) entry2.getKey();
            String str2 = (String) entry2.getValue();
            sb.append(' ');
            sb.append(str);
            sb.append('=');
            sb.append(str2);
        }
        Log.d("SessionLifecycleRuntime", sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0041  */
    public final void b(gga ggaVar) {
        List list;
        uga ugaVar;
        pga pgaVar;
        mga mgaVar;
        int i;
        nga ngaVar;
        double dMin;
        qea qeaVar = this.c;
        List listK = at2.k(qeaVar.a, qeaVar.b, Boolean.valueOf(qeaVar.c), Boolean.valueOf(qeaVar.e), Boolean.valueOf(qeaVar.q));
        ArrayList arrayList = new ArrayList();
        uga ugaVar2 = qeaVar.a;
        ok9 ok9Var = qeaVar.v;
        boolean z = ggaVar instanceof aga;
        pga pgaVar2 = pga.a;
        mga mgaVar2 = mga.a;
        sga sgaVar = sga.a;
        oga ogaVar = oga.a;
        iga igaVar = iga.a;
        if (z) {
            if (x16.d(ugaVar2, ogaVar)) {
                aga agaVar = (aga) ggaVar;
                qeaVar.f = agaVar.b;
                if (agaVar.a) {
                    qeaVar.c(xn4.LAUNCH, arrayList);
                } else {
                    qeaVar.a = sgaVar;
                }
                list = listK;
                ugaVar = ugaVar2;
            } else {
                list = listK;
                ugaVar = ugaVar2;
            }
            pgaVar = pgaVar2;
            mgaVar = mgaVar2;
            i = 0;
        } else {
            boolean zEquals = ggaVar.equals(bga.a);
            on4 on4Var = on4.a;
            yg9 yg9Var = yg9.NONE;
            xea xeaVar = xea.a;
            uea ueaVar = uea.a;
            if (zEquals) {
                if (x16.d(qeaVar.a, ogaVar)) {
                    list = listK;
                    ugaVar = ugaVar2;
                } else {
                    qeaVar.a(arrayList);
                    qeaVar.a = ogaVar;
                    qeaVar.g = yg9Var;
                    qeaVar.l();
                    qeaVar.b = on4Var;
                    arrayList.add(ueaVar);
                    arrayList.add(xeaVar);
                    list = listK;
                    ugaVar = ugaVar2;
                }
                pgaVar = pgaVar2;
                mgaVar = mgaVar2;
                i = 0;
            } else {
                boolean z2 = ggaVar instanceof vfa;
                fia fiaVar = fia.a;
                list = listK;
                rga rgaVar = rga.a;
                qga qgaVar = qga.a;
                ugaVar = ugaVar2;
                tga tgaVar = tga.a;
                kga kgaVar = kga.a;
                jga jgaVar = jga.a;
                nga ngaVar2 = nga.a;
                if (z2) {
                    yg9 yg9Var2 = ((vfa) ggaVar).a;
                    if (yg9Var2 != qeaVar.f) {
                        qeaVar.f = yg9Var2;
                        uga ugaVar3 = qeaVar.a;
                        if (!x16.d(ugaVar3, ogaVar) && !x16.d(ugaVar3, sgaVar) && !x16.d(ugaVar3, rgaVar) && !(ugaVar3 instanceof lga) && !x16.d(ugaVar3, jgaVar)) {
                            boolean zD = x16.d(ugaVar3, qgaVar);
                            xn4 xn4Var = xn4.ROOM_DEMAND;
                            if (zD) {
                                if (yg9Var2 != yg9Var) {
                                    qeaVar.c(xn4Var, arrayList);
                                }
                            } else if (x16.d(ugaVar3, pgaVar2)) {
                                if ((yg9Var2 != yg9Var || qeaVar.e) && yg9Var2 == yg9Var) {
                                    qeaVar.i(arrayList);
                                } else {
                                    arrayList.add(new vea(fiaVar));
                                    qeaVar.k(arrayList);
                                }
                            } else if (x16.d(ugaVar3, kgaVar) || x16.d(ugaVar3, tgaVar)) {
                                if (yg9Var2 == yg9Var && qeaVar.e) {
                                    qeaVar.i(arrayList);
                                }
                            } else {
                                if (!x16.d(ugaVar3, mgaVar2) && !x16.d(ugaVar3, igaVar) && !x16.d(ugaVar3, ngaVar2)) {
                                    d21.g();
                                    return;
                                }
                                if (yg9Var2 == yg9Var) {
                                    qeaVar.i(arrayList);
                                } else if (yg9Var2 != qeaVar.g) {
                                    qeaVar.a(arrayList);
                                    qeaVar.l();
                                    arrayList.add(ueaVar);
                                    arrayList.add(xeaVar);
                                    qeaVar.c(xn4Var, arrayList);
                                }
                            }
                        }
                    }
                } else if (ggaVar.equals(mfa.a)) {
                    uga ugaVar4 = qeaVar.a;
                    if (!x16.d(ugaVar4, ogaVar) && !x16.d(ugaVar4, sgaVar) && !(ugaVar4 instanceof lga)) {
                        if (x16.d(ugaVar4, qgaVar)) {
                            qeaVar.a = sgaVar;
                            qeaVar.g = yg9Var;
                            arrayList.add(ueaVar);
                        } else {
                            qeaVar.a(arrayList);
                            qeaVar.a = sgaVar;
                            qeaVar.g = yg9Var;
                            qeaVar.l();
                            arrayList.add(ueaVar);
                            arrayList.add(xeaVar);
                        }
                    }
                } else {
                    boolean z3 = ggaVar instanceof nfa;
                    fia fiaVar2 = fia.b;
                    if (z3) {
                        if (x16.d(qeaVar.a, sgaVar)) {
                            boolean z4 = ((nfa) ggaVar).a;
                            xn4 xn4Var2 = xn4.FOREGROUND;
                            if (z4) {
                                qeaVar.a = igaVar;
                                qeaVar.g = qeaVar.f;
                                qeaVar.d(xn4Var2, arrayList);
                                arrayList.add(new jfa(fiaVar2, qeaVar.j(0.0d)));
                                qeaVar.m(arrayList);
                            } else {
                                qeaVar.c(xn4Var2, arrayList);
                            }
                        }
                    } else if (ggaVar instanceof qfa) {
                        boolean z5 = ((qfa) ggaVar).a;
                        qeaVar.q = z5;
                        if (z5 && x16.d(qeaVar.a, tgaVar)) {
                            qeaVar.t.a = 0;
                            arrayList.add(new vea(fiaVar));
                            qeaVar.k(arrayList);
                        } else if (!z5 && x16.d(qeaVar.a, kgaVar)) {
                            qeaVar.g(arrayList);
                        }
                    } else if (ggaVar instanceof zfa) {
                        zfa zfaVar = (zfa) ggaVar;
                        if (zfaVar.a == oha.a && x16.d(qeaVar.a, pgaVar2)) {
                            qeaVar.j = zfaVar.c;
                            if (zfaVar.b) {
                                qeaVar.a(arrayList);
                                qeaVar.a = new lga(rda.a);
                                qeaVar.g = yg9Var;
                                arrayList.add(ueaVar);
                            } else {
                                qeaVar.e = true;
                                if (qeaVar.h) {
                                    arrayList.add(ueaVar);
                                    qeaVar.f(arrayList);
                                } else {
                                    qeaVar.a = mgaVar2;
                                    boolean z6 = qeaVar.c;
                                    qeaVar.l = z6;
                                    arrayList.add(new wea(z6));
                                }
                            }
                        }
                    } else {
                        boolean z7 = ggaVar instanceof yfa;
                        oha ohaVar = oha.b;
                        if (z7) {
                            yfa yfaVar = (yfa) ggaVar;
                            kha khaVar = yfaVar.b;
                            if (yfaVar.a == ohaVar) {
                                jha jhaVar = khaVar instanceof jha ? (jha) khaVar : null;
                                if (jhaVar != null && x16.d(qeaVar.a, igaVar) && qeaVar.r) {
                                    double d = jhaVar.a;
                                    if (d > 0.0d) {
                                        double dDoubleValue = ((Number) ok9Var.invoke()).doubleValue();
                                        double d2 = qeaVar.o.g;
                                        if (d <= 0.0d) {
                                            dMin = 0.0d;
                                        } else {
                                            dMin = (dDoubleValue + 0.2d) * Math.min(d, d2);
                                        }
                                        arrayList.add(new jfa(fiaVar, Math.max(dMin, ((Number) zs2.Q(qeaVar.o.a)).doubleValue())));
                                    }
                                }
                            } else if (x16.d(qeaVar.a, pgaVar2)) {
                                if (khaVar.equals(iha.a)) {
                                    qeaVar.a(arrayList);
                                    qeaVar.a = new lga(rda.b);
                                    qeaVar.g = yg9Var;
                                    arrayList.add(ueaVar);
                                    arrayList.add(afa.a);
                                } else {
                                    if (!(khaVar instanceof jha)) {
                                        d21.g();
                                        return;
                                    }
                                    qeaVar.b(((jha) khaVar).a, arrayList);
                                }
                            }
                        } else if (ggaVar instanceof ufa) {
                            if (x16.d(qeaVar.a, mgaVar2)) {
                                qeaVar.c = true;
                                qeaVar.i = ((ufa) ggaVar).a;
                                qeaVar.m = qeaVar.j ? Boolean.valueOf(qeaVar.l) : null;
                                qeaVar.e(arrayList);
                            }
                        } else if (!ggaVar.equals(tfa.a)) {
                            boolean z8 = ggaVar instanceof wfa;
                            xn4 xn4Var3 = xn4.ROOM_DISCONNECTED;
                            fia fiaVar3 = fia.e;
                            if (z8) {
                                uga ugaVar5 = qeaVar.a;
                                if (x16.d(ugaVar5, igaVar)) {
                                    ngaVar = ngaVar2;
                                } else {
                                    ngaVar = ngaVar2;
                                    if (x16.d(ugaVar5, ngaVar)) {
                                    }
                                }
                                boolean zD2 = x16.d(qeaVar.a, ngaVar);
                                qeaVar.l();
                                if (((wfa) ggaVar).a) {
                                    qeaVar.a(arrayList);
                                    qeaVar.a = rgaVar;
                                    qeaVar.g = yg9Var;
                                    qeaVar.b = on4Var;
                                    arrayList.add(ueaVar);
                                } else {
                                    arrayList.add(new vea(fiaVar2));
                                    arrayList.add(new vea(fiaVar3));
                                    if (zD2) {
                                        qeaVar.d(xn4Var3, arrayList);
                                    }
                                    qeaVar.b(0.0d, arrayList);
                                }
                            } else {
                                pgaVar = pgaVar2;
                                mgaVar = mgaVar2;
                                boolean zEquals2 = ggaVar.equals(xfa.a);
                                fia fiaVar4 = fia.f;
                                cfa cfaVar = cfa.a;
                                if (zEquals2) {
                                    uga ugaVar6 = qeaVar.a;
                                    if (x16.d(ugaVar6, igaVar) || x16.d(ugaVar6, ngaVar2)) {
                                        qeaVar.s = x16.d(qeaVar.a, ngaVar2);
                                        qeaVar.l();
                                        qeaVar.a = jgaVar;
                                        arrayList.add(new vea(fiaVar2));
                                        arrayList.add(new vea(fiaVar3));
                                        arrayList.add(new vea(fiaVar));
                                        arrayList.add(cfaVar);
                                        arrayList.add(new jfa(fiaVar4, qeaVar.o.c));
                                    }
                                } else if (ggaVar instanceof rfa) {
                                    if (x16.d(qeaVar.a, jgaVar)) {
                                        int iOrdinal = ((rfa) ggaVar).a.ordinal();
                                        if (iOrdinal == 0) {
                                            qeaVar.a(arrayList);
                                            qeaVar.a = rgaVar;
                                            qeaVar.g = yg9Var;
                                            qeaVar.b = on4Var;
                                            arrayList.add(ueaVar);
                                        } else if (iOrdinal == 1) {
                                            arrayList.add(new vea(fiaVar4));
                                            if (qeaVar.s) {
                                                qeaVar.d(xn4Var3, arrayList);
                                            }
                                            qeaVar.b(0.0d, arrayList);
                                        } else {
                                            if (iOrdinal != 2) {
                                                d21.g();
                                                return;
                                            }
                                            arrayList.add(new jfa(fiaVar, o35.b(qeaVar.t, ((Number) ok9Var.invoke()).doubleValue(), 0.0d, qeaVar.o.g, 2)));
                                        }
                                    }
                                } else if (ggaVar instanceof sfa) {
                                    qeaVar.k = ((sfa) ggaVar).a;
                                    qeaVar.m(arrayList);
                                    if (x16.d(qeaVar.a, igaVar)) {
                                        qeaVar.n(arrayList);
                                    }
                                } else if (ggaVar instanceof lfa) {
                                    boolean z9 = ((lfa) ggaVar).a;
                                    qeaVar.i = z9;
                                    if (x16.d(qeaVar.a, ngaVar2) && !z9) {
                                        arrayList.add(new vea(fiaVar3));
                                        qeaVar.d(xn4.AGENT_LOST, arrayList);
                                        qeaVar.e(arrayList);
                                    } else if (x16.d(qeaVar.a, igaVar)) {
                                        qeaVar.n(arrayList);
                                    }
                                } else if (!ggaVar.equals(pfa.a)) {
                                    if (ggaVar instanceof ofa) {
                                        if (x16.d(qeaVar.a, igaVar)) {
                                            ofa ofaVar = (ofa) ggaVar;
                                            double d3 = ofaVar.b;
                                            wn4 wn4Var = ofaVar.a;
                                            if (wn4Var.equals(un4.a) || wn4Var.equals(rn4.a)) {
                                                arrayList.add(new jfa(fiaVar2, qeaVar.j(d3)));
                                            } else if (wn4Var instanceof sn4) {
                                                arrayList.add(new jfa(fiaVar2, qeaVar.j(Math.max(((sn4) wn4Var).a, d3))));
                                            } else {
                                                if (!wn4Var.equals(tn4.a) && !wn4Var.equals(vn4.a)) {
                                                    d21.g();
                                                    return;
                                                }
                                                if (!qeaVar.r) {
                                                    qeaVar.r = true;
                                                    arrayList.add(new gfa(ohaVar, qeaVar.g));
                                                    arrayList.add(new jfa(fiaVar, o35.b(qeaVar.t, ((Number) ok9Var.invoke()).doubleValue(), 0.0d, qeaVar.o.g, 2)));
                                                }
                                                arrayList.add(new jfa(fiaVar2, qeaVar.j(d3)));
                                            }
                                        }
                                    } else if (ggaVar instanceof ega) {
                                        eha ehaVar = ((ega) ggaVar).a;
                                        List list2 = ehaVar.a;
                                        if (!ehaVar.equals(qeaVar.o)) {
                                            List list3 = ehaVar.b;
                                            boolean zD3 = x16.d(list2, qeaVar.o.a);
                                            boolean zD4 = x16.d(list3, qeaVar.o.b);
                                            qeaVar.o = ehaVar;
                                            if (!zD3) {
                                                qeaVar.t = new o35(list2);
                                            }
                                            if (!zD4) {
                                                qeaVar.u = new o35(list3);
                                            }
                                            if (qeaVar.p != null) {
                                                arrayList.add(new dfa(ehaVar.d, qeaVar.b == on4Var ? Double.valueOf(ehaVar.c) : null));
                                            }
                                        }
                                    } else if (ggaVar instanceof cga) {
                                        int iOrdinal2 = ((cga) ggaVar).a.ordinal();
                                        if (iOrdinal2 == 0) {
                                            uga ugaVar7 = qeaVar.a;
                                            if (x16.d(ugaVar7, kgaVar) || x16.d(ugaVar7, tgaVar)) {
                                                qeaVar.k(arrayList);
                                            } else if (x16.d(ugaVar7, igaVar)) {
                                                i = 0;
                                                qeaVar.r = false;
                                            } else if (x16.d(ugaVar7, jgaVar)) {
                                                arrayList.add(cfaVar);
                                            }
                                        } else if (iOrdinal2 != 1) {
                                            if (iOrdinal2 == 2) {
                                                xn4 xn4Var4 = qeaVar.p;
                                                if (xn4Var4 != null && qeaVar.b == on4Var && qeaVar.h()) {
                                                    qeaVar.b = on4.b;
                                                    arrayList.add(new ffa(pn4.SLOW, xn4Var4));
                                                }
                                            } else if (iOrdinal2 == 3) {
                                                xn4 xn4Var5 = qeaVar.p;
                                                if (xn4Var5 != null) {
                                                    on4 on4Var2 = qeaVar.b;
                                                    on4 on4Var3 = on4.c;
                                                    if (on4Var2 != on4Var3 && qeaVar.h()) {
                                                        qeaVar.b = on4Var3;
                                                        arrayList.add(new ffa(pn4.FAILED, xn4Var5));
                                                    }
                                                }
                                            } else if (iOrdinal2 != 4) {
                                                if (iOrdinal2 != 5) {
                                                    d21.g();
                                                    return;
                                                } else if (x16.d(qeaVar.a, jgaVar)) {
                                                    if (qeaVar.s) {
                                                        qeaVar.d(xn4Var3, arrayList);
                                                    }
                                                    qeaVar.b(0.0d, arrayList);
                                                }
                                            } else if (x16.d(qeaVar.a, ngaVar2)) {
                                                i = 0;
                                                qeaVar.t.a = 0;
                                            }
                                        } else if (x16.d(qeaVar.a, igaVar)) {
                                            arrayList.add(bfa.a);
                                        }
                                    } else if (!ggaVar.equals(dga.a)) {
                                        if (!ggaVar.equals(fga.a)) {
                                            d21.g();
                                            return;
                                        }
                                        uga ugaVar8 = qeaVar.a;
                                        if (x16.d(ugaVar8, jgaVar)) {
                                            arrayList.add(new vea(fiaVar4));
                                        } else if (x16.d(ugaVar8, kgaVar) || x16.d(ugaVar8, tgaVar) || x16.d(ugaVar8, rgaVar) || (ugaVar8 instanceof lga) || x16.d(ugaVar8, igaVar) || x16.d(ugaVar8, ngaVar2) || x16.d(ugaVar8, qgaVar)) {
                                        }
                                        arrayList.add(new vea(fiaVar));
                                        arrayList.add(new vea(fiaVar2));
                                        arrayList.add(new vea(fiaVar3));
                                        qeaVar.l();
                                        i = 0;
                                        qeaVar.t.a = 0;
                                        qeaVar.d(xn4.USER_RETRY, arrayList);
                                        qeaVar.k(arrayList);
                                    }
                                }
                                i = 0;
                            }
                        } else if (x16.d(qeaVar.a, mgaVar2)) {
                            qeaVar.b(0.0d, arrayList);
                        }
                    }
                    pgaVar = pgaVar2;
                    mgaVar = mgaVar2;
                    i = 0;
                }
                pgaVar = pgaVar2;
                mgaVar = mgaVar2;
                i = 0;
            }
        }
        uga ugaVar9 = ugaVar;
        if (!x16.d(qeaVar.a, ugaVar9)) {
            arrayList.add(new efa(bb7.j(new vb8("from", ugaVar9.getName()), new vb8("to", qeaVar.a.getName()))));
        }
        int size = arrayList.size();
        int i2 = i;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a((kfa) obj);
        }
        if (!list.equals(at2.k(qeaVar.a, qeaVar.b, Boolean.valueOf(qeaVar.c), Boolean.valueOf(qeaVar.e), Boolean.valueOf(qeaVar.q)))) {
            ((o43) ((dha) this.a.b).d.h).invoke();
        }
        x16.d(qeaVar.a, igaVar);
        s66 s66Var = this.e;
        if (s66Var != null) {
            s66Var.cancel(null);
        }
        this.e = null;
        ArrayList arrayList2 = this.l;
        if (arrayList2.isEmpty() || x16.d(qeaVar.a, pgaVar) || x16.d(qeaVar.a, mgaVar)) {
            return;
        }
        List listO0 = zs2.o0(arrayList2);
        arrayList2.clear();
        Iterator it = listO0.iterator();
        if (it.hasNext()) {
            throw je3.i(it);
        }
    }
}
