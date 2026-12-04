package defpackage;

import com.stytch.sdk.BuildConfig;
import java.nio.charset.Charset;
import java.security.Signature;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j7a {
    public static final Map a = bb7.j(new vb8("prod", "Kz9GBEBjv19Fkw5pNl8SMz3a1yIYzXePIIG42dGRAEs="), new vb8("dev", "CkEZLhRl2AhgdcuG3xZuESRhENMxfHJ/jQotJ6yA6ZM="));

    /* JADX WARN: Code duplicated, block: B:117:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:155:0x023d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:321:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:415:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x0117  */
    public static String a(f7a f7aVar, mda mdaVar) {
        byte[] bArrDecode;
        String str;
        byte[] bArrDecode2;
        boolean zF;
        b bVar;
        String strA;
        byte[] bArrDecode3;
        String str2;
        ECPublicKey eCPublicKeyF;
        g7a g7aVar;
        String strA2;
        b bVarE;
        b bVar2;
        String strA3;
        b bVar3;
        Long lB;
        Long lB2;
        boolean zVerify;
        boolean zVerify2;
        g7a g7aVar2;
        Long lB3;
        Long lB4;
        String strA4;
        String strA5;
        int iN;
        byte[] bArrH;
        boolean zVerify3;
        g7a g7aVar3;
        char c;
        byte[] bArrG;
        long j;
        byte[] bArrH2;
        byte[] bArrH3;
        byte[] bArrH4;
        b bVar4;
        b bVar5;
        g7a g7aVar4;
        b bVarE2;
        Long lB5;
        String strA6;
        String strA7;
        f7aVar.getClass();
        mdaVar.getClass();
        h7a h7aVar = null;
        if (f7aVar.c == e7a.Bundle) {
            return null;
        }
        String str3 = f7aVar.a;
        Map map = f7aVar.b;
        String str4 = mdaVar == mda.PROD ? "prod" : "dev";
        Map map2 = a;
        map2.getClass();
        String str5 = (String) map2.get(str4);
        if (str5 != null) {
            try {
                bArrDecode = Base64.getDecoder().decode(str5);
            } catch (IllegalArgumentException unused) {
                bArrDecode = null;
            }
            if (bArrDecode == null || (str = (String) map.get(str4)) == null) {
                zF = false;
            } else {
                try {
                    bArrDecode2 = Base64.getDecoder().decode(str);
                } catch (IllegalArgumentException unused2) {
                    bArrDecode2 = null;
                }
                if (bArrDecode2 == null) {
                    zF = false;
                } else {
                    try {
                        org.bouncycastle.crypto.params.Ed25519PublicKeyParameters publicKey =
                                new org.bouncycastle.crypto.params.Ed25519PublicKeyParameters(bArrDecode);
                        Charset charset = rp1.a;
                        byte[] bytes = "pickle-secure-program-v1\n".getBytes(charset);
                        bytes.getClass();
                        byte[] bytes2 = str3.getBytes(charset);
                        bytes2.getClass();
                        byte[] bArrJ = kotlin.collections.ArraysKt.plus(bytes, bytes2);
                        org.bouncycastle.crypto.signers.Ed25519Signer verifier =
                                new org.bouncycastle.crypto.signers.Ed25519Signer();
                        verifier.init(false, publicKey);
                        verifier.update(bArrJ, 0, bArrJ.length);
                        zF = verifier.verifySignature(bArrDecode2);
                    } catch (Exception unused3) {
                        zF = false;
                    }
                }
            }
        } else {
            zF = false;
        }
        if (!zF) {
            return "signature mismatch";
        }
        Map map3 = i7a.a;
        Set set = x7a.j;
        Integer numG = b8d.g(str3);
        int iIntValue = numG != null ? numG.intValue() : 0;
        b bVar6 = f7aVar.d;
        Map map4 = i7a.a;
        map4.getClass();
        c cVar = bVar6 instanceof c ? (c) bVar6 : null;
        g7a g7aVar5 = g7a.PROOF_SHAPE;
        if (cVar != null && (bVar = (b) cVar.get("statement")) != null && (strA = i7a.a(bVar)) != null) {
            Object obj = cVar.get("entry");
            c cVar2 = obj instanceof c ? (c) obj : null;
            if (cVar2 != null) {
                int i = 0;
                while (true) {
                    if (i >= strA.length()) {
                        try {
                            bArrDecode3 = Base64.getUrlDecoder().decode(strA);
                            break;
                        } catch (IllegalArgumentException unused4) {
                            bArrDecode3 = null;
                            break;
                        }
                    }
                    char cCharAt = strA.charAt(i);
                    if ((Character.isLetterOrDigit(cCharAt) && cCharAt < 128) || cCharAt == '-' || cCharAt == '_') {
                        i++;
                    }
                    bArrDecode3 = null;
                    break;
                }
                g7a g7aVar6 = g7a.STATEMENT_SHAPE;
                if (bArrDecode3 != null) {
                    if (bArrDecode3.length != 0 && bArrDecode3.length <= 16384) {
                        try {
                            bVarE2 = kotlinx.serialization.json.Json.Default.parseToJsonElement(new String(bArrDecode3, rp1.a));
                        } catch (Exception unused5) {
                            bVarE2 = null;
                        }
                        c cVar3 = bVarE2 instanceof c ? (c) bVarE2 : null;
                        if (cVar3 != null) {
                            b bVar7 = (b) cVar3.get("kind");
                            if (x16.d(bVar7 != null ? i7a.a(bVar7) : null, "secure-program")) {
                                b bVar8 = (b) cVar3.get("version");
                                if (bVar8 == null || (lB5 = i7a.b(bVar8)) == null) {
                                    h7aVar = null;
                                } else {
                                    long jLongValue = lB5.longValue();
                                    if (0 > jLongValue || jLongValue >= 2147483648L) {
                                        lB5 = null;
                                    }
                                    if (lB5 != null) {
                                        int iLongValue = (int) lB5.longValue();
                                        b bVar9 = (b) cVar3.get("sha256");
                                        if (bVar9 == null || (strA6 = i7a.a(bVar9)) == null) {
                                            h7aVar = null;
                                        } else {
                                            if (!i7a.d(strA6)) {
                                                strA6 = null;
                                            }
                                            if (strA6 == null) {
                                                h7aVar = null;
                                            } else {
                                                String strJ = by8.j(iLongValue, "secure-program-v");
                                                b bVar10 = (b) cVar3.get(BuildConfig.BUILD_TYPE);
                                                if (x16.d(bVar10 != null ? i7a.a(bVar10) : null, strJ)) {
                                                    b bVar11 = (b) cVar3.get("git_commit");
                                                    if (bVar11 == null || (strA7 = i7a.a(bVar11)) == null) {
                                                        strA7 = "";
                                                    }
                                                    h7aVar = new h7a(strJ, iLongValue, strA6, strA7);
                                                } else {
                                                    h7aVar = null;
                                                }
                                            }
                                        }
                                    } else {
                                        h7aVar = null;
                                    }
                                }
                            }
                        }
                    }
                    if (h7aVar == null) {
                        g7aVar5 = g7aVar6;
                    } else {
                        Charset charset2 = rp1.a;
                        byte[] bytes3 = str3.getBytes(charset2);
                        bytes3.getClass();
                        if (!i7a.c(i7a.g(bytes3)).equals(h7aVar.c)) {
                            g7aVar4 = g7a.SOURCE_HASH;
                        } else if (iIntValue != h7aVar.b) {
                            g7aVar4 = g7a.VERSION_MISMATCH;
                        } else {
                            ECPublicKey eCPublicKeyF2 = i7a.f("-----BEGIN PUBLIC KEY-----\nMFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEmQyIqafm8BeN8nVSry5034Txoqs9\nDt/mbEFCS68YqOSsmAepo6U3++y0eKUNMUSQAaGeV9uH6wBGx1dWLZqkJQ==\n-----END PUBLIC KEY-----");
                            g7a g7aVar7 = g7a.ENTRY_SHAPE;
                            if (eCPublicKeyF2 != null) {
                                b bVar12 = (b) cVar2.get("log_id");
                                String strA8 = bVar12 != null ? i7a.a(bVar12) : null;
                                if (strA8 == null || (str2 = (String) map4.get(strA8)) == null || (eCPublicKeyF = i7a.f(str2)) == null) {
                                    g7aVar7 = g7a.UNKNOWN_LOG;
                                } else {
                                    byte[] encoded = eCPublicKeyF.getEncoded();
                                    b bVar13 = (b) cVar2.get("body");
                                    if (bVar13 == null || (strA2 = i7a.a(bVar13)) == null) {
                                        g7aVar = g7aVar7;
                                        g7aVar7 = g7aVar;
                                    } else {
                                        if (!i7a.e(strA2)) {
                                            strA2 = null;
                                        }
                                        if (strA2 != null) {
                                            byte[] bArrH5 = i7a.h(strA2);
                                            if (bArrH5 != null) {
                                                try {
                                                    bVarE = kotlinx.serialization.json.Json.Default.parseToJsonElement(new String(bArrH5, charset2));
                                                } catch (Exception unused6) {
                                                    bVarE = null;
                                                }
                                                c cVar4 = bVarE instanceof c ? (c) bVarE : null;
                                                if (cVar4 != null) {
                                                    Object obj2 = cVar4.get("spec");
                                                    c cVar5 = obj2 instanceof c ? (c) obj2 : null;
                                                    b bVar14 = cVar5 != null ? (b) cVar5.get("data") : null;
                                                    c cVar6 = bVar14 instanceof c ? (c) bVar14 : null;
                                                    b bVar15 = cVar6 != null ? (b) cVar6.get("hash") : null;
                                                    c cVar7 = bVar15 instanceof c ? (c) bVar15 : null;
                                                    b bVar16 = cVar5 != null ? (b) cVar5.get("signature") : null;
                                                    c cVar8 = bVar16 instanceof c ? (c) bVar16 : null;
                                                    b bVar17 = (b) cVar4.get("apiVersion");
                                                    g7aVar = g7aVar7;
                                                    if (x16.d(bVar17 != null ? i7a.a(bVar17) : null, "0.0.1")) {
                                                        b bVar18 = (b) cVar4.get("kind");
                                                        if (x16.d(bVar18 != null ? i7a.a(bVar18) : null, "hashedrekord")) {
                                                            if (x16.d((cVar7 == null || (bVar5 = (b) cVar7.get("algorithm")) == null) ? null : i7a.a(bVar5), "sha256")) {
                                                                b bVar19 = (b) cVar7.get("value");
                                                                if (x16.d(bVar19 != null ? i7a.a(bVar19) : null, i7a.c(i7a.g(bArrDecode3))) && cVar8 != null) {
                                                                    Object obj3 = cVar8.get("publicKey");
                                                                    c cVar9 = obj3 instanceof c ? (c) obj3 : null;
                                                                    String strA9 = (cVar9 == null || (bVar4 = (b) cVar9.get("content")) == null) ? null : i7a.a(bVar4);
                                                                    ECPublicKey eCPublicKeyF3 = (strA9 == null || (bArrH4 = i7a.h(strA9)) == null) ? null : i7a.f(new String(bArrH4, charset2));
                                                                    if (eCPublicKeyF3 != null && Arrays.equals(eCPublicKeyF3.getEncoded(), eCPublicKeyF2.getEncoded()) && (bVar2 = (b) cVar8.get("content")) != null && (strA3 = i7a.a(bVar2)) != null && (bVar3 = (b) cVar2.get("integrated_time")) != null && (lB = i7a.b(bVar3)) != null) {
                                                                        if (lB.longValue() < r10) {
                                                                            lB = null;
                                                                        }
                                                                        if (lB != null) {
                                                                            long jLongValue2 = lB.longValue();
                                                                            b bVar20 = (b) cVar2.get("log_index");
                                                                            if (bVar20 != null && (lB2 = i7a.b(bVar20)) != null) {
                                                                                if (lB2.longValue() < r10) {
                                                                                    lB2 = null;
                                                                                }
                                                                                if (lB2 != null) {
                                                                                    long jLongValue3 = lB2.longValue();
                                                                                    if (i7a.e(strA3) && (bArrH3 = i7a.h(strA3)) != null) {
                                                                                        try {
                                                                                            Signature signature = Signature.getInstance("SHA256withECDSA");
                                                                                            signature.initVerify(eCPublicKeyF2);
                                                                                            signature.update(bArrDecode3);
                                                                                            zVerify = signature.verify(bArrH3);
                                                                                        } catch (Exception unused7) {
                                                                                            zVerify = false;
                                                                                        }
                                                                                    } else {
                                                                                        zVerify = false;
                                                                                    }
                                                                                    if (zVerify) {
                                                                                        StringBuilder sb = new StringBuilder("{\"body\":\"");
                                                                                        sb.append(strA2);
                                                                                        sb.append("\",\"integratedTime\":");
                                                                                        sb.append(jLongValue2);
                                                                                        je3.A(sb, ",\"logID\":\"", strA8, "\",\"logIndex\":");
                                                                                        sb.append(jLongValue3);
                                                                                        sb.append("}");
                                                                                        byte[] bytes4 = sb.toString().getBytes(charset2);
                                                                                        bytes4.getClass();
                                                                                        b bVar21 = (b) cVar2.get("signed_entry_timestamp");
                                                                                        String strA10 = bVar21 != null ? i7a.a(bVar21) : null;
                                                                                        if (strA10 != null) {
                                                                                            if (i7a.e(strA10) && (bArrH2 = i7a.h(strA10)) != null) {
                                                                                                try {
                                                                                                    Signature signature2 = Signature.getInstance("SHA256withECDSA");
                                                                                                    signature2.initVerify(eCPublicKeyF);
                                                                                                    signature2.update(bytes4);
                                                                                                    zVerify2 = signature2.verify(bArrH2);
                                                                                                } catch (Exception unused8) {
                                                                                                    zVerify2 = false;
                                                                                                }
                                                                                            } else {
                                                                                                zVerify2 = false;
                                                                                            }
                                                                                            if (zVerify2) {
                                                                                                Object obj4 = cVar2.get("inclusion_proof");
                                                                                                c cVar10 = obj4 instanceof c ? (c) obj4 : null;
                                                                                                g7aVar7 = g7a.INCLUSION_PROOF;
                                                                                                if (cVar10 != null) {
                                                                                                    b bVar22 = (b) cVar10.get("log_index");
                                                                                                    if (bVar22 != null && (lB3 = i7a.b(bVar22)) != null) {
                                                                                                        if (lB3.longValue() < r10) {
                                                                                                            lB3 = null;
                                                                                                        }
                                                                                                        if (lB3 == null) {
                                                                                                            g7aVar2 = g7aVar7;
                                                                                                            g7aVar7 = g7aVar2;
                                                                                                            break;
                                                                                                        }
                                                                                                        long jLongValue4 = lB3.longValue();
                                                                                                        b bVar23 = (b) cVar10.get("tree_size");
                                                                                                        if (bVar23 != null && (lB4 = i7a.b(bVar23)) != null) {
                                                                                                            if (lB4.longValue() < 1) {
                                                                                                                lB4 = null;
                                                                                                            }
                                                                                                            if (lB4 == null) {
                                                                                                                g7aVar2 = g7aVar7;
                                                                                                                g7aVar7 = g7aVar2;
                                                                                                                break;
                                                                                                            }
                                                                                                            long jLongValue5 = lB4.longValue();
                                                                                                            b bVar24 = (b) cVar10.get("root_hash");
                                                                                                            if (bVar24 != null && (strA4 = i7a.a(bVar24)) != null) {
                                                                                                                if (!i7a.d(strA4)) {
                                                                                                                    strA4 = null;
                                                                                                                }
                                                                                                                if (strA4 == null) {
                                                                                                                    g7aVar2 = g7aVar7;
                                                                                                                } else {
                                                                                                                    Object obj5 = cVar10.get("hashes");
                                                                                                                    a aVar = obj5 instanceof a ? (a) obj5 : null;
                                                                                                                    if (aVar != null) {
                                                                                                                        ArrayList arrayList = new ArrayList(at2.e(aVar, 10));
                                                                                                                        Iterator it = aVar.a.iterator();
                                                                                                                        while (true) {
                                                                                                                            if (!it.hasNext()) {
                                                                                                                                byte[] bArrG2 = i7a.g(kotlin.collections.ArraysKt.plus(new byte[]{0}, bArrH5));
                                                                                                                                ArrayList arrayList2 = new ArrayList(at2.e(arrayList, 10));
                                                                                                                                int size = arrayList.size();
                                                                                                                                int i2 = 0;
                                                                                                                                while (i2 < size) {
                                                                                                                                    Object obj6 = arrayList.get(i2);
                                                                                                                                    i2++;
                                                                                                                                    arrayList2.add(i7a.i((String) obj6));
                                                                                                                                }
                                                                                                                                long j2 = jLongValue5 - 1;
                                                                                                                                int size2 = arrayList2.size();
                                                                                                                                int i3 = 0;
                                                                                                                                while (true) {
                                                                                                                                    if (i3 >= size2) {
                                                                                                                                        g7aVar2 = g7aVar7;
                                                                                                                                        if (j2 == r10) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    Object obj7 = arrayList2.get(i3);
                                                                                                                                    i3++;
                                                                                                                                    byte[] bArr = (byte[]) obj7;
                                                                                                                                    if (j2 == r10) {
                                                                                                                                        g7aVar2 = g7aVar7;
                                                                                                                                    } else {
                                                                                                                                        if (jLongValue4 % 2 == 1 || jLongValue4 == j2) {
                                                                                                                                            g7aVar3 = g7aVar7;
                                                                                                                                            long j3 = jLongValue4;
                                                                                                                                            c = 1;
                                                                                                                                            bArrG = i7a.g(kotlin.collections.ArraysKt.plus(kotlin.collections.ArraysKt.plus(new byte[]{1}, bArr), bArrG2));
                                                                                                                                            j = j3;
                                                                                                                                            while (j % 2 != 1 && j != 0) {
                                                                                                                                                j >>= 1;
                                                                                                                                                j2 >>= 1;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            g7aVar3 = g7aVar7;
                                                                                                                                            c = 1;
                                                                                                                                            bArrG = i7a.g(kotlin.collections.ArraysKt.plus(kotlin.collections.ArraysKt.plus(new byte[]{1}, bArrG2), bArr));
                                                                                                                                            j = jLongValue4;
                                                                                                                                        }
                                                                                                                                        bArrG2 = bArrG;
                                                                                                                                        jLongValue4 = j >> c;
                                                                                                                                        j2 >>= c;
                                                                                                                                        g7aVar7 = g7aVar3;
                                                                                                                                    }
                                                                                                                                    bArrG2 = null;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (bArrG2 != null && i7a.c(bArrG2).equals(strA4)) {
                                                                                                                                    b bVar25 = (b) cVar10.get("checkpoint");
                                                                                                                                    g7aVar7 = g7a.CHECKPOINT;
                                                                                                                                    if (bVar25 != null && (strA5 = i7a.a(bVar25)) != null && (iN = d4b.N(strA5, "\n\n", 0, false, 6)) >= 0) {
                                                                                                                                        String strSubstring = strA5.substring(0, iN);
                                                                                                                                        String strSubstring2 = strA5.substring(iN + 2);
                                                                                                                                        List listD0 = d4b.d0(strSubstring, new String[]{"\n"}, 6);
                                                                                                                                        if (listD0.size() < 3 || ((CharSequence) listD0.get(0)).length() == 0 || !x16.d(listD0.get(1), String.valueOf(jLongValue5))) {
                                                                                                                                            break;
                                                                                                                                            break;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        byte[] bArrH6 = i7a.h((String) listD0.get(2));
                                                                                                                                        if (bArrH6 == null) {
                                                                                                                                            bArrH6 = new byte[0];
                                                                                                                                        }
                                                                                                                                        if (!Arrays.equals(bArrH6, i7a.i(strA4))) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        byte[] bytes5 = strSubstring.concat("\n").getBytes(rp1.a);
                                                                                                                                        bytes5.getClass();
                                                                                                                                        encoded.getClass();
                                                                                                                                        boolean z = false;
                                                                                                                                        byte[] bArrV = kotlin.collections.ArraysKt.copyOfRange(i7a.g(encoded), 0, 4);
                                                                                                                                        for (String str6 : d4b.d0(strSubstring2, new String[]{"\n"}, 6)) {
                                                                                                                                            if (k4b.y(str6, "— ", z)) {
                                                                                                                                                List listD1 = d4b.d0(str6.substring(2), new String[]{" "}, 2);
                                                                                                                                                if (listD1.size() != 2) {
                                                                                                                                                    continue;
                                                                                                                                                } else if (((CharSequence) listD1.get(z ? 1 : 0)).length() == 0 || (bArrH = i7a.h((String) listD1.get(1))) == null || bArrH.length <= 4) {
                                                                                                                                                    z = false;
                                                                                                                                                } else {
                                                                                                                                                    z = false;
                                                                                                                                                    z = false;
                                                                                                                                                    if (Arrays.equals(kotlin.collections.ArraysKt.copyOfRange(bArrH, 0, 4), bArrV)) {
                                                                                                                                                        byte[] bArrV2 = kotlin.collections.ArraysKt.copyOfRange(bArrH, 4, bArrH.length);
                                                                                                                                                        try {
                                                                                                                                                            Signature signature3 = Signature.getInstance("SHA256withECDSA");
                                                                                                                                                            signature3.initVerify(eCPublicKeyF);
                                                                                                                                                            signature3.update(bytes5);
                                                                                                                                                            zVerify3 = signature3.verify(bArrV2);
                                                                                                                                                        } catch (Exception unused9) {
                                                                                                                                                            zVerify3 = false;
                                                                                                                                                        }
                                                                                                                                                        if (zVerify3) {
                                                                                                                                                            g7aVar7 = null;
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        continue;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    break;
                                                                                                                                    break;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                String strA11 = i7a.a((b) it.next());
                                                                                                                                if (strA11 == null) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                if (!i7a.d(strA11)) {
                                                                                                                                    strA11 = null;
                                                                                                                                }
                                                                                                                                if (strA11 == null) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                arrayList.add(strA11);
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                g7aVar7 = g7aVar2;
                                                                                                                break;
                                                                                                            }
                                                                                                            g7aVar2 = g7aVar7;
                                                                                                            g7aVar7 = g7aVar2;
                                                                                                            break;
                                                                                                        }
                                                                                                        g7aVar2 = g7aVar7;
                                                                                                        g7aVar7 = g7aVar2;
                                                                                                        break;
                                                                                                    }
                                                                                                    g7aVar2 = g7aVar7;
                                                                                                    g7aVar7 = g7aVar2;
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                g7aVar7 = g7a.LOG_SIGNATURE;
                                                                                            }
                                                                                        } else {
                                                                                            g7aVar7 = g7a.LOG_SIGNATURE;
                                                                                        }
                                                                                    } else {
                                                                                        g7aVar7 = g7a.RELEASE_SIGNATURE;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            g7aVar = g7aVar7;
                                        }
                                        g7aVar7 = g7aVar;
                                    }
                                }
                            }
                            g7aVar5 = g7aVar7;
                        }
                        g7aVar5 = g7aVar4;
                    }
                } else {
                    g7aVar5 = g7aVar6;
                }
            }
        }
        return g7aVar5 != null ? "release proof ".concat(g7aVar5.a) : null;
    }
}
