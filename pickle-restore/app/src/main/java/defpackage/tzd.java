package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class tzd implements xfd {
    public final tzd a = this;
    public final cgd b = cgd.a(e5f.a);
    public final gte c;
    public final ggd d;
    public final mve e;
    public final ete f;
    public final cgd g;
    public final cgd h;
    public final cgd i;
    public final fbe j;
    public final cgd k;
    public final cgd l;
    public final cgd m;

    public tzd(bte bteVar) {
        dgd dgdVarC = dgd.c(bteVar);
        gte gteVar = new gte(dgdVarC);
        this.c = gteVar;
        dgd dgdVar = new dgd(gteVar, 5);
        dgd dgdVar2 = new dgd(dgdVar, 6);
        cgd cgdVarA = cgd.a(p4f.a);
        c7e c7eVar = n4f.a;
        ggd ggdVar = new ggd();
        ggdVar.b = ggd.c;
        ggdVar.a = c7eVar;
        this.d = ggdVar;
        cgd cgdVarA2 = cgd.a(new ybe(dgdVar, cgdVarA, ggdVar));
        this.e = new mve(dgdVar2, cgdVarA2);
        this.f = new ete(dgdVarC);
        this.g = cgd.a(a5f.a);
        cgd cgdVarA3 = cgd.a(v4f.a);
        this.h = cgdVarA3;
        this.i = cgd.a(new she(gteVar, cgdVarA3, 1));
        dgd dgdVar3 = new dgd(cgdVarA2, 2);
        int i = fgd.c;
        ArrayList arrayList = new ArrayList(1);
        List list = Collections.EMPTY_LIST;
        arrayList.add(dgdVar3);
        this.j = new fbe(new dgd(new fgd(arrayList, list), 1));
        this.k = cgd.a(u4f.a);
        this.l = cgd.a(new upe(cgd.a(w4f.a), cgdVarA2, cgdVarA, cgdVarA, ggdVar));
        this.m = cgd.a(new dgd(ggdVar, 7));
    }
}
