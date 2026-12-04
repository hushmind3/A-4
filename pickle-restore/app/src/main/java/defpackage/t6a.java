package defpackage;

import com.google.android.gms.auth.blockstore.DeleteBytesRequest;
import com.google.android.gms.auth.blockstore.RetrieveBytesRequest;
import com.google.android.gms.auth.blockstore.RetrieveBytesResponse;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.pickle.client.secure.SecureBridgeError;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class t6a {
    public static final Set f = g40.T(new String[]{"keychainGet", "keychainSet", "keychainDelete"});
    public final ae5 a;
    public final r6a b;
    public final vy c;
    public final Object d = new Object();
    public Function1 e = new l1a(3);

    public t6a(ae5 ae5Var, r6a r6aVar, vy vyVar) {
        this.a = ae5Var;
        this.b = r6aVar;
        this.c = vyVar;
    }

    public static ArrayList b(String str, String str2, i6a i6aVar) {
        Boolean boolA = i6aVar.a("synchronizable");
        List listJ = boolA != null ? at2.j(boolA) : at2.k(Boolean.TRUE, Boolean.FALSE);
        ArrayList arrayList = new ArrayList(at2.e(listJ, 10));
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(new s6a(str, str2, ((Boolean) it.next()).booleanValue()));
        }
        return arrayList;
    }

    public final d a(String str, i6a i6aVar) {
        d dVarC;
        String strJ = i6aVar.j("service");
        if (!strJ.equals("com.pickle.client.secure") && !k4b.y(strJ, "com.pickle.client.secure.", false)) {
            zq9.m("invalid_argument", "service must be com.pickle.client.secure or start with com.pickle.client.secure.");
            return null;
        }
        String strJ2 = i6aVar.j("account");
        i6aVar.i("accessGroup");
        synchronized (this.d) {
            try {
                int iHashCode = str.hashCode();
                if (iHashCode == -190483443) {
                    if (str.equals("keychainDelete")) {
                        try {
                            dVarC = c(strJ, strJ2, i6aVar);
                            e();
                        } catch (Throwable th) {
                            e();
                            throw th;
                        }
                    }
                    int i = SecureBridgeError.c;
                    throw new SecureBridgeError("invalid_argument", "unknown keychain operation ".concat(str));
                }
                if (iHashCode == 101059636) {
                    if (str.equals("keychainGet")) {
                        dVarC = d(strJ, strJ2, i6aVar);
                    }
                    int i2 = SecureBridgeError.c;
                    throw new SecureBridgeError("invalid_argument", "unknown keychain operation ".concat(str));
                }
                if (iHashCode == 101071168 && str.equals("keychainSet")) {
                    try {
                        dVarC = f(strJ, strJ2, i6aVar);
                        e();
                    } catch (Throwable th2) {
                        e();
                        throw th2;
                    }
                }
                int i3 = SecureBridgeError.c;
                throw new SecureBridgeError("invalid_argument", "unknown keychain operation ".concat(str));
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return dVarC;
    }

    public final d c(String str, String str2, i6a i6aVar) {
        Object objAwait;
        ArrayList arrayListB = b(str, str2, i6aVar);
        int size = arrayListB.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            s6a s6aVar = (s6a) obj;
            if (this.a.a(s6aVar)) {
                z = true;
            }
            if (s6aVar.c) {
                String strA = s6aVar.a();
                ou4 ou4Var = this.b.a;
                new ArrayList();
                DeleteBytesRequest deleteBytesRequest = new DeleteBytesRequest(at2.j(strA), false);
                j jVarB = j.b();
                jVarB.e = new Feature[]{u3f.d};
                jVarB.d = new x8c(ou4Var, deleteBytesRequest, 14);
                jVarB.c = false;
                jVarB.b = 1669;
                Task taskC = ou4Var.c(1, jVarB.a());
                taskC.getClass();
                try {
                    objAwait = Tasks.await(taskC, 10L, TimeUnit.SECONDS);
                } catch (Exception unused) {
                    objAwait = null;
                }
                Boolean bool = (Boolean) objAwait;
                if (bool != null ? bool.booleanValue() : false) {
                    z = true;
                }
            }
        }
        return f86.a(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [byte[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final d d(String str, String str2, i6a i6aVar) throws SecureBridgeError {
        String str3;
        Object obj;
        Object objAwait;
        Map mapUnmodifiableMap;
        RetrieveBytesResponse.BlockstoreData blockstoreData;
        v20 v20VarE;
        ArrayList arrayListB = b(str, str2, i6aVar);
        int size = arrayListB.size();
        boolean z = false;
        int i = 0;
        do {
            ae5 ae5Var = this.a;
            if (i >= size) {
                int size2 = arrayListB.size();
                int i2 = 0;
                do {
                    str3 = null;
                    if (i2 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayListB.get(i2);
                    i2++;
                } while (!((s6a) obj).c);
                s6a s6aVar = (s6a) obj;
                if (s6aVar != null) {
                    String strA = s6aVar.a();
                    ou4 ou4Var = this.b.a;
                    new ArrayList();
                    RetrieveBytesRequest retrieveBytesRequest = new RetrieveBytesRequest(at2.j(strA), false);
                    j jVarB = j.b();
                    jVarB.e = new Feature[]{u3f.e};
                    jVarB.d = new sac(ou4Var, retrieveBytesRequest, 11);
                    jVarB.c = false;
                    jVarB.b = 1668;
                    Task taskC = ou4Var.c(0, jVarB.a());
                    taskC.getClass();
                    try {
                        objAwait = Tasks.await(taskC, 10L, TimeUnit.SECONDS);
                    } catch (Exception unused) {
                        objAwait = null;
                    }
                    RetrieveBytesResponse retrieveBytesResponse = (RetrieveBytesResponse) objAwait;
                    byte[] r1 = (retrieveBytesResponse == null || (mapUnmodifiableMap = Collections.unmodifiableMap(retrieveBytesResponse.c)) == null || (blockstoreData = (RetrieveBytesResponse.BlockstoreData) mapUnmodifiableMap.get(strA)) == null) ? null : blockstoreData.a;
                    if (r1 != null) {
                        ae5Var.j(s6aVar, new v20((Cloneable) r1, "after_first_unlock", str3, z, 13));
                        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(r1);
                        strEncodeToString.getClass();
                        return f86.c(strEncodeToString);
                    }
                }
                return JsonNull.INSTANCE;
            }
            Object obj2 = arrayListB.get(i);
            i++;
            v20VarE = ae5Var.e((s6a) obj2);
        } while (v20VarE == null);
        if (((String) v20VarE.e) != null) {
            String strI = i6aVar.i("prompt");
            if (strI == null) {
                strI = "";
            }
            if (!((Boolean) this.c.invoke(strI)).booleanValue()) {
                zq9.m("keychain_auth_failed", "device owner authentication failed");
                return null;
            }
        }
        String strEncodeToString2 = Base64.getUrlEncoder().withoutPadding().encodeToString((byte[]) v20VarE.c);
        strEncodeToString2.getClass();
        return f86.c(strEncodeToString2);
    }

    public final ArrayList e() {
        ArrayList arrayListG = this.a.g();
        this.e.invoke(Boolean.valueOf(!arrayListG.isEmpty()));
        return arrayListG;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r4.equals("after_first_unlock") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (r4.equals("when_unlocked_this_device_only") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r4.equals("after_first_unlock_this_device_only") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r4.equals("when_unlocked") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004f, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0053, code lost:
    
        r9 = new defpackage.s6a(r11, r12, r0);
        r11 = r13.i("accessControl");
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r11 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r11.length() <= 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0069, code lost:
    
        r12 = r10.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        if (r11 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        if (r0 != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        switch(r11.hashCode()) {
            case -1849133753: goto L48;
            case -1612912776: goto L45;
            case -1226115345: goto L42;
            case -833505080: goto L39;
            default: goto L52;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
    
        if (r11.equals("biometry_any") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
    
        if (r11.equals("user_presence") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        if (r11.equals("biometry_current_set") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0098, code lost:
    
        if (r11.equals("device_passcode") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009a, code lost:
    
        r12.a(r9);
        r12.j(r9, new defpackage.v20((java.lang.Cloneable) r2, r3, r11, r5, 13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00aa, code lost:
    
        return kotlinx.serialization.json.JsonNull.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
    
        defpackage.zq9.m("invalid_argument", "unknown accessControl value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b0, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b1, code lost:
    
        defpackage.zq9.m("invalid_argument", "accessControl requires synchronizable false");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b6, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b7, code lost:
    
        r5 = r0;
        r12.j(r9, new defpackage.v20((java.lang.Cloneable) r2, r3, r4, r5, 13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c3, code lost:
    
        if (r5 == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c5, code lost:
    
        r10 = r10.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cb, code lost:
    
        if (r10.a() == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d5, code lost:
    
        if (r10.b(r2, r9.a()) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d7, code lost:
    
        r12.j(r9, new defpackage.v20((java.lang.Cloneable) r2, r3, r4, r5, 13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e4, code lost:
    
        return kotlinx.serialization.json.JsonNull.INSTANCE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte[], java.lang.Cloneable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.serialization.json.JsonNull f(java.lang.String r11, java.lang.String r12, defpackage.i6a r13) throws com.pickle.client.secure.SecureBridgeError {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t6a.f(java.lang.String, java.lang.String, i6a):kotlinx.serialization.json.JsonNull");
    }
}
