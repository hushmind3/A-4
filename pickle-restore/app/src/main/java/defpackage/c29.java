package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c29 {
    public final ArrayList a;

    public c29(ArrayList arrayList) {
        this.a = new ArrayList(arrayList);
    }

    public static String d(c29 c29Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = c29Var.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((y19) obj).getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public final boolean a(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (cls.isAssignableFrom(((y19) obj).getClass())) {
                return true;
            }
        }
        return false;
    }

    public final y19 b(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y19 y19Var = (y19) obj;
            if (y19Var.getClass() == cls) {
                return y19Var;
            }
        }
        return null;
    }

    public final ArrayList c(Class cls) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            y19 y19Var = (y19) obj;
            if (cls.isAssignableFrom(y19Var.getClass())) {
                arrayList.add(y19Var);
            }
        }
        return arrayList;
    }
}
