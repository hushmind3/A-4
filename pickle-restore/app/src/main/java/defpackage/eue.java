package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class eue {
    public volatile String a;

    public final synchronized String a() {
        q4f.o("ApiConfig must be initialized.", d());
        this.a.getClass();
        return this.a;
    }

    public final synchronized Locale b() {
        q4f.o("ApiConfig must be initialized.", d());
        return Locale.getDefault();
    }

    public final synchronized void c(String str) {
        q4f.l(str, "API Key must not be null.");
        q4f.c("API Key must not be empty.", !str.isEmpty());
        this.a = str;
    }

    public final synchronized boolean d() {
        return this.a != null;
    }
}
