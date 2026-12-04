package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsAnimation;
import androidx.media3.common.ParserException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.internal.location.zzed;
import com.google.android.gms.internal.play_billing.e;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.stytch.sdk.ui.shared.utils.StringResourceStyler;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class dxb implements v28, gq8, f7b, z8a, OnCompleteListener, z99, rr0, tjd, fnd, a2e {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public dxb(int i) {
        this.a = i;
        switch (i) {
            case 7:
                this.b = new qr7(new Reference[16]);
                this.c = new ReferenceQueue();
                break;
            case 8:
                this.b = new yc8();
                this.c = new ubc();
                break;
            case 13:
                this.b = Collections.synchronizedMap(new WeakHashMap());
                this.c = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.b = new kma(0);
                this.c = new a67((Object) null);
                break;
        }
    }

    public hgd A() {
        if (((IdentityHashMap) this.c) != null) {
            this.b = new hgd((IdentityHashMap) this.c, 0);
            this.c = null;
        }
        return (hgd) this.b;
    }

    public IdentityHashMap B(int i) {
        if (((IdentityHashMap) this.c) == null) {
            IdentityHashMap identityHashMap = new IdentityHashMap(((hgd) this.b).a.size() + i);
            this.c = identityHashMap;
            identityHashMap.putAll(((hgd) this.b).a);
            this.b = null;
        }
        return (IdentityHashMap) this.c;
    }

    @Override // defpackage.a2e
    public void a(ul4 ul4Var) {
        throw new IllegalStateException();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0146  */
    @Override // defpackage.z99
    public void accept(Object obj, Object obj2) {
        int i;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        l3e l3eVar = (l3e) obj;
        switch (this.a) {
            case 18:
                CurrentLocationRequest currentLocationRequest = (CurrentLocationRequest) this.b;
                CancellationToken cancellationToken = (CancellationToken) this.c;
                Object y3fVar = null;
                if (l3eVar.s(c5f.c)) {
                    p2f p2fVar = (p2f) l3eVar.h();
                    zzed zzedVar = new zzed(4, null, new h1e(taskCompletionSource), null, null);
                    Parcel parcelI = p2fVar.i();
                    lid.b(parcelI, currentLocationRequest);
                    lid.b(parcelI, zzedVar);
                    Parcel parcelJ = p2fVar.j(parcelI, 92);
                    IBinder strongBinder = parcelJ.readStrongBinder();
                    int i2 = tm5.b;
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
                        y3fVar = iInterfaceQueryLocalInterface instanceof um5 ? (um5) iInterfaceQueryLocalInterface : new y3f(strongBinder, "com.google.android.gms.common.internal.ICancelToken", 3);
                    }
                    parcelJ.recycle();
                    if (cancellationToken != null) {
                        cancellationToken.onCanceledRequested(new q3c(y3fVar, 10));
                    }
                } else if (!l3eVar.s(c5f.a)) {
                    ul4 ul4Var = new ul4(new z0e(l3eVar, taskCompletionSource));
                    ir6 ir6Var = (ir6) ul4Var.a;
                    Objects.requireNonNull(ir6Var);
                    dxb dxbVar = new dxb(l3eVar, ul4Var, taskCompletionSource);
                    TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                    l27 l27Var = new l27(currentLocationRequest.c, 0L);
                    l27Var.c = 0L;
                    long j = currentLocationRequest.d;
                    int i3 = 1;
                    boolean z = false;
                    p4f.a("durationMillis must be greater than 0", j > 0);
                    l27Var.e = j;
                    l27Var.b(currentLocationRequest.b);
                    l27Var.c(currentLocationRequest.a);
                    l27Var.l = currentLocationRequest.e;
                    int i4 = currentLocationRequest.f;
                    if (i4 == 0 || i4 == 1) {
                        i = i4;
                    } else {
                        i = 2;
                        if (i4 != 2) {
                            i = i4;
                        }
                        p4f.c(z, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
                        l27Var.k = i4;
                        l27Var.h = true;
                        l27Var.m = currentLocationRequest.g;
                        l3eVar.t(dxbVar, l27Var.a(), taskCompletionSource2);
                        taskCompletionSource2.getTask().addOnCompleteListener(new x8c(taskCompletionSource, 8));
                        if (cancellationToken != null) {
                            cancellationToken.onCanceledRequested(new f2e(i3, l3eVar, ir6Var));
                        }
                    }
                    z = true;
                    p4f.c(z, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i));
                    l27Var.k = i4;
                    l27Var.h = true;
                    l27Var.m = currentLocationRequest.g;
                    l3eVar.t(dxbVar, l27Var.a(), taskCompletionSource2);
                    taskCompletionSource2.getTask().addOnCompleteListener(new x8c(taskCompletionSource, 8));
                    if (cancellationToken != null) {
                        cancellationToken.onCanceledRequested(new f2e(i3, l3eVar, ir6Var));
                    }
                } else {
                    p2f p2fVar2 = (p2f) l3eVar.h();
                    h1e h1eVar = new h1e(taskCompletionSource);
                    Parcel parcelI2 = p2fVar2.i();
                    lid.b(parcelI2, currentLocationRequest);
                    parcelI2.writeStrongBinder(h1eVar);
                    Parcel parcelJ2 = p2fVar2.j(parcelI2, 87);
                    IBinder strongBinder2 = parcelJ2.readStrongBinder();
                    int i5 = tm5.b;
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
                        y3fVar = iInterfaceQueryLocalInterface2 instanceof um5 ? (um5) iInterfaceQueryLocalInterface2 : new y3f(strongBinder2, "com.google.android.gms.common.internal.ICancelToken", 3);
                    }
                    parcelJ2.recycle();
                    if (cancellationToken != null) {
                        cancellationToken.onCanceledRequested(new anc(y3fVar, 5));
                    }
                }
                break;
            default:
                l3eVar.t((jna) this.b, (LocationRequest) this.c, taskCompletionSource);
                break;
        }
    }

    @Override // defpackage.fnd
    public void b(kq3 kq3Var) {
        sqd sqdVar = (sqd) this.c;
        aud audVar = sqdVar.o.f;
        q4f.o("Headers should be received prior to messages.", audVar != null);
        if (audVar == ((aud) this.b)) {
            cmd cmdVar = sqdVar.c;
            cmdVar.b(new lod(8, this, kq3Var));
            cmdVar.a();
        } else {
            Logger logger = qpd.a;
            while (true) {
                InputStream inputStream = kq3Var.a;
                kq3Var.a = null;
                if (inputStream == null) {
                    return;
                } else {
                    qpd.f(inputStream);
                }
            }
        }
    }

    @Override // defpackage.tjd
    public void c(chd chdVar) {
        bhd bhdVar;
        sjd kjdVar;
        qsd qsdVar = (qsd) this.c;
        ljd ljdVar = qsdVar.f;
        rjd rjdVar = (rjd) this.b;
        if (rjdVar == qsdVar.g && (bhdVar = chdVar.a) != bhd.e) {
            bhd bhdVar2 = bhd.d;
            bhd bhdVar3 = bhd.c;
            if (bhdVar == bhdVar3 || bhdVar == bhdVar2) {
                ljdVar.c();
            }
            if (qsdVar.h == bhdVar3) {
                if (bhdVar == bhd.a) {
                    return;
                }
                if (bhdVar == bhdVar2) {
                    qsdVar.d();
                    return;
                }
            }
            int iOrdinal = bhdVar.ordinal();
            if (iOrdinal == 0) {
                kjdVar = new kjd(qsd.i);
            } else if (iOrdinal == 1) {
                q4f.l(rjdVar, "subchannel");
                kjdVar = new kjd(new njd(rjdVar, vld.e, false, null, null));
            } else if (iOrdinal == 2) {
                kjdVar = new kjd(njd.a(chdVar.b));
            } else {
                if (iOrdinal != 3) {
                    in3.n("Unsupported state:".concat(String.valueOf(bhdVar)));
                    return;
                }
                kjdVar = new psd(qsdVar);
            }
            qsdVar.h = bhdVar;
            ljdVar.b(bhdVar, kjdVar);
        }
    }

    @Override // defpackage.gq8
    public hq8 e(hq8 hq8Var) {
        be4[] be4VarArr;
        be4[] be4VarArr2;
        pac pacVar = hq8Var instanceof pac ? (pac) hq8Var : null;
        pac pacVar2 = (pac) this.b;
        int i = pacVar2.f;
        int length = pacVar2.c.length;
        if (pacVar != null && pacVar.f >= i && (be4VarArr = pacVar.c) != null && be4VarArr.length >= length && (be4VarArr2 = pacVar.d) != null && be4VarArr2.length >= length) {
            int i2 = pacVar.a;
            if (i2 > 0) {
                pacVar.a = i2 - 1;
            }
            return pacVar;
        }
        pac pacVar3 = new pac();
        pacVar3.a = pacVar2.a;
        be4 be4Var = ((pac) this.b).e;
        if (be4Var != null) {
            pacVar3.e = be4Var.p((l3f) ((fo5) this.c).a);
        }
        be4[] be4VarArr3 = ((pac) this.b).c;
        int length2 = be4VarArr3.length;
        be4[] be4VarArr4 = new be4[length2];
        for (int i3 = 0; i3 < be4VarArr3.length; i3++) {
            be4VarArr4[i3] = be4VarArr3[i3].p((l3f) ((fo5) this.c).a);
        }
        pacVar3.c = be4VarArr4;
        pacVar3.f = i;
        be4[] be4VarArr5 = new be4[length2];
        for (int i4 = 0; i4 < length2; i4++) {
            be4VarArr5[i4] = be4VarArr4[i4].k();
        }
        pacVar3.d = be4VarArr5;
        return pacVar3;
    }

    @Override // defpackage.z8a
    public int f(int i) {
        CharSequence charSequence = (CharSequence) this.b;
        do {
            i = ((w0) this.c).E(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.z8a
    public int g(int i) {
        do {
            i = ((w0) this.c).T(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.b).charAt(i - 1)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01e9  */
    @Override // defpackage.fnd
    public void h(vld vldVar, end endVar, okd okdVar) {
        boolean z;
        boolean z2;
        jna jnaVar;
        String strL;
        Integer numValueOf = -1;
        sqd sqdVar = (sqd) this.c;
        synchronized (sqdVar.i) {
            try {
                utd utdVar = sqdVar.o;
                aud audVar = (aud) this.b;
                audVar.b = true;
                Collection collection = utdVar.c;
                if (collection.contains(audVar)) {
                    ArrayList arrayList = new ArrayList(collection);
                    arrayList.remove(audVar);
                    utdVar = new utd(utdVar.b, Collections.unmodifiableCollection(arrayList), utdVar.d, utdVar.f, utdVar.g, utdVar.a, utdVar.h, utdVar.e);
                }
                sqdVar.o = utdVar;
                sqdVar.n.a.add(String.valueOf(vldVar.a));
            } catch (Throwable th) {
                throw th;
            }
        }
        sqd sqdVar2 = (sqd) this.c;
        int i = 0;
        if (sqdVar2.r.decrementAndGet() == Integer.MIN_VALUE) {
            cmd cmdVar = sqdVar2.c;
            cmdVar.b(new vtd(this, i));
            cmdVar.a();
            return;
        }
        aud audVar2 = (aud) this.b;
        if (audVar2.c) {
            etd etdVarL = sqdVar2.l(audVar2);
            if (etdVarL != null) {
                sqdVar2.b.execute(etdVarL);
            }
            if (sqdVar2.o.f == audVar2) {
                sqdVar2.r(vldVar, endVar, okdVar);
                return;
            }
            return;
        }
        end endVar2 = end.d;
        int i2 = 2;
        if (endVar == endVar2 && sqdVar2.q.incrementAndGet() > 1000) {
            etd etdVarL2 = sqdVar2.l(audVar2);
            if (etdVarL2 != null) {
                sqdVar2.b.execute(etdVarL2);
            }
            if (sqdVar2.o.f == audVar2) {
                sld sldVar = sld.INTERNAL;
                Logger logger = qpd.a;
                vld vldVarA = sldVar.a();
                String str = vldVar.b;
                sld sldVar2 = vldVar.a;
                if (str == null) {
                    strL = sldVar2.toString();
                } else {
                    String strValueOf = String.valueOf(sldVar2);
                    String str2 = vldVar.b;
                    strL = je3.l(new StringBuilder(strValueOf.length() + 2 + String.valueOf(str2).length()), strValueOf, ": ", str2);
                }
                sqdVar2.r(vldVarA.e("Too many transparent retries. Might be a bug in gRPC: ".concat(String.valueOf(strL))).d(vldVar.c), endVar, okdVar);
                return;
            }
            return;
        }
        if (sqdVar2.o.f == null) {
            if (endVar == endVar2 || (endVar == end.b && sqdVar2.p.compareAndSet(false, true))) {
                sqd sqdVar3 = (sqd) this.c;
                aud audVar3 = (aud) this.b;
                aud audVarM = sqdVar3.m(audVar3.d, true, false);
                if (audVarM != null) {
                    if (sqdVar3.h) {
                        synchronized (sqdVar3.i) {
                            utd utdVar2 = sqdVar3.o;
                            ArrayList arrayList2 = new ArrayList(utdVar2.d);
                            arrayList2.remove(audVar3);
                            arrayList2.add(audVarM);
                            sqdVar3.o = new utd(utdVar2.b, utdVar2.c, Collections.unmodifiableCollection(arrayList2), utdVar2.f, utdVar2.g, utdVar2.a, utdVar2.h, utdVar2.e);
                        }
                    }
                    ((sqd) this.c).b.execute(new std(i2, this, audVarM));
                    return;
                }
                return;
            }
            if (endVar != end.c) {
                sqdVar2.p.set(true);
                if (sqdVar2.h) {
                    String str3 = (String) okdVar.a(sqd.F);
                    if (str3 != null) {
                        try {
                            numValueOf = Integer.valueOf(str3);
                        } catch (NumberFormatException unused) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    sqd sqdVar4 = (sqd) this.c;
                    boolean zContains = sqdVar4.g.c.contains(vldVar.a);
                    boolean z3 = (sqdVar4.m == null || (!zContains && (numValueOf == null || numValueOf.intValue() >= 0))) ? false : !sqdVar4.m.a();
                    if (zContains && !z3 && !vldVar.g() && numValueOf != null && numValueOf.intValue() > 0) {
                        numValueOf = 0;
                    }
                    boolean z4 = zContains && !z3;
                    if (z4) {
                        sqdVar4.t(numValueOf);
                    }
                    synchronized (sqdVar4.i) {
                        try {
                            utd utdVar3 = sqdVar4.o;
                            aud audVar4 = (aud) this.b;
                            ArrayList arrayList3 = new ArrayList(utdVar3.d);
                            arrayList3.remove(audVar4);
                            sqdVar4.o = new utd(utdVar3.b, utdVar3.c, Collections.unmodifiableCollection(arrayList3), utdVar3.f, utdVar3.g, utdVar3.a, utdVar3.h, utdVar3.e);
                            if (!z4 || (!sqdVar4.p(sqdVar4.o) && sqdVar4.o.d.isEmpty())) {
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                cud cudVar = sqdVar2.f;
                long nanos = 0;
                if (cudVar == null) {
                    z2 = false;
                } else {
                    boolean zContains2 = cudVar.f.contains(vldVar.a);
                    String str4 = (String) okdVar.a(sqd.F);
                    if (str4 != null) {
                        try {
                            numValueOf = Integer.valueOf(str4);
                        } catch (NumberFormatException unused2) {
                        }
                    } else {
                        numValueOf = null;
                    }
                    if (sqdVar2.m != null) {
                        z = (zContains2 || (numValueOf != null && numValueOf.intValue() < 0)) ? !sqdVar2.m.a() : false;
                    } else {
                        z = false;
                    }
                    cud cudVar2 = sqdVar2.f;
                    if (cudVar2.a <= audVar2.d + 1 || z) {
                        z2 = false;
                    } else if (numValueOf == null) {
                        if (zContains2) {
                            long j = sqdVar2.x;
                            Random random = sqd.H;
                            boolean z5 = sqd.I;
                            double dNextDouble = random.nextDouble();
                            if (z5) {
                                dNextDouble = (dNextDouble * 0.4d) + 0.8d;
                            }
                            double d = j;
                            sqdVar2.x = Math.min((long) (d * cudVar2.d), sqdVar2.f.c);
                            nanos = (long) (dNextDouble * d);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else if (numValueOf.intValue() >= 0) {
                        nanos = TimeUnit.MILLISECONDS.toNanos(numValueOf.intValue());
                        sqdVar2.x = sqdVar2.f.b;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    aud audVarM2 = sqdVar2.m(audVar2.d + 1, false, false);
                    if (audVarM2 != null) {
                        synchronized (sqdVar2.i) {
                            jnaVar = new jna(sqdVar2.i);
                            sqdVar2.v = jnaVar;
                        }
                        jnaVar.A(((sqd) this.c).d.schedule(new ti5(11, this, jnaVar, audVarM2), nanos, TimeUnit.NANOSECONDS));
                        return;
                    }
                    return;
                }
            } else if (sqdVar2.h) {
                sqdVar2.q();
            }
        }
        sqd sqdVar5 = (sqd) this.c;
        aud audVar5 = (aud) this.b;
        etd etdVarL3 = sqdVar5.l(audVar5);
        if (etdVarL3 != null) {
            sqdVar5.b.execute(etdVarL3);
        }
        if (sqdVar5.o.f == audVar5) {
            sqdVar5.r(vldVar, endVar, okdVar);
        }
    }

    @Override // defpackage.rr0
    public void i(tr0 tr0Var) {
        pid.g("BillingClient", "Reconnection finished with result: " + tr0Var.a);
        try {
            ((e) this.b).a(tr0Var);
        } catch (Throwable th) {
            pid.i("BillingClient", "Exception setting completer.", th);
        }
        qr0 qr0Var = (qr0) this.c;
        if (qr0Var.C != null) {
            j85 j85Var = new j85(25, this, tr0Var);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                j85Var.run();
            } else {
                qr0Var.e.post(j85Var);
            }
        }
    }

    @Override // defpackage.z8a
    public int j(int i) {
        do {
            i = ((w0) this.c).T(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.b).charAt(i)));
        return i;
    }

    @Override // defpackage.z8a
    public int k(int i) {
        do {
            i = ((w0) this.c).E(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.b).charAt(i - 1)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x022d  */
    /* JADX WARN: Code duplicated, block: B:130:0x024e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0259  */
    /* JADX WARN: Code duplicated, block: B:133:0x0262  */
    /* JADX WARN: Code duplicated, block: B:134:0x026c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0274  */
    /* JADX WARN: Code duplicated, block: B:138:0x027c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0280  */
    /* JADX WARN: Code duplicated, block: B:141:0x0288  */
    /* JADX WARN: Code duplicated, block: B:142:0x028f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0297  */
    /* JADX WARN: Code duplicated, block: B:150:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:152:0x02af  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:162:0x02db  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:167:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:171:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:173:0x0305  */
    /* JADX WARN: Code duplicated, block: B:175:0x0315  */
    /* JADX WARN: Code duplicated, block: B:176:0x032f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0340  */
    /* JADX WARN: Code duplicated, block: B:182:0x0349  */
    /* JADX WARN: Code duplicated, block: B:183:0x034b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0354  */
    /* JADX WARN: Code duplicated, block: B:187:0x0356  */
    /* JADX WARN: Code duplicated, block: B:190:0x035f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0367  */
    /* JADX WARN: Code duplicated, block: B:195:0x036c  */
    /* JADX WARN: Code duplicated, block: B:196:0x0371  */
    /* JADX WARN: Code duplicated, block: B:198:0x0384  */
    /* JADX WARN: Code duplicated, block: B:239:0x0363 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:175:0x0315, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    @Override // defpackage.f7b
    public void l(byte[] bArr, int i, int i2, e7b e7bVar, na3 na3Var) {
        wbc wbcVarD;
        String strTrim;
        int i3;
        String string;
        int i4;
        Matcher matcher;
        String strGroup;
        byte b;
        boolean z;
        dxb dxbVar = this;
        yc8 yc8Var = (yc8) dxbVar.b;
        yc8Var.K(bArr, i + i2);
        yc8Var.M(i);
        ArrayList arrayList = new ArrayList();
        try {
            ccc.c(yc8Var);
            while (!TextUtils.isEmpty(yc8Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z2 = false;
                int i5 = -1;
                int i6 = 0;
                byte b2 = -1;
                while (true) {
                    int i7 = 1;
                    if (b2 == -1) {
                        i6 = yc8Var.b;
                        String strN = yc8Var.n(StandardCharsets.UTF_8);
                        if (strN == null) {
                            b2 = 0;
                        } else if ("STYLE".equals(strN)) {
                            b2 = 2;
                        } else {
                            b2 = strN.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                        }
                    } else {
                        yc8Var.M(i6);
                        if (b2 == 0) {
                            dke.d(new tz9(arrayList2), e7bVar, na3Var);
                            return;
                        }
                        if (b2 == 1) {
                            while (!TextUtils.isEmpty(yc8Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str = null;
                            if (b2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    in3.n("A style block was found after the first cue.");
                                    return;
                                }
                                yc8Var.n(StandardCharsets.UTF_8);
                                ubc ubcVar = (ubc) dxbVar.c;
                                yc8 yc8Var2 = ubcVar.a;
                                StringBuilder sb = ubcVar.b;
                                sb.setLength(0);
                                int i8 = yc8Var.b;
                                while (!TextUtils.isEmpty(yc8Var.n(StandardCharsets.UTF_8))) {
                                }
                                yc8Var2.K(yc8Var.a, yc8Var.b);
                                yc8Var2.M(i8);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    ubc.c(yc8Var2);
                                    if (yc8Var2.a() >= 5 && "::cue".equals(yc8Var2.x(5, StandardCharsets.UTF_8))) {
                                        int i9 = yc8Var2.b;
                                        String strB = ubc.b(yc8Var2, sb);
                                        if (strB == null) {
                                            strTrim = str;
                                        } else if ("{".equals(strB)) {
                                            yc8Var2.M(i9);
                                            strTrim = "";
                                        } else {
                                            if ("(".equals(strB)) {
                                                int i10 = yc8Var2.b;
                                                int i11 = yc8Var2.c;
                                                int i12 = z2 ? 1 : 0;
                                                while (i10 < i11 && i12 == 0) {
                                                    int i13 = i10 + 1;
                                                    i12 = ((char) yc8Var2.a[i10]) == ')' ? i7 : z2 ? 1 : 0;
                                                    i10 = i13;
                                                }
                                                strTrim = yc8Var2.x((i10 - 1) - yc8Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                strTrim = str;
                                            }
                                            if (!")".equals(ubc.b(yc8Var2, sb))) {
                                                strTrim = str;
                                            }
                                        }
                                    } else {
                                        strTrim = str;
                                    }
                                    if (strTrim != null && "{".equals(ubc.b(yc8Var2, sb))) {
                                        vbc vbcVar = new vbc();
                                        vbcVar.a = "";
                                        vbcVar.b = "";
                                        vbcVar.c = Collections.EMPTY_SET;
                                        vbcVar.d = "";
                                        vbcVar.e = str;
                                        vbcVar.g = z2;
                                        vbcVar.i = z2;
                                        vbcVar.j = i5;
                                        vbcVar.k = i5;
                                        vbcVar.l = i5;
                                        vbcVar.m = i5;
                                        vbcVar.n = i5;
                                        vbcVar.p = i5;
                                        vbcVar.q = z2;
                                        if (!strTrim.isEmpty()) {
                                            int iIndexOf = strTrim.indexOf(91);
                                            if (iIndexOf != i5) {
                                                Matcher matcher2 = ubc.c.matcher(strTrim.substring(iIndexOf));
                                                if (matcher2.matches()) {
                                                    String strGroup2 = matcher2.group(i7);
                                                    strGroup2.getClass();
                                                    vbcVar.d = strGroup2;
                                                }
                                                strTrim = strTrim.substring(z2 ? 1 : 0, iIndexOf);
                                            }
                                            String str2 = m1c.a;
                                            String[] strArrSplit = strTrim.split("\\.", i5);
                                            String str3 = strArrSplit[z2 ? 1 : 0];
                                            int iIndexOf2 = str3.indexOf(35);
                                            if (iIndexOf2 != i5) {
                                                vbcVar.b = str3.substring(z2 ? 1 : 0, iIndexOf2);
                                                vbcVar.a = str3.substring(iIndexOf2 + 1);
                                            } else {
                                                vbcVar.b = str3;
                                            }
                                            if (strArrSplit.length > i7) {
                                                int length = strArrSplit.length;
                                                q4f.f(length <= strArrSplit.length ? i7 : z2 ? 1 : 0);
                                                vbcVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i7, length)));
                                            }
                                        }
                                        int r8 = z2 ? 1 : 0;
                                        String strB2 = str;
                                        while (r8 == 0) {
                                            int i14 = yc8Var2.b;
                                            strB2 = ubc.b(yc8Var2, sb);
                                            int r15 = (strB2 == null || "}".equals(strB2)) ? i7 : (z2 ? 1 : 0);
                                            if (r15 == 0) {
                                                yc8Var2.M(i14);
                                                ubc.c(yc8Var2);
                                                String strA = ubc.a(yc8Var2, sb);
                                                if (!strA.isEmpty() && ":".equals(ubc.b(yc8Var2, sb))) {
                                                    ubc.c(yc8Var2);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (z3) {
                                                            string = sb2.toString();
                                                        } else {
                                                            int i15 = yc8Var2.b;
                                                            String strB3 = ubc.b(yc8Var2, sb);
                                                            if (strB3 == null) {
                                                                string = null;
                                                            } else if ("}".equals(strB3) || ";".equals(strB3)) {
                                                                yc8Var2.M(i15);
                                                                z3 = true;
                                                            } else {
                                                                sb2.append(strB3);
                                                            }
                                                        }
                                                    }
                                                    if (string == null || string.isEmpty()) {
                                                        i3 = 1;
                                                    } else {
                                                        int i16 = yc8Var2.b;
                                                        String strB4 = ubc.b(yc8Var2, sb);
                                                        if (";".equals(strB4)) {
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                vbcVar.f = lt2.a(string, true);
                                                                vbcVar.g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    vbcVar.h = lt2.a(string, true);
                                                                    vbcVar.i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string)) {
                                                                            z = true;
                                                                        } else {
                                                                            z = true;
                                                                        }
                                                                        vbcVar.q = z;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if (StringResourceStyler.VALUE_UNDERLINE.equals(string)) {
                                                                            i4 = 1;
                                                                            vbcVar.k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        vbcVar.e = t3d.n(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i4 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if (StringResourceStyler.VALUE_ITALIC.equals(string)) {
                                                                                vbcVar.m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = ubc.d.matcher(t3d.n(string));
                                                                            if (matcher.matches()) {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                zq9.o();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup3 = matcher.group(i3);
                                                                                        strGroup3.getClass();
                                                                                        vbcVar.o = Float.parseFloat(strGroup3);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                zq9.o();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup4 = matcher.group(i3);
                                                                                        strGroup4.getClass();
                                                                                        vbcVar.o = Float.parseFloat(strGroup4);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                zq9.o();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup5 = matcher.group(i3);
                                                                                        strGroup5.getClass();
                                                                                        vbcVar.o = Float.parseFloat(strGroup5);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        vbcVar.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        vbcVar.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        vbcVar.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        zq9.o();
                                                                                        return;
                                                                                }
                                                                                String strGroup6 = matcher.group(i3);
                                                                                strGroup6.getClass();
                                                                                vbcVar.o = Float.parseFloat(strGroup6);
                                                                            } else {
                                                                                sme.m("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                            }
                                                                        }
                                                                    } else if (StringResourceStyler.VALUE_BOLD.equals(string)) {
                                                                        i4 = 1;
                                                                        vbcVar.l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    vbcVar.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    vbcVar.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else if ("}".equals(strB4)) {
                                                            yc8Var2.M(i16);
                                                            if ("color".equals(strA)) {
                                                                i4 = 1;
                                                                vbcVar.f = lt2.a(string, true);
                                                                vbcVar.g = true;
                                                            } else {
                                                                i4 = 1;
                                                                if ("background-color".equals(strA)) {
                                                                    vbcVar.h = lt2.a(string, true);
                                                                    vbcVar.i = true;
                                                                } else if ("ruby-position".equals(strA)) {
                                                                    if ("text-combine-upright".equals(strA)) {
                                                                        if ("all".equals(string) || string.startsWith("digits")) {
                                                                            z = true;
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        vbcVar.q = z;
                                                                    } else if ("text-decoration".equals(strA)) {
                                                                        if (StringResourceStyler.VALUE_UNDERLINE.equals(string)) {
                                                                            i4 = 1;
                                                                            vbcVar.k = 1;
                                                                        }
                                                                    } else if ("font-family".equals(strA)) {
                                                                        vbcVar.e = t3d.n(string);
                                                                    } else if ("font-weight".equals(strA)) {
                                                                        i4 = 1;
                                                                        if ("font-style".equals(strA)) {
                                                                            if (StringResourceStyler.VALUE_ITALIC.equals(string)) {
                                                                                vbcVar.m = 1;
                                                                            }
                                                                        } else if ("font-size".equals(strA)) {
                                                                            matcher = ubc.d.matcher(t3d.n(string));
                                                                            if (matcher.matches()) {
                                                                                sme.m("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                            } else {
                                                                                strGroup = matcher.group(2);
                                                                                strGroup.getClass();
                                                                                switch (strGroup.hashCode()) {
                                                                                    case 37:
                                                                                        if (!strGroup.equals("%")) {
                                                                                            b = 0;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                zq9.o();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup7 = matcher.group(i3);
                                                                                        strGroup7.getClass();
                                                                                        vbcVar.o = Float.parseFloat(strGroup7);
                                                                                        break;
                                                                                    case 3240:
                                                                                        if (!strGroup.equals("em")) {
                                                                                            b = 1;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                zq9.o();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup8 = matcher.group(i3);
                                                                                        strGroup8.getClass();
                                                                                        vbcVar.o = Float.parseFloat(strGroup8);
                                                                                        break;
                                                                                    case 3592:
                                                                                        if (!strGroup.equals("px")) {
                                                                                            b = 2;
                                                                                        }
                                                                                        switch (b) {
                                                                                            case 0:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 3;
                                                                                                break;
                                                                                            case 1:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 2;
                                                                                                break;
                                                                                            case 2:
                                                                                                i3 = 1;
                                                                                                vbcVar.n = 1;
                                                                                                break;
                                                                                            default:
                                                                                                zq9.o();
                                                                                                return;
                                                                                        }
                                                                                        String strGroup9 = matcher.group(i3);
                                                                                        strGroup9.getClass();
                                                                                        vbcVar.o = Float.parseFloat(strGroup9);
                                                                                        break;
                                                                                }
                                                                                b = -1;
                                                                                switch (b) {
                                                                                    case 0:
                                                                                        i3 = 1;
                                                                                        vbcVar.n = 3;
                                                                                        break;
                                                                                    case 1:
                                                                                        i3 = 1;
                                                                                        vbcVar.n = 2;
                                                                                        break;
                                                                                    case 2:
                                                                                        i3 = 1;
                                                                                        vbcVar.n = 1;
                                                                                        break;
                                                                                    default:
                                                                                        zq9.o();
                                                                                        return;
                                                                                }
                                                                                String strGroup10 = matcher.group(i3);
                                                                                strGroup10.getClass();
                                                                                vbcVar.o = Float.parseFloat(strGroup10);
                                                                            }
                                                                        }
                                                                    } else if (StringResourceStyler.VALUE_BOLD.equals(string)) {
                                                                        i4 = 1;
                                                                        vbcVar.l = 1;
                                                                    }
                                                                    i3 = 1;
                                                                } else if ("over".equals(string)) {
                                                                    vbcVar.p = 1;
                                                                } else if ("under".equals(string)) {
                                                                    vbcVar.p = 2;
                                                                    i3 = 1;
                                                                } else {
                                                                    i3 = 1;
                                                                }
                                                            }
                                                            i3 = i4;
                                                        } else {
                                                            i3 = 1;
                                                        }
                                                    }
                                                } else {
                                                    i3 = i7;
                                                }
                                            } else {
                                                i3 = i7;
                                            }
                                            i7 = i3;
                                            r8 = r15;
                                            z2 = false;
                                        }
                                        int i17 = i7;
                                        if ("}".equals(strB2)) {
                                            arrayList3.add(vbcVar);
                                        }
                                        i7 = i17;
                                        z2 = false;
                                        i5 = -1;
                                        str = null;
                                    }
                                }
                                arrayList.addAll(arrayList3);
                            } else if (b2 == 3) {
                                Pattern pattern = bcc.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String strN2 = yc8Var.n(charset);
                                if (strN2 == null) {
                                    wbcVarD = null;
                                } else {
                                    Pattern pattern2 = bcc.a;
                                    Matcher matcher3 = pattern2.matcher(strN2);
                                    if (matcher3.matches()) {
                                        wbcVarD = bcc.d(null, matcher3, yc8Var, arrayList);
                                    } else {
                                        wbcVarD = null;
                                        String strN3 = yc8Var.n(charset);
                                        if (strN3 != null) {
                                            Matcher matcher4 = pattern2.matcher(strN3);
                                            if (matcher4.matches()) {
                                                wbcVarD = bcc.d(strN2.trim(), matcher4, yc8Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (wbcVarD != null) {
                                    arrayList2.add(wbcVarD);
                                }
                            }
                            dxbVar = this;
                        }
                    }
                }
            }
        } catch (ParserException e) {
            mn5.t(e);
        }
    }

    @Override // defpackage.fnd
    public void m(okd okdVar) {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        aud audVar = (aud) this.b;
        int i3 = audVar.d;
        if (i3 > 0) {
            jkd jkdVar = sqd.E;
            okdVar.c(jkdVar);
            okdVar.b(jkdVar, String.valueOf(i3));
        }
        sqd sqdVar = (sqd) this.c;
        etd etdVarL = sqdVar.l(audVar);
        if (etdVarL != null) {
            sqdVar.b.execute(etdVarL);
        }
        if (sqdVar.o.f == audVar) {
            bud budVar = sqdVar.m;
            if (budVar != null) {
                do {
                    atomicInteger = budVar.d;
                    i = atomicInteger.get();
                    i2 = budVar.a;
                    if (i == i2) {
                        break;
                    }
                } while (!atomicInteger.compareAndSet(i, Math.min(budVar.c + i, i2)));
            }
            cmd cmdVar = sqdVar.c;
            cmdVar.b(new std(1, this, okdVar));
            cmdVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    @Override // defpackage.v28
    public efc n(View view, efc efcVar) {
        boolean z;
        sw0 sw0Var = (sw0) this.b;
        r4 r4Var = (r4) this.c;
        int i = r4Var.a;
        int i2 = r4Var.b;
        int i3 = r4Var.c;
        bfc bfcVar = efcVar.a;
        jv5 jv5VarI = bfcVar.i(519);
        jv5 jv5VarI2 = bfcVar.i(32);
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) sw0Var.b;
        int i4 = jv5VarI.b;
        int i5 = jv5VarI.c;
        int i6 = jv5VarI.a;
        bottomSheetBehavior.w = i4;
        WeakHashMap weakHashMap = s7c.a;
        boolean z2 = true;
        boolean z3 = view.getLayoutDirection() == 1;
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z4 = bottomSheetBehavior.o;
        if (z4) {
            int iA = efcVar.a();
            bottomSheetBehavior.v = iA;
            paddingBottom = iA + i3;
        }
        if (bottomSheetBehavior.p) {
            paddingLeft = (z3 ? i2 : i) + i6;
        }
        if (bottomSheetBehavior.q) {
            if (!z3) {
                i = i2;
            }
            paddingRight = i + i5;
        }
        int i7 = paddingRight;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (!bottomSheetBehavior.s || marginLayoutParams.leftMargin == i6) {
            z = false;
        } else {
            marginLayoutParams.leftMargin = i6;
            z = true;
        }
        if (bottomSheetBehavior.t && marginLayoutParams.rightMargin != i5) {
            marginLayoutParams.rightMargin = i5;
            z = true;
        }
        if (bottomSheetBehavior.u) {
            int i8 = marginLayoutParams.topMargin;
            int i9 = jv5VarI.b;
            if (i8 != i9) {
                marginLayoutParams.topMargin = i9;
            } else {
                z2 = z;
            }
        } else {
            z2 = z;
        }
        if (z2) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), i7, paddingBottom);
        boolean z5 = sw0Var.a;
        if (z5) {
            bottomSheetBehavior.m = jv5VarI2.d;
        }
        if (!z4 && !z5) {
            return efcVar;
        }
        bottomSheetBehavior.Q();
        return efcVar;
    }

    public void o(q79 q79Var, om0 om0Var) {
        kma kmaVar = (kma) this.b;
        a8c a8cVarA = (a8c) kmaVar.get(q79Var);
        if (a8cVarA == null) {
            a8cVarA = a8c.a();
            kmaVar.put(q79Var, a8cVarA);
        }
        a8cVarA.c = om0Var;
        a8cVarA.a |= 8;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.a) {
            case 12:
                mkc mkcVar = (mkc) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                synchronized (mkcVar.f) {
                    mkcVar.e.remove(taskCompletionSource);
                    break;
                }
                return;
            default:
                ((Map) ((dxb) this.c).c).remove((TaskCompletionSource) this.b);
                return;
        }
    }

    public Object p() {
        Object objRemoveLast;
        synchronized (this.c) {
            objRemoveLast = ((ArrayDeque) this.b).removeLast();
        }
        return objRemoveLast;
    }

    @Override // defpackage.rr0
    public void q() {
        pid.g("BillingClient", "Reconnection attempt failed.");
        try {
            ((e) this.b).a(b1e.j);
        } catch (Throwable th) {
            pid.i("BillingClient", "Exception setting completer.", th);
        }
        qr0 qr0Var = (qr0) this.c;
        if (qr0Var.C != null) {
            doc docVar = new doc(this, 5);
            if (Looper.myLooper() == Looper.getMainLooper()) {
                docVar.run();
            } else {
                qr0Var.e.post(docVar);
            }
        }
    }

    public View r(int i, int i2, int i3, int i4) {
        f7c f7cVar = (f7c) this.c;
        g7c g7cVar = (g7c) this.b;
        int iJ = g7cVar.j();
        int iN = g7cVar.n();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewS = g7cVar.s(i);
            int iH = g7cVar.h(viewS);
            int iU = g7cVar.u(viewS);
            f7cVar.b = iJ;
            f7cVar.c = iN;
            f7cVar.d = iH;
            f7cVar.e = iU;
            if (i3 != 0) {
                f7cVar.a = i3;
                if (f7cVar.a()) {
                    return viewS;
                }
            }
            if (i4 != 0) {
                f7cVar.a = i4;
                if (f7cVar.a()) {
                    view = viewS;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean s(View view) {
        f7c f7cVar = (f7c) this.c;
        g7c g7cVar = (g7c) this.b;
        int iJ = g7cVar.j();
        int iN = g7cVar.n();
        int iH = g7cVar.h(view);
        int iU = g7cVar.u(view);
        f7cVar.b = iJ;
        f7cVar.c = iN;
        f7cVar.d = iH;
        f7cVar.e = iU;
        f7cVar.a = 24579;
        return f7cVar.a();
    }

    public om0 t(q79 q79Var, int i) {
        a8c a8cVar;
        om0 om0Var;
        kma kmaVar = (kma) this.b;
        int iD = kmaVar.d(q79Var);
        if (iD >= 0 && (a8cVar = (a8c) kmaVar.k(iD)) != null) {
            int i2 = a8cVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                a8cVar.a = i3;
                if (i == 4) {
                    om0Var = a8cVar.b;
                } else if (i == 8) {
                    om0Var = a8cVar.c;
                } else {
                    in3.n("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    kmaVar.h(iD);
                    a8cVar.a = 0;
                    a8cVar.b = null;
                    a8cVar.c = null;
                    a8c.d.c(a8cVar);
                }
                return om0Var;
            }
        }
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 9:
                return "Bounds{lower=" + ((jv5) this.b) + " upper=" + ((jv5) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public void u(q79 q79Var) {
        a8c a8cVar = (a8c) ((kma) this.b).get(q79Var);
        if (a8cVar == null) {
            return;
        }
        a8cVar.a &= -2;
    }

    public void v(q79 q79Var) {
        a67 a67Var = (a67) this.c;
        for (int iK = a67Var.k() - 1; iK >= 0; iK--) {
            if (q79Var == a67Var.m(iK)) {
                Object[] objArr = a67Var.c;
                Object obj = objArr[iK];
                Object obj2 = wme.a;
                if (obj == obj2) {
                    break;
                }
                objArr[iK] = obj2;
                a67Var.a = true;
                break;
            }
        }
        a8c a8cVar = (a8c) ((kma) this.b).remove(q79Var);
        if (a8cVar != null) {
            a8cVar.a = 0;
            a8cVar.b = null;
            a8cVar.c = null;
            a8c.d.c(a8cVar);
        }
    }

    public synchronized void w(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    sme.m("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    sme.m("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.c = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void x(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = (Map) this.b;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = (Map) this.c;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ApiException(status));
            }
        }
    }

    public void y() {
        ((bmd) this.b).b = true;
        ((ScheduledFuture) this.c).cancel(false);
    }

    public void z(nf nfVar, Object obj) {
        B(1).put(nfVar, obj);
    }

    @Override // defpackage.a2e
    public ul4 zza() {
        return (ul4) this.b;
    }

    @Override // defpackage.a2e
    public void zzc() {
        ((TaskCompletionSource) this.c).trySetResult(null);
    }

    @Override // defpackage.fnd
    public void zzd() {
        sqd sqdVar = (sqd) this.c;
        if (sqdVar.zzm()) {
            cmd cmdVar = sqdVar.c;
            cmdVar.b(new vtd(this, 1));
            cmdVar.a();
        }
    }

    public /* synthetic */ dxb(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ dxb(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ dxb(Object obj, boolean z, Object obj2, int i) {
        this.a = i;
        this.b = obj2;
        this.c = obj;
    }

    public dxb(dxb dxbVar, TaskCompletionSource taskCompletionSource) {
        this.a = 15;
        this.b = taskCompletionSource;
        Objects.requireNonNull(dxbVar);
        this.c = dxbVar;
    }

    public /* synthetic */ dxb(vld vldVar, Object obj) {
        this.a = 23;
        q4f.l(vldVar, "status");
        this.b = vldVar;
        this.c = obj;
    }

    public /* synthetic */ dxb(bmd bmdVar, ScheduledFuture scheduledFuture) {
        this.a = 24;
        this.b = bmdVar;
        q4f.l(scheduledFuture, "future");
        this.c = scheduledFuture;
    }

    public dxb(l3e l3eVar, ul4 ul4Var, TaskCompletionSource taskCompletionSource) {
        this.a = 29;
        this.b = ul4Var;
        this.c = taskCompletionSource;
    }

    public /* synthetic */ dxb(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public dxb(o1c o1cVar) {
        this.a = 11;
        this.c = new Object();
        this.b = new ArrayDeque(3);
    }

    public dxb(g7c g7cVar) {
        this.a = 1;
        this.b = g7cVar;
        f7c f7cVar = new f7c();
        f7cVar.a = 0;
        this.c = f7cVar;
    }

    public dxb(WindowInsetsAnimation.Bounds bounds) {
        this.a = 9;
        this.b = jv5.d(bounds.getLowerBound());
        this.c = jv5.d(bounds.getUpperBound());
    }
}
