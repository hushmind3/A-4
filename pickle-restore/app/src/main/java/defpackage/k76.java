package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k76 {
    public static final j76 d = new j76(new w76(false, false, false, false, true, "    ", false, "type", true, vp2.c, true), ida.a);
    public final w76 a;
    public final e71 b;
    public final zl3 c = new zl3(20);

    public k76(w76 w76Var, e71 e71Var) {
        this.a = w76Var;
        this.b = e71Var;
    }

    public final Object a(KSerializer kSerializer, b bVar) {
        Decoder v86Var;
        kSerializer.getClass();
        if (bVar instanceof c) {
            v86Var = new f96(this, (c) bVar, (String) null, 12);
        } else if (bVar instanceof a) {
            v86Var = new g96(this, (a) bVar);
        } else {
            if (!(bVar instanceof m86) && !bVar.equals(JsonNull.INSTANCE)) {
                d21.g();
                return null;
            }
            v86Var = new v86(this, (d) bVar, null);
        }
        return v86Var.t(kSerializer);
    }

    public final Object b(String str, KSerializer kSerializer) {
        kSerializer.getClass();
        str.getClass();
        qc qcVarA = gge.a(this, str);
        Object objT = new n3b(this, ehc.OBJ, qcVarA, kSerializer.getDescriptor(), null).t(kSerializer);
        if (qcVarA.h() == 10) {
            return objT;
        }
        qc.t(qcVarA, "Expected EOF after parsing, but had " + ((String) qcVarA.g).charAt(qcVarA.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final b c(KSerializer kSerializer, Object obj) {
        kSerializer.getClass();
        z79 z79Var = new z79();
        new w86(this, new l90(z79Var, 4), 1).y(kSerializer, obj);
        Object obj2 = z79Var.a;
        if (obj2 != null) {
            return (b) obj2;
        }
        x16.j("result");
        throw null;
    }

    public final String d(KSerializer kSerializer, Object obj) {
        char[] cArr;
        kSerializer.getClass();
        kwd kwdVar = new kwd(6, false);
        wo1 wo1Var = wo1.c;
        synchronized (wo1Var) {
            o30 o30Var = wo1Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (o30Var.isEmpty() ? null : o30Var.removeLast());
            if (cArr2 != null) {
                wo1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        kwdVar.c = cArr;
        try {
            new o3b(new sw0(kwdVar), this, ehc.OBJ, new j86[ehc.X.a()]).y(kSerializer, obj);
            return kwdVar.toString();
        } finally {
            kwdVar.l();
        }
    }

    public final b e(String str) {
        str.getClass();
        return (b) b(str, h86.a);
    }
}
