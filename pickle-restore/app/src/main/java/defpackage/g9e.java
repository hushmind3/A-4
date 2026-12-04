package defpackage;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class g9e {
    public String a;
    public LocationBias b;
    public LocationRestriction c;
    public LatLng d;
    public List e;
    public AutocompleteSessionToken f;
    public List g;
    public Integer h;
    public String i;
    public boolean j;
    public CancellationToken k;
    public byte l;

    public final vh0 a() {
        List list;
        List list2 = this.e;
        if (list2 == null) {
            in3.j("Property \"countries\" has not been set");
            return null;
        }
        tr5 tr5VarQ = tr5.q(list2);
        if (tr5VarQ == null) {
            mn5.u("Null countries");
            return null;
        }
        this.e = tr5VarQ;
        List list3 = this.g;
        if (list3 == null) {
            in3.j("Property \"typesFilter\" has not been set");
            return null;
        }
        tr5 tr5VarQ2 = tr5.q(list3);
        if (tr5VarQ2 == null) {
            mn5.u("Null typesFilter");
            return null;
        }
        this.g = tr5VarQ2;
        if (this.l == 1 && (list = this.e) != null) {
            return new vh0(this.a, this.b, this.c, this.d, list, this.f, tr5VarQ2, this.h, this.i, this.j, this.k);
        }
        StringBuilder sb = new StringBuilder();
        if (this.e == null) {
            sb.append(" countries");
        }
        if (this.g == null) {
            sb.append(" typesFilter");
        }
        if (this.l == 0) {
            sb.append(" pureServiceAreaBusinessesIncluded");
        }
        in3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
