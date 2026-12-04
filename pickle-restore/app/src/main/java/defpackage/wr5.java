package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wr5 implements Map, Serializable {
    public transient as5 a;
    public transient as5 b;
    public transient mr5 c;

    public static fn a() {
        return new fn(4);
    }

    public static wr5 b(Map map) {
        if ((map instanceof wr5) && !(map instanceof SortedMap)) {
            wr5 wr5Var = (wr5) map;
            if (!wr5Var.g()) {
                return wr5Var;
            }
        }
        Set setEntrySet = map.entrySet();
        fn fnVar = new fn(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        fnVar.C(setEntrySet);
        return fnVar.g(true);
    }

    public abstract as5 c();

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    public abstract as5 d();

    public abstract mr5 e();

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return doe.d(obj, this);
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public as5 entrySet() {
        as5 as5Var = this.a;
        if (as5Var != null) {
            return as5Var;
        }
        as5 as5VarC = c();
        this.a = as5VarC;
        return as5VarC;
    }

    public abstract boolean g();

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public as5 keySet() {
        as5 as5Var = this.b;
        if (as5Var != null) {
            return as5Var;
        }
        as5 as5VarD = d();
        this.b = as5VarD;
        return as5VarD;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return aae.d(entrySet());
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public mr5 values() {
        mr5 mr5Var = this.c;
        if (mr5Var != null) {
            return mr5Var;
        }
        mr5 mr5VarE = e();
        this.c = mr5VarE;
        return mr5VarE;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        oqe.a(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
