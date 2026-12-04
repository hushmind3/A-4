package defpackage;

import androidx.compose.ui.ModifierNodeDetachedCancellationException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fl7 implements ly3 {
    public nk A1;
    public boolean B1;
    public kz7 X;
    public boolean Y;
    public boolean Z;
    public kotlinx.coroutines.CoroutineScope b;
    public int c;
    public fl7 e;
    public fl7 f;
    public x18 g;
    public boolean y1;
    public boolean z1;
    public fl7 a = this;
    public int d = -1;

    public final kotlinx.coroutines.CoroutineScope O0() {
        kotlinx.coroutines.CoroutineScope ec3Var = this.b;
        if (ec3Var != null) {
            return ec3Var;
        }
        kotlinx.coroutines.CoroutineScope ec3VarA = zye.a(((vk) m1f.j(this)).getCoroutineContext().plus(new t66((s66) ((vk) m1f.j(this)).getCoroutineContext().get(iue.f))));
        this.b = ec3VarA;
        return ec3VarA;
    }

    public boolean P0() {
        return !(this instanceof yn0);
    }

    public void Q0() {
        if (this.B1) {
            gu5.b("node attached multiple times");
        }
        if (this.X == null) {
            gu5.b("attach invoked on a node without a coordinator");
        }
        this.B1 = true;
        this.y1 = true;
    }

    public void R0() {
        if (!this.B1) {
            gu5.b("Cannot detach a node that is not attached");
        }
        if (this.y1) {
            gu5.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.z1) {
            gu5.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.B1 = false;
        kotlinx.coroutines.CoroutineScope ec3Var = this.b;
        if (ec3Var != null) {
            zye.d(ec3Var, new ModifierNodeDetachedCancellationException("The Modifier.Node was detached"));
            this.b = null;
        }
    }

    public void V0() {
        if (!this.B1) {
            gu5.b("reset() called on an unattached node");
        }
        U0();
    }

    public void W0() {
        if (!this.B1) {
            gu5.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.y1) {
            gu5.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.y1 = false;
        S0();
        this.z1 = true;
    }

    public void X0() {
        if (!this.B1) {
            gu5.b("node detached multiple times");
        }
        if (this.X == null) {
            gu5.b("detach invoked on a node without a coordinator");
        }
        if (!this.z1) {
            gu5.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.z1 = false;
        nk nkVar = this.A1;
        if (nkVar != null) {
            nkVar.invoke();
        }
        T0();
    }

    public void Y0(fl7 fl7Var) {
        this.a = fl7Var;
    }

    public void Z0(kz7 kz7Var) {
        this.X = kz7Var;
    }

    public void S0() {
    }

    public void T0() {
    }

    public void U0() {
    }
}
