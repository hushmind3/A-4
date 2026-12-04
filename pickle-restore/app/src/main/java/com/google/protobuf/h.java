package com.google.protobuf;

import defpackage.cs4;
import defpackage.i41;
import defpackage.ig0;
import defpackage.je3;
import defpackage.n30;
import defpackage.tt9;
import defpackage.u95;
import defpackage.yr4;
import defpackage.zl3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements tt9 {
    public final a a;
    public final k b;
    public final cs4 c;

    public h(k kVar, cs4 cs4Var, a aVar) {
        this.b = kVar;
        cs4Var.getClass();
        this.c = cs4Var;
        this.a = aVar;
    }

    @Override // defpackage.tt9
    public final void a(Object obj, Object obj2) {
        i.w(this.b, obj, obj2);
    }

    @Override // defpackage.tt9
    public final void b(Object obj) {
        ((m) this.b).getClass();
        ((e) obj).unknownFields.e = false;
        this.c.getClass();
        je3.y(obj);
        throw null;
    }

    @Override // defpackage.tt9
    public final boolean c(Object obj) {
        this.c.getClass();
        je3.y(obj);
        throw null;
    }

    @Override // defpackage.tt9
    public final e d() {
        a aVar = this.a;
        return aVar instanceof e ? ((e) aVar).n() : ((u95) ((e) aVar).f(5)).e();
    }

    @Override // defpackage.tt9
    public final void e(Object obj, c cVar, yr4 yr4Var) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.tt9
    public final void f(Object obj, byte[] bArr, int i, int i2, n30 n30Var) {
        e eVar = (e) obj;
        if (eVar.unknownFields == l.f) {
            eVar.unknownFields = l.c();
        }
        throw ig0.d(obj);
    }

    @Override // defpackage.tt9
    public final void g(Object obj, zl3 zl3Var) {
        this.c.getClass();
        je3.y(obj);
        throw null;
    }

    @Override // defpackage.tt9
    public final int h(e eVar) {
        ((m) this.b).getClass();
        return eVar.unknownFields.hashCode();
    }

    @Override // defpackage.tt9
    public final int i(e eVar) {
        ((m) this.b).getClass();
        l lVar = eVar.unknownFields;
        int i = lVar.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < lVar.a; i2++) {
            int i3 = lVar.b[i2] >>> 3;
            iA += d.a(3, (i41) lVar.c[i2]) + d.i(i3) + d.h(2) + (d.h(1) * 2);
        }
        lVar.d = iA;
        return iA;
    }

    @Override // defpackage.tt9
    public final boolean j(e eVar, e eVar2) {
        m mVar = (m) this.b;
        mVar.getClass();
        l lVar = eVar.unknownFields;
        mVar.getClass();
        return lVar.equals(eVar2.unknownFields);
    }
}
