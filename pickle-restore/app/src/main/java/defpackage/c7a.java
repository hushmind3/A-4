package defpackage;

import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.json.c;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class c7a {
    public static final Set v = kotlin.collections.ArraysKt.toSet(new String[]{"approve_transfer", "enter_transfer_code"});
    public final mda a;
    public final e6 b;
    public final int c;
    public final ri9 d;
    public final hd5 e;
    public final tz9 f;
    public final t6a g;
    public final tz9 h;
    public final iz i;
    public final OkHttpClient j;
    public final kotlinx.coroutines.CoroutineScope k;
    public final u6a l;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> m;
    public final kotlinx.coroutines.flow.StateFlow<Object> n;
    public f7a o;
    public x7a p;
    public cv5 q;
    public String r;
    public kotlinx.coroutines.Job s;
    public int t;
    public final kotlinx.coroutines.CoroutineScope u;

    public c7a(mda mdaVar, e6 e6Var, f7a f7aVar, int i, ri9 ri9Var, vy vyVar, hd5 hd5Var, tz9 tz9Var, t6a t6aVar, tz9 tz9Var2, iz izVar, OkHttpClient okHttpClient, kotlinx.coroutines.CoroutineScope ec3Var) {
        mdaVar.getClass();
        e6Var.getClass();
        okHttpClient.getClass();
        ec3Var.getClass();
        this.a = mdaVar;
        this.b = e6Var;
        this.c = i;
        this.d = ri9Var;
        this.e = hd5Var;
        this.f = tz9Var;
        this.g = t6aVar;
        this.h = tz9Var2;
        this.i = izVar;
        this.j = okHttpClient;
        this.k = ec3Var;
        this.l = new u6a(vyVar);
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new uc6());
        this.m = v0bVarA;
        this.n = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0bVarA);
        t6aVar.e = new c2a(this, 1);
        this.o = f7aVar;
        k7b k7bVarB = uhe.b();
        as3 as3Var = j54.a;
        this.u = zye.a(nye.C(k7bVarB, pq3.c));
    }

    public static void d(c7a c7aVar, String str) {
        c7aVar.getClass();
        qce.f(c7aVar.k, null, null, new v09(12, (kotlin.coroutines.Continuation) null, c7aVar, wj4.a, str), 3);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0040 -> B:21:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.mc3 r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.v6a
            if (r0 == 0) goto L13
            r0 = r5
            v6a r0 = (defpackage.v6a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            v6a r0 = new v6a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            kotlinx.coroutines.Job r1 = r0.a
            defpackage.ac5.d(r5)
            goto L43
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.in3.j(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.ac5.d(r5)
        L31:
            kotlinx.coroutines.Job r1 = r4.s
            if (r1 != 0) goto L36
            goto L47
        L36:
            r0.a = r1
            r0.d = r2
            java.lang.Object r5 = r1.join(r0)
            af3 r3 = defpackage.af3.a
            if (r5 != r3) goto L43
            return r3
        L43:
            kotlinx.coroutines.Job r5 = r4.s
            if (r5 != r1) goto L31
        L47:
            kxb r4 = defpackage.kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7a.a(mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:74:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(String str, r7 r7Var, mc3 mc3Var) {
        w6a w6aVar;
        String str2;
        c7a c7aVar;
        String str3;
        r7 r7Var2;
        cv5 cv5Var;
        x7a x7aVar;
        u6a u6aVar;
        boolean zA;
        String str4;
        if (mc3Var instanceof w6a) {
            w6aVar = (w6a) mc3Var;
            int i = w6aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                w6aVar.e = i - Integer.MIN_VALUE;
            } else {
                w6aVar = new w6a(this, mc3Var);
            }
        } else {
            w6aVar = new w6a(this, mc3Var);
        }
        w6a w6aVar2 = w6aVar;
        Object obj = w6aVar2.c;
        af3 af3Var = af3.a;
        int i2 = w6aVar2.e;
        if (i2 == 0) {
            ac5.d(obj);
            if (x16.d(this.r, str)) {
                w6aVar2.a = str;
                w6aVar2.b = r7Var;
                w6aVar2.e = 1;
                if (a(w6aVar2) != af3Var) {
                }
                return af3Var;
            }
            if (r7Var.a()) {
                u6a u6aVar2 = this.l;
                u6aVar2.getClass();
                str.getClass();
                ((t8) ((ri9) u6aVar2.a.invoke(str)).b).f("secure.kv", null);
                u6a u6aVar3 = this.l;
                u6aVar3.getClass();
                ((t8) ((ri9) u6aVar3.a.invoke(str)).b).f("secure.state", null);
            }
            return kotlin.Unit.INSTANCE;
        }
        if (i2 == 1) {
            r7Var = w6aVar2.b;
            str = w6aVar2.a;
            ac5.d(obj);
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r7Var2 = w6aVar2.b;
            str3 = w6aVar2.a;
            ac5.d(obj);
            c7aVar = this;
        }
        if (!x16.d(c7aVar.r, str3)) {
            return kotlin.Unit.INSTANCE;
        }
        c7aVar.t++;
        c7aVar.s = null;
        cv5Var = c7aVar.q;
        if (cv5Var != null) {
            ((AtomicReference) cv5Var.b).set(k6a.c);
        }
        c7aVar.q = null;
        x7aVar = c7aVar.p;
        if (x7aVar != null) {
            x7aVar.a();
        }
        c7aVar.p = null;
        if (r7Var2.a()) {
            u6a u6aVar4 = c7aVar.l;
            u6aVar4.getClass();
            str3.getClass();
            ((t8) ((ri9) u6aVar4.a.invoke(str3)).b).f("secure.kv", null);
        }
        u6aVar = c7aVar.l;
        zA = r7Var2.a();
        synchronized (u6aVar.b) {
            try {
                str4 = u6aVar.c;
                if (zA && str4 != null) {
                    ((t8) ((ri9) u6aVar.a.invoke(str4)).b).f("secure.state", null);
                }
                u6aVar.c = null;
                wj4 wj4Var = wj4.a;
                u6aVar.d = wj4Var;
                u6aVar.e = wj4Var;
                u6aVar.f = false;
                u6aVar.h = null;
                u6aVar.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        u6aVar.a();
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = c7aVar.m;
        uc6 uc6Var = new uc6();
        v0bVar.getClass();
        v0bVar.setValue(uc6Var);
        c7aVar.r = null;
        return kotlin.Unit.INSTANCE;
        if (!x16.d(this.r, str)) {
            return kotlin.Unit.INSTANCE;
        }
        int iOrdinal = r7Var.ordinal();
        if (iOrdinal == 0) {
            str2 = "sign_out";
        } else if (iOrdinal == 1) {
            str2 = "account_deleted";
        } else if (iOrdinal == 2) {
            str2 = "session_expired";
        } else {
            if (iOrdinal != 3) {
                d21.g();
                return null;
            }
            str2 = "dev_reset";
        }
        Map mapSingletonMap = Collections.singletonMap("reason", f86.c(str2));
        mapSingletonMap.getClass();
        w6aVar2.a = str;
        w6aVar2.b = r7Var;
        w6aVar2.e = 2;
        c7aVar = this;
        if (c7aVar.e("account_end", mapSingletonMap, 3.0d, w6aVar2) != af3Var) {
            r7 r7Var3 = r7Var;
            str3 = str;
            r7Var2 = r7Var3;
            if (!x16.d(c7aVar.r, str3)) {
                return kotlin.Unit.INSTANCE;
            }
            c7aVar.t++;
            c7aVar.s = null;
            cv5Var = c7aVar.q;
            if (cv5Var != null) {
                ((AtomicReference) cv5Var.b).set(k6a.c);
            }
            c7aVar.q = null;
            x7aVar = c7aVar.p;
            if (x7aVar != null) {
                x7aVar.a();
            }
            c7aVar.p = null;
            if (r7Var2.a()) {
                u6a u6aVar5 = c7aVar.l;
                u6aVar5.getClass();
                str3.getClass();
                ((t8) ((ri9) u6aVar5.a.invoke(str3)).b).f("secure.kv", null);
            }
            u6aVar = c7aVar.l;
            zA = r7Var2.a();
            synchronized (u6aVar.b) {
                str4 = u6aVar.c;
                if (zA) {
                    ((t8) ((ri9) u6aVar.a.invoke(str4)).b).f("secure.state", null);
                }
                u6aVar.c = null;
                wj4 wj4Var2 = wj4.a;
                u6aVar.d = wj4Var2;
                u6aVar.e = wj4Var2;
                u6aVar.f = false;
                u6aVar.h = null;
                u6aVar.i = null;
                u6aVar.a();
                kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar2 = c7aVar.m;
                uc6 uc6Var2 = new uc6();
                v0bVar2.getClass();
                v0bVar2.setValue(uc6Var2);
                c7aVar.r = null;
                return kotlin.Unit.INSTANCE;
            }
        }
        return af3Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0087, code lost:
    
        if (defpackage.k1f.c(200, r2) == r8) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a7, code lost:
    
        if (e("push", r2, 20.0d, r1) == r8) goto L39;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0087 -> B:17:0x0044). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.util.Map r15, defpackage.mc3 r16) {
        /*
            r14 = this;
            r1 = r16
            boolean r2 = r1 instanceof defpackage.x6a
            if (r2 == 0) goto L15
            r2 = r1
            x6a r2 = (defpackage.x6a) r2
            int r3 = r2.e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.e = r3
            goto L1a
        L15:
            x6a r2 = new x6a
            r2.<init>(r14, r1)
        L1a:
            java.lang.Object r1 = r2.c
            int r3 = r2.e
            r4 = 0
            r5 = 3
            r6 = 2
            r7 = 1
            af3 r8 = defpackage.af3.a
            if (r3 == 0) goto L50
            if (r3 == r7) goto L46
            if (r3 == r6) goto L3b
            if (r3 != r5) goto L35
            java.util.Map r0 = r2.a
            java.util.Map r0 = (java.util.Map) r0
            defpackage.ac5.d(r1)
            goto Laa
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.in3.j(r0)
            return r4
        L3b:
            long r9 = r2.b
            java.util.Map r3 = r2.a
            java.util.Map r3 = (java.util.Map) r3
            defpackage.ac5.d(r1)
        L44:
            r1 = r3
            goto L5b
        L46:
            long r9 = r2.b
            java.util.Map r3 = r2.a
            java.util.Map r3 = (java.util.Map) r3
            defpackage.ac5.d(r1)
            goto L74
        L50:
            defpackage.ac5.d(r1)
            long r9 = java.lang.System.currentTimeMillis()
            r11 = 8000(0x1f40, double:3.9525E-320)
            long r9 = r9 + r11
            r1 = r15
        L5b:
            long r11 = java.lang.System.currentTimeMillis()
            int r3 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r3 >= 0) goto L8d
            r3 = r1
            java.util.Map r3 = (java.util.Map) r3
            r2.a = r3
            r2.b = r9
            r2.e = r7
            java.lang.Object r3 = r14.a(r2)
            if (r3 != r8) goto L73
            goto La9
        L73:
            r3 = r1
        L74:
            x7a r1 = r14.p
            if (r1 != 0) goto L8a
            r1 = r3
            java.util.Map r1 = (java.util.Map) r1
            r2.a = r1
            r2.b = r9
            r2.e = r6
            r11 = 200(0xc8, double:9.9E-322)
            java.lang.Object r1 = defpackage.k1f.c(r11, r2)
            if (r1 != r8) goto L44
            goto La9
        L8a:
            r1 = r2
            r2 = r3
            goto L90
        L8d:
            r13 = r2
            r2 = r1
            r1 = r13
        L90:
            x7a r3 = r14.p
            if (r3 != 0) goto L97
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L97:
            r1.a = r4
            r1.b = r9
            r1.e = r5
            r5 = r1
            java.lang.String r1 = "push"
            r3 = 4626322717216342016(0x4034000000000000, double:20.0)
            r0 = r14
            java.lang.Object r0 = r0.e(r1, r2, r3, r5)
            if (r0 != r8) goto Laa
        La9:
            return r8
        Laa:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7a.c(java.util.Map, mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, Map map, double d, mc3 mc3Var) {
        y6a y6aVar;
        if (mc3Var instanceof y6a) {
            y6aVar = (y6a) mc3Var;
            int i = y6aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                y6aVar.c = i - Integer.MIN_VALUE;
            } else {
                y6aVar = new y6a(this, mc3Var);
            }
        } else {
            y6aVar = new y6a(this, mc3Var);
        }
        Object obj = y6aVar.a;
        int i2 = y6aVar.c;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        int i3 = 1;
        kotlin.coroutines.Continuation lc3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                ac5.d(obj);
                return kxbVar;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        x7a x7aVar = this.p;
        if (x7aVar != null) {
            kotlinx.coroutines.CompletableDeferred<Object> yy2VarB = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null);
            x7aVar.f(str, map, new o1a(yy2VarB, i3));
            p91 p91Var = new p91(yy2VarB, lc3Var, 5);
            y6aVar.c = 1;
            Object objG = doe.g((long) (d * 1000.0d), p91Var, y6aVar);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
            }
        }
        return kxbVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00b0, please report this as an issue */
    public final Object f(String str, Map map, mc3 mc3Var) {
        z6a z6aVar;
        String str2;
        Map map2;
        String str3;
        m7a m7aVar;
        if (mc3Var instanceof z6a) {
            z6aVar = (z6a) mc3Var;
            int i = z6aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z6aVar.e = i - Integer.MIN_VALUE;
            } else {
                z6aVar = new z6a(this, mc3Var);
            }
        } else {
            z6aVar = new z6a(this, mc3Var);
        }
        Object objW = z6aVar.c;
        Object obj = af3.a;
        int i2 = z6aVar.e;
        if (i2 == 0) {
            ac5.d(objW);
            if (this.r == null) {
                return new k7a("session_unavailable", "");
            }
            z6aVar.a = str;
            z6aVar.b = map;
            z6aVar.e = 1;
            if (a(z6aVar) != obj) {
                str2 = str;
                map2 = map;
            }
            return obj;
        }
        if (i2 == 1) {
            map2 = z6aVar.b;
            String str4 = z6aVar.a;
            ac5.d(objW);
            str2 = str4;
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Map map3 = z6aVar.b;
            str3 = z6aVar.a;
            ac5.d(objW);
        }
        m7aVar = (m7a) objW;
        if (m7aVar instanceof k7a) {
            Log.e("SecureExecutor", "secure_run " + str3 + " failed: " + ((k7a) m7aVar).a);
        }
        return m7aVar;
        x7a x7aVar = this.p;
        if (x7aVar == null) {
            return new k7a("program_unavailable", "");
        }
        z6aVar.a = str2;
        z6aVar.b = null;
        z6aVar.e = 2;
        if (x7aVar.i) {
            objW = new k7a("program_unavailable", "");
        } else {
            String strD = x7a.d(new c(map2));
            kotlinx.coroutines.CompletableDeferred<Object> yy2VarB = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null);
            qce.f(x7aVar.d, null, null, new vt5(x7aVar, str2, strD, yy2VarB, (kotlin.coroutines.Continuation) null, 17), 3);
            objW = yy2VarB.await(z6aVar);
        }
        if (objW != obj) {
            str3 = str2;
            m7aVar = (m7a) objW;
            if (m7aVar instanceof k7a) {
                Log.e("SecureExecutor", "secure_run " + str3 + " failed: " + ((k7a) m7aVar).a);
            }
            return m7aVar;
        }
        return obj;
    }

    public final void g() {
        boolean z;
        f7a f7aVar;
        boolean z2 = true;
        int i = this.t + 1;
        this.t = i;
        this.s = null;
        cv5 cv5Var = this.q;
        if (cv5Var != null) {
            ((AtomicReference) cv5Var.b).set(k6a.c);
        }
        this.q = null;
        x7a x7aVar = this.p;
        if (x7aVar != null) {
            x7aVar.a();
        }
        this.p = null;
        u6a u6aVar = this.l;
        synchronized (u6aVar.b) {
            if (u6aVar.f) {
                u6aVar.f = false;
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            u6aVar.a();
        }
        this.l.b(null, null);
        u6a u6aVar2 = this.l;
        synchronized (u6aVar2.b) {
            if (u6aVar2.e.isEmpty()) {
                z2 = false;
            } else {
                u6aVar2.e = wj4.a;
            }
        }
        if (z2) {
            u6aVar2.a();
        }
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.m;
        uc6 uc6Var = new uc6();
        v0bVar.getClass();
        v0bVar.setValue(uc6Var);
        String str = this.r;
        if (str == null || (f7aVar = this.o) == null) {
            return;
        }
        this.s = qce.f(this.k, null, null, new a7a(i, this, str, f7aVar, null), 3);
    }
}
