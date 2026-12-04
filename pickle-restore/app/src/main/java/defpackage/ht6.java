package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.b;
import com.google.protobuf.c;
import com.google.protobuf.e;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class ht6 extends e {
    public static final int CHAT_MESSAGE_FIELD_NUMBER = 9;
    private static final ht6 DEFAULT_INSTANCE;
    public static final int DESTINATION_IDENTITIES_FIELD_NUMBER = 5;
    public static final int ENCRYPTED_PACKET_FIELD_NUMBER = 18;
    public static final int KIND_FIELD_NUMBER = 1;
    public static final int METRICS_FIELD_NUMBER = 8;
    private static volatile bd8 PARSER = null;
    public static final int PARTICIPANT_IDENTITY_FIELD_NUMBER = 4;
    public static final int PARTICIPANT_SID_FIELD_NUMBER = 17;
    public static final int RPC_ACK_FIELD_NUMBER = 11;
    public static final int RPC_REQUEST_FIELD_NUMBER = 10;
    public static final int RPC_RESPONSE_FIELD_NUMBER = 12;
    public static final int SEQUENCE_FIELD_NUMBER = 16;
    public static final int SIP_DTMF_FIELD_NUMBER = 6;
    public static final int SPEAKER_FIELD_NUMBER = 3;
    public static final int STREAM_CHUNK_FIELD_NUMBER = 14;
    public static final int STREAM_HEADER_FIELD_NUMBER = 13;
    public static final int STREAM_TRAILER_FIELD_NUMBER = 15;
    public static final int TRANSCRIPTION_FIELD_NUMBER = 7;
    public static final int USER_FIELD_NUMBER = 2;
    private int kind_;
    private int sequence_;
    private Object value_;
    private int valueCase_ = 0;
    private String participantIdentity_ = "";
    private ix5 destinationIdentities_ = dy8.d;
    private String participantSid_ = "";

    static {
        ht6 ht6Var = new ht6();
        DEFAULT_INSTANCE = ht6Var;
        e.o(ht6.class, ht6Var);
    }

    public static ft6 N() {
        return (ft6) DEFAULT_INSTANCE.e();
    }

    public static ht6 O(f41 f41Var) throws InvalidProtocolBufferException {
        ht6 ht6Var = DEFAULT_INSTANCE;
        yr4 yr4VarA = yr4.a();
        byte[] bArr = f41Var.d;
        int size = f41Var.size();
        b bVar = new b(bArr, 0, size, true);
        try {
            bVar.u(size);
            e eVarN = ht6Var.n();
            try {
                zx8 zx8Var = zx8.c;
                zx8Var.getClass();
                tt9 tt9VarA = zx8Var.a(eVarN.getClass());
                c cVar = (c) bVar.c;
                if (cVar == null) {
                    cVar = new c(bVar);
                }
                tt9VarA.e(eVarN, cVar, yr4VarA);
                tt9VarA.b(eVarN);
                if (bVar.Y != 0) {
                    throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
                }
                e.d(eVarN);
                e.d(eVarN);
                return (ht6) eVarN;
            } catch (InvalidProtocolBufferException e) {
                throw e;
            } catch (UninitializedMessageException e2) {
                throw new InvalidProtocolBufferException(e2.getMessage());
            } catch (IOException e3) {
                if (e3.getCause() instanceof InvalidProtocolBufferException) {
                    throw ((InvalidProtocolBufferException) e3.getCause());
                }
                throw new InvalidProtocolBufferException(e3.getMessage(), e3);
            } catch (RuntimeException e4) {
                if (e4.getCause() instanceof InvalidProtocolBufferException) {
                    throw ((InvalidProtocolBufferException) e4.getCause());
                }
                throw e4;
            }
        } catch (InvalidProtocolBufferException e5) {
            mn5.t(e5);
            return null;
        }
    }

    public final wu6 A() {
        return this.valueCase_ == 12 ? (wu6) this.value_ : wu6.r();
    }

    public final int B() {
        return this.sequence_;
    }

    public final ts6 C() {
        return this.valueCase_ == 3 ? (ts6) this.value_ : ts6.r();
    }

    public final lt6 D() {
        return this.valueCase_ == 14 ? (lt6) this.value_ : lt6.s();
    }

    public final ot6 E() {
        return this.valueCase_ == 13 ? (ot6) this.value_ : ot6.u();
    }

    public final ut6 F() {
        return this.valueCase_ == 15 ? (ut6) this.value_ : ut6.r();
    }

    public final iv6 G() {
        return this.valueCase_ == 7 ? (iv6) this.value_ : iv6.r();
    }

    public final kv6 H() {
        return this.valueCase_ == 2 ? (kv6) this.value_ : kv6.r();
    }

    public final int I() {
        int i = this.valueCase_;
        if (i == 0) {
            return 14;
        }
        if (i == 18) {
            return 13;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        switch (i) {
            case 6:
                return 3;
            case 7:
                return 4;
            case 8:
                return 5;
            case 9:
                return 6;
            case 10:
                return 7;
            case 11:
                return 8;
            case 12:
                return 9;
            case 13:
                return 10;
            case 14:
                return 11;
            case 15:
                return 12;
            default:
                return 0;
        }
    }

    public final boolean J() {
        return this.valueCase_ == 18;
    }

    public final boolean K() {
        return this.valueCase_ == 11;
    }

    public final boolean L() {
        return this.valueCase_ == 10;
    }

    public final boolean M() {
        return this.valueCase_ == 12;
    }

    public final void P(vs6 vs6Var) {
        vs6Var.getClass();
        this.value_ = vs6Var;
        this.valueCase_ = 9;
    }

    public final void Q(au6 au6Var) {
        this.value_ = au6Var;
        this.valueCase_ = 18;
    }

    public final void R() {
        this.kind_ = gt6.RELIABLE.a();
    }

    public final void S(qs6 qs6Var) {
        this.value_ = qs6Var;
        this.valueCase_ = 8;
    }

    public final void T(ru6 ru6Var) {
        ru6Var.getClass();
        this.value_ = ru6Var;
        this.valueCase_ = 11;
    }

    public final void U(uu6 uu6Var) {
        uu6Var.getClass();
        this.value_ = uu6Var;
        this.valueCase_ = 10;
    }

    public final void V(wu6 wu6Var) {
        wu6Var.getClass();
        this.value_ = wu6Var;
        this.valueCase_ = 12;
    }

    public final void W(int i) {
        this.sequence_ = i;
    }

    public final void X(lt6 lt6Var) {
        lt6Var.getClass();
        this.value_ = lt6Var;
        this.valueCase_ = 14;
    }

    public final void Y(ot6 ot6Var) {
        ot6Var.getClass();
        this.value_ = ot6Var;
        this.valueCase_ = 13;
    }

    public final void Z(ut6 ut6Var) {
        ut6Var.getClass();
        this.value_ = ut6Var;
        this.valueCase_ = 15;
    }

    public final void a0(kv6 kv6Var) {
        kv6Var.getClass();
        this.value_ = kv6Var;
        this.valueCase_ = 2;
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
                return new y49(DEFAULT_INSTANCE, "\u0000\u0012\u0001\u0000\u0001\u0012\u0012\u0000\u0001\u0000\u0001\f\u0002<\u0000\u0003<\u0000\u0004Ȉ\u0005Ț\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010\u000b\u0011Ȉ\u0012<\u0000", new Object[]{"value_", "valueCase_", "kind_", kv6.class, ts6.class, "participantIdentity_", "destinationIdentities_", av6.class, iv6.class, qs6.class, vs6.class, uu6.class, ru6.class, wu6.class, ot6.class, lt6.class, ut6.class, "sequence_", "participantSid_", au6.class});
            case 3:
                return new ht6();
            case 4:
                return new ft6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bd8 bd8Var = PARSER;
                if (bd8Var != null) {
                    return bd8Var;
                }
                synchronized (ht6.class) {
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

    public final void r(Iterable iterable) {
        ix5 ix5VarM = this.destinationIdentities_;
        if (!((z3) ix5VarM).a) {
            ix5VarM = e.m(ix5VarM);
            this.destinationIdentities_ = ix5VarM;
        }
        u95.b(iterable, ix5VarM);
    }

    public final void s(String str) {
        str.getClass();
        ix5 ix5VarM = this.destinationIdentities_;
        if (!((z3) ix5VarM).a) {
            ix5VarM = e.m(ix5VarM);
            this.destinationIdentities_ = ix5VarM;
        }
        ix5VarM.add(str);
    }

    public final vs6 t() {
        return this.valueCase_ == 9 ? (vs6) this.value_ : vs6.r();
    }

    public final au6 u() {
        return this.valueCase_ == 18 ? (au6) this.value_ : au6.r();
    }

    public final gt6 v() {
        gt6 gt6Var;
        int i = this.kind_;
        if (i != 0) {
            gt6Var = i != 1 ? null : gt6.LOSSY;
        } else {
            gt6Var = gt6.RELIABLE;
        }
        return gt6Var == null ? gt6.UNRECOGNIZED : gt6Var;
    }

    public final String w() {
        return this.participantIdentity_;
    }

    public final String x() {
        return this.participantSid_;
    }

    public final ru6 y() {
        return this.valueCase_ == 11 ? (ru6) this.value_ : ru6.r();
    }

    public final uu6 z() {
        return this.valueCase_ == 10 ? (uu6) this.value_ : uu6.r();
    }
}
