package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class ir9 implements Iterable {
    public fr9 a;
    public fr9 b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public fr9 a(Object obj) {
        fr9 fr9Var = this.a;
        while (fr9Var != null && !fr9Var.a.equals(obj)) {
            fr9Var = fr9Var.c;
        }
        return fr9Var;
    }

    public Object c(Object obj) {
        fr9 fr9VarA = a(obj);
        if (fr9VarA == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((hr9) it.next()).a(fr9VarA);
            }
        }
        fr9 fr9Var = fr9VarA.d;
        fr9 fr9Var2 = fr9VarA.c;
        if (fr9Var != null) {
            fr9Var.c = fr9Var2;
        } else {
            this.a = fr9Var2;
        }
        fr9 fr9Var3 = fr9VarA.c;
        if (fr9Var3 != null) {
            fr9Var3.d = fr9Var;
        } else {
            this.b = fr9Var;
        }
        fr9VarA.c = null;
        fr9VarA.d = null;
        return fr9VarA.b;
    }

    public final boolean equals(Object obj) {
        er9 er9Var;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ir9)) {
            return false;
        }
        ir9 ir9Var = (ir9) obj;
        if (this.d != ir9Var.d) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = ir9Var.iterator();
        while (true) {
            er9Var = (er9) it;
            if (!er9Var.hasNext()) {
                break;
            }
            er9 er9Var2 = (er9) it2;
            if (!er9Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) er9Var.next();
            Object next = er9Var2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (er9Var.hasNext() || ((er9) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            er9 er9Var = (er9) it;
            if (!er9Var.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) er9Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        er9 er9Var = new er9(this.a, this.b, 0);
        this.c.put(er9Var, Boolean.FALSE);
        return er9Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            er9 er9Var = (er9) it;
            if (!er9Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) er9Var.next()).toString());
            if (er9Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
