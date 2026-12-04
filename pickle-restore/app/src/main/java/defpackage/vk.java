package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.runtime.j;
import com.pickle.client.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.NotImplementedError;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class vk extends ViewGroup implements x98, wh9, yq3, u78, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, j15 {
    public static Class c3;
    public static Method d3;
    public static Method e3;
    public static final tq7 f3 = new tq7();
    public static hh g3;
    public static Method h3;
    public final fk A1;
    public zjb A2;
    public final androidx.compose.runtime.MutableState<Object> B1;
    public final AtomicReference B2;
    public final View C1;
    public xy3 C2;
    public final o15 D1;
    public final j25 D2;
    public kotlin.coroutines.CoroutineContext E1;
    public final androidx.compose.runtime.MutableState<Object> E2;
    public final hm F1;
    public final androidx.compose.runtime.MutableState<Object> F2;
    public final xl6 G1;
    public final vh5 G2;
    public final androidx.compose.runtime.MutableState<Object> H1;
    public final xu5 H2;
    public final xz3 I1;
    public final gl7 I2;
    public final p87 J1;
    public final hq J2;
    public final xq K1;
    public MotionEvent K2;
    public final nv5 L1;
    public long L2;
    public final yg6 M1;
    public final dxb M2;
    public final bq7 N1;
    public final tq7 N2;
    public final s69 O1;
    public float O2;
    public final nba P1;
    public float P2;
    public final bl Q1;
    public final i6 Q2;
    public ql R1;
    public final fk R2;
    public final jj S1;
    public boolean S2;
    public final zm T1;
    public final j T2;
    public final rj0 U1;
    public final mk U2;
    public final tq7 V1;
    public final r51 V2;
    public tq7 W1;
    public boolean W2;
    public boolean X1;
    public boolean X2;
    public boolean Y1;
    public final s0a Y2;
    public final tm7 Z1;
    public View Z2;
    public final androidx.compose.runtime.MutableState<Object> a;
    public final vp a2;
    public final rk a3;
    public long b;
    public final androidx.compose.runtime.MutableState<Object> b2;
    public int b3;
    public final boolean c;
    public final xz3 c2;
    public gt5 d;
    public final pda d2;
    public final ah6 e;
    public final pj e2;
    public yn6 f;
    public boolean f2;
    public zn6 g;
    public final ek g2;
    public final dk h2;
    public final aa8 i2;
    public boolean j2;
    public mr k2;
    public fa3 l2;
    public boolean m2;
    public final gv3 n2;
    public long o2;
    public final int[] p2;
    public final float[] q2;
    public final float[] r2;
    public final float[] s2;
    public long t2;
    public boolean u2;
    public long v2;
    public final androidx.compose.runtime.MutableState<Object> w2;
    public final xz3 x2;
    public qe9 y1;
    public Function1 y2;
    public final o30 z1;
    public bkb z2;

    public vk(Context context, f23 f23Var) {
        ig6 ig6Var;
        super(context);
        this.a = j.f(f23Var);
        this.b = 9205357640488583168L;
        int i = 1;
        this.c = true;
        this.e = f23Var.r;
        this.y1 = ag4.e;
        this.z1 = new o30();
        int i2 = 0;
        this.A1 = new fk(this, i2);
        this.B1 = j.e(x16.a(context), m7f.Z);
        this.D1 = new o15(this, this);
        this.E1 = f23Var.b.j();
        this.F1 = new hm();
        this.G1 = new xl6();
        this.H1 = j.f(Boolean.FALSE);
        this.I1 = lra.b(new mk(this, i2));
        this.J1 = f23Var.t;
        this.K1 = f23Var.q;
        this.L1 = new nv5();
        int i3 = 3;
        yg6 yg6Var = new yg6(3);
        yg6Var.d0(xh9.c);
        yg6Var.a0(getDensity());
        yg6Var.f0(getViewConfiguration());
        yg6Var.e0(new tk(this).e(((o15) getFocusOwner()).e).e(m134getDragAndDropManager().c));
        this.M1 = yg6Var;
        bq7 bq7Var = hw5.a;
        this.N1 = new bq7();
        m135getLayoutNodes();
        this.O1 = new s69(this);
        this.P1 = new nba(getRoot(), new xj4(), m135getLayoutNodes());
        bl blVar = new bl(this);
        this.Q1 = blVar;
        this.R1 = new ql(this, new lk(0, this, kl.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, 0));
        this.S1 = f23Var.j;
        this.T1 = new zm(this);
        this.U1 = new rj0();
        this.V1 = new tq7();
        this.Z1 = new tm7();
        yg6 root = getRoot();
        vp vpVar = new vp();
        vpVar.b = root;
        vpVar.c = new vj5((nu5) root.T1.d);
        vpVar.d = new e96(9, (byte) 0);
        vpVar.e = new lk5();
        this.a2 = vpVar;
        this.b2 = j.f(new Configuration(context.getResources().getConfiguration()));
        this.c2 = lra.b(new mk(this, i));
        this.d2 = new pda(this, getAutofillTree());
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw je3.s("Autofill service could not be located.");
        }
        this.e2 = new pj(new fo5(autofillManager), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.g2 = f23Var.l;
        this.h2 = f23Var.m;
        this.i2 = new aa8(new qk(this, i));
        this.n2 = new gv3(getRoot());
        this.o2 = 9223372034707292159L;
        this.p2 = new int[]{0, 0};
        this.q2 = jc7.a();
        this.r2 = jc7.a();
        this.s2 = jc7.a();
        this.t2 = -1L;
        this.v2 = 9187343241974906880L;
        this.w2 = j.f(null);
        this.x2 = lra.b(new mk(this, i3));
        this.B2 = new AtomicReference(null);
        this.D2 = f23Var.n;
        this.E2 = f23Var.o;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = h15.a;
        ig6 ig6Var2 = ig6.a;
        if (layoutDirection != 0) {
            ig6Var = layoutDirection != 1 ? null : ig6.b;
        } else {
            ig6Var = ig6Var2;
        }
        this.F2 = j.f(ig6Var != null ? ig6Var : ig6Var2);
        this.G2 = f23Var.p;
        int i4 = 2;
        this.H2 = new xu5(isInTouchMode() ? 1 : 2);
        gl7 gl7Var = new gl7();
        new qr7(new co0[16]);
        new qr7(new rre[16]);
        new qr7(new yg6[16]);
        new qr7(new rre[16]);
        this.I2 = gl7Var;
        hq hqVar = new hq();
        new ub6(new mo(hqVar, i));
        this.J2 = hqVar;
        this.M2 = new dxb(7);
        this.N2 = new tq7();
        this.Q2 = new i6(this, i4);
        this.R2 = new fk(this, i);
        this.T2 = new j(context, new qk(this, i2));
        this.U2 = new mk(this, i4);
        this.V2 = new r51();
        addOnAttachStateChangeListener(this.R1);
        setWillNotDraw(false);
        setFocusable(true);
        jl.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        s7c.j(this, blVar);
        setOnDragListener(m134getDragAndDropManager());
        getRoot().d(this);
        cl.a.a(this);
        if (m()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.C1 = view;
            addView(view, -1);
        }
        this.Y2 = Build.VERSION.SDK_INT >= 31 ? new s0a() : null;
        this.a3 = new rk(this);
    }

    public static void f(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof vk) {
                ((vk) childAt).v();
            } else if (childAt instanceof ViewGroup) {
                f((ViewGroup) childAt);
            }
        }
    }

    public static long g(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode == 1073741824) {
            long j = size;
            return j | (j << 32);
        }
        zq9.o();
        return 0L;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.I1.getValue()).booleanValue();
    }

    private final bkb getLegacyTextInputServiceAndroid() {
        bkb bkbVar = this.z2;
        if (bkbVar != null) {
            return bkbVar;
        }
        bkb bkbVar2 = new bkb(getView(), this);
        this.z2 = bkbVar2;
        return bkbVar2;
    }

    private final f23 get_composeViewContext() {
        return (f23) ((jra) this.a).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final jk get_viewTreeOwners() {
        je3.y(((jra) this.w2).getValue());
        return null;
    }

    public static void k(yg6 yg6Var) {
        yg6Var.E();
        qr7 qr7VarA = yg6Var.A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            k((yg6) objArr[i2]);
        }
    }

    public static boolean m() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean n(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !um7.a.a(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        ((jra) this.H1).setValue(Boolean.valueOf(z));
    }

    private void setDensity(jz3 jz3Var) {
        ((jra) this.B1).setValue(jz3Var);
    }

    private void setFontFamilyResolver(k25 k25Var) {
        this.E2.setValue(k25Var);
    }

    private void setLayoutDirection(ig6 ig6Var) {
        ((jra) this.F2).setValue(ig6Var);
    }

    private final void set_composeViewContext(f23 f23Var) {
        ((jra) this.a).setValue(f23Var);
    }

    private final void set_viewTreeOwners(jk jkVar) {
        ((jra) this.w2).setValue(jkVar);
    }

    public final void A() {
        if (this.u2) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.t2) {
            this.t2 = jCurrentAnimationTimeMillis;
            r51 r51Var = this.V2;
            float[] fArr = this.r2;
            r51Var.a(this, fArr);
            lae.b(fArr, this.s2);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.p2;
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.v2 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void B(MotionEvent motionEvent) {
        this.t2 = AnimationUtils.currentAnimationTimeMillis();
        r51 r51Var = this.V2;
        float[] fArr = this.r2;
        r51Var.a(this, fArr);
        lae.b(fArr, this.s2);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jB = jc7.b((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.v2 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean C() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void D(yg6 yg6Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (yg6Var != null) {
            while (yg6Var != null && yg6Var.s() == wg6.a) {
                if (!this.m2) {
                    yg6 yg6VarW = yg6Var.w();
                    if (yg6VarW == null) {
                        break;
                    }
                    long j = ((nu5) yg6VarW.T1.d).d;
                    if (fa3.f(j) && fa3.e(j)) {
                        break;
                    }
                }
                yg6Var = yg6Var.w();
            }
            if (yg6Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long E(long j) {
        A();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.v2 >> 32));
        return jc7.b((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.v2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.s2);
    }

    public final int F(MotionEvent motionEvent) {
        Object obj;
        if (this.W2) {
            this.W2 = false;
            xl6 xl6Var = getComposeViewContext().s;
            ((jra) aec.a).setValue(new mp8(motionEvent.getMetaState()));
        }
        tm7 tm7Var = this.Z1;
        zk7 zk7VarC = tm7Var.c(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        vp vpVar = this.a2;
        if (zk7VarC == null) {
            if (!vpVar.a) {
                ((a67) ((e96) vpVar.d).b).b();
                ((vj5) vpVar.c).c();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) zk7VarC.b;
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = arrayList.get(size);
            if (((gp8) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                break;
            }
            if (i < 0) {
                obj = null;
                break;
            }
            size = i;
        }
        gp8 gp8Var = (gp8) obj;
        if (gp8Var != null) {
            this.b = gp8Var.d;
        }
        int iH = vpVar.h(zk7VarC, this, o(motionEvent));
        zk7VarC.c = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iH & 1) != 0) {
            return iH;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        tm7Var.c.delete(pointerId);
        tm7Var.b.delete(pointerId);
        return iH;
    }

    public final void G(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jR = r((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jR >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jR & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        zk7 zk7VarC = this.Z1.c(this, motionEventObtain);
        zk7VarC.getClass();
        this.a2.h(zk7VarC, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void H(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, mc3 mc3Var) {
        uk ukVar;
        if (mc3Var instanceof uk) {
            ukVar = (uk) mc3Var;
            int i = ukVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ukVar.c = i - Integer.MIN_VALUE;
            } else {
                ukVar = new uk(this, mc3Var);
            }
        } else {
            ukVar = new uk(this, mc3Var);
        }
        Object obj = ukVar.a;
        int i2 = ukVar.c;
        if (i2 == 0) {
            ac5.d(obj);
            qk qkVar = new qk(this, 2);
            ukVar.c = 1;
            if (zye.e(new vt5(qkVar, this.B2, q75Var, (kotlin.coroutines.Continuation<Object>) null, 19), ukVar) == af3.a) {
                return;
            }
        } else {
            if (i2 != 1) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            ac5.d(obj);
        }
        lo3.c();
    }

    public final void I(Configuration configuration) {
        androidx.compose.runtime.MutableState<Object> lr7Var;
        Configuration configuration2 = getConfiguration();
        if (x16.d(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(x16.a(getContext()));
        }
        if ((configuration2.diff(configuration) & (-1342235264)) == 0 || (lr7Var = this.G1.b) == null) {
            return;
        }
        ((jra) lr7Var).setValue(p1c.a(this));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void J() {
        boolean z;
        int i;
        int[] iArr = this.p2;
        getLocationOnScreen(iArr);
        long j = this.o2;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.t2 >= 0) {
            z = false;
        } else {
            this.o2 = (4294967295L & ((long) iArr[1])) | (((long) i4) << 32);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                qr7 qr7VarA = getRoot().A();
                Object[] objArr = qr7VarA.a;
                int i5 = qr7VarA.c;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((yg6) objArr[i6]).U1.p.G0();
                }
                z = true;
            }
        }
        A();
        View rootView = this.Z2;
        if (rootView == null) {
            rootView = getRootView();
            this.Z2 = rootView;
        }
        s69 rectManager = getRectManager();
        long j2 = this.o2;
        long jG = pca.g(this.v2);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.r2;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = (((fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f) ? 1 : 0) << 1) | ((fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f) ? 1 : 0);
        }
        qy6 qy6Var = rectManager.c;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.f = qy6Var.b(j2, jG, fArr, width, height) || rectManager.f;
        this.n2.e(z);
        getRectManager().a();
    }

    public final void K(float f) {
        if (m()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.O2) || f > this.O2) {
                    this.O2 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.P2) || f < this.P2) {
                    this.P2 = f;
                }
            }
        }
    }

    @Override // defpackage.j15
    public final void a(a25 a25Var, a25 a25Var2) {
        i9 i9Var;
        boolean z;
        i9 i9Var2;
        boolean z2;
        if (a25Var != null) {
            a25 a25Var3 = a25Var;
            if (!a25Var3.a.B1) {
                gu5.b("visitAncestors called on an unattached node");
            }
            fl7 fl7Var = a25Var3.a;
            yg6 yg6VarI = m1f.i(a25Var);
            er7 er7Var = null;
            ArrayList arrayList = null;
            while (yg6VarI != null) {
                if ((((fl7) yg6VarI.T1.g).d & 2097152) != 0) {
                    while (fl7Var != null) {
                        if ((fl7Var.c & 2097152) != 0) {
                            fl7 fl7VarE = fl7Var;
                            qr7 qr7Var = null;
                            while (fl7VarE != null) {
                                if (fl7VarE instanceof pt5) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(fl7VarE);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (fl7VarE.c & 2097152) != 0 && (fl7VarE instanceof oy3)) {
                                    int i = 0;
                                    for (fl7 fl7Var2 = ((oy3) fl7VarE).D1; fl7Var2 != null; fl7Var2 = fl7Var2.f) {
                                        if ((fl7Var2.c & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                fl7VarE = fl7Var2;
                                            } else {
                                                if (qr7Var == null) {
                                                    qr7Var = new qr7(new fl7[16]);
                                                }
                                                if (fl7VarE != null) {
                                                    qr7Var.b(fl7VarE);
                                                    fl7VarE = null;
                                                }
                                                qr7Var.b(fl7Var2);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                fl7VarE = m1f.e(qr7Var);
                            }
                        }
                        fl7Var = fl7Var.e;
                    }
                }
                yg6VarI = yg6VarI.w();
                fl7Var = (yg6VarI == null || (i9Var2 = yg6VarI.T1) == null) ? null : (wdb) i9Var2.f;
            }
            if (arrayList == null) {
                return;
            }
            if (a25Var2 != null) {
                if (!a25Var2.a.B1) {
                    gu5.b("visitAncestors called on an unattached node");
                }
                fl7 fl7Var3 = a25Var2.a;
                yg6 yg6VarI2 = m1f.i(a25Var2);
                er7 er7Var2 = null;
                while (yg6VarI2 != null) {
                    if ((((fl7) yg6VarI2.T1.g).d & 2097152) != 0) {
                        while (fl7Var3 != null) {
                            if ((fl7Var3.c & 2097152) != 0) {
                                fl7 fl7VarE2 = fl7Var3;
                                qr7 qr7Var2 = null;
                                while (fl7VarE2 != null) {
                                    if (fl7VarE2 instanceof pt5) {
                                        if (er7Var2 == null) {
                                            er7 er7Var3 = nt9.a;
                                            er7Var2 = new er7();
                                        }
                                        er7Var2.a(fl7VarE2);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (fl7VarE2.c & 2097152) != 0 && (fl7VarE2 instanceof oy3)) {
                                        int i2 = 0;
                                        for (fl7 fl7Var4 = ((oy3) fl7VarE2).D1; fl7Var4 != null; fl7Var4 = fl7Var4.f) {
                                            if ((fl7Var4.c & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    fl7VarE2 = fl7Var4;
                                                } else {
                                                    if (qr7Var2 == null) {
                                                        qr7Var2 = new qr7(new fl7[16]);
                                                    }
                                                    if (fl7VarE2 != null) {
                                                        qr7Var2.b(fl7VarE2);
                                                        fl7VarE2 = null;
                                                    }
                                                    qr7Var2.b(fl7Var4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    fl7VarE2 = m1f.e(qr7Var2);
                                }
                            }
                            fl7Var3 = fl7Var3.e;
                        }
                    }
                    yg6VarI2 = yg6VarI2.w();
                    fl7Var3 = (yg6VarI2 == null || (i9Var = yg6VarI2.T1) == null) ? null : (wdb) i9Var.f;
                }
                er7Var = er7Var2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                pt5 pt5Var = (pt5) arrayList.get(i3);
                if (!(er7Var != null ? er7Var.c(pt5Var) : false)) {
                    pt5Var.n0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        a25 a25Var = ((o15) getFocusOwner()).c;
        if (!a25Var.B1) {
            return;
        }
        if (!a25Var.a.B1) {
            gu5.b("visitSubtreeIf called on an unattached node");
        }
        qr7 qr7Var = new qr7(new fl7[16]);
        fl7 fl7Var = a25Var.a;
        fl7 fl7Var2 = fl7Var.f;
        if (fl7Var2 == null) {
            m1f.b(qr7Var, fl7Var);
        } else {
            qr7Var.b(fl7Var2);
        }
        while (true) {
            int i3 = qr7Var.c;
            if (i3 == 0) {
                return;
            }
            fl7 fl7Var3 = (fl7) qr7Var.l(i3 - 1);
            if ((fl7Var3.d & 1024) != 0) {
                for (fl7 fl7Var4 = fl7Var3; fl7Var4 != null && fl7Var4.B1; fl7Var4 = fl7Var4.f) {
                    if ((fl7Var4.c & 1024) != 0) {
                        fl7 fl7VarE = fl7Var4;
                        qr7 qr7Var2 = null;
                        while (fl7VarE != null) {
                            int i4 = 0;
                            if (fl7VarE instanceof a25) {
                                a25 a25Var2 = (a25) fl7VarE;
                                if (a25Var2.B1 && a25Var2.c1().a) {
                                    super.addFocusables(arrayList, i, i2);
                                    a25 a25Var3 = ((o15) getFocusOwner()).c;
                                    if (a25Var3.B1) {
                                        if (!a25Var3.a.B1) {
                                            gu5.b("visitSubtreeIf called on an unattached node");
                                        }
                                        qr7 qr7Var3 = new qr7(new fl7[16]);
                                        fl7 fl7Var5 = a25Var3.a;
                                        fl7 fl7Var6 = fl7Var5.f;
                                        if (fl7Var6 == null) {
                                            m1f.b(qr7Var3, fl7Var5);
                                        } else {
                                            qr7Var3.b(fl7Var6);
                                        }
                                        while (true) {
                                            int i5 = qr7Var3.c;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            fl7 fl7Var7 = (fl7) qr7Var3.l(i5 - 1);
                                            if ((fl7Var7.d & 1024) != 0) {
                                                for (fl7 fl7Var8 = fl7Var7; fl7Var8 != null && fl7Var8.B1; fl7Var8 = fl7Var8.f) {
                                                    if ((fl7Var8.c & 1024) != 0) {
                                                        fl7 fl7VarE2 = fl7Var8;
                                                        qr7 qr7Var4 = null;
                                                        while (fl7VarE2 != null) {
                                                            if (fl7VarE2 instanceof a25) {
                                                                a25 a25Var4 = (a25) fl7VarE2;
                                                                if (a25Var4.B1) {
                                                                    q15 q15VarC1 = a25Var4.c1();
                                                                    if (a25Var4.B1 && !a25Var4.C1 && q15VarC1.a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((fl7VarE2.c & 1024) != 0 && (fl7VarE2 instanceof oy3)) {
                                                                int i6 = 0;
                                                                for (fl7 fl7Var9 = ((oy3) fl7VarE2).D1; fl7Var9 != null; fl7Var9 = fl7Var9.f) {
                                                                    if ((fl7Var9.c & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            fl7VarE2 = fl7Var9;
                                                                        } else {
                                                                            if (qr7Var4 == null) {
                                                                                qr7Var4 = new qr7(new fl7[16]);
                                                                            }
                                                                            if (fl7VarE2 != null) {
                                                                                qr7Var4.b(fl7VarE2);
                                                                                fl7VarE2 = null;
                                                                            }
                                                                            qr7Var4.b(fl7Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            fl7VarE2 = m1f.e(qr7Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            m1f.b(qr7Var3, fl7Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((fl7VarE.c & 1024) != 0 && (fl7VarE instanceof oy3)) {
                                for (fl7 fl7Var10 = ((oy3) fl7VarE).D1; fl7Var10 != null; fl7Var10 = fl7Var10.f) {
                                    if ((fl7Var10.c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            fl7VarE = fl7Var10;
                                        } else {
                                            if (qr7Var2 == null) {
                                                qr7Var2 = new qr7(new fl7[16]);
                                            }
                                            if (fl7VarE != null) {
                                                qr7Var2.b(fl7VarE);
                                                fl7VarE = null;
                                            }
                                            qr7Var2.b(fl7Var10);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            fl7VarE = m1f.e(qr7Var2);
                        }
                    }
                }
            }
            m1f.b(qr7Var, fl7Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        fba fbaVarY;
        Function1 function1;
        Function1 function2;
        pj pjVar = this.e2;
        if (pjVar != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                yg6 yg6Var = (yg6) pjVar.b.c.b(iKeyAt);
                if (yg6Var != null && (fbaVarY = yg6Var.y()) != null) {
                    dr7 dr7Var = fbaVarY.a;
                    Object objG = dr7Var.g(eba.g);
                    if (objG == null) {
                        objG = null;
                    }
                    v4 v4Var = (v4) objG;
                    if (v4Var != null && (function2 = (Function1) v4Var.b) != null) {
                    }
                    Object objG2 = dr7Var.g(eba.h);
                    v4 v4Var2 = (v4) (objG2 != null ? objG2 : null);
                    if (v4Var2 != null && (function1 = (Function1) v4Var2.b) != null) {
                    }
                }
            }
        }
        pda pdaVar = this.d2;
        if (pdaVar != null) {
            rj0 rj0Var = (rj0) pdaVar.c;
            if (rj0Var.a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (rj0Var.a.get(Integer.valueOf(iKeyAt2)) != null) {
                        aw7.a();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.Q1.m(i, this.b, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.Q1.m(i, this.b, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tq7 tq7Var = this.V1;
        if (!isAttachedToWindow()) {
            k(getRoot());
        }
        s(true);
        xqa.h().m();
        this.X1 = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            p87 p87Var = this.J1;
            yj yjVar = (yj) p87Var.b;
            Canvas canvas2 = yjVar.a;
            yjVar.a = canvas;
            getRoot().j(yjVar, null);
            ((yj) p87Var.b).a = canvas2;
            if (tq7Var.i()) {
                int i = tq7Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((ff5) ((w98) tq7Var.f(i2))).g();
                }
            }
            int i3 = c8c.a;
            tq7Var.d();
            this.X1 = false;
            Trace.endSection();
            tq7 tq7Var2 = this.W1;
            if (tq7Var2 != null) {
                tq7Var.b(tq7Var2);
                tq7Var2.d();
            }
            if (m()) {
                bv.a(this, this.O2);
                View view = this.C1;
                if (view != null) {
                    bv.a(view, this.P2);
                    if (!Float.isNaN(this.P2)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.O2 = Float.NaN;
                this.P2 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v12 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r43) {
        /*
            Method dump skipped, instruction units count: 1992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        boolean z = this.S2;
        fk fkVar = this.R2;
        if (z) {
            removeCallbacks(fkVar);
            fkVar.run();
        }
        if (!n(motionEvent) && isAttachedToWindow()) {
            bl blVar = this.Q1;
            vk vkVar = blVar.d;
            AccessibilityManager accessibilityManager = blVar.g;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    vkVar.s(true);
                    lk5 lk5Var = new lk5();
                    yg6 root = vkVar.getRoot();
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
                    i9 i9Var = root.T1;
                    kz7 kz7Var = (kz7) i9Var.e;
                    df9 df9Var = kz7.b2;
                    ((kz7) i9Var.e).g1(kz7.f2, kz7Var.Y0(jFloatToRawIntBits), lk5Var, 1, true);
                    tq7 tq7Var = lk5Var.a;
                    int i2 = tq7Var.b - 1;
                    while (true) {
                        if (-1 < i2) {
                            Object objF = tq7Var.f(i2);
                            objF.getClass();
                            yg6 yg6VarI = m1f.i((fl7) objF);
                            if (vkVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(yg6VarI) == null) {
                                if (yg6VarI.T1.f(8)) {
                                    int iA = blVar.A(yg6VarI.b);
                                    kba kbaVarA = p7e.a(yg6VarI, false);
                                    if (g0f.g(kbaVarA)) {
                                        if (!kbaVarA.k().a.c(pba.B)) {
                                            i = iA;
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i2--;
                            }
                        }
                        i = Integer.MIN_VALUE;
                        break;
                    }
                    vkVar.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    int i3 = blVar.e;
                    if (i3 != i) {
                        blVar.e = i;
                        bl.E(blVar, i, 128, null, 12);
                        bl.E(blVar, i3, 256, null, 12);
                    }
                } else if (action == 10) {
                    int i4 = blVar.e;
                    if (i4 == Integer.MIN_VALUE) {
                        vkVar.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(motionEvent);
                    } else if (i4 != Integer.MIN_VALUE) {
                        blVar.e = Integer.MIN_VALUE;
                        bl.E(blVar, Integer.MIN_VALUE, 128, null, 12);
                        bl.E(blVar, i4, 256, null, 12);
                    }
                }
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && o(motionEvent)) {
                    if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                        MotionEvent motionEvent2 = this.K2;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.K2 = MotionEvent.obtainNoHistory(motionEvent);
                        this.S2 = true;
                        postDelayed(fkVar, 8L);
                        return false;
                    }
                } else if ((j(motionEvent) & 1) != 0) {
                    return true;
                }
            } else if (p(motionEvent)) {
                if ((j(motionEvent) & 1) != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i = 0;
        if (!isFocused()) {
            return ((o15) getFocusOwner()).f(keyEvent, new nk(i, this, keyEvent));
        }
        xl6 xl6Var = getComposeViewContext().s;
        ((jra) aec.a).setValue(new mp8(keyEvent.getMetaState()));
        return ((o15) getFocusOwner()).f(keyEvent, u33.N1) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0175  */
    /* JADX WARN: Code duplicated, block: B:120:0x0185  */
    /* JADX WARN: Code duplicated, block: B:123:0x018a  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01de  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:159:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:160:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:169:0x0208  */
    /* JADX WARN: Code duplicated, block: B:171:0x020f A[LOOP:13: B:170:0x020d->B:171:0x020f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x0222 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:221:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x01c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x01fb A[SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        bx5 bx5Var;
        fl7 fl7VarE;
        qr7 qr7Var;
        fl7 fl7VarE2;
        qr7 qr7Var2;
        int size;
        int i;
        fl7 fl7Var;
        int i2;
        Function1 function1;
        boolean zBooleanValue;
        int size2;
        i9 i9Var;
        boolean z;
        fl7 fl7VarE3;
        i9 i9Var2;
        if (isFocused()) {
            o15 o15Var = (o15) getFocusOwner();
            if (o15Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                a25 a25VarF = vi1.f(o15Var.c);
                if (a25VarF != null) {
                    if (!a25VarF.a.B1) {
                        gu5.b("visitAncestors called on an unattached node");
                    }
                    fl7 fl7Var2 = a25VarF.a;
                    yg6 yg6VarI = m1f.i(a25VarF);
                    loop0: while (true) {
                        if (yg6VarI == null) {
                            fl7VarE3 = null;
                            break;
                        }
                        if ((((fl7) yg6VarI.T1.g).d & 131072) != 0) {
                            while (fl7Var2 != null) {
                                if ((fl7Var2.c & 131072) != 0) {
                                    qr7 qr7Var3 = null;
                                    fl7VarE3 = fl7Var2;
                                    while (fl7VarE3 != null) {
                                        if (fl7VarE3 instanceof bx5) {
                                            break loop0;
                                        }
                                        if ((fl7VarE3.c & 131072) != 0 && (fl7VarE3 instanceof oy3)) {
                                            int i3 = 0;
                                            for (fl7 fl7Var3 = ((oy3) fl7VarE3).D1; fl7Var3 != null; fl7Var3 = fl7Var3.f) {
                                                if ((fl7Var3.c & 131072) != 0) {
                                                    i3++;
                                                    if (i3 == 1) {
                                                        fl7VarE3 = fl7Var3;
                                                    } else {
                                                        if (qr7Var3 == null) {
                                                            qr7Var3 = new qr7(new fl7[16]);
                                                        }
                                                        if (fl7VarE3 != null) {
                                                            qr7Var3.b(fl7VarE3);
                                                            fl7VarE3 = null;
                                                        }
                                                        qr7Var3.b(fl7Var3);
                                                    }
                                                }
                                            }
                                            if (i3 == 1) {
                                            }
                                        }
                                        fl7VarE3 = m1f.e(qr7Var3);
                                    }
                                }
                                fl7Var2 = fl7Var2.e;
                            }
                        }
                        yg6VarI = yg6VarI.w();
                        fl7Var2 = (yg6VarI == null || (i9Var2 = yg6VarI.T1) == null) ? null : (wdb) i9Var2.f;
                    }
                    bx5Var = (bx5) fl7VarE3;
                } else {
                    bx5Var = null;
                }
                if (bx5Var != null) {
                    if (!bx5Var.a.B1) {
                        gu5.b("visitAncestors called on an unattached node");
                    }
                    fl7 fl7Var4 = bx5Var.a.e;
                    yg6 yg6VarI2 = m1f.i(bx5Var);
                    ArrayList arrayList = null;
                    while (yg6VarI2 != null) {
                        if ((((fl7) yg6VarI2.T1.g).d & 131072) != 0) {
                            while (fl7Var4 != null) {
                                if ((fl7Var4.c & 131072) != 0) {
                                    fl7 fl7VarE4 = fl7Var4;
                                    qr7 qr7Var4 = null;
                                    while (fl7VarE4 != null) {
                                        if (fl7VarE4 instanceof bx5) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(fl7VarE4);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (fl7VarE4.c & 131072) != 0 && (fl7VarE4 instanceof oy3)) {
                                            int i4 = 0;
                                            for (fl7 fl7Var5 = ((oy3) fl7VarE4).D1; fl7Var5 != null; fl7Var5 = fl7Var5.f) {
                                                if ((fl7Var5.c & 131072) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        fl7VarE4 = fl7Var5;
                                                    } else {
                                                        if (qr7Var4 == null) {
                                                            qr7Var4 = new qr7(new fl7[16]);
                                                        }
                                                        if (fl7VarE4 != null) {
                                                            qr7Var4.b(fl7VarE4);
                                                            fl7VarE4 = null;
                                                        }
                                                        qr7Var4.b(fl7Var5);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        fl7VarE4 = m1f.e(qr7Var4);
                                    }
                                }
                                fl7Var4 = fl7Var4.e;
                            }
                        }
                        yg6VarI2 = yg6VarI2.w();
                        fl7Var4 = (yg6VarI2 == null || (i9Var = yg6VarI2.T1) == null) ? null : (wdb) i9Var.f;
                    }
                    if (arrayList == null || (size2 = arrayList.size() - 1) < 0) {
                        fl7VarE = bx5Var.a;
                        qr7Var = null;
                        while (fl7VarE != null) {
                            if (fl7VarE instanceof bx5) {
                                function1 = ((bx5) fl7VarE).C1;
                                if (function1 != null) {
                                    zBooleanValue = ((Boolean) function1.invoke(new ib6(keyEvent))).booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                if (zBooleanValue) {
                                }
                            } else if ((fl7VarE.c & 131072) == 0 && (fl7VarE instanceof oy3)) {
                                int i5 = 0;
                                for (fl7 fl7Var6 = ((oy3) fl7VarE).D1; fl7Var6 != null; fl7Var6 = fl7Var6.f) {
                                    if ((fl7Var6.c & 131072) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            fl7VarE = fl7Var6;
                                        } else {
                                            if (qr7Var == null) {
                                                qr7Var = new qr7(new fl7[16]);
                                            }
                                            if (fl7VarE != null) {
                                                qr7Var.b(fl7VarE);
                                                fl7VarE = null;
                                            }
                                            qr7Var.b(fl7Var6);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            fl7VarE = m1f.e(qr7Var);
                        }
                        fl7VarE2 = bx5Var.a;
                        qr7Var2 = null;
                        while (fl7VarE2 != null) {
                            if (!(fl7VarE2 instanceof bx5) && (fl7VarE2.c & 131072) != 0 && (fl7VarE2 instanceof oy3)) {
                                i2 = 0;
                                for (fl7Var = ((oy3) fl7VarE2).D1; fl7Var != null; fl7Var = fl7Var.f) {
                                    if ((fl7Var.c & 131072) == 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            fl7VarE2 = fl7Var;
                                        } else {
                                            if (qr7Var2 == null) {
                                                qr7Var2 = new qr7(new fl7[16]);
                                            }
                                            if (fl7VarE2 != null) {
                                                qr7Var2.b(fl7VarE2);
                                                fl7VarE2 = null;
                                            }
                                            qr7Var2.b(fl7Var);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            fl7VarE2 = m1f.e(qr7Var2);
                        }
                        if (arrayList != null) {
                            size = arrayList.size();
                            for (i = 0; i < size; i++) {
                                ((bx5) arrayList.get(i)).getClass();
                            }
                        }
                    } else {
                        while (true) {
                            int i6 = size2 - 1;
                            Function1 function2 = ((bx5) arrayList.get(size2)).C1;
                            if (!(function2 != null ? ((Boolean) function2.invoke(new ib6(keyEvent))).booleanValue() : false)) {
                                if (i6 < 0) {
                                    break;
                                }
                                size2 = i6;
                            }
                        }
                        fl7VarE = bx5Var.a;
                        qr7Var = null;
                        while (fl7VarE != null) {
                            if (fl7VarE instanceof bx5) {
                                function1 = ((bx5) fl7VarE).C1;
                                if (function1 != null) {
                                    zBooleanValue = ((Boolean) function1.invoke(new ib6(keyEvent))).booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                if (zBooleanValue) {
                                }
                            } else if ((fl7VarE.c & 131072) == 0) {
                            }
                            fl7VarE = m1f.e(qr7Var);
                        }
                        fl7VarE2 = bx5Var.a;
                        qr7Var2 = null;
                        while (fl7VarE2 != null) {
                            if (!(fl7VarE2 instanceof bx5)) {
                                i2 = 0;
                                while (fl7Var != null) {
                                    if ((fl7Var.c & 131072) == 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            fl7VarE2 = fl7Var;
                                        } else {
                                            if (qr7Var2 == null) {
                                                qr7Var2 = new qr7(new fl7[16]);
                                            }
                                            if (fl7VarE2 != null) {
                                                qr7Var2.b(fl7VarE2);
                                                fl7VarE2 = null;
                                            }
                                            qr7Var2.b(fl7Var);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            fl7VarE2 = m1f.e(qr7Var2);
                        }
                        if (arrayList != null) {
                            size = arrayList.size();
                            while (i < size) {
                                ((bx5) arrayList.get(i)).getClass();
                            }
                        }
                    }
                }
            }
            if (super.dispatchKeyEventPreIme(keyEvent)) {
                return false;
            }
        } else if (super.dispatchKeyEventPreIme(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object gg0Var;
        a25 a25VarH;
        if (this.S2) {
            fk fkVar = this.R2;
            removeCallbacks(fkVar);
            MotionEvent motionEvent2 = this.K2;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.S2 = false;
            } else {
                fkVar.run();
            }
        }
        if (!n(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || p(motionEvent))) {
            int iJ = j(motionEvent);
            if ((iJ & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (gg0Var = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    gg0Var = new gg0(1);
                }
                if (gg0Var.equals(new gg0(1)) && (a25VarH = ((o15) getFocusOwner()).h()) != null) {
                    kz7 kz7VarH = m1f.h(a25VarH);
                    if (!bge.f(kz7VarH).M(kz7VarH, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        ((o15) getFocusOwner()).b(false);
                    }
                }
            }
            if ((iJ & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void e(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        bl blVar = this.Q1;
        if (x16.d(str, blVar.R1)) {
            int iD2 = blVar.P1.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!x16.d(str, blVar.S1) || (iD = blVar.Q1.d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        q69 q69VarA;
        if (view == null || this.n2.b) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !kl.a(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            a25 a25VarF = vi1.f(((o15) getFocusOwner()).c);
            q69VarA = a25VarF != null ? vi1.g(a25VarF) : null;
            if (q69VarA == null) {
                q69VarA = h15.a(view, this);
            }
        } else {
            q69VarA = h15.a(view, this);
        }
        a15 a15VarD = h15.d(i);
        int i2 = a15VarD != null ? a15VarD.a : 6;
        z79 z79Var = new z79();
        if (((o15) getFocusOwner()).g(i2, q69VarA, new pk(z79Var, 0)) == null) {
            return view;
        }
        Object obj = z79Var.a;
        if (obj == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || i2 == 1 || i2 == 2 || qpe.g(vi1.g((a25) obj), h15.a(viewFindNextFocus, this), q69VarA, i2)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final mr getAndroidViewsHandler$ui() {
        if (this.k2 == null) {
            mr mrVar = new mr(getContext());
            this.k2 = mrVar;
            addView(mrVar, -1);
            requestLayout();
        }
        mr mrVar2 = this.k2;
        mrVar2.getClass();
        return mrVar2;
    }

    public mj0 getAutofill() {
        return this.d2;
    }

    public qj0 getAutofillManager() {
        return this.e2;
    }

    public rj0 getAutofillTree() {
        return this.U1;
    }

    public final f23 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.X2;
    }

    public final Configuration getConfiguration() {
        return (Configuration) ((jra) this.b2).getValue();
    }

    public final ql getContentCaptureManager$ui() {
        return this.R1;
    }

    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
        return this.E1;
    }

    public jz3 getDensity() {
        return (jz3) ((jra) this.B1).getValue();
    }

    public q69 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            a25 a25VarF = vi1.f(((o15) getFocusOwner()).c);
            if (a25VarF != null) {
                return vi1.g(a25VarF);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return h15.a(viewFindFocus, this);
        }
        return null;
    }

    public m15 getFocusOwner() {
        return this.D1;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        q69 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (x16.d(((o15) getFocusOwner()).g(6, null, jb.y1), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public k25 getFontFamilyResolver() {
        return (k25) this.E2.getValue();
    }

    public j25 getFontLoader() {
        return this.D2;
    }

    public final yn6 getFrameEndScheduler$ui() {
        return this.f;
    }

    public af5 getGraphicsContext() {
        return this.T1;
    }

    public vh5 getHapticFeedBack() {
        return this.G2;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((qp2) this.n2.f).F() || !this.z1.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public wu5 getInputModeManager() {
        return this.H2;
    }

    public final nv5 getInsetsListener() {
        return this.L1;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.t2;
    }

    @Override // android.view.View, android.view.ViewParent
    public ig6 getLayoutDirection() {
        return (ig6) ((jra) this.F2).getValue();
    }

    public l17 getLocaleList() {
        return (l17) this.c2.getValue();
    }

    public long getMeasureIteration() {
        if (this.n2.b) {
            return 1L;
        }
        gu5.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public gl7 getModifierLocalManager() {
        return this.I2;
    }

    public vk getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public yk8 getPlacementScope() {
        int i = al8.b;
        return new g67(this, 1);
    }

    public cp8 getPointerIconService() {
        return this.a3;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final gt5 m129getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.d;
    }

    public s69 getRectManager() {
        return this.O1;
    }

    public qe9 getRetainedValuesStore() {
        return this.y1;
    }

    public yg6 getRoot() {
        return this.M1;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        s0a s0aVar;
        if (Build.VERSION.SDK_INT < 31 || (s0aVar = this.Y2) == null) {
            return false;
        }
        return ((Boolean) ((jra) s0aVar.a).getValue()).booleanValue();
    }

    public nba getSemanticsOwner() {
        return this.P1;
    }

    public ah6 getSharedDrawScope() {
        return this.e;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? yu.a.a(this) : this.j2;
    }

    public aa8 getSnapshotObserver() {
        return this.i2;
    }

    public cwa getSoftwareKeyboardController() {
        xy3 xy3Var = this.C2;
        if (xy3Var != null) {
            return xy3Var;
        }
        xy3 xy3Var2 = new xy3(getTextInputService());
        this.C2 = xy3Var2;
        return xy3Var2;
    }

    public zjb getTextInputService() {
        zjb zjbVar = this.A2;
        if (zjbVar != null) {
            return zjbVar;
        }
        zjb zjbVar2 = new zjb(getLegacyTextInputServiceAndroid());
        this.A2 = zjbVar2;
        return zjbVar2;
    }

    public nlb getTextToolbar() {
        return this.J2;
    }

    public final vh9 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public v7c getViewConfiguration() {
        return this.K1;
    }

    public final jk getViewTreeOwners() {
        je3.y(this.x2.getValue());
        return null;
    }

    public zdc getWindowInfo() {
        return getComposeViewContext().s;
    }

    public final pj get_autofillManager$ui() {
        return this.e2;
    }

    public final w98 h(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, hz7 hz7Var, df5 df5Var) {
        qr7 qr7Var;
        Reference referencePoll;
        Object obj;
        if (df5Var != null) {
            return new ff5(df5Var, null, this, q75Var, hz7Var);
        }
        do {
            dxb dxbVar = this.M2;
            ReferenceQueue referenceQueue = (ReferenceQueue) dxbVar.c;
            qr7Var = (qr7) dxbVar.b;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                qr7Var.k(referencePoll);
            }
        } while (referencePoll != null);
        do {
            int i = qr7Var.c;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) qr7Var.l(i - 1)).get();
        } while (obj == null);
        w98 w98Var = (w98) obj;
        if (w98Var == null) {
            return new ff5(getGraphicsContext().b(), getGraphicsContext(), this, q75Var, hz7Var);
        }
        ff5 ff5Var = (ff5) w98Var;
        af5 af5Var = ff5Var.b;
        if (af5Var == null) {
            throw je3.s("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!ff5Var.a.s) {
            gu5.a("layer should have been released before reuse");
        }
        ff5Var.a = af5Var.b();
        ff5Var.g = false;
        ff5Var.d = q75Var;
        ff5Var.e = hz7Var;
        ff5Var.E1 = false;
        ff5Var.F1 = false;
        ff5Var.G1 = true;
        jc7.d(ff5Var.X);
        float[] fArr = ff5Var.Y;
        if (fArr != null) {
            jc7.d(fArr);
        }
        ff5Var.C1 = lrb.b;
        ff5Var.H1 = false;
        ff5Var.f = 9223372034707292159L;
        ff5Var.D1 = null;
        ff5Var.B1 = 0;
        return w98Var;
    }

    public final void i(yg6 yg6Var, boolean z) {
        this.n2.k(yg6Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    public final int j(MotionEvent motionEvent) {
        int actionMasked;
        MotionEvent motionEvent2;
        vk vkVar;
        removeCallbacks(this.Q2);
        try {
            B(motionEvent);
            this.u2 = true;
            s(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = this.K2;
                boolean z = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                vp vpVar = this.a2;
                if (motionEvent3 != null) {
                    try {
                        if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                            motionEvent2 = motionEvent3;
                        } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            motionEvent2 = motionEvent3;
                            if (!vpVar.a) {
                                ((a67) ((e96) vpVar.d).b).b();
                                ((vj5) vpVar.c).c();
                            }
                        } else if (motionEvent3.getActionMasked() == 10 || !z) {
                            motionEvent2 = motionEvent3;
                        } else {
                            G(motionEvent3, 10, motionEvent3.getEventTime(), true);
                            motionEvent2 = motionEvent3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    motionEvent2 = motionEvent3;
                }
                boolean z2 = motionEvent.getToolType(0) == 3;
                if (z || !z2 || actionMasked2 == 3 || actionMasked2 == 9 || !o(motionEvent)) {
                    vkVar = this;
                } else {
                    vkVar = this;
                    vkVar.G(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent4 = vkVar.K2;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = vkVar.K2;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    tm7 tm7Var = vkVar.Z1;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            tm7Var.c.delete(pointerId);
                            tm7Var.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = vkVar.K2;
                        float x = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = vkVar.K2;
                        boolean z3 = (x == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = vkVar.K2;
                        boolean z4 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z3 || z4) {
                            if (pointerId >= 0) {
                                tm7Var.c.delete(pointerId);
                                tm7Var.b.delete(pointerId);
                            }
                            vj5 vj5Var = (vj5) vpVar.c;
                            if (vj5Var.d) {
                                vj5Var.d = true;
                            } else {
                                vj5Var.g.a.h();
                            }
                        }
                    }
                }
                vkVar.K2 = MotionEvent.obtainNoHistory(motionEvent);
                int iF = F(motionEvent);
                Trace.endSection();
                vkVar.u2 = false;
                return iF;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            this.u2 = false;
            throw th3;
        }
    }

    public final void l(yg6 yg6Var) {
        this.n2.y(yg6Var, false);
        qr7 qr7VarA = yg6Var.A();
        Object[] objArr = qr7VarA.a;
        int i = qr7VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            l((yg6) objArr[i2]);
        }
    }

    public final boolean o(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        qe9 qe9Var;
        Object obj;
        super.onAttachedToWindow();
        int i = 1;
        setAttached(true);
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(bc5.d());
        }
        this.L1.onViewAttachedToWindow(this);
        int i2 = 0;
        if (g3 == null) {
            hh hhVar = new hh(i);
            g3 = hhVar;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            try {
                if (c3 == null) {
                    c3 = Class.forName("android.os.SystemProperties");
                }
                Method declaredMethod = e3;
                if (declaredMethod == null) {
                    StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                    Class cls = c3;
                    declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    e3 = declaredMethod;
                }
                if (declaredMethod != null) {
                    declaredMethod.invoke(null, hhVar);
                }
            } catch (Throwable unused) {
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        tq7 tq7Var = f3;
        synchronized (tq7Var) {
            tq7Var.a(this);
        }
        if (!this.X2) {
            getComposeViewContext().c();
        }
        this.X2 = false;
        l(getRoot());
        k(getRoot());
        getSnapshotObserver().a.e();
        pda pdaVar = this.d2;
        if (pdaVar != null) {
            nj0 nj0Var = nj0.a;
            nj0Var.getClass();
            ((AutofillManager) pdaVar.d).registerCallback(nj0Var);
        }
        rn6 rn6Var = getComposeViewContext().c;
        q8c q8cVar = getComposeViewContext().e;
        yn6 yn6Var = this.f;
        if (rn6Var == null || q8cVar == null || yn6Var == null) {
            qe9Var = null;
        } else {
            p8c viewModelStore = q8cVar.getViewModelStore();
            n8c n8cVar = new n8c();
            rf3 rf3Var = rf3.b;
            viewModelStore.getClass();
            rf3Var.getClass();
            ft7 ft7Var = new ft7(viewModelStore, n8cVar, rf3Var);
            dq2 dq2VarA = j89.a(ao6.class);
            String strF = dq2VarA.f();
            if (strF == null) {
                in3.n("Local and anonymous classes can not be ViewModels");
                return;
            }
            ao6 ao6Var = (ao6) ft7Var.y(dq2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strF));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            bq7 bq7Var = ao6Var.a;
            Object objB = bq7Var.b(id);
            if (objB == null) {
                objB = new tq7(1);
                bq7Var.i(id, objB);
            }
            tq7 tq7Var2 = (tq7) objB;
            Object[] objArr = tq7Var2.a;
            int i3 = tq7Var2.b;
            while (true) {
                if (i2 >= i3) {
                    obj = null;
                    break;
                }
                obj = objArr[i2];
                if (!((zn6) obj).c) {
                    break;
                } else {
                    i2++;
                }
            }
            zn6 zn6Var = (zn6) obj;
            if (zn6Var == null) {
                zn6Var = new zn6();
                tq7Var2.a(zn6Var);
            }
            zn6Var.c = true;
            this.g = zn6Var;
            qe9Var = zn6Var.b;
        }
        if (qe9Var == null) {
            qe9Var = ag4.e;
        }
        this.y1 = qe9Var;
        Function1 function1 = this.y2;
        if (function1 != null) {
            function1.invoke(getComposeViewContext());
            this.y2 = null;
        }
        an6 lifecycle = getComposeViewContext().c.getLifecycle();
        lifecycle.a(this);
        lifecycle.a(this.R1);
        ((jra) this.H2.a).setValue(new vu5(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            hl.a.b(this);
        }
        pj pjVar = this.e2;
        if (pjVar != null) {
            ((o15) getFocusOwner()).g.a(pjVar);
            getSemanticsOwner().d.a(pjVar);
        }
        ((o15) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        fha fhaVar = (fha) this.B2.get();
        oo ooVar = (oo) (fhaVar != null ? fhaVar.b : null);
        if (ooVar == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        fha fhaVar2 = (fha) ooVar.d.get();
        uu5 uu5Var = (uu5) (fhaVar2 != null ? fhaVar2.b : null);
        return uu5Var != null && (uu5Var.e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        I(configuration);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe  */
    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2;
        int i3;
        int i4;
        fha fhaVar = (fha) this.B2.get();
        oo ooVar = (oo) (fhaVar != null ? fhaVar.b : null);
        if (ooVar != null) {
            fha fhaVar2 = (fha) ooVar.d.get();
            uu5 uu5Var = (uu5) (fhaVar2 != null ? fhaVar2.b : null);
            if (uu5Var == null) {
                return null;
            }
            synchronized (uu5Var.c) {
                if (uu5Var.e) {
                    return null;
                }
                m69 m69VarA = uu5Var.a.a(editorInfo);
                fi fiVar = new fi(uu5Var, 20);
                InputConnection b18Var = Build.VERSION.SDK_INT >= 34 ? new b18(m69VarA, fiVar) : new a18(m69VarA, fiVar);
                uu5Var.d.b(new gbc(b18Var));
                return b18Var;
            }
        }
        bkb legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
        if (!legacyTextInputServiceAndroid.d) {
            return null;
        }
        dr5 dr5Var = legacyTextInputServiceAndroid.h;
        zib zibVar = legacyTextInputServiceAndroid.g;
        int i5 = dr5Var.e;
        boolean z = dr5Var.a;
        if (i5 == 1) {
            i = z ? 6 : 0;
        } else if (i5 == 0) {
            i = 1;
        } else if (i5 == 2) {
            i = 2;
        } else if (i5 == 6) {
            i = 5;
        } else if (i5 == 5) {
            i = 7;
        } else if (i5 == 3) {
            i = 3;
        } else if (i5 == 4) {
            i = 4;
        } else {
            if (i5 != 7) {
                in3.j("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        int i6 = dr5Var.d;
        int i7 = 18;
        if (i6 != 1) {
            if (i6 == 2) {
                editorInfo.inputType = 1;
                i |= Integer.MIN_VALUE;
                editorInfo.imeOptions = i;
            } else if (i6 == 3) {
                editorInfo.inputType = 2;
                i2 = 2;
            } else if (i6 == 4) {
                editorInfo.inputType = 3;
                i2 = 3;
            } else if (i6 == 5) {
                i2 = 17;
                editorInfo.inputType = 17;
            } else if (i6 == 6) {
                i2 = 33;
                editorInfo.inputType = 33;
            } else if (i6 == 7) {
                i2 = 129;
                editorInfo.inputType = 129;
            } else if (i6 == 8) {
                editorInfo.inputType = 18;
                i2 = 18;
            } else {
                if (i6 != 9) {
                    in3.j("Invalid Keyboard Type");
                    return null;
                }
                i2 = 8194;
                editorInfo.inputType = 8194;
            }
            i3 = i2;
            if (!z && (i2 & 1) == 1) {
                i3 |= 131072;
                editorInfo.inputType = i3;
                if (i5 == 1) {
                    editorInfo.imeOptions = 1073741824 | i;
                }
            }
            if ((i3 & 1) == 1) {
                i4 = dr5Var.b;
                if (i4 == 1) {
                    i3 |= 4096;
                    editorInfo.inputType = i3;
                } else if (i4 == 2) {
                    i3 |= 8192;
                    editorInfo.inputType = i3;
                } else if (i4 == 3) {
                    i3 |= 16384;
                    editorInfo.inputType = i3;
                }
                if (dr5Var.c) {
                    editorInfo.inputType = 32768 | i3;
                }
            }
            long j = zibVar.b;
            int i8 = ukb.c;
            editorInfo.initialSelStart = (int) (j >> 32);
            editorInfo.initialSelEnd = (int) (j & 4294967295L);
            s3f.a(editorInfo, zibVar.a.b);
            editorInfo.imeOptions |= 33554432;
            if (ai4.d()) {
                ai4.a().j(editorInfo);
            }
            l69 l69Var = new l69(legacyTextInputServiceAndroid.g, new z76(legacyTextInputServiceAndroid, i7), legacyTextInputServiceAndroid.h.c);
            legacyTextInputServiceAndroid.i.add(new WeakReference(l69Var));
            return l69Var;
        }
        editorInfo.inputType = 1;
        i2 = 1;
        i3 = i2;
        if (!z) {
            i3 |= 131072;
            editorInfo.inputType = i3;
            if (i5 == 1) {
                editorInfo.imeOptions = 1073741824 | i;
            }
        }
        if ((i3 & 1) == 1) {
            i4 = dr5Var.b;
            if (i4 == 1) {
                i3 |= 4096;
                editorInfo.inputType = i3;
            } else if (i4 == 2) {
                i3 |= 8192;
                editorInfo.inputType = i3;
            } else if (i4 == 3) {
                i3 |= 16384;
                editorInfo.inputType = i3;
            }
            if (dr5Var.c) {
                editorInfo.inputType = 32768 | i3;
            }
        }
        long j2 = zibVar.b;
        int i9 = ukb.c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        s3f.a(editorInfo, zibVar.a.b);
        editorInfo.imeOptions |= 33554432;
        if (ai4.d()) {
            ai4.a().j(editorInfo);
        }
        l69 l69Var2 = new l69(legacyTextInputServiceAndroid.g, new z76(legacyTextInputServiceAndroid, i7), legacyTextInputServiceAndroid.h.c);
        legacyTextInputServiceAndroid.i.add(new WeakReference(l69Var2));
        return l69Var2;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        ql qlVar = this.R1;
        qlVar.getClass();
        nl.h(qlVar, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.L1.onViewDetachedFromWindow(this);
        View view = this.C1;
        if (m() && view != null) {
            removeView(view);
        }
        tq7 tq7Var = f3;
        synchronized (tq7Var) {
            tq7Var.j(this);
        }
        getComposeViewContext().b();
        rra rraVar = getSnapshotObserver().a;
        m65 m65Var = rraVar.h;
        if (m65Var != null) {
            m65Var.d();
        }
        rraVar.a();
        an6 lifecycle = getComposeViewContext().c.getLifecycle();
        lifecycle.d(this.R1);
        lifecycle.d(this);
        pda pdaVar = this.d2;
        if (pdaVar != null) {
            nj0 nj0Var = nj0.a;
            nj0Var.getClass();
            ((AutofillManager) pdaVar.d).unregisterCallback(nj0Var);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        zn6 zn6Var = this.g;
        if (zn6Var != null) {
            zn6Var.c = false;
        }
        this.g = null;
        if (Build.VERSION.SDK_INT >= 31) {
            hl.a.a(this);
        }
        pj pjVar = this.e2;
        if (pjVar != null) {
            getSemanticsOwner().d.j(pjVar);
            ((o15) getFocusOwner()).g.j(pjVar);
        }
        s69 rectManager = getRectManager();
        rectManager.f = rectManager.c.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        s69 rectManager2 = getRectManager();
        gk gkVar = rectManager2.h;
        if (gkVar != null) {
            rectManager2.a.removeCallbacks(gkVar);
            rectManager2.h = null;
        }
        ((o15) getFocusOwner()).g.j(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        o15 o15Var = (o15) getFocusOwner();
        ui1.b(o15Var.c, true);
        if (o15Var.h() != null) {
            a25 a25VarH = o15Var.h();
            o15Var.k(null);
            if (a25VarH != null) {
                a25VarH.b1(w15.a, w15.c);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.t2 = 0L;
        J();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        I(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.t2 = 0L;
            this.n2.q(this.U2);
            this.l2 = null;
            J();
            if (this.k2 != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        gv3 gv3Var = this.n2;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                l(getRoot());
            }
            long jG = g(i);
            long jG2 = g(i2);
            long jG3 = aye.g((int) (jG >>> 32), (int) (jG & 4294967295L), (int) (jG2 >>> 32), (int) (4294967295L & jG2));
            fa3 fa3Var = this.l2;
            if (fa3Var == null) {
                this.l2 = new fa3(jG3);
                this.m2 = false;
            } else if (!fa3.b(fa3Var.a, jG3)) {
                this.m2 = true;
            }
            gv3Var.z(jG3);
            gv3Var.s();
            setMeasuredDimension(getRoot().U1.p.a, getRoot().U1.p.b);
            if (this.k2 != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().U1.p.a, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().U1.p.b, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            pj pjVar = this.e2;
            if (pjVar != null) {
                yg6 yg6Var = pjVar.b.a;
                AutofillId autofillId = pjVar.g;
                String str = pjVar.e;
                s69 s69Var = pjVar.d;
                m4f.h(viewStructure, yg6Var, autofillId, str, s69Var);
                Object[] objArr = o18.a;
                tq7 tq7Var = new tq7(2);
                tq7Var.a(yg6Var);
                tq7Var.a(viewStructure);
                while (tq7Var.i()) {
                    Object objK = tq7Var.k(tq7Var.b - 1);
                    objK.getClass();
                    ViewStructure viewStructure2 = (ViewStructure) objK;
                    Object objK2 = tq7Var.k(tq7Var.b - 1);
                    objK2.getClass();
                    rq7 rq7Var = (rq7) ((yg6) objK2).o();
                    int i2 = ((qr7) rq7Var.b).c;
                    for (int i3 = 0; i3 < i2; i3++) {
                        yg6 yg6Var2 = (yg6) rq7Var.get(i3);
                        if (!yg6Var2.e2 && yg6Var2.I() && yg6Var2.J()) {
                            fba fbaVarY = yg6Var2.y();
                            if (fbaVarY != null) {
                                dr7 dr7Var = fbaVarY.a;
                                if (dr7Var.b(eba.g) || dr7Var.b(eba.h) || dr7Var.b(pba.r) || dr7Var.b(pba.s)) {
                                    ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    m4f.h(viewStructureNewChild, yg6Var2, autofillId, str, s69Var);
                                    tq7Var.a(yg6Var2);
                                    tq7Var.a(viewStructureNewChild);
                                } else {
                                    tq7Var.a(yg6Var2);
                                    tq7Var.a(viewStructure2);
                                }
                            } else {
                                tq7Var.a(yg6Var2);
                                tq7Var.a(viewStructure2);
                            }
                        }
                    }
                }
            }
            pda pdaVar = this.d2;
            if (pdaVar != null) {
                rj0 rj0Var = (rj0) pdaVar.c;
                LinkedHashMap linkedHashMap = rj0Var.a;
                LinkedHashMap linkedHashMap2 = rj0Var.a;
                if (linkedHashMap.isEmpty()) {
                    return;
                }
                int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                Iterator it = linkedHashMap2.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        aw7.a();
                        return;
                    }
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId((AutofillId) pdaVar.e, iIntValue);
                    viewStructureNewChild2.setId(iIntValue, ((vk) pdaVar.b).getContext().getPackageName(), null, null);
                    viewStructureNewChild2.setAutofillType(1);
                    throw null;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        bp8 bp8Var;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (bp8Var = ((rk) getPointerIconService()).a) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return bp8Var instanceof po ? PointerIcon.getSystemIcon(context, ((po) bp8Var).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // defpackage.yq3
    public final void onResume(rn6 rn6Var) {
        ph1 ph1VarS;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(bc5.d());
        }
        zn6 zn6Var = this.g;
        if (zn6Var != null) {
            yn6 yn6Var = this.f;
            yn6Var.getClass();
            j87 j87Var = (j87) zn6Var.a.b;
            if (!j87Var.a || j87Var.c) {
                return;
            }
            try {
                ph1VarS = ((zgc) yn6Var).a.s(new mo(zn6Var, 18));
            } catch (CancellationException unused) {
                if (!j87Var.b) {
                    if (j87Var.c) {
                        lq8.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    j87Var.a();
                    j87Var.c = true;
                }
                ph1VarS = null;
            }
            ph1 ph1Var = zn6Var.d;
            if (ph1Var != null) {
                ph1Var.cancel();
            }
            zn6Var.d = ph1VarS;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        ig6 ig6Var;
        if (this.c) {
            int[] iArr = h15.a;
            ig6 ig6Var2 = ig6.a;
            if (i != 0) {
                ig6Var = i != 1 ? null : ig6.b;
            } else {
                ig6Var = ig6Var2;
            }
            if (ig6Var != null) {
                ig6Var2 = ig6Var;
            }
            setLayoutDirection(ig6Var2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        s0a s0aVar;
        if (Build.VERSION.SDK_INT < 31 || (s0aVar = this.Y2) == null) {
            return;
        }
        s0aVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        J();
    }

    @Override // defpackage.yq3
    public final void onStop(rn6 rn6Var) {
        zn6 zn6Var = this.g;
        if (zn6Var != null) {
            j87 j87Var = (j87) zn6Var.a.b;
            if (j87Var.a && !j87Var.c) {
                ph1 ph1Var = zn6Var.d;
                if (ph1Var != null) {
                    ph1Var.cancel();
                }
                zn6Var.d = null;
                return;
            }
            if (j87Var.b) {
                return;
            }
            if (!j87Var.c) {
                lq8.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!j87Var.d.i()) {
                lq8.a("Attempted to start retaining exited values with pending exited values");
            }
            j87Var.c = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        ((jra) this.H2.a).setValue(new vu5(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        ql qlVar = this.R1;
        qlVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (x16.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            nl.b(qlVar, longSparseArray);
        } else {
            qlVar.a.post(new ml(0, qlVar, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zD;
        this.W2 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zD = bc5.d())) {
            return;
        }
        setShowLayoutBounds(zD);
        k(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.K2) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final void q(float[] fArr) {
        A();
        jc7.e(fArr, this.r2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.v2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.v2 & 4294967295L));
        float[] fArr2 = this.q2;
        jc7.d(fArr2);
        jc7.f(fIntBitsToFloat, fIntBitsToFloat2, fArr2);
        float fB = kl.b(0, 0, fArr2, fArr);
        float fB2 = kl.b(0, 1, fArr2, fArr);
        float fB3 = kl.b(0, 2, fArr2, fArr);
        float fB4 = kl.b(0, 3, fArr2, fArr);
        float fB5 = kl.b(1, 0, fArr2, fArr);
        float fB6 = kl.b(1, 1, fArr2, fArr);
        float fB7 = kl.b(1, 2, fArr2, fArr);
        float fB8 = kl.b(1, 3, fArr2, fArr);
        float fB9 = kl.b(2, 0, fArr2, fArr);
        float fB10 = kl.b(2, 1, fArr2, fArr);
        float fB11 = kl.b(2, 2, fArr2, fArr);
        float fB12 = kl.b(2, 3, fArr2, fArr);
        float fB13 = kl.b(3, 0, fArr2, fArr);
        float fB14 = kl.b(3, 1, fArr2, fArr);
        float fB15 = kl.b(3, 2, fArr2, fArr);
        float fB16 = kl.b(3, 3, fArr2, fArr);
        fArr[0] = fB;
        fArr[1] = fB2;
        fArr[2] = fB3;
        fArr[3] = fB4;
        fArr[4] = fB5;
        fArr[5] = fB6;
        fArr[6] = fB7;
        fArr[7] = fB8;
        fArr[8] = fB9;
        fArr[9] = fB10;
        fArr[10] = fB11;
        fArr[11] = fB12;
        fArr[12] = fB13;
        fArr[13] = fB14;
        fArr[14] = fB15;
        fArr[15] = fB16;
    }

    public final long r(long j) {
        A();
        long jB = jc7.b(j, this.r2);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.v2 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.v2 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (!isFocused()) {
            a15 a15VarD = h15.d(i);
            int i2 = a15VarD != null ? a15VarD.a : 7;
            Boolean boolG = ((o15) getFocusOwner()).g(i2, rect != null ? new q69(rect.left, rect.top, rect.right, rect.bottom) : null, new sk(i2, 0));
            Boolean bool = Boolean.TRUE;
            if (!x16.d(boolG, bool)) {
                if (!x16.d(((o15) getFocusOwner()).g(i2, null, new sk(i2, 1)), bool)) {
                    if (hasFocus() && (i2 == 1 || i2 == 2)) {
                        return ((o15) getFocusOwner()).j(i2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(boolean z) {
        mk mkVar;
        gv3 gv3Var = this.n2;
        if (((qp2) gv3Var.f).F() || ((qr7) ((zk7) gv3Var.g).b).c != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    mkVar = this.U2;
                } finally {
                    Trace.endSection();
                }
            } else {
                mkVar = null;
            }
            if (gv3Var.q(mkVar)) {
                requestLayout();
            }
            gv3Var.e(false);
            getRectManager().a();
            if (this.Y1) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.Y1 = false;
            }
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.Q1.X = j;
    }

    public final void setComposeViewContext(f23 f23Var) {
        if (getCoroutineContext() != f23Var.b.j() && !((rq7) getRoot().o()).isEmpty()) {
            gu5.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        rqa rqaVarD = mce.d();
        Function1 function1E = rqaVarD != null ? rqaVarD.e() : null;
        rqa rqaVarF = mce.f(rqaVarD);
        try {
            f23 f23Var2 = get_composeViewContext();
            mce.h(rqaVarD, rqaVarF, function1E);
            if (f23Var != f23Var2) {
                if (isAttachedToWindow()) {
                    f23Var2.b();
                    f23Var.c();
                }
                set_composeViewContext(f23Var);
                setCoroutineContext(f23Var.b.j());
            }
        } catch (Throwable th) {
            mce.h(rqaVarD, rqaVarF, function1E);
            throw th;
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.X2 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        ((jra) this.b2).setValue(configuration);
    }

    public final void setContentCaptureManager$ui(ql qlVar) {
        this.R1 = qlVar;
    }

    public void setCoroutineContext(kotlin.coroutines.CoroutineContext ne3Var) {
        this.E1 = ne3Var;
    }

    public final void setFrameEndScheduler$ui(yn6 yn6Var) {
        this.f = yn6Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.t2 = j;
    }

    public final void setOnReadyForComposition(Function1 function1) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.X2) {
            function1.invoke(getComposeViewContext());
        } else {
            this.y2 = function1;
        }
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m130setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(gt5 gt5Var) {
        this.d = gt5Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.j2 = z;
    }

    public void setUncaughtExceptionHandler(vh9 vh9Var) {
        this.n2.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(yg6 yg6Var, long j) {
        gv3 gv3Var = this.n2;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            gv3Var.r(yg6Var, j);
            if (!((qp2) gv3Var.f).F()) {
                gv3Var.e(false);
                getRectManager().a();
                if (this.Y1) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.Y1 = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean u(int i) {
        if (i != 7 && i != 8) {
            Integer numC = h15.c(i);
            if (numC == null) {
                throw je3.s("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            a25 a25VarH = ((o15) getFocusOwner()).h();
            if (a25VarH == null) {
                in3.j("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numC2 = h15.c(i);
            if (numC2 == null) {
                throw je3.s("Invalid focus direction");
            }
            int iIntValue2 = numC2.intValue();
            x7c x7cVar = m1f.i(a25VarH).C1;
            View interopView = x7cVar != null ? x7cVar.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !kl.a(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return h15.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    public final void v() {
        tq7 tq7Var;
        Object[] objArr;
        if (this.f2) {
            rra rraVar = getSnapshotObserver().a;
            synchronized (rraVar.g) {
                try {
                    qr7 qr7Var = rraVar.f;
                    int i = qr7Var.c;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = qr7Var.a;
                        if (i2 >= i) {
                            break;
                        }
                        qra qraVar = (qra) objArr[i2];
                        qraVar.d();
                        if (!qraVar.f.j()) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = qr7Var.a;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    qr7Var.c = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f2 = false;
        }
        mr mrVar = this.k2;
        if (mrVar != null) {
            f(mrVar);
        }
        pj pjVar = this.e2;
        if (pjVar != null) {
            cq7 cq7Var = pjVar.X;
            if (cq7Var.d == 0 && pjVar.Y) {
                ((AutofillManager) pjVar.a.a).commit();
                pjVar.Y = false;
            }
            if (cq7Var.d != 0) {
                pjVar.Y = true;
            }
        }
        while (this.N2.i() && this.N2.f(0) != null) {
            int i5 = this.N2.b;
            int i6 = 0;
            while (true) {
                tq7Var = this.N2;
                if (i6 < i5) {
                    kotlin.jvm.functions.Function0<Object> b75Var = (kotlin.jvm.functions.Function0<Object>) tq7Var.f(i6);
                    this.N2.n(i6, null);
                    if (b75Var != null) {
                        b75Var.invoke();
                    }
                    i6++;
                }
            }
            tq7Var.l(0, i5);
        }
    }

    public final void w(yg6 yg6Var) {
        bl blVar = this.Q1;
        blVar.L1 = true;
        if (blVar.v()) {
            blVar.w(yg6Var);
        }
        ql qlVar = this.R1;
        qlVar.f = true;
        if (qlVar.e()) {
            qlVar.g.m(kxb.a);
        }
    }

    public final void x(yg6 yg6Var, boolean z, boolean z2, boolean z3) {
        yg6 yg6VarW;
        yg6 yg6VarW2;
        gv3 gv3Var = this.n2;
        if (!z) {
            if (gv3Var.y(yg6Var, z2) && z3) {
                D(yg6Var);
                return;
            }
            return;
        }
        qp2 qp2Var = (qp2) gv3Var.f;
        yg6 yg6Var2 = yg6Var.X;
        ch6 ch6Var = yg6Var.U1;
        if (yg6Var2 == null) {
            gu5.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = ch6Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    d21.g();
                    return;
                }
                if (!ch6Var.e || z2) {
                    ch6Var.e = true;
                    ch6Var.p.J1 = true;
                    if (yg6Var.e2) {
                        return;
                    }
                    if ((x16.d(yg6Var.K(), Boolean.TRUE) || gv3.m(yg6Var)) && ((yg6VarW = yg6Var.w()) == null || !yg6VarW.U1.e)) {
                        qp2Var.o(yg6Var, f26.a);
                    } else if ((yg6Var.J() || gv3.n(yg6Var)) && ((yg6VarW2 = yg6Var.w()) == null || !yg6VarW2.r())) {
                        qp2Var.o(yg6Var, f26.c);
                    }
                    if (gv3Var.c || !z3) {
                        return;
                    }
                    D(yg6Var);
                    return;
                }
                return;
            }
        }
        ((qr7) gv3Var.i).b(new yc7(yg6Var, true, z2));
    }

    public final void y(yg6 yg6Var, boolean z, boolean z2) {
        ch6 ch6Var = yg6Var.U1;
        f26 f26Var = f26.d;
        gv3 gv3Var = this.n2;
        if (!z) {
            gv3Var.getClass();
            int iOrdinal = ch6Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                d21.g();
                return;
            }
            yg6 yg6VarW = yg6Var.w();
            boolean z3 = yg6VarW == null || yg6VarW.J();
            if (!z2) {
                if (yg6Var.r()) {
                    return;
                }
                if (yg6Var.q() && yg6Var.J() == z3 && yg6Var.J() == ch6Var.p.I1) {
                    return;
                }
            }
            ad7 ad7Var = ch6Var.p;
            ad7Var.K1 = true;
            ad7Var.L1 = true;
            if (!yg6Var.e2 && ad7Var.I1 && z3) {
                if ((yg6VarW == null || !yg6VarW.q()) && (yg6VarW == null || !yg6VarW.r())) {
                    ((qp2) gv3Var.f).o(yg6Var, f26Var);
                }
                if (gv3Var.c) {
                    return;
                }
                D(null);
                return;
            }
            return;
        }
        qp2 qp2Var = (qp2) gv3Var.f;
        int iOrdinal2 = ch6Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    d21.g();
                    return;
                }
            }
        }
        if ((ch6Var.e || ch6Var.f) && !z2) {
            return;
        }
        ch6Var.f = true;
        ch6Var.g = true;
        ad7 ad7Var2 = ch6Var.p;
        ad7Var2.K1 = true;
        ad7Var2.L1 = true;
        if (yg6Var.e2) {
            return;
        }
        yg6 yg6VarW2 = yg6Var.w();
        if (x16.d(yg6Var.K(), Boolean.TRUE) && ((yg6VarW2 == null || !yg6VarW2.U1.e) && (yg6VarW2 == null || !yg6VarW2.U1.f))) {
            qp2Var.o(yg6Var, f26.b);
        } else if (yg6Var.J() && ((yg6VarW2 == null || !yg6VarW2.q()) && (yg6VarW2 == null || !yg6VarW2.r()))) {
            qp2Var.o(yg6Var, f26Var);
        }
        if (gv3Var.c) {
            return;
        }
        D(null);
    }

    public final void z() {
        bl blVar = this.Q1;
        blVar.L1 = true;
        Handler handler = blVar.d.getHandler();
        if (blVar.v() && !blVar.W1 && handler != null) {
            blVar.W1 = true;
            handler.post(blVar.Y1);
        }
        ql qlVar = this.R1;
        qlVar.f = true;
        Handler handler2 = qlVar.a.getHandler();
        if (!qlVar.e() || qlVar.z1 || handler2 == null) {
            return;
        }
        qlVar.z1 = true;
        handler2.post(qlVar.A1);
    }

    public jj getAccessibilityManager() {
        return this.S1;
    }

    /* JADX INFO: renamed from: getClipboard, reason: merged with bridge method [inline-methods] */
    public dk m132getClipboard() {
        return this.h2;
    }

    /* JADX INFO: renamed from: getClipboardManager, reason: merged with bridge method [inline-methods] */
    public ek m133getClipboardManager() {
        return this.g2;
    }

    /* JADX INFO: renamed from: getDragAndDropManager, reason: merged with bridge method [inline-methods] */
    public hm m134getDragAndDropManager() {
        return this.F1;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public bq7 m135getLayoutNodes() {
        return this.N1;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @sz3
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m128getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @sz3
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public wh9 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(vh9 vh9Var) {
    }
}
