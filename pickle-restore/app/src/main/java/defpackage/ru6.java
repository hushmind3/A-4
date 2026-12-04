package defpackage;

import com.google.protobuf.e;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ru6 extends e {
    private static final ru6 DEFAULT_INSTANCE;
    private static volatile bd8 PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private String requestId_ = "";

    static {
        ru6 ru6Var = new ru6();
        DEFAULT_INSTANCE = ru6Var;
        e.o(ru6.class, ru6Var);
    }

    public static ru6 r() {
        return DEFAULT_INSTANCE;
    }

    public static qu6 t() {
        return (qu6) DEFAULT_INSTANCE.e();
    }

    @Override // com.google.protobuf.e
    public final Object f(int i) {
        bd8 x95Var;
        switch (je3.B(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new y49(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"requestId_"});
            case 3:
                return new ru6();
            case 4:
                return new qu6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bd8 bd8Var = PARSER;
                if (bd8Var != null) {
                    return bd8Var;
                }
                synchronized (ru6.class) {
                    try {
                        x95Var = PARSER;
                        if (x95Var == null) {
                            x95Var = new x95();
                            PARSER = x95Var;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return x95Var;
            default:
                mn5.e();
                return null;
        }
    }

    public final String s() {
        return this.requestId_;
    }

    public final void u(String str) {
        str.getClass();
        this.requestId_ = str;
    }
}
