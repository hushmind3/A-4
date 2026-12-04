package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class cc5 extends ContextWrapper {
    public static final ja5 i = new ja5();
    public final ki6 a;
    public final ul4 b;
    public final l9e c;
    public final List d;
    public final z30 e;
    public final vl4 f;
    public final zl3 g;
    public nc9 h;

    public cc5(Context context, ki6 ki6Var, jna jnaVar, l9e l9eVar, l9e l9eVar2, z30 z30Var, List list, vl4 vl4Var, zl3 zl3Var) {
        super(context.getApplicationContext());
        this.a = ki6Var;
        this.c = l9eVar;
        this.d = list;
        this.e = z30Var;
        this.f = vl4Var;
        this.g = zl3Var;
        this.b = new ul4(jnaVar);
    }

    public final c99 a() {
        return (c99) this.b.get();
    }
}
