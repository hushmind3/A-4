package defpackage;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.camera.camera2.compat.quirk.ExtraCroppingQuirk;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.internal.c;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class z76 implements g7c, xa, t3c, w5, t60, z99 {
    public final /* synthetic */ int a;
    public Object b;

    public z76(Context context) {
        boolean zIsEmpty;
        this.a = 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    public static ik6 w(z76 z76Var, int i) {
        el6 el6Var = (el6) z76Var.b;
        rqa rqaVarD = mce.d();
        Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
        rqa rqaVarF = mce.f(rqaVarD);
        try {
            zk6 zk6Var = (zk6) ((jra) el6Var.f).getValue();
            return el6Var.p.a(i, zk6Var.j, el6Var.d, new ui6(i, zk6Var));
        } finally {
            mce.h(rqaVarD, rqaVarF, function1E);
        }
    }

    public void A(int i, Object obj, eed eedVar) {
        gp0 gp0Var = (gp0) this.b;
        gp0Var.e0(i, 3);
        eedVar.e((ecd) obj, this);
        gp0Var.e0(i, 4);
    }

    @Override // defpackage.t3c, defpackage.p3c
    public boolean a() {
        return false;
    }

    @Override // defpackage.z99
    public void accept(Object obj, Object obj2) {
        enc encVar = new enc(1, (TaskCompletionSource) obj2);
        aoc aocVar = (aoc) ((hnc) obj).h();
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) this.b;
        Parcel parcelE = aocVar.e();
        int i = lnc.a;
        parcelE.writeStrongBinder(encVar);
        lnc.c(parcelE, beginSignInRequest);
        aocVar.f(parcelE, 1);
    }

    @Override // defpackage.p3c
    public long b(iu iuVar, iu iuVar2, iu iuVar3) {
        return ((ft7) this.b).b(iuVar, iuVar2, iuVar3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(mc3 mc3Var) {
        dia diaVar;
        if (mc3Var instanceof dia) {
            diaVar = (dia) mc3Var;
            int i = diaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                diaVar.c = i - Integer.MIN_VALUE;
            } else {
                diaVar = new dia(this, mc3Var);
            }
        } else {
            diaVar = new dia(this, mc3Var);
        }
        Object obj = diaVar.a;
        int i2 = diaVar.c;
        if (i2 == 0) {
            ac5.d(obj);
            throw null;
        }
        if (i2 != 1) {
            in3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ac5.d(obj);
        if (((r80) this.b).a(cia.a, cia.b)) {
            return kxb.a;
        }
        throw null;
    }

    public void d(byte[] bArr) {
        int i = 0;
        while (true) {
            fo5[] fo5VarArr = (fo5[]) this.b;
            if (i >= fo5VarArr.length) {
                return;
            }
            fo5 fo5Var = fo5VarArr[i];
            int i2 = i << 8;
            int i3 = 0;
            while (true) {
                aq5[] aq5VarArr = (aq5[]) fo5Var.a;
                if (i3 < aq5VarArr.length) {
                    aq5 aq5Var = aq5VarArr[i3];
                    short s = (short) (i2 + i3);
                    cn9 cn9Var = (cn9) ((kr9) aq5Var.c).b;
                    byte[] bArr2 = new byte[842];
                    cn9Var.reset();
                    cn9Var.update(bArr, 0, bArr.length);
                    cn9Var.update(new byte[]{(byte) s, (byte) (s >> 8)}, 0, 2);
                    int i4 = 840;
                    cn9Var.o(bArr2, 0, 840);
                    int iC = aq5.C(aq5Var, 0, 256, bArr2, 840);
                    while (iC < 256) {
                        int i5 = i4 % 3;
                        for (int i6 = 0; i6 < i5; i6++) {
                            bArr2[i6] = bArr2[(i4 - i5) + i6];
                        }
                        cn9Var.o(bArr2, i5, 168);
                        i4 = 168 + i5;
                        iC += aq5.C(aq5Var, iC, 256 - iC, bArr2, i4);
                    }
                    i3++;
                }
            }
            i++;
        }
    }

    public Pattern e(String str) {
        Object obj;
        kwd kwdVar = (kwd) this.b;
        synchronized (kwdVar) {
            obj = ((w89) kwdVar.c).get(str);
        }
        Pattern pattern = (Pattern) obj;
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile(str);
        kwd kwdVar2 = (kwd) this.b;
        synchronized (kwdVar2) {
            ((w89) kwdVar2.c).put(str, patternCompile);
        }
        return patternCompile;
    }

    @Override // defpackage.t60
    public tu5 f() {
        fhc fhcVar = new fhc((SecureRandom) this.b);
        return new tu5(19, fhcVar.c(), fhcVar);
    }

    @Override // defpackage.w5
    public boolean g(View view) {
        ft7 ft7Var = (ft7) this.b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) ft7Var.e;
        if (viewPager2.I1) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    @Override // defpackage.g7c
    public int h(View view) {
        return (view.getLeft() - ((e79) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) ((e79) view.getLayoutParams())).leftMargin;
    }

    @Override // defpackage.p3c
    public iu i(long j, iu iuVar, iu iuVar2, iu iuVar3) {
        return ((ft7) this.b).i(j, iuVar, iuVar2, iuVar3);
    }

    @Override // defpackage.g7c
    public int j() {
        return ((d79) this.b).E();
    }

    public void l() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void m(tz9 tz9Var) {
        gi0 gi0Var = (gi0) this.b;
        gi0Var.a = tz9Var;
        Iterator it = ((LinkedList) gi0Var.c).iterator();
        while (it.hasNext()) {
            ((rmc) it.next()).b();
        }
        ((LinkedList) gi0Var.c).clear();
        gi0Var.b = null;
    }

    @Override // defpackage.g7c
    public int n() {
        d79 d79Var = (d79) this.b;
        return d79Var.n - d79Var.F();
    }

    public void o() {
        vp7 vp7Var = (vp7) this.b;
        vp7Var.q = true;
        if (!vp7Var.i.isEmpty()) {
            vp7Var.p();
            return;
        }
        du3 du3Var = vp7Var.n;
        du3Var.getClass();
        du3Var.k();
    }

    public void p(fo5 fo5Var, fo5 fo5Var2) {
        int i;
        aq5[] aq5VarArr = (aq5[]) fo5Var2.a;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            fo5[] fo5VarArr = (fo5[]) this.b;
            if (i3 >= fo5VarArr.length) {
                return;
            }
            aq5 aq5Var = ((aq5[]) fo5Var.a)[i3];
            fo5 fo5Var3 = fo5VarArr[i3];
            int[] iArr = (int[]) aq5Var.d;
            int i4 = ((y67) aq5Var.b).c;
            int[] iArr2 = (int[]) ((aq5[]) fo5Var3.a)[i2].d;
            int[] iArr3 = (int[]) aq5VarArr[i2].d;
            int i5 = i2;
            while (true) {
                i = 256;
                if (i5 >= 256) {
                    break;
                }
                iArr[i5] = gd5.l(((long) iArr2[i5]) * ((long) iArr3[i5]));
                i5++;
            }
            int i6 = 1;
            while (i6 < i4) {
                int[] iArr4 = (int[]) ((aq5[]) fo5Var3.a)[i6].d;
                int[] iArr5 = (int[]) aq5VarArr[i6].d;
                int i7 = i2;
                while (i7 < i) {
                    int i8 = i7;
                    iArr[i8] = gd5.l(((long) iArr4[i7]) * ((long) iArr5[i7])) + iArr[i7];
                    i7 = i8 + 1;
                    i = 256;
                }
                i6++;
                i2 = 0;
                i = 256;
            }
            i3++;
            i2 = 0;
        }
    }

    @Override // defpackage.p3c
    public iu r(long j, iu iuVar, iu iuVar2, iu iuVar3) {
        return ((ft7) this.b).r(j, iuVar, iuVar2, iuVar3);
    }

    @Override // defpackage.g7c
    public View s(int i) {
        return ((d79) this.b).u(i);
    }

    @Override // defpackage.p3c
    public iu t(iu iuVar, iu iuVar2, iu iuVar3) {
        return ((ft7) this.b).t(iuVar, iuVar2, iuVar3);
    }

    public String toString() {
        switch (this.a) {
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((c) this.b).toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.g7c
    public int u(View view) {
        return view.getRight() + ((e79) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) ((e79) view.getLayoutParams())).rightMargin;
    }

    public void v() {
        if (r80.b.getAndSet((r80) this.b, cia.c) == cia.b) {
            throw null;
        }
    }

    public void x() {
        View viewFindViewById;
        View view = (View) this.b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new hs8(viewFindViewById, 10));
    }

    public int y(Context context, a aVar) {
        int i;
        int iC;
        p4f.h(context);
        p4f.h(aVar);
        int iF = aVar.f();
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(iF, -1);
        }
        if (i != -1) {
            return i;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.b;
        synchronized (sparseIntArray2) {
            iC = 0;
            int i2 = 0;
            while (true) {
                try {
                    if (i2 >= sparseIntArray2.size()) {
                        iC = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray2.keyAt(i2);
                    if (iKeyAt > iF && sparseIntArray2.get(iKeyAt) == 0) {
                        break;
                    }
                    i2++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iC == -1) {
                iC = ld5.e.c(context, iF);
            }
            sparseIntArray2.put(iF, iC);
        }
        return iC;
    }

    public void z(int i, Object obj, eed eedVar) {
        gp0 gp0Var = (gp0) this.b;
        ecd ecdVar = (ecd) obj;
        gp0Var.e0(i, 2);
        gp0Var.u0(ecdVar.b(eedVar));
        eedVar.e(ecdVar, this);
    }

    public /* synthetic */ z76(cv5 cv5Var) {
        this.a = 9;
        this.b = (bjd) cv5Var.b;
    }

    public z76(y67 y67Var) {
        this.a = 8;
        int i = y67Var.b;
        int i2 = y67Var.c;
        this.b = new fo5[i];
        for (int i3 = 0; i3 < i; i3++) {
            ((fo5[]) this.b)[i3] = new fo5(y67Var, i2);
        }
    }

    public /* synthetic */ z76(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ z76(fnc fncVar, BeginSignInRequest beginSignInRequest) {
        this.a = 27;
        this.b = beginSignInRequest;
    }

    public z76(float f, float f2, iu iuVar) {
        Object q3cVar;
        this.a = 21;
        int[] iArr = r3c.a;
        if (iuVar != null) {
            q3cVar = new r87(f, f2, iuVar);
        } else {
            q3cVar = new q3c(f, f2);
        }
        this.b = new ft7(q3cVar, 22);
    }

    public z76(gp0 gp0Var) {
        this.a = 29;
        this.b = gp0Var;
        gp0Var.a = this;
    }

    public z76(int i, byte b) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = (ExtraCroppingQuirk) o04.a().b(ExtraCroppingQuirk.class);
                break;
            case 4:
                this.b = new sk7(500L, 4);
                break;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                Object obj = ld5.d;
                this.b = new SparseIntArray();
                break;
            default:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
        }
    }

    public z76(int i) {
        this.a = 12;
        kwd kwdVar = new kwd(14, false);
        kwdVar.b = i;
        kwdVar.c = new w89(kwdVar, by8.e(i, 4, 3, 1), 0);
        this.b = kwdVar;
    }

    public /* synthetic */ z76(char c, int i) {
        this.a = i;
    }

    public z76(xxe xxeVar) {
        this.a = 15;
        xxeVar.getClass();
        this.b = w5d.h(cia.a);
    }
}
