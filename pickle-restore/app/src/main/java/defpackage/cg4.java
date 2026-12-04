package defpackage;

import android.content.res.AssetManager;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import com.stytch.sdk.ui.b2b.domain.MFAReducersKt;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Base64;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cg4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cg4(bg4 bg4Var, bp3 bp3Var) {
        this.a = 0;
        this.b = bg4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strConcat;
        StringBuilder sb;
        int i;
        oi6 oi6Var;
        zk6 zk6Var;
        int i2 = this.a;
        float f = 0.0f;
        kxb kxbVar = kxb.a;
        boolean z = false;
        int i3 = 0;
        z = false;
        boolean z2 = false;
        oi6 oi6Var2 = null;
        zk6 zk6Var2 = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                bg4 bg4Var = (bg4) obj;
                String str = ((bg4) obj2) == bg4Var ? " > " : "   ";
                if (!(bg4Var instanceof ru2)) {
                    if (bg4Var instanceof jia) {
                        sb = new StringBuilder("SetComposingTextCommand(text.length=");
                        jia jiaVar = (jia) bg4Var;
                        sb.append(jiaVar.a.b.length());
                        sb.append(", newCursorPosition=");
                        i = jiaVar.b;
                    } else if (bg4Var instanceof iia) {
                        strConcat = ((iia) bg4Var).toString();
                    } else if (bg4Var instanceof dz3) {
                        strConcat = ((dz3) bg4Var).toString();
                    } else if (bg4Var instanceof ez3) {
                        strConcat = ((ez3) bg4Var).toString();
                    } else if (bg4Var instanceof kia) {
                        strConcat = ((kia) bg4Var).toString();
                    } else if (bg4Var instanceof tw4) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (bg4Var instanceof cz3) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strG = j89.a(bg4Var.getClass()).g();
                        if (strG == null) {
                            strG = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strG);
                    }
                    return str.concat(strConcat);
                }
                sb = new StringBuilder("CommitTextCommand(text.length=");
                ru2 ru2Var = (ru2) bg4Var;
                sb.append(ru2Var.a.b.length());
                sb.append(", newCursorPosition=");
                i = ru2Var.b;
                strConcat = by8.n(sb, i, ')');
                return str.concat(strConcat);
            case 1:
                sub subVar = (sub) obj;
                return ((m25) obj2).a(new sub(null, subVar.b, subVar.c, subVar.d, subVar.e)).getValue();
            case 2:
                uw4 uw4Var = (uw4) obj2;
                ((zs) obj).getClass();
                vb3 vb3VarG = ml3.g(tm4.b(uw4Var, 2), tm4.c(uw4Var, 2));
                vb3VarG.d = null;
                return vb3VarG;
            case 3:
                fy5 fy5Var = (fy5) obj;
                fy5Var.getClass();
                return fy5.a(fy5Var, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, ((j80) obj2).b, null, false, null, 2013265919);
            case 4:
                ((u54) obj).getClass();
                return new fc((xh5) obj2, 20);
            case 5:
                y07 y07Var = (y07) obj2;
                s2c s2cVar = (s2c) obj;
                s2cVar.getClass();
                if (y07Var.b == s2cVar) {
                    y07Var.b = null;
                }
                return kxbVar;
            case 6:
                ((u54) obj).getClass();
                return new fc((rw7) obj2, 22);
            case 7:
                ((u54) obj).getClass();
                return new fc((uv9) obj2, 23);
            case 8:
                ((u54) obj).getClass();
                return new fc((t8a) obj2, 24);
            case 9:
                ((u54) obj).getClass();
                return new fc((fz5) obj2, 25);
            case 10:
                fy5 fy5Var2 = (fy5) obj;
                fy5Var2.getClass();
                return fy5.a(fy5Var2, ((ey5) obj2).b, null, null, false, false, false, null, null, null, false, null, null, null, false, false, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, 2147483646);
            case 11:
                f16 f16Var = (f16) obj2;
                f16 f16Var2 = (f16) obj;
                f16Var2.getClass();
                return Boolean.valueOf(f16Var2 == f16Var);
            case 12:
                String str2 = (String) obj;
                str2.getClass();
                InputStream inputStreamOpen = ((AssetManager) obj2).open("pickle/jaum/".concat(str2));
                try {
                    inputStreamOpen.getClass();
                    byte[] bArrL = sde.l(inputStreamOpen);
                    tpe.e(inputStreamOpen, null);
                    return bArrL;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        tpe.e(inputStreamOpen, th);
                        throw th2;
                    }
                }
            case 13:
                ((u54) obj).getClass();
                return new fc((nd6) obj2, 26);
            case 14:
                return Integer.valueOf(((uqb) obj2).q(((Integer) obj).intValue()));
            case 15:
                yi6 yi6Var = (yi6) obj2;
                float f2 = -((Float) obj).floatValue();
                if ((f2 >= 0.0f || yi6Var.d()) && (f2 <= 0.0f || yi6Var.b())) {
                    if (Math.abs(yi6Var.g) > 0.5f) {
                        ju5.c("entered drag with non-zero pending scroll");
                    }
                    float f3 = yi6Var.g + f2;
                    yi6Var.g = f3;
                    if (Math.abs(f3) > 0.5f) {
                        float f4 = yi6Var.g;
                        int i4 = ic7.i(f4);
                        oi6 oi6VarD = ((oi6) ((jra) yi6Var.e).getValue()).d(i4, !yi6Var.b);
                        if (oi6VarD == null || (oi6Var = yi6Var.c) == null) {
                            oi6Var2 = oi6VarD;
                        } else {
                            oi6 oi6VarD2 = oi6Var.d(i4, true);
                            if (oi6VarD2 != null) {
                                yi6Var.c = oi6VarD2;
                                oi6Var2 = oi6VarD;
                            }
                        }
                        if (oi6Var2 != null) {
                            yi6Var.f(oi6Var2, yi6Var.b, true);
                            yi6Var.r.setValue(kxbVar);
                            yi6Var.h(f4 - yi6Var.g, oi6Var2);
                        } else {
                            yg6 yg6Var = yi6Var.j;
                            if (yg6Var != null) {
                                yg6Var.l();
                            }
                            yi6Var.h(f4 - yi6Var.g, yi6Var.g());
                        }
                    }
                    if (Math.abs(yi6Var.g) > 0.5f) {
                        f2 -= yi6Var.g;
                        yi6Var.g = 0.0f;
                    }
                    f = f2;
                }
                return Float.valueOf(-f);
            case 16:
                return new fc((wj6) obj2, 27);
            case 17:
                return new fc((fk6) obj2, 29);
            case 18:
                xk6 xk6Var = (xk6) obj2;
                return xk6Var.A0(((Integer) obj).intValue(), xk6Var.d);
            case 19:
                el6 el6Var = (el6) obj2;
                float f5 = -((Float) obj).floatValue();
                if ((f5 >= 0.0f || el6Var.d()) && (f5 <= 0.0f || el6Var.b())) {
                    if (Math.abs(el6Var.h) > 0.5f) {
                        ju5.c("entered drag with non-zero pending scroll");
                    }
                    el6Var.d = true;
                    float f6 = el6Var.h + f5;
                    el6Var.h = f6;
                    if (Math.abs(f6) > 0.5f) {
                        float f7 = el6Var.h;
                        int iRound = Math.round(f7);
                        zk6 zk6VarD = ((zk6) ((jra) el6Var.f).getValue()).d(iRound, !el6Var.b);
                        if (zk6VarD == null || (zk6Var = el6Var.c) == null) {
                            zk6Var2 = zk6VarD;
                        } else {
                            zk6 zk6VarD2 = zk6Var.d(iRound, true);
                            if (zk6VarD2 != null) {
                                el6Var.c = zk6VarD2;
                                zk6Var2 = zk6VarD;
                            }
                        }
                        if (zk6Var2 != null) {
                            el6Var.f(zk6Var2, el6Var.b, true);
                            el6Var.v.setValue(kxbVar);
                            el6Var.h(f7 - el6Var.h, zk6Var2);
                        } else {
                            yg6 yg6Var2 = el6Var.k;
                            if (yg6Var2 != null) {
                                yg6Var2.l();
                            }
                            el6Var.h(f7 - el6Var.h, el6Var.g());
                        }
                    }
                    if (Math.abs(el6Var.h) > 0.5f) {
                        f5 -= el6Var.h;
                        el6Var.h = 0.0f;
                    }
                    f = f5;
                }
                return Float.valueOf(-f);
            case 20:
                xr9 xr9Var = (xr9) obj2;
                return Boolean.valueOf(xr9Var != null ? xr9Var.b(obj) : true);
            case 21:
                return ((fh1) obj2).m;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                n03 n03Var = (n03) obj2;
                File file = (File) obj;
                file.getClass();
                if (file.isDirectory() && !file.equals((File) n03Var.b)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                fc9 fc9Var = (fc9) obj2;
                byte[] bArr = (byte[]) obj;
                bArr.getClass();
                try {
                    Signature signature = Signature.getInstance("SHA256withECDSA");
                    signature.initSign(fc9Var.a.getPrivate());
                    signature.update(bArr);
                    String strEncodeToString = Base64.getEncoder().encodeToString(signature.sign());
                    strEncodeToString.getClass();
                    return strEncodeToString;
                } catch (GeneralSecurityException e) {
                    throw new IOException("request key signature failed", e);
                }
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return MFAReducersKt.handleUserMustEnrollInMfa$lambda$5((MFAPrimaryInfoState) obj2, (B2BUIState) obj);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((eb7) obj).getClass();
                ArrayList arrayList = ((s87) obj2).g;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                }
                return null;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((nb7) obj2).c(((Integer) obj).intValue());
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                tba tbaVar = (tba) obj;
                tbaVar.getClass();
                rba.g(tbaVar, ((jg7) obj2).g);
                return kxbVar;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ak7 ak7Var = (ak7) obj2;
                ak7Var.show();
                return new qk7(ak7Var, z ? 1 : 0);
            default:
                fy5 fy5Var3 = (fy5) obj;
                fy5Var3.getClass();
                return ((Boolean) ((jra) ((hc7) obj2).b).getValue()).booleanValue() ? fy5.a(fy5Var3, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, true, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, 2147352575) : fy5Var3;
        }
    }

    public /* synthetic */ cg4(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
