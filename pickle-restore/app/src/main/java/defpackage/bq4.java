package defpackage;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class bq4 {
    public static final int E;
    public static final boolean F;
    public boolean A;
    public final String B;
    public boolean C;
    public final boolean D;
    public final Context a;
    public final pcb b;
    public final l7b c;
    public l7b d;
    public l7b e;
    public l7b f;
    public final bd0 g;
    public final h21 h;
    public Looper i;
    public final int j;
    public hc0 k;
    public final int l;
    public final boolean m;
    public final f8a n;
    public final i2a o;
    public final long p;
    public final long q;
    public final long r;
    public final br3 s;
    public final long t;
    public final long u;
    public int v;
    public int w;
    public int x;
    public final int y;
    public boolean z;

    static {
        E = m1c.F() ? 30000 : ModuleDescriptor.MODULE_VERSION;
        F = true;
    }

    public bq4(Context context, l7b l7bVar, l7b l7bVar2) {
        bd0 bd0Var = new bd0(context, 4);
        gf0 gf0Var = new gf0(3);
        bd0 bd0Var2 = new bd0(context, 5);
        h21 h21Var = new h21(5);
        context.getClass();
        this.a = context;
        this.c = l7bVar;
        this.d = l7bVar2;
        this.e = bd0Var;
        this.f = gf0Var;
        this.g = bd0Var2;
        this.h = h21Var;
        Looper looperMyLooper = Looper.myLooper();
        this.i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.k = hc0.d;
        this.l = 1;
        this.m = true;
        this.n = f8a.d;
        this.p = 5000L;
        this.q = 15000L;
        this.r = 3000L;
        this.o = i2a.b;
        this.s = new br3(m1c.I(20L), m1c.I(500L));
        this.b = pcb.a;
        this.t = 500L;
        this.u = 2000L;
        this.v = 600000;
        boolean z = F;
        this.w = z ? E : Integer.MAX_VALUE;
        this.x = z ? 60000 : Integer.MAX_VALUE;
        this.y = 600000;
        this.z = true;
        this.B = "";
        this.j = -1000;
        new aj5();
        this.C = true;
        this.D = true;
    }

    public final sq4 a() {
        q4f.q(!this.A);
        this.A = true;
        return new sq4(this);
    }

    public bq4(Context context) {
        this(context, new bd0(context, 1), new bd0(context, 3));
    }
}
