package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class bfc {
    public static final efc b;
    public final efc a;

    static {
        sec necVar;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            necVar = new rec();
        } else if (i >= 35) {
            necVar = new qec();
        } else if (i >= 34) {
            necVar = new pec();
        } else if (i >= 31) {
            necVar = new oec();
        } else {
            necVar = i >= 30 ? new nec() : new mec();
        }
        b = necVar.b().a.a().a.b().a.c();
    }

    public bfc(efc efcVar) {
        this.a = efcVar;
    }

    public efc a() {
        return this.a;
    }

    public efc b() {
        return this.a;
    }

    public efc c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfc)) {
            return false;
        }
        bfc bfcVar = (bfc) obj;
        return t() == bfcVar.t() && s() == bfcVar.s() && Objects.equals(n(), bfcVar.n()) && Objects.equals(l(), bfcVar.l()) && Objects.equals(h(), bfcVar.h());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i) {
        return Collections.EMPTY_LIST;
    }

    public k54 h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public jv5 i(int i) {
        return jv5.e;
    }

    public jv5 j(int i) {
        if ((i & 8) == 0) {
            return jv5.e;
        }
        in3.n("Unable to query the maximum insets for IME");
        return null;
    }

    public jv5 k() {
        return n();
    }

    public jv5 l() {
        return jv5.e;
    }

    public jv5 m() {
        return n();
    }

    public jv5 n() {
        return jv5.e;
    }

    public jv5 o() {
        return n();
    }

    public efc r(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i) {
        return true;
    }

    public void q() {
    }

    public void A(Rect[][] rectArr) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void e(efc efcVar) {
    }

    public void p(View view) {
    }

    public void v(q54 q54Var) {
    }

    public void w(jv5[] jv5VarArr) {
    }

    public void x(jv5 jv5Var) {
    }

    public void y(efc efcVar) {
    }

    public void z(int i) {
    }
}
