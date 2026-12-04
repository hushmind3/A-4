package defpackage;

import android.location.Location;
import com.google.android.gms.location.LocationResult;
import com.pickle.client.platform.location.a;
import com.pickle.client.platform.location.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class y17 extends com.google.android.gms.location.LocationCallback {
    public final /* synthetic */ b a;

    public y17(b bVar) {
        this.a = bVar;
    }

    @Override
    public final void onLocationResult(LocationResult locationResult) {
        locationResult.getClass();
        List list = locationResult.getLocations();
        int size = list.size();
        Location location = size == 0 ? null : (Location) list.get(size - 1);
        if (location == null) {
            return;
        }
        List list2 = b.v;
        b bVar = this.a;
        s17 s17VarB = ome.b(location, bVar.f("android.permission.ACCESS_FINE_LOCATION"));
        bVar.j = s17VarB;
        ft7 ft7Var = bVar.b;
        ft7Var.e = s17VarB;
        i27 i27Var = (i27) ft7Var.d;
        ((kotlinx.coroutines.flow.MutableStateFlow<Object>) ft7Var.b).setValue(i27Var == null ? s17VarB : new s17(i27Var.a, i27Var.b, s17VarB.c, s17VarB.d, s17VarB.e));
        long jCurrentTimeMillis = System.currentTimeMillis();
        s17 s17Var = bVar.n;
        Long l = bVar.o;
        if (s17Var != null && l != null) {
            float[] fArr = new float[1];
            Location.distanceBetween(s17VarB.a, s17VarB.b, s17Var.a, s17Var.b, fArr);
            if (fArr[0] < 250.0d || jCurrentTimeMillis - l.longValue() < 60000.0d) {
                return;
            }
        }
        bVar.n = s17VarB;
        bVar.o = Long.valueOf(jCurrentTimeMillis);
        ArrayList arrayList = bVar.p;
        a aVar = bVar.c;
        if (((Boolean) aVar.d.invoke()).booleanValue() || aVar.b() != null) {
            arrayList.add(b.h(s17VarB));
            if (arrayList.size() > 500) {
                arrayList.subList(0, arrayList.size() - 500).clear();
            }
            bVar.i();
            bVar.g();
        }
    }
}
