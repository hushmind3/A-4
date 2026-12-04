package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class efc {
    public static final efc b;
    public final bfc a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = zec.x;
        } else if (i >= 30) {
            b = xec.w;
        } else {
            b = bfc.b;
        }
    }

    public efc(efc efcVar) {
        if (efcVar == null) {
            this.a = new bfc(this);
            return;
        }
        bfc bfcVar = efcVar.a;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 && (bfcVar instanceof afc)) {
            this.a = new afc(this, (afc) bfcVar);
        } else if (i >= 34 && (bfcVar instanceof zec)) {
            this.a = new zec(this, (zec) bfcVar);
        } else if (i >= 31 && (bfcVar instanceof yec)) {
            this.a = new yec(this, (yec) bfcVar);
        } else if (i >= 30 && (bfcVar instanceof xec)) {
            this.a = new xec(this, (xec) bfcVar);
        } else if (bfcVar instanceof wec) {
            this.a = new wec(this, (wec) bfcVar);
        } else if (bfcVar instanceof vec) {
            this.a = new vec(this, (vec) bfcVar);
        } else if (bfcVar instanceof uec) {
            this.a = new uec(this, (uec) bfcVar);
        } else if (bfcVar instanceof tec) {
            this.a = new tec(this, (tec) bfcVar);
        } else {
            this.a = new bfc(this);
        }
        bfcVar.e(this);
    }

    public static jv5 e(jv5 jv5Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, jv5Var.a - i);
        int iMax2 = Math.max(0, jv5Var.b - i2);
        int iMax3 = Math.max(0, jv5Var.c - i3);
        int iMax4 = Math.max(0, jv5Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? jv5Var : jv5.c(iMax, iMax2, iMax3, iMax4);
    }

    public static efc g(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        efc efcVar = new efc(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = s7c.a;
            efc efcVarA = m7c.a(view);
            bfc bfcVar = efcVar.a;
            bfcVar.y(efcVarA);
            View rootView = view.getRootView();
            bfcVar.d(rootView);
            bfcVar.p(rootView);
            bfcVar.q();
            bfcVar.z(view.getWindowSystemUiVisibility());
        }
        return efcVar;
    }

    public final int a() {
        return this.a.n().d;
    }

    public final int b() {
        return this.a.n().a;
    }

    public final int c() {
        return this.a.n().c;
    }

    public final int d() {
        return this.a.n().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof efc) {
            return Objects.equals(this.a, ((efc) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        bfc bfcVar = this.a;
        if (bfcVar instanceof tec) {
            return ((tec) bfcVar).c;
        }
        return null;
    }

    public final int hashCode() {
        bfc bfcVar = this.a;
        if (bfcVar == null) {
            return 0;
        }
        return bfcVar.hashCode();
    }

    public efc(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new afc(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new zec(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new yec(this, windowInsets);
        } else if (i >= 30) {
            this.a = new xec(this, windowInsets);
        } else {
            this.a = new wec(this, windowInsets);
        }
    }
}
