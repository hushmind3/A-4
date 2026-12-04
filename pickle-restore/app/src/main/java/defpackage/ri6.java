package defpackage;

import androidx.compose.runtime.j;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ri6 {
    public final /* synthetic */ int a;
    public final dq7 b;
    public final dq7 c;
    public boolean d;
    public Object e;
    public final dk6 f;

    public ri6(int i, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = j.c(i);
                this.c = j.c(i2);
                this.f = new dk6(i, 30, 100);
                break;
            default:
                this.b = j.c(i);
                this.c = j.c(i2);
                this.f = new dk6(i, 90, 200);
                break;
        }
    }

    public final int a() {
        int i = this.a;
        dq7 dq7Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return ((era) dq7Var).k();
    }

    public final int b() {
        int i = this.a;
        dq7 dq7Var = this.c;
        switch (i) {
            case 0:
                break;
        }
        return ((era) dq7Var).k();
    }

    public final void c(int i, int i2) {
        int i3 = this.a;
        dq7 dq7Var = this.c;
        dk6 dk6Var = this.f;
        dq7 dq7Var2 = this.b;
        switch (i3) {
            case 0:
                if (i < 0.0f) {
                    ju5.a("Index should be non-negative");
                }
                ((era) dq7Var2).m(i);
                dk6Var.c(i);
                ((era) dq7Var).m(i2);
                break;
            default:
                if (i < 0.0f) {
                    ju5.a("Index should be non-negative (" + i + ')');
                }
                ((era) dq7Var2).m(i);
                dk6Var.c(i);
                ((era) dq7Var).m(i2);
                break;
        }
    }
}
