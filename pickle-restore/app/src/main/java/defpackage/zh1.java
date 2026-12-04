package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class zh1 {
    public static final v89 r = new v89("[\\u0009-\\u000D\\u0020\\u0085\\u00A0\\u1680\\u2000-\\u200A\\u2028\\u2029\\u202F\\u205F\\u3000]+");
    public final kotlinx.coroutines.CoroutineScope a;
    public final MutableStateFlow<Object> b;
    public final StateFlow<Object> c;
    public String d;
    public boolean e;
    public double f;
    public final Resources g;
    public final float h;
    public vb8 i;
    public String j;
    public int k;
    public List l;
    public String m;
    public Long n;
    public ltb o;
    public kotlinx.coroutines.Job p;
    public kotlinx.coroutines.Job q;

    public zh1(Context context, kotlinx.coroutines.CoroutineScope ec3Var) {
        this.a = ec3Var;
        MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(0L);
        this.b = v0bVarA;
        this.c = FlowKt.asStateFlow(v0bVarA);
        this.d = "";
        Resources resources = context.getResources();
        this.g = resources;
        this.h = resources.getDisplayMetrics().density;
        this.j = "";
        this.l = vj4.a;
        this.m = "";
    }

    public final void a() {
        Long lValueOf;
        kotlinx.coroutines.Job wzaVar = this.q;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        if (wzaVar != null) {
            wzaVar.cancel(null);
        }
        Long l = this.n;
        if (l != null) {
            lValueOf = Long.valueOf(5000 - (System.currentTimeMillis() - l.longValue()));
        } else {
            lValueOf = null;
        }
        if (lValueOf == null || lValueOf.longValue() <= 0 || this.m.length() == 0) {
            b("");
            return;
        }
        b(this.m);
        this.q = qce.f(this.a, null, null, new p1(lValueOf, this, lc3Var, 29), 3);
    }

    public final void b(String str) {
        if (x16.d(this.d, str)) {
            return;
        }
        this.d = str;
        MutableStateFlow<Object> v0bVar = this.b;
        v0bVar.setValue(Long.valueOf(((Number) v0bVar.getValue()).longValue() + 1));
    }

    public final ArrayList c(List list, double d, List list2, Paint paint) {
        ArrayList arrayListQ0 = zs2.q0(list2);
        String str = !arrayListQ0.isEmpty() ? (String) arrayListQ0.remove(arrayListQ0.size() - 1) : "";
        double d2 = d * ((double) this.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String strM = str.length() == 0 ? str2 : by8.m(str, " ", str2);
            if (paint.measureText(strM) <= d2 || str.length() <= 0) {
                str = strM;
            } else {
                arrayListQ0.add(str);
                str = str2;
            }
        }
        if (str.length() > 0) {
            arrayListQ0.add(str);
        }
        return arrayListQ0;
    }
}
