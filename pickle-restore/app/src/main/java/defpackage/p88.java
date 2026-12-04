package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class p88 implements AutoCloseable {
    public long X;
    public final ArrayList Y;
    public final LinkedHashMap Z;
    public final s88 a;
    public final Object b;
    public boolean c;
    public long d;
    public long e;
    public long f;
    public long g;

    public p88(s88 s88Var) {
        s88Var.getClass();
        this.a = s88Var;
        this.b = new Object();
        this.d = 1L;
        this.e = Long.MIN_VALUE;
        this.f = Long.MIN_VALUE;
        this.g = Long.MIN_VALUE;
        this.X = Long.MIN_VALUE;
        this.Y = new ArrayList();
        this.Z = new LinkedHashMap();
    }

    public final void a(long j) {
        synchronized (this.b) {
            try {
                if (this.c) {
                    return;
                }
                this.g = j;
                ArrayList arrayList = this.Y;
                int size = arrayList.size();
                o88 o88Var = null;
                boolean z = false;
                int i = 0;
                Object obj = null;
                while (true) {
                    if (i >= size) {
                        if (z) {
                            break;
                        }
                    } else {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (((o88) obj2).b == j) {
                            if (!z) {
                                obj = obj2;
                                z = true;
                            }
                        }
                    }
                    obj = null;
                    break;
                }
                o88 o88Var2 = (o88) obj;
                if (o88Var2 != null) {
                    this.X = o88Var2.e;
                    this.Y.remove(o88Var2);
                    o88Var = o88Var2;
                }
                if (o88Var != null) {
                    o88Var.a(new w88(10), -1L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Object obj, long j) {
        int i;
        Object u88Var;
        ArrayList arrayListH;
        Object obj2;
        synchronized (this.b) {
            try {
                i = 0;
                if (this.c || this.a.a(this.X, j)) {
                    u88Var = new u88(obj);
                } else {
                    ArrayList arrayList = this.Y;
                    int size = arrayList.size();
                    int i2 = 0;
                    do {
                        if (i2 >= size) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = arrayList.get(i2);
                            i2++;
                        }
                    } while (!this.a.a(((o88) obj2).e, j));
                    o88 o88Var = (o88) obj2;
                    if (o88Var != null) {
                        arrayListH = h(o88Var.d, o88Var.e, o88Var.a);
                        o88Var.a(obj, j);
                        this.Y.remove(o88Var);
                        u88Var = null;
                    } else {
                        this.Z.put(Long.valueOf(j), new u88(obj));
                        if (this.Z.size() > 3) {
                            u88Var = this.Z.remove(Long.valueOf(((Number) zs2.G(this.Z.keySet())).longValue()));
                        } else {
                            u88Var = null;
                            arrayListH = null;
                        }
                    }
                }
                arrayListH = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        u88 u88Var2 = (u88) u88Var;
        if (u88Var2 != null) {
            Object obj3 = u88Var2.a;
            if ((obj3 instanceof w88) || obj3 != null) {
            }
        }
        if (arrayListH != null) {
            int size2 = arrayListH.size();
            while (i < size2) {
                Object obj4 = arrayListH.get(i);
                i++;
                o88 o88Var2 = (o88) obj4;
                o88Var2.getClass();
                o88Var2.a(new w88(12), -1L);
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.b) {
            if (this.c) {
                return;
            }
            this.c = true;
            ArrayList arrayListQ0 = zs2.q0(this.Z.values());
            this.Z.clear();
            ArrayList arrayList = new ArrayList(this.Y);
            this.Y.clear();
            int size = arrayListQ0.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListQ0.get(i2);
                i2++;
                Object obj2 = ((u88) obj).a;
            }
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                o88 o88Var = (o88) obj3;
                o88Var.getClass();
                o88Var.a(new w88(11), -1L);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x0157 A[LOOP:2: B:77:0x0155->B:78:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0171  */
    /* JADX WARN: Code duplicated, block: B:84:0x017b A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:86:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0180  */
    /* JADX WARN: Code duplicated, block: B:89:0x018a  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191  */
    public final void f(long j, long j2, long j3, n88 n88Var) throws Throwable {
        Object obj;
        Object obj2;
        Object next;
        u88 u88Var;
        ArrayList arrayListH;
        boolean z;
        Object objRemove;
        u88 u88Var2;
        Object w88Var;
        Object obj3;
        int size;
        int i;
        Object next2;
        n88Var.getClass();
        Object obj4 = this.b;
        synchronized (obj4) {
            try {
                ArrayList arrayList = this.Y;
                int size2 = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size2) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = arrayList.get(i2);
                        i2++;
                    }
                } while (!(((o88) obj2).b == j));
                o88 o88Var = (o88) obj2;
                if (o88Var == null) {
                    boolean z2 = this.c;
                    long j4 = this.d;
                    obj = obj4;
                    try {
                        this.d = j4 + 1;
                        if (!z2 && this.g != j && this.X != j3) {
                            boolean z3 = j < this.f;
                            if (!z3) {
                                this.f = j;
                            }
                            boolean z4 = j3 < this.e;
                            if (!z4) {
                                this.e = j3;
                            }
                            boolean z5 = z3 || z4;
                            Iterator it = this.Z.keySet().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it.next();
                            } while (!this.a.a(j3, ((Number) next2).longValue()));
                            Long l = (Long) next2;
                            if (l != null) {
                                objRemove = this.Z.remove(l);
                                arrayListH = h(j4, j3, z5);
                                u88Var = null;
                                z = true;
                            } else {
                                this.Y.add(new o88(z5, j, j2, j4, j3, n88Var));
                                arrayListH = null;
                                u88Var = null;
                                z = false;
                            }
                            if (arrayListH != null) {
                                size = arrayListH.size();
                                i = 0;
                                while (i < size) {
                                    Object obj5 = arrayListH.get(i);
                                    i++;
                                    o88 o88Var2 = (o88) obj5;
                                    o88Var2.getClass();
                                    o88Var2.a(new w88(12), -1L);
                                }
                            }
                            if (u88Var != null) {
                                obj3 = u88Var.a;
                                if (!(obj3 instanceof w88) || obj3 != null) {
                                }
                            }
                            if (z) {
                                if (z2) {
                                    w88Var = new w88(11);
                                } else {
                                    u88Var2 = (u88) objRemove;
                                    if (u88Var2 != null) {
                                        w88Var = u88Var2.a;
                                    } else {
                                        w88Var = new w88(10);
                                    }
                                }
                                n88Var.b(w88Var);
                                return;
                            }
                            return;
                        }
                        Iterator it2 = this.Z.keySet().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!this.a.a(j3, ((Number) next).longValue()));
                        Long l2 = (Long) next;
                        u88Var = l2 != null ? (u88) this.Z.remove(l2) : null;
                        arrayListH = null;
                        z = true;
                        objRemove = null;
                        if (arrayListH != null) {
                            size = arrayListH.size();
                            i = 0;
                            while (i < size) {
                                Object obj6 = arrayListH.get(i);
                                i++;
                                o88 o88Var3 = (o88) obj6;
                                o88Var3.getClass();
                                o88Var3.a(new w88(12), -1L);
                            }
                        }
                        if (u88Var != null) {
                            obj3 = u88Var.a;
                            if (!(obj3 instanceof w88)) {
                            }
                        }
                        if (z) {
                            if (z2) {
                                w88Var = new w88(11);
                            } else {
                                u88Var2 = (u88) objRemove;
                                if (u88Var2 != null) {
                                    w88Var = u88Var2.a;
                                } else {
                                    w88Var = new w88(10);
                                }
                            }
                            n88Var.b(w88Var);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                }
                Log.w("CXCP", "onOutputStarted was invoked multiple times with a previously started output!onOutputStarted with " + ((Object) e65.a(j)) + ", " + ((Object) ("CameraTimestamp(value=" + j2 + ')')) + ", " + j3 + ". Previously started output: " + o88Var + ". Ignoring.");
            } catch (Throwable th2) {
                th = th2;
                obj = obj4;
            }
        }
    }

    public final ArrayList h(long j, long j2, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.Y;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            o88 o88Var = (o88) obj;
            if (o88Var.a == z && o88Var.d < j && o88Var.e < j2) {
                arrayList.add(obj);
            }
        }
        arrayList2.removeAll(arrayList);
        return arrayList;
    }
}
