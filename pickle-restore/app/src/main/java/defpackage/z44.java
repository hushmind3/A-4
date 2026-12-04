package defpackage;

import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class z44 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public v20 g;
    public int h;
    public final /* synthetic */ d54 i;

    public z44(d54 d54Var, String str) {
        this.i = d54Var;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append(JwtParser.SEPARATOR_CHAR);
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.i.a.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.i.a.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final a54 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            d54 d54Var = this.i;
            if (i >= size) {
                this.h++;
                return new a54(d54Var, this);
            }
            if (!d54Var.E1.p((ne8) arrayList.get(i))) {
                try {
                    d54Var.u(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}
