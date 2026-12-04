package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.widget.FrameLayout;
import com.google.android.gms.maps.GoogleMapOptions;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class va7 extends FrameLayout {
    public final gi0 a;

    public va7(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        gi0 gi0Var = new gi0();
        gi0Var.d = new z76(gi0Var, 25);
        gi0Var.i = new ArrayList();
        gi0Var.e = this;
        gi0Var.f = context;
        gi0Var.h = googleMapOptions;
        this.a = gi0Var;
        setClickable(true);
    }

    public final void a() {
        tz9 tz9Var = (tz9) this.a.a;
        if (tz9Var != null) {
            try {
                aqe aqeVar = (aqe) tz9Var.c;
                aqeVar.k(aqeVar.i(), 6);
            } catch (RemoteException e) {
                o1c.l(e);
            }
        }
    }
}
