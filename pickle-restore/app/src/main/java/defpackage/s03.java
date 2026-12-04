package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s03 implements Function3 {
    public final /* synthetic */ int a;

    public /* synthetic */ s03(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        r20 r20Var = w16.D1;
        boolean z = false;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                bn bnVar = (bn) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((f95) composer).g(bnVar) : ((f95) composer).i(bnVar) ? 4 : 2;
                }
                f95 f95Var = (f95) composer;
                if (!f95Var.V(iIntValue & 1, (iIntValue & 19) != 18)) {
                    f95Var.Y();
                } else if (bnVar != null) {
                    f95Var.e0(430066429);
                    b8d.e(bnVar, null, doa.c, tb3.a, null, f95Var, (iIntValue & 14) | 25008, 232);
                    f95Var.q(false);
                } else {
                    f95Var.e0(430199729);
                    androidx.compose.runtime.MutableState<Object> lr7Var = rdc.a;
                    ev0.n(rdc.b(gt2.c(0.06f, gt2.b), gt2.c(0.09f, gt2.e)), doa.c, f95Var, 48);
                    f95Var.q(false);
                }
                return kxbVar;
            case 1:
                dd7 dd7Var = (dd7) obj;
                xc7 xc7Var = (xc7) obj2;
                dd7Var.getClass();
                xc7Var.getClass();
                int iZ0 = dd7Var.z0(12.0f);
                int i2 = iZ0 * 2;
                zk8 zk8VarX = xc7Var.x(ha3.i(i2, ((fa3) obj3).a, i2));
                return dd7Var.w(Math.max(0, zk8VarX.a - i2), Math.max(0, zk8VarX.b - i2), wj4.a, new wt1(iZ0, z ? 1 : 0, zk8VarX));
            case 2:
                ((Integer) obj3).intValue();
                ((String) obj).getClass();
                ((List) obj2).getClass();
                return kxbVar;
            case 3:
                i80 i80Var = (i80) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                i80Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((f95) composer2).g(i80Var) : ((f95) composer2).i(i80Var) ? 4 : 2;
                }
                f95 f95Var2 = (f95) composer2;
                if (f95Var2.V(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    vi1.a(i80Var, f95Var2, (iIntValue2 & 14) | 8);
                } else {
                    f95Var2.Y();
                }
                return kxbVar;
            case 4:
                i80 i80Var2 = (i80) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                i80Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= (iIntValue3 & 8) == 0 ? ((f95) composer3).g(i80Var2) : ((f95) composer3).i(i80Var2) ? 4 : 2;
                }
                f95 f95Var3 = (f95) composer3;
                if (f95Var3.V(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    mce.a(i80Var2, f95Var3, (iIntValue3 & 14) | 8);
                } else {
                    f95Var3.Y();
                }
                return kxbVar;
            case 5:
                i80 i80Var3 = (i80) obj;
                Composer composer4 = (Composer) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                i80Var3.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= (iIntValue4 & 8) == 0 ? ((f95) composer4).g(i80Var3) : ((f95) composer4).i(i80Var3) ? 4 : 2;
                }
                f95 f95Var4 = (f95) composer4;
                if (f95Var4.V(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    n4f.a(i80Var3, f95Var4, (iIntValue4 & 14) | 8);
                } else {
                    f95Var4.Y();
                }
                return kxbVar;
            case 6:
                i80 i80Var4 = (i80) obj;
                Composer composer5 = (Composer) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                i80Var4.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= (iIntValue5 & 8) == 0 ? ((f95) composer5).g(i80Var4) : ((f95) composer5).i(i80Var4) ? 4 : 2;
                }
                f95 f95Var5 = (f95) composer5;
                if (f95Var5.V(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    bge.a(i80Var4, f95Var5, (iIntValue5 & 14) | 8);
                } else {
                    f95Var5.Y();
                }
                return kxbVar;
            case 7:
                i80 i80Var5 = (i80) obj;
                Composer composer6 = (Composer) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                i80Var5.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= (iIntValue6 & 8) == 0 ? ((f95) composer6).g(i80Var5) : ((f95) composer6).i(i80Var5) ? 4 : 2;
                }
                f95 f95Var6 = (f95) composer6;
                if (f95Var6.V(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    gxe.a(i80Var5, f95Var6, (iIntValue6 & 14) | 8);
                } else {
                    f95Var6.Y();
                }
                return kxbVar;
            case 8:
                i80 i80Var6 = (i80) obj;
                Composer composer7 = (Composer) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                i80Var6.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= (iIntValue7 & 8) == 0 ? ((f95) composer7).g(i80Var6) : ((f95) composer7).i(i80Var6) ? 4 : 2;
                }
                f95 f95Var7 = (f95) composer7;
                if (f95Var7.V(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    k3f.a(i80Var6, f95Var7, (iIntValue7 & 14) | 8);
                } else {
                    f95Var7.Y();
                }
                return kxbVar;
            case 9:
                i80 i80Var7 = (i80) obj;
                Composer composer8 = (Composer) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                i80Var7.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? ((f95) composer8).g(i80Var7) : ((f95) composer8).i(i80Var7) ? 4 : 2;
                }
                f95 f95Var8 = (f95) composer8;
                if (f95Var8.V(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    zye.c(i80Var7, f95Var8, (iIntValue8 & 14) | 8);
                } else {
                    f95Var8.Y();
                }
                return kxbVar;
            case 10:
                i80 i80Var8 = (i80) obj;
                Composer composer9 = (Composer) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                i80Var8.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? ((f95) composer9).g(i80Var8) : ((f95) composer9).i(i80Var8) ? 4 : 2;
                }
                f95 f95Var9 = (f95) composer9;
                if (f95Var9.V(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    gce.a(i80Var8, f95Var9, (iIntValue9 & 14) | 8);
                } else {
                    f95Var9.Y();
                }
                return kxbVar;
            case 11:
                Composer composer10 = (Composer) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((cy0) obj).getClass();
                f95 f95Var10 = (f95) composer10;
                if (!f95Var10.V(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    f95Var10.Y();
                }
                return kxbVar;
            case 12:
                kotlin.jvm.functions.Function2<Object, Object, Object> q75Var = (kotlin.jvm.functions.Function2<Object, Object, Object>) obj;
                Composer composer11 = (Composer) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= ((f95) composer11).i(q75Var) ? 4 : 2;
                }
                f95 f95Var11 = (f95) composer11;
                if (f95Var11.V(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    q75Var.invoke(f95Var11, Integer.valueOf(iIntValue11 & 14));
                } else {
                    f95Var11.Y();
                }
                return kxbVar;
            case 13:
                kotlin.jvm.functions.Function2<Object, Object, Object> q75Var2 = (kotlin.jvm.functions.Function2<Object, Object, Object>) obj;
                Composer composer12 = (Composer) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= ((f95) composer12).i(q75Var2) ? 4 : 2;
                }
                f95 f95Var12 = (f95) composer12;
                if (f95Var12.V(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    q75Var2.invoke(f95Var12, Integer.valueOf(iIntValue12 & 14));
                } else {
                    f95Var12.Y();
                }
                return kxbVar;
            case 14:
                Composer composer13 = (Composer) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var13 = (f95) composer13;
                if (f95Var13.V(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    gkb.d(w16.E1.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var13, 0, 0, 262142);
                } else {
                    f95Var13.Y();
                }
                return kxbVar;
            case 15:
                Composer composer14 = (Composer) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var14 = (f95) composer14;
                if (f95Var14.V(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    gkb.d(r20Var.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var14, 0, 0, 262142);
                } else {
                    f95Var14.Y();
                }
                return kxbVar;
            case 16:
                Composer composer15 = (Composer) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var15 = (f95) composer15;
                if (f95Var15.V(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    gkb.d(w16.d.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var15, 0, 0, 262142);
                } else {
                    f95Var15.Y();
                }
                return kxbVar;
            case 17:
                i80 i80Var9 = (i80) obj;
                Composer composer16 = (Composer) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                i80Var9.getClass();
                if ((iIntValue16 & 6) == 0) {
                    iIntValue16 |= (iIntValue16 & 8) == 0 ? ((f95) composer16).g(i80Var9) : ((f95) composer16).i(i80Var9) ? 4 : 2;
                }
                f95 f95Var16 = (f95) composer16;
                if (f95Var16.V(iIntValue16 & 1, (iIntValue16 & 19) != 18)) {
                    lf2.a(i80Var9, f95Var16, (iIntValue16 & 14) | 8);
                } else {
                    f95Var16.Y();
                }
                return kxbVar;
            case 18:
                i80 i80Var10 = (i80) obj;
                Composer composer17 = (Composer) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                i80Var10.getClass();
                if ((iIntValue17 & 6) == 0) {
                    iIntValue17 |= (iIntValue17 & 8) == 0 ? ((f95) composer17).g(i80Var10) : ((f95) composer17).i(i80Var10) ? 4 : 2;
                }
                f95 f95Var17 = (f95) composer17;
                if (f95Var17.V(iIntValue17 & 1, (iIntValue17 & 19) != 18)) {
                    doe.a(i80Var10, f95Var17, (iIntValue17 & 14) | 8);
                } else {
                    f95Var17.Y();
                }
                return kxbVar;
            case 19:
                i80 i80Var11 = (i80) obj;
                Composer composer18 = (Composer) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                i80Var11.getClass();
                if ((iIntValue18 & 6) == 0) {
                    iIntValue18 |= (iIntValue18 & 8) == 0 ? ((f95) composer18).g(i80Var11) : ((f95) composer18).i(i80Var11) ? 4 : 2;
                }
                f95 f95Var18 = (f95) composer18;
                if (f95Var18.V(iIntValue18 & 1, (iIntValue18 & 19) != 18)) {
                    wie.a(i80Var11, f95Var18, (iIntValue18 & 14) | 8);
                } else {
                    f95Var18.Y();
                }
                return kxbVar;
            case 20:
                Composer composer19 = (Composer) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var19 = (f95) composer19;
                if (f95Var19.V(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    gkb.d(r20Var.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var19, 0, 0, 262142);
                } else {
                    f95Var19.Y();
                }
                return kxbVar;
            case 21:
                Composer composer20 = (Composer) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var20 = (f95) composer20;
                if (f95Var20.V(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    gkb.d(r20Var.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var20, 0, 0, 262142);
                } else {
                    f95Var20.Y();
                }
                return kxbVar;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                Composer composer21 = (Composer) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((tk9) obj).getClass();
                f95 f95Var21 = (f95) composer21;
                if (f95Var21.V(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    gkb.d(r20Var.a(), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, f95Var21, 0, 0, 262142);
                } else {
                    f95Var21.Y();
                }
                return kxbVar;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ac3 ac3Var = (ac3) obj;
                Composer composer22 = (Composer) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                if ((iIntValue22 & 6) == 0) {
                    iIntValue22 |= ((f95) composer22).g(ac3Var) ? 4 : 2;
                }
                f95 f95Var22 = (f95) composer22;
                if (f95Var22.V(iIntValue22 & 1, (iIntValue22 & 19) != 18)) {
                    sx0.a(fzc.d(doa.f(doa.d(tpe.n(dl7.b, 0.0f, cc3.g, 1), 1.0f), cc3.f), ac3Var.c, hxe.a), f95Var22, 0);
                } else {
                    f95Var22.Y();
                }
                return kxbVar;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                i80 i80Var12 = (i80) obj;
                int iIntValue23 = ((Integer) obj3).intValue();
                i80Var12.getClass();
                gu9.a(i80Var12, (Composer) obj2, iIntValue23 & 14);
                return kxbVar;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                i80 i80Var13 = (i80) obj;
                int iIntValue24 = ((Integer) obj3).intValue();
                i80Var13.getClass();
                w5f.a(i80Var13, (Composer) obj2, iIntValue24 & 14);
                return kxbVar;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                i80 i80Var14 = (i80) obj;
                int iIntValue25 = ((Integer) obj3).intValue();
                i80Var14.getClass();
                dza.b(i80Var14, (Composer) obj2, iIntValue25 & 14);
                return kxbVar;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                i80 i80Var15 = (i80) obj;
                int iIntValue26 = ((Integer) obj3).intValue();
                i80Var15.getClass();
                mee.a(i80Var15, (Composer) obj2, iIntValue26 & 14);
                return kxbVar;
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                i80 i80Var16 = (i80) obj;
                int iIntValue27 = ((Integer) obj3).intValue();
                i80Var16.getClass();
                uzc.a(i80Var16, (Composer) obj2, iIntValue27 & 14);
                return kxbVar;
            default:
                i80 i80Var17 = (i80) obj;
                int iIntValue28 = ((Integer) obj3).intValue();
                i80Var17.getClass();
                s0f.a(i80Var17, (Composer) obj2, iIntValue28 & 14);
                return kxbVar;
        }
    }
}
