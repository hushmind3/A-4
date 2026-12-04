package defpackage;

import io.jsonwebtoken.JwtParser;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class qi {
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> a;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> b;

    public qi(l83 l83Var) {
        this.a = m1f.a(wj4.a);
        this.b = m1f.a(0);
    }

    public zq0 a(String str) {
        Object next;
        str.getClass();
        Iterator it = ((Iterable) this.a.getValue()).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((zq0) next).a.equals(str)) {
                return (zq0) next;
            }
        }
        next = null;
        return (zq0) next;
    }

    public String b(String str) {
        str.getClass();
        zq0 zq0VarA = a(str);
        if (zq0VarA != null) {
            return zq0VarA.b;
        }
        String strH0 = d4b.h0('/', str, str);
        int iS = d4b.S(strH0, JwtParser.SEPARATOR_CHAR, 0, 6);
        return iS > 0 ? strH0.substring(0, iS) : strH0;
    }

    public qi(List list) {
        list.getClass();
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = m1f.a(list);
        this.a = v0bVarA;
        this.b = v0bVarA;
    }
}
