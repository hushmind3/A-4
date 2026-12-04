package defpackage;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class eg4 {
    public final pe7 a;
    public final boolean b;
    public final boolean c;
    public final long d;
    public final int e;
    public final lg4 f;
    public final e2f g;
    public final tr5 h;
    public long i;

    public eg4(dg4 dg4Var) {
        boolean z = dg4Var.b;
        e2f e2fVar = dg4Var.g;
        q4f.o("Audio and video cannot both be removed", (z && dg4Var.c) ? false : true);
        if (c(dg4Var.a)) {
            q4f.f(dg4Var.d != -9223372036854775807L);
            q4f.f(!dg4Var.b);
            q4f.f(dg4Var.f.a.isEmpty());
            q4f.f(e2fVar == e2f.z1);
        }
        e2fVar.getClass();
        this.a = dg4Var.a;
        this.b = dg4Var.b;
        this.c = dg4Var.c;
        this.d = dg4Var.d;
        this.e = dg4Var.e;
        this.f = dg4Var.f;
        this.g = e2fVar;
        this.h = dg4Var.h;
        this.i = -9223372036854775807L;
    }

    public static boolean c(pe7 pe7Var) {
        return Objects.equals(pe7Var.a, "androidx-media3-GapMediaItem");
    }

    public static JSONObject d(pe7 pe7Var) throws JSONException {
        String string;
        int iLastIndexOf;
        JSONObject jSONObject = new JSONObject();
        me7 me7Var = pe7Var.b;
        je7 je7Var = pe7Var.e;
        jSONObject.put("extension", (me7Var == null || (iLastIndexOf = (string = me7Var.a.toString()).lastIndexOf(46)) <= 0 || iLastIndexOf >= string.length() + (-1)) ? "UNSET" : string.substring(iLastIndexOf + 1));
        if (je7Var.equals(ie7.f)) {
            jSONObject.put("clipping", "UNSET");
            return jSONObject;
        }
        long j = je7Var.c;
        String strValueOf = j == Long.MIN_VALUE ? "END_OF_SOURCE" : String.valueOf(j);
        jSONObject.put("clippingStartMs", je7Var.a);
        jSONObject.put("clippingEndMs", strValueOf);
        return jSONObject;
    }

    public final dg4 a() {
        dg4 dg4Var = new dg4();
        dg4Var.a = this.a;
        dg4Var.b = this.b;
        dg4Var.c = this.c;
        dg4Var.d = this.d;
        dg4Var.e = this.e;
        dg4Var.f = this.f;
        dg4Var.g = this.g;
        dg4Var.h = this.h;
        return dg4Var;
    }

    public final long b(long j) {
        long jH;
        boolean z = this.b;
        lg4 lg4Var = this.f;
        long j2 = -9223372036854775807L;
        if (z) {
            jH = -9223372036854775807L;
        } else {
            u05 u05VarS = lg4Var.a.listIterator(0);
            jH = j;
            while (u05VarS.hasNext()) {
                jH = ((zd0) u05VarS.next()).h(jH);
            }
        }
        if (!this.c) {
            u05 u05VarS2 = lg4Var.b.listIterator(0);
            while (u05VarS2.hasNext()) {
                j = ((kg4) u05VarS2.next()).f(j);
            }
            j2 = j;
        }
        return Math.max(jH, j2);
    }

    public final JSONObject e() {
        Object objValueOf;
        pe7 pe7Var = this.a;
        long j = this.d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mediaItem", d(pe7Var));
            jSONObject.put("effects", this.f.a());
            jSONObject.put("removeAudio", this.b);
            jSONObject.put("removeVideo", this.c);
            jSONObject.put("durationUs", j);
            if (j != -9223372036854775807L) {
                q4f.q(j != -9223372036854775807L);
                long jB = this.i;
                if (jB == -9223372036854775807L) {
                    je7 je7Var = pe7Var.e;
                    boolean zEquals = je7Var.equals(ie7.f);
                    long j2 = je7Var.b;
                    long j3 = je7Var.d;
                    if (!zEquals) {
                        if (j3 == Long.MIN_VALUE) {
                            j -= j2;
                        } else {
                            q4f.f(j3 <= j);
                            j = j3 - j2;
                        }
                    }
                    this.i = j;
                    jB = b(j);
                    this.i = jB;
                }
                objValueOf = Long.valueOf(jB);
            } else {
                objValueOf = "N/A";
            }
            jSONObject.put("presentationDuration", objValueOf);
            return jSONObject;
        } catch (JSONException e) {
            sme.n("EditedMediaItem", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return e().toString();
    }
}
