package defpackage;

import android.media.Image;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e45 implements zp5 {
    public final zp5 b;
    public final Object a = new Object();
    public final HashSet c = new HashSet();

    public e45(zp5 zp5Var) {
        this.b = zp5Var;
    }

    @Override // defpackage.zp5
    public mp5 T() {
        return this.b.T();
    }

    public final void a(d45 d45Var) {
        synchronized (this.a) {
            this.c.add(d45Var);
        }
    }

    @Override // defpackage.zp5
    public final Image b0() {
        return this.b.b0();
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HashSet hashSet;
        this.b.close();
        synchronized (this.a) {
            hashSet = new HashSet(this.c);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((d45) it.next()).a(this);
        }
    }

    @Override // defpackage.zp5
    public yp5[] g() {
        return this.b.g();
    }

    @Override // defpackage.zp5
    public final int getFormat() {
        return this.b.getFormat();
    }

    @Override // defpackage.zp5
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // defpackage.zp5
    public int getWidth() {
        return this.b.getWidth();
    }
}
