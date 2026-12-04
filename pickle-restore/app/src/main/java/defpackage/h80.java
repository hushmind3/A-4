package defpackage;

import androidx.compose.ui.Modifier;
import com.stytch.sdk.common.ConstantsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class h80 {
    public static final h80 a = new h80();
    public static final Set b = g40.T(new String[]{"usage", "status"});
    public static final Map c;
    public static final LinkedHashMap d;
    public static final p03 e;
    public static final Set f;
    public static final Set g;
    public static final Modifier h;
    public static final Modifier i;

    static {
        p03 p03Var;
        hn4 hn4Var = e80.i2;
        ArrayList arrayList = new ArrayList();
        hn4Var.getClass();
        x2 x2Var = new x2(hn4Var, 0);
        while (x2Var.hasNext()) {
            e80 e80Var = (e80) x2Var.next();
            switch (e80Var.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 4:
                case 8:
                case 9:
                case 11:
                case 14:
                case 15:
                case 16:
                case 19:
                case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 36:
                case 41:
                case 51:
                case 53:
                case 55:
                case 62:
                case 70:
                case 71:
                    p03Var = null;
                    break;
                case 3:
                    p03Var = t9e.v;
                    break;
                case 5:
                    p03Var = t9e.C;
                    break;
                case 6:
                    p03Var = t9e.p;
                    break;
                case 7:
                    p03Var = t9e.z;
                    break;
                case 10:
                    p03Var = t9e.D;
                    break;
                case 12:
                    p03Var = t9e.g;
                    break;
                case 13:
                    p03Var = t9e.f;
                    break;
                case 17:
                    p03Var = t9e.J;
                    break;
                case 18:
                    p03Var = t9e.K;
                    break;
                case 20:
                    p03Var = t9e.M;
                    break;
                case 21:
                    p03Var = t9e.i;
                    break;
                case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    p03Var = t9e.j;
                    break;
                case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    p03Var = t9e.n;
                    break;
                case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    p03Var = t9e.d;
                    break;
                case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    p03Var = t9e.L;
                    break;
                case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    p03Var = t9e.m;
                    break;
                case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    p03Var = t9e.V;
                    break;
                case 30:
                    p03Var = t9e.y;
                    break;
                case 31:
                    p03Var = t9e.N;
                    break;
                case 34:
                    p03Var = t9e.h;
                    break;
                case 35:
                    p03Var = t9e.k;
                    break;
                case 37:
                    p03Var = t9e.P;
                    break;
                case 38:
                    p03Var = t9e.t;
                    break;
                case 39:
                    p03Var = t9e.A;
                    break;
                case 40:
                    p03Var = t9e.q;
                    break;
                case 42:
                    p03Var = t9e.a;
                    break;
                case 43:
                    p03Var = t9e.c;
                    break;
                case 44:
                    p03Var = t9e.H;
                    break;
                case 45:
                    p03Var = t9e.I;
                    break;
                case 46:
                    p03Var = t9e.o;
                    break;
                case 47:
                    p03Var = t9e.w;
                    break;
                case 48:
                    p03Var = t9e.x;
                    break;
                case 49:
                    p03Var = t9e.G;
                    break;
                case 50:
                    p03Var = t9e.e;
                    break;
                case 52:
                    p03Var = t9e.u;
                    break;
                case 54:
                    p03Var = t9e.b;
                    break;
                case 56:
                    p03Var = t9e.W;
                    break;
                case 57:
                    p03Var = t9e.U;
                    break;
                case 58:
                    p03Var = t9e.S;
                    break;
                case 59:
                    p03Var = t9e.Q;
                    break;
                case 60:
                    p03Var = t9e.R;
                    break;
                case 61:
                    p03Var = t9e.O;
                    break;
                case 63:
                    p03Var = t9e.T;
                    break;
                case 64:
                    p03Var = t9e.l;
                    break;
                case 65:
                    p03Var = t9e.E;
                    break;
                case 66:
                    p03Var = t9e.F;
                    break;
                case 67:
                    p03Var = t9e.B;
                    break;
                case 68:
                    p03Var = t9e.r;
                    break;
                case 69:
                    p03Var = t9e.s;
                    break;
                default:
                    d21.g();
                    return;
            }
            vb8 vb8Var = p03Var != null ? new vb8(e80Var, p03Var) : null;
            if (vb8Var != null) {
                arrayList.add(vb8Var);
            }
        }
        c = bb7.r(arrayList);
        d = new LinkedHashMap();
        e = t9e.X;
        f = g40.T(new e80[]{e80.Carousel, e80.DragDismiss});
        g = g40.T(new e80[]{e80.Button, e80.TapMenu, e80.LongPressMenu, e80.Toggle});
        gz gzVar = new gz(12);
        dl7 dl7Var = dl7.b;
        h = pm7.k(dl7Var, gzVar);
        i = hba.a(dl7Var, new gz(13));
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 30341. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final void a(defpackage.yw2 r53, defpackage.eo4 r54, defpackage.hz5 r55, defpackage.j80 r56, androidx.compose.ui.Modifier r57, androidx.compose.ui.Modifier r58, androidx.compose.runtime.Composer r59, int r60) {
        /*
            Method dump skipped, instruction units count: 3034
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h80.a(yw2, eo4, hz5, j80, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
