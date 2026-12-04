package defpackage;

import android.media.MediaCodec;
import androidx.media3.common.b;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yo implements Comparator {
    public final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.a;
        iv2 iv2Var = kv2.a;
        int i2 = 1;
        switch (i) {
            case 0:
                return x16.e(((zt8) obj2).a, ((zt8) obj).a);
            case 1:
                return Integer.bitCount(((Integer) obj2).intValue()) - Integer.bitCount(((Integer) obj).intValue());
            case 2:
                return Integer.compare(((b) obj2).k, ((b) obj).k);
            case 3:
                return Integer.compare(((rm1) obj2).b, ((rm1) obj).b);
            case 4:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 5:
                return Integer.compare(((gt3) ((List) obj).get(0)).f, ((gt3) ((List) obj2).get(0)).f);
            case 6:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i3 = 9;
                int i4 = 10;
                return iv2.h(nt3.c((nt3) Collections.max(list, new yo(i3)), (nt3) Collections.max(list2, new yo(i3)))).a(list.size(), list2.size()).d((nt3) Collections.max(list, new yo(i4)), (nt3) Collections.max(list2, new yo(i4)), new yo(i4)).g();
            case 7:
                return ((ft3) Collections.max((List) obj)).compareTo((ft3) Collections.max((List) obj2));
            case 8:
                return ((kt3) ((List) obj).get(0)).compareTo((kt3) ((List) obj2).get(0));
            case 9:
                return nt3.c((nt3) obj, (nt3) obj2);
            case 10:
                nt3 nt3Var = (nt3) obj;
                nt3 nt3Var2 = (nt3) obj2;
                boolean z = nt3Var.e;
                int i5 = nt3Var.Z;
                m78 m78VarA = (z && nt3Var.X) ? ot3.k : ot3.k.a();
                nt3Var.f.getClass();
                kv2 kv2VarD = iv2Var.e(nt3Var.M1, nt3Var2.M1).d(Integer.valueOf(nt3Var.y1), Integer.valueOf(nt3Var2.y1), m78VarA);
                if (nt3Var.I1 && nt3Var.K1) {
                    kv2VarD = kv2VarD.a(nt3Var.L1, nt3Var2.L1);
                }
                return kv2VarD.e(nt3Var.J1, nt3Var2.J1).d(Integer.valueOf(i5), Integer.valueOf(nt3Var2.Z), m78VarA).g();
            case 11:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i6 = 0; i6 < bArr.length; i6++) {
                    byte b = bArr[i6];
                    byte b2 = bArr2[i6];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 12:
                return x16.e(((g26) obj).b, ((g26) obj2).b);
            case 13:
                lw5 lw5Var = (lw5) obj;
                lw5 lw5Var2 = (lw5) obj2;
                return (lw5Var.b - lw5Var.a) - (lw5Var2.b - lw5Var2.a);
            case 14:
                yg6 yg6Var = (yg6) obj;
                yg6 yg6Var2 = (yg6) obj2;
                float f = yg6Var.U1.p.T1;
                float f2 = yg6Var2.U1.p.T1;
                return f == f2 ? x16.e(yg6Var.x(), yg6Var2.x()) : Float.compare(f, f2);
            case 15:
                return x16.e(((ck6) obj).getIndex(), ((ck6) obj2).getIndex());
            case 16:
                ((xpb) obj).getClass();
                ((xpb) obj2).getClass();
                return Integer.compare(1, 1);
            case 17:
                return ((gh0) obj).a.compareTo(((gh0) obj2).a);
            case 18:
                return ((ipa) obj).a - ((ipa) obj2).a;
            case 19:
                return Float.compare(((ipa) obj).c, ((ipa) obj2).c);
            case 20:
                spa spaVar = (spa) obj;
                spa spaVar2 = (spa) obj2;
                return iv2Var.b(spaVar.a, spaVar2.a).b(spaVar.b, spaVar2.b).a(spaVar.c, spaVar2.c).g();
            case 21:
                cxa cxaVar = (cxa) obj;
                cxa cxaVar2 = (cxa) obj2;
                int iCompare = Integer.compare(cxaVar2.b, cxaVar.b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = cxaVar.c.compareTo(cxaVar2.c);
                return iCompareTo != 0 ? iCompareTo : cxaVar.d.compareTo(cxaVar2.d);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                cxa cxaVar3 = (cxa) obj;
                cxa cxaVar4 = (cxa) obj2;
                int iCompare2 = Integer.compare(cxaVar4.a, cxaVar3.a);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = cxaVar4.c.compareTo(cxaVar3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : cxaVar4.d.compareTo(cxaVar3.d);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                zi0 zi0Var = (zi0) obj2;
                Class cls = ((zi0) obj).a.j;
                int i7 = cls == MediaCodec.class ? 2 : (cls == ks8.class || cls == f3b.class) ? 0 : 1;
                Class cls2 = zi0Var.a.j;
                if (cls2 == MediaCodec.class) {
                    i2 = 2;
                } else if (cls2 == ks8.class || cls2 == f3b.class) {
                    i2 = 0;
                }
                return i7 - i2;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return Integer.compare(((xbc) obj).a.b, ((xbc) obj2).a.b);
            default:
                return Long.compare(((wbc) obj).b, ((wbc) obj2).b);
        }
    }

    public /* synthetic */ yo(int i) {
        this.a = i;
    }
}
