package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vg implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;

    public /* synthetic */ vg(int i) {
        this.a = 5;
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        String strG;
        switch (this.a) {
            case 0:
                ((String) obj).getClass();
                ((uc3) obj2).getClass();
                return kxb.a;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                y10.b.getClass();
                return gr2.v(iIntValue, zBooleanValue, y10.c);
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                int iIntValue3 = ((Integer) obj2).intValue();
                if (iIntValue2 > 0) {
                    String str = iIntValue2 + "h " + iIntValue3 + "m";
                    String str2 = iIntValue2 + "시간 " + iIntValue3 + "분";
                    strG = iIntValue2 + "時間" + iIntValue3 + "分";
                    y10.b.getClass();
                    y10 y10Var = y10.c;
                    y10Var.getClass();
                    String str3 = y10Var.a;
                    if (str3.equals("ko")) {
                        return str2;
                    }
                    if (!str3.equals("ja")) {
                        return str;
                    }
                } else {
                    String strG2 = mg1.g(iIntValue3, "m");
                    strG = mg1.g(iIntValue3, "분");
                    String strG3 = mg1.g(iIntValue3, "分");
                    y10.b.getClass();
                    y10 y10Var2 = y10.c;
                    y10Var2.getClass();
                    String str4 = y10Var2.a;
                    if (!str4.equals("ko")) {
                        return str4.equals("ja") ? strG3 : strG2;
                    }
                }
                return strG;
            case 3:
                ff1 ff1Var = (ff1) obj2;
                ((tr9) obj).getClass();
                ff1Var.getClass();
                return (CameraPosition) ((jra) ff1Var.c).getValue();
            case 4:
                ((Double) obj2).doubleValue();
                ((String) obj).getClass();
                return gt1.a;
            case 5:
                ((Integer) obj2).getClass();
                e6d.c((Composer) obj, j6f.c(1));
                return kxb.a;
            case 6:
                ((Integer) obj).intValue();
                pa2 pa2Var = (pa2) obj2;
                pa2Var.getClass();
                return pa2Var.a;
            case 7:
                ((String) obj).getClass();
                ((List) obj2).getClass();
                return kxb.a;
            case 8:
                ((String) obj).getClass();
                ((uc3) obj2).getClass();
                return kxb.a;
            case 9:
                int iIntValue4 = ((Integer) obj).intValue();
                us2 us2Var = (us2) obj2;
                us2Var.getClass();
                String str5 = us2Var.a;
                return str5 != null ? "id:".concat(str5) : by8.j(iIntValue4, "index:");
            case 10:
                String str6 = (String) obj;
                le3 le3Var = (le3) obj2;
                str6.getClass();
                le3Var.getClass();
                if (str6.length() == 0) {
                    return le3Var.toString();
                }
                return str6 + ", " + le3Var;
            case 11:
                Composer composer = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                f95 f95Var = (f95) composer;
                if (f95Var.V(1 & iIntValue5, (iIntValue5 & 3) != 2)) {
                    f50 f50Var = f50.a;
                    Modifier modifierL = doa.l(dl7.b, 20.0f);
                    androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
                    f50Var.c("globe", modifierL, rdc.b(gt2.c(0.3f, gt2.b), xqe.d(4287731619L)), f95Var, 24630);
                } else {
                    f95Var.Y();
                }
                return kxb.a;
            case 12:
                Composer composer2 = (Composer) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                f95 f95Var2 = (f95) composer2;
                if (f95Var2.V(1 & iIntValue6, (iIntValue6 & 3) != 2)) {
                    gkb.d(vv5.u.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var2, 0, 0, 262142);
                } else {
                    f95Var2.Y();
                }
                return kxb.a;
            case 13:
                Composer composer3 = (Composer) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                f95 f95Var3 = (f95) composer3;
                if (f95Var3.V(1 & iIntValue7, (iIntValue7 & 3) != 2)) {
                    gkb.d(vv5.m.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var3, 0, 0, 262142);
                } else {
                    f95Var3.Y();
                }
                return kxb.a;
            case 14:
                Composer composer4 = (Composer) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                f95 f95Var4 = (f95) composer4;
                if (f95Var4.V(1 & iIntValue8, (iIntValue8 & 3) != 2)) {
                    gkb.d(vv5.q.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var4, 0, 0, 262142);
                } else {
                    f95Var4.Y();
                }
                return kxb.a;
            case 15:
                Composer composer5 = (Composer) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                f95 f95Var5 = (f95) composer5;
                if (f95Var5.V(1 & iIntValue9, (iIntValue9 & 3) != 2)) {
                    gkb.d(vv5.p.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var5, 0, 0, 262142);
                } else {
                    f95Var5.Y();
                }
                return kxb.a;
            case 16:
                Composer composer6 = (Composer) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                f95 f95Var6 = (f95) composer6;
                if (!f95Var6.V(1 & iIntValue10, (iIntValue10 & 3) != 2)) {
                    f95Var6.Y();
                }
                return kxb.a;
            case 17:
                Composer composer7 = (Composer) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                f95 f95Var7 = (f95) composer7;
                if (!f95Var7.V(1 & iIntValue11, (iIntValue11 & 3) != 2)) {
                    f95Var7.Y();
                }
                return kxb.a;
            case 18:
                Composer composer8 = (Composer) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                f95 f95Var8 = (f95) composer8;
                if (f95Var8.V(1 & iIntValue12, (iIntValue12 & 3) != 2)) {
                    gkb.d(vv5.Z.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var8, 0, 0, 262142);
                } else {
                    f95Var8.Y();
                }
                return kxb.a;
            case 19:
                Composer composer9 = (Composer) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                f95 f95Var9 = (f95) composer9;
                if (f95Var9.V(1 & iIntValue13, (iIntValue13 & 3) != 2)) {
                    gkb.d(vv5.Y.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var9, 0, 0, 262142);
                } else {
                    f95Var9.Y();
                }
                return kxb.a;
            case 20:
                Composer composer10 = (Composer) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                f95 f95Var10 = (f95) composer10;
                if (!f95Var10.V(1 & iIntValue14, (iIntValue14 & 3) != 2)) {
                    f95Var10.Y();
                }
                return kxb.a;
            case 21:
                Composer composer11 = (Composer) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                f95 f95Var11 = (f95) composer11;
                if (f95Var11.V(1 & iIntValue15, (iIntValue15 & 3) != 2)) {
                    pca.b("Cancel", null, rre.j(16.0d, 400.0d, f95Var11), null, 0, false, 0, 0, null, f95Var11, 6, 1018);
                } else {
                    f95Var11.Y();
                }
                return kxb.a;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                Composer composer12 = (Composer) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                f95 f95Var12 = (f95) composer12;
                if (!f95Var12.V(1 & iIntValue16, (iIntValue16 & 3) != 2)) {
                    f95Var12.Y();
                }
                return kxb.a;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                Composer composer13 = (Composer) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                f95 f95Var13 = (f95) composer13;
                if (f95Var13.V(1 & iIntValue17, (iIntValue17 & 3) != 2)) {
                    gkb.d(p1c.c.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var13, 0, 0, 262142);
                } else {
                    f95Var13.Y();
                }
                return kxb.a;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                Composer composer14 = (Composer) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                f95 f95Var14 = (f95) composer14;
                if (f95Var14.V(1 & iIntValue18, (iIntValue18 & 3) != 2)) {
                    gkb.d(p1c.d.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var14, 0, 0, 262142);
                } else {
                    f95Var14.Y();
                }
                return kxb.a;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                Composer composer15 = (Composer) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                f95 f95Var15 = (f95) composer15;
                if (f95Var15.V(1 & iIntValue19, (iIntValue19 & 3) != 2)) {
                    gkb.d(p1c.a.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var15, 0, 0, 262142);
                } else {
                    f95Var15.Y();
                }
                return kxb.a;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                Composer composer16 = (Composer) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                f95 f95Var16 = (f95) composer16;
                if (f95Var16.V(1 & iIntValue20, (iIntValue20 & 3) != 2)) {
                    gkb.d(p1c.b.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var16, 0, 0, 262142);
                } else {
                    f95Var16.Y();
                }
                return kxb.a;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                Composer composer17 = (Composer) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                f95 f95Var17 = (f95) composer17;
                if (!f95Var17.V(1 & iIntValue21, (iIntValue21 & 3) != 2)) {
                    f95Var17.Y();
                }
                return kxb.a;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                c53 c53Var = (c53) obj;
                c53Var.getClass();
                j72 j72VarF = c73.f(c53Var, (dl2) obj2);
                return f86.c(j72VarF != null ? j72VarF.b : "character");
            default:
                c53 c53Var2 = (c53) obj;
                c53Var2.getClass();
                j72 j72VarF2 = c73.f(c53Var2, (dl2) obj2);
                return f86.b(Integer.valueOf(j72VarF2 != null ? j72VarF2.e : 2));
        }
    }

    public /* synthetic */ vg(int i, byte b) {
        this.a = i;
    }
}
