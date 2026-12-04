package defpackage;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.bumptech.glide.load.ImageHeaderParser.ImageType;
import com.bumptech.glide.load.resource.bitmap.a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l7d {
    /* JADX WARN: Code duplicated, block: B:84:0x04f0  */
    public static final void a(File file, gi0 gi0Var, Function1 function1, kotlin.jvm.functions.Function0<Object> b75Var, en7 en7Var, en7 en7Var2, Composer composer, int i) {
        final File file2;
        f95 f95Var;
        t13 t13Var;
        jr jrVar;
        u33 u33Var;
        boolean z;
        jr jrVar2;
        f95 f95Var2;
        long j;
        jr jrVar3;
        lr0 lr0Var;
        boolean z2;
        u33 u33Var2;
        aj5 aj5Var;
        boolean zI;
        Object objS;
        boolean z3;
        file.getClass();
        function1.getClass();
        b75Var.getClass();
        f95 f95Var3 = (f95) composer;
        f95Var3.g0(-1960178751);
        int i2 = i | (f95Var3.i(file) ? 4 : 2) | (f95Var3.i(gi0Var) ? 32 : 16) | (f95Var3.i(function1) ? 2048 : 1024) | (f95Var3.i(b75Var) ? 16384 : 8192) | (f95Var3.i(en7Var) ? 131072 : 65536) | (f95Var3.i(en7Var2) ? 1048576 : 524288);
        if (f95Var3.V(i2 & 1, (599187 & i2) != 599186)) {
            final Context context = (Context) f95Var3.k(AndroidCompositionLocals_androidKt.b);
            rq rqVar = (rq) f95Var3.k(w33.s);
            boolean zG = f95Var3.g(file);
            Object objS2 = f95Var3.S();
            aj5 aj5Var2 = h23.a;
            if (zG || objS2 == aj5Var2) {
                objS2 = j.f(null);
                f95Var3.o0(objS2);
            }
            androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) objS2;
            boolean zG2 = f95Var3.g(lr7Var) | f95Var3.i(file);
            Object objS3 = f95Var3.S();
            if (zG2 || objS3 == aj5Var2) {
                objS3 = new uq1(file, lr7Var, (kotlin.coroutines.Continuation<Object>) null);
                f95Var3.o0(objS3);
            }
            jee.e((kotlin.jvm.functions.Function2<Object, Object, Object>) objS3, f95Var3, file);
            long j2 = gt2.e;
            long jB = c52.B(gi0Var, "surfaceCard", j2, rdc.a());
            jw4 jw4Var = doa.c;
            Modifier modifierD = fzc.d(jw4Var, jB, hxe.a);
            long j3 = jB;
            lr0 lr0Var2 = aj5.b;
            bd7 bd7VarC = sx0.c(lr0Var2, false);
            int iHashCode = Long.hashCode(f95Var3.T);
            qh8 qh8VarM = f95Var3.m();
            Modifier modifierF = sxe.f(f95Var3, modifierD);
            b23.r.getClass();
            u33 u33Var3 = a23.b;
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var3);
            } else {
                f95Var3.r0();
            }
            jr jrVar4 = a23.f;
            gre.f(jrVar4, f95Var3, bd7VarC);
            jr jrVar5 = a23.e;
            gre.f(jrVar5, f95Var3, qh8VarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            jr jrVar6 = a23.g;
            gre.f(jrVar6, f95Var3, numValueOf);
            t13 t13Var2 = a23.h;
            gre.e(f95Var3, t13Var2);
            jr jrVar7 = a23.d;
            gre.f(jrVar7, f95Var3, modifierF);
            Modifier modifierK = bye.K(jw4Var, bye.B(f95Var3));
            yt2 yt2VarA = xt2.a(iwc.c, aj5.B1, f95Var3, 0);
            int iHashCode2 = Long.hashCode(f95Var3.T);
            qh8 qh8VarM2 = f95Var3.m();
            Modifier modifierF2 = sxe.f(f95Var3, modifierK);
            f95Var3.i0();
            if (f95Var3.S) {
                f95Var3.l(u33Var3);
            } else {
                f95Var3.r0();
            }
            gre.f(jrVar4, f95Var3, yt2VarA);
            gre.f(jrVar5, f95Var3, qh8VarM2);
            mg1.n(iHashCode2, f95Var3, jrVar6, f95Var3, t13Var2);
            gre.f(jrVar7, f95Var3, modifierF2);
            o32 o32Var = (o32) lr7Var.getValue();
            if (o32Var instanceof m32) {
                f95Var3.e0(1965772053);
                jrVar = jrVar6;
                t13Var = t13Var2;
                ucd.f(null, i5e.g(-1814736744, new y01(74.0d, (m32) o32Var, gi0Var, b75Var, function1, rqVar), f95Var3), f95Var3, 48, 1);
                f95Var3.q(false);
                jrVar7 = jrVar7;
                z = false;
                jrVar2 = jrVar5;
                f95Var2 = f95Var3;
                j = j2;
                jrVar3 = jrVar4;
                u33Var = u33Var3;
                j3 = j3;
                lr0Var = lr0Var2;
                z2 = true;
            } else {
                t13Var = t13Var2;
                jrVar = jrVar6;
                u33Var = u33Var3;
                if (x16.d(o32Var, n32.a)) {
                    f95Var3.e0(810519777);
                    String strA = vv5.v.a();
                    androidx.compose.runtime.MutableState<Object> lr7Var2 = rdc.a;
                    j = j2;
                    jrVar3 = jrVar4;
                    z = false;
                    jrVar2 = jrVar5;
                    lr0Var = lr0Var2;
                    gkb.d(strA, tpe.p(new kl5(aj5.C1), 0.0f, 114.0f, 0.0f, 0.0f, 13), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, c52.D(16.0d, null, rdc.b(gt2.c(0.6f, gt2.b), gt2.c(0.8f, j2)), 0.0d, f95Var3, 6, 10), f95Var3, 0, 0, 131068);
                    f95Var2 = f95Var3;
                    f95Var2.q(false);
                } else {
                    z = false;
                    jrVar2 = jrVar5;
                    f95Var2 = f95Var3;
                    j = j2;
                    jrVar3 = jrVar4;
                    lr0Var = lr0Var2;
                    if (o32Var != null) {
                        throw qz3.n(f95Var2, 1965769525, false);
                    }
                    f95Var2.e0(1965824257);
                    f95Var2.q(false);
                }
                z2 = true;
            }
            f95Var2.q(z2);
            lr0 lr0Var3 = aj5.c;
            dy0 dy0Var = dy0.a;
            dl7 dl7Var = dl7.b;
            long j4 = j3;
            Modifier modifierC = fzc.c(doa.f(doa.d(dy0Var.a(dl7Var, lr0Var3), 1.0f), 74.0f), wo7.q(new vb8[]{new vb8(Float.valueOf(0.442f), new gt2(j4)), new vb8(Float.valueOf(0.62f), new gt2(gt2.c(0.839f, j4))), new vb8(Float.valueOf(0.827f), new gt2(gt2.c(0.758f, j4))), new vb8(Float.valueOf(1.0f), new gt2(gt2.c(0.0f, j4)))}, 0.0f, 0.0f, 14));
            bd7 bd7VarC2 = sx0.c(lr0Var, z);
            int iHashCode3 = Long.hashCode(f95Var2.T);
            qh8 qh8VarM3 = f95Var2.m();
            Modifier modifierF3 = sxe.f(f95Var2, modifierC);
            f95Var2.i0();
            if (f95Var2.S) {
                u33Var2 = u33Var;
                f95Var2.l(u33Var2);
            } else {
                u33Var2 = u33Var;
                f95Var2.r0();
            }
            jr jrVar8 = jrVar3;
            gre.f(jrVar8, f95Var2, bd7VarC2);
            jr jrVar9 = jrVar2;
            gre.f(jrVar9, f95Var2, qh8VarM3);
            jr jrVar10 = jrVar;
            t13 t13Var3 = t13Var;
            mg1.n(iHashCode3, f95Var2, jrVar10, f95Var2, t13Var3);
            jr jrVar11 = jrVar7;
            gre.f(jrVar11, f95Var2, modifierF3);
            Modifier modifierP = tpe.p(doa.d(dl7Var, 1.0f), 24.0f, 22.0f, 24.0f, 0.0f, 8);
            i30 i30Var = new i30(12.0f, z2, new in3(14));
            kr0 kr0Var = aj5.z1;
            sk9 sk9VarA = rk9.a(i30Var, kr0Var, f95Var2, 54);
            int iHashCode4 = Long.hashCode(f95Var2.T);
            qh8 qh8VarM4 = f95Var2.m();
            Modifier modifierF4 = sxe.f(f95Var2, modifierP);
            f95Var2.i0();
            if (f95Var2.S) {
                f95Var2.l(u33Var2);
            } else {
                f95Var2.r0();
            }
            gre.f(jrVar8, f95Var2, sk9VarA);
            gre.f(jrVar9, f95Var2, qh8VarM4);
            mg1.n(iHashCode4, f95Var2, jrVar10, f95Var2, t13Var3);
            gre.f(jrVar11, f95Var2, modifierF4);
            int i3 = (i2 << 6) & 7168;
            int i4 = i2 >> 3;
            int i5 = i4 & 57344;
            int i6 = i4 & 458752;
            int i7 = 12582966 | i3 | i5 | i6 | ((i2 << 12) & 234881024);
            f95 f95Var4 = f95Var2;
            u33 u33Var4 = u33Var2;
            b8d.b("chat-icon-close", 22.0d, w16.e.a(), gi0Var, en7Var, en7Var2, false, true, b75Var, f95Var4, i7, 64);
            String name = file.getName();
            name.getClass();
            m35 m35Var = m35.c;
            androidx.compose.runtime.MutableState<Object> lr7Var3 = rdc.a;
            gkb.d(name, new oh6(1.0f, z2), 0L, 0L, null, null, 0L, new igb(3), 0L, 5, false, 1, 0, c52.D(18.0d, m35Var, rdc.b(gt2.c(0.7f, gt2.b), gt2.c(0.9f, j)), 0.0d, f95Var4, 54, 8), f95Var4, 0, 24960, 109564);
            sk9 sk9VarA2 = rk9.a(new i30(10.0f, z2, new in3(14)), kr0Var, f95Var4, 54);
            int iHashCode5 = Long.hashCode(f95Var4.T);
            qh8 qh8VarM5 = f95Var4.m();
            Modifier modifierF5 = sxe.f(f95Var4, dl7Var);
            f95Var4.i0();
            if (f95Var4.S) {
                f95Var4.l(u33Var4);
            } else {
                f95Var4.r0();
            }
            gre.f(jrVar8, f95Var4, sk9VarA2);
            gre.f(jrVar9, f95Var4, qh8VarM5);
            mg1.n(iHashCode5, f95Var4, jrVar10, f95Var4, t13Var3);
            gre.f(jrVar11, f95Var4, modifierF5);
            String strA2 = w16.K1.a();
            file2 = file;
            boolean zI2 = f95Var4.i(context) | f95Var4.i(file2);
            Object objS4 = f95Var4.S();
            if (zI2) {
                aj5Var = r19;
            } else {
                aj5Var = aj5Var2;
                if (objS4 == aj5Var) {
                }
                int i8 = i3 | 54 | i5 | i6;
                aj5 aj5Var3 = aj5Var;
                b8d.b("chat-icon-download", 22.0d, strA2, gi0Var, en7Var, en7Var2, false, false, (kotlin.jvm.functions.Function0<Object>) objS4, f95Var4, i8, 192);
                String strA3 = w16.M1.a();
                zI = f95Var4.i(context) | f95Var4.i(file2);
                objS = f95Var4.S();
                if (!zI || objS == aj5Var3) {
                    z3 = true;
                    final char c = 1 == true ? 1 : 0;
                    objS = new b75() { // from class: p32
                        @Override // defpackage.b75
                        public final Object invoke() {
                            int i9 = c;
                            kxb kxbVar = kxb.a;
                            File file3 = file2;
                            Context context2 = context;
                            switch (i9) {
                                case 0:
                                    mle.e(context2, at2.j(file3));
                                    break;
                                default:
                                    mle.f(context2, at2.j(file3));
                                    break;
                            }
                            return kxbVar;
                        }
                    };
                    f95Var4.o0(objS);
                } else {
                    z3 = true;
                }
                b8d.b("chat-icon-share", 24.0d, strA3, gi0Var, en7Var, en7Var2, false, false, (kotlin.jvm.functions.Function0<Object>) objS, f95Var4, i8, 192);
                f95Var = f95Var4;
                f95Var.q(z3);
                f95Var.q(z3);
                f95Var.q(z3);
                f95Var.q(z3);
            }
            final int i9 = 0;
            objS4 = new b75() { // from class: p32
                @Override // defpackage.b75
                public final Object invoke() {
                    int i10 = i9;
                    kxb kxbVar = kxb.a;
                    File file3 = file2;
                    Context context2 = context;
                    switch (i10) {
                        case 0:
                            mle.e(context2, at2.j(file3));
                            break;
                        default:
                            mle.f(context2, at2.j(file3));
                            break;
                    }
                    return kxbVar;
                }
            };
            f95Var4.o0(objS4);
            int i10 = i3 | 54 | i5 | i6;
            aj5 aj5Var4 = aj5Var;
            b8d.b("chat-icon-download", 22.0d, strA2, gi0Var, en7Var, en7Var2, false, false, (kotlin.jvm.functions.Function0<Object>) objS4, f95Var4, i10, 192);
            String strA4 = w16.M1.a();
            zI = f95Var4.i(context) | f95Var4.i(file2);
            objS = f95Var4.S();
            if (zI) {
                z3 = true;
                final int c2 = 1 == true ? 1 : 0;
                objS = new b75() { // from class: p32
                    @Override // defpackage.b75
                    public final Object invoke() {
                        int i11 = c2;
                        kxb kxbVar = kxb.a;
                        File file3 = file2;
                        Context context2 = context;
                        switch (i11) {
                            case 0:
                                mle.e(context2, at2.j(file3));
                                break;
                            default:
                                mle.f(context2, at2.j(file3));
                                break;
                        }
                        return kxbVar;
                    }
                };
                f95Var4.o0(objS);
            } else {
                z3 = true;
                final int c3 = 1 == true ? 1 : 0;
                objS = new b75() { // from class: p32
                    @Override // defpackage.b75
                    public final Object invoke() {
                        int i11 = c3;
                        kxb kxbVar = kxb.a;
                        File file3 = file2;
                        Context context2 = context;
                        switch (i11) {
                            case 0:
                                mle.e(context2, at2.j(file3));
                                break;
                            default:
                                mle.f(context2, at2.j(file3));
                                break;
                        }
                        return kxbVar;
                    }
                };
                f95Var4.o0(objS);
            }
            b8d.b("chat-icon-share", 24.0d, strA4, gi0Var, en7Var, en7Var2, false, false, (kotlin.jvm.functions.Function0<Object>) objS, f95Var4, i10, 192);
            f95Var = f95Var4;
            f95Var.q(z3);
            f95Var.q(z3);
            f95Var.q(z3);
            f95Var.q(z3);
        } else {
            file2 = file;
            f95Var = f95Var3;
            f95Var.Y();
        }
        c69 c69VarU = f95Var.u();
        if (c69VarU != null) {
            c69VarU.d = new e60(file2, gi0Var, function1, b75Var, en7Var, en7Var2, i, 3);
        }
    }

    public static boolean b(wd0 wd0Var) {
        if (wd0Var.a == -1 || wd0Var.b == -1) {
            return false;
        }
        int i = wd0Var.c;
        return i == 2 || i == 4;
    }

    public static int c(ArrayList arrayList, InputStream inputStream, ki6 ki6Var) throws IOException {
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                inputStream = new a(inputStream, ki6Var);
            }
            inputStream.mark(5242880);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                try {
                    int iB = ((lp5) arrayList.get(i)).b(inputStream, ki6Var);
                    inputStream.reset();
                    if (iB != -1) {
                        return iB;
                    }
                } catch (Throwable th) {
                    inputStream.reset();
                    throw th;
                }
            }
        }
        return -1;
    }

    public static float d(ByteBuffer byteBuffer, boolean z, boolean z2) {
        if (z2) {
            if (z) {
                return byteBuffer.getShort();
            }
            float f = byteBuffer.getFloat();
            return m1c.f(f * (f < 0.0f ? 32768 : 32767), -32768.0f, 32767.0f);
        }
        if (!z) {
            return byteBuffer.getFloat();
        }
        short s = byteBuffer.getShort();
        return s / (s < 0 ? 32768 : 32767);
    }

    public static ImageType e(ArrayList arrayList, InputStream inputStream, ki6 ki6Var) throws IOException {
        if (inputStream == null) {
            return ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new a(inputStream, ki6Var);
        }
        inputStream.mark(5242880);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageType imageHeaderParser$ImageTypeC = ((lp5) arrayList.get(i)).c(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeC != ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeC;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageType.UNKNOWN;
    }

    public static ImageType f(ArrayList arrayList, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageType.UNKNOWN;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageType imageHeaderParser$ImageTypeA = ((lp5) arrayList.get(i)).a(byteBuffer);
                AtomicReference atomicReference = p31.a;
                if (imageHeaderParser$ImageTypeA != ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeA;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = p31.a;
                throw th;
            }
        }
        return ImageType.UNKNOWN;
    }

    public static Map g(Map map, b bVar) {
        c cVar = bVar instanceof c ? (c) bVar : null;
        if (cVar == null) {
            return map;
        }
        LinkedHashMap linkedHashMapT = bb7.t(map);
        for (Map.Entry entry : cVar.a.entrySet()) {
            String str = (String) entry.getKey();
            b bVar2 = (b) entry.getValue();
            if (bVar2 instanceof JsonNull) {
                linkedHashMapT.remove(str);
            } else {
                linkedHashMapT.put(str, bVar2);
            }
        }
        return linkedHashMapT;
    }

    public static void h(ByteBuffer byteBuffer, wd0 wd0Var, ByteBuffer byteBuffer2, wd0 wd0Var2, mo1 mo1Var, int i, boolean z) {
        int i2 = mo1Var.b;
        boolean z2 = wd0Var.c == 2;
        boolean z3 = wd0Var2.c == 2;
        int i3 = mo1Var.a;
        float[] fArr = new float[i3];
        float[] fArr2 = new float[i2];
        for (int i4 = 0; i4 < i; i4++) {
            if (z) {
                int iPosition = byteBuffer2.position();
                for (int i5 = 0; i5 < i2; i5++) {
                    fArr2[i5] = d(byteBuffer2, z3, z3);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i6 = 0; i6 < i3; i6++) {
                fArr[i6] = d(byteBuffer, z2, z3);
            }
            for (int i7 = 0; i7 < i2; i7++) {
                for (int i8 = 0; i8 < i3; i8++) {
                    fArr2[i7] = (mo1Var.c[(i8 * i2) + i7] * fArr[i8]) + fArr2[i7];
                }
                if (z3) {
                    byteBuffer2.putShort((short) m1c.f(fArr2[i7], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(m1c.f(fArr2[i7], -1.0f, 1.0f));
                }
                fArr2[i7] = 0.0f;
            }
        }
    }
}
