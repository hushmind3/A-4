package defpackage;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bkb implements am8 {
    public final View a;
    public final aq5 b;
    public final wu2 c;
    public boolean d;
    public Function1 e;
    public Function1 f;
    public zib g;
    public dr5 h;
    public final ArrayList i;
    public final rh6 j;
    public Rect k;
    public final uh3 l;
    public final qr7 m;
    public hs8 n;

    public bkb(View view, vk vkVar) {
        aq5 aq5Var = new aq5(view);
        wu2 wu2Var = new wu2(Choreographer.getInstance(), 2);
        this.a = view;
        this.b = aq5Var;
        this.c = wu2Var;
        this.e = z98.B1;
        this.f = z98.C1;
        this.g = new zib("", ukb.b, 4);
        this.h = dr5.g;
        this.i = new ArrayList();
        this.j = ohe.a(tl6.b, new a49(this, 4));
        this.l = new uh3(vkVar, aq5Var);
        this.m = new qr7(new akb[16]);
    }

    @Override // defpackage.am8
    public final void a(zib zibVar, dr5 dr5Var, b34 b34Var, td3 td3Var) {
        this.d = true;
        this.g = zibVar;
        this.h = dr5Var;
        this.e = b34Var;
        this.f = td3Var;
        i(akb.a);
    }

    @Override // defpackage.am8
    public final void b() {
        i(akb.a);
    }

    @Override // defpackage.am8
    public final void c() {
        i(akb.c);
    }

    @Override // defpackage.am8
    public final void d() {
        this.d = false;
        this.e = z98.D1;
        this.f = z98.E1;
        this.k = null;
        i(akb.b);
    }

    @Override // defpackage.am8
    public final void e(zib zibVar, e28 e28Var, jkb jkbVar, h6 h6Var, q69 q69Var, q69 q69Var2) {
        uh3 uh3Var = this.l;
        synchronized (uh3Var.c) {
            try {
                uh3Var.j = zibVar;
                uh3Var.l = e28Var;
                uh3Var.k = jkbVar;
                uh3Var.m = h6Var;
                uh3Var.n = q69Var;
                uh3Var.o = q69Var2;
                if (uh3Var.e || uh3Var.d) {
                    uh3Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.am8
    public final void f(zib zibVar, zib zibVar2) {
        boolean z = (ukb.b(this.g.b, zibVar2.b) && x16.d(this.g.c, zibVar2.c)) ? false : true;
        this.g = zibVar2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            l69 l69Var = (l69) ((WeakReference) this.i.get(i)).get();
            if (l69Var != null) {
                l69Var.d = zibVar2;
            }
        }
        uh3 uh3Var = this.l;
        synchronized (uh3Var.c) {
            uh3Var.j = null;
            uh3Var.l = null;
            uh3Var.k = null;
            uh3Var.m = t13.f;
            uh3Var.n = null;
            uh3Var.o = null;
        }
        if (x16.d(zibVar, zibVar2)) {
            if (z) {
                aq5 aq5Var = this.b;
                int iF = ukb.f(zibVar2.b);
                int iE = ukb.e(zibVar2.b);
                ukb ukbVar = this.g.c;
                int iF2 = ukbVar != null ? ukb.f(ukbVar.a) : -1;
                ukb ukbVar2 = this.g.c;
                ((InputMethodManager) ((rh6) aq5Var.b).getValue()).updateSelection((View) aq5Var.d, iF, iE, iF2, ukbVar2 != null ? ukb.e(ukbVar2.a) : -1);
                return;
            }
            return;
        }
        if (zibVar != null && (!x16.d(zibVar.a.b, zibVar2.a.b) || (ukb.b(zibVar.b, zibVar2.b) && !x16.d(zibVar.c, zibVar2.c)))) {
            aq5 aq5Var2 = this.b;
            ((InputMethodManager) ((rh6) aq5Var2.b).getValue()).restartInput((View) aq5Var2.d);
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            l69 l69Var2 = (l69) ((WeakReference) this.i.get(i2)).get();
            if (l69Var2 != null) {
                zib zibVar3 = this.g;
                aq5 aq5Var3 = this.b;
                if (l69Var2.h) {
                    l69Var2.d = zibVar3;
                    if (l69Var2.f) {
                        ((InputMethodManager) ((rh6) aq5Var3.b).getValue()).updateExtractedText((View) aq5Var3.d, l69Var2.e, p7e.b(zibVar3));
                    }
                    ukb ukbVar3 = zibVar3.c;
                    long j = zibVar3.b;
                    int iF3 = ukbVar3 != null ? ukb.f(ukbVar3.a) : -1;
                    ukb ukbVar4 = zibVar3.c;
                    ((InputMethodManager) ((rh6) aq5Var3.b).getValue()).updateSelection((View) aq5Var3.d, ukb.f(j), ukb.e(j), iF3, ukbVar4 != null ? ukb.e(ukbVar4.a) : -1);
                }
            }
        }
    }

    @Override // defpackage.am8
    public final void g() {
        i(akb.d);
    }

    @Override // defpackage.am8
    public final void h(q69 q69Var) {
        Rect rect;
        this.k = new Rect(ic7.i(q69Var.a), ic7.i(q69Var.b), ic7.i(q69Var.c), ic7.i(q69Var.d));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void i(akb akbVar) {
        this.m.b(akbVar);
        if (this.n == null) {
            hs8 hs8Var = new hs8(this, 16);
            this.c.execute(hs8Var);
            this.n = hs8Var;
        }
    }
}
