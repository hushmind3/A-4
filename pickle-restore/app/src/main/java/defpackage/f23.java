package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.pickle.client.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class f23 {
    public final View a;
    public final l33 b;
    public final rn6 c;
    public final os9 d;
    public final q8c e;
    public final zq5 f;
    public final nd9 g;
    public final Configuration h;
    public final androidx.compose.runtime.MutableState<Object> i;
    public final jj j;
    public final rq k;
    public final ek l;
    public final dk m;
    public final j25 n;
    public final androidx.compose.runtime.MutableState<Object> o;
    public final vh5 p;
    public final xq q;
    public final ah6 r;
    public final xl6 s;
    public final p87 t;
    public int u;
    public final mo v;
    public final e23 w;

    public f23(f23 f23Var, View view, l33 l33Var, rn6 rn6Var, os9 os9Var, q8c q8cVar) {
        zq5 zq5Var;
        Configuration configuration;
        androidx.compose.runtime.MutableState<Object> lr7VarF;
        jj jjVar;
        rq rqVar;
        ek ekVar;
        dk dkVar;
        j25 m7fVar;
        androidx.compose.runtime.MutableState<Object> lr7VarE;
        xq xqVar;
        boolean zD = x16.d(f23Var != null ? f23Var.a.getContext() : null, view.getContext());
        this.a = view;
        this.b = l33Var;
        this.c = rn6Var;
        this.d = os9Var;
        this.e = q8cVar;
        if (zD) {
            f23Var.getClass();
            zq5Var = f23Var.f;
        } else {
            zq5Var = new zq5();
        }
        this.f = zq5Var;
        this.g = f23Var != null ? f23Var.g : new nd9();
        if (zD) {
            f23Var.getClass();
            configuration = f23Var.h;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.h = configuration;
        if (zD) {
            f23Var.getClass();
            lr7VarF = f23Var.i;
        } else {
            lr7VarF = j.f(new Configuration(configuration));
        }
        this.i = lr7VarF;
        if (zD) {
            f23Var.getClass();
            jjVar = f23Var.j;
        } else {
            Context context = view.getContext();
            jjVar = new jj();
            Object systemService = context.getSystemService("accessibility");
            systemService.getClass();
        }
        this.j = jjVar;
        if (zD) {
            f23Var.getClass();
            rqVar = f23Var.k;
        } else {
            rqVar = new rq(view.getContext());
        }
        this.k = rqVar;
        if (zD) {
            f23Var.getClass();
            ekVar = f23Var.l;
        } else {
            ekVar = new ek(view.getContext());
        }
        this.l = ekVar;
        if (zD) {
            f23Var.getClass();
            dkVar = f23Var.m;
        } else {
            dkVar = new dk(ekVar);
        }
        this.m = dkVar;
        if (zD) {
            f23Var.getClass();
            m7fVar = f23Var.n;
        } else {
            view.getContext();
            m7fVar = new m7f(12);
        }
        this.n = m7fVar;
        if (zD) {
            f23Var.getClass();
            lr7VarE = f23Var.o;
        } else {
            lr7VarE = j.e(f93.d(view.getContext()), m7f.Z);
        }
        this.o = lr7VarE;
        this.p = view == (f23Var != null ? f23Var.a : null) ? f23Var.p : new ll8(view);
        if (zD) {
            f23Var.getClass();
            xqVar = f23Var.q;
        } else {
            xqVar = new xq(ViewConfiguration.get(view.getContext()));
        }
        this.q = xqVar;
        this.r = f23Var != null ? f23Var.r : new ah6();
        this.s = new xl6();
        this.t = f23Var != null ? f23Var.t : new p87(10);
        this.v = new mo(this, 5);
        this.w = new e23(this);
    }

    public final void a(vk vkVar, p03 p03Var, Composer composer, int i) {
        boolean z;
        f95 f95Var = (f95) composer;
        f95Var.g0(123858079);
        int i2 = 2;
        int i3 = (f95Var.i(vkVar) ? 4 : 2) | i | (f95Var.i(p03Var) ? 32 : 16) | (f95Var.i(this) ? 256 : 128);
        if (f95Var.V(i3 & 1, (i3 & 147) != 146)) {
            Object tag = vkVar.getTag(R.id.inspection_slot_table_set);
            LinkedHashMap linkedHashMap = null;
            Set set = (!(tag instanceof Set) || ((tag instanceof ka6) && !(tag instanceof oa6))) ? null : (Set) tag;
            if (set == null) {
                Object parent = vkVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                set = (!(tag2 instanceof Set) || ((tag2 instanceof ka6) && !(tag2 instanceof oa6))) ? null : (Set) tag2;
            }
            if (set != null) {
                set.add(f95Var.A());
                f95Var.q = true;
                f95Var.C = true;
                f95Var.c.c();
                f95Var.H.c();
                rpa rpaVar = f95Var.I;
                opa opaVar = rpaVar.a;
                rpaVar.e = opaVar.Z;
                rpaVar.f = opaVar.y1;
            }
            Object objS = f95Var.S();
            os9 os9Var = this.d;
            aj5 aj5Var = h23.a;
            if (objS == aj5Var) {
                Object parent2 = vkVar.getParent();
                parent2.getClass();
                View view2 = (View) parent2;
                Object tag3 = view2.getTag(R.id.compose_view_saveable_id_tag);
                String strValueOf = tag3 instanceof String ? (String) tag3 : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view2.getId());
                }
                String strI = ig0.i("SaveableStateRegistry:", strValueOf);
                ls9 savedStateRegistry = os9Var.getSavedStateRegistry();
                Bundle bundleA = savedStateRegistry.a(strI);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str);
                        parcelableArrayList.getClass();
                        linkedHashMap.put(str, parcelableArrayList);
                    }
                }
                t13 t13Var = t13.X;
                hc4 hc4Var = zr9.a;
                yr9 yr9Var = new yr9(linkedHashMap, t13Var);
                if (savedStateRegistry.b(strI) != null) {
                    z = false;
                } else {
                    try {
                        savedStateRegistry.c(strI, new mb(yr9Var, i2));
                        z = true;
                    } catch (IllegalArgumentException unused) {
                        z = false;
                    }
                }
                x54 x54Var = new x54(yr9Var, new y54(z, savedStateRegistry, strI));
                f95Var.o0(x54Var);
                objS = x54Var;
            }
            x54 x54Var2 = (x54) objS;
            boolean zI = f95Var.i(x54Var2);
            Object objS2 = f95Var.S();
            if (zI || objS2 == aj5Var) {
                objS2 = new fi(x54Var2, 8);
                f95Var.o0(objS2);
            }
            jee.c(kxb.a, (Function1) objS2, f95Var);
            hc4 hc4Var2 = w33.w;
            boolean zBooleanValue = ((Boolean) f95Var.k(hc4Var2)).booleanValue() | vkVar.getScrollCaptureInProgress$ui();
            boolean zG = f95Var.g(vkVar.getView());
            Object objS3 = f95Var.S();
            if (zG || objS3 == aj5Var) {
                objS3 = new j9c(vkVar.getView());
                f95Var.o0(objS3);
            }
            vxe.b(new jy8[]{a07.a.a(this.c), v07.a.a(os9Var), AndroidCompositionLocals_androidKt.d.a(this.f), AndroidCompositionLocals_androidKt.e.a(this.g), AndroidCompositionLocals_androidKt.b.a(vkVar.getContext()), tv5.a.a(set), AndroidCompositionLocals_androidKt.a.a(vkVar.getConfiguration()), zr9.a.a(x54Var2), AndroidCompositionLocals_androidKt.f.a(vkVar.getView()), hc4Var2.a(Boolean.valueOf(zBooleanValue)), w33.t.a(vkVar.getViewConfiguration()), wl5.a.a((j9c) objS3)}, i5e.g(1317454175, new d23(vkVar, this, p03Var), f95Var), f95Var, 56);
        } else {
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new d23(this, vkVar, p03Var, i);
        }
    }

    public final void b() {
        int i = this.u - 1;
        this.u = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            i = 0;
            this.u = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            e23 e23Var = this.w;
            context.unregisterComponentCallbacks(e23Var);
            xl6 xl6Var = this.s;
            if (xl6Var.b == null) {
                xl6Var.a = null;
            }
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(e23Var);
        }
    }

    public final void c() {
        int i = this.u + 1;
        this.u = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            e23 e23Var = this.w;
            context.registerComponentCallbacks(e23Var);
            d(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            xl6 xl6Var = this.s;
            ((jra) xl6Var.c).setValue(Boolean.valueOf(zHasWindowFocus));
            androidx.compose.runtime.MutableState<Object> lr7Var = xl6Var.b;
            mo moVar = this.v;
            if (lr7Var == null) {
                xl6Var.a = moVar;
            }
            if (lr7Var != null) {
                ((jra) lr7Var).setValue(moVar.invoke());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(e23Var);
        }
    }

    public final void d(Configuration configuration) {
        int iUpdateFrom = this.h.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.f.a.entrySet().iterator();
            while (it.hasNext()) {
                xq5 xq5Var = (xq5) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (xq5Var == null || Configuration.needNewResources(iUpdateFrom, xq5Var.b)) {
                    it.remove();
                }
            }
            this.i.setValue(new Configuration(configuration));
            nd9 nd9Var = this.g;
            synchronized (nd9Var) {
                nd9Var.a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.o.setValue(f93.d(this.a.getContext()));
            }
            if (((-1342235264) & iUpdateFrom) != 0) {
                xl6 xl6Var = this.s;
                mo moVar = this.v;
                androidx.compose.runtime.MutableState<Object> lr7Var = xl6Var.b;
                if (lr7Var != null) {
                    ((jra) lr7Var).setValue(moVar.invoke());
                }
            }
        }
    }
}
