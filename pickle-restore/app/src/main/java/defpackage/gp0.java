package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.j;
import androidx.emoji2.emojipicker.EmojiView;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gp0 implements un8, xk7, yd9 {
    public Object a;

    public gp0(int i) {
        switch (i) {
            case 1:
                this.a = new fnb();
                break;
            case 2:
                this.a = new ArrayList();
                break;
            case 3:
            case 4:
            case 8:
            case 10:
            case 11:
            default:
                this.a = new ArrayDeque(20);
                break;
            case 5:
                this.a = new e96(0, (byte) 0);
                break;
            case 6:
                this.a = new HashMap();
                break;
            case 7:
                bq7 bq7Var = hw5.a;
                this.a = new bq7();
                break;
            case 9:
                this.a = new Object();
                break;
            case 12:
                this.a = j.f(Boolean.FALSE);
                break;
        }
    }

    public List A(bk6 bk6Var, int i, long j) {
        bq7 bq7Var = (bq7) this.a;
        List list = (List) bq7Var.b(i);
        if (list != null) {
            return list;
        }
        List listA = bk6Var.a(i);
        int size = listA.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((xc7) listA.get(i2)).x(j));
        }
        bq7Var.i(i, arrayList);
        return arrayList;
    }

    public abstract LinearLayout B();

    public abstract View C();

    public abstract Object D();

    public int[][] E() {
        int[][] iArr = (int[][]) this.a;
        if (iArr != null) {
            return iArr;
        }
        x16.j("template");
        throw null;
    }

    public abstract long F();

    public abstract String G();

    public abstract Long H();

    public abstract List I();

    public void J() {
        ((sq4) this).t1();
    }

    public boolean K(int i) {
        sq4 sq4Var = (sq4) this;
        sq4Var.t1();
        return sq4Var.e2.a.a.get(i);
    }

    public boolean L() {
        sq4 sq4Var = (sq4) this;
        gnb gnbVarL0 = sq4Var.L0();
        return !gnbVarL0.p() && gnbVarL0.m(sq4Var.H0(), (fnb) this.a, 0L).g;
    }

    public boolean M() {
        sq4 sq4Var = (sq4) this;
        gnb gnbVarL0 = sq4Var.L0();
        return !gnbVarL0.p() && gnbVarL0.m(sq4Var.H0(), (fnb) this.a, 0L).a();
    }

    public boolean N() {
        sq4 sq4Var = (sq4) this;
        gnb gnbVarL0 = sq4Var.L0();
        return !gnbVarL0.p() && gnbVarL0.m(sq4Var.H0(), (fnb) this.a, 0L).f;
    }

    public boolean O() {
        sq4 sq4Var = (sq4) this;
        return sq4Var.Q0() == 3 && sq4Var.P0() && sq4Var.R0() == 0;
    }

    public void P(sp8 sp8Var) {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(sp8Var);
        }
    }

    public abstract Object Q(JSONObject jSONObject);

    public void R(int i, Object obj, h95 h95Var, Object obj2) {
        if (x16.d(obj, h23.a)) {
            f(i, h95Var, null);
        }
    }

    public abstract Function1 S(cca ccaVar);

    public abstract void T(yn1 yn1Var);

    public abstract void U(int i, long j, boolean z);

    public void V() {
        int iE;
        int iE2;
        sq4 sq4Var = (sq4) this;
        if (sq4Var.L0().p() || sq4Var.U0()) {
            J();
            return;
        }
        gnb gnbVarL0 = sq4Var.L0();
        if (gnbVarL0.p()) {
            iE = -1;
        } else {
            int iH0 = sq4Var.H0();
            sq4Var.t1();
            int i = sq4Var.V1;
            if (i == 1) {
                i = 0;
            }
            sq4Var.t1();
            iE = gnbVarL0.e(iH0, i, sq4Var.W1);
        }
        if (iE == -1) {
            if (M() && L()) {
                U(sq4Var.H0(), -9223372036854775807L, false);
                return;
            } else {
                J();
                return;
            }
        }
        gnb gnbVarL1 = sq4Var.L0();
        if (gnbVarL1.p()) {
            iE2 = -1;
        } else {
            int iH1 = sq4Var.H0();
            sq4Var.t1();
            int i2 = sq4Var.V1;
            if (i2 == 1) {
                i2 = 0;
            }
            sq4Var.t1();
            iE2 = gnbVarL1.e(iH1, i2, sq4Var.W1);
        }
        if (iE2 == -1) {
            J();
        } else if (iE2 == sq4Var.H0()) {
            U(sq4Var.H0(), -9223372036854775807L, true);
        } else {
            U(iE2, -9223372036854775807L, false);
        }
    }

    public void W(int i, long j) {
        sq4 sq4Var = (sq4) this;
        long jJ0 = sq4Var.J0() + j;
        long jO0 = sq4Var.O0();
        if (jO0 != -9223372036854775807L) {
            jJ0 = Math.min(jJ0, jO0);
        }
        U(sq4Var.H0(), Math.max(jJ0, 0L), false);
    }

    public void X() {
        int iK;
        int iK2;
        int iK3;
        sq4 sq4Var = (sq4) this;
        if (sq4Var.L0().p() || sq4Var.U0()) {
            J();
            return;
        }
        gnb gnbVarL0 = sq4Var.L0();
        if (gnbVarL0.p()) {
            iK = -1;
        } else {
            int iH0 = sq4Var.H0();
            sq4Var.t1();
            int i = sq4Var.V1;
            if (i == 1) {
                i = 0;
            }
            sq4Var.t1();
            iK = gnbVarL0.k(iH0, i, sq4Var.W1);
        }
        boolean z = iK != -1;
        if (M() && !N()) {
            if (!z) {
                J();
                return;
            }
            gnb gnbVarL1 = sq4Var.L0();
            if (gnbVarL1.p()) {
                iK3 = -1;
            } else {
                int iH1 = sq4Var.H0();
                sq4Var.t1();
                int i2 = sq4Var.V1;
                if (i2 == 1) {
                    i2 = 0;
                }
                sq4Var.t1();
                iK3 = gnbVarL1.k(iH1, i2, sq4Var.W1);
            }
            if (iK3 == -1) {
                J();
                return;
            } else if (iK3 == sq4Var.H0()) {
                U(sq4Var.H0(), -9223372036854775807L, true);
                return;
            } else {
                U(iK3, -9223372036854775807L, false);
                return;
            }
        }
        if (z) {
            long jJ0 = sq4Var.J0();
            sq4Var.t1();
            if (jJ0 <= sq4Var.z2) {
                gnb gnbVarL2 = sq4Var.L0();
                if (gnbVarL2.p()) {
                    iK2 = -1;
                } else {
                    int iH2 = sq4Var.H0();
                    sq4Var.t1();
                    int i3 = sq4Var.V1;
                    if (i3 == 1) {
                        i3 = 0;
                    }
                    sq4Var.t1();
                    iK2 = gnbVarL2.k(iH2, i3, sq4Var.W1);
                }
                if (iK2 == -1) {
                    J();
                    return;
                } else if (iK2 == sq4Var.H0()) {
                    U(sq4Var.H0(), -9223372036854775807L, true);
                    return;
                } else {
                    U(iK2, -9223372036854775807L, false);
                    return;
                }
            }
        }
        U(sq4Var.H0(), 0L, false);
    }

    public abstract void Y(Object obj);

    public void Z(List list) {
        sq4 sq4Var = (sq4) this;
        sq4Var.t1();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(sq4Var.F1.d((pe7) list.get(i)));
        }
        sq4Var.f1(arrayList);
    }

    public void a(Bundle bundle) {
        bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", r());
    }

    public abstract void a0(isb isbVar);

    public abstract void b0();

    public void c0() {
        if (z0() > 0) {
            in3.j("Did not write as much data as expected.");
        } else {
            if (z0() >= 0) {
                return;
            }
            in3.j("Wrote more data than expected.");
        }
    }

    public void d() {
        EmojiView emojiView;
        for (int[] iArr : E()) {
            LinearLayout linearLayout = new LinearLayout(t());
            linearLayout.setOrientation(0);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            for (int i : iArr) {
                if (i == 0) {
                    emojiView = new EmojiView(t(), null);
                } else {
                    EmojiView emojiView2 = new EmojiView(t(), null);
                    emojiView2.setWillDrawVariantIndicator$emoji2_emojipicker_release(false);
                    emojiView2.setEmoji((CharSequence) I().get(i - 1));
                    emojiView2.setOnClickListener(v());
                    if (i == 1) {
                        B().post(new ct3(emojiView2, 11));
                    }
                    emojiView = emojiView2;
                }
                emojiView.setLayoutParams(new ViewGroup.LayoutParams(C().getWidth(), C().getHeight()));
                linearLayout.addView(emojiView);
            }
            B().addView(linearLayout);
        }
    }

    public abstract void d0(byte[] bArr, int i, int i2);

    public boolean e(int i, h95 h95Var, Object obj) {
        ArrayList arrayList = h95Var.a;
        if (arrayList == null) {
            f(i, h95Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof b95)) {
                if (!(obj2 instanceof h95)) {
                    lo3.f(obj2, "Unexpected child source info ");
                    break;
                }
                if (e(i, (h95) obj2, obj)) {
                    f(0, h95Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                f(0, h95Var, obj2);
                return true;
            }
        }
        return false;
    }

    public abstract void e0(int i, int i2);

    public void f(int i, h95 h95Var, Object obj) {
        ((ArrayList) this.a).add(new z13(i, null, null));
    }

    public abstract void f0(int i, int i2);

    public abstract void g(ft7 ft7Var);

    public abstract void g0(int i, int i2);

    public void h() {
        Pair pairX0;
        sq4 sq4Var = (sq4) this;
        fnb fnbVar = (fnb) sq4Var.a;
        sq4Var.t1();
        ArrayList arrayList = sq4Var.D1;
        int size = arrayList.size();
        int iMin = Math.min(Integer.MAX_VALUE, size);
        if (size <= 0 || iMin == 0) {
            return;
        }
        fn8 fn8Var = sq4Var.B2;
        int iN0 = sq4Var.N0(fn8Var);
        long jE0 = sq4Var.E0(fn8Var);
        gnb gnbVar = fn8Var.a;
        sq4Var.X1++;
        for (int i = iMin - 1; i >= 0; i--) {
            arrayList.remove(i);
        }
        ila ilaVar = sq4Var.d2;
        int[] iArr = ilaVar.b;
        int[] iArr2 = new int[iArr.length - iMin];
        int i2 = 0;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            int i4 = iArr[i3];
            if (i4 < 0 || i4 >= iMin) {
                int i5 = i3 - i2;
                if (i4 >= 0) {
                    i4 -= iMin;
                }
                iArr2[i5] = i4;
            } else {
                i2++;
            }
        }
        sq4Var.d2 = new ila(iArr2, new Random(ilaVar.a.nextLong()));
        vo8 vo8Var = new vo8(arrayList, sq4Var.d2);
        if (gnbVar.p() || vo8Var.p()) {
            boolean z = !gnbVar.p() && vo8Var.p();
            pairX0 = sq4Var.X0(vo8Var, z ? -1 : iN0, z ? -9223372036854775807L : jE0);
        } else {
            pairX0 = gnbVar.i(fnbVar, sq4Var.C1, iN0, m1c.I(jE0));
            Object obj = pairX0.first;
            if (vo8Var.b(obj) == -1) {
                int iT = ar4.T(fnbVar, sq4Var.C1, sq4Var.V1, sq4Var.W1, obj, gnbVar, vo8Var);
                if (iT != -1) {
                    gnbVar = gnbVar;
                    fnbVar = fnbVar;
                    vo8Var.m(iT, fnbVar, 0L);
                    pairX0 = sq4Var.X0(vo8Var, iT, m1c.T(fnbVar.j));
                } else {
                    gnbVar = gnbVar;
                    fnbVar = fnbVar;
                    pairX0 = sq4Var.X0(vo8Var, -1, -9223372036854775807L);
                }
            }
            gnbVar = gnbVar;
            fnbVar = fnbVar;
            iN0 = iN0;
        }
        fn8 fn8VarW0 = sq4Var.W0(fn8Var, vo8Var, pairX0);
        int i6 = fn8VarW0.e;
        if (i6 != 1 && i6 != 4 && iN0 >= 0 && iN0 < iMin) {
            if (ar4.T(fnbVar, sq4Var.C1, sq4Var.V1, sq4Var.W1, fn8Var.b.a, gnbVar, vo8Var) == -1) {
                fn8VarW0 = sq4.V0(fn8VarW0, 4);
            }
        }
        sq4Var.z1.g.c(20, 0, sq4Var.d2, iMin).b();
        sq4Var.r1(fn8VarW0, 0, !fn8VarW0.b.a.equals(sq4Var.B2.b.a), 4, sq4Var.K0(fn8VarW0), -1, false);
    }

    public abstract void h0(int i, int i2);

    public abstract void i(cca ccaVar);

    public abstract void i0(int i, long j);

    public abstract void j();

    public abstract void j0(int i, long j);

    public abstract Object k(Object obj);

    public abstract void k0(int i, boolean z);

    public abstract void l();

    public abstract void l0(int i, String str);

    @Override // defpackage.yd9
    public Object m(InputStream inputStream) throws IOException {
        try {
            try {
                return Q(new JSONObject(((h76) ((e96) this.a).b).m(inputStream)));
            } catch (JSONException e) {
                throw new IOException(e);
            }
        } catch (JSONException e2) {
            throw new IOException(e2);
        }
    }

    public abstract void m0(int i, mcd mcdVar);

    public Object n(Object obj) {
        synchronized (((HashMap) this.a)) {
            try {
                if (((HashMap) this.a).containsKey(obj)) {
                    return ((HashMap) this.a).get(obj);
                }
                Object objK = k(obj);
                ((HashMap) this.a).put(obj, objK);
                return objK;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void n0(mcd mcdVar);

    public abstract ck6 o(int i, int i2, int i3, long j);

    public abstract void o0(byte[] bArr, int i);

    public abstract Map p();

    public abstract void p0(int i, ecd ecdVar);

    @Override // defpackage.xk7
    public wk7 q(t10 t10Var) {
        return new d31((mv4) this.a, 2);
    }

    public abstract void q0(int i, mcd mcdVar);

    public abstract String r();

    public abstract void r0(ecd ecdVar);

    public long s() {
        sq4 sq4Var = (sq4) this;
        gnb gnbVarL0 = sq4Var.L0();
        if (gnbVarL0.p()) {
            return -9223372036854775807L;
        }
        return m1c.T(gnbVarL0.m(sq4Var.H0(), (fnb) this.a, 0L).k);
    }

    public abstract void s0(byte b);

    public abstract Context t();

    public abstract void t0(int i);

    public abstract Object u();

    public abstract void u0(int i);

    public abstract View.OnClickListener v();

    public abstract void v0(int i);

    public abstract du6 w();

    public abstract void w0(long j);

    public abstract String x();

    public abstract void x0(long j);

    public abstract int y();

    public abstract void y0(String str);

    public abstract int z();

    public abstract int z0();

    public void b() {
    }

    public void c() {
    }

    public /* synthetic */ gp0(Object obj) {
        this.a = obj;
    }
}
