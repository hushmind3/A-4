package defpackage;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.UninitializedMessageException;
import com.google.crypto.tink.shaded.protobuf.c;
import com.google.crypto.tink.shaded.protobuf.f;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ce6 extends f {
    private static final ce6 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile ad8 PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private hx5 key_ = cy8.d;
    private int primaryKeyId_;

    static {
        ce6 ce6Var = new ce6();
        DEFAULT_INSTANCE = ce6Var;
        f.u(ce6.class, ce6Var);
    }

    public static zd6 C() {
        return (zd6) DEFAULT_INSTANCE.i();
    }

    public static ce6 D(ByteArrayInputStream byteArrayInputStream, xr4 xr4Var) throws InvalidProtocolBufferException {
        f fVarT = f.t(DEFAULT_INSTANCE, new c(byteArrayInputStream), xr4Var);
        f.h(fVarT);
        return (ce6) fVarT;
    }

    public static ce6 E(byte[] bArr, xr4 xr4Var) {
        ce6 ce6Var = DEFAULT_INSTANCE;
        int length = bArr.length;
        f fVarR = ce6Var.r();
        try {
            xx8 xx8Var = xx8.c;
            xx8Var.getClass();
            st9 st9VarA = xx8Var.a(fVarR.getClass());
            n30 n30Var = new n30();
            xr4Var.getClass();
            st9VarA.i(fVarR, bArr, 0, length, n30Var);
            st9VarA.b(fVarR);
            f.h(fVarR);
            return (ce6) fVarR;
        } catch (InvalidProtocolBufferException e) {
            if (e.a) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.g();
        }
    }

    public final List A() {
        return this.key_;
    }

    public final int B() {
        return this.primaryKeyId_;
    }

    public final void F(int i) {
        this.primaryKeyId_ = i;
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
                return new x49(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", be6.class});
            case 3:
                return new ce6();
            case 4:
                return new zd6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ad8 ad8Var = PARSER;
                if (ad8Var != null) {
                    return ad8Var;
                }
                synchronized (ce6.class) {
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

    public final void x(be6 be6Var) {
        hx5 hx5VarD = this.key_;
        if (!((y3) hx5VarD).a) {
            int size = hx5VarD.size();
            hx5VarD = hx5VarD.d(size == 0 ? 10 : size * 2);
            this.key_ = hx5VarD;
        }
        hx5VarD.add(be6Var);
    }

    public final be6 y(int i) {
        return (be6) this.key_.get(i);
    }

    public final int z() {
        return this.key_.size();
    }
}
