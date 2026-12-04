package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ql implements yq3, View.OnAttachStateChangeListener {
    public final b2 A1;
    public bq7 X;
    public long Y;
    public final bq7 Z;
    public final vk a;
    public final lk b;
    public wy0 c;
    public final ArrayList d = new ArrayList();
    public ll e = ll.a;
    public boolean f = true;
    public final r11 g = uhe.a(1, null, null, 6);
    public lba y1;
    public boolean z1;

    public ql(vk vkVar, lk lkVar) {
        this.a = vkVar;
        this.b = lkVar;
        new Handler(Looper.getMainLooper());
        bq7 bq7Var = hw5.a;
        bq7Var.getClass();
        this.X = bq7Var;
        this.Z = new bq7();
        this.y1 = new lba(vkVar.getSemanticsOwner().a(), bq7Var);
        this.A1 = new b2(this, 2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (defpackage.k1f.c(100, r0) == r4) goto L33;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0083 -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.mc3 r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.ol
            if (r0 == 0) goto L13
            r0 = r9
            ol r0 = (defpackage.ol) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ol r0 = new ol
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 1
            af3 r4 = defpackage.af3.a
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2d
            m11 r1 = r0.a
            defpackage.ac5.d(r9)
        L2b:
            r9 = r1
            goto L44
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.in3.j(r8)
            r8 = 0
            return r8
        L34:
            m11 r1 = r0.a
            defpackage.ac5.d(r9)
            goto L52
        L3a:
            defpackage.ac5.d(r9)
            m11 r9 = new m11
            r11 r1 = r8.g
            r9.<init>(r1)
        L44:
            r0.a = r9
            r0.d = r3
            java.lang.Object r1 = r9.b(r0)
            if (r1 != r4) goto L4f
            goto L85
        L4f:
            r7 = r1
            r1 = r9
            r9 = r7
        L52:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r1.c()
            boolean r9 = r8.e()
            if (r9 == 0) goto L66
            r8.f()
        L66:
            vk r9 = r8.a
            android.os.Handler r9 = r9.getHandler()
            boolean r5 = r8.z1
            if (r5 != 0) goto L79
            if (r9 == 0) goto L79
            r8.z1 = r3
            b2 r5 = r8.A1
            r9.post(r5)
        L79:
            r0.a = r1
            r0.d = r2
            r5 = 100
            java.lang.Object r9 = defpackage.k1f.c(r5, r0)
            if (r9 != r4) goto L2b
        L85:
            return r4
        L86:
            kxb r8 = defpackage.kxb.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql.a(mc3):java.lang.Object");
    }

    public final void b(gw5 gw5Var) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long[] jArr3;
        lba lbaVar;
        int i3;
        String str;
        long j3;
        String str2;
        gw5 gw5Var2 = gw5Var;
        int[] iArr3 = gw5Var2.b;
        long[] jArr4 = gw5Var2.a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr4[i4];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((j4 & 255) < 128) {
                        int i8 = iArr3[(i4 << 3) + i7];
                        c = c2;
                        lba lbaVar2 = (lba) this.Z.b(i8);
                        mba mbaVar = (mba) gw5Var2.b(i8);
                        kba kbaVar = mbaVar != null ? mbaVar.a : null;
                        if (kbaVar == null) {
                            throw je3.s("no value for specified key");
                        }
                        j2 = j5;
                        int i9 = kbaVar.f;
                        dr7 dr7Var = kbaVar.d.a;
                        String str3 = "Invalid content capture ID";
                        if (lbaVar2 != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j = j4;
                            i = i7;
                            Object[] objArr = dr7Var.b;
                            long[] jArr5 = dr7Var.a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j6 = jArr5[i10];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        int i12 = 0;
                                        while (i12 < i11) {
                                            if ((j6 & 255) < 128) {
                                                sba sbaVar = (sba) objArr2[(i10 << 3) + i12];
                                                i3 = i12;
                                                sba sbaVar2 = pba.C;
                                                if (x16.d(sbaVar, sbaVar2)) {
                                                    Object objG = lbaVar2.a.a.g(sbaVar2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    ou ouVar = list != null ? (ou) zs2.J(list) : null;
                                                    Object objG2 = dr7Var.g(sbaVar2);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    ou ouVar2 = list2 != null ? (ou) zs2.J(list2) : null;
                                                    if (!x16.d(ouVar, ouVar2)) {
                                                        String strValueOf = String.valueOf(ouVar2);
                                                        wy0 wy0Var = this.c;
                                                        if (wy0Var != null) {
                                                            AutofillId autofillIdG = wy0Var.g(i9);
                                                            if (autofillIdG == null) {
                                                                throw je3.s("Invalid content capture ID");
                                                            }
                                                            ((ContentCaptureSession) wy0Var.b).notifyViewTextChanged(autofillIdG, strValueOf);
                                                        }
                                                    }
                                                }
                                                j6 >>= 8;
                                                i12 = i3 + 1;
                                                lbaVar2 = lbaVar2;
                                                jArr6 = jArr6;
                                            } else {
                                                i3 = i12;
                                            }
                                            j6 >>= 8;
                                            i12 = i3 + 1;
                                            lbaVar2 = lbaVar2;
                                            jArr6 = jArr6;
                                        }
                                        jArr3 = jArr6;
                                        lbaVar = lbaVar2;
                                        if (i11 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        lbaVar = lbaVar2;
                                    }
                                    if (i10 == length2) {
                                        break;
                                    }
                                    i10++;
                                    objArr = objArr2;
                                    lbaVar2 = lbaVar;
                                    jArr5 = jArr3;
                                }
                            }
                        } else {
                            Object[] objArr3 = dr7Var.b;
                            long[] jArr7 = dr7Var.a;
                            int i13 = i5;
                            int length3 = jArr7.length - 2;
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            if (length3 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j7 = jArr7[i14];
                                    j = j4;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j7 & 255) < 128) {
                                                j3 = j7;
                                                sba sbaVar3 = (sba) objArr3[(i14 << 3) + i16];
                                                sba sbaVar4 = pba.C;
                                                if (x16.d(sbaVar3, sbaVar4)) {
                                                    Object objG3 = dr7Var.g(sbaVar4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    String strValueOf2 = String.valueOf(list3 != null ? (ou) zs2.J(list3) : null);
                                                    wy0 wy0Var2 = this.c;
                                                    if (wy0Var2 != null) {
                                                        str2 = str3;
                                                        AutofillId autofillIdG2 = wy0Var2.g(i9);
                                                        if (autofillIdG2 == null) {
                                                            throw je3.s(str2);
                                                        }
                                                        ((ContentCaptureSession) wy0Var2.b).notifyViewTextChanged(autofillIdG2, strValueOf2);
                                                    }
                                                }
                                                j7 = j3 >> i13;
                                                i16++;
                                                i7 = i7;
                                                str3 = str2;
                                            } else {
                                                j3 = j7;
                                            }
                                            str2 = str3;
                                            j7 = j3 >> i13;
                                            i16++;
                                            i7 = i7;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        i = i7;
                                        if (i15 != i13) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                        i = i7;
                                    }
                                    if (i14 == length3) {
                                        break;
                                    }
                                    i14++;
                                    j4 = j;
                                    i7 = i;
                                    str3 = str;
                                    i13 = 8;
                                }
                            } else {
                                j = j4;
                                i = i7;
                            }
                        }
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i7;
                        i2 = i5;
                    }
                    j4 = j >> i2;
                    i7 = i + 1;
                    gw5Var2 = gw5Var;
                    i5 = i2;
                    c2 = c;
                    j5 = j2;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i6 != i5) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i4 == length) {
                return;
            }
            i4++;
            gw5Var2 = gw5Var;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    public final void c(kba kbaVar, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        kbaVar.getClass();
        List listJ = kba.j(4, kbaVar);
        int size = listJ.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listJ.get(i2);
            if (d().a(((kba) obj).f)) {
                q75Var.invoke(Integer.valueOf(i), obj);
                i++;
            }
        }
    }

    public final gw5 d() {
        if (this.f) {
            this.f = false;
            this.X = g0f.b(this.a.getSemanticsOwner(), jb.B1);
            this.Y = System.currentTimeMillis();
        }
        return this.X;
    }

    public final boolean e() {
        return this.c != null;
    }

    public final void f() {
        wy0 wy0Var = this.c;
        if (wy0Var == null) {
            return;
        }
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) wy0Var.b;
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bb3 bb3Var = (bb3) arrayList.get(i);
            int iOrdinal = bb3Var.c.ordinal();
            if (iOrdinal == 0) {
                r87 r87Var = bb3Var.d;
                if (r87Var != null) {
                    contentCaptureSession.notifyViewAppeared((ViewStructure) r87Var.b);
                }
            } else if (iOrdinal != 1) {
                d21.g();
                return;
            } else {
                AutofillId autofillIdG = wy0Var.g(bb3Var.a);
                if (autofillIdG != null) {
                    contentCaptureSession.notifyViewDisappeared(autofillIdG);
                }
            }
        }
        contentCaptureSession.notifyViewsDisappeared(((View) wy0Var.c).getAutofillId(), new long[]{Long.MIN_VALUE});
        arrayList.clear();
    }

    public final void g(kba kbaVar, lba lbaVar) {
        int i = 0;
        c(kbaVar, new pl(i, lbaVar, this));
        List listJ = kba.j(4, kbaVar);
        int size = listJ.size();
        while (i < size) {
            kba kbaVar2 = (kba) listJ.get(i);
            gw5 gw5VarD = d();
            int i2 = kbaVar2.f;
            if (gw5VarD.a(i2)) {
                bq7 bq7Var = this.Z;
                if (bq7Var.a(i2)) {
                    Object objB = bq7Var.b(i2);
                    if (objB == null) {
                        throw je3.s("node not present in pruned tree before this change");
                    }
                    g(kbaVar2, (lba) objB);
                } else {
                    continue;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:94:0x0178  */
    public final void h(int i, kba kbaVar) {
        Function1 function1;
        q69 q69VarA;
        r87 r87Var;
        String strG;
        Function1 function2;
        if (e()) {
            dr7 dr7Var = kbaVar.d.a;
            Object objG = dr7Var.g(pba.E);
            if (objG == null) {
                objG = null;
            }
            Boolean bool = (Boolean) objG;
            if (this.e == ll.a && x16.d(bool, Boolean.TRUE)) {
                Object objG2 = dr7Var.g(eba.m);
                if (objG2 == null) {
                    objG2 = null;
                }
                v4 v4Var = (v4) objG2;
                if (v4Var != null && (function2 = (Function1) v4Var.b) != null) {
                }
            } else if (this.e == ll.b && x16.d(bool, Boolean.FALSE)) {
                Object objG3 = dr7Var.g(eba.m);
                if (objG3 == null) {
                    objG3 = null;
                }
                v4 v4Var2 = (v4) objG3;
                if (v4Var2 != null && (function1 = (Function1) v4Var2.b) != null) {
                }
            }
            int i2 = kbaVar.f;
            wy0 wy0Var = this.c;
            if (wy0Var == null) {
                r87Var = null;
            } else {
                AutofillId autofillId = this.a.getAutofillId();
                kba kbaVarL = kbaVar.l();
                int i3 = kbaVar.f;
                if (kbaVarL == null || (autofillId = wy0Var.g(kbaVarL.f)) != null) {
                    ViewStructure viewStructureNewVirtualViewStructure = ((ContentCaptureSession) wy0Var.b).newVirtualViewStructure(autofillId, i3);
                    r87 r87Var2 = new r87(viewStructureNewVirtualViewStructure, 26);
                    fba fbaVar = kbaVar.d;
                    sba sbaVar = pba.L;
                    dr7 dr7Var2 = fbaVar.a;
                    if (dr7Var2.c(sbaVar)) {
                        r87Var = null;
                    } else {
                        Bundle extras = viewStructureNewVirtualViewStructure.getExtras();
                        if (extras != null) {
                            extras.putLong("android.view.contentcapture.EventTimestamp", this.Y);
                            extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                        }
                        Object objG4 = dr7Var2.g(pba.A);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        String str = (String) objG4;
                        if (str != null) {
                            viewStructureNewVirtualViewStructure.setId(i3, null, null, str);
                        }
                        Object objG5 = dr7Var2.g(pba.n);
                        if (objG5 == null) {
                            objG5 = null;
                        }
                        if (((Boolean) objG5) != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.ViewGroup");
                        }
                        Object objG6 = dr7Var2.g(pba.C);
                        if (objG6 == null) {
                            objG6 = null;
                        }
                        List list = (List) objG6;
                        if (list != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.TextView");
                            viewStructureNewVirtualViewStructure.setText(er6.a(list, "\n", null, 62));
                        }
                        Object objG7 = dr7Var2.g(pba.G);
                        if (objG7 == null) {
                            objG7 = null;
                        }
                        ou ouVar = (ou) objG7;
                        if (ouVar != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.EditText");
                            viewStructureNewVirtualViewStructure.setText(ouVar);
                        }
                        Object objG8 = dr7Var2.g(pba.a);
                        if (objG8 == null) {
                            objG8 = null;
                        }
                        List list2 = (List) objG8;
                        if (list2 != null) {
                            viewStructureNewVirtualViewStructure.setContentDescription(er6.a(list2, "\n", null, 62));
                        }
                        Object objG9 = dr7Var2.g(pba.z);
                        if (objG9 == null) {
                            objG9 = null;
                        }
                        bg9 bg9Var = (bg9) objG9;
                        if (bg9Var != null && (strG = t7e.g(bg9Var.a)) != null) {
                            viewStructureNewVirtualViewStructure.setClassName(strG);
                        }
                        jkb jkbVarE = t7e.e(fbaVar);
                        if (jkbVarE != null) {
                            ikb ikbVar = jkbVarE.a;
                            mlb mlbVar = ikbVar.b;
                            jz3 jz3Var = ikbVar.g;
                            viewStructureNewVirtualViewStructure.setTextStyle(jz3Var.d0() * jz3Var.c() * olb.c(mlbVar.a.b), 0, 0, 0);
                        }
                        kz7 kz7VarD = kbaVar.d();
                        if (kz7VarD == null) {
                            q69VarA = q69.e;
                        } else {
                            kz7 kz7Var = kz7VarD.b1().B1 ? kz7VarD : null;
                            if (kz7Var != null) {
                                q69VarA = kbaVar.a(kz7Var);
                            } else {
                                q69VarA = q69.e;
                            }
                        }
                        float f = q69VarA.a;
                        float f2 = q69VarA.b;
                        viewStructureNewVirtualViewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (q69VarA.c - f), (int) (q69VarA.d - f2));
                        r87Var = r87Var2;
                    }
                } else {
                    r87Var = null;
                }
            }
            if (r87Var != null) {
                this.d.add(new bb3(i2, this.Y, cb3.a, r87Var));
            }
            c(kbaVar, new c2(this, 1));
        }
    }

    public final void i(kba kbaVar) {
        if (e()) {
            this.d.add(new bb3(kbaVar.f, this.Y, cb3.b, null));
            List listJ = kba.j(4, kbaVar);
            int size = listJ.size();
            for (int i = 0; i < size; i++) {
                i((kba) listJ.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void j() {
        bq7 bq7Var = this.Z;
        bq7Var.c();
        gw5 gw5VarD = d();
        int[] iArr = gw5VarD.b;
        Object[] objArr = gw5VarD.c;
        long[] jArr = gw5VarD.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            bq7Var.i(iArr[i4], new lba(((mba) objArr[i4]).a, d()));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i != length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.y1 = new lba(this.a.getSemanticsOwner().a(), d());
    }

    @Override // defpackage.yq3
    public final void onStart(rn6 rn6Var) {
        this.c = (wy0) this.b.invoke();
        h(-1, this.a.getSemanticsOwner().a());
        f();
    }

    @Override // defpackage.yq3
    public final void onStop(rn6 rn6Var) {
        i(this.a.getSemanticsOwner().a());
        f();
        this.c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.a.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.A1);
        this.c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
