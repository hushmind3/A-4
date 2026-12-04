package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.LocaleList;
import android.speech.SpeechRecognizer;
import com.google.crypto.tink.shaded.protobuf.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class f24 {
    public final kotlinx.coroutines.CoroutineScope a;
    public final c81 b;
    public final k34 c;
    public final v14 d;
    public final uq1 e;
    public final dh1 f;
    public final b63 g;
    public Function1<Object, Object> h;
    public kotlin.jvm.functions.Function0<Object> i;
    public s53 j;
    public og2 k;
    public final Object l;
    public z14 m;
    public boolean n;
    public kotlinx.coroutines.CompletableDeferred<Object> o;
    public int p;
    public final ArrayList q;
    public double r;
    public int s;
    public kotlinx.coroutines.Job t;
    public String u;

    public f24(kotlinx.coroutines.CoroutineScope ec3Var, c81 c81Var, k34 k34Var, v14 v14Var, uq1 uq1Var, dh1 dh1Var, b63 b63Var) {
        ec3Var.getClass();
        dh1Var.getClass();
        this.a = ec3Var;
        this.b = c81Var;
        this.c = k34Var;
        this.d = v14Var;
        this.e = uq1Var;
        this.f = dh1Var;
        this.g = b63Var;
        this.l = new Object();
        this.m = z14.a;
        this.q = new ArrayList();
        this.u = "";
        int i = 1;
        c81Var.e = new x14(this, i);
        c81Var.f = new y14(this, 0);
        c81Var.g = new x14(this, 2);
        c81Var.h = new y14(this, i);
        k34Var.f = new x14(this, 3);
        k34Var.g = new x14(this, 4);
    }

    public final void a(z14 z14Var, Function1 function1) {
        while (true) {
            synchronized (this.l) {
                try {
                    if (this.m != z14.b) {
                        return;
                    }
                    if (this.q.isEmpty()) {
                        this.m = z14Var;
                    }
                    ArrayList arrayList = new ArrayList(this.q);
                    this.q.clear();
                    this.r = 0.0d;
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    it.getClass();
                    while (it.hasNext()) {
                        a24 a24Var = (a24) it.next();
                        a24Var.getClass();
                        function1.invoke(a24Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, mc3 mc3Var) {
        b24 b24Var;
        x79 x79Var;
        kotlinx.coroutines.CompletableDeferred<Object> yy2Var;
        Boolean boolValueOf;
        if (mc3Var instanceof b24) {
            b24Var = (b24) mc3Var;
            int i = b24Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                b24Var.e = i - Integer.MIN_VALUE;
            } else {
                b24Var = new b24(this, mc3Var);
            }
        } else {
            b24Var = new b24(this, mc3Var);
        }
        Object obj = b24Var.c;
        af3 af3Var = af3.a;
        int i2 = b24Var.e;
        boolean z = false;
        kotlin.coroutines.Continuation lc3Var = null;
        if (i2 == 0) {
            ac5.d(obj);
            x79 x79Var2 = new x79();
            kotlinx.coroutines.CompletableDeferred<Object> yy2VarB = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred(null);
            synchronized (this.l) {
                z14 z14Var = this.m;
                z14 z14Var2 = z14.a;
                if (z14Var != z14Var2 && !this.n) {
                    int i3 = this.p + 1;
                    this.p = i3;
                    x79Var2.a = i3;
                    this.o = yy2VarB;
                    p91 p91Var = new p91(yy2VarB, lc3Var, 2);
                    b24Var.a = x79Var2;
                    b24Var.b = yy2VarB;
                    b24Var.e = 1;
                    if (doe.g(j, p91Var, b24Var) == af3Var) {
                        return af3Var;
                    }
                    x79Var = x79Var2;
                    yy2Var = yy2VarB;
                }
                if (z14Var != z14Var2 && this.n) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }
        if (i2 != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy2Var = b24Var.b;
        x79Var = b24Var.a;
        ac5.d(obj);
        synchronized (this.l) {
            try {
                if (this.o == yy2Var) {
                    this.o = null;
                }
                if (this.p == x79Var.a && this.n) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }

    public final void c(boolean z) {
        z14 z14Var;
        synchronized (this.l) {
            z14Var = this.m;
        }
        int iOrdinal = z14Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                g(this.u, z ? "start_failed" : "cancelled", z ? "capture" : "", 0.0d);
            } else if (iOrdinal == 2) {
                c81 c81Var = this.b;
                if (((SpeechRecognizer) c81Var.i) != null) {
                    c81Var.h();
                    kotlinx.coroutines.CompletableDeferred<Object> yy2Var = (kotlinx.coroutines.CompletableDeferred<Object>) c81Var.m;
                    if (yy2Var != null) {
                        yy2Var.complete(kotlin.Unit.INSTANCE);
                    }
                    c81Var.m = null;
                }
                g("native", z ? "start_failed" : "cancelled", z ? "capture" : "", 0.0d);
            } else {
                if (iOrdinal != 3) {
                    d21.g();
                    return;
                }
                k34 k34Var = this.c;
                if (k34Var.j != null) {
                    k34Var.r = true;
                    k34Var.c(m24.CANCELLED);
                    d34 d34Var = k34Var.z;
                    if (z) {
                        d34Var.b = "start_failed";
                        String str = k34Var.v;
                        if (str.length() == 0) {
                            str = "capture";
                        }
                        d34Var.g = str;
                    } else {
                        d34Var.b = "cancelled";
                    }
                    k34Var.m();
                }
                h();
            }
        }
        this.s++;
        d();
    }

    public final void d() {
        kotlinx.coroutines.CompletableDeferred<Object> yy2Var;
        synchronized (this.l) {
            yy2Var = this.o;
            this.o = null;
            this.m = z14.a;
            this.n = false;
            this.p++;
            this.q.clear();
            this.r = 0.0d;
        }
        if (yy2Var != null) {
            yy2Var.complete(kotlin.Unit.INSTANCE);
        }
    }

    public final void e(String str, String str2) {
        g(str, "start_failed", str2, 0.0d);
        d();
        kotlin.jvm.functions.Function0<Object> w53Var = this.i;
        if (w53Var != null) {
            w53Var.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:86:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0073 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r1 == r3) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.mc3 r15) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f24.f(mc3):java.lang.Object");
    }

    public final void g(String str, String str2, String str3, double d) {
        this.f.i("dictation_outcome", bb7.j(new vb8("provider", new xfb(str)), new vb8("outcome", new xfb(str2)), new vb8("stream_ms", new vfb(0.0d)), new vb8("reconnects", new vfb(0.0d)), new vb8("replayed_ms", new vfb(0.0d)), new vb8("final_wait_ms", new vfb(d)), new vb8("error", new xfb(str3))));
    }

    public final void h() {
        k34 k34Var = this.c;
        d34 d34Var = null;
        if (k34Var.z.a.length() != 0 && k34Var.z.b.length() != 0) {
            d34 d34Var2 = k34Var.z;
            k34Var.z = new d34(null, 127);
            d34Var = d34Var2;
        }
        if (d34Var == null) {
            return;
        }
        this.f.i("dictation_outcome", bb7.j(new vb8("provider", new xfb(d34Var.a)), new vb8("outcome", new xfb(d34Var.b)), new vb8("stream_ms", new vfb(d34Var.c)), new vb8("reconnects", new vfb(d34Var.d)), new vb8("replayed_ms", new vfb(d34Var.e)), new vb8("final_wait_ms", new vfb(d34Var.f)), new vb8("error", new xfb(d34Var.g))));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0116 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, int i, mc3 mc3Var) throws Throwable {
        d24 d24Var;
        int i2;
        if (mc3Var instanceof d24) {
            d24Var = (d24) mc3Var;
            int i3 = d24Var.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d24Var.e = i3 - Integer.MIN_VALUE;
            } else {
                d24Var = new d24(this, mc3Var);
            }
        } else {
            d24Var = new d24(this, mc3Var);
        }
        Object objInvoke = d24Var.c;
        Object obj = af3.a;
        int i4 = d24Var.e;
        if (i4 == 0) {
            ac5.d(objInvoke);
            uq1 uq1Var = this.e;
            d24Var.a = str;
            d24Var.b = i;
            d24Var.e = 1;
            objInvoke = uq1Var.invoke(str, d24Var);
            if (objInvoke != obj) {
            }
            return obj;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                ac5.d(objInvoke);
                return objInvoke;
            }
            if (i4 == 3) {
                ac5.d(objInvoke);
                return objInvoke;
            }
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = d24Var.b;
        str = d24Var.a;
        ac5.d(objInvoke);
        t14 t14Var = (t14) objInvoke;
        if (i != this.s) {
            return kotlin.Unit.INSTANCE;
        }
        if (!(t14Var instanceof q14)) {
            if (t14Var instanceof r14) {
                d24Var.a = null;
                d24Var.b = i;
                d24Var.e = 3;
                Object objJ = j(str, i, d24Var);
                if (objJ == obj) {
                    return obj;
                }
                return objJ;
            }
            if (x16.d(t14Var, p14.a)) {
                e("", "credits_exhausted");
            } else {
                if (!(t14Var instanceof s14)) {
                    d21.g();
                    return null;
                }
                e("", ((s14) t14Var).a);
            }
            return kotlin.Unit.INSTANCE;
        }
        h24 h24Var = ((q14) t14Var).a;
        g24 g24Var = h24Var.b;
        g24 g24Var2 = g24.NATIVE;
        if (g24Var == g24Var2) {
            d24Var.a = null;
            d24Var.b = i;
            d24Var.e = 2;
            Object objJ2 = j(str, i, d24Var);
            if (objJ2 == obj) {
                return obj;
            }
            return objJ2;
        }
        k34 k34Var = this.c;
        n24 n24Var = h24Var.f;
        if (k34Var.j != null || g24Var == g24Var2 || n24Var == null) {
            e(g24Var.a, "no_connection");
            return kotlin.Unit.INSTANCE;
        }
        k34Var.i++;
        int i5 = h24Var.e;
        k34Var.j = new e34(i5, str);
        k34Var.k = new y24(i5);
        qda qdaVar = k34Var.h;
        int i6 = h24Var.e;
        int i7 = h24Var.c * i6 * 2;
        synchronized (qdaVar.a) {
            qdaVar.g++;
            int iMin = Math.min(i7, i6 * 60);
            if (iMin < 1024) {
                iMin = 1024;
            }
            qdaVar.b = new byte[iMin];
            i2 = 0;
            qdaVar.c = 0;
            qdaVar.d = i7;
            qdaVar.e = true;
            qdaVar.f = false;
            qdaVar.h = new k14(i6);
        }
        k34Var.r = false;
        k34Var.s = false;
        k34Var.t = false;
        k34Var.u = false;
        k34Var.v = "";
        k34Var.w = "";
        k34Var.q.a = 0;
        k34Var.z = new d34(h24Var.b.a, 126);
        k34Var.k(h24Var, n24Var, false);
        a(z14.d, new x14(this, i2));
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, int i, mc3 mc3Var) {
        e24 e24Var;
        String languageTag;
        q04 q04Var;
        if (mc3Var instanceof e24) {
            e24Var = (e24) mc3Var;
            int i2 = e24Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e24Var.e = i2 - Integer.MIN_VALUE;
            } else {
                e24Var = new e24(this, mc3Var);
            }
        } else {
            e24Var = new e24(this, mc3Var);
        }
        Object objInvoke = e24Var.c;
        af3 af3Var = af3.a;
        int i3 = e24Var.e;
        if (i3 == 0) {
            ac5.d(objInvoke);
            this.u = "native";
            b63 b63Var = this.g;
            e24Var.a = str;
            e24Var.b = i;
            e24Var.e = 1;
            objInvoke = b63Var.invoke(e24Var);
            if (objInvoke == af3Var) {
                return af3Var;
            }
        } else {
            if (i3 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = e24Var.b;
            str = e24Var.a;
            ac5.d(objInvoke);
        }
        boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
        if (i != this.s) {
            return kotlin.Unit.INSTANCE;
        }
        if (!zBooleanValue) {
            e("native", "speech_denied");
            s53 s53Var = this.j;
            if (s53Var != null) {
                s53Var.invoke();
            }
            return kotlin.Unit.INSTANCE;
        }
        c81 c81Var = this.b;
        Context context = (Context) c81Var.d;
        if (context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            q04Var = q04.b;
        } else if (SpeechRecognizer.isRecognitionAvailable(context)) {
            ArrayList arrayList = new ArrayList();
            if (str != null && str.length() != 0) {
                arrayList.add(str);
            }
            LocaleList localeList = LocaleList.getDefault();
            localeList.getClass();
            int size = localeList.size();
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(localeList.get(i4).toLanguageTag());
            }
            Iterator it = arrayList.iterator();
            it.getClass();
            while (true) {
                if (!it.hasNext()) {
                    languageTag = Locale.getDefault().toLanguageTag();
                    languageTag.getClass();
                    break;
                }
                Object next = it.next();
                next.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag((String) next);
                String language = localeForLanguageTag.getLanguage();
                language.getClass();
                if (language.length() > 0 && !x16.d(localeForLanguageTag.getLanguage(), "und")) {
                    languageTag = localeForLanguageTag.toLanguageTag();
                    languageTag.getClass();
                    break;
                }
            }
            c81Var.j = languageTag;
            q04Var = q04.a;
        } else {
            q04Var = q04.c;
        }
        int iOrdinal = q04Var.ordinal();
        if (iOrdinal == 0) {
            if (i != this.s) {
                return kotlin.Unit.INSTANCE;
            }
            synchronized (this.l) {
                this.q.clear();
                this.r = 0.0d;
            }
            og2 og2Var = this.k;
            if (og2Var != null) {
                og2Var.invoke();
            }
            c81 c81Var2 = this.b;
            Context context2 = (Context) c81Var2.d;
            if (((SpeechRecognizer) c81Var2.i) == null) {
                try {
                    SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(context2);
                    int i5 = c81Var2.a + 1;
                    c81Var2.a = i5;
                    c81Var2.k = "";
                    c81Var2.l = "";
                    c81Var2.b = false;
                    c81Var2.c = false;
                    speechRecognizerCreateSpeechRecognizer.setRecognitionListener(new r04(i5, c81Var2));
                    Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
                    intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                    intent.putExtra("android.speech.extra.LANGUAGE", (String) c81Var2.j);
                    intent.putExtra("android.speech.extra.PARTIAL_RESULTS", true);
                    intent.putExtra("calling_package", context2.getPackageName());
                    c81Var2.i = speechRecognizerCreateSpeechRecognizer;
                    try {
                        speechRecognizerCreateSpeechRecognizer.startListening(intent);
                        a(z14.c, new tw3(4));
                    } catch (RuntimeException unused) {
                        speechRecognizerCreateSpeechRecognizer.destroy();
                        c81Var2.i = null;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            e("native", "recognizer");
            return kotlin.Unit.INSTANCE;
        }
        if (iOrdinal == 1) {
            e("native", "speech_denied");
            s53 s53Var2 = this.j;
            if (s53Var2 != null) {
                s53Var2.invoke();
            }
        } else {
            if (iOrdinal != 2) {
                d21.g();
                return null;
            }
            e("native", "unavailable");
        }
        return kotlin.Unit.INSTANCE;
    }
}
