package defpackage;

import com.google.crypto.tink.shaded.protobuf.f;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class hb6 extends f {
    private static final hb6 DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile ad8 PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private h41 value_ = h41.b;

    static {
        hb6 hb6Var = new hb6();
        DEFAULT_INSTANCE = hb6Var;
        f.u(hb6.class, hb6Var);
    }

    public static fb6 B() {
        return (fb6) DEFAULT_INSTANCE.i();
    }

    public static hb6 x() {
        return DEFAULT_INSTANCE;
    }

    public final h41 A() {
        return this.value_;
    }

    public final void C(gb6 gb6Var) {
        if (gb6Var != gb6.UNRECOGNIZED) {
            this.keyMaterialType_ = gb6Var.a;
        } else {
            gb6Var.getClass();
            in3.n("Can't get the number of an unknown enum value.");
        }
    }

    public final void D(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    public final void E(e41 e41Var) {
        this.value_ = e41Var;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.f
    public final Object j(int i) {
        ad8 w95Var;
        switch (je3.B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new x49(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 3:
                return new hb6();
            case 4:
                return new fb6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ad8 ad8Var = PARSER;
                if (ad8Var != null) {
                    return ad8Var;
                }
                synchronized (hb6.class) {
                    try {
                        w95Var = PARSER;
                        if (w95Var == null) {
                            w95Var = new w95();
                            PARSER = w95Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return w95Var;
            default:
                mn5.e();
                return null;
        }
    }

    public final gb6 y() {
        gb6 gb6Var;
        int i = this.keyMaterialType_;
        if (i == 0) {
            gb6Var = gb6.UNKNOWN_KEYMATERIAL;
        } else if (i == 1) {
            gb6Var = gb6.SYMMETRIC;
        } else if (i == 2) {
            gb6Var = gb6.ASYMMETRIC_PRIVATE;
        } else if (i != 3) {
            gb6Var = i != 4 ? null : gb6.REMOTE;
        } else {
            gb6Var = gb6.ASYMMETRIC_PUBLIC;
        }
        return gb6Var == null ? gb6.UNRECOGNIZED : gb6Var;
    }

    public final String z() {
        return this.typeUrl_;
    }
}
