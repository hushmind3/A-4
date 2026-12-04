package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import android.view.GestureDetector;
import android.view.View;
import androidx.media3.common.util.GlUtil.GlException;
import com.google.android.gms.common.Feature;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final byte[] f = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
    public static final byte[] g = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};
    public static final int[] h = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, 250, 239, 197, 145};
    public static final int[] i = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};
    public static final int[] j = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public Object d;
    public Object e;

    public j(boolean z, int i2) {
        this.a = 5;
        this.c = z;
        this.b = i2;
        this.d = new ArrayDeque(i2);
        this.e = new ArrayDeque(i2);
    }

    public static j b() {
        j jVar = new j(4);
        jVar.c = true;
        jVar.b = 0;
        return jVar;
    }

    public static j h() {
        j jVar = new j(0);
        jVar.d = null;
        ((jh3) lh3.d.get()).getClass();
        return jVar;
    }

    public static int j(int i2, int i3) {
        return (i2 << (-i3)) | (i2 >>> i3);
    }

    public static int k(int i2) {
        byte[] bArr = f;
        return (bArr[(i2 >> 24) & 255] << 24) | (bArr[i2 & 255] & 255) | ((bArr[(i2 >> 8) & 255] & 255) << 8) | ((bArr[(i2 >> 16) & 255] & 255) << 16);
    }

    public j a() {
        p4f.a("execute parameter required", ((z99) this.d) != null);
        return new j(this, (Feature[]) this.e, this.c, this.b);
    }

    public void c(int i2) {
        switch (this.a) {
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.e;
                WeakReference weakReference = bottomSheetBehavior.U;
                if (weakReference != null && weakReference.get() != null) {
                    this.b = i2;
                    if (!this.c) {
                        View view = (View) bottomSheetBehavior.U.get();
                        i6 i6Var = (i6) this.d;
                        WeakHashMap weakHashMap = s7c.a;
                        view.postOnAnimation(i6Var);
                        this.c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.e;
                WeakReference weakReference2 = sideSheetBehavior.p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.b = i2;
                    if (!this.c) {
                        View view2 = (View) sideSheetBehavior.p.get();
                        hs8 hs8Var = (hs8) this.d;
                        WeakHashMap weakHashMap2 = s7c.a;
                        view2.postOnAnimation(hs8Var);
                        this.c = true;
                    }
                    break;
                }
                break;
        }
    }

    public void d(kb5 kb5Var, int i2, int i3) throws GlException {
        int i4;
        int i5;
        int i6;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        q4f.q(arrayDeque.isEmpty());
        q4f.q(((ArrayDeque) this.e).isEmpty());
        for (int i7 = 0; i7 < this.b; i7++) {
            if (this.c) {
                hhe.b(i2, i3);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                hhe.e();
                i4 = iArr[0];
                hhe.c(3553, i4, 9729);
                i5 = i2;
                i6 = i3;
                GLES20.glTexImage2D(3553, 0, 34842, i5, i6, 0, 6408, 5131, null);
                hhe.e();
            } else {
                hhe.b(i2, i3);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                hhe.e();
                i4 = iArr2[0];
                hhe.c(3553, i4, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i2, i3, 0, 6408, 5121, null);
                hhe.e();
                i5 = i2;
                i6 = i3;
            }
            arrayDeque.add(kb5Var.m(i4, i5, i6));
        }
    }

    public void e() {
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        ArrayDeque arrayDeque2 = (ArrayDeque) this.e;
        Iterable[] iterableArr = {arrayDeque, arrayDeque2};
        for (int i2 = 0; i2 < 2; i2++) {
            iterableArr[i2].getClass();
        }
        Iterator it = new v05(iterableArr).iterator();
        while (true) {
            c36 c36Var = (c36) it;
            if (!c36Var.hasNext()) {
                arrayDeque.clear();
                arrayDeque2.clear();
                return;
            }
            ((tb5) c36Var.next()).a();
        }
    }

    public void f(kb5 kb5Var, int i2, int i3) throws GlException {
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        ArrayDeque arrayDeque2 = (ArrayDeque) this.e;
        Iterable[] iterableArr = {arrayDeque, arrayDeque2};
        for (int i4 = 0; i4 < 2; i4++) {
            iterableArr[i4].getClass();
        }
        if (!((c36) new v05(iterableArr).iterator()).hasNext()) {
            d(kb5Var, i2, i3);
            return;
        }
        Iterable[] iterableArr2 = {arrayDeque, arrayDeque2};
        for (int i5 = 0; i5 < 2; i5++) {
            iterableArr2[i5].getClass();
        }
        tb5 tb5Var = (tb5) ((c36) new v05(iterableArr2).iterator()).next();
        if (tb5Var.c == i2 && tb5Var.d == i3) {
            return;
        }
        e();
        d(kb5Var, i2, i3);
    }

    public int g() {
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        Iterable[] iterableArr = {arrayDeque, (ArrayDeque) this.e};
        for (int i2 = 0; i2 < 2; i2++) {
            iterableArr[i2].getClass();
        }
        return !((c36) new v05(iterableArr).iterator()).hasNext() ? this.b : arrayDeque.size();
    }

    public int i(byte[] bArr, byte[] bArr2) {
        int[][] iArr = (int[][]) this.d;
        int i2 = 0;
        if (iArr == null) {
            in3.j("AES engine not initialised");
            return 0;
        }
        int i3 = 16;
        if (bArr.length - 16 < 0) {
            throw new DataLengthException("input buffer too short");
        }
        if (bArr2.length - 16 < 0) {
            throw new OutputLengthException("output buffer too short");
        }
        int i4 = 1;
        int i5 = 8;
        if (this.c) {
            int iE = r1f.e(bArr, 0);
            int iE2 = r1f.e(bArr, 4);
            int iE3 = r1f.e(bArr, 8);
            int iE4 = r1f.e(bArr, 12);
            int[] iArr2 = iArr[0];
            int i6 = iE ^ iArr2[0];
            int iJ = iE2 ^ iArr2[1];
            int iJ2 = iE3 ^ iArr2[2];
            int iJ3 = iE4 ^ iArr2[3];
            int i7 = 1;
            while (true) {
                int i8 = this.b - i4;
                int[] iArr3 = i;
                if (i7 >= i8) {
                    int i9 = i2;
                    int i10 = i4;
                    int iJ4 = (((iArr3[i6 & 255] ^ j(iArr3[(iJ >> 8) & 255], 24)) ^ j(iArr3[(iJ2 >> 16) & 255], 16)) ^ j(iArr3[(iJ3 >> 24) & 255], 8)) ^ iArr[i7][i9];
                    int iJ5 = (((iArr3[iJ & 255] ^ j(iArr3[(iJ2 >> 8) & 255], 24)) ^ j(iArr3[(iJ3 >> 16) & 255], 16)) ^ j(iArr3[(i6 >> 24) & 255], 8)) ^ iArr[i7][i10];
                    int iJ6 = (((iArr3[iJ2 & 255] ^ j(iArr3[(iJ3 >> 8) & 255], 24)) ^ j(iArr3[(i6 >> 16) & 255], 16)) ^ j(iArr3[(iJ >> 24) & 255], 8)) ^ iArr[i7][2];
                    int iJ7 = ((iArr3[iJ3 & 255] ^ j(iArr3[(i6 >> 8) & 255], 24)) ^ j(iArr3[(iJ >> 16) & 255], 16)) ^ j(iArr3[(iJ2 >> 24) & 255], 8);
                    int i11 = i7 + 1;
                    int i12 = iJ7 ^ iArr[i7][3];
                    byte[] bArr3 = f;
                    int i13 = (bArr3[iJ4 & 255] & 255) ^ ((bArr3[(iJ5 >> 8) & 255] & 255) << 8);
                    byte[] bArr4 = (byte[]) this.e;
                    int i14 = (i13 ^ ((bArr4[(iJ6 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i12 >> 24) & 255] << 24);
                    int[] iArr4 = iArr[i11];
                    int i15 = iArr4[i9] ^ i14;
                    int i16 = ((((bArr4[iJ5 & 255] & 255) ^ ((bArr3[(iJ6 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i12 >> 16) & 255] & 255) << 16)) ^ (bArr4[(iJ4 >> 24) & 255] << 24)) ^ iArr4[i10];
                    int i17 = ((((bArr4[iJ6 & 255] & 255) ^ ((bArr3[(i12 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(iJ4 >> 16) & 255] & 255) << 16)) ^ (bArr3[(iJ5 >> 24) & 255] << 24)) ^ iArr4[2];
                    int i18 = ((((bArr4[(iJ5 >> 16) & 255] & 255) << 16) ^ ((bArr4[i12 & 255] & 255) ^ ((bArr4[(iJ4 >> 8) & 255] & 255) << 8))) ^ (bArr3[(iJ6 >> 24) & 255] << 24)) ^ iArr4[3];
                    r1f.d(bArr2, i15, i9);
                    r1f.d(bArr2, i16, 4);
                    r1f.d(bArr2, i17, 8);
                    r1f.d(bArr2, i18, 12);
                    return 16;
                }
                int i19 = i4;
                int iJ8 = (((iArr3[i6 & 255] ^ j(iArr3[(iJ >> 8) & 255], 24)) ^ j(iArr3[(iJ2 >> 16) & 255], 16)) ^ j(iArr3[(iJ3 >> 24) & 255], 8)) ^ iArr[i7][i2];
                int iJ9 = (((j(iArr3[(iJ2 >> 8) & 255], 24) ^ iArr3[iJ & 255]) ^ j(iArr3[(iJ3 >> 16) & 255], 16)) ^ j(iArr3[(i6 >> 24) & 255], 8)) ^ iArr[i7][i19];
                int iJ10 = (((j(iArr3[(iJ3 >> 8) & 255], 24) ^ iArr3[iJ2 & 255]) ^ j(iArr3[(i6 >> 16) & 255], 16)) ^ j(iArr3[(iJ >> 24) & 255], 8)) ^ iArr[i7][2];
                int iJ11 = ((iArr3[iJ3 & 255] ^ j(iArr3[(i6 >> 8) & 255], 24)) ^ j(iArr3[(iJ >> 16) & 255], 16)) ^ j(iArr3[(iJ2 >> 24) & 255], 8);
                int i20 = i7 + 1;
                int i21 = iJ11 ^ iArr[i7][3];
                int iJ12 = (((iArr3[iJ8 & 255] ^ j(iArr3[(iJ9 >> 8) & 255], 24)) ^ j(iArr3[(iJ10 >> 16) & 255], 16)) ^ j(iArr3[(i21 >> 24) & 255], 8)) ^ iArr[i20][i2];
                iJ = (((iArr3[iJ9 & 255] ^ j(iArr3[(iJ10 >> 8) & 255], 24)) ^ j(iArr3[(i21 >> 16) & 255], 16)) ^ j(iArr3[(iJ8 >> 24) & 255], 8)) ^ iArr[i20][i19];
                iJ2 = iArr[i20][2] ^ (((j(iArr3[(i21 >> 8) & 255], 24) ^ iArr3[iJ10 & 255]) ^ j(iArr3[(iJ8 >> 16) & 255], 16)) ^ j(iArr3[(iJ9 >> 24) & 255], 8));
                i7 += 2;
                iJ3 = (((iArr3[i21 & 255] ^ j(iArr3[(iJ8 >> 8) & 255], 24)) ^ j(iArr3[(iJ9 >> 16) & 255], 16)) ^ j(iArr3[(iJ10 >> 24) & 255], 8)) ^ iArr[i20][3];
                i6 = iJ12;
                i4 = i19;
                i2 = i2;
            }
        } else {
            int i22 = 1;
            int iE5 = r1f.e(bArr, 0);
            int iE6 = r1f.e(bArr, 4);
            int iE7 = r1f.e(bArr, 8);
            int iE8 = r1f.e(bArr, 12);
            int i23 = this.b;
            int[] iArr5 = iArr[i23];
            int i24 = iE5 ^ iArr5[0];
            int iJ13 = iArr5[1] ^ iE6;
            int i25 = iE7 ^ iArr5[2];
            int i26 = i23 - 1;
            int iJ14 = iE8 ^ iArr5[3];
            while (true) {
                int[] iArr6 = j;
                if (i26 <= i22) {
                    int iJ15 = (((iArr6[i24 & 255] ^ j(iArr6[(iJ14 >> 8) & 255], 24)) ^ j(iArr6[(i25 >> 16) & 255], 16)) ^ j(iArr6[(iJ13 >> 24) & 255], 8)) ^ iArr[i26][0];
                    int iJ16 = (((iArr6[iJ13 & 255] ^ j(iArr6[(i24 >> 8) & 255], 24)) ^ j(iArr6[(iJ14 >> 16) & 255], 16)) ^ j(iArr6[(i25 >> 24) & 255], 8)) ^ iArr[i26][1];
                    int iJ17 = (((iArr6[i25 & 255] ^ j(iArr6[(iJ13 >> 8) & 255], 24)) ^ j(iArr6[(i24 >> 16) & 255], 16)) ^ j(iArr6[(iJ14 >> 24) & 255], 8)) ^ iArr[i26][2];
                    int iJ18 = (((iArr6[iJ14 & 255] ^ j(iArr6[(i25 >> 8) & 255], 24)) ^ j(iArr6[(iJ13 >> 16) & 255], 16)) ^ j(iArr6[(i24 >> 24) & 255], 8)) ^ iArr[i26][3];
                    byte[] bArr5 = g;
                    int i27 = bArr5[iJ15 & 255] & 255;
                    byte[] bArr6 = (byte[]) this.e;
                    int i28 = ((i27 ^ ((bArr6[(iJ18 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(iJ17 >> 16) & 255] & 255) << 16)) ^ (bArr5[(iJ16 >> 24) & 255] << 24);
                    int[] iArr7 = iArr[0];
                    int i29 = i28 ^ iArr7[0];
                    int i30 = ((((bArr6[iJ16 & 255] & 255) ^ ((bArr6[(iJ15 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(iJ18 >> 16) & 255] & 255) << 16)) ^ (bArr6[(iJ17 >> 24) & 255] << 24)) ^ iArr7[1];
                    int i31 = ((((bArr6[iJ17 & 255] & 255) ^ ((bArr5[(iJ16 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(iJ15 >> 16) & 255] & 255) << 16)) ^ (bArr6[(iJ18 >> 24) & 255] << 24)) ^ iArr7[2];
                    int i32 = ((bArr6[(iJ15 >> 24) & 255] << 24) ^ (((bArr5[iJ18 & 255] & 255) ^ ((bArr6[(iJ17 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(iJ16 >> 16) & 255] & 255) << 16))) ^ iArr7[3];
                    r1f.d(bArr2, i29, 0);
                    r1f.d(bArr2, i30, 4);
                    r1f.d(bArr2, i31, 8);
                    r1f.d(bArr2, i32, 12);
                    return 16;
                }
                int iJ19 = (((iArr6[i24 & 255] ^ j(iArr6[(iJ14 >> 8) & 255], 24)) ^ j(iArr6[(i25 >> 16) & 255], i3)) ^ j(iArr6[(iJ13 >> 24) & 255], i5)) ^ iArr[i26][0];
                int iJ20 = (((iArr6[iJ13 & 255] ^ j(iArr6[(i24 >> 8) & 255], 24)) ^ j(iArr6[(iJ14 >> 16) & 255], i3)) ^ j(iArr6[(i25 >> 24) & 255], i5)) ^ iArr[i26][1];
                int iJ21 = (((iArr6[i25 & 255] ^ j(iArr6[(iJ13 >> 8) & 255], 24)) ^ j(iArr6[(i24 >> 16) & 255], i3)) ^ j(iArr6[(iJ14 >> 24) & 255], i5)) ^ iArr[i26][2];
                int iJ22 = ((iArr6[iJ14 & 255] ^ j(iArr6[(i25 >> 8) & 255], 24)) ^ j(iArr6[(iJ13 >> 16) & 255], i3)) ^ j(iArr6[(i24 >> 24) & 255], i5);
                int i33 = i26 - 1;
                int i34 = iJ22 ^ iArr[i26][3];
                int iJ23 = (((iArr6[iJ19 & 255] ^ j(iArr6[(i34 >> 8) & 255], 24)) ^ j(iArr6[(iJ21 >> 16) & 255], i3)) ^ j(iArr6[(iJ20 >> 24) & 255], i5)) ^ iArr[i33][0];
                iJ13 = (((iArr6[iJ20 & 255] ^ j(iArr6[(iJ19 >> 8) & 255], 24)) ^ j(iArr6[(i34 >> 16) & 255], i3)) ^ j(iArr6[(iJ21 >> 24) & 255], i5)) ^ iArr[i33][1];
                int iJ24 = (((j(iArr6[(iJ20 >> 8) & 255], 24) ^ iArr6[iJ21 & 255]) ^ j(iArr6[(iJ19 >> 16) & 255], i3)) ^ j(iArr6[(i34 >> 24) & 255], 8)) ^ iArr[i33][2];
                i26 -= 2;
                iJ14 = (((iArr6[i34 & 255] ^ j(iArr6[(iJ21 >> 8) & 255], 24)) ^ j(iArr6[(iJ20 >> 16) & 255], i3)) ^ j(iArr6[(iJ19 >> 24) & 255], 8)) ^ iArr[i33][3];
                i24 = iJ23;
                i25 = iJ24;
                i3 = 16;
                i5 = 8;
                i22 = 1;
            }
        }
    }

    public tb5 l() {
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (arrayDeque.isEmpty()) {
            in3.j("Textures are all in use. Please release in-use textures before calling useTexture.");
            return null;
        }
        tb5 tb5Var = (tb5) arrayDeque.remove();
        ((ArrayDeque) this.e).add(tb5Var);
        return tb5Var;
    }

    public j(j jVar, Feature[] featureArr, boolean z, int i2) {
        this.a = 7;
        this.e = jVar;
        this.d = featureArr;
        boolean z2 = false;
        if (featureArr != null && z) {
            z2 = true;
        }
        this.c = z2;
        this.b = i2;
    }

    public j(my7 my7Var, ul4 ul4Var, boolean z, int i2) {
        this.a = 6;
        this.e = my7Var;
        this.d = ul4Var;
        this.c = z;
        this.b = i2;
    }

    public /* synthetic */ j(int i2) {
        this.a = i2;
    }

    public j(SideSheetBehavior sideSheetBehavior) {
        this.a = 3;
        this.e = sideSheetBehavior;
        this.d = new hs8(this, 8);
    }

    public j(BottomSheetBehavior bottomSheetBehavior) {
        this.a = 1;
        this.e = bottomSheetBehavior;
        this.d = new i6(this, 4);
    }

    public j(Context context, qk qkVar) {
        this.a = 2;
        this.d = qkVar;
        this.b = 0;
        this.e = new GestureDetector(context, new qt5(this));
    }
}
