package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class qc {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX WARN: Code duplicated, block: B:121:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01af  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    public qc(pv3 pv3Var) {
        c cVarF;
        kw3 kw3Var;
        c cVarF2;
        lw3 lw3Var;
        String strG;
        b bVar;
        lw3 lw3Var2;
        ey3 ey3VarV;
        String strG2;
        Integer numA;
        String strA;
        String strG3;
        c cVarF3;
        this.a = 3;
        pv3Var.getClass();
        this.c = pv3Var;
        qp2 qp2Var = pv3Var.a;
        qw3 qw3Var = pv3Var.b;
        byte[] bArrF = ((uk7) qp2Var.b).f(((String) qp2Var.c).concat("/launch-health.json"));
        if (bArrF != null) {
            try {
                cVarF = r5f.f(k76.d.e(new String(bArrF, rp1.a)));
            } catch (SerializationException unused) {
                cVarF = null;
            }
            if (cVarF == null) {
                lw3Var2 = new lw3();
            } else {
                b bVar2 = (b) cVarF.get("stamp");
                if (x16.d((bVar2 == null || (cVarF3 = r5f.f(bVar2)) == null) ? null : qp2.I(cVarF3), qw3Var)) {
                    b bVar3 = (b) cVarF.get("launch");
                    if (bVar3 != null) {
                        c cVarF4 = r5f.f(bVar3);
                        if (cVarF4 != null) {
                            b bVar4 = (b) cVarF4.get("tier");
                            if (bVar4 == null || (strG3 = r5f.g(bVar4)) == null) {
                                ey3VarV = null;
                            } else {
                                ey3.b.getClass();
                                ey3VarV = zyd.v(strG3);
                            }
                            b bVar5 = (b) cVarF4.get("generation");
                            if (bVar5 == null || (strG2 = r5f.g(bVar5)) == null || strG2.length() != 64) {
                                strG2 = null;
                                break;
                            }
                            for (int i = 0; i < strG2.length(); i++) {
                                char cCharAt = strG2.charAt(i);
                                if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                                    strG2 = null;
                                    break;
                                }
                            }
                            Object obj = cVarF4.get("unproven");
                            d dVar = obj instanceof d ? (d) obj : null;
                            if (dVar != null) {
                                dVar = dVar.c() ? null : dVar;
                                numA = (dVar == null || (strA = dVar.a()) == null || (numA = k4b.A(10, strA)) == null || numA.intValue() < 0) ? null : numA;
                            }
                            if (ey3VarV == null || strG2 == null || numA == null) {
                                kw3Var = null;
                            } else {
                                kw3Var = new kw3(ey3VarV, strG2, numA.intValue());
                            }
                        } else {
                            kw3Var = null;
                        }
                        if (kw3Var == null) {
                            lw3Var = null;
                            break;
                        }
                        if (lw3Var == null) {
                            lw3Var2 = new lw3();
                        } else {
                            lw3Var2 = lw3Var;
                        }
                    } else {
                        kw3Var = null;
                    }
                    b bVar6 = (b) cVarF.get("discarded");
                    if (bVar6 == null || (cVarF2 = r5f.f(bVar6)) == null) {
                        lw3Var = null;
                        break;
                    }
                    HashMap map = new HashMap();
                    hn4 hn4Var = ey3.f;
                    x2 x2VarK = x7b.k(hn4Var, hn4Var);
                    while (true) {
                        if (!x2VarK.hasNext()) {
                            lw3Var = new lw3(kw3Var, map);
                            break;
                        }
                        ey3 ey3Var = (ey3) x2VarK.next();
                        b bVar7 = (b) cVarF2.get(ey3Var.a);
                        if (bVar7 != null) {
                            c cVarF5 = r5f.f(bVar7);
                            if (cVarF5 == null || (bVar = (b) cVarF5.get("generation")) == null || (strG = r5f.g(bVar)) == null || strG.length() != 64) {
                                strG = null;
                                break;
                            }
                            for (int i2 = 0; i2 < strG.length(); i2++) {
                                char cCharAt2 = strG.charAt(i2);
                                if (('0' > cCharAt2 || cCharAt2 >= ':') && ('a' > cCharAt2 || cCharAt2 >= 'g')) {
                                    strG = null;
                                    break;
                                }
                            }
                            b bVar8 = (cVarF5 == null || (bVar8 = (b) cVarF5.get("order")) == null || (bVar8 instanceof JsonNull)) ? null : bVar8;
                            if (strG == null || (bVar8 != null && r5f.g(bVar8) == null)) {
                                lw3Var = null;
                                break;
                            }
                            map.put(ey3Var, new sx3(strG, bVar8 != null ? r5f.g(bVar8) : null));
                        }
                    }
                    if (lw3Var == null) {
                        lw3Var2 = new lw3();
                    } else {
                        lw3Var2 = lw3Var;
                    }
                } else {
                    lw3Var2 = new lw3();
                }
            }
        } else {
            lw3Var2 = new lw3();
        }
        this.d = lw3Var2;
        this.e = lw3Var2;
    }

    public static /* synthetic */ void t(qc qcVar, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = qcVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        qcVar.s(i, str, str2);
        throw null;
    }

    public byte A() {
        String str = (String) this.g;
        int i = this.b;
        while (true) {
            int iE = E(i);
            if (iE == -1) {
                this.b = iE;
                return (byte) 10;
            }
            char cCharAt = str.charAt(iE);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iE;
                return f6f.a(cCharAt);
            }
            i = iE + 1;
        }
    }

    public String B(boolean z) {
        String strM;
        byte bA = A();
        if (z) {
            if (bA != 1 && bA != 0) {
                return null;
            }
            strM = n();
        } else {
            if (bA != 1) {
                return null;
            }
            strM = m();
        }
        this.e = strM;
        return strM;
    }

    public void C(pc pcVar) {
        fo5 fo5Var = (fo5) this.f;
        ((ArrayList) this.e).add(pcVar);
        int i = pcVar.a;
        if (i == 1) {
            fo5Var.D(pcVar.b, pcVar.c);
            return;
        }
        if (i == 2) {
            int i2 = pcVar.b;
            int i3 = pcVar.c;
            RecyclerView recyclerView = (RecyclerView) fo5Var.a;
            recyclerView.Q(i2, i3, false);
            recyclerView.y2 = true;
            return;
        }
        if (i == 4) {
            fo5Var.A(pcVar.b, pcVar.c);
        } else if (i == 8) {
            fo5Var.E(pcVar.b, pcVar.c);
        } else {
            cp4.m(pcVar, "Unknown update op type for ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0186  */
    /* JADX WARN: Code duplicated, block: B:103:0x018a  */
    /* JADX WARN: Code duplicated, block: B:187:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:75:0x0122  */
    /* JADX WARN: Code duplicated, block: B:77:0x0128  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0149  */
    /* JADX WARN: Code duplicated, block: B:87:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0151  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:93:0x0162  */
    /* JADX WARN: Code duplicated, block: B:96:0x016d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0178  */
    public void D() {
        boolean z;
        byte b;
        pc pcVarY;
        int i;
        int i2;
        int i3;
        pc pcVarY2;
        boolean z2;
        boolean z3;
        pc pcVarY3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        vp8 vp8Var = (vp8) this.c;
        fo5 fo5Var = (fo5) this.f;
        e96 e96Var = (e96) this.g;
        ArrayList arrayList = (ArrayList) this.d;
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((pc) arrayList.get(size)).a == 8) {
                    if (z4) {
                        break;
                    }
                } else {
                    z4 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            qc qcVar = (qc) e96Var.b;
            vp8 vp8Var2 = (vp8) qcVar.c;
            pc pcVar = (pc) arrayList.get(size);
            pc pcVar2 = (pc) arrayList.get(i12);
            int i13 = pcVar2.a;
            if (i13 == 1) {
                int i14 = pcVar.c;
                int i15 = pcVar2.b;
                int i16 = i14 < i15 ? -1 : 0;
                int i17 = pcVar.b;
                if (i17 < i15) {
                    i16++;
                }
                if (i15 <= i17) {
                    pcVar.b = i17 + pcVar2.c;
                }
                int i18 = pcVar2.b;
                if (i18 <= i14) {
                    pcVar.c = i14 + pcVar2.c;
                }
                pcVar2.b = i18 + i16;
                arrayList.set(size, pcVar2);
                arrayList.set(i12, pcVar);
            } else if (i13 == 2) {
                int i19 = pcVar.b;
                int i20 = pcVar.c;
                int i21 = pcVar2.b;
                if (i19 < i20) {
                    z2 = i21 == i19 && pcVar2.c == i20 - i19;
                    z3 = false;
                } else {
                    z2 = i21 == i20 + 1 && pcVar2.c == i19 - i20;
                    z3 = true;
                }
                if (i20 < i21) {
                    i21--;
                    pcVar2.b = i21;
                } else {
                    int i22 = pcVar2.c;
                    if (i20 < i21 + i22) {
                        pcVar2.c = i22 - 1;
                        pcVar.a = 2;
                        pcVar.c = 1;
                        if (pcVar2.c == 0) {
                            arrayList.remove(i12);
                            vp8Var2.c(pcVar2);
                        }
                    }
                }
                int i23 = pcVar.b;
                if (i23 <= i21) {
                    pcVar2.b = i21 + 1;
                } else {
                    int i24 = i21 + pcVar2.c;
                    if (i23 < i24) {
                        pcVarY3 = qcVar.y(2, i23 + 1, i24 - i23);
                        pcVar2.c = pcVar.b - pcVar2.b;
                    }
                    if (z2) {
                        arrayList.set(size, pcVar2);
                        arrayList.remove(i12);
                        vp8Var2.c(pcVar);
                    } else {
                        if (z3) {
                            if (pcVarY3 != null) {
                                i10 = pcVar.b;
                                if (i10 > pcVarY3.b) {
                                    pcVar.b = i10 - pcVarY3.c;
                                }
                                i11 = pcVar.c;
                                if (i11 > pcVarY3.b) {
                                    pcVar.c = i11 - pcVarY3.c;
                                }
                            }
                            i8 = pcVar.b;
                            if (i8 > pcVar2.b) {
                                pcVar.b = i8 - pcVar2.c;
                            }
                            i9 = pcVar.c;
                            if (i9 > pcVar2.b) {
                                pcVar.c = i9 - pcVar2.c;
                            }
                        } else {
                            if (pcVarY3 != null) {
                                i6 = pcVar.b;
                                if (i6 >= pcVarY3.b) {
                                    pcVar.b = i6 - pcVarY3.c;
                                }
                                i7 = pcVar.c;
                                if (i7 >= pcVarY3.b) {
                                    pcVar.c = i7 - pcVarY3.c;
                                }
                            }
                            i4 = pcVar.b;
                            if (i4 >= pcVar2.b) {
                                pcVar.b = i4 - pcVar2.c;
                            }
                            i5 = pcVar.c;
                            if (i5 >= pcVar2.b) {
                                pcVar.c = i5 - pcVar2.c;
                            }
                        }
                        arrayList.set(size, pcVar2);
                        if (pcVar.b != pcVar.c) {
                            arrayList.set(i12, pcVar);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (pcVarY3 != null) {
                            arrayList.add(size, pcVarY3);
                        }
                    }
                }
                pcVarY3 = null;
                if (z2) {
                    arrayList.set(size, pcVar2);
                    arrayList.remove(i12);
                    vp8Var2.c(pcVar);
                } else {
                    if (z3) {
                        if (pcVarY3 != null) {
                            i10 = pcVar.b;
                            if (i10 > pcVarY3.b) {
                                pcVar.b = i10 - pcVarY3.c;
                            }
                            i11 = pcVar.c;
                            if (i11 > pcVarY3.b) {
                                pcVar.c = i11 - pcVarY3.c;
                            }
                        }
                        i8 = pcVar.b;
                        if (i8 > pcVar2.b) {
                            pcVar.b = i8 - pcVar2.c;
                        }
                        i9 = pcVar.c;
                        if (i9 > pcVar2.b) {
                            pcVar.c = i9 - pcVar2.c;
                        }
                    } else {
                        if (pcVarY3 != null) {
                            i6 = pcVar.b;
                            if (i6 >= pcVarY3.b) {
                                pcVar.b = i6 - pcVarY3.c;
                            }
                            i7 = pcVar.c;
                            if (i7 >= pcVarY3.b) {
                                pcVar.c = i7 - pcVarY3.c;
                            }
                        }
                        i4 = pcVar.b;
                        if (i4 >= pcVar2.b) {
                            pcVar.b = i4 - pcVar2.c;
                        }
                        i5 = pcVar.c;
                        if (i5 >= pcVar2.b) {
                            pcVar.c = i5 - pcVar2.c;
                        }
                    }
                    arrayList.set(size, pcVar2);
                    if (pcVar.b != pcVar.c) {
                        arrayList.set(i12, pcVar);
                    } else {
                        arrayList.remove(i12);
                    }
                    if (pcVarY3 != null) {
                        arrayList.add(size, pcVarY3);
                    }
                }
            } else if (i13 == 4) {
                int i25 = pcVar.c;
                int i26 = pcVar2.b;
                if (i25 < i26) {
                    pcVar2.b = i26 - 1;
                } else {
                    int i27 = pcVar2.c;
                    if (i25 < i26 + i27) {
                        pcVar2.c = i27 - 1;
                        pcVarY = qcVar.y(4, pcVar.b, 1);
                    }
                    i = pcVar.b;
                    i2 = pcVar2.b;
                    if (i <= i2) {
                        pcVar2.b = i2 + 1;
                    } else {
                        i3 = i2 + pcVar2.c;
                        if (i < i3) {
                            int i28 = i3 - i;
                            pcVarY2 = qcVar.y(4, i + 1, i28);
                            pcVar2.c -= i28;
                        }
                        arrayList.set(i12, pcVar);
                        if (pcVar2.c > 0) {
                            arrayList.set(size, pcVar2);
                        } else {
                            arrayList.remove(size);
                            vp8Var2.c(pcVar2);
                        }
                        if (pcVarY != null) {
                            arrayList.add(size, pcVarY);
                        }
                        if (pcVarY2 != null) {
                            arrayList.add(size, pcVarY2);
                        }
                    }
                    pcVarY2 = null;
                    arrayList.set(i12, pcVar);
                    if (pcVar2.c > 0) {
                        arrayList.set(size, pcVar2);
                    } else {
                        arrayList.remove(size);
                        vp8Var2.c(pcVar2);
                    }
                    if (pcVarY != null) {
                        arrayList.add(size, pcVarY);
                    }
                    if (pcVarY2 != null) {
                        arrayList.add(size, pcVarY2);
                    }
                }
                pcVarY = null;
                i = pcVar.b;
                i2 = pcVar2.b;
                if (i <= i2) {
                    pcVar2.b = i2 + 1;
                } else {
                    i3 = i2 + pcVar2.c;
                    if (i < i3) {
                        int i29 = i3 - i;
                        pcVarY2 = qcVar.y(4, i + 1, i29);
                        pcVar2.c -= i29;
                    }
                    arrayList.set(i12, pcVar);
                    if (pcVar2.c > 0) {
                        arrayList.set(size, pcVar2);
                    } else {
                        arrayList.remove(size);
                        vp8Var2.c(pcVar2);
                    }
                    if (pcVarY != null) {
                        arrayList.add(size, pcVarY);
                    }
                    if (pcVarY2 != null) {
                        arrayList.add(size, pcVarY2);
                    }
                }
                pcVarY2 = null;
                arrayList.set(i12, pcVar);
                if (pcVar2.c > 0) {
                    arrayList.set(size, pcVar2);
                } else {
                    arrayList.remove(size);
                    vp8Var2.c(pcVar2);
                }
                if (pcVarY != null) {
                    arrayList.add(size, pcVarY);
                }
                if (pcVarY2 != null) {
                    arrayList.add(size, pcVarY2);
                }
            }
        }
        int size2 = arrayList.size();
        for (int i30 = 0; i30 < size2; i30++) {
            pc pcVarY4 = (pc) arrayList.get(i30);
            int i31 = pcVarY4.a;
            if (i31 == 1) {
                C(pcVarY4);
            } else if (i31 == 2) {
                int i32 = pcVarY4.b;
                int i33 = pcVarY4.c + i32;
                int i34 = i32;
                byte b2 = -1;
                int i35 = 0;
                while (i34 < i33) {
                    if (fo5Var.p(i34) != null || e(i34)) {
                        if (b2 == 0) {
                            q(y(2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 1;
                    } else {
                        if (b2 == 1) {
                            C(y(2, i32, i35));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 0;
                    }
                    if (z) {
                        i34 -= i35;
                        i33 -= i35;
                        i35 = 1;
                    } else {
                        i35++;
                    }
                    i34++;
                    b2 = b;
                }
                if (i35 != pcVarY4.c) {
                    vp8Var.c(pcVarY4);
                    pcVarY4 = y(2, i32, i35);
                }
                if (b2 == 0) {
                    q(pcVarY4);
                } else {
                    C(pcVarY4);
                }
            } else if (i31 == 4) {
                int i36 = pcVarY4.b;
                int i37 = pcVarY4.c + i36;
                int i38 = i36;
                byte b3 = -1;
                int i39 = 0;
                while (i36 < i37) {
                    if (fo5Var.p(i36) != null || e(i36)) {
                        if (b3 == 0) {
                            q(y(4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 1;
                    } else {
                        if (b3 == 1) {
                            C(y(4, i38, i39));
                            i38 = i36;
                            i39 = 0;
                        }
                        b3 = 0;
                    }
                    i39++;
                    i36++;
                }
                if (i39 != pcVarY4.c) {
                    vp8Var.c(pcVarY4);
                    pcVarY4 = y(4, i38, i39);
                }
                if (b3 == 0) {
                    q(pcVarY4);
                } else {
                    C(pcVarY4);
                }
            } else if (i31 == 8) {
                C(pcVarY4);
            }
        }
        arrayList.clear();
    }

    public int E(int i) {
        if (i < ((String) this.g).length()) {
            return i;
        }
        return -1;
    }

    public void F(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pc pcVar = (pc) arrayList.get(i);
            pcVar.getClass();
            ((vp8) this.c).c(pcVar);
        }
        arrayList.clear();
    }

    public void G(Runnable runnable) {
        tcb tcbVar = (tcb) this.c;
        if (tcbVar.a.getLooper().getThread().isAlive()) {
            tcbVar.f(runnable);
        }
    }

    public void H(int i) {
        q4f.q(i >= 0);
        this.b = i;
        v(i);
    }

    public int I() {
        char cCharAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        String str = (String) this.g;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.b = i;
        return i;
    }

    public boolean J() {
        int I = I();
        String str = (String) this.g;
        if (I >= str.length() || I == -1 || str.charAt(I) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public boolean K(boolean z) {
        int iE = E(I());
        String str = (String) this.g;
        int length = str.length() - iE;
        if (length >= 4 && iE != -1) {
            for (int i = 0; i < 4; i++) {
                if ("null".charAt(i) == str.charAt(iE + i)) {
                }
            }
            if (length <= 4 || f6f.a(str.charAt(iE + 4)) != 0) {
                if (z) {
                    this.b = iE + 4;
                }
                return true;
            }
        }
        return false;
    }

    public void L(char c) {
        String str = (String) this.g;
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String strN = n();
                this.b = i;
                if (x16.d(strN, "null")) {
                    s(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        String strE = f6f.e(f6f.a(c));
        int i2 = this.b;
        int i3 = i2 > 0 ? i2 - 1 : i2;
        t(this, qz3.j("Expected ", strE, ", but had '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' instead"), i3, null, 4);
        throw null;
    }

    public int M(int i, int i2) {
        int i3;
        int i4;
        vp8 vp8Var = (vp8) this.c;
        ArrayList arrayList = (ArrayList) this.e;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pc pcVar = (pc) arrayList.get(size);
            int i5 = pcVar.a;
            int i6 = pcVar.b;
            if (i5 == 8) {
                int i7 = pcVar.c;
                if (i6 < i7) {
                    i4 = i7;
                    i3 = i6;
                } else {
                    i3 = i7;
                    i4 = i6;
                }
                if (i < i3 || i > i4) {
                    if (i < i6) {
                        if (i2 == 1) {
                            pcVar.b = i6 + 1;
                            pcVar.c = i7 + 1;
                        } else if (i2 == 2) {
                            pcVar.b = i6 - 1;
                            pcVar.c = i7 - 1;
                        }
                    }
                } else if (i3 == i6) {
                    if (i2 == 1) {
                        pcVar.c = i7 + 1;
                    } else if (i2 == 2) {
                        pcVar.c = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        pcVar.b = i6 + 1;
                    } else if (i2 == 2) {
                        pcVar.b = i6 - 1;
                    }
                    i--;
                }
            } else if (i6 <= i) {
                if (i5 == 1) {
                    i -= pcVar.c;
                } else if (i5 == 2) {
                    i += pcVar.c;
                }
            } else if (i2 == 1) {
                pcVar.b = i6 + 1;
            } else if (i2 == 2) {
                pcVar.b = i6 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            pc pcVar2 = (pc) arrayList.get(size2);
            int i8 = pcVar2.a;
            int i9 = pcVar2.c;
            if (i8 == 8) {
                if (i9 == pcVar2.b || i9 < 0) {
                    arrayList.remove(size2);
                    vp8Var.c(pcVar2);
                }
            } else if (i9 <= 0) {
                arrayList.remove(size2);
                vp8Var.c(pcVar2);
            }
        }
        return i;
    }

    public void N(Object obj) {
        Object obj2 = this.f;
        this.f = obj;
        if (obj2.equals(obj)) {
            return;
        }
        sq4 sq4Var = ((jq4) this.e).a;
        ((Integer) obj2).getClass();
        int iIntValue = ((Integer) obj).intValue();
        sq4Var.t1();
        sq4Var.z1.g.b(40, iIntValue, 0).b();
        sq4Var.A1.e(21, new ko3(iIntValue, 2));
    }

    public void O(lw3 lw3Var) {
        if (lw3Var.equals((lw3) this.e)) {
            return;
        }
        this.e = lw3Var;
        try {
            pv3 pv3Var = (pv3) this.c;
            pv3Var.a.Q(lw3Var, pv3Var.b);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r10 < r3.b) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(long r10, defpackage.yc8 r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.e
            java.util.ArrayDeque r0 = (java.util.ArrayDeque) r0
            java.lang.Object r1 = r9.f
            java.util.PriorityQueue r1 = (java.util.PriorityQueue) r1
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 == 0) goto L9f
            int r3 = r9.b
            if (r3 == 0) goto L9f
            r4 = -1
            if (r3 == r4) goto L2f
            int r3 = r1.size()
            int r5 = r9.b
            if (r3 < r5) goto L2f
            java.lang.Object r3 = r1.peek()
            db9 r3 = (defpackage.db9) r3
            java.lang.String r5 = defpackage.m1c.a
            long r5 = r3.b
            int r3 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r3 >= 0) goto L2f
            goto L9f
        L2f:
            java.lang.Object r3 = r9.d
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L3f
            yc8 r3 = new yc8
            r3.<init>()
            goto L45
        L3f:
            java.lang.Object r3 = r3.pop()
            yc8 r3 = (defpackage.yc8) r3
        L45:
            int r5 = r12.a()
            r3.J(r5)
            byte[] r5 = r12.a
            int r12 = r12.b
            byte[] r6 = r3.a
            int r7 = r3.a()
            r8 = 0
            java.lang.System.arraycopy(r5, r12, r6, r8, r7)
            java.lang.Object r12 = r9.g
            db9 r12 = (defpackage.db9) r12
            if (r12 == 0) goto L6c
            long r5 = r12.b
            int r5 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r5 != 0) goto L6c
            java.util.ArrayList r9 = r12.a
            r9.add(r3)
            return
        L6c:
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L78
            db9 r12 = new db9
            r12.<init>()
            goto L7e
        L78:
            java.lang.Object r12 = r0.pop()
            db9 r12 = (defpackage.db9) r12
        L7e:
            java.util.ArrayList r0 = r12.a
            if (r2 == 0) goto L83
            r8 = 1
        L83:
            defpackage.q4f.f(r8)
            boolean r2 = r0.isEmpty()
            defpackage.q4f.q(r2)
            r12.b = r10
            r0.add(r3)
            r1.add(r12)
            r9.g = r12
            int r10 = r9.b
            if (r10 == r4) goto L9e
            r9.v(r10)
        L9e:
            return
        L9f:
            java.lang.Object r9 = r9.c
            eb9 r9 = (defpackage.eb9) r9
            r9.f(r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc.a(long, yc8):void");
    }

    public boolean b(tx3 tx3Var) {
        Map mapSingletonMap;
        ey3 ey3Var = tx3Var.b;
        this.g = null;
        String str = tx3Var.a;
        pv3 pv3Var = (pv3) this.c;
        if (str.equals(((jw3) pv3Var.a.d).a.a)) {
            return true;
        }
        kw3 kw3Var = ((lw3) this.d).a;
        if (kw3Var == null || kw3Var.a != ey3Var || !x16.d(kw3Var.b, str)) {
            kw3Var = null;
        }
        if (kw3Var == null || kw3Var.c < 2) {
            this.g = tx3Var;
            int i = kw3Var != null ? kw3Var.c : 0;
            this.b = i;
            O(lw3.a((lw3) this.e, new kw3(ey3Var, str, i + 1), null, 2));
            return true;
        }
        qp2 qp2Var = pv3Var.a;
        qp2Var.w(ey3Var);
        qp2Var.L();
        Map map = ((lw3) this.e).b;
        sx3 sx3VarA = tx3Var.a();
        map.getClass();
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(ey3Var, sx3VarA);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(ey3Var, sx3VarA);
            mapSingletonMap = linkedHashMap;
        }
        O(new lw3(null, mapSingletonMap));
        this.f = kw3Var;
        return false;
    }

    public int c(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.f).append((char) (w(i + 3, charSequence) + (w(i, charSequence) << 12) + (w(i + 1, charSequence) << 8) + (w(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return c(this.b, charSequence);
        }
        t(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public boolean d() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        String str = (String) this.g;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i++;
        }
        this.b = i;
        return false;
    }

    public boolean e(int i) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            pc pcVar = (pc) arrayList.get(i2);
            int i3 = pcVar.a;
            if (i3 != 8) {
                if (i3 == 1) {
                    int i4 = pcVar.b;
                    int i5 = pcVar.c + i4;
                    while (i4 < i5) {
                        if (u(i4, i2 + 1) == i) {
                            return true;
                        }
                        i4++;
                    }
                } else {
                    continue;
                }
            } else {
                if (u(pcVar.c, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void f(int i, String str) {
        String str2 = (String) this.g;
        if (str2.length() - i < str.length()) {
            t(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                t(this, "Expected valid boolean literal prefix, but had '" + n() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public String g() {
        String string;
        StringBuilder sb = (StringBuilder) this.f;
        String str = (String) this.g;
        j('\"');
        int i = this.b;
        int iM = d4b.M(str, '\"', i, 4);
        if (iM == -1) {
            n();
            int i2 = this.b;
            t(this, by8.m("Expected quotation mark '\"', but had '", (i2 == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
            throw null;
        }
        int i3 = i;
        while (i3 < iM) {
            if (str.charAt(i3) == '\\') {
                int iE = this.b;
                char cCharAt = str.charAt(i3);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        sb.append((CharSequence) str, iE, i3);
                        int iE2 = E(i3 + 1);
                        if (iE2 == -1) {
                            t(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iC = iE2 + 1;
                        char cCharAt2 = str.charAt(iE2);
                        if (cCharAt2 == 'u') {
                            iC = c(iC, str);
                        } else {
                            char c = cCharAt2 < 'u' ? ap1.a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                t(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            sb.append(c);
                        }
                        iE = E(iC);
                        if (iE == -1) {
                            t(this, "Unexpected EOF", iE, null, 4);
                            throw null;
                        }
                    } else {
                        i3++;
                        if (i3 >= str.length()) {
                            sb.append((CharSequence) str, iE, i3);
                            iE = E(i3);
                            if (iE == -1) {
                                t(this, "Unexpected EOF", iE, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = str.charAt(i3);
                    }
                    i3 = iE;
                    z = true;
                    cCharAt = str.charAt(i3);
                }
                if (z) {
                    sb.append((CharSequence) str, iE, i3);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    string = string2;
                } else {
                    string = str.subSequence(iE, i3).toString();
                }
                this.b = i3 + 1;
                return string;
            }
            i3++;
        }
        this.b = iM + 1;
        return str.substring(i, iM);
    }

    public byte h() {
        String str = (String) this.g;
        int i = this.b;
        while (i != -1 && i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                return f6f.a(cCharAt);
            }
            i = i2;
        }
        this.b = str.length();
        return (byte) 10;
    }

    public byte i(byte b) {
        String str = (String) this.g;
        byte bH = h();
        if (bH == b) {
            return bH;
        }
        String strE = f6f.e(b);
        int i = this.b;
        int i2 = i > 0 ? i - 1 : i;
        t(this, qz3.j("Expected ", strE, ", but had '", (i == str.length() || i2 < 0) ? "EOF" : String.valueOf(str.charAt(i2)), "' instead"), i2, null, 4);
        throw null;
    }

    public void j(char c) {
        int i = this.b;
        if (i == -1) {
            L(c);
            throw null;
        }
        String str = (String) this.g;
        while (i < str.length()) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                if (cCharAt == c) {
                    return;
                }
                L(c);
                throw null;
            }
            i = i2;
        }
        this.b = -1;
        L(c);
        throw null;
    }

    public long k() {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        double dPow;
        int iE = E(I());
        String str = (String) this.g;
        if (iE >= str.length() || iE == -1) {
            t(this, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iE) == '\"') {
            iE++;
            if (iE == str.length()) {
                t(this, "EOF", 0, null, 6);
                throw null;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iE;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j2 = 0;
        long j3 = 0;
        while (true) {
            if (i == str.length()) {
                z2 = z;
                z3 = z5;
                break;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt != 'e' && cCharAt != 'E') || z5) {
                z2 = z;
                if (cCharAt == '-' && z5) {
                    if (i == iE) {
                        t(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z = z2;
                    z4 = false;
                } else if (cCharAt != '+' || !z5) {
                    z3 = z5;
                    if (cCharAt != '-') {
                        if (f6f.a(cCharAt) != 0) {
                            break;
                        }
                        int i2 = i + 1;
                        int i3 = cCharAt - '0';
                        if (i3 < 0 || i3 >= 10) {
                            t(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                            throw null;
                        }
                        if (z3) {
                            j2 = (j2 * 10) + ((long) i3);
                        } else {
                            j3 = (j3 * 10) - ((long) i3);
                            if (j3 > 0) {
                                t(this, "Numeric value overflow", 0, null, 6);
                                throw null;
                            }
                        }
                        i = i2;
                        z = z2;
                        z5 = z3;
                    } else {
                        if (i != iE) {
                            t(this, "Unexpected symbol '-' in numeric literal", i, null, 4);
                            throw null;
                        }
                        i++;
                        z = z2;
                        z5 = z3;
                        z6 = true;
                    }
                } else {
                    if (i == iE) {
                        t(this, "Unexpected symbol '+' in numeric literal", i, null, 4);
                        throw null;
                    }
                    i++;
                    z = z2;
                    z4 = true;
                }
            } else {
                if (i == iE) {
                    t(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", i, null, 4);
                    throw null;
                }
                i++;
                z4 = true;
                z5 = true;
            }
        }
        boolean z7 = i != iE;
        if (iE == i || (z6 && iE == i - 1)) {
            t(this, "Expected numeric literal", i, null, 4);
            throw null;
        }
        if (z2) {
            if (!z7) {
                t(this, "EOF", 0, null, 6);
                throw null;
            }
            if (str.charAt(i) != '\"') {
                t(this, "Expected closing quotation mark", i, null, 4);
                throw null;
            }
            i++;
        }
        this.b = i;
        long j4 = j3;
        if (z3) {
            double d = j4;
            if (!z4) {
                dPow = Math.pow(10.0d, -j2);
            } else {
                if (!z4) {
                    d21.g();
                    return 0L;
                }
                dPow = Math.pow(10.0d, j2);
            }
            double d2 = d * dPow;
            if (d2 > 9.223372036854776E18d || d2 < -9.223372036854776E18d) {
                t(this, "Numeric value overflow", 0, null, 6);
                throw null;
            }
            if (Math.floor(d2) != d2) {
                t(this, "Can't convert " + d2 + " to Long", 0, null, 6);
                throw null;
            }
            j = (long) d2;
        } else {
            j = j4;
        }
        if (z6) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        t(this, "Numeric value overflow", 0, null, 6);
        throw null;
    }

    public void l() {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fo5) this.f).n((pc) arrayList.get(i));
        }
        F(arrayList);
        this.b = 0;
    }

    public String m() {
        String str = (String) this.e;
        if (str == null) {
            return g();
        }
        str.getClass();
        this.e = null;
        return str;
    }

    public String n() {
        String string;
        StringBuilder sb = (StringBuilder) this.f;
        String str = (String) this.g;
        String str2 = (String) this.e;
        if (str2 != null) {
            str2.getClass();
            this.e = null;
            return str2;
        }
        int I = I();
        if (I >= str.length() || I == -1) {
            t(this, "EOF", I, null, 4);
            throw null;
        }
        byte bA = f6f.a(str.charAt(I));
        if (bA == 1) {
            return m();
        }
        if (bA != 0) {
            t(this, "Expected beginning of the string, but got " + str.charAt(I), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (f6f.a(str.charAt(I)) == 0) {
            I++;
            if (I >= str.length()) {
                sb.append((CharSequence) str, this.b, I);
                int iE = E(I);
                if (iE == -1) {
                    this.b = I;
                    sb.append((CharSequence) str, 0, 0);
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                I = iE;
                z = true;
            }
        }
        int i = this.b;
        if (z) {
            sb.append((CharSequence) str, i, I);
            String string3 = sb.toString();
            sb.setLength(0);
            string = string3;
        } else {
            string = str.subSequence(i, I).toString();
        }
        this.b = I;
        return string;
    }

    public String o() {
        String strN = n();
        if (!x16.d(strN, "null") || ((String) this.g).charAt(this.b - 1) == '\"') {
            return strN;
        }
        t(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    public void p() {
        fo5 fo5Var = (fo5) this.f;
        l();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pc pcVar = (pc) arrayList.get(i);
            int i2 = pcVar.a;
            if (i2 == 1) {
                fo5Var.n(pcVar);
                fo5Var.D(pcVar.b, pcVar.c);
            } else if (i2 == 2) {
                fo5Var.n(pcVar);
                int i3 = pcVar.b;
                int i4 = pcVar.c;
                RecyclerView recyclerView = (RecyclerView) fo5Var.a;
                recyclerView.Q(i3, i4, true);
                recyclerView.y2 = true;
                recyclerView.v2.c += i4;
            } else if (i2 == 4) {
                fo5Var.n(pcVar);
                fo5Var.A(pcVar.b, pcVar.c);
            } else if (i2 == 8) {
                fo5Var.n(pcVar);
                fo5Var.E(pcVar.b, pcVar.c);
            }
        }
        F(arrayList);
        this.b = 0;
    }

    public void q(pc pcVar) {
        int i;
        vp8 vp8Var = (vp8) this.c;
        int i2 = pcVar.a;
        if (i2 == 1 || i2 == 8) {
            in3.n("should not dispatch add or move for pre layout");
            return;
        }
        int iM = M(pcVar.b, i2);
        int i3 = pcVar.b;
        int i4 = pcVar.a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                cp4.m(pcVar, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < pcVar.c; i6++) {
            int iM2 = M((i * i6) + pcVar.b, pcVar.a);
            int i7 = pcVar.a;
            if (i7 == 2 ? iM2 != iM : !(i7 == 4 && iM2 == iM + 1)) {
                pc pcVarY = y(i7, iM, i5);
                r(pcVarY, i3);
                vp8Var.c(pcVarY);
                if (pcVar.a == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iM = iM2;
            } else {
                i5++;
            }
        }
        vp8Var.c(pcVar);
        if (i5 > 0) {
            pc pcVarY2 = y(pcVar.a, iM, i5);
            r(pcVarY2, i3);
            vp8Var.c(pcVarY2);
        }
    }

    public void r(pc pcVar, int i) {
        fo5 fo5Var = (fo5) this.f;
        fo5Var.n(pcVar);
        int i2 = pcVar.a;
        if (i2 != 2) {
            if (i2 == 4) {
                fo5Var.A(i, pcVar.c);
                return;
            } else {
                in3.n("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i3 = pcVar.c;
        RecyclerView recyclerView = (RecyclerView) fo5Var.a;
        recyclerView.Q(i, i3, true);
        recyclerView.y2 = true;
        recyclerView.v2.c += i3;
    }

    public void s(int i, String str, String str2) {
        String strA = ((m5f) this.d).a();
        String str3 = (String) this.g;
        str3.getClass();
        throw new JsonDecodingException(jde.c(i, str, strA, str2, ((w76) this.c).k ? jde.f(i, str3).toString() : null));
    }

    public String toString() {
        switch (this.a) {
            case 6:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.g);
                sb.append("', currentPosition=");
                return by8.n(sb, this.b, ')');
            default:
                return super.toString();
        }
    }

    public int u(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.e;
        int size = arrayList.size();
        while (i2 < size) {
            pc pcVar = (pc) arrayList.get(i2);
            int i3 = pcVar.a;
            int i4 = pcVar.b;
            if (i3 == 8) {
                if (i4 == i) {
                    i = pcVar.c;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (pcVar.c <= i) {
                        i++;
                    }
                }
            } else if (i4 > i) {
                continue;
            } else if (i3 == 2) {
                int i5 = pcVar.c;
                if (i < i4 + i5) {
                    return -1;
                }
                i -= i5;
            } else if (i3 == 1) {
                i += pcVar.c;
            }
            i2++;
        }
        return i;
    }

    public void v(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.f;
        while (priorityQueue.size() > i) {
            db9 db9Var = (db9) priorityQueue.poll();
            String str = m1c.a;
            int i2 = 0;
            while (true) {
                arrayList = db9Var.a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((eb9) this.c).f(db9Var.b, (yc8) arrayList.get(i2));
                ((ArrayDeque) this.d).push((yc8) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            db9 db9Var2 = (db9) this.g;
            if (db9Var2 != null && db9Var2.b == db9Var.b) {
                this.g = null;
            }
            ((ArrayDeque) this.e).push(db9Var);
        }
    }

    public int w(int i, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        t(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public boolean x() {
        return ((ArrayList) this.d).size() > 0;
    }

    public pc y(int i, int i2, int i3) {
        pc pcVar = (pc) ((vp8) this.c).g();
        if (pcVar != null) {
            pcVar.a = i;
            pcVar.b = i2;
            pcVar.c = i3;
            return pcVar;
        }
        pc pcVar2 = new pc();
        pcVar2.a = i;
        pcVar2.b = i2;
        pcVar2.c = i3;
        return pcVar2;
    }

    public String z(String str, boolean z) {
        str.getClass();
        int i = this.b;
        try {
            if (h() == 6 && x16.d(B(z), str)) {
                this.e = null;
                if (h() == 5) {
                    return B(z);
                }
            }
            return null;
        } finally {
            this.b = i;
            this.e = null;
        }
    }

    public qc(eb9 eb9Var) {
        this.a = 4;
        this.c = eb9Var;
        this.d = new ArrayDeque();
        this.e = new ArrayDeque();
        this.f = new PriorityQueue();
        this.b = -1;
    }

    public qc(fo5 fo5Var) {
        this.a = 0;
        this.c = new vp8(30);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.b = 0;
        this.f = fo5Var;
        this.g = new e96(this, 8);
    }

    public qc(Object obj, Looper looper, Looper looper2, pcb pcbVar, jq4 jq4Var) {
        this.a = 1;
        this.c = pcbVar.a(looper, null);
        this.d = pcbVar.a(looper2, null);
        this.f = obj;
        this.g = obj;
        this.e = jq4Var;
    }

    public qc(String str, w76 w76Var) {
        this.a = 6;
        str.getClass();
        this.c = w76Var;
        this.d = new m5f(w76Var);
        this.f = new StringBuilder();
        this.g = str;
    }

    public qc() {
        this.a = 5;
        this.c = new pl5[32];
        this.d = new float[32];
        this.e = new byte[32];
        er7 er7Var = nt9.a;
        this.f = new er7();
        this.g = new er7();
    }

    public qc(Context context, kotlinx.coroutines.CoroutineScope ec3Var) {
        this.a = 2;
        this.c = context;
        this.d = ec3Var;
        this.e = new HashMap();
        this.f = new xa3(16, 0.75f, true, 0);
        this.g = new mk4(1);
    }
}
