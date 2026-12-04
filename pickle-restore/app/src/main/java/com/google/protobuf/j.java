package com.google.protobuf;

import defpackage.bd8;
import defpackage.je3;
import defpackage.mn5;
import defpackage.nnb;
import defpackage.x95;
import defpackage.y49;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends e {
    private static final j DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile bd8 PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        e.o(j.class, jVar);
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
                return new y49(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 3:
                return new j();
            case 4:
                return new nnb(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bd8 bd8Var = PARSER;
                if (bd8Var != null) {
                    return bd8Var;
                }
                synchronized (j.class) {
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
}
