package defpackage;

import android.content.Context;
import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class j33 {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;
    public Object d;
    public boolean e;
    public boolean f;

    public j33(tr5 tr5Var, gr2 gr2Var, lg4 lg4Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = tr5Var.iterator();
        if (it.hasNext()) {
            ((fg4) it.next()).getClass();
        } else {
            z3 = false;
        }
        q4f.c("Composition must have at least one non-looping sequence.", z3);
        this.b = tr5.q(tr5Var);
        this.c = gr2Var;
        this.d = lg4Var;
        this.e = z;
        this.f = z2;
    }

    public j33 a() {
        return new j33((tr5) this.b, (gr2) this.c, (lg4) this.d, this.e, this.f);
    }

    public void b(final boolean z, final boolean z2) {
        tcb tcbVar = (tcb) this.c;
        if (z && z2) {
            tcbVar.f(new Runnable() { // from class: yac
                @Override // java.lang.Runnable
                public final void run() {
                    ((dxb) this.a.b).w(z, z2);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        tcb tcbVar2 = (tcb) this.d;
        tcbVar2.a.postDelayed(new tlb(9, this, atomicBoolean), 1000L);
        tcbVar.f(new Runnable() { // from class: zac
            @Override // java.lang.Runnable
            public final void run() {
                atomicBoolean.set(false);
                ((dxb) this.a.b).w(z, z2);
            }
        });
    }

    public void c(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (this.e) {
            b(true, z);
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                tr5 tr5Var = (tr5) this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < tr5Var.size(); i++) {
                        jSONArray.put(((fg4) tr5Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", ((lg4) this.d).a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                    break;
                } catch (JSONException e) {
                    sme.n("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public j33(Context context, Looper looper, pcb pcbVar) {
        this.b = new dxb(context.getApplicationContext(), 6);
        this.c = pcbVar.a(looper, null);
        this.d = pcbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ j33() {
    }
}
