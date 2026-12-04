package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ume {
    public final eue a;
    public final bad b;
    public final ae5 c;
    public final cue d;
    public final goe e;
    public final yoe f;
    public final gi0 g;
    public final p4d h;
    public final ved i;
    public final eue j;

    public ume(eue eueVar, eue eueVar2, gkd gkdVar, cue cueVar, goe goeVar, ub6 ub6Var, ae5 ae5Var, yoe yoeVar, gi0 gi0Var, p4d p4dVar, ved vedVar) {
        this.j = eueVar;
        this.a = eueVar2;
        this.b = new bad(gkdVar, kgd.h.a(hyd.b, gyd.a));
        this.c = ae5Var;
        this.d = cueVar;
        this.e = goeVar;
        this.f = yoeVar;
        this.g = gi0Var;
        this.h = p4dVar;
        this.i = vedVar;
    }

    public final hr5 a() {
        q4f.o("ApiConfig must be initialized.", this.j.d());
        return ab7.e(uzd.a);
    }

    public final s2 b(final int i, final String str, hr5 hr5Var, ved vedVar) {
        g44 g44Var = g44.a;
        if (i != 4) {
            return m4.p(hr5Var, new m75() { // from class: gle
                @Override // defpackage.m75
                public final /* synthetic */ Object apply(Object obj) {
                    return this.a.j(i, str, (uzd) obj, null);
                }
            }, g44Var);
        }
        try {
            final gr6 gr6VarK = k(vedVar);
            return m4.q(hr5Var, new x60() { // from class: kle
                @Override // defpackage.x60
                public final gr6 apply(Object obj) {
                    final uzd uzdVar = (uzd) obj;
                    final ume umeVar = this.a;
                    final int i2 = i;
                    final String str2 = str;
                    return m4.p(gr6VarK, new m75() { // from class: rle
                        @Override // defpackage.m75
                        public final Object apply(Object obj2) {
                            String str3 = (String) obj2;
                            str3.getClass();
                            return umeVar.j(i2, str2, uzdVar, str3);
                        }
                    }, g44.a);
                }
            }, g44Var);
        } catch (RuntimeException e) {
            er5 er5Var = new er5();
            er5Var.n(e);
            return er5Var;
        }
    }

    public final Task c(wi0 wi0Var) {
        List list = wi0Var.b;
        if (list.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.", null, null)));
        }
        if (wi0Var.d.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Text query must not be an empty string.", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList();
        arrayList.add(dhe.a);
        String strO = ub6.o(noe.a(list), true, arrayList);
        hr5 hr5VarA = a();
        k4 k4VarQ = m4.q(b(3, strO, hr5VarA, this.i), new tie(this, wi0Var, 5), g44.a);
        CancellationToken cancellationToken = wi0Var.a;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new q3c(k4VarQ, 13));
        }
        return e4f.e(k4VarQ).onSuccessTask(new f2e(9, this, wi0Var)).continueWithTask(new fke(this, wi0Var, jElapsedRealtime, hr5VarA, 0));
    }

    public final Task d(vh0 vh0Var, int i) {
        String str = vh0Var.a;
        if (str == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Query must not be null.", null, null)));
        }
        if (TextUtils.isEmpty(str.trim())) {
            u05 u05Var = tr5.b;
            return Tasks.forResult(new zce(tr5.q(f99.e)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        hr5 hr5VarA = a();
        k4 k4VarQ = m4.q(b(i, "", hr5VarA, this.i), new tie(this, vh0Var, 3), g44.a);
        CancellationToken cancellationToken = vh0Var.k;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new cje(k4VarQ, 1));
        }
        return e4f.e(k4VarQ).onSuccessTask(new g76(23)).continueWithTask(new aje(this, jElapsedRealtime, i, hr5VarA, 2));
    }

    public final Task e(zve zveVar) {
        if (zveVar.a.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place resource name must not be empty.", null, null)));
        }
        return e4f.e(m4.q(b(4, "", ab7.e(uzd.a), this.i), new tie(this, zveVar, 4), g44.a)).onSuccessTask(new h76(23)).continueWithTask(new dle(this, zveVar, SystemClock.elapsedRealtime(), 1));
    }

    public final Task f(n1d n1dVar, int i) {
        if (n1dVar.a.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place id must not be an empty string.", null, null)));
        }
        List list = n1dVar.b;
        if (list.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList arrayList = new ArrayList(noe.a(list));
        arrayList.add("attributions");
        String strO = ub6.o(arrayList, false, new ArrayList());
        hr5 hr5VarA = a();
        k4 k4VarQ = m4.q(b(i, strO, hr5VarA, this.i), new tie(this, n1dVar, 0), g44.a);
        CancellationToken cancellationToken = n1dVar.d;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new cje(k4VarQ, 0));
        }
        return e4f.e(k4VarQ).onSuccessTask(new q3c(this, 12)).continueWithTask(new aje(this, jElapsedRealtime, i, hr5VarA, 0));
    }

    public final Task g(a3e a3eVar, int i) {
        gi0 gi0Var = this.g;
        if (i == 4 && ((ved) gi0Var.f) == null) {
            return Tasks.forException(new ApiException(new Status(9012, "Get Photo Media for Places UI Kit but widget type is null", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        hr5 hr5VarA = a();
        k4 k4VarQ = m4.q(b(i, "", hr5VarA, (ved) gi0Var.f), new dae(a3eVar, 2), g44.a);
        CancellationToken cancellationToken = a3eVar.d;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new svd(k4VarQ));
        }
        return e4f.e(k4VarQ).onSuccessTask(ys6.c).continueWithTask(new aje(this, jElapsedRealtime, i, hr5VarA, 1));
    }

    public final Task h(yi0 yi0Var) {
        List list = yi0Var.f;
        if (list.isEmpty()) {
            return Tasks.forException(new ApiException(new Status(9012, "Place fields must not be empty.", null, null)));
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strO = ub6.o(noe.a(list), true, new ArrayList());
        hr5 hr5VarA = a();
        k4 k4VarQ = m4.q(b(3, strO, hr5VarA, this.i), new tie(this, yi0Var, 1), g44.a);
        CancellationToken cancellationToken = yi0Var.g;
        if (cancellationToken != null) {
            cancellationToken.onCanceledRequested(new anc(k4VarQ, 8));
        }
        return e4f.e(k4VarQ).onSuccessTask(new x8c(this, yi0Var)).continueWithTask(new fke(this, yi0Var, jElapsedRealtime, hr5VarA, 1));
    }

    public final Task i(i5f i5fVar) {
        return e4f.e(m4.q(b(4, "", ab7.e(uzd.a), this.i), new tie(this, i5fVar, 2), g44.a)).onSuccessTask(new fu6(22)).continueWithTask(new dle(this, i5fVar, SystemClock.elapsedRealtime(), 0));
    }

    public final bad j(int i, String str, uzd uzdVar, String str2) {
        okd okdVar;
        ae5 ae5Var = this.c;
        if (i == 4) {
            str2.getClass();
            okdVar = new okd();
            ikd ikdVar = okd.d;
            BitSet bitSet = lkd.c;
            okdVar.b(new jkd("Authorization", ikdVar), "Bearer ".concat(str2));
            if (!str.isEmpty()) {
                okdVar.b(new jkd("X-Goog-FieldMask", ikdVar), str);
            }
            ae5Var.m(okdVar);
        } else {
            String strA = this.j.a();
            okd okdVar2 = new okd();
            ikd ikdVar2 = okd.d;
            BitSet bitSet2 = lkd.c;
            okdVar2.b(new jkd("X-Goog-Api-Key", ikdVar2), strA);
            ae5Var.m(okdVar2);
            if (!str.isEmpty()) {
                okdVar2.b(new jkd("X-Goog-FieldMask", ikdVar2), str);
            }
            okdVar = okdVar2;
        }
        p4d p4dVar = new p4d(okdVar, 1);
        uzdVar.getClass();
        p4d p4dVar2 = new p4d(new okd(), 1);
        f99 f99VarU = tr5.u(d8e.a);
        f99VarU.getClass();
        y5d y5dVarQ = c6d.q();
        y5dVarQ.getClass();
        u05 u05VarListIterator = f99VarU.listIterator(0);
        while (u05VarListIterator.hasNext()) {
            if (((d8e) u05VarListIterator.next()).ordinal() != 0) {
                d21.g();
                return null;
            }
            Collections.unmodifiableList(((c6d) y5dVarQ.b).p()).getClass();
            iub.c(0, oj0.e);
            HashSet hashSet = w7e.a;
            hashSet.getClass();
            y5dVarQ.i();
            ((c6d) y5dVarQ.b).r(hashSet);
        }
        c6d c6dVar = (c6d) y5dVarQ.d();
        okd okdVar3 = new okd();
        ikd ikdVar3 = okd.d;
        BitSet bitSet3 = lkd.c;
        okdVar3.b(new jkd("x-goog-gmp-client-signals", ikdVar3), Base64.getEncoder().encodeToString(c6dVar.a()));
        p4d[] p4dVarArr = {p4dVar, p4dVar2, new p4d(okdVar3, 1), this.h};
        bad badVar = this.b;
        lgd pgdVar = (lgd) badVar.a;
        List listAsList = Arrays.asList(p4dVarArr);
        q4f.l(pgdVar, "channel");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            pgdVar = new pgd(pgdVar, (p4d) it.next());
        }
        return new bad(pgdVar, (kgd) badVar.b);
    }

    public final gr6 k(final ved vedVar) {
        String str;
        final gi0 gi0Var = this.g;
        yoe yoeVar = (yoe) gi0Var.c;
        char c = 1;
        g44 g44Var = g44.a;
        ved vedVar2 = ved.PLACE_AUTOCOMPLETE;
        if (vedVar == vedVar2) {
            vedVar.getClass();
            if (vedVar != vedVar2) {
                in3.n("Only Autocomplete widget should call getOrRefreshToken()");
                return null;
            }
            ved vedVar3 = (ved) gi0Var.f;
            if (vedVar3 != null && vedVar3 != vedVar) {
                in3.n(ig0.j("Token type ", vedVar3.name(), " does not match requested type ", vedVar.name()));
                return null;
            }
            Long l = (Long) gi0Var.a;
            if (!(l != null ? Instant.ofEpochSecond(l.longValue()).isBefore(Instant.now()) : true) && (str = (String) gi0Var.g) != null) {
                return ab7.e(str);
            }
            gr6 gr6VarA = yoeVar.a();
            int i = t05.X;
            final int i2 = 0;
            return m4.p(m4.q(gr6VarA instanceof t05 ? (t05) gr6VarA : new c45(gr6VarA), new x60() { // from class: mpe
                @Override // defpackage.x60
                public final /* synthetic */ gr6 apply(Object obj) {
                    int i3 = i2;
                    ved vedVar4 = vedVar;
                    gi0 gi0Var2 = gi0Var;
                    String str2 = (String) obj;
                    switch (i3) {
                        case 0:
                            break;
                    }
                    return gi0Var2.k(str2, vedVar4);
                }
            }, g44Var), j8e.b, g44Var);
        }
        vedVar.getClass();
        if (vedVar == vedVar2) {
            in3.n("Autocomplete widget should call getOrRefreshToken()");
            return null;
        }
        if (((String) gi0Var.g) != null) {
            Long l2 = (Long) gi0Var.a;
            if (l2 == null ? true : Instant.ofEpochSecond(l2.longValue()).isBefore(Instant.now())) {
                in3.j("Token is expired");
                return null;
            }
        }
        ved vedVar4 = (ved) gi0Var.f;
        if (vedVar4 != null && vedVar4 != vedVar) {
            in3.n(ig0.j("Token type ", vedVar4.name(), " does not match requested type ", vedVar.name()));
            return null;
        }
        String str2 = (String) gi0Var.g;
        if (str2 != null) {
            return ab7.e(str2);
        }
        gr6 gr6VarA2 = yoeVar.a();
        int i3 = t05.X;
        t05 c45Var = gr6VarA2 instanceof t05 ? (t05) gr6VarA2 : new c45(gr6VarA2);
        final char c2 = c == true ? 1 : 0;
        return m4.p(m4.q(c45Var, new x60() { // from class: mpe
            @Override // defpackage.x60
            public final /* synthetic */ gr6 apply(Object obj) {
                int i4 = c2;
                ved vedVar5 = vedVar;
                gi0 gi0Var2 = gi0Var;
                String str3 = (String) obj;
                switch (i4) {
                    case 0:
                        break;
                }
                return gi0Var2.k(str3, vedVar5);
            }
        }, g44Var), j8e.c, g44Var);
    }
}
