package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bl extends y4 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final aq7 b2;
    public n5 A1;
    public n5 B1;
    public boolean C1;
    public final bq7 D1;
    public final bq7 E1;
    public final fxa F1;
    public final fxa G1;
    public int H1;
    public Integer I1;
    public final c40 J1;
    public final r11 K1;
    public boolean L1;
    public xk M1;
    public bq7 N1;
    public final cq7 O1;
    public final zp7 P1;
    public final zp7 Q1;
    public final String R1;
    public final String S1;
    public final tz9 T1;
    public final bq7 U1;
    public lba V1;
    public boolean W1;
    public long X;
    public final zp7 X1;
    public List Y;
    public final b2 Y1;
    public final wk Z;
    public final ArrayList Z1;
    public final al a2;
    public final vk d;
    public int e = Integer.MIN_VALUE;
    public final al f = new al(this, 0);
    public final AccessibilityManager g;
    public int y1;
    public int z1;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        aq7 aq7Var = ew5.a;
        aq7 aq7Var2 = new aq7(32);
        int i = aq7Var2.b;
        if (i < 0) {
            lo3.g("");
            return;
        }
        int i2 = i + 32;
        aq7Var2.b(i2);
        int[] iArr2 = aq7Var2.a;
        int i3 = aq7Var2.b;
        if (i != i3) {
            g40.q(i2, i, i3, iArr2, iArr2);
        }
        g40.t(i, 0, 12, iArr, iArr2);
        aq7Var2.b += 32;
        b2 = aq7Var2;
    }

    public bl(vk vkVar) {
        this.d = vkVar;
        Object systemService = vkVar.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.g = (AccessibilityManager) systemService;
        this.X = 100L;
        new Handler(Looper.getMainLooper());
        this.Z = new wk(this);
        this.y1 = Integer.MIN_VALUE;
        this.z1 = Integer.MIN_VALUE;
        this.D1 = new bq7();
        this.E1 = new bq7();
        this.F1 = new fxa(0);
        this.G1 = new fxa(0);
        this.H1 = -1;
        this.J1 = new c40(0);
        int i = 1;
        this.K1 = uhe.a(1, null, null, 6);
        this.L1 = true;
        bq7 bq7Var = hw5.a;
        bq7Var.getClass();
        this.N1 = bq7Var;
        this.O1 = new cq7();
        this.P1 = new zp7();
        this.Q1 = new zp7();
        this.R1 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.S1 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.T1 = new tz9(19);
        this.U1 = new bq7();
        this.V1 = new lba(vkVar.getSemanticsOwner().a(), bq7Var);
        int i2 = dw5.a;
        this.X1 = new zp7();
        vkVar.addOnAttachStateChangeListener(this);
        this.Y1 = new b2(this, i);
        this.Z1 = new ArrayList();
        this.a2 = new al(this, i);
    }

    public static /* synthetic */ void E(bl blVar, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        blVar.D(i, i2, num, null);
    }

    public static Rect L(m1f m1fVar, float f, float f2) {
        if (!(m1fVar instanceof f88) && !(m1fVar instanceof g88)) {
            return null;
        }
        q69 q69VarD = m1fVar.d();
        return new Rect((int) (q69VarD.a + f), (int) (q69VarD.b + f2), (int) (q69VarD.c + f), (int) (q69VarD.d + f2));
    }

    public static float[] N(m1f m1fVar) {
        if (!(m1fVar instanceof g88)) {
            return null;
        }
        gk9 gk9Var = ((g88) m1fVar).c;
        long j = gk9Var.h;
        long j2 = gk9Var.g;
        long j3 = gk9Var.f;
        long j4 = gk9Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region O(m1f m1fVar, float f, float f2) {
        if (m1fVar instanceof e88) {
            e88 e88Var = (e88) m1fVar;
            q69 q69VarJ = e88Var.d().j(f, f2);
            Region region = new Region(new Rect((int) (q69VarJ.a + 0.0f), (int) (q69VarJ.b + 0.0f), (int) (q69VarJ.c + 0.0f), (int) (q69VarJ.d + 0.0f)));
            Region region2 = new Region();
            go goVar = e88Var.c;
            if (goVar instanceof go) {
                Path path = goVar.a;
                path.offset(f, f2);
                region2.setPath(path, region);
                return region2;
            }
            zq9.q("Unable to obtain android.graphics.Path");
        }
        return null;
    }

    public static CharSequence P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
                charSequenceSubSequence.getClass();
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String t(kba kbaVar) {
        ou ouVar;
        if (kbaVar != null) {
            fba fbaVar = kbaVar.d;
            dr7 dr7Var = fbaVar.a;
            sba sbaVar = pba.a;
            if (dr7Var.c(sbaVar)) {
                return er6.a((List) fbaVar.f(sbaVar), ",", null, 62);
            }
            sba sbaVar2 = pba.G;
            if (dr7Var.c(sbaVar2)) {
                Object objG = dr7Var.g(sbaVar2);
                if (objG == null) {
                    objG = null;
                }
                ou ouVar2 = (ou) objG;
                if (ouVar2 != null) {
                    return ouVar2.b;
                }
            } else {
                Object objG2 = dr7Var.g(pba.C);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (ouVar = (ou) zs2.J(list)) != null) {
                    return ouVar.b;
                }
            }
        }
        return null;
    }

    public static final boolean x(p0a p0aVar, float f) {
        kotlin.jvm.functions.Function0<Object> b75Var = p0aVar.a;
        if (f >= 0.0f || ((Number) b75Var.invoke()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) b75Var.invoke()).floatValue() < ((Number) p0aVar.b.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean y(p0a p0aVar) {
        kotlin.jvm.functions.Function0<Object> b75Var = p0aVar.a;
        boolean z = p0aVar.c;
        if (((Number) b75Var.invoke()).floatValue() <= 0.0f || z) {
            return ((Number) b75Var.invoke()).floatValue() < ((Number) p0aVar.b.invoke()).floatValue() && z;
        }
        return true;
    }

    public static final boolean z(p0a p0aVar) {
        kotlin.jvm.functions.Function0<Object> b75Var = p0aVar.a;
        boolean z = p0aVar.c;
        if (((Number) b75Var.invoke()).floatValue() >= ((Number) p0aVar.b.invoke()).floatValue() || z) {
            return ((Number) b75Var.invoke()).floatValue() > 0.0f && z;
        }
        return true;
    }

    public final int A(int i) {
        if (i == this.d.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[LOOP:1: B:15:0x004c->B:28:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[EDGE_INSN: B:44:0x008b->B:29:0x008b BREAK  A[LOOP:1: B:15:0x004c->B:28:0x0088], SYNTHETIC] */
    public final void B(kba kbaVar, lba lbaVar) {
        int[] iArr = pw5.a;
        cq7 cq7Var = new cq7();
        List listJ = kba.j(4, kbaVar);
        yg6 yg6Var = kbaVar.c;
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            kba kbaVar2 = (kba) listJ.get(i);
            gw5 gw5VarS = s();
            int i2 = kbaVar2.f;
            if (gw5VarS.a(i2)) {
                if (!lbaVar.b.c(i2)) {
                    w(yg6Var);
                    return;
                }
                cq7Var.a(i2);
            }
        }
        cq7 cq7Var2 = lbaVar.b;
        int[] iArr2 = cq7Var2.b;
        long[] jArr = cq7Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !cq7Var.c(iArr2[(i3 << 3) + i5])) {
                            w(yg6Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        List listJ2 = kba.j(4, kbaVar);
        int size2 = listJ2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            kba kbaVar3 = (kba) listJ2.get(i6);
            lba lbaVar2 = (lba) this.U1.b(kbaVar3.f);
            if (lbaVar2 != null && s().a(kbaVar3.f)) {
                B(kbaVar3, lbaVar2);
            }
        }
    }

    public final boolean C(AccessibilityEvent accessibilityEvent) {
        if (!v()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.C1 = true;
        }
        try {
            return ((Boolean) this.f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.C1 = false;
        }
    }

    public final boolean D(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !v()) {
            return false;
        }
        AccessibilityEvent accessibilityEventO = o(i, i2);
        if (num != null) {
            accessibilityEventO.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventO.setContentDescription(er6.a(list, ",", null, 62));
        }
        return C(accessibilityEventO);
    }

    public final void F(int i, int i2, String str) {
        AccessibilityEvent accessibilityEventO = o(A(i), 32);
        accessibilityEventO.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventO.getText().add(str);
        }
        C(accessibilityEventO);
    }

    public final void G(int i) {
        xk xkVar = this.M1;
        if (xkVar != null) {
            kba kbaVar = xkVar.a;
            if (i != kbaVar.f) {
                return;
            }
            if (SystemClock.uptimeMillis() - xkVar.f <= 1000) {
                AccessibilityEvent accessibilityEventO = o(A(kbaVar.f), 131072);
                accessibilityEventO.setFromIndex(xkVar.d);
                accessibilityEventO.setToIndex(xkVar.e);
                accessibilityEventO.setAction(xkVar.b);
                accessibilityEventO.setMovementGranularity(xkVar.c);
                accessibilityEventO.getText().add(t(kbaVar));
                C(accessibilityEventO);
            }
        }
        this.M1 = null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0253  */
    /* JADX WARN: Code duplicated, block: B:103:0x0260  */
    /* JADX WARN: Code duplicated, block: B:108:0x028e  */
    /* JADX WARN: Code duplicated, block: B:110:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:115:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0301  */
    /* JADX WARN: Code duplicated, block: B:139:0x030e A[LOOP:4: B:134:0x02fd->B:139:0x030e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x031c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0330 A[LOOP:5: B:142:0x0318->B:147:0x0330, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x034f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x0356  */
    /* JADX WARN: Code duplicated, block: B:156:0x035a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x0360  */
    /* JADX WARN: Code duplicated, block: B:161:0x0363 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x0388  */
    /* JADX WARN: Code duplicated, block: B:167:0x03a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:170:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:178:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:184:0x0437  */
    /* JADX WARN: Code duplicated, block: B:186:0x0440  */
    /* JADX WARN: Code duplicated, block: B:188:0x0448  */
    /* JADX WARN: Code duplicated, block: B:212:0x04f0 A[PHI: r37 r41
  0x04f0: PHI (r37v8 boolean) = (r37v7 boolean), (r37v7 boolean), (r37v7 boolean), (r37v7 boolean), (r37v7 boolean), (r37v9 boolean) binds: [B:214:0x04fa, B:221:0x050a, B:224:0x0519, B:231:0x0525, B:228:0x0520, B:211:0x04ee] A[DONT_GENERATE, DONT_INLINE]
  0x04f0: PHI (r41v7 int) = (r41v6 int), (r41v6 int), (r41v6 int), (r41v6 int), (r41v6 int), (r41v8 int) binds: [B:214:0x04fa, B:221:0x050a, B:224:0x0519, B:231:0x0525, B:228:0x0520, B:211:0x04ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:236:0x0535  */
    /* JADX WARN: Code duplicated, block: B:239:0x0546 A[LOOP:8: B:235:0x0533->B:239:0x0546, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x0553  */
    /* JADX WARN: Code duplicated, block: B:246:0x0560  */
    /* JADX WARN: Code duplicated, block: B:249:0x056d A[PHI: r38 r41
  0x056d: PHI (r38v9 boolean) = (r38v7 boolean), (r38v10 boolean), (r38v11 boolean), (r38v7 boolean), (r38v12 boolean) binds: [B:248:0x056b, B:233:0x0528, B:212:0x04f0, B:211:0x04ee, B:209:0x04d8] A[DONT_GENERATE, DONT_INLINE]
  0x056d: PHI (r41v5 int) = (r41v4 int), (r41v6 int), (r41v7 int), (r41v8 int), (r41v9 int) binds: [B:248:0x056b, B:233:0x0528, B:212:0x04f0, B:211:0x04ee, B:209:0x04d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:250:0x0570  */
    /* JADX WARN: Code duplicated, block: B:276:0x0664  */
    /* JADX WARN: Code duplicated, block: B:296:0x0315 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0317 A[EDGE_INSN: B:297:0x0317->B:141:0x0317 BREAK  A[LOOP:4: B:134:0x02fd->B:139:0x030e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0335 A[EDGE_INSN: B:298:0x0335->B:149:0x0335 BREAK  A[LOOP:5: B:142:0x0318->B:147:0x0330], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:299:0x0333 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x053f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0142  */
    /* JADX WARN: Code duplicated, block: B:57:0x014f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x015d  */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0197  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01af  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:87:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0229  */
    /* JADX WARN: Code duplicated, block: B:93:0x023c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0244  */
    /* JADX WARN: Code duplicated, block: B:97:0x024b  */
    /* JADX WARN: Code duplicated, block: B:99:0x024e  */
    public final void H(gw5 gw5Var) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        Integer num2;
        int i2;
        int i3;
        Integer num3;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num4;
        fba fbaVar;
        kba kbaVar;
        boolean z;
        int i8;
        boolean z2;
        boolean z3;
        yg6 yg6Var;
        dr7 dr7Var;
        int i9;
        dr7 dr7Var2;
        fba fbaVar2;
        int i10;
        long j;
        int i11;
        kba kbaVar2;
        int i12;
        Integer num5;
        h1a h1aVar;
        boolean z4;
        sba sbaVar;
        int i13;
        sba sbaVar2;
        sba sbaVar3;
        String str;
        sba sbaVar4;
        int i14;
        int size;
        int i15;
        h1a h1aVar2;
        Object objG;
        Object objG2;
        boolean z5;
        r75 r75Var;
        int i16;
        Object objG3;
        ou ouVar;
        String str2;
        Object objG4;
        ou ouVar2;
        Object objG5;
        CharSequence charSequence;
        CharSequence charSequenceP;
        int length;
        int length2;
        int i17;
        Integer num6;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean zC;
        boolean z6;
        boolean z7;
        AccessibilityEvent accessibilityEventP;
        Object objG6;
        bg9 bg9Var;
        Object objG7;
        AccessibilityEvent accessibilityEventO;
        Object objG8;
        String strA;
        Object objG9;
        List list;
        String strA2;
        String str3;
        boolean zC2;
        int i22;
        Object objG10;
        bl blVar = this;
        gw5 gw5Var2 = gw5Var;
        Integer num7 = 64;
        ArrayList arrayList3 = blVar.Z1;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int[] iArr3 = gw5Var2.b;
        long[] jArr3 = gw5Var2.a;
        int i23 = 2;
        int length3 = jArr3.length - 2;
        Integer num8 = 0;
        if (length3 < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j2 = jArr3[i24];
            int i25 = i24;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i26 = 8;
                int i27 = 8 - ((~(i25 - length3)) >>> 31);
                long j3 = j2;
                int i28 = 0;
                while (i28 < i27) {
                    if ((j3 & 255) < 128) {
                        int i29 = iArr3[(i25 << 3) + i28];
                        lba lbaVar = (lba) blVar.U1.b(i29);
                        if (lbaVar == null) {
                            i3 = i28;
                            num3 = num7;
                            arrayList2 = arrayList4;
                            iArr2 = iArr3;
                            jArr2 = jArr3;
                            i4 = i23;
                            i5 = length3;
                            i6 = i26;
                            i7 = i27;
                            num4 = num8;
                        } else {
                            fba fbaVar3 = lbaVar.a;
                            dr7 dr7Var3 = fbaVar3.a;
                            int i30 = i23;
                            mba mbaVar = (mba) gw5Var2.b(i29);
                            int i31 = i26;
                            kba kbaVar3 = mbaVar != null ? mbaVar.a : null;
                            if (kbaVar3 == null) {
                                throw je3.s("no value for specified key");
                            }
                            yg6 yg6Var2 = kbaVar3.c;
                            fba fbaVar4 = kbaVar3.d;
                            iArr2 = iArr3;
                            int i32 = kbaVar3.f;
                            jArr2 = jArr3;
                            dr7 dr7Var4 = fbaVar4.a;
                            i5 = length3;
                            Object[] objArr = dr7Var4.b;
                            Object[] objArr2 = dr7Var4.c;
                            long[] jArr4 = dr7Var4.a;
                            i3 = i28;
                            int length4 = jArr4.length - 2;
                            if (length4 >= 0) {
                                yg6 yg6Var3 = yg6Var2;
                                z2 = false;
                                int i33 = 0;
                                while (true) {
                                    long j4 = jArr4[i33];
                                    int i34 = i32;
                                    dr7 dr7Var5 = dr7Var4;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i35 = 8 - ((~(i33 - length4)) >>> 31);
                                        int i36 = 0;
                                        while (i36 < i35) {
                                            if ((j4 & 255) < 128) {
                                                int i37 = (i33 << 3) + i36;
                                                Object obj = objArr[i37];
                                                int i38 = length4;
                                                Object obj2 = objArr2[i37];
                                                fbaVar2 = fbaVar3;
                                                sba sbaVar5 = (sba) obj;
                                                i10 = i36;
                                                sba sbaVar6 = pba.v;
                                                if (x16.d(sbaVar5, sbaVar6)) {
                                                    j = j4;
                                                } else {
                                                    j = j4;
                                                    if (!x16.d(sbaVar5, pba.w)) {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        sbaVar = pba.d;
                                                        if (x16.d(sbaVar5, sbaVar)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = dr7Var3.c(sbaVar);
                                                            i22 = i31;
                                                            if (zC2) {
                                                                blVar.F(i29, i22, str3);
                                                            }
                                                        } else {
                                                            i13 = i31;
                                                            if (x16.d(sbaVar5, pba.b)) {
                                                                E(blVar, blVar.A(i29), 2048, num7, i13);
                                                                E(blVar, blVar.A(i29), 2048, num8, i13);
                                                            } else if (x16.d(sbaVar5, pba.K)) {
                                                                E(blVar, blVar.A(i29), 2048, 8192, 8);
                                                                E(blVar, blVar.A(i29), 2048, num8, 8);
                                                            } else if (x16.d(sbaVar5, pba.M)) {
                                                                E(blVar, blVar.A(i29), 2048, 3072, 8);
                                                            } else if (x16.d(sbaVar5, pba.c)) {
                                                                E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                E(blVar, blVar.A(i29), 2048, num8, 8);
                                                            } else {
                                                                sbaVar2 = pba.J;
                                                                arrayList4 = arrayList4;
                                                                if (x16.d(sbaVar5, sbaVar2)) {
                                                                    dr7Var5 = dr7Var5;
                                                                    objG6 = dr7Var5.g(pba.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    bg9Var = (bg9) objG6;
                                                                    if (bg9Var == null && bg9Var.a == 4) {
                                                                        objG7 = dr7Var5.g(sbaVar2);
                                                                        if (objG7 == null) {
                                                                            objG7 = null;
                                                                        }
                                                                        if (x16.d(objG7, Boolean.TRUE)) {
                                                                            accessibilityEventO = blVar.o(blVar.A(i29), 4);
                                                                            yg6Var3 = yg6Var3;
                                                                            kba kbaVar4 = new kba(kbaVar3.a, true, yg6Var3, fbaVar4);
                                                                            objG8 = kbaVar4.k().a.g(pba.a);
                                                                            if (objG8 == null) {
                                                                                objG8 = null;
                                                                            }
                                                                            List list2 = (List) objG8;
                                                                            kbaVar2 = kbaVar3;
                                                                            strA = list2 != null ? er6.a(list2, ",", null, 62) : null;
                                                                            objG9 = kbaVar4.k().a.g(pba.C);
                                                                            if (objG9 == null) {
                                                                                objG9 = null;
                                                                            }
                                                                            list = (List) objG9;
                                                                            i27 = i27;
                                                                            if (list != null) {
                                                                                strA2 = er6.a(list, ",", null, 62);
                                                                            } else {
                                                                                strA2 = null;
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventO.setContentDescription(strA);
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventO.getText().add(strA2);
                                                                            }
                                                                            blVar.C(accessibilityEventO);
                                                                        } else {
                                                                            kbaVar2 = kbaVar3;
                                                                            i27 = i27;
                                                                            yg6Var3 = yg6Var3;
                                                                            E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                        }
                                                                    } else {
                                                                        kbaVar2 = kbaVar3;
                                                                        i27 = i27;
                                                                        yg6Var3 = yg6Var3;
                                                                        E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                        E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                    }
                                                                } else {
                                                                    i27 = i27;
                                                                    yg6Var3 = yg6Var3;
                                                                    dr7Var5 = dr7Var5;
                                                                    kbaVar2 = kbaVar3;
                                                                    if (x16.d(sbaVar5, pba.a)) {
                                                                        int iA = blVar.A(i29);
                                                                        obj2.getClass();
                                                                        blVar.D(iA, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        sbaVar3 = pba.G;
                                                                        str = "";
                                                                        if (x16.d(sbaVar5, sbaVar3)) {
                                                                            if (dr7Var5.c(eba.k)) {
                                                                                objG4 = dr7Var3.g(sbaVar3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                ouVar2 = (ou) objG4;
                                                                                if (ouVar2 == null) {
                                                                                    ouVar2 = "";
                                                                                }
                                                                                objG5 = dr7Var5.g(sbaVar3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (ou) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceP = P(charSequence);
                                                                                length = ouVar2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i17 = length2;
                                                                                } else {
                                                                                    i17 = length;
                                                                                }
                                                                                num6 = num8;
                                                                                i18 = 0;
                                                                                while (true) {
                                                                                    num7 = num7;
                                                                                    if (i18 < i17) {
                                                                                        i19 = length;
                                                                                        break;
                                                                                    }
                                                                                    i19 = length;
                                                                                    if (ouVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                        break;
                                                                                    }
                                                                                    i18++;
                                                                                    length = i19;
                                                                                    num7 = num7;
                                                                                }
                                                                                i20 = 0;
                                                                                while (true) {
                                                                                    if (i20 < i17 - i18) {
                                                                                        i21 = i20;
                                                                                        break;
                                                                                    }
                                                                                    i21 = i20;
                                                                                    if (ouVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                        break;
                                                                                    } else {
                                                                                        i20 = i21 + 1;
                                                                                    }
                                                                                }
                                                                                int i39 = (i19 - i21) - i18;
                                                                                int i40 = (length2 - i21) - i18;
                                                                                sba sbaVar7 = pba.L;
                                                                                boolean zC3 = dr7Var3.c(sbaVar7);
                                                                                boolean zC4 = dr7Var5.c(sbaVar7);
                                                                                zC = dr7Var3.c(pba.G);
                                                                                if (zC || zC3 || !zC4) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = true;
                                                                                }
                                                                                if (zC || !zC3 || zC4) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = true;
                                                                                }
                                                                                if (!z6 || z7) {
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                    accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                } else {
                                                                                    accessibilityEventP = blVar.o(blVar.A(i29), 16);
                                                                                    accessibilityEventP.setFromIndex(i18);
                                                                                    accessibilityEventP.setRemovedCount(i39);
                                                                                    accessibilityEventP.setAddedCount(i40);
                                                                                    accessibilityEventP.setBeforeText(ouVar2);
                                                                                    accessibilityEventP.getText().add(charSequenceP);
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                }
                                                                                accessibilityEventP.setClassName("android.widget.EditText");
                                                                                blVar.C(accessibilityEventP);
                                                                                if (z6 || z7) {
                                                                                    long j5 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j5 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j5 & 4294967295L));
                                                                                    blVar.C(accessibilityEventP);
                                                                                }
                                                                            } else {
                                                                                i12 = i29;
                                                                                dr7Var3 = dr7Var3;
                                                                                num7 = num7;
                                                                                E(blVar, blVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                            }
                                                                            num5 = num8;
                                                                            i11 = i38;
                                                                        } else {
                                                                            i12 = i29;
                                                                            dr7Var3 = dr7Var3;
                                                                            num7 = num7;
                                                                            i11 = i38;
                                                                            sbaVar4 = pba.H;
                                                                            if (x16.d(sbaVar5, sbaVar4)) {
                                                                                objG3 = dr7Var5.g(sbaVar3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                ouVar = (ou) objG3;
                                                                                if (ouVar != null && (str2 = ouVar.b) != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j6 = ((ukb) fbaVar4.f(sbaVar4)).a;
                                                                                num5 = num8;
                                                                                blVar = this;
                                                                                blVar.C(blVar.p(blVar.A(i12), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                blVar.G(i34);
                                                                            } else {
                                                                                num5 = num8;
                                                                                i14 = i34;
                                                                                if (!x16.d(sbaVar5, sbaVar6) || x16.d(sbaVar5, pba.w)) {
                                                                                    i34 = i14;
                                                                                    blVar.w(yg6Var3);
                                                                                    size = arrayList3.size();
                                                                                    i15 = 0;
                                                                                    while (true) {
                                                                                        if (i15 >= size) {
                                                                                            h1aVar2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                                h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                                break;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                    h1aVar2.getClass();
                                                                                    objG = dr7Var5.g(sbaVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    h1aVar2.e = (p0a) objG;
                                                                                    objG2 = dr7Var5.g(pba.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    h1aVar2.f = (p0a) objG2;
                                                                                    if (h1aVar2.b.contains(h1aVar2)) {
                                                                                        i30 = i30;
                                                                                        blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                    }
                                                                                } else if (x16.d(sbaVar5, pba.l)) {
                                                                                    obj2.getClass();
                                                                                    if (((Boolean) obj2).booleanValue()) {
                                                                                        i16 = 8;
                                                                                        blVar.C(blVar.o(blVar.A(i14), 8));
                                                                                    } else {
                                                                                        i16 = 8;
                                                                                    }
                                                                                    E(blVar, blVar.A(i14), 2048, num5, i16);
                                                                                    i34 = i14;
                                                                                } else {
                                                                                    sba sbaVar8 = eba.x;
                                                                                    if (x16.d(sbaVar5, sbaVar8)) {
                                                                                        List list3 = (List) fbaVar4.f(sbaVar8);
                                                                                        Object objG11 = dr7Var3.g(sbaVar8);
                                                                                        if (objG11 == null) {
                                                                                            objG11 = null;
                                                                                        }
                                                                                        List list4 = (List) objG11;
                                                                                        if (list4 != null) {
                                                                                            er7 er7Var = nt9.a;
                                                                                            er7 er7Var2 = new er7();
                                                                                            int size2 = list3.size();
                                                                                            int i41 = 0;
                                                                                            while (i41 < size2) {
                                                                                                er7Var2.a(((ei3) list3.get(i41)).a);
                                                                                                i41++;
                                                                                                list3 = list3;
                                                                                            }
                                                                                            er7 er7Var3 = new er7();
                                                                                            int size3 = list4.size();
                                                                                            int i42 = 0;
                                                                                            while (i42 < size3) {
                                                                                                er7Var3.a(((ei3) list4.get(i42)).a);
                                                                                                i42++;
                                                                                                i14 = i14;
                                                                                            }
                                                                                            i34 = i14;
                                                                                            z2 = !er7Var2.equals(er7Var3);
                                                                                        } else {
                                                                                            i34 = i14;
                                                                                            z5 = true;
                                                                                            if (!list3.isEmpty()) {
                                                                                                z2 = z5;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        i34 = i14;
                                                                                        z5 = true;
                                                                                        if (obj2 instanceof v4) {
                                                                                            v4 v4Var = (v4) obj2;
                                                                                            Object objG12 = dr7Var3.g(sbaVar5);
                                                                                            if (objG12 == null) {
                                                                                                objG12 = null;
                                                                                            }
                                                                                            if (v4Var != objG12) {
                                                                                                if (objG12 instanceof v4) {
                                                                                                    String str4 = v4Var.a;
                                                                                                    v4 v4Var2 = (v4) objG12;
                                                                                                    r75 r75Var2 = v4Var2.b;
                                                                                                    if (x16.d(str4, v4Var2.a) && (((r75Var = v4Var.b) != null || r75Var2 == null) && (r75Var == null || r75Var2 != null))) {
                                                                                                    }
                                                                                                }
                                                                                                z2 = z5;
                                                                                            }
                                                                                            z2 = false;
                                                                                        } else {
                                                                                            z2 = z5;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                i30 = i30;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                num5 = num8;
                                                                i12 = i29;
                                                                dr7Var3 = dr7Var3;
                                                                num7 = num7;
                                                                i11 = i38;
                                                            }
                                                        }
                                                        i11 = i38;
                                                    } else {
                                                        objG10 = dr7Var3.g(sbaVar5);
                                                        if (objG10 == null) {
                                                            objG10 = null;
                                                        }
                                                        if (!x16.d(obj2, objG10)) {
                                                            sbaVar = pba.d;
                                                            if (x16.d(sbaVar5, sbaVar)) {
                                                                obj2.getClass();
                                                                str3 = (String) obj2;
                                                                zC2 = dr7Var3.c(sbaVar);
                                                                i22 = i31;
                                                                if (zC2) {
                                                                    blVar.F(i29, i22, str3);
                                                                }
                                                            } else {
                                                                i13 = i31;
                                                                if (x16.d(sbaVar5, pba.b)) {
                                                                    E(blVar, blVar.A(i29), 2048, num7, i13);
                                                                    E(blVar, blVar.A(i29), 2048, num8, i13);
                                                                } else if (x16.d(sbaVar5, pba.K)) {
                                                                    E(blVar, blVar.A(i29), 2048, 8192, 8);
                                                                    E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                } else if (x16.d(sbaVar5, pba.M)) {
                                                                    E(blVar, blVar.A(i29), 2048, 3072, 8);
                                                                } else if (x16.d(sbaVar5, pba.c)) {
                                                                    E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                    E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                } else {
                                                                    sbaVar2 = pba.J;
                                                                    arrayList4 = arrayList4;
                                                                    if (x16.d(sbaVar5, sbaVar2)) {
                                                                        dr7Var5 = dr7Var5;
                                                                        objG6 = dr7Var5.g(pba.z);
                                                                        if (objG6 == null) {
                                                                            objG6 = null;
                                                                        }
                                                                        bg9Var = (bg9) objG6;
                                                                        if (bg9Var == null) {
                                                                            kbaVar2 = kbaVar3;
                                                                            i27 = i27;
                                                                            yg6Var3 = yg6Var3;
                                                                            E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                            E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                        } else {
                                                                            objG7 = dr7Var5.g(sbaVar2);
                                                                            if (objG7 == null) {
                                                                                objG7 = null;
                                                                            }
                                                                            if (x16.d(objG7, Boolean.TRUE)) {
                                                                                accessibilityEventO = blVar.o(blVar.A(i29), 4);
                                                                                yg6Var3 = yg6Var3;
                                                                                kba kbaVar5 = new kba(kbaVar3.a, true, yg6Var3, fbaVar4);
                                                                                objG8 = kbaVar5.k().a.g(pba.a);
                                                                                if (objG8 == null) {
                                                                                    objG8 = null;
                                                                                }
                                                                                List list5 = (List) objG8;
                                                                                kbaVar2 = kbaVar3;
                                                                                if (list5 != null) {
                                                                                }
                                                                                objG9 = kbaVar5.k().a.g(pba.C);
                                                                                if (objG9 == null) {
                                                                                    objG9 = null;
                                                                                }
                                                                                list = (List) objG9;
                                                                                i27 = i27;
                                                                                if (list != null) {
                                                                                    strA2 = er6.a(list, ",", null, 62);
                                                                                } else {
                                                                                    strA2 = null;
                                                                                }
                                                                                if (strA != null) {
                                                                                    accessibilityEventO.setContentDescription(strA);
                                                                                }
                                                                                if (strA2 != null) {
                                                                                    accessibilityEventO.getText().add(strA2);
                                                                                }
                                                                                blVar.C(accessibilityEventO);
                                                                            } else {
                                                                                kbaVar2 = kbaVar3;
                                                                                i27 = i27;
                                                                                yg6Var3 = yg6Var3;
                                                                                E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        i27 = i27;
                                                                        yg6Var3 = yg6Var3;
                                                                        dr7Var5 = dr7Var5;
                                                                        kbaVar2 = kbaVar3;
                                                                        if (x16.d(sbaVar5, pba.a)) {
                                                                            int iA2 = blVar.A(i29);
                                                                            obj2.getClass();
                                                                            blVar.D(iA2, 2048, 4, (List) obj2);
                                                                        } else {
                                                                            sbaVar3 = pba.G;
                                                                            str = "";
                                                                            if (x16.d(sbaVar5, sbaVar3)) {
                                                                                if (dr7Var5.c(eba.k)) {
                                                                                    objG4 = dr7Var3.g(sbaVar3);
                                                                                    if (objG4 == null) {
                                                                                        objG4 = null;
                                                                                    }
                                                                                    ouVar2 = (ou) objG4;
                                                                                    if (ouVar2 == null) {
                                                                                        ouVar2 = "";
                                                                                    }
                                                                                    objG5 = dr7Var5.g(sbaVar3);
                                                                                    if (objG5 == null) {
                                                                                        objG5 = null;
                                                                                    }
                                                                                    charSequence = (ou) objG5;
                                                                                    if (charSequence == null) {
                                                                                        charSequence = "";
                                                                                    }
                                                                                    charSequenceP = P(charSequence);
                                                                                    length = ouVar2.length();
                                                                                    length2 = charSequence.length();
                                                                                    if (length > length2) {
                                                                                        i17 = length2;
                                                                                    } else {
                                                                                        i17 = length;
                                                                                    }
                                                                                    num6 = num8;
                                                                                    i18 = 0;
                                                                                    while (true) {
                                                                                        num7 = num7;
                                                                                        if (i18 < i17) {
                                                                                            i19 = length;
                                                                                            break;
                                                                                        }
                                                                                        i19 = length;
                                                                                        if (ouVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                            break;
                                                                                            break;
                                                                                        } else {
                                                                                            i18++;
                                                                                            length = i19;
                                                                                            num7 = num7;
                                                                                        }
                                                                                    }
                                                                                    i20 = 0;
                                                                                    while (true) {
                                                                                        if (i20 < i17 - i18) {
                                                                                            i21 = i20;
                                                                                            break;
                                                                                        }
                                                                                        i21 = i20;
                                                                                        if (ouVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        i20 = i21 + 1;
                                                                                    }
                                                                                    int i310 = (i19 - i21) - i18;
                                                                                    int i43 = (length2 - i21) - i18;
                                                                                    sba sbaVar9 = pba.L;
                                                                                    boolean zC5 = dr7Var3.c(sbaVar9);
                                                                                    boolean zC6 = dr7Var5.c(sbaVar9);
                                                                                    zC = dr7Var3.c(pba.G);
                                                                                    if (zC) {
                                                                                        z6 = false;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                    if (zC) {
                                                                                        z7 = false;
                                                                                    } else {
                                                                                        z7 = false;
                                                                                    }
                                                                                    if (z6) {
                                                                                        i12 = i29;
                                                                                        num8 = num6;
                                                                                        accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                    } else {
                                                                                        i12 = i29;
                                                                                        num8 = num6;
                                                                                        accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                    }
                                                                                    accessibilityEventP.setClassName("android.widget.EditText");
                                                                                    blVar.C(accessibilityEventP);
                                                                                    if (z6) {
                                                                                        long j7 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                        accessibilityEventP.setFromIndex((int) (j7 >> 32));
                                                                                        accessibilityEventP.setToIndex((int) (j7 & 4294967295L));
                                                                                        blVar.C(accessibilityEventP);
                                                                                    } else {
                                                                                        long j8 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                        accessibilityEventP.setFromIndex((int) (j8 >> 32));
                                                                                        accessibilityEventP.setToIndex((int) (j8 & 4294967295L));
                                                                                        blVar.C(accessibilityEventP);
                                                                                    }
                                                                                } else {
                                                                                    i12 = i29;
                                                                                    dr7Var3 = dr7Var3;
                                                                                    num7 = num7;
                                                                                    E(blVar, blVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                                }
                                                                                num5 = num8;
                                                                                i11 = i38;
                                                                            } else {
                                                                                i12 = i29;
                                                                                dr7Var3 = dr7Var3;
                                                                                num7 = num7;
                                                                                i11 = i38;
                                                                                sbaVar4 = pba.H;
                                                                                if (x16.d(sbaVar5, sbaVar4)) {
                                                                                    objG3 = dr7Var5.g(sbaVar3);
                                                                                    if (objG3 == null) {
                                                                                        objG3 = null;
                                                                                    }
                                                                                    ouVar = (ou) objG3;
                                                                                    if (ouVar != null) {
                                                                                        str = str2;
                                                                                    }
                                                                                    long j9 = ((ukb) fbaVar4.f(sbaVar4)).a;
                                                                                    num5 = num8;
                                                                                    blVar = this;
                                                                                    blVar.C(blVar.p(blVar.A(i12), Integer.valueOf((int) (j9 >> 32)), Integer.valueOf((int) (j9 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                    blVar.G(i34);
                                                                                } else {
                                                                                    num5 = num8;
                                                                                    i14 = i34;
                                                                                    if (x16.d(sbaVar5, sbaVar6)) {
                                                                                        i34 = i14;
                                                                                        blVar.w(yg6Var3);
                                                                                        size = arrayList3.size();
                                                                                        i15 = 0;
                                                                                        while (true) {
                                                                                            if (i15 >= size) {
                                                                                                h1aVar2 = null;
                                                                                                break;
                                                                                            } else {
                                                                                                if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                                    h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                                    break;
                                                                                                }
                                                                                                i15++;
                                                                                            }
                                                                                        }
                                                                                        h1aVar2.getClass();
                                                                                        objG = dr7Var5.g(sbaVar6);
                                                                                        if (objG == null) {
                                                                                            objG = null;
                                                                                        }
                                                                                        h1aVar2.e = (p0a) objG;
                                                                                        objG2 = dr7Var5.g(pba.w);
                                                                                        if (objG2 == null) {
                                                                                            objG2 = null;
                                                                                        }
                                                                                        h1aVar2.f = (p0a) objG2;
                                                                                        if (h1aVar2.b.contains(h1aVar2)) {
                                                                                            i30 = i30;
                                                                                        } else {
                                                                                            i30 = i30;
                                                                                            blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                        }
                                                                                    } else {
                                                                                        i34 = i14;
                                                                                        blVar.w(yg6Var3);
                                                                                        size = arrayList3.size();
                                                                                        i15 = 0;
                                                                                        while (true) {
                                                                                            if (i15 >= size) {
                                                                                                h1aVar2 = null;
                                                                                                break;
                                                                                            } else {
                                                                                                if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                                    h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                                    break;
                                                                                                }
                                                                                                i15++;
                                                                                            }
                                                                                        }
                                                                                        h1aVar2.getClass();
                                                                                        objG = dr7Var5.g(sbaVar6);
                                                                                        if (objG == null) {
                                                                                            objG = null;
                                                                                        }
                                                                                        h1aVar2.e = (p0a) objG;
                                                                                        objG2 = dr7Var5.g(pba.w);
                                                                                        if (objG2 == null) {
                                                                                            objG2 = null;
                                                                                        }
                                                                                        h1aVar2.f = (p0a) objG2;
                                                                                        if (h1aVar2.b.contains(h1aVar2)) {
                                                                                            i30 = i30;
                                                                                        } else {
                                                                                            i30 = i30;
                                                                                            blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    num5 = num8;
                                                                    i12 = i29;
                                                                    dr7Var3 = dr7Var3;
                                                                    num7 = num7;
                                                                    i11 = i38;
                                                                }
                                                            }
                                                        }
                                                        i11 = i38;
                                                    }
                                                    i36 = i10 + 1;
                                                    i30 = i30;
                                                    i31 = 8;
                                                    i29 = i12;
                                                    yg6Var3 = yg6Var3;
                                                    dr7Var3 = dr7Var3;
                                                    i27 = i27;
                                                    kbaVar3 = kbaVar2;
                                                    fbaVar3 = fbaVar2;
                                                    dr7Var5 = dr7Var5;
                                                    j4 = j >> 8;
                                                    length4 = i11;
                                                    num8 = num5;
                                                    arrayList4 = arrayList4;
                                                    num7 = num7;
                                                }
                                                int size4 = arrayList4.size();
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 >= size4) {
                                                        h1aVar = null;
                                                        break;
                                                    }
                                                    int i45 = size4;
                                                    if (((h1a) arrayList4.get(i44)).a == i29) {
                                                        h1aVar = (h1a) arrayList4.get(i44);
                                                        break;
                                                    } else {
                                                        i44++;
                                                        size4 = i45;
                                                    }
                                                }
                                                if (h1aVar != null) {
                                                    z4 = false;
                                                } else {
                                                    h1aVar = new h1a(i29, arrayList3);
                                                    z4 = true;
                                                }
                                                arrayList3.add(h1aVar);
                                                if (z4) {
                                                    sbaVar = pba.d;
                                                    if (x16.d(sbaVar5, sbaVar)) {
                                                        obj2.getClass();
                                                        str3 = (String) obj2;
                                                        zC2 = dr7Var3.c(sbaVar);
                                                        i22 = i31;
                                                        if (zC2) {
                                                            blVar.F(i29, i22, str3);
                                                        }
                                                    } else {
                                                        i13 = i31;
                                                        if (x16.d(sbaVar5, pba.b)) {
                                                            E(blVar, blVar.A(i29), 2048, num7, i13);
                                                            E(blVar, blVar.A(i29), 2048, num8, i13);
                                                        } else if (x16.d(sbaVar5, pba.K)) {
                                                            E(blVar, blVar.A(i29), 2048, 8192, 8);
                                                            E(blVar, blVar.A(i29), 2048, num8, 8);
                                                        } else if (x16.d(sbaVar5, pba.M)) {
                                                            E(blVar, blVar.A(i29), 2048, 3072, 8);
                                                        } else if (x16.d(sbaVar5, pba.c)) {
                                                            E(blVar, blVar.A(i29), 2048, num7, 8);
                                                            E(blVar, blVar.A(i29), 2048, num8, 8);
                                                        } else {
                                                            sbaVar2 = pba.J;
                                                            arrayList4 = arrayList4;
                                                            if (x16.d(sbaVar5, sbaVar2)) {
                                                                dr7Var5 = dr7Var5;
                                                                objG6 = dr7Var5.g(pba.z);
                                                                if (objG6 == null) {
                                                                    objG6 = null;
                                                                }
                                                                bg9Var = (bg9) objG6;
                                                                if (bg9Var == null) {
                                                                    kbaVar2 = kbaVar3;
                                                                    i27 = i27;
                                                                    yg6Var3 = yg6Var3;
                                                                    E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                    E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                } else {
                                                                    objG7 = dr7Var5.g(sbaVar2);
                                                                    if (objG7 == null) {
                                                                        objG7 = null;
                                                                    }
                                                                    if (x16.d(objG7, Boolean.TRUE)) {
                                                                        accessibilityEventO = blVar.o(blVar.A(i29), 4);
                                                                        yg6Var3 = yg6Var3;
                                                                        kba kbaVar6 = new kba(kbaVar3.a, true, yg6Var3, fbaVar4);
                                                                        objG8 = kbaVar6.k().a.g(pba.a);
                                                                        if (objG8 == null) {
                                                                            objG8 = null;
                                                                        }
                                                                        List list6 = (List) objG8;
                                                                        kbaVar2 = kbaVar3;
                                                                        if (list6 != null) {
                                                                        }
                                                                        objG9 = kbaVar6.k().a.g(pba.C);
                                                                        if (objG9 == null) {
                                                                            objG9 = null;
                                                                        }
                                                                        list = (List) objG9;
                                                                        i27 = i27;
                                                                        if (list != null) {
                                                                            strA2 = er6.a(list, ",", null, 62);
                                                                        } else {
                                                                            strA2 = null;
                                                                        }
                                                                        if (strA != null) {
                                                                            accessibilityEventO.setContentDescription(strA);
                                                                        }
                                                                        if (strA2 != null) {
                                                                            accessibilityEventO.getText().add(strA2);
                                                                        }
                                                                        blVar.C(accessibilityEventO);
                                                                    } else {
                                                                        kbaVar2 = kbaVar3;
                                                                        i27 = i27;
                                                                        yg6Var3 = yg6Var3;
                                                                        E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                    }
                                                                }
                                                            } else {
                                                                i27 = i27;
                                                                yg6Var3 = yg6Var3;
                                                                dr7Var5 = dr7Var5;
                                                                kbaVar2 = kbaVar3;
                                                                if (x16.d(sbaVar5, pba.a)) {
                                                                    int iA3 = blVar.A(i29);
                                                                    obj2.getClass();
                                                                    blVar.D(iA3, 2048, 4, (List) obj2);
                                                                } else {
                                                                    sbaVar3 = pba.G;
                                                                    str = "";
                                                                    if (x16.d(sbaVar5, sbaVar3)) {
                                                                        if (dr7Var5.c(eba.k)) {
                                                                            objG4 = dr7Var3.g(sbaVar3);
                                                                            if (objG4 == null) {
                                                                                objG4 = null;
                                                                            }
                                                                            ouVar2 = (ou) objG4;
                                                                            if (ouVar2 == null) {
                                                                                ouVar2 = "";
                                                                            }
                                                                            objG5 = dr7Var5.g(sbaVar3);
                                                                            if (objG5 == null) {
                                                                                objG5 = null;
                                                                            }
                                                                            charSequence = (ou) objG5;
                                                                            if (charSequence == null) {
                                                                                charSequence = "";
                                                                            }
                                                                            charSequenceP = P(charSequence);
                                                                            length = ouVar2.length();
                                                                            length2 = charSequence.length();
                                                                            if (length > length2) {
                                                                                i17 = length2;
                                                                            } else {
                                                                                i17 = length;
                                                                            }
                                                                            num6 = num8;
                                                                            i18 = 0;
                                                                            while (true) {
                                                                                num7 = num7;
                                                                                if (i18 < i17) {
                                                                                    i19 = length;
                                                                                    break;
                                                                                }
                                                                                i19 = length;
                                                                                if (ouVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                    break;
                                                                                    break;
                                                                                } else {
                                                                                    i18++;
                                                                                    length = i19;
                                                                                    num7 = num7;
                                                                                }
                                                                            }
                                                                            i20 = 0;
                                                                            while (true) {
                                                                                if (i20 < i17 - i18) {
                                                                                    i21 = i20;
                                                                                    break;
                                                                                }
                                                                                i21 = i20;
                                                                                if (ouVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                i20 = i21 + 1;
                                                                            }
                                                                            int i311 = (i19 - i21) - i18;
                                                                            int i46 = (length2 - i21) - i18;
                                                                            sba sbaVar10 = pba.L;
                                                                            boolean zC7 = dr7Var3.c(sbaVar10);
                                                                            boolean zC8 = dr7Var5.c(sbaVar10);
                                                                            zC = dr7Var3.c(pba.G);
                                                                            if (zC) {
                                                                                z6 = false;
                                                                            } else {
                                                                                z6 = false;
                                                                            }
                                                                            if (zC) {
                                                                                z7 = false;
                                                                            } else {
                                                                                z7 = false;
                                                                            }
                                                                            if (z6) {
                                                                                i12 = i29;
                                                                                num8 = num6;
                                                                                accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                            } else {
                                                                                i12 = i29;
                                                                                num8 = num6;
                                                                                accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                            }
                                                                            accessibilityEventP.setClassName("android.widget.EditText");
                                                                            blVar.C(accessibilityEventP);
                                                                            if (z6) {
                                                                                long j10 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                accessibilityEventP.setFromIndex((int) (j10 >> 32));
                                                                                accessibilityEventP.setToIndex((int) (j10 & 4294967295L));
                                                                                blVar.C(accessibilityEventP);
                                                                            } else {
                                                                                long j11 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                accessibilityEventP.setFromIndex((int) (j11 >> 32));
                                                                                accessibilityEventP.setToIndex((int) (j11 & 4294967295L));
                                                                                blVar.C(accessibilityEventP);
                                                                            }
                                                                        } else {
                                                                            i12 = i29;
                                                                            dr7Var3 = dr7Var3;
                                                                            num7 = num7;
                                                                            E(blVar, blVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                        }
                                                                        num5 = num8;
                                                                        i11 = i38;
                                                                    } else {
                                                                        i12 = i29;
                                                                        dr7Var3 = dr7Var3;
                                                                        num7 = num7;
                                                                        i11 = i38;
                                                                        sbaVar4 = pba.H;
                                                                        if (x16.d(sbaVar5, sbaVar4)) {
                                                                            objG3 = dr7Var5.g(sbaVar3);
                                                                            if (objG3 == null) {
                                                                                objG3 = null;
                                                                            }
                                                                            ouVar = (ou) objG3;
                                                                            if (ouVar != null) {
                                                                                str = str2;
                                                                            }
                                                                            long j12 = ((ukb) fbaVar4.f(sbaVar4)).a;
                                                                            num5 = num8;
                                                                            blVar = this;
                                                                            blVar.C(blVar.p(blVar.A(i12), Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) (j12 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                            blVar.G(i34);
                                                                        } else {
                                                                            num5 = num8;
                                                                            i14 = i34;
                                                                            if (x16.d(sbaVar5, sbaVar6)) {
                                                                                i34 = i14;
                                                                                blVar.w(yg6Var3);
                                                                                size = arrayList3.size();
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 >= size) {
                                                                                        h1aVar2 = null;
                                                                                        break;
                                                                                    } else {
                                                                                        if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                            h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                            break;
                                                                                        }
                                                                                        i15++;
                                                                                    }
                                                                                }
                                                                                h1aVar2.getClass();
                                                                                objG = dr7Var5.g(sbaVar6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                h1aVar2.e = (p0a) objG;
                                                                                objG2 = dr7Var5.g(pba.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                h1aVar2.f = (p0a) objG2;
                                                                                if (h1aVar2.b.contains(h1aVar2)) {
                                                                                    i30 = i30;
                                                                                } else {
                                                                                    i30 = i30;
                                                                                    blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                }
                                                                            } else {
                                                                                i34 = i14;
                                                                                blVar.w(yg6Var3);
                                                                                size = arrayList3.size();
                                                                                i15 = 0;
                                                                                while (true) {
                                                                                    if (i15 >= size) {
                                                                                        h1aVar2 = null;
                                                                                        break;
                                                                                    } else {
                                                                                        if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                            h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                            break;
                                                                                        }
                                                                                        i15++;
                                                                                    }
                                                                                }
                                                                                h1aVar2.getClass();
                                                                                objG = dr7Var5.g(sbaVar6);
                                                                                if (objG == null) {
                                                                                    objG = null;
                                                                                }
                                                                                h1aVar2.e = (p0a) objG;
                                                                                objG2 = dr7Var5.g(pba.w);
                                                                                if (objG2 == null) {
                                                                                    objG2 = null;
                                                                                }
                                                                                h1aVar2.f = (p0a) objG2;
                                                                                if (h1aVar2.b.contains(h1aVar2)) {
                                                                                    i30 = i30;
                                                                                } else {
                                                                                    i30 = i30;
                                                                                    blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            num5 = num8;
                                                            i12 = i29;
                                                            dr7Var3 = dr7Var3;
                                                            num7 = num7;
                                                            i11 = i38;
                                                        }
                                                    }
                                                    i11 = i38;
                                                } else {
                                                    objG10 = dr7Var3.g(sbaVar5);
                                                    if (objG10 == null) {
                                                        objG10 = null;
                                                    }
                                                    if (!x16.d(obj2, objG10)) {
                                                        sbaVar = pba.d;
                                                        if (x16.d(sbaVar5, sbaVar)) {
                                                            obj2.getClass();
                                                            str3 = (String) obj2;
                                                            zC2 = dr7Var3.c(sbaVar);
                                                            i22 = i31;
                                                            if (zC2) {
                                                                blVar.F(i29, i22, str3);
                                                            }
                                                        } else {
                                                            i13 = i31;
                                                            if (x16.d(sbaVar5, pba.b)) {
                                                                E(blVar, blVar.A(i29), 2048, num7, i13);
                                                                E(blVar, blVar.A(i29), 2048, num8, i13);
                                                            } else if (x16.d(sbaVar5, pba.K)) {
                                                                E(blVar, blVar.A(i29), 2048, 8192, 8);
                                                                E(blVar, blVar.A(i29), 2048, num8, 8);
                                                            } else if (x16.d(sbaVar5, pba.M)) {
                                                                E(blVar, blVar.A(i29), 2048, 3072, 8);
                                                            } else if (x16.d(sbaVar5, pba.c)) {
                                                                E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                E(blVar, blVar.A(i29), 2048, num8, 8);
                                                            } else {
                                                                sbaVar2 = pba.J;
                                                                arrayList4 = arrayList4;
                                                                if (x16.d(sbaVar5, sbaVar2)) {
                                                                    dr7Var5 = dr7Var5;
                                                                    objG6 = dr7Var5.g(pba.z);
                                                                    if (objG6 == null) {
                                                                        objG6 = null;
                                                                    }
                                                                    bg9Var = (bg9) objG6;
                                                                    if (bg9Var == null) {
                                                                        kbaVar2 = kbaVar3;
                                                                        i27 = i27;
                                                                        yg6Var3 = yg6Var3;
                                                                        E(blVar, blVar.A(i29), 2048, num7, 8);
                                                                        E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                    } else {
                                                                        objG7 = dr7Var5.g(sbaVar2);
                                                                        if (objG7 == null) {
                                                                            objG7 = null;
                                                                        }
                                                                        if (x16.d(objG7, Boolean.TRUE)) {
                                                                            accessibilityEventO = blVar.o(blVar.A(i29), 4);
                                                                            yg6Var3 = yg6Var3;
                                                                            kba kbaVar7 = new kba(kbaVar3.a, true, yg6Var3, fbaVar4);
                                                                            objG8 = kbaVar7.k().a.g(pba.a);
                                                                            if (objG8 == null) {
                                                                                objG8 = null;
                                                                            }
                                                                            List list7 = (List) objG8;
                                                                            kbaVar2 = kbaVar3;
                                                                            if (list7 != null) {
                                                                            }
                                                                            objG9 = kbaVar7.k().a.g(pba.C);
                                                                            if (objG9 == null) {
                                                                                objG9 = null;
                                                                            }
                                                                            list = (List) objG9;
                                                                            i27 = i27;
                                                                            if (list != null) {
                                                                                strA2 = er6.a(list, ",", null, 62);
                                                                            } else {
                                                                                strA2 = null;
                                                                            }
                                                                            if (strA != null) {
                                                                                accessibilityEventO.setContentDescription(strA);
                                                                            }
                                                                            if (strA2 != null) {
                                                                                accessibilityEventO.getText().add(strA2);
                                                                            }
                                                                            blVar.C(accessibilityEventO);
                                                                        } else {
                                                                            kbaVar2 = kbaVar3;
                                                                            i27 = i27;
                                                                            yg6Var3 = yg6Var3;
                                                                            E(blVar, blVar.A(i29), 2048, num8, 8);
                                                                        }
                                                                    }
                                                                } else {
                                                                    i27 = i27;
                                                                    yg6Var3 = yg6Var3;
                                                                    dr7Var5 = dr7Var5;
                                                                    kbaVar2 = kbaVar3;
                                                                    if (x16.d(sbaVar5, pba.a)) {
                                                                        int iA4 = blVar.A(i29);
                                                                        obj2.getClass();
                                                                        blVar.D(iA4, 2048, 4, (List) obj2);
                                                                    } else {
                                                                        sbaVar3 = pba.G;
                                                                        str = "";
                                                                        if (x16.d(sbaVar5, sbaVar3)) {
                                                                            if (dr7Var5.c(eba.k)) {
                                                                                objG4 = dr7Var3.g(sbaVar3);
                                                                                if (objG4 == null) {
                                                                                    objG4 = null;
                                                                                }
                                                                                ouVar2 = (ou) objG4;
                                                                                if (ouVar2 == null) {
                                                                                    ouVar2 = "";
                                                                                }
                                                                                objG5 = dr7Var5.g(sbaVar3);
                                                                                if (objG5 == null) {
                                                                                    objG5 = null;
                                                                                }
                                                                                charSequence = (ou) objG5;
                                                                                if (charSequence == null) {
                                                                                    charSequence = "";
                                                                                }
                                                                                charSequenceP = P(charSequence);
                                                                                length = ouVar2.length();
                                                                                length2 = charSequence.length();
                                                                                if (length > length2) {
                                                                                    i17 = length2;
                                                                                } else {
                                                                                    i17 = length;
                                                                                }
                                                                                num6 = num8;
                                                                                i18 = 0;
                                                                                while (true) {
                                                                                    num7 = num7;
                                                                                    if (i18 < i17) {
                                                                                        i19 = length;
                                                                                        break;
                                                                                    }
                                                                                    i19 = length;
                                                                                    if (ouVar2.charAt(i18) != charSequence.charAt(i18)) {
                                                                                        break;
                                                                                        break;
                                                                                    } else {
                                                                                        i18++;
                                                                                        length = i19;
                                                                                        num7 = num7;
                                                                                    }
                                                                                }
                                                                                i20 = 0;
                                                                                while (true) {
                                                                                    if (i20 < i17 - i18) {
                                                                                        i21 = i20;
                                                                                        break;
                                                                                    }
                                                                                    i21 = i20;
                                                                                    if (ouVar2.charAt((i19 - 1) - i20) != charSequence.charAt((length2 - 1) - i21)) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i20 = i21 + 1;
                                                                                }
                                                                                int i312 = (i19 - i21) - i18;
                                                                                int i47 = (length2 - i21) - i18;
                                                                                sba sbaVar11 = pba.L;
                                                                                boolean zC9 = dr7Var3.c(sbaVar11);
                                                                                boolean zC10 = dr7Var5.c(sbaVar11);
                                                                                zC = dr7Var3.c(pba.G);
                                                                                if (zC) {
                                                                                    z6 = false;
                                                                                } else {
                                                                                    z6 = false;
                                                                                }
                                                                                if (zC) {
                                                                                    z7 = false;
                                                                                } else {
                                                                                    z7 = false;
                                                                                }
                                                                                if (z6) {
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                    accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                } else {
                                                                                    i12 = i29;
                                                                                    num8 = num6;
                                                                                    accessibilityEventP = blVar.p(blVar.A(i29), num8, num6, Integer.valueOf(length2), charSequenceP);
                                                                                }
                                                                                accessibilityEventP.setClassName("android.widget.EditText");
                                                                                blVar.C(accessibilityEventP);
                                                                                if (z6) {
                                                                                    long j13 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j13 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j13 & 4294967295L));
                                                                                    blVar.C(accessibilityEventP);
                                                                                } else {
                                                                                    long j14 = ((ukb) fbaVar4.f(pba.H)).a;
                                                                                    accessibilityEventP.setFromIndex((int) (j14 >> 32));
                                                                                    accessibilityEventP.setToIndex((int) (j14 & 4294967295L));
                                                                                    blVar.C(accessibilityEventP);
                                                                                }
                                                                            } else {
                                                                                i12 = i29;
                                                                                dr7Var3 = dr7Var3;
                                                                                num7 = num7;
                                                                                E(blVar, blVar.A(i12), 2048, Integer.valueOf(i30), 8);
                                                                            }
                                                                            num5 = num8;
                                                                            i11 = i38;
                                                                        } else {
                                                                            i12 = i29;
                                                                            dr7Var3 = dr7Var3;
                                                                            num7 = num7;
                                                                            i11 = i38;
                                                                            sbaVar4 = pba.H;
                                                                            if (x16.d(sbaVar5, sbaVar4)) {
                                                                                objG3 = dr7Var5.g(sbaVar3);
                                                                                if (objG3 == null) {
                                                                                    objG3 = null;
                                                                                }
                                                                                ouVar = (ou) objG3;
                                                                                if (ouVar != null) {
                                                                                    str = str2;
                                                                                }
                                                                                long j15 = ((ukb) fbaVar4.f(sbaVar4)).a;
                                                                                num5 = num8;
                                                                                blVar = this;
                                                                                blVar.C(blVar.p(blVar.A(i12), Integer.valueOf((int) (j15 >> 32)), Integer.valueOf((int) (j15 & 4294967295L)), Integer.valueOf(str.length()), P(str)));
                                                                                blVar.G(i34);
                                                                            } else {
                                                                                num5 = num8;
                                                                                i14 = i34;
                                                                                if (x16.d(sbaVar5, sbaVar6)) {
                                                                                    i34 = i14;
                                                                                    blVar.w(yg6Var3);
                                                                                    size = arrayList3.size();
                                                                                    i15 = 0;
                                                                                    while (true) {
                                                                                        if (i15 >= size) {
                                                                                            h1aVar2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                                h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                                break;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                    h1aVar2.getClass();
                                                                                    objG = dr7Var5.g(sbaVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    h1aVar2.e = (p0a) objG;
                                                                                    objG2 = dr7Var5.g(pba.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    h1aVar2.f = (p0a) objG2;
                                                                                    if (h1aVar2.b.contains(h1aVar2)) {
                                                                                        i30 = i30;
                                                                                    } else {
                                                                                        i30 = i30;
                                                                                        blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                    }
                                                                                } else {
                                                                                    i34 = i14;
                                                                                    blVar.w(yg6Var3);
                                                                                    size = arrayList3.size();
                                                                                    i15 = 0;
                                                                                    while (true) {
                                                                                        if (i15 >= size) {
                                                                                            h1aVar2 = null;
                                                                                            break;
                                                                                        } else {
                                                                                            if (((h1a) arrayList3.get(i15)).a == i12) {
                                                                                                h1aVar2 = (h1a) arrayList3.get(i15);
                                                                                                break;
                                                                                            }
                                                                                            i15++;
                                                                                        }
                                                                                    }
                                                                                    h1aVar2.getClass();
                                                                                    objG = dr7Var5.g(sbaVar6);
                                                                                    if (objG == null) {
                                                                                        objG = null;
                                                                                    }
                                                                                    h1aVar2.e = (p0a) objG;
                                                                                    objG2 = dr7Var5.g(pba.w);
                                                                                    if (objG2 == null) {
                                                                                        objG2 = null;
                                                                                    }
                                                                                    h1aVar2.f = (p0a) objG2;
                                                                                    if (h1aVar2.b.contains(h1aVar2)) {
                                                                                        i30 = i30;
                                                                                    } else {
                                                                                        i30 = i30;
                                                                                        blVar.d.getSnapshotObserver().a.d(h1aVar2, blVar.a2, new nk(i30, h1aVar2, blVar));
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                num5 = num8;
                                                                i12 = i29;
                                                                dr7Var3 = dr7Var3;
                                                                num7 = num7;
                                                                i11 = i38;
                                                            }
                                                        }
                                                    }
                                                    i11 = i38;
                                                }
                                                i36 = i10 + 1;
                                                i30 = i30;
                                                i31 = 8;
                                                i29 = i12;
                                                yg6Var3 = yg6Var3;
                                                dr7Var3 = dr7Var3;
                                                i27 = i27;
                                                kbaVar3 = kbaVar2;
                                                fbaVar3 = fbaVar2;
                                                dr7Var5 = dr7Var5;
                                                j4 = j >> 8;
                                                length4 = i11;
                                                num8 = num5;
                                                arrayList4 = arrayList4;
                                                num7 = num7;
                                            } else {
                                                fbaVar2 = fbaVar3;
                                                i10 = i36;
                                                j = j4;
                                                i11 = length4;
                                            }
                                            num5 = num8;
                                            dr7Var3 = dr7Var3;
                                            kbaVar2 = kbaVar3;
                                            i12 = i29;
                                            i36 = i10 + 1;
                                            i30 = i30;
                                            i31 = 8;
                                            i29 = i12;
                                            yg6Var3 = yg6Var3;
                                            dr7Var3 = dr7Var3;
                                            i27 = i27;
                                            kbaVar3 = kbaVar2;
                                            fbaVar3 = fbaVar2;
                                            dr7Var5 = dr7Var5;
                                            j4 = j >> 8;
                                            length4 = i11;
                                            num8 = num5;
                                            arrayList4 = arrayList4;
                                            num7 = num7;
                                        }
                                        fbaVar = fbaVar3;
                                        num3 = num7;
                                        arrayList2 = arrayList4;
                                        i7 = i27;
                                        i4 = i30;
                                        yg6Var = yg6Var3;
                                        dr7Var = dr7Var5;
                                        z = true;
                                        i9 = length4;
                                        num4 = num8;
                                        dr7Var2 = dr7Var3;
                                        kbaVar = kbaVar3;
                                        i8 = i29;
                                        if (i35 != i31) {
                                            break;
                                        }
                                    } else {
                                        fbaVar = fbaVar3;
                                        num3 = num7;
                                        arrayList2 = arrayList4;
                                        i7 = i27;
                                        i4 = i30;
                                        yg6Var = yg6Var3;
                                        dr7Var = dr7Var5;
                                        z = true;
                                        i9 = length4;
                                        num4 = num8;
                                        dr7Var2 = dr7Var3;
                                        kbaVar = kbaVar3;
                                        i8 = i29;
                                    }
                                    int i48 = i33;
                                    if (i48 == i9) {
                                        break;
                                    }
                                    i33 = i48 + 1;
                                    i30 = i4;
                                    length4 = i9;
                                    num8 = num4;
                                    i29 = i8;
                                    yg6Var3 = yg6Var;
                                    dr7Var4 = dr7Var;
                                    dr7Var3 = dr7Var2;
                                    i27 = i7;
                                    i32 = i34;
                                    kbaVar3 = kbaVar;
                                    fbaVar3 = fbaVar;
                                    arrayList4 = arrayList2;
                                    num7 = num3;
                                    i31 = 8;
                                }
                            } else {
                                fbaVar = fbaVar3;
                                num3 = num7;
                                arrayList2 = arrayList4;
                                kbaVar = kbaVar3;
                                i7 = i27;
                                i4 = i30;
                                z = true;
                                num4 = num8;
                                i8 = i29;
                                z2 = false;
                            }
                            if (!z2) {
                                Iterator it = fbaVar.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (!kbaVar.k().a.c((sba) ((Map.Entry) it.next()).getKey())) {
                                        z3 = z;
                                        break;
                                    }
                                }
                                z2 = z3;
                            }
                            if (z2) {
                                i6 = 8;
                                E(blVar, blVar.A(i8), 2048, num4, 8);
                            } else {
                                i6 = 8;
                            }
                        }
                    } else {
                        i3 = i28;
                        num3 = num7;
                        arrayList2 = arrayList4;
                        iArr2 = iArr3;
                        jArr2 = jArr3;
                        i4 = i23;
                        i5 = length3;
                        i6 = i26;
                        i7 = i27;
                        num4 = num8;
                    }
                    j3 >>= i6;
                    i28 = i3 + 1;
                    gw5Var2 = gw5Var;
                    i23 = i4;
                    num8 = num4;
                    i26 = i6;
                    i27 = i7;
                    iArr3 = iArr2;
                    jArr3 = jArr2;
                    length3 = i5;
                    arrayList4 = arrayList2;
                    num7 = num3;
                }
                num = num7;
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i = i23;
                int i49 = length3;
                num2 = num8;
                if (i27 != i26) {
                    return;
                } else {
                    i2 = i49;
                }
            } else {
                num = num7;
                arrayList = arrayList4;
                iArr = iArr3;
                jArr = jArr3;
                i = i23;
                num2 = num8;
                i2 = length3;
            }
            if (i25 == i2) {
                return;
            }
            i24 = i25 + 1;
            gw5Var2 = gw5Var;
            length3 = i2;
            i23 = i;
            num8 = num2;
            iArr3 = iArr;
            jArr3 = jArr;
            arrayList4 = arrayList;
            num7 = num;
        }
    }

    public final void I(yg6 yg6Var, cq7 cq7Var) {
        fba fbaVarY;
        if (yg6Var.I() && !this.d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(yg6Var)) {
            yg6 yg6Var2 = null;
            if (!yg6Var.T1.f(8)) {
                yg6Var = yg6Var.w();
                while (true) {
                    if (yg6Var == null) {
                        yg6Var = null;
                        break;
                    } else if (yg6Var.T1.f(8)) {
                        break;
                    } else {
                        yg6Var = yg6Var.w();
                    }
                }
            }
            if (yg6Var == null || (fbaVarY = yg6Var.y()) == null) {
                return;
            }
            if (!fbaVarY.c) {
                for (yg6 yg6VarW = yg6Var.w(); yg6VarW != null; yg6VarW = yg6VarW.w()) {
                    fba fbaVarY2 = yg6VarW.y();
                    if (fbaVarY2 != null && fbaVarY2.c) {
                        yg6Var2 = yg6VarW;
                        break;
                    }
                }
                if (yg6Var2 != null) {
                    yg6Var = yg6Var2;
                }
            }
            int i = yg6Var.b;
            if (cq7Var.a(i)) {
                E(this, A(i), 2048, 1, 8);
            }
        }
    }

    public final void J(yg6 yg6Var) {
        if (yg6Var.I() && !this.d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(yg6Var)) {
            int i = yg6Var.b;
            p0a p0aVar = (p0a) this.D1.b(i);
            p0a p0aVar2 = (p0a) this.E1.b(i);
            if (p0aVar == null && p0aVar2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventO = o(i, 4096);
            if (p0aVar != null) {
                accessibilityEventO.setScrollX((int) ((Number) p0aVar.a.invoke()).floatValue());
                accessibilityEventO.setMaxScrollX((int) ((Number) p0aVar.b.invoke()).floatValue());
            }
            if (p0aVar2 != null) {
                accessibilityEventO.setScrollY((int) ((Number) p0aVar2.a.invoke()).floatValue());
                accessibilityEventO.setMaxScrollY((int) ((Number) p0aVar2.b.invoke()).floatValue());
            }
            C(accessibilityEventO);
        }
    }

    public final boolean K(kba kbaVar, int i, int i2, boolean z) {
        String strT;
        fba fbaVar = kbaVar.d;
        int i3 = kbaVar.f;
        sba sbaVar = eba.j;
        if (fbaVar.a.c(sbaVar) && w16.e(kbaVar)) {
            Function3 function3 = (Function3) ((v4) kbaVar.d.f(sbaVar)).b;
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.H1) && (strT = t(kbaVar)) != null) {
            if (i < 0 || i != i2 || i2 > strT.length()) {
                i = -1;
            }
            this.H1 = i;
            boolean z2 = strT.length() > 0;
            C(p(A(i3), z2 ? Integer.valueOf(this.H1) : null, z2 ? Integer.valueOf(this.H1) : null, z2 ? Integer.valueOf(strT.length()) : null, strT));
            G(i3);
            return true;
        }
        return false;
    }

    public final Rect M(float f, float f2, float f3, float f4) {
        long jFloatToRawIntBits = Float.floatToRawIntBits(f);
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        vk vkVar = this.d;
        long jR = vkVar.r(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
        long jR2 = vkVar.r((((long) Float.floatToRawIntBits(f4)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (jR >> 32);
        int i2 = (int) (jR2 >> 32);
        int i3 = (int) (jR & 4294967295L);
        int i4 = (int) (jR2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Q() {
        long j;
        long j2;
        long j3;
        char c;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        int iNumberOfTrailingZeros;
        char c2;
        lba lbaVar;
        cq7 cq7Var = new cq7();
        cq7 cq7Var2 = this.O1;
        int[] iArr = cq7Var2.b;
        long[] jArr3 = cq7Var2.a;
        int length = jArr3.length - 2;
        bq7 bq7Var = this.U1;
        int i2 = 8;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j5 = jArr3[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j5 & 255) < 128) {
                            int i6 = iArr[(i3 << 3) + i5];
                            c2 = c3;
                            mba mbaVar = (mba) s().b(i6);
                            Object obj = null;
                            kba kbaVar = mbaVar != null ? mbaVar.a : null;
                            if (kbaVar != null) {
                                if (!kbaVar.d.a.c(pba.d)) {
                                    cq7Var.a(i6);
                                    lbaVar = (lba) bq7Var.b(i6);
                                    if (lbaVar != null) {
                                        Object objG = lbaVar.a.a.g(pba.d);
                                        obj = (String) (objG != null ? objG : null);
                                    }
                                    F(i6, 32, obj);
                                }
                            } else {
                                cq7Var.a(i6);
                                lbaVar = (lba) bq7Var.b(i6);
                                if (lbaVar != null) {
                                    Object objG2 = lbaVar.a.a.g(pba.d);
                                    obj = (String) (objG2 != null ? objG2 : null);
                                }
                                F(i6, 32, obj);
                            }
                        } else {
                            c2 = c3;
                        }
                        j5 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        int[] iArr2 = cq7Var.b;
        long[] jArr4 = cq7Var.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i7 = 0;
            while (true) {
                long j6 = jArr4[i7];
                if ((((~j6) << c) & j6 & j3) != j3) {
                    int i8 = 8 - ((~(i7 - length2)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j6 & j2) < j) {
                            int i10 = iArr2[(i7 << 3) + i9];
                            int iHashCode = Integer.hashCode(i10) * (-862048943);
                            int i11 = iHashCode ^ (iHashCode << 16);
                            int i12 = i11 & 127;
                            int i13 = cq7Var2.c;
                            int i14 = (i11 >>> 7) & i13;
                            i = i2;
                            int i15 = 0;
                            while (true) {
                                long[] jArr5 = cq7Var2.a;
                                int i16 = i14 >> 3;
                                jArr2 = jArr4;
                                int i17 = (i14 & 7) << 3;
                                j4 = j6;
                                long j7 = (jArr5[i16] >>> i17) | ((jArr5[i16 + 1] << (64 - i17)) & ((-i17) >> 63));
                                int i18 = i13;
                                long j8 = (((long) i12) * 72340172838076673L) ^ j7;
                                long j9 = (j8 - 72340172838076673L) & (~j8) & j3;
                                while (j9 != 0) {
                                    iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i19 = i18;
                                    if (cq7Var2.b[iNumberOfTrailingZeros] == i10) {
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i18 = i19;
                                }
                                int i20 = i18;
                                if ((j7 & ((~j7) << 6) & j3) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i15 += 8;
                                i14 = (i14 + i15) & i20;
                                jArr4 = jArr2;
                                i13 = i20;
                                j6 = j4;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                cq7Var2.g(i21);
                            }
                        } else {
                            jArr2 = jArr4;
                            j4 = j6;
                            i = i2;
                        }
                        j6 = j4 >> i;
                        i9++;
                        i2 = i;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    if (i8 != i2) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                }
                if (i7 == length2) {
                    break;
                }
                i7++;
                jArr4 = jArr;
                i2 = 8;
            }
        }
        bq7Var.c();
        gw5 gw5VarS = s();
        int[] iArr3 = gw5VarS.b;
        Object[] objArr = gw5VarS.c;
        long[] jArr6 = gw5VarS.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i22 = 0;
            while (true) {
                long j10 = jArr6[i22];
                if ((((~j10) << c) & j10 & j3) != j3) {
                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                    for (int i24 = 0; i24 < i23; i24++) {
                        if ((j10 & j2) < j) {
                            int i25 = (i22 << 3) + i24;
                            int i26 = iArr3[i25];
                            kba kbaVar2 = ((mba) objArr[i25]).a;
                            fba fbaVar = kbaVar2.d;
                            sba sbaVar = pba.d;
                            if (fbaVar.a.c(sbaVar) && cq7Var2.a(i26)) {
                                F(i26, 16, (String) kbaVar2.d.f(sbaVar));
                            }
                            bq7Var.i(i26, new lba(kbaVar2, s()));
                        }
                        j10 >>= 8;
                    }
                    if (i23 != 8) {
                        break;
                    }
                }
                if (i22 == length3) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.V1 = new lba(this.d.getSemanticsOwner().a(), s());
    }

    @Override // defpackage.y4
    public final p87 b(View view) {
        return this.Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(int i, n5 n5Var, String str, Bundle bundle) {
        kba kbaVar;
        q69 q69Var;
        vk vkVar;
        RectF rectF;
        q69 q69VarG;
        AccessibilityNodeInfo accessibilityNodeInfo = n5Var.a;
        mba mbaVar = (mba) s().b(i);
        if (mbaVar == null || (kbaVar = mbaVar.a) == null) {
            return;
        }
        yg6 yg6Var = kbaVar.c;
        fba fbaVar = kbaVar.d;
        dr7 dr7Var = fbaVar.a;
        String strT = t(kbaVar);
        if (x16.d(str, this.R1)) {
            int iD = this.P1.d(i);
            if (iD != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (x16.d(str, this.S1)) {
            int iD2 = this.Q1.d(i);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean zC = dr7Var.c(eba.a);
        vk vkVar2 = this.d;
        kz7 kz7Var = null;
        if (zC && bundle != null && x16.d(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i3 > 0 && i2 >= 0) {
                if (i2 < (strT != null ? strT.length() : Integer.MAX_VALUE)) {
                    jkb jkbVarE = t7e.e(fbaVar);
                    if (jkbVarE == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i4 = 0;
                    while (i4 < i3) {
                        int i5 = i2 + i4;
                        if (i5 >= jkbVarE.a.a.b.length()) {
                            arrayList.add(kz7Var);
                            i2 = i2;
                            i3 = i3;
                            vkVar = vkVar2;
                        } else {
                            q69 q69VarB = jkbVarE.b(i5);
                            kz7 kz7VarD = kbaVar.d();
                            long jN = 0;
                            if (kz7VarD != null) {
                                if (!kz7VarD.b1().B1) {
                                    kz7VarD = kz7Var;
                                }
                                if (kz7VarD != null) {
                                    jN = kz7VarD.N(0L);
                                }
                            }
                            q69 q69VarK = q69VarB.k(jN);
                            q69 q69VarG2 = kbaVar.g();
                            if (q69VarK.i(q69VarG2)) {
                                q69VarG = q69VarK.g(q69VarG2);
                            } else {
                                q69Var = kz7Var;
                            }
                            if (q69Var != 0) {
                                q69Var = q69VarG;
                                long jR = vkVar2.r((((long) Float.floatToRawIntBits(q69Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(q69Var.a)) << 32));
                                vkVar = vkVar2;
                                long jR2 = vkVar.r((((long) Float.floatToRawIntBits(q69Var.d)) & 4294967295L) | (((long) Float.floatToRawIntBits(q69Var.c)) << 32));
                                int i6 = (int) (jR >> 32);
                                int i7 = (int) (jR2 >> 32);
                                int i8 = (int) (jR & 4294967295L);
                                int i9 = (int) (jR2 & 4294967295L);
                                rectF = new RectF(Math.min(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.max(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7)), Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)));
                            } else {
                                q69Var = q69VarG;
                                vkVar = vkVar2;
                                rectF = null;
                            }
                            arrayList.add(rectF);
                        }
                        i4++;
                        i3 = i3;
                        vkVar2 = vkVar;
                        i2 = i2;
                        kz7Var = null;
                    }
                    accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        sba sbaVar = pba.A;
        if (dr7Var.c(sbaVar) && bundle != null && x16.d(str, "androidx.compose.ui.semantics.testTag")) {
            Object objG = dr7Var.g(sbaVar);
            String str2 = (String) (objG == null ? null : objG);
            if (str2 != null) {
                accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (x16.d(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo.getExtras().putInt(str, kbaVar.f);
            return;
        }
        if (x16.d(str, "androidx.compose.ui.semantics.shapeType")) {
            Object objG2 = dr7Var.g(pba.Q);
            bja bjaVar = (bja) (objG2 == null ? null : objG2);
            if (bjaVar != null) {
                Rect rect = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect);
                q69 q69VarU = u(kbaVar, rect, bjaVar);
                float f = q69VarU.b;
                float f2 = q69VarU.a;
                m1f m1fVarA = bjaVar.a(q69VarU.e(), yg6Var.N1, vkVar2.getDensity());
                if (m1fVarA instanceof f88) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(m1fVarA, f2, f));
                    return;
                } else if (m1fVarA instanceof g88) {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", L(m1fVarA, f2, f));
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", N(m1fVarA));
                    return;
                } else if (!(m1fVarA instanceof e88)) {
                    d21.g();
                    return;
                } else {
                    accessibilityNodeInfo.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", O(m1fVarA, f2, f));
                    return;
                }
            }
            return;
        }
        if (x16.d(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object objG3 = dr7Var.g(pba.Q);
            bja bjaVar2 = (bja) (objG3 == null ? null : objG3);
            if (bjaVar2 != null) {
                Rect rect2 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect2);
                q69 q69VarU2 = u(kbaVar, rect2, bjaVar2);
                Rect rectL = L(bjaVar2.a(q69VarU2.e(), yg6Var.N1, vkVar2.getDensity()), q69VarU2.a, q69VarU2.b);
                if (rectL != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectL);
                    return;
                }
                return;
            }
            return;
        }
        if (x16.d(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object objG4 = dr7Var.g(pba.Q);
            bja bjaVar3 = (bja) (objG4 == null ? null : objG4);
            if (bjaVar3 != null) {
                Rect rect3 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect3);
                float[] fArrN = N(bjaVar3.a(u(kbaVar, rect3, bjaVar3).e(), yg6Var.N1, vkVar2.getDensity()));
                if (fArrN != null) {
                    accessibilityNodeInfo.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrN);
                    return;
                }
                return;
            }
            return;
        }
        if (x16.d(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object objG5 = dr7Var.g(pba.Q);
            bja bjaVar4 = (bja) (objG5 == null ? null : objG5);
            if (bjaVar4 != null) {
                Rect rect4 = new Rect();
                accessibilityNodeInfo.getBoundsInScreen(rect4);
                q69 q69VarU3 = u(kbaVar, rect4, bjaVar4);
                Region regionO = O(bjaVar4.a(q69VarU3.e(), yg6Var.N1, vkVar2.getDensity()), q69VarU3.a, q69VarU3.b);
                if (regionO != null) {
                    accessibilityNodeInfo.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionO);
                }
            }
        }
    }

    public final Rect k(mba mbaVar) {
        mw5 mw5Var = mbaVar.b;
        return M(mw5Var.a, mw5Var.b, mw5Var.c, mw5Var.d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0078 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[Catch: all -> 0x0032, LOOP:0: B:33:0x007b->B:34:0x007d, LOOP_END, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002c, B:24:0x0056, B:28:0x0067, B:30:0x006f, B:32:0x0078, B:34:0x007d, B:35:0x008c, B:38:0x009b, B:39:0x00a2, B:20:0x0040, B:23:0x0047), top: B:46:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
    
        if (defpackage.k1f.c(r7, r0) == r5) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00bb -> B:14:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(defpackage.mc3 r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.yk
            if (r0 == 0) goto L13
            r0 = r11
            yk r0 = (defpackage.yk) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            yk r0 = new yk
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.c
            int r1 = r0.e
            r2 = 2
            c40 r3 = r10.J1
            r4 = 1
            af3 r5 = defpackage.af3.a
            if (r1 == 0) goto L44
            if (r1 == r4) goto L3c
            if (r1 != r2) goto L35
            m11 r1 = r0.b
            cq7 r6 = r0.a
            defpackage.ac5.d(r11)     // Catch: java.lang.Throwable -> L32
        L2f:
            r11 = r6
            r6 = r1
            goto L56
        L32:
            r10 = move-exception
            goto Lc4
        L35:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.in3.j(r10)
            r10 = 0
            return r10
        L3c:
            m11 r1 = r0.b
            cq7 r6 = r0.a
            defpackage.ac5.d(r11)     // Catch: java.lang.Throwable -> L32
            goto L67
        L44:
            defpackage.ac5.d(r11)
            cq7 r11 = new cq7     // Catch: java.lang.Throwable -> L32
            r11.<init>()     // Catch: java.lang.Throwable -> L32
            r11 r1 = r10.K1     // Catch: java.lang.Throwable -> L32
            r1.getClass()     // Catch: java.lang.Throwable -> L32
            m11 r6 = new m11     // Catch: java.lang.Throwable -> L32
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L32
        L56:
            r0.a = r11     // Catch: java.lang.Throwable -> L32
            r0.b = r6     // Catch: java.lang.Throwable -> L32
            r0.e = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r1 = r6.b(r0)     // Catch: java.lang.Throwable -> L32
            if (r1 != r5) goto L63
            goto Lbd
        L63:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L67:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L32
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto Lbe
            r1.c()     // Catch: java.lang.Throwable -> L32
            boolean r11 = r10.v()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto La2
            int r11 = r3.c     // Catch: java.lang.Throwable -> L32
            r7 = 0
        L7b:
            if (r7 >= r11) goto L8c
            java.lang.Object[] r8 = r3.b     // Catch: java.lang.Throwable -> L32
            r8 = r8[r7]     // Catch: java.lang.Throwable -> L32
            yg6 r8 = (defpackage.yg6) r8     // Catch: java.lang.Throwable -> L32
            r10.I(r8, r6)     // Catch: java.lang.Throwable -> L32
            r10.J(r8)     // Catch: java.lang.Throwable -> L32
            int r7 = r7 + 1
            goto L7b
        L8c:
            r6.b()     // Catch: java.lang.Throwable -> L32
            vk r11 = r10.d     // Catch: java.lang.Throwable -> L32
            android.os.Handler r11 = r11.getHandler()     // Catch: java.lang.Throwable -> L32
            boolean r7 = r10.W1     // Catch: java.lang.Throwable -> L32
            if (r7 != 0) goto La2
            if (r11 == 0) goto La2
            r10.W1 = r4     // Catch: java.lang.Throwable -> L32
            b2 r7 = r10.Y1     // Catch: java.lang.Throwable -> L32
            r11.post(r7)     // Catch: java.lang.Throwable -> L32
        La2:
            r3.clear()     // Catch: java.lang.Throwable -> L32
            bq7 r11 = r10.D1     // Catch: java.lang.Throwable -> L32
            r11.c()     // Catch: java.lang.Throwable -> L32
            bq7 r11 = r10.E1     // Catch: java.lang.Throwable -> L32
            r11.c()     // Catch: java.lang.Throwable -> L32
            long r7 = r10.X     // Catch: java.lang.Throwable -> L32
            r0.a = r6     // Catch: java.lang.Throwable -> L32
            r0.b = r1     // Catch: java.lang.Throwable -> L32
            r0.e = r2     // Catch: java.lang.Throwable -> L32
            java.lang.Object r11 = defpackage.k1f.c(r7, r0)     // Catch: java.lang.Throwable -> L32
            if (r11 != r5) goto L2f
        Lbd:
            return r5
        Lbe:
            r3.clear()
            kxb r10 = defpackage.kxb.a
            return r10
        Lc4:
            r3.clear()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl.l(mc3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    public final boolean m(int i, long j, boolean z) {
        sba sbaVar;
        int i2;
        if (x16.d(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            gw5 gw5VarS = s();
            if (!b28.c(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    sbaVar = pba.w;
                } else {
                    if (z) {
                        d21.g();
                        return false;
                    }
                    sbaVar = pba.v;
                }
                Object[] objArr = gw5VarS.c;
                long[] jArr = gw5VarS.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((j2 & 255) < 128) {
                                    mba mbaVar = (mba) objArr[(i3 << 3) + i6];
                                    mw5 mw5Var = mbaVar.b;
                                    i2 = i4;
                                    float f = mw5Var.a;
                                    float f2 = mw5Var.b;
                                    float f3 = mw5Var.c;
                                    float f4 = mw5Var.d;
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((fIntBitsToFloat2 < f4) & (fIntBitsToFloat >= f) & (fIntBitsToFloat < f3) & (fIntBitsToFloat2 >= f2)) {
                                        Object objG = mbaVar.a.d.a.g(sbaVar);
                                        if (objG == null) {
                                            objG = null;
                                        }
                                        p0a p0aVar = (p0a) objG;
                                        if (p0aVar != null) {
                                            boolean z3 = p0aVar.c;
                                            int i7 = z3 ? -i : i;
                                            if (i == 0 && z3) {
                                                i7 = -1;
                                            }
                                            kotlin.jvm.functions.Function0<Object> b75Var = p0aVar.a;
                                            if (i7 < 0) {
                                                if (((Number) b75Var.invoke()).floatValue() > 0.0f) {
                                                    z2 = true;
                                                }
                                            } else if (((Number) b75Var.invoke()).floatValue() < ((Number) p0aVar.b.invoke()).floatValue()) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (v()) {
                B(this.d.getSemanticsOwner().a(), this.V1);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                H(s());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    Q();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent o(int i, int i2) {
        mba mbaVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        vk vkVar = this.d;
        accessibilityEventObtain.setPackageName(vkVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(vkVar, i);
        if (v() && (mbaVar = (mba) s().b(i)) != null) {
            kba kbaVar = mbaVar.a;
            accessibilityEventObtain.setPassword(kbaVar.d.a.c(pba.L));
            Object objG = kbaVar.d.a.g(pba.o);
            if (objG == null) {
                objG = null;
            }
            boolean zD = x16.d(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                z4.m(accessibilityEventObtain, zD);
            }
        }
        return accessibilityEventObtain;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.Y = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.Y = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.g;
        if (accessibilityManager.isEnabled()) {
            this.Y = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.d.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.Y1);
        AccessibilityManager accessibilityManager = this.g;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final AccessibilityEvent p(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventO = o(i, 8192);
        if (num != null) {
            accessibilityEventO.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventO.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventO.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventO.getText().add(charSequence);
        }
        return accessibilityEventO;
    }

    public final int q(kba kbaVar) {
        fba fbaVar = kbaVar.d;
        if (!fbaVar.a.c(pba.a)) {
            sba sbaVar = pba.H;
            if (fbaVar.a.c(sbaVar)) {
                return (int) (((ukb) fbaVar.f(sbaVar)).a & 4294967295L);
            }
        }
        return this.H1;
    }

    public final int r(kba kbaVar) {
        fba fbaVar = kbaVar.d;
        if (!fbaVar.a.c(pba.a)) {
            sba sbaVar = pba.H;
            if (fbaVar.a.c(sbaVar)) {
                return (int) (((ukb) fbaVar.f(sbaVar)).a >> 32);
            }
        }
        return this.H1;
    }

    public final gw5 s() {
        if (this.L1) {
            this.L1 = false;
            vk vkVar = this.d;
            this.N1 = g0f.b(vkVar.getSemanticsOwner(), jb.z1);
            if (v()) {
                bq7 bq7Var = this.N1;
                Resources resources = vkVar.getContext().getResources();
                zp7 zp7Var = this.P1;
                zp7Var.a();
                zp7 zp7Var2 = this.Q1;
                zp7Var2.a();
                mba mbaVar = (mba) bq7Var.b(-1);
                kba kbaVar = mbaVar != null ? mbaVar.a : null;
                kbaVar.getClass();
                ArrayList arrayListB = uba.b(kbaVar, new fi(bq7Var, 3), new fi(resources, 4), at2.j(kbaVar));
                int i = 1;
                int size = arrayListB.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((kba) arrayListB.get(i - 1)).f;
                        int i3 = ((kba) arrayListB.get(i)).f;
                        zp7Var.f(i2, i3);
                        zp7Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.N1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:4:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:37:0x0078 BREAK  A[LOOP:0: B:4:0x0016->B:36:0x0075], SYNTHETIC] */
    public final q69 u(kba kbaVar, Rect rect, bja bjaVar) {
        zk zkVar = new zk(bjaVar);
        yg6 yg6Var = kbaVar.c;
        fl7 fl7Var = (fl7) yg6Var.T1.g;
        ly3 ly3Var = null;
        if ((fl7Var.d & 8) != 0) {
            loop0: while (fl7Var != null) {
                if ((fl7Var.c & 8) == 0) {
                    if ((fl7Var.d & 8) != 0) {
                        break;
                        break;
                    }
                    fl7Var = fl7Var.f;
                } else {
                    fl7 fl7VarE = fl7Var;
                    qr7 qr7Var = null;
                    while (fl7VarE != null) {
                        if (fl7VarE instanceof iba) {
                            ((iba) fl7VarE).J0(zkVar);
                            if (zkVar.a) {
                                ly3Var = fl7VarE;
                                break loop0;
                            }
                        } else if ((fl7VarE.c & 8) != 0 && (fl7VarE instanceof oy3)) {
                            int i = 0;
                            for (fl7 fl7Var2 = ((oy3) fl7VarE).D1; fl7Var2 != null; fl7Var2 = fl7Var2.f) {
                                if ((fl7Var2.c & 8) != 0) {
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
                    if ((fl7Var.d & 8) != 0) {
                        break;
                    }
                    fl7Var = fl7Var.f;
                }
            }
        }
        ly3 ly3Var2 = (iba) ly3Var;
        if (ly3Var2 == null || !((fl7) ly3Var2).a.B1) {
            return bge.c((kz7) yg6Var.T1.e, false);
        }
        kz7 kz7VarH = m1f.h(ly3Var2);
        q69 q69VarM = bge.f(kz7VarH).M(kz7VarH, false);
        Rect rectM = M(q69VarM.a, q69VarM.b, q69VarM.c, q69VarM.d);
        float f = rectM.left - rect.left;
        float f2 = rectM.top - rect.top;
        return new q69(f, f2, rectM.width() + f, rectM.height() + f2);
    }

    public final boolean v() {
        AccessibilityManager accessibilityManager = this.g;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.Y;
        if (enabledAccessibilityServiceList == null) {
            enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.Y = enabledAccessibilityServiceList;
        }
        return !enabledAccessibilityServiceList.isEmpty();
    }

    public final void w(yg6 yg6Var) {
        if (this.J1.add(yg6Var)) {
            this.K1.m(kxb.a);
        }
    }
}
