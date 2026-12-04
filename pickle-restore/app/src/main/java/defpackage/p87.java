package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.WorkSource;
import android.util.Size;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.internal.utils.ImageUtil.CodecFailedException;
import androidx.compose.runtime.j;
import androidx.concurrent.futures.b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.datastore.preferences.protobuf.a;
import androidx.datastore.preferences.protobuf.e;
import androidx.media3.exoplayer.drm.DrmSession.DrmSessionException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.pickle.client.R;
import com.pickle.client.platform.location.RegionLocatorError;
import com.pickle.client.protocol.account.AccountApiRequestError;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import livekit.org.webrtc.audio.JavaAudioDeviceModule;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class p87 implements eg7, v28, ep0, b69, qy4, et4, t81, be0 {
    public static final q95 c = new q95(1);
    public static final fu6 d = new fu6(7);
    public final /* synthetic */ int a;
    public Object b;

    public p87(int i) {
        ai7 ai7Var;
        this.a = i;
        switch (i) {
            case 2:
                this.b = new o5(this);
                break;
            case 8:
                this.b = new qr7(new gb3[16]);
                break;
            case 9:
                this.b = wj4.a;
                break;
            case 10:
                this.b = new yj();
                break;
            default:
                try {
                    ai7Var = (ai7) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ai7Var = c;
                }
                ai7[] ai7VarArr = {q95.b, ai7Var};
                m87 m87Var = new m87();
                m87Var.a = ai7VarArr;
                Charset charset = kx5.a;
                this.b = m87Var;
                break;
        }
    }

    public static ni0 I(ai0 ai0Var) throws ImageCaptureException {
        ni0 ni0Var = ai0Var.a;
        zp5 zp5Var = (zp5) ni0Var.a;
        Rect rect = ni0Var.e;
        try {
            byte[] bArrI = dbd.i(zp5Var, rect, ai0Var.b, ni0Var.f);
            try {
                dp4 dp4Var = new dp4(new qp4(new ByteArrayInputStream(bArrI)));
                Size size = new Size(rect.width(), rect.height());
                Rect rect2 = new Rect(0, 0, rect.width(), rect.height());
                int i = ni0Var.f;
                Matrix matrix = ni0Var.g;
                RectF rectF = mrb.a;
                Matrix matrix2 = new Matrix(matrix);
                matrix2.postTranslate(-rect.left, -rect.top);
                return new ni0(bArrI, dp4Var, 256, size, rect2, i, matrix2, ni0Var.h);
            } catch (IOException e) {
                throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e);
            }
        } catch (ImageUtil$CodecFailedException e2) {
            throw new ImageCaptureException(1, "Failed to encode the image to JPEG.", e2);
        }
    }

    public UUID A() {
        return l41.a;
    }

    public int B() {
        return 1;
    }

    public List C() {
        String string = ((SharedPreferences) this.b).getString("chat.reactions.recent", null);
        if (string == null) {
            return vj4.a;
        }
        List listD0 = d4b.d0(string, new String[]{"\u001f"}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(mc3 mc3Var) throws RegionLocatorError {
        z89 z89Var;
        fu6 fu6Var;
        double d2;
        double d3;
        Address address;
        String str;
        if (mc3Var instanceof z89) {
            z89Var = (z89) mc3Var;
            int i = z89Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                z89Var.f = i - Integer.MIN_VALUE;
            } else {
                z89Var = new z89(this, mc3Var);
            }
        } else {
            z89Var = new z89(this, mc3Var);
        }
        Object objW = z89Var.d;
        int i2 = z89Var.f;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        int i3 = 1;
        Object obj = af3.a;
        if (i2 == 0) {
            ac5.d(objW);
            z89Var.f = 1;
            objW = w(z89Var);
            if (objW != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            ac5.d(objW);
        } else {
            if (i2 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            double d4 = z89Var.c;
            double d5 = z89Var.b;
            fu6Var = z89Var.a;
            ac5.d(objW);
            d3 = d4;
            d2 = d5;
        }
        address = (Address) objW;
        fu6Var.getClass();
        if (address == null) {
            str = "";
        } else {
            for (String str2 : at2.k(address.getLocality(), address.getSubAdminArea(), address.getAdminArea(), address.getCountryName())) {
                if (str2 == null && str2.length() != 0) {
                    str = str2;
                }
            }
            str = "";
        }
        return new z48(d2, d3, str);
        Location location = (Location) objW;
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        fu6 fu6Var2 = d;
        z89Var.a = fu6Var2;
        z89Var.b = latitude;
        z89Var.c = longitude;
        z89Var.f = 2;
        objW = !Geocoder.isPresent() ? null : doe.g(5000L, new p59(new Geocoder((Application) this.b, Locale.getDefault()), location, lc3Var, i3), z89Var);
        if (objW != obj) {
            fu6Var = fu6Var2;
            d2 = latitude;
            d3 = longitude;
            address = (Address) objW;
            fu6Var.getClass();
            if (address == null) {
                str = "";
            } else {
                while (r14.hasNext()) {
                    if (str2 == null) {
                    }
                }
                str = "";
            }
            return new z48(d2, d3, str);
        }
        return obj;
    }

    public void E(ia1 ia1Var) {
        if (ia1Var.b) {
            return;
        }
        uqb uqbVar = (uqb) this.b;
        synchronized (((ArrayList) uqbVar.e)) {
            ((ArrayList) uqbVar.e).remove(ia1Var);
        }
    }

    public void F(long j) {
        xp3 xp3Var = (xp3) this.b;
        hr4 hr4Var = xp3Var.o;
        q4f.f(j >= 0 || j == -9223372036854775807L);
        hr4Var.b = j;
        bsb bsbVar = xp3Var.q;
        bsbVar.getClass();
        bsbVar.d();
        bsbVar.i.c(4, 0, null, 0).b();
    }

    public boolean G(int i, int i2, Bundle bundle) {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r1 != (-1)) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.ni0 H(defpackage.ai0 r11, int r12) {
        /*
            r10 = this;
            ni0 r11 = r11.a
            java.lang.Object r10 = r10.b
            cv5 r10 = (defpackage.cv5) r10
            java.lang.Object r0 = r11.a
            zp5 r0 = (defpackage.zp5) r0
            java.lang.Object r10 = r10.b
            androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk r10 = (androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk) r10
            r1 = 0
            if (r10 != 0) goto L29
            yp5[] r10 = r0.g()
            r10 = r10[r1]
            java.nio.ByteBuffer r10 = r10.b()
            int r0 = r10.capacity()
            byte[] r0 = new byte[r0]
            r10.rewind()
            r10.get(r0)
        L27:
            r2 = r0
            goto L84
        L29:
            yp5[] r10 = r0.g()
            r10 = r10[r1]
            java.nio.ByteBuffer r10 = r10.b()
            int r0 = r10.capacity()
            byte[] r2 = new byte[r0]
            r10.rewind()
            r10.get(r2)
            r3 = 2
            r4 = r3
        L41:
            int r5 = r4 + 4
            r6 = -1
            if (r5 > r0) goto L68
            r5 = r2[r4]
            if (r5 == r6) goto L4b
            goto L68
        L4b:
            if (r5 != r6) goto L56
            int r5 = r4 + 1
            r5 = r2[r5]
            r6 = -38
            if (r5 != r6) goto L56
            goto L7b
        L56:
            int r5 = r4 + 2
            r5 = r2[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 << 8
            int r6 = r4 + 3
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r5 = r5 | r6
            int r5 = r5 + r3
            int r4 = r4 + r5
            goto L41
        L68:
            int r1 = r3 + 1
            if (r1 <= r0) goto L6e
            r1 = r6
            goto L79
        L6e:
            r4 = r2[r3]
            if (r4 != r6) goto L9a
            r4 = r2[r1]
            r5 = -40
            if (r4 != r5) goto L9a
            r1 = r3
        L79:
            if (r1 == r6) goto L84
        L7b:
            int r10 = r10.limit()
            byte[] r0 = java.util.Arrays.copyOfRange(r2, r1, r10)
            goto L27
        L84:
            dp4 r3 = r11.b
            java.util.Objects.requireNonNull(r3)
            android.util.Size r5 = r11.d
            android.graphics.Rect r6 = r11.e
            int r7 = r11.f
            android.graphics.Matrix r8 = r11.g
            vb1 r9 = r11.h
            ni0 r1 = new ni0
            r4 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
        L9a:
            r4 = r12
            r3 = r1
            r12 = r4
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p87.H(ai0, int):ni0");
    }

    public void K() {
        qr7 qr7Var = (qr7) this.b;
        lw5 lw5VarH = h6f.h(0, qr7Var.c);
        int i = lw5VarH.a;
        int i2 = lw5VarH.b;
        if (i <= i2) {
            while (true) {
                ((gb3) qr7Var.a[i]).b.resumeWith(kxb.a);
                if (i == i2) {
                    break;
                } else {
                    i++;
                }
            }
        }
        qr7Var.h();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public Object L(String str, String str2, mc3 mc3Var) throws AccountApiRequestError {
        vw5 vw5Var;
        Map mapD;
        v96 v96Var;
        Boolean boolF;
        e6 e6Var = (e6) this.b;
        if (mc3Var instanceof vw5) {
            vw5Var = (vw5) mc3Var;
            int i = vw5Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vw5Var.c = i - Integer.MIN_VALUE;
            } else {
                vw5Var = new vw5(this, mc3Var);
            }
        } else {
            vw5Var = new vw5(this, mc3Var);
        }
        vw5 vw5Var2 = vw5Var;
        Object objE = vw5Var2.a;
        int i2 = vw5Var2.c;
        try {
            if (i2 == 0) {
                ac5.d(objE);
                List list = e6.e;
                HttpUrl httpUrlG = e6Var.g("api/integrations/" + str + "/api-key", wj4.a);
                Map mapSingletonMap = Collections.singletonMap("api_key", new u96(str2));
                mapSingletonMap.getClass();
                e6Var.getClass();
                byte[] bArrA = e6.a(mapSingletonMap);
                vw5Var2.c = 1;
                objE = e6.e(e6Var, "POST", httpUrlG, bArrA, null, vw5Var2, 8);
                Object obj = af3.a;
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(objE);
            }
            byte[] bArr = (byte[]) objE;
            v96.Companion.getClass();
            v96 v96VarC = q96.c(bArr);
            if (v96VarC == null || (mapD = v96VarC.d()) == null || (v96Var = (v96) mapD.get("connected")) == null || (boolF = v96Var.f()) == null) {
                throw new AccountApiRequestError("invalid_response", null);
            }
            return boolF;
        } catch (AccountApiRequestError e) {
            Integer num = e.b;
            if (num == null || num.intValue() != 400) {
                throw e;
            }
            return Boolean.FALSE;
        }
    }

    public void M() {
        cp5 cp5Var = (cp5) this.b;
        synchronized (cp5Var.s) {
            try {
                Integer num = (Integer) cp5Var.s.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != cp5Var.H()) {
                    cp5Var.L();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void N(int i, Object obj, ut9 ut9Var) {
        e eVar = (e) this.b;
        eVar.B(i, 3);
        ut9Var.i((a) obj, eVar.a);
        eVar.B(i, 4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.qy4
    public Object a(d1a d1aVar, float f, kotlin.coroutines.Continuation<Object> lc3Var) {
        mn3 mn3Var;
        w79 w79Var;
        if (lc3Var instanceof mn3) {
            mn3Var = (mn3) lc3Var;
            int i = mn3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                mn3Var.d = i - Integer.MIN_VALUE;
            } else {
                mn3Var = new mn3(this, (mc3) lc3Var);
            }
        } else {
            mn3Var = new mn3(this, (mc3) lc3Var);
        }
        Object obj = mn3Var.b;
        int i2 = mn3Var.d;
        if (i2 == 0) {
            ac5.d(obj);
            if (Math.abs(f) <= 1.0f) {
                return new Float(f);
            }
            ln3 ln3Var = new ln3(new e96((jz3) ((kotlin.jvm.functions.Function0<Object>) this.b).invoke()));
            w79 w79Var2 = new w79();
            w79Var2.a = f;
            w79 w79Var3 = new w79();
            cu cuVarA = gpc.a(0.0f, f, 28);
            n44 n44Var = o0a.b;
            ln lnVar = new ln(cuVarA, ln3Var, w79Var2, w79Var3, d1aVar, (kotlin.coroutines.Continuation<Object>) null, 15);
            mn3Var.a = w79Var2;
            mn3Var.d = 1;
            Object objG = qce.g(n44Var, lnVar, mn3Var);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
            }
            w79Var = w79Var2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            w79Var = mn3Var.a;
            ac5.d(obj);
        }
        return new Float(w79Var.a);
    }

    @Override // defpackage.ep0
    public void b(ConnectionResult connectionResult) {
        boolean z = connectionResult.b == 0;
        com.google.android.gms.common.internal.a aVar = (com.google.android.gms.common.internal.a) this.b;
        if (z) {
            aVar.g(null, aVar.x);
            return;
        }
        sac sacVar = aVar.o;
        if (sacVar != null) {
            ((od5) sacVar.b).d(connectionResult);
        }
    }

    @Override // defpackage.b69
    public void c(String str) {
        str.getClass();
        ArrayList arrayList = new ArrayList(C());
        arrayList.remove(str);
        arrayList.add(0, str);
        ((SharedPreferences) this.b).edit().putString("chat.reactions.recent", zs2.P(zs2.g0(arrayList, 14), "\u001f", null, null, null, 62)).apply();
    }

    @Override // defpackage.eg7
    public boolean d(gg7 gg7Var, MenuItem menuItem) {
        xa xaVar = ((ActionMenuView) this.b).Q1;
        return xaVar != null && ((Toolbar) ((z76) xaVar).b).X1.a();
    }

    @Override // defpackage.t81
    public Object e(b bVar) {
        h85 h85Var = (h85) this.b;
        u4f.e("The result can only set once!", h85Var.b == null);
        h85Var.b = bVar;
        return "FutureChain[" + h85Var + "]";
    }

    @Override // defpackage.et4
    public Object f() {
        n03 n03Var = (n03) this.b;
        return new hm4((fc5) n03Var.a, (fc5) n03Var.b, (fc5) n03Var.c, (fc5) n03Var.d, (vl4) n03Var.e, (vl4) n03Var.f, (qp2) n03Var.g);
    }

    @Override // defpackage.be0
    public void g() {
        ((JavaAudioDeviceModule) this.b).b();
    }

    public void k(CancellationException cancellationException) {
        qr7 qr7Var = (qr7) this.b;
        int i = qr7Var.c;
        nh1[] nh1VarArr = new nh1[i];
        for (int i2 = 0; i2 < i; i2++) {
            nh1VarArr[i2] = ((gb3) qr7Var.a[i2]).b;
        }
        for (int i3 = 0; i3 < i; i3++) {
            nh1VarArr[i3].n(cancellationException);
        }
        if (qr7Var.c == 0) {
            return;
        }
        ju5.c("uncancelled requests present");
    }

    public n5 l(int i) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object m(String str, String str2, mc3 mc3Var) {
        tw5 tw5Var;
        if (mc3Var instanceof tw5) {
            tw5Var = (tw5) mc3Var;
            int i = tw5Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tw5Var.c = i - Integer.MIN_VALUE;
            } else {
                tw5Var = new tw5(this, mc3Var);
            }
        } else {
            tw5Var = new tw5(this, mc3Var);
        }
        tw5 tw5Var2 = tw5Var;
        Object obj = tw5Var2.a;
        int i2 = tw5Var2.c;
        if (i2 == 0) {
            ac5.d(obj);
            e6 e6Var = (e6) this.b;
            String strJ = ig0.j("api/integrations/", str, "/", str2);
            List list = e6.e;
            HttpUrl httpUrlG = e6Var.g(strJ, wj4.a);
            tw5Var2.c = 1;
            Serializable serializableE = e6.e(e6Var, "DELETE", httpUrlG, null, null, tw5Var2, 12);
            af3 af3Var = af3.a;
            if (serializableE == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kxb.a;
    }

    @Override // defpackage.v28
    public efc n(View view, efc efcVar) {
        boolean z;
        efc efcVarB;
        sec necVar;
        boolean z2;
        boolean z3 = true;
        switch (this.a) {
            case 5:
                int iD = efcVar.d();
                ax axVar = (ax) this.b;
                Context context = axVar.y1;
                int iD2 = efcVar.d();
                ActionBarContextView actionBarContextView = axVar.I1;
                if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
                    z = false;
                } else {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) axVar.I1.getLayoutParams();
                    if (axVar.I1.isShown()) {
                        if (axVar.p2 == null) {
                            axVar.p2 = new Rect();
                            axVar.q2 = new Rect();
                        }
                        Rect rect = axVar.p2;
                        Rect rect2 = axVar.q2;
                        rect.set(efcVar.b(), efcVar.d(), efcVar.c(), efcVar.a());
                        l9c.a(axVar.N1, rect, rect2);
                        int i = rect.top;
                        int i2 = rect.left;
                        int i3 = rect.right;
                        ViewGroup viewGroup = axVar.N1;
                        WeakHashMap weakHashMap = s7c.a;
                        efc efcVarA = m7c.a(viewGroup);
                        int iB = efcVarA == null ? 0 : efcVarA.b();
                        int iC = efcVarA == null ? 0 : efcVarA.c();
                        if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                            z2 = false;
                        } else {
                            marginLayoutParams.topMargin = i;
                            marginLayoutParams.leftMargin = i2;
                            marginLayoutParams.rightMargin = i3;
                            z2 = true;
                        }
                        if (i <= 0 || axVar.P1 != null) {
                            View view2 = axVar.P1;
                            if (view2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                int i4 = marginLayoutParams2.height;
                                int i5 = marginLayoutParams.topMargin;
                                if (i4 != i5 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                                    marginLayoutParams2.height = i5;
                                    marginLayoutParams2.leftMargin = iB;
                                    marginLayoutParams2.rightMargin = iC;
                                    axVar.P1.setLayoutParams(marginLayoutParams2);
                                }
                            }
                        } else {
                            View view3 = new View(context);
                            axVar.P1 = view3;
                            view3.setVisibility(8);
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                            layoutParams.leftMargin = iB;
                            layoutParams.rightMargin = iC;
                            axVar.N1.addView(axVar.P1, -1, layoutParams);
                        }
                        View view4 = axVar.P1;
                        z3 = view4 != null;
                        if (z3 && view4.getVisibility() != 0) {
                            View view5 = axVar.P1;
                            view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                        }
                        if (!axVar.U1 && z3) {
                            iD2 = 0;
                        }
                        z = z3;
                        z3 = z2;
                    } else if (marginLayoutParams.topMargin != 0) {
                        marginLayoutParams.topMargin = 0;
                        z = false;
                    } else {
                        z3 = false;
                        z = false;
                    }
                    if (z3) {
                        axVar.I1.setLayoutParams(marginLayoutParams);
                    }
                }
                View view6 = axVar.P1;
                if (view6 != null) {
                    view6.setVisibility(z ? 0 : 8);
                }
                if (iD != iD2) {
                    int iB2 = efcVar.b();
                    int iC2 = efcVar.c();
                    int iA = efcVar.a();
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 36) {
                        necVar = new rec(efcVar);
                    } else if (i6 >= 35) {
                        necVar = new qec(efcVar);
                    } else if (i6 >= 34) {
                        necVar = new pec(efcVar);
                    } else if (i6 >= 31) {
                        necVar = new oec(efcVar);
                    } else {
                        necVar = i6 >= 30 ? new nec(efcVar) : new mec(efcVar);
                    }
                    necVar.h(jv5.c(iB2, iD2, iC2, iA));
                    efcVarB = necVar.b();
                } else {
                    efcVarB = efcVar;
                }
                return s7c.f(view, efcVarB);
            default:
                bfc bfcVar = efcVar.a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.b;
                if (!Objects.equals(coordinatorLayout.E1, efcVar)) {
                    coordinatorLayout.E1 = efcVar;
                    boolean z4 = efcVar.d() > 0;
                    coordinatorLayout.F1 = z4;
                    coordinatorLayout.setWillNotDraw(!z4 && coordinatorLayout.getBackground() == null);
                    if (!bfcVar.s()) {
                        int childCount = coordinatorLayout.getChildCount();
                        for (int i7 = 0; i7 < childCount; i7++) {
                            View childAt = coordinatorLayout.getChildAt(i7);
                            WeakHashMap weakHashMap2 = s7c.a;
                            if (!childAt.getFitsSystemWindows() || ((od3) childAt.getLayoutParams()).a == null || !bfcVar.s()) {
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                return efcVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object o(String str, mc3 mc3Var) {
        uw5 uw5Var;
        if (mc3Var instanceof uw5) {
            uw5Var = (uw5) mc3Var;
            int i = uw5Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                uw5Var.c = i - Integer.MIN_VALUE;
            } else {
                uw5Var = new uw5(this, mc3Var);
            }
        } else {
            uw5Var = new uw5(this, mc3Var);
        }
        uw5 uw5Var2 = uw5Var;
        Object obj = uw5Var2.a;
        int i2 = uw5Var2.c;
        if (i2 == 0) {
            ac5.d(obj);
            e6 e6Var = (e6) this.b;
            String strI = ig0.i("api/connections/", str);
            List list = e6.e;
            HttpUrl httpUrlG = e6Var.g(strI, wj4.a);
            uw5Var2.c = 1;
            Serializable serializableE = e6.e(e6Var, "DELETE", httpUrlG, null, null, uw5Var2, 12);
            af3 af3Var = af3.a;
            if (serializableE == af3Var) {
                return af3Var;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ac5.d(obj);
        }
        return kxb.a;
    }

    @Override // defpackage.b69
    public Object p() {
        ArrayList arrayList = new ArrayList(C());
        for (String str : le2.a) {
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        return zs2.g0(arrayList, 7);
    }

    public void q(byte b) {
        ((Parcel) this.b).writeByte(b);
    }

    public void r(float f) {
        ((Parcel) this.b).writeFloat(f);
    }

    public void s(long j) {
        long jB = olb.b(j);
        byte b = 0;
        if (!plb.a(jB, 0L)) {
            if (plb.a(jB, 4294967296L)) {
                b = 1;
            } else if (plb.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        q(b);
        if (plb.a(olb.b(j), 0L)) {
            return;
        }
        r(olb.c(j));
    }

    @Override // defpackage.be0
    public void stop() {
        ((JavaAudioDeviceModule) this.b).c();
    }

    @Override // defpackage.eg7
    public void t(gg7 gg7Var) {
        e96 e96Var = ((ActionMenuView) this.b).L1;
        if (e96Var != null) {
            e96Var.t(gg7Var);
        }
    }

    public void u(long j) {
        long j2 = 63 & j;
        if (Long.compareUnsigned(j2, 16L) >= 0) {
            j = (j & (-64)) | (j2 - 1);
        }
        ((Parcel) this.b).writeLong(j);
    }

    public n5 v(int i) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public Object w(mc3 mc3Var) throws RegionLocatorError {
        y89 y89Var;
        CancellationTokenSource cancellationTokenSource;
        Application application = (Application) this.b;
        if (mc3Var instanceof y89) {
            y89Var = (y89) mc3Var;
            int i = y89Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                y89Var.d = i - Integer.MIN_VALUE;
            } else {
                y89Var = new y89(this, mc3Var);
            }
        } else {
            y89Var = new y89(this, mc3Var);
        }
        Object objG = y89Var.b;
        int i2 = y89Var.d;
        if (i2 == 0) {
            ac5.d(objG);
            boolean z = nd0.a(application, "android.permission.ACCESS_FINE_LOCATION") == 0;
            boolean z2 = nd0.a(application, "android.permission.ACCESS_COARSE_LOCATION") == 0;
            if (!z && !z2) {
                throw new RegionLocatorError();
            }
            int i3 = m27.a;
            ou4 ou4Var = new ou4(application, null, ou4.r, uu.h, jd5.c);
            int i4 = z ? 100 : 102;
            d1f.e(i4);
            CurrentLocationRequest currentLocationRequest = new CurrentLocationRequest(10000L, 0, i4, 20000L, false, 0, new WorkSource(null), null);
            CancellationTokenSource cancellationTokenSource2 = new CancellationTokenSource();
            v09 v09Var = new v09(ou4Var, currentLocationRequest, cancellationTokenSource2, (kotlin.coroutines.Continuation<Object>) null, 5);
            y89Var.a = cancellationTokenSource2;
            y89Var.d = 1;
            objG = doe.g(20000L, v09Var, y89Var);
            af3 af3Var = af3.a;
            if (objG == af3Var) {
                return af3Var;
            }
            cancellationTokenSource = cancellationTokenSource2;
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cancellationTokenSource = y89Var.a;
            ac5.d(objG);
        }
        Location location = (Location) objG;
        if (location != null) {
            return location;
        }
        cancellationTokenSource.cancel();
        throw new RegionLocatorError();
    }

    public k65 x() {
        return null;
    }

    public DrmSession$DrmSessionException y() {
        return (DrmSession$DrmSessionException) this.b;
    }

    public r0b z() {
        ai4 ai4VarA = ai4.a();
        if (ai4VarA.c() == 1) {
            return new kr5(true);
        }
        androidx.compose.runtime.MutableState<Object> lr7VarF = j.f(Boolean.FALSE);
        ai4VarA.i(new mq3(0, lr7VarF, this));
        return lr7VarF;
    }

    public void J(xa4 xa4Var) {
    }

    public void i(xa4 xa4Var) {
    }

    public /* synthetic */ p87(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public p87(com.google.android.gms.common.internal.a aVar) {
        this.a = 7;
        Objects.requireNonNull(aVar);
        this.b = aVar;
    }

    public p87(e6 e6Var) {
        this.a = 28;
        e6Var.getClass();
        this.b = e6Var;
    }

    public p87(e eVar) {
        this.a = 12;
        Charset charset = mx5.a;
        this.b = eVar;
        eVar.a = this;
    }

    public p87(c29 c29Var) {
        this.a = 26;
        this.b = new cv5(c29Var);
    }

    public /* synthetic */ p87(int i, boolean z) {
        this.a = i;
    }

    public p87(Context context) {
        this.a = 11;
        this.b = context.getApplicationContext().getSharedPreferences("chat.reactions", 0);
    }

    public void j(int i, n5 n5Var, String str, Bundle bundle) {
    }
}
