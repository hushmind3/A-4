package defpackage;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cib implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ cib(int i) {
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        pkb pkbVarB;
        ywa ywaVar;
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                gib gibVar = (gib) obj;
                String str = gibVar.g.b;
                long j = gibVar.f;
                int i2 = ukb.c;
                int iB = dge.b((int) (j & 4294967295L), str);
                if (iB != -1) {
                    return new dz3(0, iB - ((int) (4294967295L & gibVar.f)));
                }
                return null;
            case 1:
                gib gibVar2 = (gib) obj;
                Integer numE = gibVar2.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j2 = gibVar2.f;
                int i3 = ukb.c;
                return new dz3(((int) (4294967295L & j2)) - iIntValue, 0);
            case 2:
                gib gibVar3 = (gib) obj;
                Integer numD = gibVar3.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j3 = gibVar3.f;
                int i4 = ukb.c;
                return new dz3(0, iIntValue2 - ((int) (4294967295L & j3)));
            case 3:
                gib gibVar4 = (gib) obj;
                Integer numC = gibVar4.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j4 = gibVar4.f;
                int i5 = ukb.c;
                return new dz3(((int) (4294967295L & j4)) - iIntValue3, 0);
            case 4:
                gib gibVar5 = (gib) obj;
                Integer numB = gibVar5.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j5 = gibVar5.f;
                int i6 = ukb.c;
                return new dz3(0, iIntValue4 - ((int) (4294967295L & j5)));
            case 5:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                n78 n78Var = ((Boolean) obj2).booleanValue() ? n78.a : n78.b;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new lib(n78Var, ((Float) obj3).floatValue());
            case 6:
                return kxbVar;
            case 7:
                ((jkb) obj).getClass();
                return kxbVar;
            case 8:
                ((tba) obj).getClass();
                return kxbVar;
            case 9:
                ((Long) obj).getClass();
                return kxbVar;
            case 10:
                ((Long) obj).getClass();
                return kxbVar;
            case 11:
                ((Long) obj).getClass();
                return kxbVar;
            case 12:
                ((Long) obj).getClass();
                return kxbVar;
            case 13:
                return kxbVar;
            case 14:
                return kxbVar;
            case 15:
                nu nuVar = (nu) obj;
                Object obj4 = nuVar.a;
                if (!(obj4 instanceof qp6) || (pkbVarB = ((qp6) obj4).b()) == null || (pkbVarB.a == null && pkbVarB.b == null && pkbVarB.c == null && pkbVarB.d == null)) {
                    return at2.b(nuVar);
                }
                Object obj5 = nuVar.a;
                obj5.getClass();
                pkb pkbVarB2 = ((qp6) obj5).b();
                if (pkbVarB2 == null || (ywaVar = pkbVarB2.a) == null) {
                    ywaVar = new ywa(0L, 0L, (m35) null, (i35) null, (j35) null, (l25) null, (String) null, 0L, (sp0) null, (cjb) null, (l17) null, 0L, (mhb) null, (yia) null, 65535);
                }
                return at2.b(nuVar, new nu(ywaVar, nuVar.b, nuVar.c));
            case 16:
                ((tba) obj).a(pba.B, kxbVar);
                return kxbVar;
            case 17:
                ((fe9) obj).getClass();
                return kxbVar;
            case 18:
                o8a o8aVar = (o8a) obj;
                long j6 = o8aVar.f;
                rra rraVar = o8aVar.X;
                if (rraVar != null) {
                    rraVar.d(o8aVar, i2f.a, o8aVar.g);
                }
                long j7 = o8aVar.f;
                if (j6 != j7) {
                    i8a i8aVar = o8aVar.C1;
                    if (i8aVar != null) {
                        if (i8aVar.a > j7) {
                            o8aVar.B0();
                        } else {
                            i8aVar.g = j7;
                            if (i8aVar.b == null) {
                                i8aVar.h = ic7.j((1.0d - ((double) i8aVar.e.a(0))) * o8aVar.f);
                            }
                        }
                    } else if (j7 != 0) {
                        o8aVar.G0();
                    }
                }
                return kxbVar;
            case 19:
                ((ta6) obj).getClass();
                return "*";
            case 20:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 21:
                return pwb.b((byte[]) obj);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                gzb gzbVar = (gzb) obj;
                gzbVar.getClass();
                return gzbVar.i;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return kxbVar;
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((s2c) obj).getClass();
                return kxbVar;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new eu(((Float) obj).floatValue());
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new eu(((Integer) obj).intValue());
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return Integer.valueOf((int) ((eu) obj).a);
            default:
                return new eu(((c74) obj).a);
        }
    }

    public /* synthetic */ cib(Object obj, int i) {
        this.a = i;
    }
}
