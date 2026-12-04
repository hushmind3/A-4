package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.res.AssetManager;
import android.media.AudioAttributes;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.Window;
import androidx.camera.camera2.compat.quirk.CloseCameraDeviceOnCameraGraphCloseQuirk;
import androidx.concurrent.futures.b;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Provider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicReference;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.p;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class ri9 implements androidx.camera.core.ImageProxy.PlaneProxy, androidx.appcompat.view.menu.MenuPresenter.Callback, androidx.camera.core.impl.ReadableConfig, dagger.internal.Factory<Object>, androidx.camera.core.impl.utils.futures.FutureCallback<Object> {
    public static ri9 c;
    public static final RootTelemetryConfiguration d = new RootTelemetryConfiguration(0, false, false, 0, 0);
    public static final ri9 e;
    public static final s95 f;
    public final /* synthetic */ int a;
    public Object b;

    static {
        int i = 1;
        e = new ri9(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, i);
        f = new s95(i);
    }

    public ri9(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.b = new Vector();
                break;
            case 11:
                this.b = new AtomicReference(null);
                break;
            case 12:
                AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(2).setContentType(1).build();
                audioAttributesBuild.getClass();
                this.b = audioAttributesBuild;
                break;
            case 17:
                c29 c29Var = o04.a;
                this.b = (CloseCameraDeviceOnCameraGraphCloseQuirk) o04.a().b(CloseCameraDeviceOnCameraGraphCloseQuirk.class);
                break;
            case 18:
                this.b = new ByteArrayOutputStream();
                break;
            case 21:
                this.b = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(zwb.b);
                break;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                this.b = new r87(ea5.h, 11);
                break;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                this.b = new q45(10);
                break;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                this.b = new fs5();
                break;
            default:
                ci7 ci7Var = f;
                ay8 ay8Var = ay8.c;
                try {
                    ci7Var = (ci7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                }
                ci7[] ci7VarArr = {s95.b, ci7Var};
                o87 o87Var = new o87();
                o87Var.a = ci7VarArr;
                Charset charset = mx5.a;
                this.b = o87Var;
                break;
        }
    }

    public static synchronized ri9 P() {
        ri9 ri9Var;
        ri9Var = c;
        if (ri9Var == null) {
            ri9Var = new ri9(0, false);
            c = ri9Var;
        }
        return ri9Var;
    }

    @Override
    public int getPixelStride() {
        return ((Image.Plane) this.b).getPixelStride();
    }

    public Object C(String str) {
        return ((km4) this.b).h(str, null);
    }

    public dm3 D() {
        return new iq3((q45) this.b);
    }

    public int G() {
        return ((kd4) ((de4) this.b).b).a.k();
    }

    @Override // defpackage.hh7
    public boolean onOpenSubMenu(androidx.appcompat.view.menu.MenuBuilder gg7Var) {
        Window.Callback callback = ((ax) this.b).z1.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, gg7Var);
        return true;
    }

    public void I(cv cvVar) {
        de4 de4Var = (de4) cvVar;
        this.b = de4Var;
        zxe.c(((kd4) de4Var.b).a);
        ((jh3) lh3.d.get()).getClass();
    }

    public void J(h0 h0Var) {
        ((Vector) this.b).addElement(h0Var);
    }

    public void K(bk4 bk4Var) {
        try {
            ((ByteArrayOutputStream) this.b).write(bk4Var.getEncoded());
        } catch (Exception e2) {
            aw7.p(e2.getMessage(), e2);
        }
    }

    public void L(byte[] bArr) {
        try {
            ((ByteArrayOutputStream) this.b).write(bArr);
        } catch (Exception e2) {
            aw7.p(e2.getMessage(), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:213:0x039d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x039f  */
    /* JADX WARN: Code duplicated, block: B:215:0x03a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:216:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:218:0x03a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:219:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:220:0x03ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:221:0x03af  */
    /* JADX WARN: Code duplicated, block: B:224:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:225:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:228:0x03c9 A[LOOP:21: B:235:0x0242->B:228:0x03c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:278:0x039b A[SYNTHETIC] */
    public co3 M(v20 v20Var, Map map) throws ChecksumException, FormatException {
        rk7 rk7Var;
        rk7 rk7Var2;
        int i;
        int i2;
        int i3;
        ArrayList arrayList;
        int iC;
        int i4;
        int i5;
        int i6;
        d4c d4cVarZ = v20Var.z();
        in4 in4Var = v20Var.x().a;
        v35 v35VarX = v20Var.x();
        d4c d4cVarZ2 = v20Var.z();
        int i7 = je3.C(8)[v35VarX.b];
        dt0 dt0Var = (dt0) v20Var.c;
        int i8 = dt0Var.b;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            for (int i11 = 0; i11 < i8; i11++) {
                if (mg1.a(i7, i10, i11)) {
                    dt0Var.b(i11, i10);
                }
            }
        }
        int i12 = d4cVarZ2.a * 4;
        int i13 = i12 + 17;
        int i14 = d4cVarZ2.d;
        dt0 dt0Var2 = new dt0(i13, i13);
        dt0Var2.g(0, 0, 9, 9);
        int i15 = i12 + 9;
        dt0Var2.g(i15, 0, 8, 9);
        dt0Var2.g(0, i15, 9, 8);
        int[] iArr = d4cVarZ2.b;
        int length = iArr.length;
        int i16 = 0;
        while (i16 < length) {
            int i17 = iArr[i16] - 2;
            for (int i18 = i9; i18 < length; i18++) {
                if ((i16 != 0 || (i18 != 0 && i18 != length - 1)) && (i16 != length - 1 || i18 != 0)) {
                    dt0Var2.g(iArr[i18] - 2, i17, 5, 5);
                }
            }
            i16++;
            i9 = 0;
        }
        int i19 = 2;
        int i20 = 6;
        int i21 = 1;
        dt0Var2.g(6, 9, 1, i12);
        dt0Var2.g(9, 6, i12, 1);
        if (d4cVarZ2.a > 6) {
            int i22 = i12 + 6;
            dt0Var2.g(i22, 0, 3, 6);
            dt0Var2.g(0, i22, 6, 3);
        }
        byte[] bArr = new byte[i14];
        int i23 = i8 - 1;
        int i24 = i23;
        boolean z = true;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        while (i24 > 0) {
            if (i24 == i20) {
                i24--;
            }
            int i28 = 0;
            while (i28 < i8) {
                int i29 = z ? i23 - i28 : i28;
                int i30 = i21;
                int i31 = 0;
                for (int i32 = i19; i31 < i32; i32 = 2) {
                    int i33 = i24 - i31;
                    if (!dt0Var2.d(i33, i29)) {
                        i26++;
                        i27 <<= 1;
                        if (dt0Var.d(i33, i29)) {
                            i27 |= 1;
                        }
                        if (i26 == 8) {
                            bArr[i25] = (byte) i27;
                            i25++;
                            i26 = 0;
                            i27 = 0;
                        }
                    }
                    i31++;
                }
                i28++;
                i21 = i30;
                i19 = 2;
            }
            z = !z;
            i24 -= 2;
            i20 = 6;
            i19 = 2;
        }
        int i34 = i21;
        if (i25 != i14) {
            throw FormatException.a();
        }
        if (i14 != d4cVarZ.d) {
            zq9.b();
            return null;
        }
        kwd kwdVar = d4cVarZ.c[in4Var.ordinal()];
        om0[] om0VarArr = (om0[]) kwdVar.c;
        int i35 = kwdVar.b;
        int i36 = 0;
        for (om0 om0Var : om0VarArr) {
            i36 += om0Var.a;
        }
        kwd[] kwdVarArr = new kwd[i36];
        int i37 = 0;
        for (om0 om0Var2 : om0VarArr) {
            int i38 = 0;
            while (i38 < om0Var2.a) {
                int i39 = om0Var2.b;
                kwdVarArr[i37] = new kwd(i39, new byte[i35 + i39], 2);
                i38++;
                i37++;
                in4Var = in4Var;
            }
        }
        in4 in4Var2 = in4Var;
        int length2 = ((byte[]) kwdVarArr[0].c).length;
        int i40 = i36 - 1;
        while (i40 >= 0 && ((byte[]) kwdVarArr[i40].c).length != length2) {
            i40--;
        }
        int i41 = i40 + 1;
        int i42 = length2 - i35;
        int i43 = 0;
        int i44 = 0;
        while (i43 < i42) {
            int i45 = i44;
            int i46 = 0;
            while (i46 < i37) {
                ((byte[]) kwdVarArr[i46].c)[i43] = bArr[i45];
                i46++;
                i45++;
            }
            i43++;
            i44 = i45;
        }
        int i47 = i41;
        while (i47 < i37) {
            ((byte[]) kwdVarArr[i47].c)[i42] = bArr[i44];
            i47++;
            i44++;
        }
        boolean z2 = false;
        int length3 = ((byte[]) kwdVarArr[0].c).length;
        while (i42 < length3) {
            int i48 = i44;
            int i49 = 0;
            while (i49 < i37) {
                ((byte[]) kwdVarArr[i49].c)[i49 < i41 ? i42 : i42 + 1] = bArr[i48];
                i49++;
                i48++;
            }
            i42++;
            i44 = i48;
        }
        int i50 = 0;
        for (int i51 = 0; i51 < i36; i51++) {
            i50 += kwdVarArr[i51].b;
        }
        byte[] bArr2 = new byte[i50];
        int i52 = 0;
        for (int i53 = 0; i53 < i36; i53++) {
            kwd kwdVar2 = kwdVarArr[i53];
            byte[] bArr3 = (byte[]) kwdVar2.c;
            int i54 = kwdVar2.b;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i55 = 0; i55 < length4; i55++) {
                iArr2[i55] = bArr3[i55] & 255;
            }
            try {
                ((r87) this.b).j(iArr2, bArr3.length - i54);
                for (int i56 = 0; i56 < i54; i56++) {
                    bArr3[i56] = (byte) iArr2[i56];
                }
                int i57 = 0;
                while (i57 < i54) {
                    bArr2[i52] = bArr3[i57];
                    i57++;
                    i52++;
                }
            } catch (ReedSolomonException unused) {
                ChecksumException checksumException = ChecksumException.c;
                if (ReaderException.a) {
                    throw new ChecksumException();
                }
                throw ChecksumException.c;
            }
        }
        u2c u2cVar = new u2c(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList2 = new ArrayList(i34);
        int iC2 = -1;
        int iC3 = -1;
        boolean z3 = false;
        boolean z4 = false;
        op1 op1Var = null;
        while (true) {
            try {
                int iB = u2cVar.b();
                rk7 rk7Var3 = rk7.TERMINATOR;
                if (iB < 4) {
                    rk7Var2 = rk7Var3;
                } else {
                    int iC4 = u2cVar.c(4);
                    if (iC4 == 0) {
                        rk7Var = rk7Var3;
                    } else if (iC4 == 1) {
                        rk7Var = rk7.NUMERIC;
                    } else if (iC4 == 2) {
                        rk7Var = rk7.ALPHANUMERIC;
                    } else if (iC4 == 3) {
                        rk7Var = rk7.STRUCTURED_APPEND;
                    } else if (iC4 == 4) {
                        rk7Var = rk7.BYTE;
                    } else if (iC4 == 5) {
                        rk7Var = rk7.FNC1_FIRST_POSITION;
                    } else if (iC4 == 7) {
                        rk7Var = rk7.ECI;
                    } else if (iC4 == 8) {
                        rk7Var = rk7.KANJI;
                    } else if (iC4 == 9) {
                        rk7Var = rk7.FNC1_SECOND_POSITION;
                    } else {
                        if (iC4 != 13) {
                            throw new IllegalArgumentException();
                        }
                        rk7Var = rk7.HANZI;
                    }
                    rk7Var2 = rk7Var;
                }
                int iOrdinal = rk7Var2.ordinal();
                if (iOrdinal == 0) {
                    i = 1;
                    i2 = 2;
                    i3 = 6;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 5) {
                        if (iOrdinal == 7) {
                            i = 1;
                            z3 = true;
                            z2 = true;
                        } else if (iOrdinal != 8) {
                            if (iOrdinal != 9) {
                                int iC5 = u2cVar.c(rk7Var2.a(d4cVarZ));
                                int iOrdinal2 = rk7Var2.ordinal();
                                if (iOrdinal2 == 1) {
                                    i6 = 6;
                                    jbe.g(u2cVar, sb, iC5);
                                } else if (iOrdinal2 == 2) {
                                    i6 = 6;
                                    jbe.c(u2cVar, sb, iC5, z3);
                                } else if (iOrdinal2 != 4) {
                                    i6 = 6;
                                    if (iOrdinal2 != 6) {
                                        throw FormatException.a();
                                    }
                                    jbe.f(u2cVar, sb, iC5);
                                } else {
                                    i6 = 6;
                                    jbe.d(u2cVar, sb, iC5, op1Var, arrayList2, map);
                                }
                                i3 = i6;
                                i = 1;
                            } else {
                                int iC6 = u2cVar.c(4);
                                int iC7 = u2cVar.c(rk7Var2.a(d4cVarZ));
                                i = 1;
                                if (iC6 == 1) {
                                    jbe.e(u2cVar, sb, iC7);
                                }
                                i3 = 6;
                            }
                            i2 = 2;
                        } else {
                            i = 1;
                            z3 = true;
                            z4 = true;
                        }
                        i2 = 2;
                        i3 = 6;
                    } else {
                        i = 1;
                        i2 = 2;
                        i3 = 6;
                        int iC8 = u2cVar.c(8);
                        if ((iC8 & 128) == 0) {
                            i5 = iC8 & 127;
                        } else {
                            if ((iC8 & 192) == 128) {
                                iC = u2cVar.c(8);
                                i4 = (iC8 & 63) << 8;
                            } else {
                                if ((iC8 & 224) != 192) {
                                    throw FormatException.a();
                                }
                                iC = u2cVar.c(16);
                                i4 = (iC8 & 31) << 16;
                            }
                            i5 = i4 | iC;
                        }
                        HashMap map2 = op1.c;
                        if (i5 < 0 || i5 >= 900) {
                            throw FormatException.a();
                        }
                        op1Var = (op1) op1.c.get(Integer.valueOf(i5));
                        if (op1Var == null) {
                            throw FormatException.a();
                        }
                        iC3 = iC3;
                    }
                    if (rk7Var2 == rk7Var3) {
                        if (op1Var != null) {
                            if (z2) {
                                i = 4;
                            } else if (z4) {
                                i = i3;
                            } else {
                                i = i2;
                            }
                        } else if (z2) {
                            i = 3;
                        } else if (z4) {
                            i = 5;
                        }
                        String string = sb.toString();
                        if (arrayList2.isEmpty()) {
                            arrayList = null;
                        } else {
                            arrayList = arrayList2;
                        }
                        return new co3(bArr2, string, arrayList, in4Var2.toString(), iC2, iC3, i);
                    }
                    iC3 = iC3;
                } else {
                    i = 1;
                    i2 = 2;
                    i3 = 6;
                    if (u2cVar.b() < 16) {
                        throw FormatException.a();
                    }
                    iC2 = u2cVar.c(8);
                    iC3 = u2cVar.c(8);
                }
                iC3 = iC3;
                if (rk7Var2 == rk7Var3) {
                    if (op1Var != null) {
                        if (z2) {
                            i = 4;
                        } else if (z4) {
                            i = i3;
                        } else {
                            i = i2;
                        }
                    } else if (z2) {
                        i = 3;
                    } else if (z4) {
                        i = 5;
                    }
                    String string2 = sb.toString();
                    if (arrayList2.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = arrayList2;
                    }
                    return new co3(bArr2, string2, arrayList, in4Var2.toString(), iC2, iC3, i);
                }
                iC3 = iC3;
            } catch (IllegalArgumentException unused2) {
                throw FormatException.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a A[Catch: ChecksumException | FormatException -> 0x0053, TryCatch #2 {ChecksumException | FormatException -> 0x0053, blocks: (B:9:0x0011, B:10:0x0026, B:12:0x002a, B:13:0x002d, B:15:0x0031, B:17:0x003b, B:18:0x0041, B:20:0x0046), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[Catch: ChecksumException | FormatException -> 0x0053, TryCatch #2 {ChecksumException | FormatException -> 0x0053, blocks: (B:9:0x0011, B:10:0x0026, B:12:0x002a, B:13:0x002d, B:15:0x0031, B:17:0x003b, B:18:0x0041, B:20:0x0046), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x003b A[Catch: ChecksumException | FormatException -> 0x0053, TryCatch #2 {ChecksumException | FormatException -> 0x0053, blocks: (B:9:0x0011, B:10:0x0026, B:12:0x002a, B:13:0x002d, B:15:0x0031, B:17:0x003b, B:18:0x0041, B:20:0x0046), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0041 A[SYNTHETIC] */
    public co3 N(dt0 dt0Var, Map map) throws ChecksumException, FormatException {
        ChecksumException checksumException;
        dt0 dt0Var2;
        int i;
        int i2;
        v20 v20Var = new v20(dt0Var);
        try {
            return M(v20Var, map);
        } catch (ChecksumException e2) {
            checksumException = e2;
            e = null;
            try {
                v20Var.A();
                v20Var.d = null;
                v20Var.e = null;
                v20Var.b = true;
                v20Var.z();
                v20Var.x();
                dt0Var2 = (dt0) v20Var.c;
                i = 0;
                while (i < dt0Var2.a) {
                    int i3 = i + 1;
                    for (i2 = i3; i2 < dt0Var2.b; i2++) {
                        if (dt0Var2.d(i, i2) != dt0Var2.d(i2, i)) {
                            dt0Var2.b(i2, i);
                            dt0Var2.b(i, i2);
                        }
                    }
                    i = i3;
                }
                co3 co3VarM = M(v20Var, map);
                co3VarM.h = new tb6(7);
                return co3VarM;
            } catch (ChecksumException | FormatException unused) {
                if (e != null) {
                    throw e;
                }
                throw checksumException;
            }
        } catch (FormatException e3) {
            e = e3;
            checksumException = null;
            v20Var.A();
            v20Var.d = null;
            v20Var.e = null;
            v20Var.b = true;
            v20Var.z();
            v20Var.x();
            dt0Var2 = (dt0) v20Var.c;
            i = 0;
            while (i < dt0Var2.a) {
                int i4 = i + 1;
                while (i2 < dt0Var2.b) {
                    if (dt0Var2.d(i, i2) != dt0Var2.d(i2, i)) {
                        dt0Var2.b(i2, i);
                        dt0Var2.b(i, i2);
                    }
                }
                i = i4;
            }
            co3 co3VarM2 = M(v20Var, map);
            co3VarM2.h = new tb6(7);
            return co3VarM2;
        }
    }

    public m0b O() {
        return (m0b) ((kotlinx.coroutines.flow.MutableStateFlow<Object>) this.b).getValue();
    }

    public void Q(uf1 uf1Var) {
        String str;
        ((ac1) this.b).e();
        int i = ((ac1) this.b).s;
        if (i == 1) {
            str = "IDLE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "IN_PROGRESS";
        } else {
            str = "PENDING";
        }
        Logging.b(2, "CameraCapturer", "Create session done. Switch state: ".concat(str));
        ac1 ac1Var = (ac1) this.b;
        ac1Var.c.removeCallbacks(ac1Var.f);
        synchronized (((ac1) this.b).k) {
            try {
                ((ac1) this.b).i.d(true);
                ac1 ac1Var2 = (ac1) this.b;
                ac1Var2.l = false;
                ac1Var2.m = uf1Var;
                p pVar = ac1Var2.j;
                gd1 gd1Var = ac1Var2.b;
                dh1 dh1Var = new dh1();
                i6 i6Var = new i6(dh1Var, 5);
                dh1Var.e = i6Var;
                if (pVar == null) {
                    in3.n("SurfaceTextureHelper is null");
                    throw null;
                }
                dh1Var.c = pVar;
                dh1Var.d = gd1Var;
                dh1Var.a = 0;
                dh1Var.b = 0;
                pVar.b.postDelayed(i6Var, 2000L);
                ac1Var2.t = dh1Var;
                ac1 ac1Var3 = (ac1) this.b;
                ac1Var3.u = false;
                ac1Var3.k.notifyAll();
                ac1 ac1Var4 = (ac1) this.b;
                int i2 = ac1Var4.s;
                if (i2 == 3) {
                    ac1Var4.s = 1;
                } else if (i2 == 2) {
                    ac1Var4.s = 1;
                    ac1Var4.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void R(int i, String str) {
        ((ac1) this.b).e();
        ac1 ac1Var = (ac1) this.b;
        ac1Var.c.removeCallbacks(ac1Var.f);
        synchronized (((ac1) this.b).k) {
            ((ac1) this.b).i.d(false);
            ac1 ac1Var2 = (ac1) this.b;
            int i2 = ac1Var2.r - 1;
            ac1Var2.r = i2;
            if (i2 <= 0) {
                Logging.b(3, "CameraCapturer", "Opening camera failed, passing: " + str);
                ac1 ac1Var3 = (ac1) this.b;
                ac1Var3.l = false;
                ac1Var3.k.notifyAll();
                ac1 ac1Var4 = (ac1) this.b;
                if (ac1Var4.s != 1) {
                    ac1Var4.s = 1;
                }
                gd1 gd1Var = ac1Var4.b;
                if (i == 2) {
                    gd1Var.b();
                } else {
                    gd1Var.c(str);
                }
            } else {
                Logging.b(3, "CameraCapturer", "Opening camera failed, retry: " + str);
                ((ac1) this.b).g(500);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    public void S(m0b m0bVar) {
        Object value;
        m0b m0bVar2;
        m0bVar.getClass();
        kotlinx.coroutines.flow.MutableStateFlow<Object> v0bVar = (kotlinx.coroutines.flow.MutableStateFlow<Object>) this.b;
        do {
            value = v0bVar.getValue();
            m0bVar2 = (m0b) value;
            if ((m0bVar2 instanceof d59) || x16.d(m0bVar2, zwb.b)) {
                m0bVar2 = m0bVar;
            } else if (m0bVar2 instanceof dl3) {
                if (m0bVar.a > ((dl3) m0bVar2).a) {
                    m0bVar2 = m0bVar;
                }
            } else if (!(m0bVar2 instanceof nw4)) {
                if (m0bVar2 instanceof az7) {
                    in3.j("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    d21.g();
                    return;
                }
            }
        } while (!v0bVar.compareAndSet(value, m0bVar2));
    }

    public void T(int i) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.write((byte) (i >>> 24));
        byteArrayOutputStream.write((byte) (i >>> 16));
        byteArrayOutputStream.write((byte) (i >>> 8));
        byteArrayOutputStream.write((byte) i);
    }

    @Override
    public ByteBuffer getBuffer() {
        return ((Image.Plane) this.b).getBuffer();
    }

    public ob3 build() {
        return new ob3(new jc5(((ContentInfo.Builder) this.b).build()));
    }

    @Override // defpackage.hh7
    public void onCloseMenu(androidx.appcompat.view.menu.MenuBuilder gg7Var, boolean z) {
        ((ax) this.b).q(gg7Var);
    }

    @Override // defpackage.my8
    public Object get() {
        return new qp2(2, (Context) ((mp3) this.b).a, new ub6(15), new wn6(13));
    }

    @Override
    public void onFailure(Throwable th) {
        ((b) this.b).c(th);
    }

    public void l(cv cvVar, byte[] bArr, int i) {
        de4 de4Var = (de4) this.b;
        ee4 ee4Var = (ee4) cvVar;
        kd4 kd4Var = (kd4) de4Var.b;
        boolean zEquals = kd4Var.equals((kd4) ee4Var.b);
        BigInteger bigInteger = kd4Var.d;
        if (!zEquals) {
            in3.j("ECDHC public key has wrong domain parameters");
            return;
        }
        BigInteger bigIntegerMod = kd4Var.e.multiply(de4Var.c()).mod(bigInteger);
        jd4 jd4Var = kd4Var.a;
        be4 be4Var = ee4Var.c;
        if (!jd4Var.i(be4Var.a)) {
            in3.n("Point must be on the same curve");
            return;
        }
        be4 be4VarG = jd4Var.g(be4Var.e());
        if (be4VarG.i()) {
            in3.j("Infinity is not a valid public key for ECDHC");
            return;
        }
        be4 be4VarL = new xc4(bigInteger).c(be4VarG, bigIntegerMod).l();
        if (be4VarL.i()) {
            in3.j("Infinity is not a valid agreement value for ECDHC");
        } else {
            be4VarL.b();
            be4VarL.b.r(bArr, i);
        }
    }

    public InputStream m(String str) {
        try {
            return ((AssetManager) this.b).open(str.substring(1));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override
    public int getRowStride() {
        return ((Image.Plane) this.b).getRowStride();
    }

    @Override
    public androidx.camera.core.impl.Config getConfig() {
        return (androidx.camera.core.impl.Config) this.b;
    }

    @Override // defpackage.g85
    public void onSuccess(Object obj) {
        b bVar = (b) this.b;
        try {
            bVar.a(obj);
        } catch (Throwable th) {
            bVar.c(th);
        }
    }

    public Object p(String str, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            try {
                return ((km4) this.b).h(str, (Provider) obj);
            } catch (Exception unused) {
            }
        }
        return this.C(str);
    }

    public void s(Uri uri) {
        ((ContentInfo.Builder) this.b).setLinkUri(uri);
    }

    public void setExtras(Bundle bundle) {
        ((ContentInfo.Builder) this.b).setExtras(bundle);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    public void u(int i) {
        ((ContentInfo.Builder) this.b).setFlags(i);
    }

    public ri9(g gVar, vg5 vg5Var, byte[] bArr, byte[] bArr2) {
        this.a = 29;
        this.b = gVar;
    }

    public /* synthetic */ ri9(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public ri9(xm5 xm5Var) {
        this.a = 15;
        p4f.h(xm5Var);
        this.b = xm5Var;
    }

    public /* synthetic */ ri9(int i, boolean z) {
        this.a = i;
    }

    public ri9(ClipData clipData, int i) {
        this.a = 19;
        this.b = pc0.f(clipData, i);
    }
}
