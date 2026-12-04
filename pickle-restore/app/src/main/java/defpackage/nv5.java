package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.j;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class nv5 extends tr2 implements Runnable, v28, View.OnAttachStateChangeListener {
    public final dq7 X;
    public final tq7 Y;
    public final SnapshotStateList Z;
    public boolean d;
    public int e;
    public efc f;
    public final dr7 g;

    public nv5() {
        super(1);
        dr7 dr7Var = new dr7(9);
        kfc.a.getClass();
        dr7Var.m(jfc.b, new agc("caption bar"));
        dr7Var.m(jfc.c, new agc("display cutout"));
        dr7Var.m(jfc.d, new agc("ime"));
        dr7Var.m(jfc.e, new agc("mandatory system gestures"));
        dr7Var.m(jfc.f, new agc("navigation bars"));
        dr7Var.m(jfc.g, new agc("status bars"));
        dr7Var.m(jfc.h, new agc("system gestures"));
        dr7Var.m(jfc.i, new agc("tappable element"));
        dr7Var.m(jfc.j, new agc("waterfall"));
        this.g = dr7Var;
        this.X = j.c(0);
        this.Y = new tq7(4);
        this.Z = new SnapshotStateList();
    }

    public final void Q(efc efcVar) {
        char c;
        char c2;
        int i;
        char c3;
        int i2;
        int i3;
        long j;
        int i4;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i5;
        bq7 bq7Var = mfc.a;
        int[] iArr2 = bq7Var.b;
        Object[] objArr3 = bq7Var.c;
        long[] jArr2 = bq7Var.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            i2 = 0;
            i3 = 0;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i6];
                i = 1;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    c3 = '0';
                    while (i9 < i8) {
                        if ((j2 & 255) < 128) {
                            int i10 = (i6 << 3) + i9;
                            int i11 = iArr2[i10];
                            kfc kfcVar = (kfc) objArr3[i10];
                            jv5 jv5VarI = efcVar.a.i(i11);
                            long j3 = (((long) jv5VarI.a) << 48) | (((long) jv5VarI.b) << 32) | (((long) jv5VarI.c) << 16) | ((long) jv5VarI.d);
                            Object objG = this.g.g(kfcVar);
                            objG.getClass();
                            agc agcVar = (agc) objG;
                            if (!txe.f(j3, agcVar.h)) {
                                agcVar.h = j3;
                                i2 = 1;
                                if (!txe.f(j3, 0L)) {
                                    i3 = 1;
                                }
                            }
                            if (i11 != 8) {
                                jv5 jv5VarJ = efcVar.a.j(i11);
                                objArr2 = objArr3;
                                long j4 = (((long) jv5VarJ.b) << 32) | (((long) jv5VarJ.a) << 48) | (((long) jv5VarJ.c) << 16) | ((long) jv5VarJ.d);
                                if (!txe.f(agcVar.i, j4)) {
                                    agcVar.i = j4;
                                    i2 = 1;
                                    if (!txe.f(j4, 0L)) {
                                        i3 = 1;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            ((jra) agcVar.a).setValue(Boolean.valueOf(efcVar.a.u(i11)));
                            i5 = 8;
                        } else {
                            objArr2 = objArr3;
                            i5 = i7;
                        }
                        j2 >>= i5;
                        i9++;
                        i7 = i5;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            i = 1;
            c3 = '0';
            i2 = 0;
            i3 = 0;
        }
        k54 k54VarH = efcVar.a.h();
        if (k54VarH == null) {
            j = 0;
        } else {
            jv5 jv5VarA = k54VarH.a();
            j = (((long) jv5VarA.a) << c3) | (((long) jv5VarA.b) << c2) | (((long) jv5VarA.c) << c) | ((long) jv5VarA.d);
        }
        dr7 dr7Var = this.g;
        kfc.a.getClass();
        Object objG2 = dr7Var.g(jfc.j);
        objG2.getClass();
        agc agcVar2 = (agc) objG2;
        ((jra) agcVar2.a).setValue(Boolean.valueOf(!txe.f(j, 0L)));
        if (!txe.f(agcVar2.h, j)) {
            agcVar2.h = j;
            agcVar2.i = j;
            i2 = i;
            if (!txe.f(j, 0L)) {
                i3 = i2;
            }
        }
        if (k54VarH == null) {
            tq7 tq7Var = this.Y;
            if (tq7Var.b > 0) {
                tq7Var.d();
                this.Z.clear();
                i2 = i;
            }
        } else {
            List<Rect> boundingRects = k54VarH.a.getBoundingRects();
            int size = boundingRects.size();
            tq7 tq7Var2 = this.Y;
            if (size < tq7Var2.b) {
                tq7Var2.l(boundingRects.size(), this.Y.b);
                this.Z.a(boundingRects.size(), this.Z.size());
                i2 = i;
            } else {
                int size2 = boundingRects.size() - this.Y.b;
                int i12 = 0;
                while (i12 < size2) {
                    tq7 tq7Var3 = this.Y;
                    tq7Var3.a(j.f(boundingRects.get(tq7Var3.b)));
                    this.Z.add(new ou5("display cutout rect " + this.Y.b));
                    i12++;
                    i2 = i;
                }
            }
            int size3 = boundingRects.size();
            for (int i13 = 0; i13 < size3; i13++) {
                Rect rect = boundingRects.get(i13);
                androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) this.Y.f(i13);
                if (!x16.d(lr7Var.getValue(), rect)) {
                    lr7Var.setValue(rect);
                    i2 = i;
                }
            }
            if (!boundingRects.isEmpty()) {
                i3 = i;
            }
        }
        if ((i3 == 0 && ((era) this.X).k() == 0) || i2 == 0) {
            return;
        }
        int i14 = i;
        by8.q((era) this.X, i14);
        synchronized (xqa.c) {
            er7 er7Var = xqa.j.h;
            i4 = (er7Var == null || er7Var.h() != i14) ? 0 : i14;
        }
        if (i4 != 0) {
            xqa.c();
        }
    }

    @Override // defpackage.v28
    public final efc n(View view, efc efcVar) {
        if (this.d) {
            this.f = efcVar;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return efcVar;
            }
        } else if (this.e == 0) {
            Q(efcVar);
        }
        return efcVar;
    }

    @Override // defpackage.tr2
    public final void o(lec lecVar) {
        boolean z = false;
        this.d = false;
        int iD = lecVar.a.d();
        this.e &= ~iD;
        this.f = null;
        kfc kfcVar = (kfc) mfc.a.b(iD);
        if (kfcVar != null) {
            Object objG = this.g.g(kfcVar);
            objG.getClass();
            agc agcVar = (agc) objG;
            agcVar.c.m(0.0f);
            agcVar.e.m(1.0f);
            ((gra) agcVar.d).m(0L);
            agcVar.c.m(0.0f);
            ((jra) agcVar.b).setValue(Boolean.FALSE);
            agcVar.j = -1L;
            agcVar.k = -1L;
            by8.q((era) this.X, 1);
            synchronized (xqa.c) {
                er7 er7Var = xqa.j.h;
                if (er7Var != null && er7Var.h()) {
                    z = true;
                }
            }
            if (z) {
                xqa.c();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = s7c.a;
        l7c.c(view, this);
        lec.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = s7c.a;
        l7c.c(view, null);
        lec.a(view, null);
    }

    @Override // defpackage.tr2
    public final void p(lec lecVar) {
        this.d = true;
    }

    @Override // defpackage.tr2
    public final efc q(efc efcVar, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            lec lecVar = (lec) list.get(i);
            kfc kfcVar = (kfc) mfc.a.b(lecVar.a.d());
            if (kfcVar != null) {
                Object objG = this.g.g(kfcVar);
                objG.getClass();
                agc agcVar = (agc) objG;
                if (((Boolean) ((jra) agcVar.b).getValue()).booleanValue()) {
                    kec kecVar = lecVar.a;
                    agcVar.c.m(kecVar.c());
                    agcVar.e.m(kecVar.a());
                    ((gra) agcVar.d).m(kecVar.b());
                }
            }
        }
        Q(efcVar);
        return efcVar;
    }

    @Override // defpackage.tr2
    public final dxb r(lec lecVar, dxb dxbVar) {
        efc efcVar = this.f;
        boolean z = false;
        this.d = false;
        this.f = null;
        if (lecVar.a.b() > 0 && efcVar != null) {
            int iD = lecVar.a.d();
            this.e |= iD;
            kfc kfcVar = (kfc) mfc.a.b(iD);
            if (kfcVar != null) {
                Object objG = this.g.g(kfcVar);
                objG.getClass();
                agc agcVar = (agc) objG;
                jv5 jv5VarI = efcVar.a.i(iD);
                long j = (((long) jv5VarI.a) << 48) | (((long) jv5VarI.b) << 32) | (((long) jv5VarI.c) << 16) | ((long) jv5VarI.d);
                long j2 = agcVar.h;
                if (!txe.f(j, j2)) {
                    agcVar.j = j2;
                    agcVar.k = j;
                    ((jra) agcVar.b).setValue(Boolean.TRUE);
                    kec kecVar = lecVar.a;
                    agcVar.c.m(kecVar.c());
                    agcVar.e.m(kecVar.a());
                    ((gra) agcVar.d).m(kecVar.b());
                    by8.q((era) this.X, 1);
                    synchronized (xqa.c) {
                        er7 er7Var = xqa.j.h;
                        if (er7Var != null && er7Var.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        xqa.c();
                        return dxbVar;
                    }
                }
            }
        }
        return dxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d) {
            this.e = 0;
            this.d = false;
            efc efcVar = this.f;
            if (efcVar != null) {
                Q(efcVar);
                this.f = null;
            }
        }
    }
}
