package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import com.google.crypto.tink.shaded.protobuf.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 implements z20, pb5 {
    public final Object a;
    public Object b;
    public Object c;

    public g1(Class cls, be... beVarArr) {
        this.a = cls;
        HashMap map = new HashMap();
        for (be beVar : beVarArr) {
            boolean zContainsKey = map.containsKey(beVar.a);
            Class cls2 = beVar.a;
            if (zContainsKey) {
                in3.n(je3.j(cls2, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                throw null;
            }
            map.put(cls2, beVar);
        }
        if (beVarArr.length > 0) {
            this.c = beVarArr[0].a;
        } else {
            this.c = Void.class;
        }
        this.b = Collections.unmodifiableMap(map);
    }

    public void A(c65 c65Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void B();

    public void E(qp7 qp7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void F(gs3 gs3Var);

    public abstract void G();

    public abstract void H(a aVar);

    public void a() {
        ((ArrayList) this.c).clear();
        this.b = this.a;
        w();
    }

    @Override // defpackage.z20
    public void d(Object obj) {
        ((ArrayList) this.c).add(this.b);
        this.b = obj;
    }

    @Override // defpackage.z20
    public void j() {
        ArrayList arrayList = (ArrayList) this.c;
        this.b = arrayList.remove(arrayList.size() - 1);
    }

    @Override // defpackage.pb5
    public void k() {
        ((e5c) this.b).f(new zt3(this, 3), true);
    }

    @Override // defpackage.z20
    public Object n() {
        return this.b;
    }

    public int o() {
        return 1;
    }

    public void p() {
        synchronized (this.a) {
            try {
                d5c d5cVar = (d5c) this.c;
                if (d5cVar != null) {
                    ((e5c) this.b).g(d5cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Surface q() {
        throw new UnsupportedOperationException();
    }

    public abstract String r();

    public abstract int t();

    public y0 u() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }

    public abstract gb6 v();

    public abstract void w();

    public abstract a x(h41 h41Var);

    public void y(Bitmap bitmap, c65 c65Var, o93 o93Var) {
        throw new UnsupportedOperationException();
    }

    public void z(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void C() {
    }

    public void i() {
    }

    public void D(c65 c65Var, boolean z) {
    }

    public g1(e5c e5cVar) {
        this.b = e5cVar;
        this.a = new Object();
    }

    public g1(Object obj) {
        this.a = obj;
        this.c = new ArrayList();
        this.b = obj;
    }
}
