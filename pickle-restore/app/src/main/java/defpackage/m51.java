package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class m51 extends z30 {
    public int g;

    @Override // defpackage.kma, java.util.Map
    public final void clear() {
        this.g = 0;
        super.clear();
    }

    @Override // defpackage.kma
    public final void g(z30 z30Var) {
        this.g = 0;
        super.g(z30Var);
    }

    @Override // defpackage.kma
    public final Object h(int i) {
        this.g = 0;
        return super.h(i);
    }

    @Override // defpackage.kma, java.util.Map
    public final int hashCode() {
        int i = this.g;
        if (i != 0) {
            return i;
        }
        int iHashCode = super.hashCode();
        this.g = iHashCode;
        return iHashCode;
    }

    @Override // defpackage.kma
    public final Object i(int i, Object obj) {
        this.g = 0;
        return super.i(i, obj);
    }

    @Override // defpackage.kma, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.g = 0;
        return super.put(obj, obj2);
    }
}
