package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeSet;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class zyd implements me3, fgb, sfc, qb5, b41, vb1, com.google.gson.internal.ObjectConstructor<Object>, ub3, sz8, km4, gt4, ib5 {
    public static final zyd a = new zyd();
    public static final d21 b = new d21(4);
    public static final zyd c = new zyd();
    public static final zyd d = new zyd();
    public static final /* synthetic */ zyd e = new zyd();
    public static final /* synthetic */ zyd f = new zyd();
    public static final zyd g = new zyd();
    public static final /* synthetic */ zyd X = new zyd();
    public static final baa Y = new baa(0);
    public static final baa Z = new baa(1);
    public static final baa y1 = new baa(2);
    public static final baa z1 = new baa(3);
    public static final zyd A1 = new zyd();
    public static final zyd B1 = new zyd();
    public static final zyd C1 = new zyd();

    public static ey3 v(String str) {
        Object next;
        hn4 hn4Var = ey3.f;
        x2 x2VarK = x7b.k(hn4Var, hn4Var);
        while (x2VarK.hasNext()) {
            next = x2VarK.next();
            if (((ey3) next).a.equals(str)) {
                return (ey3) next;
            }
        }
        next = null;
        return (ey3) next;
    }

    public static u20 w(String str) {
        Object next;
        hn4 hn4Var = u20.e;
        x2 x2VarK = x7b.k(hn4Var, hn4Var);
        while (x2VarK.hasNext()) {
            next = x2VarK.next();
            if (((u20) next).a.equals(str)) {
                return (u20) next;
            }
        }
        next = null;
        return (u20) next;
    }

    @Override // defpackage.ub3
    public long a(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        int i = ht9.a;
        return jFloatToRawIntBits;
    }

    @Override // defpackage.b41
    public byte[] b(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.vb1
    public tdb d() {
        return tdb.b;
    }

    @Override // defpackage.sfc
    public ofc e(Activity activity, kz3 kz3Var) {
        ox0.i.getClass();
        return new ofc(new mx0((Build.VERSION.SDK_INT >= 30 ? px0.a : e2f.c).f(activity)), kz3Var.g(activity));
    }

    @Override // defpackage.vb1
    public int f() {
        return 1;
    }

    @Override // defpackage.vb1
    public long g() {
        return -1L;
    }

    @Override // defpackage.km4
    public Object h(String str, Provider provider) {
        return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
    }

    @Override // defpackage.fgb
    public Map i(oc9 oc9Var) {
        return wj4.a;
    }

    @Override // defpackage.vb1
    public tb1 k() {
        return tb1.a;
    }

    @Override // defpackage.sfc
    public ofc l(Context context, kz3 kz3Var) {
        Context baseContext = context;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = context;
                break;
            }
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService)) {
                break;
            }
            ContextWrapper contextWrapper = (ContextWrapper) baseContext;
            if (contextWrapper.getBaseContext() == null) {
                break;
            }
            baseContext = contextWrapper.getBaseContext();
            baseContext.getClass();
        }
        if (baseContext instanceof Activity) {
            return e((Activity) baseContext, kz3Var);
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            in3.n("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new ofc(new Rect(0, 0, point.x, point.y), kz3Var.g(context));
    }

    @Override // defpackage.vb1
    public rb1 o() {
        return rb1.a;
    }

    @Override // defpackage.vb1
    public sb1 q() {
        return sb1.a;
    }

    public void r(boolean z, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        f95 f95Var = (f95) composer;
        f95Var.g0(-1732824199);
        int i2 = i | (f95Var.h(z) ? 4 : 2) | 48;
        if (f95Var.V(i2 & 1, (i2 & 19) != 18)) {
            wq5 wq5VarB = r4d.b;
            if (wq5VarB == null) {
                vq5 vq5Var = new vq5("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                int i3 = l3c.a;
                hwa hwaVar = new hwa(gt2.b);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new af8(7.0f, 10.0f));
                arrayList.add(new hf8(5.0f, 5.0f));
                arrayList.add(new hf8(5.0f, -5.0f));
                arrayList.add(we8.c);
                vq5.a(vq5Var, arrayList, hwaVar);
                wq5VarB = vq5Var.b();
                r4d.b = wq5VarB;
            }
            wq5 wq5Var = wq5VarB;
            float f2 = z ? 180.0f : 0.0f;
            dl7 dl7Var = dl7.b;
            hn5.a(wq5Var, null, g87.d(dl7Var, f2), 0L, f95Var, 48, 8);
            modifier2 = dl7Var;
        } else {
            f95Var.Y();
            modifier2 = modifier;
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new ly1(this, z, modifier2, i, 2);
        }
    }

    @Override // defpackage.j18
    public Object construct() {
        return new TreeSet();
    }

    public void u(ik4 ik4Var) {
        ik4Var.a(c0f.class, ppe.a);
        ik4Var.a(s5f.class, wwe.a);
        ik4Var.a(d0f.class, spe.a);
        ik4Var.a(tn1.class, wpe.a);
        ik4Var.a(e0f.class, vpe.a);
        ik4Var.a(f0f.class, ype.a);
        ik4Var.a(hye.class, yle.a);
        ik4Var.a(gye.class, ule.a);
        ik4Var.a(hze.class, loe.a);
        ik4Var.a(u4f.class, wve.a);
        ik4Var.a(fye.class, sle.a);
        ik4Var.a(eye.class, nle.a);
        ik4Var.a(c2f.class, jte.a);
        ik4Var.a(s6f.class, tne.a);
        ik4Var.a(dze.class, coe.a);
        ik4Var.a(aze.class, qne.a);
        ik4Var.a(f2f.class, kte.a);
        ik4Var.a(q4f.class, tve.a);
        ik4Var.a(r4f.class, uve.a);
        ik4Var.a(p4f.class, sve.a);
        ik4Var.a(m0f.class, wqe.a);
        ik4Var.a(m6f.class, dje.a);
        ik4Var.a(n0f.class, zqe.a);
        ik4Var.a(z2f.class, xte.a);
        ik4Var.a(d3f.class, due.a);
        ik4Var.a(b3f.class, bue.a);
        ik4Var.a(a3f.class, zte.a);
        ik4Var.a(n3f.class, xue.a);
        ik4Var.a(o3f.class, yue.a);
        ik4Var.a(q3f.class, cve.a);
        ik4Var.a(p3f.class, ave.a);
        ik4Var.a(i0f.class, uqe.a);
        ik4Var.a(r3f.class, dve.a);
        ik4Var.a(s3f.class, eve.a);
        ik4Var.a(t3f.class, fve.a);
        ik4Var.a(u3f.class, gve.a);
        ik4Var.a(g4f.class, kve.a);
        ik4Var.a(e4f.class, lve.a);
        ik4Var.a(l3f.class, lue.a);
        ik4Var.a(lze.class, zoe.a);
        ik4Var.a(j3f.class, vue.a);
        ik4Var.a(i3f.class, mue.a);
        ik4Var.a(k3f.class, wue.a);
        ik4Var.a(s4f.class, vve.a);
        ik4Var.a(y5f.class, cxe.a);
        ik4Var.a(txe.class, cke.a);
        ik4Var.a(rxe.class, lje.a);
        ik4Var.a(qxe.class, ije.a);
        ik4Var.a(sxe.class, zje.a);
        ik4Var.a(vxe.class, kke.a);
        ik4Var.a(uxe.class, gke.a);
        ik4Var.a(wxe.class, mke.a);
        ik4Var.a(xxe.class, qke.a);
        ik4Var.a(yxe.class, tke.a);
        ik4Var.a(zxe.class, xke.a);
        ik4Var.a(aye.class, zke.a);
        ik4Var.a(kde.class, rie.a);
        ik4Var.a(qde.class, yie.a);
        ik4Var.a(pde.class, uie.a);
        ik4Var.a(jze.class, toe.a);
        ik4Var.a(iye.class, bme.a);
        ik4Var.a(t7e.class, ude.a);
        ik4Var.a(p7e.class, yde.a);
        ik4Var.a(yye.class, lne.a);
        ik4Var.a(z7e.class, bee.a);
        ik4Var.a(pca.class, gee.a);
        ik4Var.a(kae.class, qfe.a);
        ik4Var.a(pia.class, wfe.a);
        ik4Var.a(r8e.class, hee.a);
        ik4Var.a(g8e.class, lee.a);
        ik4Var.a(cbe.class, rge.a);
        ik4Var.a(yae.class, yge.a);
        ik4Var.a(rbe.class, jhe.a);
        ik4Var.a(mbe.class, lhe.a);
        ik4Var.a(jde.class, mie.a);
        ik4Var.a(hde.class, pie.a);
        ik4Var.a(wbe.class, nhe.a);
        ik4Var.a(vbe.class, phe.a);
        ik4Var.a(fce.class, the.a);
        ik4Var.a(bce.class, whe.a);
        ik4Var.a(g6f.class, jwe.a);
        ik4Var.a(z5f.class, dme.a);
        ik4Var.a(d6f.class, sqe.a);
        ik4Var.a(c6f.class, pqe.a);
        ik4Var.a(a6f.class, wne.a);
        ik4Var.a(f6f.class, yve.a);
        ik4Var.a(e6f.class, xve.a);
        ik4Var.a(h6f.class, kwe.a);
        ik4Var.a(b6f.class, ooe.a);
        ik4Var.a(k6f.class, exe.a);
        ik4Var.a(j6f.class, fxe.a);
        ik4Var.a(i6f.class, dxe.a);
        ik4Var.a(w4f.class, mwe.a);
        ik4Var.a(ize.class, qoe.a);
        ik4Var.a(mze.class, bpe.a);
        ik4Var.a(hxe.class, gje.a);
        ik4Var.a(eze.class, eoe.a);
        ik4Var.a(kze.class, woe.a);
        ik4Var.a(zye.class, one.a);
        ik4Var.a(kye.class, ime.a);
        ik4Var.a(lye.class, mme.a);
        ik4Var.a(jye.class, gme.a);
        ik4Var.a(mye.class, pme.a);
        ik4Var.a(h0f.class, nqe.a);
        ik4Var.a(g0f.class, kqe.a);
        ik4Var.a(m7e.class, tde.a);
        ik4Var.a(v5f.class, zwe.a);
        ik4Var.a(x5f.class, bxe.a);
        ik4Var.a(w5f.class, axe.a);
        ik4Var.a(gxe.class, bje.a);
        ik4Var.a(dye.class, lle.a);
        ik4Var.a(cye.class, hle.a);
        ik4Var.a(bye.class, ele.a);
        ik4Var.a(x1f.class, cte.a);
        ik4Var.a(a2f.class, hte.a);
        ik4Var.a(z1f.class, fte.a);
        ik4Var.a(aae.class, jfe.a);
        ik4Var.a(w9e.class, mfe.a);
        ik4Var.a(g2f.class, mte.a);
        ik4Var.a(u2f.class, qte.a);
        ik4Var.a(h2f.class, nte.a);
        ik4Var.a(i2f.class, ote.a);
        ik4Var.a(pae.class, xfe.a);
        ik4Var.a(lae.class, cge.a);
        ik4Var.a(c5f.class, rwe.a);
        ik4Var.a(b5f.class, qwe.a);
        ik4Var.a(t5f.class, xwe.a);
        ik4Var.a(u5f.class, ywe.a);
        ik4Var.a(e3f.class, fue.a);
        ik4Var.a(h3f.class, kue.a);
        ik4Var.a(f3f.class, hue.a);
        ik4Var.a(g3f.class, jue.a);
        ik4Var.a(gze.class, joe.a);
        ik4Var.a(jbe.class, zge.a);
        ik4Var.a(ibe.class, ghe.a);
        ik4Var.a(fze.class, hoe.a);
        ik4Var.a(bze.class, zne.a);
        ik4Var.a(w2f.class, rte.a);
        ik4Var.a(y2f.class, wte.a);
        ik4Var.a(x2f.class, tte.a);
        ik4Var.a(wae.class, fge.a);
        ik4Var.a(cm6.class, ige.a);
        ik4Var.a(k1f.class, dse.a);
        ik4Var.a(m1f.class, fse.a);
        ik4Var.a(n1f.class, gse.a);
        ik4Var.a(d9e.class, zee.a);
        ik4Var.a(c9e.class, afe.a);
        ik4Var.a(f1f.class, yre.a);
        ik4Var.a(g1f.class, ase.a);
        ik4Var.a(h1f.class, bse.a);
        ik4Var.a(w8e.class, oee.a);
        ik4Var.a(s8e.class, tee.a);
        ik4Var.a(p1f.class, ise.a);
        ik4Var.a(q1f.class, jse.a);
        ik4Var.a(r1f.class, kse.a);
        ik4Var.a(s1f.class, wse.a);
        ik4Var.a(t9e.class, dfe.a);
        ik4Var.a(p9e.class, gfe.a);
        ik4Var.a(z4f.class, nwe.a);
        ik4Var.a(y4f.class, owe.a);
        ik4Var.a(nze.class, epe.a);
        ik4Var.a(pze.class, jpe.a);
        ik4Var.a(oze.class, gpe.a);
        ik4Var.a(qze.class, npe.a);
        ik4Var.a(h4f.class, nve.a);
        ik4Var.a(j4f.class, ove.a);
        ik4Var.a(qce.class, fie.a);
        ik4Var.a(pce.class, gie.a);
        ik4Var.a(d5f.class, swe.a);
        ik4Var.a(w3f.class, ive.a);
        ik4Var.a(x3f.class, jve.a);
        ik4Var.a(mce.class, zhe.a);
        ik4Var.a(gce.class, cie.a);
        ik4Var.a(a5f.class, pwe.a);
        ik4Var.a(e1f.class, dre.a);
        ik4Var.a(d1f.class, wre.a);
        ik4Var.a(z0f.class, qre.a);
        ik4Var.a(u0f.class, nre.a);
        ik4Var.a(a1f.class, sre.a);
        ik4Var.a(c1f.class, ure.a);
        ik4Var.a(t0f.class, lre.a);
        ik4Var.a(p0f.class, bre.a);
        ik4Var.a(s0f.class, ire.a);
        ik4Var.a(r0f.class, fre.a);
        ik4Var.a(u1f.class, zse.a);
        ik4Var.a(pye.class, yme.a);
        ik4Var.a(t1f.class, xse.a);
        ik4Var.a(v1f.class, ate.a);
        ik4Var.a(oye.class, vme.a);
        ik4Var.a(xye.class, bne.a);
        ik4Var.a(v4f.class, lwe.a);
        ik4Var.a(k4f.class, pve.a);
        ik4Var.a(r5f.class, vwe.a);
        ik4Var.a(n4f.class, rve.a);
        ik4Var.a(m4f.class, qve.a);
        ik4Var.a(e5f.class, twe.a);
        ik4Var.a(xce.class, jie.a);
        ik4Var.a(tce.class, kie.a);
        ik4Var.a(f5f.class, uwe.a);
        ik4Var.a(nye.class, rme.a);
    }

    @Override // defpackage.gt4
    public void n(Object obj) {
    }

    @Override // defpackage.ib5
    public void p(zc0 zc0Var) {
    }

    @Override // defpackage.ib5
    public void m(float[] fArr, int i) {
    }
}
