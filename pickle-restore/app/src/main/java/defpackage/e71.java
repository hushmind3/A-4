package defpackage;

import androidx.compose.runtime.j;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a;
import com.google.android.libraries.places.internal.zzbtc;
import com.google.android.libraries.places.internal.zzccy;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class e71 implements ep0 {
    public final /* synthetic */ int a = 2;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object g;

    public e71(qkd qkdVar, String str, zxd zxdVar, zxd zxdVar2, boolean z) {
        new AtomicReferenceArray(2);
        q4f.l(qkdVar, "type");
        this.e = qkdVar;
        q4f.l(str, "fullMethodName");
        this.c = str;
        int iLastIndexOf = str.lastIndexOf(47);
        this.d = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        q4f.l(zxdVar, "requestMarshaller");
        this.f = zxdVar;
        q4f.l(zxdVar2, "responseMarshaller");
        this.g = zxdVar2;
        this.b = z;
    }

    public static String g(String str, String str2) {
        q4f.l(str, "fullServiceName");
        q4f.l(str2, "methodName");
        StringBuilder sb = new StringBuilder(str.length() + 1 + str2.length());
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        return sb.toString();
    }

    public static pkd h() {
        pkd pkdVar = new pkd();
        pkdVar.a = null;
        pkdVar.b = null;
        return pkdVar;
    }

    public KSerializer a(ha6 ha6Var, List list) {
        list.getClass();
        jc3 jc3Var = (jc3) ((Map) this.c).get(ha6Var);
        KSerializer kSerializerA = jc3Var != null ? jc3Var.a(list) : null;
        if (kSerializerA instanceof KSerializer) {
            return kSerializerA;
        }
        return null;
    }

    @Override // defpackage.ep0
    public void b(ConnectionResult connectionResult) {
        ((pd5) this.g).B1.post(new j85(this, false, connectionResult, 15));
    }

    public int c() {
        return ((era) ((dq7) this.d)).k();
    }

    public void d(ConnectionResult connectionResult) {
        ulc ulcVar = (ulc) ((pd5) this.g).Z.get((nv) this.d);
        if (ulcVar != null) {
            ulcVar.m(connectionResult);
        }
    }

    public ecd e(InputStream inputStream) {
        byte[] bArr;
        zxd zxdVar = (zxd) this.g;
        if (inputStream instanceof yxd) {
            yxd yxdVar = (yxd) inputStream;
            if (yxdVar.b == zxdVar.a) {
                try {
                    ecd ecdVar = yxdVar.a;
                    if (ecdVar != null) {
                        return ecdVar;
                    }
                    throw new IllegalStateException("message not available");
                } catch (IllegalStateException unused) {
                }
            }
        }
        x87 ocdVar = null;
        try {
            if (inputStream instanceof gjd) {
                int iAvailable = inputStream.available();
                if (iAvailable > 0 && iAvailable <= 4194304) {
                    ThreadLocal threadLocal = zxd.c;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i = iAvailable;
                    while (i > 0) {
                        int i2 = inputStream.read(bArr, iAvailable - i, i);
                        if (i2 == -1) {
                            break;
                        }
                        i -= i2;
                    }
                    if (i != 0) {
                        int i3 = iAvailable - i;
                        StringBuilder sb = new StringBuilder(String.valueOf(iAvailable).length() + 21 + String.valueOf(i3).length());
                        sb.append("size inaccurate: ");
                        sb.append(iAvailable);
                        sb.append(" != ");
                        sb.append(i3);
                        throw new RuntimeException(sb.toString());
                    }
                    ocdVar = x87.g(bArr, iAvailable);
                } else if (iAvailable == 0) {
                    return zxdVar.b;
                }
            }
            if (ocdVar == null) {
                ocdVar = new ocd(inputStream);
            }
            try {
                ddd dddVarA = zxdVar.a.a(ocdVar, ayd.a);
                try {
                    ocdVar.l(0);
                    return dddVarA;
                } catch (zzbtc e) {
                    throw e;
                }
            } catch (zzbtc e2) {
                throw new zzccy(vld.l.e("Invalid protobuf byte sequence").d(e2));
            }
        } catch (IOException e3) {
            cp4.l(e3);
            return null;
        }
    }

    public yxd f(Object obj) {
        return new yxd((ecd) obj, ((zxd) this.f).a);
    }

    public String toString() {
        switch (this.a) {
            case 5:
                v20 v20VarD = xre.d(this);
                v20VarD.f((String) this.c, "fullMethodName");
                v20VarD.f((qkd) this.e, "type");
                v20VarD.c("idempotent", false);
                v20VarD.c("safe", false);
                v20VarD.c("sampledToLocalTracing", this.b);
                v20VarD.f((zxd) this.f, "requestMarshaller");
                v20VarD.f((zxd) this.g, "responseMarshaller");
                v20VarD.f(null, "schemaDescriptor");
                v20VarD.b = true;
                return v20VarD.toString();
            default:
                return super.toString();
        }
    }

    public e71(pd5 pd5Var, a aVar, nv nvVar) {
        Objects.requireNonNull(pd5Var);
        this.g = pd5Var;
        this.e = null;
        this.f = null;
        this.b = false;
        this.c = aVar;
        this.d = nvVar;
    }

    public e71(String str, Long l, String str2, boolean z, String str3, String str4) {
        this.c = str;
        this.g = l;
        this.d = str2;
        this.b = z;
        this.e = str3;
        this.f = str4;
    }

    public e71(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.f = map4;
        this.g = map5;
        this.b = z;
    }

    public e71(int i, float f, nb8 nb8Var) {
        this.c = nb8Var;
        this.d = j.c(i);
        this.e = j.b(f);
        this.g = new dk6(i, 30, 100);
    }

    public e71(Map map, Map map2, Set set, Set set2, LinkedHashMap linkedHashMap, int i) {
        set2 = (i & 8) != 0 ? zj4.a : set2;
        boolean z = (i & 32) == 0;
        set.getClass();
        set2.getClass();
        this.c = map;
        this.d = map2;
        this.e = set;
        this.f = set2;
        this.g = linkedHashMap;
        this.b = z;
    }
}
