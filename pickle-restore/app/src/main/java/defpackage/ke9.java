package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ke9 {
    public static final ke9 a;
    public static final ke9 b;
    public static final ke9 c;
    public static final ke9 d;
    public static final ke9 e;
    public static final /* synthetic */ ke9[] f;

    /* JADX INFO: Fake field, exist only in values array */
    ke9 EF0;

    static {
        ke9 ke9Var = new ke9("OTHER", 0);
        ke9 ke9Var2 = new ke9("ORIENTATION", 1);
        ke9 ke9Var3 = new ke9("BYTE_SEGMENTS", 2);
        a = ke9Var3;
        ke9 ke9Var4 = new ke9("ERROR_CORRECTION_LEVEL", 3);
        b = ke9Var4;
        ke9 ke9Var5 = new ke9("ERRORS_CORRECTED", 4);
        ke9 ke9Var6 = new ke9("ERASURES_CORRECTED", 5);
        ke9 ke9Var7 = new ke9("ISSUE_NUMBER", 6);
        ke9 ke9Var8 = new ke9("SUGGESTED_PRICE", 7);
        ke9 ke9Var9 = new ke9("POSSIBLE_COUNTRY", 8);
        ke9 ke9Var10 = new ke9("UPC_EAN_EXTENSION", 9);
        ke9 ke9Var11 = new ke9("PDF417_EXTRA_METADATA", 10);
        ke9 ke9Var12 = new ke9("STRUCTURED_APPEND_SEQUENCE", 11);
        c = ke9Var12;
        ke9 ke9Var13 = new ke9("STRUCTURED_APPEND_PARITY", 12);
        d = ke9Var13;
        ke9 ke9Var14 = new ke9("SYMBOLOGY_IDENTIFIER", 13);
        e = ke9Var14;
        f = new ke9[]{ke9Var, ke9Var2, ke9Var3, ke9Var4, ke9Var5, ke9Var6, ke9Var7, ke9Var8, ke9Var9, ke9Var10, ke9Var11, ke9Var12, ke9Var13, ke9Var14};
    }

    public static ke9 valueOf(String str) {
        return (ke9) Enum.valueOf(ke9.class, str);
    }

    public static ke9[] values() {
        return (ke9[]) f.clone();
    }
}
