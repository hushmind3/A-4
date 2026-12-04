package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends thc {
    public final /* synthetic */ int b;

    public /* synthetic */ p(int i) {
        this.b = i;
    }

    private final rhc c() {
        int i;
        BigInteger bigInteger = new BigInteger("9ba48cba5ebcb9b6bd33b92830b2a2e0e192f10a", 16);
        new BigInteger("c39c6c3b3a36d7701b9c71a1f5804ae5d0003f4", 16);
        BigInteger[] bigIntegerArr = {new BigInteger("9162fbe73984472a0a9e", 16), new BigInteger("-96341f1138933bc2f505", 16)};
        BigInteger[] bigIntegerArr2 = {new BigInteger("127971af8721782ecffa3", 16), new BigInteger("9162fbe73984472a0a9e", 16)};
        new BigInteger("9162fbe73984472a0a9d0590", 16);
        new BigInteger("96341f1138933bc2f503fd44", 16);
        bf7.a(bigIntegerArr, "v1");
        bf7.a(bigIntegerArr2, "v2");
        bd4 d3aVar = new d3a();
        synchronized (d3aVar) {
            i = d3aVar.f;
        }
        d3aVar.f(bigInteger);
        if (!d3aVar.j(i)) {
            in3.j("unsupported coordinate system");
            return null;
        }
        bd4 bd4VarA = d3aVar.a();
        if (bd4VarA == d3aVar) {
            in3.j("implementation returned current curve");
            return null;
        }
        synchronized (bd4VarA) {
            bd4VarA.f = i;
        }
        return new rhc(bd4VarA, new phc(bd4VarA, mj5.a("043B4C382CE37AA192A4019E763036F4F5DD4D7EBB938CF935318FDCED6BC28286531733C3F03C4FEE")), bd4VarA.d, bd4VarA.e, null);
    }

    @Override // defpackage.thc
    public final rhc a() {
        int i;
        int i2;
        switch (this.b) {
            case 0:
                BigInteger bigInteger = new BigInteger(1, mj5.a("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03"));
                BigInteger bigInteger2 = new BigInteger(1, mj5.a("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00"));
                BigInteger bigInteger3 = new BigInteger(1, mj5.a("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F"));
                BigInteger bigInteger4 = new BigInteger(1, mj5.a("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1"));
                BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
                hd4 hd4Var = new hd4(bigInteger, bigInteger2, bigInteger3, bigInteger4, bigIntegerValueOf);
                return new rhc(hd4Var, new phc(hd4Var, mj5.a("04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB")), bigInteger4, bigIntegerValueOf, null);
            case 1:
                BigInteger bigInteger5 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                BigInteger[] bigIntegerArr = {new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)};
                BigInteger[] bigIntegerArr2 = {new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)};
                new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16);
                new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16);
                bf7.a(bigIntegerArr, "v1");
                bf7.a(bigIntegerArr2, "v2");
                bd4 d4aVar = new d4a();
                synchronized (d4aVar) {
                    i = d4aVar.f;
                }
                d4aVar.f(bigInteger5);
                if (!d4aVar.j(i)) {
                    in3.j("unsupported coordinate system");
                    return null;
                }
                bd4 bd4VarA = d4aVar.a();
                if (bd4VarA == d4aVar) {
                    in3.j("implementation returned current curve");
                    return null;
                }
                synchronized (bd4VarA) {
                    bd4VarA.f = i;
                    break;
                }
                return new rhc(bd4VarA, new phc(bd4VarA, mj5.a("0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8")), bd4VarA.d, bd4VarA.e, null);
            case 2:
                yh3 yh3Var = new yh3();
                return new rhc(yh3Var, new phc(yh3Var, mj5.a("042AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAD245A20AE19A1B8A086B4E01EDD2C7748D14C923D4D7E6D7C61B229E9C5A27ECED3D9")), yh3Var.d, yh3Var.e, null);
            case 3:
                byte[] bArrA = mj5.a("C49D360886E704936A6678E1139D26B7819F7E90");
                h4a h4aVar = new h4a();
                return new rhc(h4aVar, new phc(h4aVar, mj5.a("046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5")), h4aVar.d, h4aVar.e, bArrA);
            case 4:
                byte[] bArrA2 = mj5.a("A335926AA319A27A1D00896A6773A4827ACDAC73");
                l4a l4aVar = new l4a();
                return new rhc(l4aVar, new phc(l4aVar, mj5.a("04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F")), l4aVar.d, l4aVar.e, bArrA2);
            case 5:
                byte[] bArrA3 = mj5.a("D09E8800291CB85396CC6717393284AAA0DA64BA");
                p4a p4aVar = new p4a();
                return new rhc(p4aVar, new phc(p4aVar, mj5.a("0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650")), p4aVar.d, p4aVar.e, bArrA3);
            case 6:
                byte[] bArrA4 = mj5.a("10E723AB14D696E6768756151756FEBF8FCB49A9");
                v4a v4aVar = new v4a(0);
                return new rhc(v4aVar, new phc(v4aVar, mj5.a("04009D73616F35F4AB1407D73562C10F00A52830277958EE84D1315ED31886")), v4aVar.d, v4aVar.e, bArrA4);
            case 7:
                byte[] bArrA5 = mj5.a("10C0FB15760860DEF1EEF4D696E676875615175D");
                v4a v4aVar2 = new v4a(1);
                return new rhc(v4aVar2, new phc(v4aVar2, mj5.a("0401A57A6A7B26CA5EF52FCDB816479700B3ADC94ED1FE674C06E695BABA1D")), v4aVar2.d, v4aVar2.e, bArrA5);
            case 8:
                byte[] bArrA6 = mj5.a("4D696E676875615175985BD3ADBADA21B43A97E2");
                v4a v4aVar3 = new v4a(2);
                return new rhc(v4aVar3, new phc(v4aVar3, mj5.a("040081BAF91FDF9833C40F9C181343638399078C6E7EA38C001F73C8134B1B4EF9E150")), v4aVar3.d, v4aVar3.e, bArrA6);
            case 9:
                byte[] bArrA7 = mj5.a("985BD3ADBAD4D696E676875615175A21B43A97E3");
                v4a v4aVar4 = new v4a(3);
                return new rhc(v4aVar4, new phc(v4aVar4, mj5.a("040356DCD8F2F95031AD652D23951BB366A80648F06D867940A5366D9E265DE9EB240F")), v4aVar4.d, v4aVar4.e, bArrA7);
            case 10:
                v4a v4aVar5 = new v4a(4);
                return new rhc(v4aVar5, new phc(v4aVar5, mj5.a("0402FE13C0537BBC11ACAA07D793DE4E6D5E5C94EEE80289070FB05D38FF58321F2E800536D538CCDAA3D9")), v4aVar5.d, v4aVar5.e, null);
            case 11:
                byte[] bArrA8 = mj5.a("24B7B137C8A14D696E6768756151756FD0DA2E5C");
                v4a v4aVar6 = new v4a(5);
                return new rhc(v4aVar6, new phc(v4aVar6, mj5.a("040369979697AB43897789566789567F787A7876A65400435EDB42EFAFB2989D51FEFCE3C80988F41FF883")), v4aVar6.d, v4aVar6.e, bArrA8);
            case 12:
                byte[] bArrA9 = mj5.a("85E25BFE5C86226CDB12016F7553F9D0E693A268");
                v4a v4aVar7 = new v4a(6);
                return new rhc(v4aVar7, new phc(v4aVar7, mj5.a("0403F0EBA16286A2D57EA0991168D4994637E8343E3600D51FBC6C71A0094FA2CDD545B11C5C0C797324F1")), v4aVar7.d, v4aVar7.e, bArrA9);
            case 13:
                byte[] bArrA10 = mj5.a("000E0D4D696E6768756151750CC03A4473D03679");
                z2a z2aVar = new z2a();
                return new rhc(z2aVar, new phc(z2aVar, mj5.a("04161FF7528B899B2D0C28607CA52C5B86CF5AC8395BAFEB13C02DA292DDED7A83")), z2aVar.d, z2aVar.e, bArrA10);
            case 14:
                byte[] bArrA11 = mj5.a("103FAEC74D696E676875615175777FC5B191EF30");
                v4a v4aVar8 = new v4a(7);
                return new rhc(v4aVar8, new phc(v4aVar8, mj5.a("0401F481BC5F0FF84A74AD6CDF6FDEF4BF6179625372D8C0C5E10025E399F2903712CCF3EA9E3A1AD17FB0B3201B6AF7CE1B05")), v4aVar8.d, v4aVar8.e, bArrA11);
            case 15:
                byte[] bArrA12 = mj5.a("10B7B4D696E676875615175137C8A16FD0DA2211");
                v4a v4aVar9 = new v4a(8);
                return new rhc(v4aVar9, new phc(v4aVar9, mj5.a("0400D9B67D192E0367C803F39E1A7E82CA14A651350AAE617E8F01CE94335607C304AC29E7DEFBD9CA01F596F927224CDECF6C")), v4aVar9.d, v4aVar9.e, bArrA12);
            case 16:
                v4a v4aVar10 = new v4a(9);
                return new rhc(v4aVar10, new phc(v4aVar10, mj5.a("04017232BA853A7E731AF129F22FF4149563A419C26BF50A4C9D6EEFAD612601DB537DECE819B7F70F555A67C427A8CD9BF18AEB9B56E0C11056FAE6A3")), v4aVar10.d, v4aVar10.e, null);
            case 17:
                byte[] bArrA13 = mj5.a("74D59FF07F6B413D0EA14B344B20A2DB049B50C3");
                v4a v4aVar11 = new v4a(10);
                return new rhc(v4aVar11, new phc(v4aVar11, mj5.a("0400FAC9DFCBAC8313BB2139F1BB755FEF65BC391F8B36F8F8EB7371FD558B01006A08A41903350678E58528BEBF8A0BEFF867A7CA36716F7E01F81052")), v4aVar11.d, v4aVar11.e, bArrA13);
            case 18:
                v4a v4aVar12 = new v4a(11);
                return new rhc(v4aVar12, new phc(v4aVar12, mj5.a("0429A0B6A887A983E9730988A68727A8B2D126C44CC2CC7B2A6555193035DC76310804F12E549BDB011C103089E73510ACB275FC312A5DC6B76553F0CA")), v4aVar12.d, v4aVar12.e, null);
            case 19:
                v4a v4aVar13 = new v4a(12);
                return new rhc(v4aVar13, new phc(v4aVar13, mj5.a("040503213F78CA44883F1A3B8162F188E553CD265F23C1567A16876913B0C2AC245849283601CCDA380F1C9E318D90F95D07E5426FE87E45C0E8184698E45962364E34116177DD2259")), v4aVar13.d, v4aVar13.e, null);
            case 20:
                byte[] bArrA14 = mj5.a("77E2B07370EB0F832A6DD5B62DFC88CD06BB84BE");
                v4a v4aVar14 = new v4a(13);
                return new rhc(v4aVar14, new phc(v4aVar14, mj5.a("0405F939258DB7DD90E1934F8C70B0DFEC2EED25B8557EAC9C80E2E198F8CDBECD86B1205303676854FE24141CB98FE6D4B20D02B4516FF702350EDDB0826779C813F0DF45BE8112F4")), v4aVar14.d, v4aVar14.e, bArrA14);
            case 21:
                v4a v4aVar15 = new v4a(14);
                return new rhc(v4aVar15, new phc(v4aVar15, mj5.a("040060F05F658F49C1AD3AB1890F7184210EFD0987E307C84C27ACCFB8F9F67CC2C460189EB5AAAA62EE222EB1B35540CFE902374601E369050B7C4E42ACBA1DACBF04299C3460782F918EA427E6325165E9EA10E3DA5F6C42E9C55215AA9CA27A5863EC48D8E0286B")), v4aVar15.d, v4aVar15.e, null);
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                byte[] bArrA15 = mj5.a("4099B5A457F9D69F79213D094C4BCD4D4262210B");
                v4a v4aVar16 = new v4a(15);
                return new rhc(v4aVar16, new phc(v4aVar16, mj5.a("04015D4860D088DDB3496B0C6064756260441CDE4AF1771D4DB01FFE5B34E59703DC255A868A1180515603AEAB60794E54BB7996A70061B1CFAB6BE5F32BBFA78324ED106A7636B9C5A7BD198D0158AA4F5488D08F38514F1FDF4B4F40D2181B3681C364BA0273C706")), v4aVar16.d, v4aVar16.e, bArrA15);
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                v4a v4aVar17 = new v4a(16);
                return new rhc(v4aVar17, new phc(v4aVar17, mj5.a("04026EB7A859923FBC82189631F8103FE4AC9CA2970012D5D46024804801841CA44370958493B205E647DA304DB4CEB08CBBD1BA39494776FB988B47174DCA88C7E2945283A01C89720349DC807F4FBF374F4AEADE3BCA95314DD58CEC9F307A54FFC61EFC006D8A2C9D4979C0AC44AEA74FBEBBB9F772AEDCB620B01A7BA7AF1B320430C8591984F601CD4C143EF1C7A3")), v4aVar17.d, v4aVar17.e, null);
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                byte[] bArrA16 = mj5.a("2AA058F73A0E33AB486B0F610410C53A7F132310");
                e6a e6aVar = new e6a();
                return new rhc(e6aVar, new phc(e6aVar, mj5.a("040303001D34B856296C16C0D40D3CD7750A93D1D2955FA80AA5F40FC8DB7B2ABDBDE53950F4C0D293CDD711A35B67FB1499AE60038614F1394ABFA3B4C850D927E1E7769C8EEC2D19037BF27342DA639B6DCCFFFEB73D69D78C6C27A6009CBBCA1980F8533921E8A684423E43BAB08A576291AF8F461BB2A8B3531D2F0485C19B16E2F1516E23DD3C1A4827AF1B8AC15B")), e6aVar.d, e6aVar.e, bArrA16);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                gn9 gn9Var = new gn9();
                return new rhc(gn9Var, new phc(gn9Var, mj5.a("0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0")), gn9Var.d, gn9Var.e, null);
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return c();
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                byte[] bArrA17 = mj5.a("1053CDE42C14D696E67687561517533BF3F83345");
                f3a f3aVar = new f3a();
                return new rhc(f3aVar, new phc(f3aVar, mj5.a("044A96B5688EF573284664698968C38BB913CBFC8223A628553168947D59DCC912042351377AC5FB32")), f3aVar.d, f3aVar.e, bArrA17);
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                byte[] bArrA18 = mj5.a("B99B99B099B323E02709A4D696E6768756151751");
                j3a j3aVar = new j3a();
                return new rhc(j3aVar, new phc(j3aVar, mj5.a("0452DCB034293A117E1F4FF11B30F7199D3144CE6DFEAFFEF2E331F296E071FA0DF9982CFEA7D43F2E")), j3aVar.d, j3aVar.e, bArrA18);
            default:
                BigInteger bigInteger6 = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                BigInteger[] bigIntegerArr3 = {new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)};
                BigInteger[] bigIntegerArr4 = {new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)};
                new BigInteger("71169be7330b3038edb025f1d0f9", 16);
                new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16);
                bf7.a(bigIntegerArr3, "v1");
                bf7.a(bigIntegerArr4, "v2");
                bd4 n3aVar = new n3a();
                synchronized (n3aVar) {
                    i2 = n3aVar.f;
                }
                n3aVar.f(bigInteger6);
                if (!n3aVar.j(i2)) {
                    in3.j("unsupported coordinate system");
                    return null;
                }
                bd4 bd4VarA2 = n3aVar.a();
                if (bd4VarA2 == n3aVar) {
                    in3.j("implementation returned current curve");
                    return null;
                }
                synchronized (bd4VarA2) {
                    bd4VarA2.f = i2;
                    break;
                }
                return new rhc(bd4VarA2, new phc(bd4VarA2, mj5.a("04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D")), bd4VarA2.d, bd4VarA2.e, null);
        }
    }
}
