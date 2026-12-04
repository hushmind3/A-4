package defpackage;

import com.pickle.client.app.auth.GoogleSignInFailure;
import com.pickle.client.app.auth.IdentitySignInFailure;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class q48 {
    public static final LocalDate A;
    public static final Map B;
    public static final Set C;
    public static final Set D;
    public static final Map z;
    public final y38 a;
    public a58 b;
    public a58 d;
    public g8 e;
    public v7 f;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public a58 j;
    public boolean k;
    public int l;
    public final LinkedHashMap m;
    public boolean n;
    public vb8 o;
    public y48 p;
    public Function1 q;
    public x48 r;
    public t48 s;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> t;
    public final kotlinx.coroutines.flow.StateFlow<Object> u;
    public final kotlinx.coroutines.flow.MutableStateFlow<Object> v;
    public final kotlinx.coroutines.flow.StateFlow<Object> w;
    public final LinkedHashMap x;
    public final kab y;
    public long c = System.nanoTime();
    public final LinkedHashMap g = new LinkedHashMap();

    static {
        kotlin.collections.ArraysKt.toSet(new String[]{"phone_sign_in_request", "phone_sign_in_verify", "phone_sign_in_not_received", "play_character_voice_sample", "contacts_sync", "profile_phone_request", "profile_phone_verify", "profile_phone_not_received", "onboarding_consents", "account_consents", "onboarding_region_check", "onboarding_complete", "region_waitlist_join", "invite_waitlist_join", "invite_code_claim", "set_character_body", "save_character_voice"});
        Map mapSingletonMap = Collections.singletonMap("onboarding_complete", z8.g);
        mapSingletonMap.getClass();
        z = mapSingletonMap;
        LocalDate localDateOf = LocalDate.of(1900, 1, 1);
        localDateOf.getClass();
        A = localDateOf;
        int i = 21;
        B = bb7.j(new vb8("onboarding.region_name", new my(i, new a48(22))), new vb8("onboarding.region_waitlist_joined", new my(i, new a48(5))), new vb8("onboarding.region_waitlist_phone", new my(i, new a48(14))), new vb8("onboarding.region_waitlist_place", new my(i, new a48(15))), new vb8("onboarding.invite_waitlist_joined", new my(i, new a48(16))), new vb8("onboarding.step", new my(i, new a48(17))), new vb8("permission.location_level", new my(i, new a48(18))), new vb8("onboarding.signed_in", new my(i, new a48(19))), new vb8("onboarding.suspension_reason", new my(i, new a48(20))), new vb8("onboarding.display_name", new my(i, new a48(i))), new vb8("onboarding.birthday", new my(i, new a48(23))), new vb8("onboarding.consented", new my(i, new ui6(26))), new vb8("onboarding.consent_marketing", new my(i, new ui6(27))), new vb8("onboarding.model_training_consented", new my(i, new ui6(28))), new vb8("onboarding.model_training_consent_recorded", new my(21, new ui6(29))), new vb8("onboarding.character_name", new my(21, new a48(0))), new vb8("onboarding.character_name_object", new my(21, new a48(1))), new vb8("onboarding.character_name_subject", new my(21, new a48(2))), new vb8("onboarding.jaum_glyph", new my(21, new a48(3))), new vb8("onboarding.name_suggestions", new my(21, new a48(4))), new vb8("onboarding.rejection", new my(21, new a48(6))), new vb8("onboarding.market", new my(21, new a48(7))), new vb8("device.kakao_sign_in_available", new my(21, new a48(8))), new vb8("device.line_sign_in_available", new my(21, new a48(9))), new vb8("onboarding.pending_identity_provider", new my(21, new a48(10))), new vb8("device.language", new my(21, new a48(11))), new vb8("device.now_epoch_ms", new my(21, new a48(12))), new vb8("keyboard.inset", new my(21, new a48(13))));
        C = kotlin.collections.ArraysKt.toSet(new String[]{"onboarding", "permission"});
        D = pia.h("device");
    }

    public q48(g8 g8Var, y38 y38Var) {
        a58 a58Var;
        this.a = y38Var;
        this.e = g8Var;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.h = linkedHashMap;
        this.i = new LinkedHashMap();
        this.m = new LinkedHashMap();
        this.r = x48.CHAT_ROOM;
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(twa.b);
        this.v = v0bVarA;
        this.w = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0bVarA);
        a58 a58Var2 = a58.LOGIN;
        if (g8Var != null) {
            a58.b.getClass();
            a58Var = a58.c;
        } else {
            a58Var = a58Var2;
        }
        this.b = a58Var;
        linkedHashMap.put(a58Var, 1);
        Map map = B;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(cb7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap2.put(entry.getKey(), (g16) ((Function1) entry.getValue()).invoke(this));
        }
        this.x = bb7.m(linkedHashMap2, this.a.C);
        cx2 cx2Var = (cx2) this.a.t.invoke(this.b);
        if (((cx2Var != null && cx2Var.a == null) ? cx2Var.b : null) != null) {
            this.j = this.b;
        }
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVarA2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(s());
        this.t = v0bVarA2;
        this.u = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0bVarA2);
        m(null);
        if (this.b == a58Var2) {
            this.a.E.invoke();
        }
        if (g8Var != null) {
            w();
        }
        this.y = new kab(new b48(this, 3));
    }

    public static a58 u(z8 z8Var) {
        int iOrdinal = z8Var.ordinal();
        if (iOrdinal == 0) {
            return a58.NAME;
        }
        if (iOrdinal == 1) {
            return a58.BIRTHDAY;
        }
        if (iOrdinal != 2 && iOrdinal != 3) {
            if (iOrdinal == 4) {
                return a58.CHARACTER_NAME;
            }
            d21.g();
        }
        return null;
    }

    public final void a(a58 a58Var) {
        a58 a58Var2 = this.b;
        if (a58Var == a58Var2) {
            return;
        }
        a58 a58Var3 = a58.CHARACTER_VOICE;
        y38 y38Var = this.a;
        if (a58Var2 == a58Var3) {
            y38Var.l.invoke();
        }
        this.b = a58Var;
        if (this.d != a58Var) {
            this.d = null;
        }
        LinkedHashMap linkedHashMap = this.h;
        Integer num = (Integer) linkedHashMap.get(a58Var);
        linkedHashMap.put(a58Var, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        cx2 cx2Var = (cx2) y38Var.t.invoke(a58Var);
        bx2 bx2Var = (cx2Var != null && cx2Var.a == null) ? cx2Var.b : null;
        if (bx2Var != null) {
            this.j = a58Var;
            if (this.l == 0) {
                String str = bx2Var.a;
                LinkedHashMap linkedHashMap2 = this.i;
                Integer num2 = (Integer) linkedHashMap2.get(str);
                linkedHashMap2.put(str, Integer.valueOf((num2 != null ? num2.intValue() : 0) + 1));
            }
        }
        if (a58Var == a58.SUSPENDED) {
            b(null);
        }
        if (a58Var == a58.LOGIN) {
            y38Var.E.invoke();
        }
        m(a58Var2);
        n();
        y38Var.u.invoke();
    }

    public final void b(b bVar) {
        if (this.p == null) {
            return;
        }
        Function1 function1 = this.q;
        this.q = null;
        this.p = null;
        n();
        if (function1 != null) {
            function1.invoke(bVar);
        }
    }

    public final i9 c() {
        int i = 0;
        i9 i9Var = new i9(0);
        kotlin.coroutines.Continuation lc3Var = null;
        ((n03) i9Var.h).a = new h48(this, lc3Var, i);
        int i2 = 1;
        ((n03) i9Var.h).b = new h48(this, lc3Var, i2);
        int i3 = 2;
        ((n03) i9Var.h).c = new h48(this, lc3Var, i3);
        n03 n03Var = (n03) i9Var.h;
        n03Var.g = new b48(this, i2);
        n03Var.d = new h48(this, lc3Var, 3);
        v7 v7Var = (v7) i9Var.b;
        v7Var.b = new eo(this, i3);
        v7Var.c = new d48(this, 0);
        ((qq9) i9Var.g).e = new g48(this, lc3Var, i2);
        ((qq9) i9Var.d).a = new i48(this, lc3Var, i);
        ((zk7) i9Var.f).b = new g48(this, lc3Var, i);
        return i9Var;
    }

    public final bx2 d() {
        cx2 cx2Var = (cx2) this.a.t.invoke(this.b);
        if (cx2Var != null) {
            return cx2Var.b;
        }
        return null;
    }

    public final ArrayList e() {
        String str;
        boolean zContains;
        g8 g8Var = this.e;
        y38 y38Var = this.a;
        if (g8Var == null || (str = ((x7) g8Var.h.a.getValue()).e) == null) {
            str = (String) y38Var.A.invoke();
        }
        ArrayList arrayList = new ArrayList();
        hn4 hn4Var = a58.C1;
        hn4Var.getClass();
        x2 x2Var = new x2(hn4Var, 0);
        while (x2Var.hasNext()) {
            Object next = x2Var.next();
            cx2 cx2Var = (cx2) y38Var.t.invoke((a58) next);
            if (cx2Var == null) {
                zContains = false;
            } else {
                Set set = cx2Var.e;
                zContains = set != null ? set.contains(str) : true;
            }
            if (zContains) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final boolean f() {
        cx2 cx2Var;
        return (this.e == null || (cx2Var = (cx2) this.a.t.invoke(this.b)) == null || !cx2Var.c) ? false : true;
    }

    public final boolean g() {
        g8 g8Var = this.e;
        if (g8Var != null && !this.n) {
            u7 u7VarF = g8Var.f();
            if (u7VarF == null) {
                return true;
            }
            if (!u7VarF.equals(t7.a)) {
                if (u7VarF instanceof s7) {
                    String str = ((s7) u7VarF).a;
                    a58.b.getClass();
                    if (si6.j(str) == null) {
                        return true;
                    }
                } else {
                    d21.g();
                }
            }
        }
        return false;
    }

    public final i9 h(i9 i9Var) {
        i9 i9Var2 = new i9(0);
        i9Var2.b = (v7) i9Var.b;
        i9Var2.c = (zk7) i9Var.c;
        i9Var2.e = (l2b) i9Var.e;
        i9Var2.g = (qq9) i9Var.g;
        i9Var2.h = (n03) i9Var.h;
        i9Var2.j = (ej) i9Var.j;
        i9Var2.k = (fo5) i9Var.k;
        qq9 qq9Var = new qq9();
        kotlin.coroutines.Continuation lc3Var = null;
        qq9Var.a = new i48(this, lc3Var, 1);
        qq9 qq9Var2 = (qq9) i9Var.d;
        qq9Var.b = (Function3) qq9Var2.b;
        qq9Var.c = (r1) qq9Var2.c;
        qq9Var.d = (sha) qq9Var2.d;
        qq9Var.e = (Function3) qq9Var2.e;
        qq9Var.f = (wha) qq9Var2.f;
        i9Var2.d = qq9Var;
        zk7 zk7Var = new zk7(10, false);
        zk7Var.b = new g48(this, lc3Var, 2);
        zk7Var.c = (xha) ((zk7) i9Var.f).c;
        i9Var2.f = zk7Var;
        return i9Var2;
    }

    public final void i(a58 a58Var, int i) {
        Integer num;
        int i2;
        a58Var.getClass();
        a58 a58Var2 = this.b;
        if (a58Var == a58Var2 && (num = (Integer) this.h.get(a58Var2)) != null && num.intValue() == i) {
            int iOrdinal = this.b.ordinal();
            a58 a58Var3 = null;
            if (iOrdinal != 0) {
                switch (iOrdinal) {
                    default:
                        switch (iOrdinal) {
                            case 13:
                                if (this.e != null && this.k) {
                                    a58Var3 = a58.LOCATION_ACCESS;
                                }
                                break;
                            case 14:
                                if (this.e != null) {
                                    a58Var3 = a58.LOADING;
                                }
                                break;
                        }
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        if (this.e != null) {
                            a58 a58Var4 = this.b;
                            ArrayList arrayListE = e();
                            int iIndexOf = arrayListE.indexOf(a58Var4);
                            if (iIndexOf >= 0 && (i2 = iIndexOf + 1) < arrayListE.size()) {
                                a58Var3 = (a58) arrayListE.get(i2);
                            }
                        }
                        break;
                }
            } else if (this.e == null) {
                a58Var3 = a58.PHONE;
            }
            if (a58Var3 == null) {
                return;
            }
            this.l++;
            try {
                a(a58Var3);
            } finally {
                this.l--;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022  */
    /* JADX WARN: Code duplicated, block: B:18:0x002c  */
    /* JADX WARN: Code duplicated, block: B:40:? A[SYNTHETIC] */
    public final void j() {
        a58 a58Var;
        ArrayList arrayListE;
        int iIndexOf;
        a58 a58Var2 = this.b;
        int iOrdinal = a58Var2.ordinal();
        a58 a58Var3 = a58.LOGIN;
        if (iOrdinal == 1) {
            a58Var = this.e == null ? a58Var3 : null;
        } else if (iOrdinal == 15) {
            a58Var = a58.LOCATION_ACCESS;
        } else if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8) {
            switch (iOrdinal) {
                case 10:
                case 11:
                case 12:
                    arrayListE = e();
                    iIndexOf = arrayListE.indexOf(a58Var2);
                    if (iIndexOf <= 0) {
                        a58Var = null;
                    } else {
                        a58Var = (a58) arrayListE.get(iIndexOf - 1);
                    }
                    break;
                default:
                    a58Var = null;
                    break;
            }
        } else {
            arrayListE = e();
            iIndexOf = arrayListE.indexOf(a58Var2);
            if (iIndexOf <= 0) {
                a58Var = (a58) arrayListE.get(iIndexOf - 1);
            } else {
                a58Var = null;
            }
        }
        if (a58Var == null) {
            return;
        }
        this.l++;
        try {
            if (this.e != null) {
                this.d = a58Var;
            }
            if (a58Var == a58Var3) {
                this.o = null;
            }
            a(a58Var);
            this.l--;
            n();
        } catch (Throwable th) {
            this.l--;
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:335:0x053a  */
    /* JADX WARN: Code duplicated, block: B:337:0x0541  */
    /* JADX WARN: Code duplicated, block: B:339:0x054f  */
    /* JADX WARN: Code duplicated, block: B:342:0x0564  */
    /* JADX WARN: Code duplicated, block: B:344:0x056c  */
    /* JADX WARN: Code duplicated, block: B:346:0x0573  */
    /* JADX WARN: Code duplicated, block: B:347:0x0579  */
    /* JADX WARN: Code duplicated, block: B:350:0x0586  */
    /* JADX WARN: Code duplicated, block: B:365:0x05cd A[PHI: r0 r2 r4 r5 r6 r16
  0x05cd: PHI (r0v135 int) = (r0v130 int), (r0v137 int) binds: [B:349:0x0584, B:354:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05cd: PHI (r2v65 int) = (r2v62 int), (r2v67 int) binds: [B:349:0x0584, B:354:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05cd: PHI (r4v29 g8) = (r4v26 g8), (r4v31 g8) binds: [B:349:0x0584, B:354:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05cd: PHI (r5v45 java.lang.String) = (r5v41 java.lang.String), (r5v48 java.lang.String) binds: [B:349:0x0584, B:354:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05cd: PHI (r6v27 kotlin.jvm.functions.Function1) = (r6v23 kotlin.jvm.functions.Function1), (r6v28 kotlin.jvm.functions.Function1) binds: [B:349:0x0584, B:354:0x05a7] A[DONT_GENERATE, DONT_INLINE]
  0x05cd: PHI (r16v11 java.lang.String) = (r16v8 java.lang.String), (r16v12 java.lang.String) binds: [B:349:0x0584, B:354:0x05a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:367:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:371:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:374:0x05fd A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:376:0x0603  */
    /* JADX WARN: Code duplicated, block: B:377:0x0604  */
    /* JADX WARN: Code duplicated, block: B:381:0x0613  */
    /* JADX WARN: Code duplicated, block: B:382:0x0615 A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TRY_ENTER, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:389:0x0640 A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TRY_LEAVE, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:392:0x064c  */
    /* JADX WARN: Code duplicated, block: B:395:0x0656 A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:397:0x065c  */
    /* JADX WARN: Code duplicated, block: B:398:0x065d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0660 A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:403:0x067d A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, LOOP:0: B:401:0x0677->B:403:0x067d, LOOP_END, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:404:0x0698  */
    /* JADX WARN: Code duplicated, block: B:406:0x069b A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:407:0x06a2 A[Catch: all -> 0x0043, AccountApiRequestError -> 0x0059, CancellationException -> 0x005c, Exception -> 0x06ae, TRY_LEAVE, TryCatch #0 {Exception -> 0x06ae, blocks: (B:372:0x05f5, B:374:0x05fd, B:378:0x0605, B:382:0x0615, B:384:0x0624, B:387:0x063a, B:389:0x0640, B:393:0x064d, B:395:0x0656, B:400:0x0660, B:401:0x0677, B:403:0x067d, B:406:0x069b, B:407:0x06a2, B:369:0x05dc), top: B:457:0x05dc }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x059b, code lost:
    
        if (r3 == r14) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x075e, code lost:
    
        if (r3 == r14) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0194, code lost:
    
        if (r3 == r14) goto L447;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x06ce: INVOKE (r5v4 ?? I:d8), (r11 I:g8), (r9 I:lc3), (r6 I:int) DIRECT call: d8.<init>(g8, lc3, int):void A[Catch: all -> 0x0043, MD:(g8, lc3, int):void (m)] (LINE:1743), block:B:415:0x06c8 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x06fe: INVOKE (r2 I:java.lang.Object) = (r1v0 ?? I:q48), (r11 I:g8), (r10 I:mc3) VIRTUAL call: q48.p(g8, mc3):java.lang.Object A[Catch: all -> 0x0043, MD:(g8, mc3):java.lang.Object (m)] (LINE:1791), block:B:422:0x06ed */
    /* JADX WARN: Type inference failed for: r11v0, types: [g8] */
    /* JADX WARN: Type inference failed for: r11v1, types: [g8] */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.Object, q48] */
    /* JADX WARN: Type inference failed for: r29v0, types: [int, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v36, types: [long] */
    /* JADX WARN: Type inference failed for: r5v5, types: [long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r28, java.util.Map r29, defpackage.mc3 r30) {
        /*
            Method dump skipped, instruction units count: 2012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q48.k(java.lang.String, java.util.Map, mc3):java.lang.Object");
    }

    public final void l(String str, String str2, String str3, long j) {
        dh1 dh1Var = this.a.y;
        if (dh1Var != null) {
            dh1Var.i("sign_in_outcome", bb7.j(new vb8("method", new xfb(str)), new vb8("outcome", new xfb(str2)), new vb8("error", new xfb(str3)), new vb8("elapsed_ms", new vfb(Math.round((System.nanoTime() - j) / 1000000.0d)))));
        }
    }

    public final void m(a58 a58Var) {
        long jNanoTime = System.nanoTime();
        double dRound = a58Var == null ? 0.0d : Math.round(((jNanoTime - this.c) / 1.0E9d) * 10.0d) / 10.0d;
        dh1 dh1Var = this.a.y;
        if (dh1Var != null) {
            dh1Var.i("onboarding_step", bb7.j(new vb8("step", new xfb(this.b.a)), new vb8("from", new xfb(a58Var != null ? a58Var.a : "")), new vb8("from_elapsed_s", new vfb(dRound))));
        }
        this.c = jNanoTime;
    }

    public final void n() {
        f48 f48VarS = s();
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = this.t;
        v0bVar.getClass();
        v0bVar.setValue(f48VarS);
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar2 = this.v;
        v0bVar2.setValue(((twa) v0bVar2.getValue()).a(C));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r8 == r3) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r8 == r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.String r7, defpackage.mc3 r8) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q48.o(java.lang.String, mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(g8 g8Var, mc3 mc3Var) {
        m48 m48Var;
        if (mc3Var instanceof m48) {
            m48Var = (m48) mc3Var;
            int i = m48Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m48Var.d = i - Integer.MIN_VALUE;
            } else {
                m48Var = new m48(this, mc3Var);
            }
        } else {
            m48Var = new m48(this, mc3Var);
        }
        Object obj = m48Var.b;
        int i2 = m48Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            m48Var.a = g8Var;
            m48Var.d = 1;
            Object objM = g8Var.m(m48Var);
            af3 af3Var = af3.a;
            if (objM == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g8Var = m48Var.a;
            ac5.d(obj);
        }
        u7 u7VarF = g8Var.f();
        s7 s7Var = u7VarF instanceof s7 ? (s7) u7VarF : null;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        if (s7Var != null) {
            String str = s7Var.a;
            a58.b.getClass();
            a58 a58VarJ = si6.j(str);
            if (a58VarJ != null && a58VarJ.ordinal() < this.b.ordinal()) {
                this.d = a58VarJ;
                a(a58VarJ);
                return kxbVar;
            }
        }
        return kxbVar;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0083 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x009d A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002c, B:37:0x0079, B:39:0x0083, B:42:0x0089, B:45:0x0097, B:47:0x009d, B:48:0x00a5, B:19:0x0039, B:25:0x0050, B:29:0x0063, B:32:0x0068, B:34:0x006e, B:22:0x0047), top: B:52:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r9.m(r0) == r7) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object q(kotlin.jvm.functions.Function1 r9, defpackage.mc3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.n48
            if (r0 == 0) goto L13
            r0 = r10
            n48 r0 = (defpackage.n48) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            n48 r0 = new n48
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.b
            int r1 = r0.d
            r2 = 2
            r3 = 0
            kxb r4 = defpackage.kotlin.Unit.INSTANCE
            r5 = 0
            r6 = 1
            af3 r7 = defpackage.af3.a
            if (r1 == 0) goto L3d
            if (r1 == r6) goto L39
            if (r1 != r2) goto L33
            g8 r9 = r0.a
            defpackage.ac5.d(r10)     // Catch: java.lang.Throwable -> L30
            goto L79
        L30:
            r9 = move-exception
            goto La9
        L33:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.in3.j(r8)
            return r3
        L39:
            defpackage.ac5.d(r10)     // Catch: java.lang.Throwable -> L30
            goto L50
        L3d:
            defpackage.ac5.d(r10)
            r8.n = r6
            int r10 = r8.l
            int r10 = r10 + r6
            r8.l = r10
            r0.d = r6     // Catch: java.lang.Throwable -> L30
            java.lang.Object r10 = r9.invoke(r0)     // Catch: java.lang.Throwable -> L30
            if (r10 != r7) goto L50
            goto L78
        L50:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L30
            boolean r9 = r10.booleanValue()     // Catch: java.lang.Throwable -> L30
            if (r9 != 0) goto L63
        L58:
            int r9 = r8.l
            int r9 = r9 - r6
            r8.l = r9
            r8.n = r5
            r8.n()
            return r4
        L63:
            g8 r9 = r8.e     // Catch: java.lang.Throwable -> L30
            if (r9 != 0) goto L68
            goto L58
        L68:
            u7 r10 = r9.f()     // Catch: java.lang.Throwable -> L30
            if (r10 != 0) goto L79
            r0.a = r9     // Catch: java.lang.Throwable -> L30
            r0.d = r2     // Catch: java.lang.Throwable -> L30
            java.lang.Object r10 = r9.m(r0)     // Catch: java.lang.Throwable -> L30
            if (r10 != r7) goto L79
        L78:
            return r7
        L79:
            r8.n = r5     // Catch: java.lang.Throwable -> L30
            u7 r9 = r9.f()     // Catch: java.lang.Throwable -> L30
            boolean r10 = r9 instanceof defpackage.s7     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L86
            r3 = r9
            s7 r3 = (defpackage.s7) r3     // Catch: java.lang.Throwable -> L30
        L86:
            if (r3 != 0) goto L89
            goto L58
        L89:
            si6 r9 = defpackage.a58.b     // Catch: java.lang.Throwable -> L30
            java.lang.String r10 = r3.a     // Catch: java.lang.Throwable -> L30
            r9.getClass()     // Catch: java.lang.Throwable -> L30
            a58 r10 = defpackage.si6.j(r10)     // Catch: java.lang.Throwable -> L30
            if (r10 != 0) goto L97
            goto L58
        L97:
            a58 r10 = r8.b     // Catch: java.lang.Throwable -> L30
            a58 r0 = defpackage.a58.LOGIN     // Catch: java.lang.Throwable -> L30
            if (r10 != r0) goto La5
            r9.getClass()     // Catch: java.lang.Throwable -> L30
            a58 r9 = defpackage.a58.c     // Catch: java.lang.Throwable -> L30
            r8.a(r9)     // Catch: java.lang.Throwable -> L30
        La5:
            r8.w()     // Catch: java.lang.Throwable -> L30
            goto L58
        La9:
            int r10 = r8.l
            int r10 = r10 - r6
            r8.l = r10
            r8.n = r5
            r8.n()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q48.q(kotlin.jvm.functions.Function1, mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.pickle.client.app.auth.IdentitySignInFailure, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, q48] */
    /* JADX WARN: Type inference failed for: r4v0, types: [lc3] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.pickle.client.app.auth.IdentitySignInFailure$Failed] */
    public final Object r(g37 g37Var, mc3 mc3Var) {
        o48 o48Var;
        z79 z79Var;
        g37 g37Var2;
        long j;
        String str;
        g37 g37Var3;
        long j2;
        IdentitySignInFailure identitySignInFailure;
        GoogleSignInFailure googleSignInFailure;
        String str2;
        if (mc3Var instanceof o48) {
            o48Var = (o48) mc3Var;
            int i = o48Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                o48Var.g = i - Integer.MIN_VALUE;
            } else {
                o48Var = new o48(this, mc3Var);
            }
        } else {
            o48Var = new o48(this, mc3Var);
        }
        o48 o48Var2 = o48Var;
        Object obj = o48Var2.e;
        int i2 = o48Var2.g;
        IdentitySignInFailure r4 = null;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j3 = o48Var2.d;
                z79 z79Var2 = o48Var2.c;
                str = o48Var2.b;
                g37 g37Var4 = o48Var2.a;
                try {
                    ac5.d(obj);
                    z79Var = z79Var2;
                    g37Var3 = g37Var4;
                    j2 = j3;
                    str2 = (String) z79Var.a;
                    if (str2 != null) {
                        this.o = new vb8(g37Var3, str2);
                        if (this.b == a58.LOGIN && this.e == null) {
                            this.l++;
                            try {
                                a(a58.PHONE);
                                this.l--;
                            } catch (Throwable th) {
                                this.l--;
                                throw th;
                            }
                        }
                        l(str, "phone_verification_required", "", j2);
                        n();
                    } else {
                        l(str, "success", "", j2);
                    }
                    return zx5.e;
                } catch (Exception e) {
                    e = e;
                    g37Var2 = g37Var4;
                    j = j3;
                    if (g37Var2 == g37.GOOGLE) {
                        googleSignInFailure = e instanceof GoogleSignInFailure ? (GoogleSignInFailure) e : null;
                        if (googleSignInFailure == null) {
                            googleSignInFailure = GoogleSignInFailure.Failed.b;
                        }
                        GoogleSignInFailure googleSignInFailure2 = googleSignInFailure;
                        l(str, x16.d(googleSignInFailure2, GoogleSignInFailure.Cancelled.b) ? "cancelled" : "failed", googleSignInFailure2.a, j);
                        e2f e2fVar = zx5.d;
                        return e2f.n(googleSignInFailure2.a);
                    }
                    String str3 = str;
                    if (e instanceof IdentitySignInFailure) {
                        identitySignInFailure = (IdentitySignInFailure) e;
                    }
                    if (r4 == 0) {
                        r4 = identitySignInFailure;
                        r4 = IdentitySignInFailure.Failed.b;
                    }
                    r4 = identitySignInFailure;
                    IdentitySignInFailure r0 = r4;
                    l(str3, x16.d(r0, IdentitySignInFailure.Cancelled.b) ? "cancelled" : "failed", r0.a, j);
                    e2f e2fVar2 = zx5.d;
                    return e2f.n(r0.a);
                }
            }
            ac5.d(obj);
            long jNanoTime = System.nanoTime();
            String str4 = g37Var.a;
            z79Var = new z79();
            try {
                y9 y9Var = new y9(g37Var, this, z79Var, r4, 7);
                o48Var2.a = g37Var;
                o48Var2.b = str4;
                o48Var2.c = z79Var;
                o48Var2.d = jNanoTime;
                o48Var2.g = 1;
                Object objQ = q(y9Var, o48Var2);
                af3 af3Var = af3.a;
                if (objQ == af3Var) {
                    return af3Var;
                }
                g37Var3 = g37Var;
                j2 = jNanoTime;
                str = str4;
                str2 = (String) z79Var.a;
                if (str2 != null) {
                    this.o = new vb8(g37Var3, str2);
                    if (this.b == a58.LOGIN) {
                        this.l++;
                        a(a58.PHONE);
                        this.l--;
                    }
                    l(str, "phone_verification_required", "", j2);
                    n();
                } else {
                    l(str, "success", "", j2);
                }
                return zx5.e;
            } catch (Exception e2) {
                e = e2;
                g37Var2 = g37Var;
                j = jNanoTime;
                str = str4;
                if (g37Var2 == g37.GOOGLE) {
                    if (e instanceof GoogleSignInFailure) {
                    }
                    if (googleSignInFailure == null) {
                        googleSignInFailure = GoogleSignInFailure.Failed.b;
                    }
                    GoogleSignInFailure googleSignInFailure3 = googleSignInFailure;
                    l(str, x16.d(googleSignInFailure3, GoogleSignInFailure.Cancelled.b) ? "cancelled" : "failed", googleSignInFailure3.a, j);
                    e2f e2fVar3 = zx5.d;
                    return e2f.n(googleSignInFailure3.a);
                }
                String str5 = str;
                if (e instanceof IdentitySignInFailure) {
                    identitySignInFailure = (IdentitySignInFailure) e;
                }
                if (r4 == 0) {
                    r4 = identitySignInFailure;
                    r4 = IdentitySignInFailure.Failed.b;
                }
                r4 = identitySignInFailure;
                IdentitySignInFailure r1 = r4;
                l(str5, x16.d(r1, IdentitySignInFailure.Cancelled.b) ? "cancelled" : "failed", r1.a, j);
                e2f e2fVar4 = zx5.d;
                return e2f.n(r1.a);
            }
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    public final f48 s() {
        boolean z2;
        boolean z3;
        g8 g8Var;
        a58 a58Var = this.b;
        a58 a58Var2 = this.j;
        boolean zG = g();
        if (g() && (g8Var = this.e) != null && ((x7) g8Var.h.a.getValue()).g) {
            z3 = false;
            z2 = true;
        } else {
            z2 = false;
            z3 = false;
        }
        return new f48(a58Var, a58Var2, zG, z2, this.p, this.f == null ? z3 : true, bb7.s(this.h), bb7.s(this.i));
    }

    public final ltb t(a58 a58Var) {
        iy5 iy5Var;
        Integer num = (Integer) this.h.get(a58Var);
        int iIntValue = num != null ? num.intValue() : 0;
        LinkedHashMap linkedHashMap = this.m;
        ltb ltbVar = (ltb) linkedHashMap.get(a58Var);
        if (ltbVar != null && ((Number) ltbVar.a).intValue() == iIntValue) {
            return ltbVar;
        }
        y38 y38Var = this.a;
        cx2 cx2Var = (cx2) y38Var.t.invoke(a58Var);
        v7 v7Var = (cx2Var == null || !cx2Var.c) ? null : this.f;
        i9 i9VarH = v7Var != null ? h(((iy5) v7Var.d).a) : c();
        ft7 ft7Var = (ft7) i9VarH.i;
        int i = 2;
        ft7Var.b = new ut1(this, a58Var, iIntValue, i);
        ft7Var.c = new b48(this, i);
        ft7Var.d = new c48(this, 1);
        ft7Var.e = new d48(this, 1);
        if (v7Var == null || (iy5Var = (iy5) v7Var.d) == null) {
            iy5Var = (iy5) this.y.getValue();
        }
        iy5 iy5VarA = iy5.a(iy5Var, i9VarH, y38Var.x, null, 58);
        LinkedHashMap linkedHashMapM = this.x;
        if (v7Var != null) {
            linkedHashMapM = bb7.m((Map) v7Var.c, linkedHashMapM);
        }
        ltb ltbVar2 = new ltb(Integer.valueOf(iIntValue), iy5VarA, linkedHashMapM);
        linkedHashMap.put(a58Var, ltbVar2);
        return ltbVar2;
    }

    public final zx5 v(String str, String str2) {
        String str3;
        Object next;
        int length;
        int length2;
        int i;
        int i2;
        int i3;
        LocalDate localDateOf;
        int i4;
        hn4 hn4Var = z8.Y;
        x2 x2VarK = x7b.k(hn4Var, hn4Var);
        do {
            str3 = null;
            if (!x2VarK.hasNext()) {
                next = null;
                break;
            }
            next = x2VarK.next();
        } while (!x16.d(((z8) next).a, str));
        z8 z8Var = (z8) next;
        if (z8Var == null) {
            e2f e2fVar = zx5.d;
            return e2f.n("invalid_params");
        }
        a58 a58VarU = u(z8Var);
        if (a58VarU == null) {
            e2f e2fVar2 = zx5.d;
            return e2f.n("invalid_params");
        }
        ArrayList arrayListE = e();
        int iIndexOf = arrayListE.indexOf(a58VarU);
        a58 a58Var = (iIndexOf < 0 || (i4 = iIndexOf + 1) >= arrayListE.size()) ? null : (a58) arrayListE.get(i4);
        if (a58Var == null) {
            e2f e2fVar3 = zx5.d;
            return e2f.n("invalid_params");
        }
        g8 g8Var = this.e;
        if (g8Var == null) {
            e2f e2fVar4 = zx5.d;
            return e2f.n("transport");
        }
        int i5 = 0;
        if (z8Var != z8.f) {
            String string = d4b.p0(str2).toString();
            int iCodePointCount = string.codePointCount(0, string.length());
            if (1 <= iCodePointCount && iCodePointCount < 41) {
                while (true) {
                    if (i5 >= string.length()) {
                        str3 = string;
                        break;
                    }
                    if (Character.getType(string.charAt(i5)) == 15) {
                        break;
                    }
                    i5++;
                }
            }
        } else {
            List listC0 = d4b.c0(d4b.p0(str2).toString(), new char[]{'-'}, 6);
            if (listC0.size() == 3 && ((String) listC0.get(0)).length() == 4 && 1 <= (length = ((String) listC0.get(1)).length()) && length < 3 && 1 <= (length2 = ((String) listC0.get(2)).length()) && length2 < 3) {
                if (listC0.isEmpty()) {
                    i = Integer.parseInt((String) listC0.get(0));
                    i2 = Integer.parseInt((String) listC0.get(1));
                    i3 = Integer.parseInt((String) listC0.get(2));
                    try {
                        localDateOf = LocalDate.of(i, i2, i3);
                        LocalDate localDateNow = LocalDate.now();
                        if (!localDateOf.isBefore(A) && !localDateOf.isAfter(localDateNow)) {
                            str3 = String.format(Locale.ROOT, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3));
                        }
                    } catch (DateTimeException unused) {
                    }
                } else {
                    Iterator it = listC0.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str4 = (String) it.next();
                            if (str4.length() != 0) {
                                int i6 = 0;
                                while (true) {
                                    if (i6 < str4.length()) {
                                        if (Character.isDigit(str4.charAt(i6))) {
                                            i6++;
                                        }
                                    }
                                }
                            }
                        } else {
                            i = Integer.parseInt((String) listC0.get(0));
                            i2 = Integer.parseInt((String) listC0.get(1));
                            i3 = Integer.parseInt((String) listC0.get(2));
                            localDateOf = LocalDate.of(i, i2, i3);
                            LocalDate localDateNow2 = LocalDate.now();
                            if (!localDateOf.isBefore(A)) {
                                str3 = String.format(Locale.ROOT, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)}, 3));
                            }
                        }
                    }
                }
            }
        }
        if (str3 == null) {
            e2f e2fVar5 = zx5.d;
            return e2f.n("invalid_input");
        }
        this.l++;
        try {
            this.g.remove(z8Var);
            g8Var.q(new a9(z8Var, str3, a58Var.a));
            if (a58Var.ordinal() > this.b.ordinal()) {
                a(a58Var);
            }
            this.l--;
            n();
            return zx5.e;
        } catch (Throwable th) {
            this.l--;
            throw th;
        }
    }

    public final void w() {
        g8 g8Var = this.e;
        if (g8Var == null || this.n) {
            return;
        }
        List listH = g8Var.h();
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            String str = ((a9) it.next()).c;
            a58.b.getClass();
            a58 a58VarJ = si6.j(str);
            if (a58VarJ != null) {
                arrayList.add(a58VarJ);
            }
        }
        a58 a58VarH = a1f.h(this.b, g8Var.f(), arrayList, this.d == this.b);
        if (a58VarH != this.b) {
            a(a58VarH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object x(String str, Map map, mc3 mc3Var) {
        p48 p48Var;
        long jNanoTime;
        a58 a58Var;
        int i;
        Object objK;
        v7 v7Var;
        zx5 zx5Var;
        String str2 = str;
        if (mc3Var instanceof p48) {
            p48Var = (p48) mc3Var;
            int i2 = p48Var.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p48Var.X = i2 - Integer.MIN_VALUE;
            } else {
                p48Var = new p48(this, mc3Var);
            }
        } else {
            p48Var = new p48(this, mc3Var);
        }
        Object objInvoke = p48Var.f;
        int i3 = p48Var.X;
        Object obj = af3.a;
        if (i3 != 0) {
            if (i3 == 1) {
                int i4 = p48Var.e;
                jNanoTime = p48Var.d;
                a58Var = p48Var.b;
                String str3 = p48Var.a;
                ac5.d(objInvoke);
                i = i4;
                str2 = str3;
                objK = objInvoke;
            } else {
                if (i3 != 2) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                zx5Var = p48Var.c;
                ac5.d(objInvoke);
            }
            if (((Boolean) objInvoke).booleanValue()) {
                return zx5Var;
            }
            e2f e2fVar = zx5.d;
            return e2f.n("first_turn_failed");
        }
        ac5.d(objInvoke);
        jNanoTime = System.nanoTime();
        a58Var = this.b;
        i = (x16.d(str2, "onboarding_complete") && a58Var == a58.LOADING) ? 1 : 0;
        if (i != 0 && (v7Var = this.f) != null) {
            ((ti9) v7Var.f).invoke();
        }
        p48Var.a = str2;
        p48Var.b = a58Var;
        p48Var.d = jNanoTime;
        p48Var.e = i;
        p48Var.X = 1;
        objK = k(str2, map, p48Var);
        if (objK == obj) {
            return obj;
        }
        zx5 zx5Var2 = (zx5) objK;
        dh1 dh1Var = this.a.y;
        if (dh1Var != null) {
            dh1Var.i("onboarding_action", bb7.j(new vb8("kind", new xfb(str2)), new vb8("outcome", new xfb(zx5Var2.a ? "ok" : "error")), new vb8("code", new xfb(zx5Var2.a ? "" : zx5Var2.b)), new vb8("elapsed_ms", new vfb(Math.round((System.nanoTime() - jNanoTime) / 1000000.0d))), new vb8("step", new xfb(a58Var.a))));
        }
        v7 v7Var2 = this.f;
        if (i == 0 || !zx5Var2.a || v7Var2 == null) {
            return zx5Var2;
        }
        wha whaVar = (wha) v7Var2.e;
        p48Var.a = null;
        p48Var.b = null;
        p48Var.c = zx5Var2;
        p48Var.d = jNanoTime;
        p48Var.e = i;
        p48Var.X = 2;
        objInvoke = whaVar.invoke(p48Var);
        if (objInvoke == obj) {
            return obj;
        }
        zx5Var = zx5Var2;
        if (((Boolean) objInvoke).booleanValue()) {
            return zx5Var;
        }
        e2f e2fVar2 = zx5.d;
        return e2f.n("first_turn_failed");
    }
}
