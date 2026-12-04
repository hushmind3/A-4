package defpackage;

import com.google.protobuf.e;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class lu6 extends e {
    public static final int ATTRIBUTES_FIELD_NUMBER = 15;
    public static final int CLIENT_PROTOCOL_FIELD_NUMBER = 20;
    public static final int DATA_TRACKS_FIELD_NUMBER = 19;
    private static final lu6 DEFAULT_INSTANCE;
    public static final int DISCONNECT_REASON_FIELD_NUMBER = 16;
    public static final int IDENTITY_FIELD_NUMBER = 2;
    public static final int IS_PUBLISHER_FIELD_NUMBER = 13;
    public static final int JOINED_AT_FIELD_NUMBER = 6;
    public static final int JOINED_AT_MS_FIELD_NUMBER = 17;
    public static final int KIND_DETAILS_FIELD_NUMBER = 18;
    public static final int KIND_FIELD_NUMBER = 14;
    public static final int METADATA_FIELD_NUMBER = 5;
    public static final int NAME_FIELD_NUMBER = 9;
    private static volatile bd8 PARSER = null;
    public static final int PERMISSION_FIELD_NUMBER = 11;
    public static final int REGION_FIELD_NUMBER = 12;
    public static final int SID_FIELD_NUMBER = 1;
    public static final int STATE_FIELD_NUMBER = 3;
    public static final int TRACKS_FIELD_NUMBER = 4;
    public static final int VERSION_FIELD_NUMBER = 10;
    private static final fx5 kindDetails_converter_ = new fu6(0);
    private int clientProtocol_;
    private ix5 dataTracks_;
    private int disconnectReason_;
    private boolean isPublisher_;
    private long joinedAtMs_;
    private long joinedAt_;
    private int kindDetailsMemoizedSerializedSize;
    private ex5 kindDetails_;
    private int kind_;
    private String metadata_;
    private String name_;
    private mu6 permission_;
    private String region_;
    private int state_;
    private ix5 tracks_;
    private int version_;
    private y97 attributes_ = y97.b;
    private String sid_ = "";
    private String identity_ = "";

    static {
        lu6 lu6Var = new lu6();
        DEFAULT_INSTANCE = lu6Var;
        e.o(lu6.class, lu6Var);
    }

    public lu6() {
        dy8 dy8Var = dy8.d;
        this.tracks_ = dy8Var;
        this.metadata_ = "";
        this.name_ = "";
        this.region_ = "";
        this.kindDetails_ = aw5.d;
        this.dataTracks_ = dy8Var;
    }

    public static lu6 t() {
        return DEFAULT_INSTANCE;
    }

    public final ku6 A() {
        ku6 ku6Var;
        int i = this.state_;
        if (i == 0) {
            ku6Var = ku6.JOINING;
        } else if (i == 1) {
            ku6Var = ku6.JOINED;
        } else if (i != 2) {
            ku6Var = i != 3 ? null : ku6.DISCONNECTED;
        } else {
            ku6Var = ku6.ACTIVE;
        }
        return ku6Var == null ? ku6.UNRECOGNIZED : ku6Var;
    }

    public final ix5 B() {
        return this.tracks_;
    }

    public final boolean C() {
        return this.permission_ != null;
    }

    public final void D(String str) {
        this.identity_ = str;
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
                return new y49(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0000\u0001\u0014\u0012\u0001\u0003\u0000\u0001Ȉ\u0002Ȉ\u0003\f\u0004\u001b\u0005Ȉ\u0006\u0002\tȈ\n\u000b\u000b\t\fȈ\r\u0007\u000e\f\u000f2\u0010\f\u0011\u0002\u0012,\u0013\u001b\u0014\u0004", new Object[]{"sid_", "identity_", "state_", "tracks_", fv6.class, "metadata_", "joinedAt_", "name_", "version_", "permission_", "region_", "isPublisher_", "kind_", "attributes_", gu6.a, "disconnectReason_", "joinedAtMs_", "kindDetails_", "dataTracks_", vt6.class, "clientProtocol_"});
            case 3:
                return new lu6();
            case 4:
                return new hu6(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                bd8 bd8Var = PARSER;
                if (bd8Var != null) {
                    return bd8Var;
                }
                synchronized (lu6.class) {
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

    public final Map r() {
        return Collections.unmodifiableMap(this.attributes_);
    }

    public final int s() {
        return this.clientProtocol_;
    }

    public final String u() {
        return this.identity_;
    }

    public final iu6 v() {
        iu6 iu6Var;
        int i = this.kind_;
        if (i == 0) {
            iu6Var = iu6.STANDARD;
        } else if (i == 1) {
            iu6Var = iu6.INGRESS;
        } else if (i == 2) {
            iu6Var = iu6.EGRESS;
        } else if (i == 3) {
            iu6Var = iu6.SIP;
        } else if (i == 4) {
            iu6Var = iu6.AGENT;
        } else if (i != 7) {
            iu6Var = i != 8 ? null : iu6.BRIDGE;
        } else {
            iu6Var = iu6.CONNECTOR;
        }
        return iu6Var == null ? iu6.UNRECOGNIZED : iu6Var;
    }

    public final String w() {
        return this.metadata_;
    }

    public final String x() {
        return this.name_;
    }

    public final mu6 y() {
        mu6 mu6Var = this.permission_;
        return mu6Var == null ? mu6.x() : mu6Var;
    }

    public final String z() {
        return this.sid_;
    }
}
