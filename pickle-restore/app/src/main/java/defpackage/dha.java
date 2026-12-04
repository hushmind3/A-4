package defpackage;

import com.pickle.client.protocol.session.SessionBootstrapError;
import com.pickle.client.protocol.session.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class dha {
    public final a a;
    public final xg9 b;
    public final dh1 c;
    public final fg1 d;
    public final kotlinx.coroutines.CoroutineScope e;
    public boolean f;
    public yg9 g;
    public boolean h;
    public pha i;
    public String j;
    public int k;
    public int l;
    public final ArrayList m;
    public final tea n;

    public dha(a aVar, xg9 xg9Var, dh1 dh1Var, fg1 fg1Var, kotlinx.coroutines.CoroutineScope ec3Var) {
        aVar.getClass();
        xg9Var.getClass();
        dh1Var.getClass();
        ec3Var.getClass();
        this.a = aVar;
        this.b = xg9Var;
        this.c = dh1Var;
        this.d = fg1Var;
        this.e = ec3Var;
        this.g = yg9.NONE;
        this.m = new ArrayList();
        this.n = new tea(new cv5(this, 22), ec3Var);
    }

    public final void a(rg9 rg9Var) {
        String lowerCase;
        String strName;
        int i = rg9Var.b;
        p44 p44Var = rg9Var.a;
        if (i <= this.l) {
            return;
        }
        this.l = i;
        if (!this.f || this.h) {
            return;
        }
        if ((p44Var == null || p44Var == p44.b) && this.b.q.a.getValue() != hg9.c) {
            return;
        }
        if (p44Var == null || (strName = p44Var.name()) == null) {
            lowerCase = "nil";
        } else {
            lowerCase = strName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        Map mapSingletonMap = Collections.singletonMap("reason", new xfb(lowerCase));
        mapSingletonMap.getClass();
        this.c.i("session_disconnect", mapSingletonMap);
        boolean z = p44Var == p44.e;
        tea teaVar = this.n;
        if (z && k4b.y(rg9Var.c, "session_app_", false)) {
            teaVar.b(xfa.a);
        } else {
            teaVar.b(new wfa(z));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum b(mc3 mc3Var) {
        zga zgaVar;
        if (mc3Var instanceof zga) {
            zgaVar = (zga) mc3Var;
            int i = zgaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zgaVar.c = i - Integer.MIN_VALUE;
            } else {
                zgaVar = new zga(this, mc3Var);
            }
        } else {
            zgaVar = new zga(this, mc3Var);
        }
        Object objG = zgaVar.a;
        int i2 = zgaVar.c;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        wa9 wa9Var = wa9.c;
        try {
            if (i2 == 0) {
                ac5.d(objG);
                wga wgaVar = new wga(this, lc3Var, 4);
                zgaVar.c = 1;
                objG = doe.g(10000L, wgaVar, zgaVar);
                af3 af3Var = af3.a;
                if (objG == af3Var) {
                    return af3Var;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(objG);
            }
            wa9 wa9Var2 = (wa9) objG;
            return wa9Var2 == null ? wa9Var : wa9Var2;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return wa9Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, mc3 mc3Var) {
        aha ahaVar;
        pha phaVar;
        hga hgaVar;
        if (mc3Var instanceof aha) {
            ahaVar = (aha) mc3Var;
            int i = ahaVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahaVar.f = i - Integer.MIN_VALUE;
            } else {
                ahaVar = new aha(this, mc3Var);
            }
        } else {
            ahaVar = new aha(this, mc3Var);
        }
        Object obj = ahaVar.d;
        int i2 = ahaVar.f;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        try {
            if (i2 == 0) {
                ac5.d(obj);
                hga hgaVar2 = new hga(false, false);
                phaVar = this.i;
                if (phaVar == null || this.h) {
                    return hgaVar2;
                }
                try {
                    p59 p59Var = new p59(this, phaVar, lc3Var, 17);
                    ahaVar.b = hgaVar2;
                    ahaVar.c = phaVar;
                    ahaVar.a = z;
                    ahaVar.f = 1;
                    Object objG = doe.g(30000L, p59Var, ahaVar);
                    af3 af3Var = af3.a;
                    if (objG == af3Var) {
                        return af3Var;
                    }
                    hgaVar = hgaVar2;
                    obj = objG;
                } catch (Exception unused) {
                    return hgaVar2;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = ahaVar.a;
                phaVar = ahaVar.c;
                hgaVar = ahaVar.b;
                try {
                    ac5.d(obj);
                } catch (Exception unused2) {
                    return hgaVar;
                }
            }
            Boolean bool = (Boolean) obj;
            if (!(bool != null ? bool.booleanValue() : false)) {
                this.c.i("room_connect_timeout", bb7.j(new vb8("reconnect", new ufb(z)), new vb8("timeout_s", new vfb(30.0d))));
                return hgaVar;
            }
            hga hgaVar3 = new hga(true, this.b.v.a.getValue() != null);
            if (x16.d(this.n.c.a, mga.a) && !k4b.y(phaVar.d, "session_app_", false)) {
                ((bi2) this.d.b).invoke(Boolean.valueOf(z));
            }
            return hgaVar3;
        } catch (CancellationException e) {
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(mc3 mc3Var) {
        bha bhaVar;
        if (mc3Var instanceof bha) {
            bhaVar = (bha) mc3Var;
            int i = bhaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bhaVar.c = i - Integer.MIN_VALUE;
            } else {
                bhaVar = new bha(this, mc3Var);
            }
        } else {
            bhaVar = new bha(this, mc3Var);
        }
        Object obj = bhaVar.a;
        int i2 = bhaVar.c;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        sga sgaVar = sga.a;
        tea teaVar = this.n;
        if (i2 == 0) {
            ac5.d(obj);
            if (x16.d(teaVar.c.a, sgaVar)) {
                bhaVar.c = 1;
                Object objC = k1f.c(600L, bhaVar);
                af3 af3Var = af3.a;
                if (objC == af3Var) {
                    return af3Var;
                }
            }
            this.b.f();
            return kxbVar;
        }
        if (i2 != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        if (!x16.d(teaVar.c.a, sgaVar) || this.h) {
            return kxbVar;
        }
        this.b.f();
        return kxbVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(oha ohaVar, yg9 yg9Var, mc3 mc3Var) {
        cha chaVar;
        int i;
        if (mc3Var instanceof cha) {
            chaVar = (cha) mc3Var;
            int i2 = chaVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                chaVar.e = i2 - Integer.MIN_VALUE;
            } else {
                chaVar = new cha(this, mc3Var);
            }
        } else {
            chaVar = new cha(this, mc3Var);
        }
        Object objB = chaVar.c;
        int i3 = chaVar.e;
        oha ohaVar2 = oha.a;
        fg1 fg1Var = this.d;
        try {
            if (i3 == 0) {
                ac5.d(objB);
                String lowerCase = this.j;
                if (lowerCase == null) {
                    LinkedHashMap linkedHashMap = o10.X1;
                    lowerCase = ig0.e().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                this.j = lowerCase;
                if (ohaVar == ohaVar2) {
                    this.k++;
                }
                i = this.k;
                a aVar = this.a;
                String str = yg9Var.a;
                chaVar.a = ohaVar;
                chaVar.b = i;
                chaVar.e = 1;
                objB = aVar.b(lowerCase, str, chaVar);
                af3 af3Var = af3.a;
                if (objB == af3Var) {
                    return af3Var;
                }
            } else {
                if (i3 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i4 = chaVar.b;
                oha ohaVar3 = chaVar.a;
                ac5.d(objB);
                i = i4;
                ohaVar = ohaVar3;
            }
            pha phaVar = (pha) objB;
            mha mhaVar = new mha(false, false);
            if (ohaVar != ohaVar2 || i == this.k) {
                if (!this.h) {
                    this.n.b(new ega(t9e.a(phaVar.s)));
                }
                if (ohaVar == ohaVar2 && !this.h) {
                    if (p9e.f(phaVar.h, "462543")) {
                        return new mha(true, false);
                    }
                    ((rs1) fg1Var.a).invoke(phaVar);
                    this.i = phaVar;
                    return new mha(false, k4b.y(phaVar.d, "session_app_", false));
                }
            }
            return mhaVar;
        } catch (SessionBootstrapError.HttpStatus e) {
            return new lha(new jha(e.a));
        } catch (SessionBootstrapError.OnboardingRequired unused) {
            return new lha(iha.a);
        } catch (IOException unused2) {
            Map mapSingletonMap = Collections.singletonMap("kind", new xfb("forced_refresh"));
            mapSingletonMap.getClass();
            this.c.i("endpoint_resolver_state", mapSingletonMap);
            ((o43) fg1Var.g).invoke();
            return new lha(new jha(0.0d));
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused3) {
            return new lha(new jha(0.0d));
        }
    }

    public final void f(boolean z, yg9 yg9Var) {
        yg9Var.getClass();
        if (this.f) {
            return;
        }
        this.f = true;
        this.g = yg9Var;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        wga wgaVar = new wga(this, lc3Var, 1);
        kotlinx.coroutines.CoroutineScope ye3Var = this.e;
        kotlinx.coroutines.Job wzaVarF = qce.f(ye3Var, null, null, wgaVar, 3);
        ArrayList arrayList = this.m;
        arrayList.add(wzaVarF);
        arrayList.add(qce.f(ye3Var, null, null, new wga(this, lc3Var, 0), 3));
        arrayList.add(qce.f(ye3Var, null, null, new wga(this, lc3Var, 3), 3));
        arrayList.add(qce.f(ye3Var, null, null, new wga(this, lc3Var, 2), 3));
        this.n.b(new aga(z, yg9Var));
    }
}
