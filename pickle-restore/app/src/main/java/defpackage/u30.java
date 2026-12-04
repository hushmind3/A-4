package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class u30 extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;

    public /* synthetic */ u30(int i, Map map) {
        this.a = i;
        this.b = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i = this.a;
        Map map = this.b;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((vpa) map).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((wpa) map).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 3:
            default:
                return super.add(obj);
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((qae) map).put((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            case 5:
                Map.Entry entry4 = (Map.Entry) obj;
                if (!contains(entry4)) {
                    fhe fheVar = (fhe) map;
                    if (entry4.getKey() == null) {
                        fheVar.b(entry4.getValue());
                        return true;
                    }
                    aw7.a();
                }
                return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        int i = this.a;
        Map map = this.b;
        switch (i) {
            case 1:
                ((vpa) map).clear();
                break;
            case 2:
                ((wpa) map).clear();
                break;
            case 3:
            default:
                super.clear();
                break;
            case 4:
                ((qae) map).clear();
                break;
            case 5:
                ((fhe) map).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int i = this.a;
        Map map = this.b;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((vpa) map).get(entry.getKey());
                Object value = entry.getValue();
                if (obj2 != value) {
                    return obj2 != null && obj2.equals(value);
                }
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((wpa) map).get(entry2.getKey());
                Object value2 = entry2.getValue();
                if (obj3 != value2) {
                    return obj3 != null && obj3.equals(value2);
                }
                return true;
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((hed) map).get(entry3.getKey());
                Object value3 = entry3.getValue();
                if (obj4 != value3) {
                    return obj4 != null && obj4.equals(value3);
                }
                return true;
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                Object obj5 = ((qae) map).get(entry4.getKey());
                Object value4 = entry4.getValue();
                if (obj5 != value4) {
                    return obj5 != null && obj5.equals(value4);
                }
                return true;
            case 5:
                Map.Entry entry5 = (Map.Entry) obj;
                Object obj6 = ((fhe) map).get(entry5.getKey());
                Object value5 = entry5.getValue();
                if (obj6 != value5) {
                    return obj6 != null && obj6.equals(value5);
                }
                return true;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i = this.a;
        Map map = this.b;
        switch (i) {
            case 0:
                return new x30((z30) map);
            case 1:
                return new bqa((vpa) map, 0);
            case 2:
                return new bqa((wpa) map, 1);
            case 3:
                return new ged((hed) map);
            case 4:
                return new bqa((qae) map, 2);
            default:
                return new bqa((fhe) map, 3);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int i = this.a;
        Map map = this.b;
        switch (i) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((vpa) map).remove(entry.getKey());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((wpa) map).remove(entry2.getKey());
                return true;
            case 3:
            default:
                return super.remove(obj);
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((qae) map).remove(entry3.getKey());
                return true;
            case 5:
                Map.Entry entry4 = (Map.Entry) obj;
                if (!contains(entry4)) {
                    return false;
                }
                ((fhe) map).remove(entry4.getKey());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        Map map = this.b;
        switch (i) {
            case 0:
                return ((z30) map).c;
            case 1:
                return ((vpa) map).size();
            case 2:
                return ((wpa) map).size();
            case 3:
                return ((hed) map).b;
            case 4:
                return ((qae) map).size();
            default:
                return ((fhe) map).size();
        }
    }
}
