package defpackage;

import android.text.TextUtils;
import com.stytch.sdk.common.ConstantsKt;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class se7 {
    public static final se7 C;
    public final Integer A;
    public final tr5 B;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final byte[] f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Boolean k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final CharSequence s;
    public final CharSequence t;
    public final CharSequence u;
    public final CharSequence v;
    public final Integer w;
    public final Integer x;
    public final CharSequence y;
    public final CharSequence z;

    static {
        bl3 bl3Var = new bl3();
        u05 u05Var = tr5.b;
        bl3Var.A = f99.e;
        C = new se7(bl3Var);
        je3.t(0, 1, 2, 3, 4);
        je3.t(5, 6, 8, 9, 10);
        je3.t(11, 12, 13, 14, 15);
        je3.t(16, 17, 18, 19, 20);
        je3.t(21, 22, 23, 24, 25);
        je3.t(26, 27, 28, 29, 30);
        je3.t(31, 32, 33, 34, 35);
        m1c.C(1000);
    }

    public se7(bl3 bl3Var) {
        Boolean boolValueOf = (Boolean) bl3Var.k;
        Integer numValueOf = (Integer) bl3Var.j;
        Integer numValueOf2 = (Integer) bl3Var.z;
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                        case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                        case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                        case cx6.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                            i = 3;
                            break;
                        case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                            i = 4;
                            break;
                        case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                            i = 5;
                            break;
                        case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                            i = 6;
                            break;
                    }
                    i3 = i;
                }
                numValueOf = Integer.valueOf(i3);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.a = (CharSequence) bl3Var.a;
        this.b = (CharSequence) bl3Var.b;
        this.c = (CharSequence) bl3Var.c;
        this.d = (CharSequence) bl3Var.d;
        this.e = (CharSequence) bl3Var.e;
        this.f = (byte[]) bl3Var.f;
        this.g = (Integer) bl3Var.g;
        this.h = (Integer) bl3Var.h;
        this.i = (Integer) bl3Var.i;
        this.j = numValueOf;
        this.k = boolValueOf;
        Integer num = (Integer) bl3Var.l;
        this.l = num;
        this.m = num;
        this.n = (Integer) bl3Var.m;
        this.o = (Integer) bl3Var.n;
        this.p = (Integer) bl3Var.o;
        this.q = (Integer) bl3Var.p;
        this.r = (Integer) bl3Var.q;
        this.s = (CharSequence) bl3Var.r;
        this.t = (CharSequence) bl3Var.s;
        this.u = (CharSequence) bl3Var.t;
        this.v = (CharSequence) bl3Var.u;
        this.w = (Integer) bl3Var.v;
        this.x = (Integer) bl3Var.w;
        this.y = (CharSequence) bl3Var.x;
        this.z = (CharSequence) bl3Var.y;
        this.A = numValueOf2;
        this.B = (tr5) bl3Var.A;
    }

    public final bl3 a() {
        bl3 bl3Var = new bl3();
        bl3Var.a = this.a;
        bl3Var.b = this.b;
        bl3Var.c = this.c;
        bl3Var.d = this.d;
        bl3Var.e = this.e;
        bl3Var.f = this.f;
        bl3Var.g = this.g;
        bl3Var.h = this.h;
        bl3Var.i = this.i;
        bl3Var.j = this.j;
        bl3Var.k = this.k;
        bl3Var.l = this.m;
        bl3Var.m = this.n;
        bl3Var.n = this.o;
        bl3Var.o = this.p;
        bl3Var.p = this.q;
        bl3Var.q = this.r;
        bl3Var.r = this.s;
        bl3Var.s = this.t;
        bl3Var.t = this.u;
        bl3Var.v = this.w;
        bl3Var.u = this.v;
        bl3Var.w = this.x;
        bl3Var.x = this.y;
        bl3Var.y = this.z;
        bl3Var.z = this.A;
        bl3Var.A = this.B;
        return bl3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || se7.class != obj.getClass()) {
            return false;
        }
        se7 se7Var = (se7) obj;
        return TextUtils.equals(this.a, se7Var.a) && TextUtils.equals(this.b, se7Var.b) && TextUtils.equals(this.c, se7Var.c) && TextUtils.equals(this.d, se7Var.d) && TextUtils.equals(null, null) && TextUtils.equals(null, null) && TextUtils.equals(this.e, se7Var.e) && Arrays.equals(this.f, se7Var.f) && Objects.equals(this.g, se7Var.g) && Objects.equals(this.h, se7Var.h) && Objects.equals(this.i, se7Var.i) && Objects.equals(this.j, se7Var.j) && Objects.equals(this.k, se7Var.k) && Objects.equals(this.m, se7Var.m) && Objects.equals(this.n, se7Var.n) && Objects.equals(this.o, se7Var.o) && Objects.equals(this.p, se7Var.p) && Objects.equals(this.q, se7Var.q) && Objects.equals(this.r, se7Var.r) && TextUtils.equals(this.s, se7Var.s) && TextUtils.equals(this.t, se7Var.t) && TextUtils.equals(this.u, se7Var.u) && TextUtils.equals(this.v, se7Var.v) && Objects.equals(this.w, se7Var.w) && Objects.equals(this.x, se7Var.x) && TextUtils.equals(this.y, se7Var.y) && TextUtils.equals(null, null) && TextUtils.equals(this.z, se7Var.z) && Objects.equals(this.A, se7Var.A) && Objects.equals(this.B, se7Var.B);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f)), this.g, null, this.h, this.i, this.j, this.k, null, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, null, this.z, this.A, true, this.B);
    }
}
