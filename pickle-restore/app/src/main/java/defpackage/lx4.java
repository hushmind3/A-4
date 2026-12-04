package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class lx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public lx4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        int i = c4b.a;
        p4f.j("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public static lx4 a(Context context) {
        kr9 kr9Var = new kr9(context, 18);
        String strJ = kr9Var.J("google_app_id");
        if (TextUtils.isEmpty(strJ)) {
            return null;
        }
        return new lx4(strJ, kr9Var.J("google_api_key"), kr9Var.J("firebase_database_url"), kr9Var.J("ga_trackingId"), kr9Var.J("gcm_defaultSenderId"), kr9Var.J("google_storage_bucket"), kr9Var.J("recaptcha_site_key"), kr9Var.J("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lx4)) {
            return false;
        }
        lx4 lx4Var = (lx4) obj;
        return Objects.equals(this.b, lx4Var.b) && Objects.equals(this.a, lx4Var.a) && Objects.equals(this.c, lx4Var.c) && Objects.equals(this.d, lx4Var.d) && Objects.equals(this.e, lx4Var.e) && Objects.equals(this.f, lx4Var.f) && Objects.equals(this.g, lx4Var.g) && Objects.equals(this.h, lx4Var.h);
    }

    public final int hashCode() {
        return Objects.hash(this.b, this.a, this.c, this.d, this.e, this.f, this.g, this.h);
    }

    public final String toString() {
        ms5 ms5Var = new ms5(this);
        ms5Var.d(this.b, "applicationId");
        ms5Var.d(this.a, "apiKey");
        ms5Var.d(this.c, "databaseUrl");
        ms5Var.d(this.e, "gcmSenderId");
        ms5Var.d(this.f, "storageBucket");
        ms5Var.d(this.g, "recaptchaSiteKey");
        ms5Var.d(this.h, "projectId");
        return ms5Var.toString();
    }
}
