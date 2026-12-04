package defpackage;

import android.graphics.Color;
import android.net.Uri;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.AddressComponents;
import com.google.android.libraries.places.api.model.AddressDescriptor;
import com.google.android.libraries.places.api.model.AuthorAttribution;
import com.google.android.libraries.places.api.model.AuthorAttributions;
import com.google.android.libraries.places.api.model.ConsumerAlert;
import com.google.android.libraries.places.api.model.ConsumerAlertDetails;
import com.google.android.libraries.places.api.model.ContainingPlace;
import com.google.android.libraries.places.api.model.ContentBlock;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.EVChargeOptions;
import com.google.android.libraries.places.api.model.EVConnectorType;
import com.google.android.libraries.places.api.model.EvChargeAmenitySummary;
import com.google.android.libraries.places.api.model.FuelOptions;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.GenerativeSummary;
import com.google.android.libraries.places.api.model.GoogleMapsLinks;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.Money;
import com.google.android.libraries.places.api.model.NeighborhoodSummary;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import com.google.android.libraries.places.api.model.PostalAddress;
import com.google.android.libraries.places.api.model.PriceRange;
import com.google.android.libraries.places.api.model.Review;
import com.google.android.libraries.places.api.model.ReviewSummary;
import com.google.android.libraries.places.api.model.SubDestination;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import com.google.android.libraries.places.api.model.f;
import com.google.android.libraries.places.api.model.g;
import com.google.android.libraries.places.api.model.h;
import com.google.android.libraries.places.api.model.i;
import com.google.android.libraries.places.api.model.j;
import com.google.android.libraries.places.api.model.l;
import com.google.android.libraries.places.api.model.m;
import com.google.android.libraries.places.api.model.n;
import com.google.android.libraries.places.api.model.o;
import com.google.android.libraries.places.api.model.p;
import com.google.android.libraries.places.api.model.q;
import com.google.android.libraries.places.api.model.r;
import com.google.android.libraries.places.api.model.s;
import com.google.android.libraries.places.api.model.t;
import com.google.android.libraries.places.api.model.u;
import com.google.android.libraries.places.api.model.v;
import com.google.android.libraries.places.api.model.w;
import io.jsonwebtoken.JwtParser;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class goe {
    public final wr5 a;
    public final wr5 b;
    public final wr5 c;
    public final wr5 d;

    public goe() {
        fn fnVarA = wr5.a();
        fnVarA.B(z8d.OPERATIONAL, Place.BusinessStatus.a);
        fnVarA.B(z8d.CLOSED_TEMPORARILY, Place.BusinessStatus.b);
        fnVarA.B(z8d.CLOSED_PERMANENTLY, Place.BusinessStatus.c);
        this.a = fnVarA.g(true);
        fn fnVarA2 = wr5.a();
        fnVarA2.B(r9d.ACCESS, OpeningHours.HoursType.a);
        fnVarA2.B(r9d.BREAKFAST, OpeningHours.HoursType.b);
        fnVarA2.B(r9d.BRUNCH, OpeningHours.HoursType.c);
        fnVarA2.B(r9d.DELIVERY, OpeningHours.HoursType.d);
        fnVarA2.B(r9d.DINNER, OpeningHours.HoursType.e);
        fnVarA2.B(r9d.DRIVE_THROUGH, OpeningHours.HoursType.f);
        fnVarA2.B(r9d.HAPPY_HOUR, OpeningHours.HoursType.g);
        fnVarA2.B(r9d.KITCHEN, OpeningHours.HoursType.X);
        fnVarA2.B(r9d.LUNCH, OpeningHours.HoursType.Y);
        fnVarA2.B(r9d.ONLINE_SERVICE_HOURS, OpeningHours.HoursType.Z);
        fnVarA2.B(r9d.PICKUP, OpeningHours.HoursType.y1);
        fnVarA2.B(r9d.SENIOR_HOURS, OpeningHours.HoursType.z1);
        fnVarA2.B(r9d.TAKEOUT, OpeningHours.HoursType.A1);
        this.b = fnVarA2.g(true);
        fn fnVarA3 = wr5.a();
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_UNSPECIFIED, EVConnectorType.a);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_OTHER, EVConnectorType.b);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_J1772, EVConnectorType.c);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_TYPE_2, EVConnectorType.d);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_CHADEMO, EVConnectorType.e);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_CCS_COMBO_1, EVConnectorType.f);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_CCS_COMBO_2, EVConnectorType.g);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_TESLA, EVConnectorType.X);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T, EVConnectorType.Y);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET, EVConnectorType.Z);
        fnVarA3.B(z7d.EV_CONNECTOR_TYPE_NACS, EVConnectorType.y1);
        this.c = fnVarA3.g(true);
        fn fnVarA4 = wr5.a();
        fnVarA4.B(e8d.FUEL_TYPE_UNSPECIFIED, FuelPrice.FuelType.a);
        fnVarA4.B(e8d.DIESEL, FuelPrice.FuelType.b);
        fnVarA4.B(e8d.DIESEL_PLUS, FuelPrice.FuelType.c);
        fnVarA4.B(e8d.REGULAR_UNLEADED, FuelPrice.FuelType.d);
        fnVarA4.B(e8d.MIDGRADE, FuelPrice.FuelType.e);
        fnVarA4.B(e8d.PREMIUM, FuelPrice.FuelType.f);
        fnVarA4.B(e8d.SP91, FuelPrice.FuelType.g);
        fnVarA4.B(e8d.SP91_E10, FuelPrice.FuelType.X);
        fnVarA4.B(e8d.SP92, FuelPrice.FuelType.Y);
        fnVarA4.B(e8d.SP95, FuelPrice.FuelType.Z);
        fnVarA4.B(e8d.SP95_E10, FuelPrice.FuelType.y1);
        fnVarA4.B(e8d.SP98, FuelPrice.FuelType.z1);
        fnVarA4.B(e8d.SP99, FuelPrice.FuelType.A1);
        fnVarA4.B(e8d.SP100, FuelPrice.FuelType.B1);
        fnVarA4.B(e8d.LPG, FuelPrice.FuelType.C1);
        fnVarA4.B(e8d.E80, FuelPrice.FuelType.D1);
        fnVarA4.B(e8d.E85, FuelPrice.FuelType.E1);
        fnVarA4.B(e8d.E100, FuelPrice.FuelType.F1);
        fnVarA4.B(e8d.METHANE, FuelPrice.FuelType.G1);
        fnVarA4.B(e8d.BIO_DIESEL, FuelPrice.FuelType.H1);
        fnVarA4.B(e8d.TRUCK_DIESEL, FuelPrice.FuelType.I1);
        this.d = fnVarA4.g(true);
    }

    public static final ApiException d(String str) {
        return new ApiException(new Status(8, "Unexpected server error: ".concat(str), null, null));
    }

    public static final Place.BooleanPlaceAttributeValue e(boolean z, boolean z2) {
        if (z) {
            return z2 ? Place.BooleanPlaceAttributeValue.b : Place.BooleanPlaceAttributeValue.c;
        }
        return Place.BooleanPlaceAttributeValue.a;
    }

    public static final ContentBlock f(f7d f7dVar) {
        g gVar = new g();
        gVar.a = n3f.j(f7dVar.p().p());
        gVar.b = n3f.j(f7dVar.p().q());
        tr5 tr5Var = null;
        gVar.c = f7dVar.q().isEmpty() ? null : f7dVar.q();
        if (!f7dVar.q().isEmpty()) {
            Stream map = f7dVar.q().stream().map(nne.b);
            u05 u05Var = tr5.b;
            tr5Var = (tr5) map.collect(cs2.a);
        }
        gVar.d = tr5Var;
        return gVar.b();
    }

    public static final Money g(tfd tfdVar) {
        return Money.d(Long.valueOf(tfdVar.q()), tfdVar.p(), Integer.valueOf(tfdVar.r()));
    }

    public static final Uri h(String str) {
        if (str.isEmpty()) {
            return null;
        }
        return Uri.parse(str);
    }

    public static final AuthorAttribution i(m6d m6dVar) throws ApiException {
        String strP = m6dVar.p();
        if (strP.isEmpty()) {
            throw d("Author name not provided for an AuthorAttribution result.");
        }
        l lVar = new l();
        lVar.a = strP;
        lVar.b = n3f.j(m6dVar.q());
        lVar.c = n3f.j(m6dVar.r());
        return lVar.b();
    }

    public static final TimeOfWeek j(p9d p9dVar) throws ApiException {
        DayOfWeek dayOfWeek;
        int iP = p9dVar.p();
        LocalTime localTimeC = LocalTime.c(p9dVar.q(), p9dVar.r());
        LocalDate localDateE = null;
        if (p9dVar.s() && p9dVar.t().p() > 0 && p9dVar.t().q() > 0 && p9dVar.t().r() > 0) {
            pfd pfdVarT = p9dVar.t();
            localDateE = LocalDate.e(pfdVarT.p(), pfdVarT.q(), pfdVarT.r());
        }
        switch (iP) {
            case 0:
                dayOfWeek = DayOfWeek.a;
                break;
            case 1:
                dayOfWeek = DayOfWeek.b;
                break;
            case 2:
                dayOfWeek = DayOfWeek.c;
                break;
            case 3:
                dayOfWeek = DayOfWeek.d;
                break;
            case 4:
                dayOfWeek = DayOfWeek.e;
                break;
            case 5:
                dayOfWeek = DayOfWeek.f;
                break;
            case 6:
                dayOfWeek = DayOfWeek.g;
                break;
            default:
                throw d("Day of week must an integer between 0 and 6");
        }
        w wVarA = TimeOfWeek.a(dayOfWeek, localTimeC);
        wVarA.a = localDateE;
        wVarA.d = p9dVar.u();
        wVarA.e = (byte) 1;
        return wVarA.a();
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0837  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Place a(aad aadVar) throws ApiException {
        AddressComponents addressComponentsB;
        AddressDescriptor addressDescriptorA;
        String strA;
        List list;
        ConsumerAlert consumerAlertC;
        f99 f99VarG;
        ContainingPlace containingPlaceA;
        EvChargeAmenitySummary evChargeAmenitySummaryA;
        EVChargeOptions eVChargeOptionsC;
        FuelOptions fuelOptionsB;
        GenerativeSummary generativeSummaryA;
        GoogleMapsLinks googleMapsLinksB;
        Integer numValueOf;
        LatLng latLng;
        NeighborhoodSummary neighborhoodSummaryC;
        ArrayList arrayList;
        Object next;
        AuthorAttributions authorAttributionsB;
        PlusCode plusCodeB;
        PostalAddress postalAddressA;
        Integer num;
        PriceRange priceRangeC;
        ReviewSummary reviewSummaryB;
        ArrayList arrayList2;
        String string;
        ArrayList arrayList3;
        LatLngBounds latLngBounds;
        ConsumerAlertDetails consumerAlertDetailsA;
        List list2;
        List list3;
        r rVarA = Place.a();
        r8d r8dVarI0 = aadVar.i0();
        f fVar = new f();
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = Place.BooleanPlaceAttributeValue.a;
        fVar.b = booleanPlaceAttributeValue;
        fVar.c = booleanPlaceAttributeValue;
        fVar.a = booleanPlaceAttributeValue;
        fVar.d = booleanPlaceAttributeValue;
        fVar.a = e(r8dVarI0.p(), r8dVarI0.q());
        fVar.b = e(r8dVarI0.r(), r8dVarI0.s());
        fVar.c = e(r8dVarI0.t(), r8dVarI0.u());
        fVar.d = e(r8dVarI0.v(), r8dVarI0.w());
        rVarA.X = fVar.a();
        jdd<s8d> jddVarT1 = aadVar.t1();
        Place place = null;
        if (jddVarT1.isEmpty()) {
            addressComponentsB = null;
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (s8d s8dVar : jddVarT1) {
                try {
                    String strP = s8dVar.p();
                    jdd jddVarR = s8dVar.r();
                    l lVar = new l();
                    if (strP == null) {
                        throw new NullPointerException("Null name");
                    }
                    lVar.a = strP;
                    if (jddVarR == null) {
                        throw new NullPointerException("Null types");
                    }
                    lVar.c = jddVarR;
                    lVar.b = n3f.j(s8dVar.q());
                    arrayList4.add(lVar.a());
                } catch (IllegalArgumentException e) {
                    throw d("AddressComponent is not properly defined: " + e.getMessage() + ".");
                }
            }
            addressComponentsB = AddressComponents.b(arrayList4);
        }
        rVarA.d = addressComponentsB;
        final int i = 0;
        int i2 = 4;
        if (aadVar.S0()) {
            h6d h6dVarT0 = aadVar.T0();
            p pVar = new p();
            if (h6dVarT0.p().isEmpty()) {
                list2 = null;
            } else {
                Stream map = h6dVarT0.p().stream().map(new nne(i2));
                u05 u05Var = tr5.b;
                list2 = (List) map.collect(cs2.a);
            }
            pVar.a = list2;
            if (h6dVarT0.q().isEmpty()) {
                list3 = null;
            } else {
                Stream map2 = h6dVarT0.q().stream().map(new nne(i));
                u05 u05Var2 = tr5.b;
                list3 = (List) map2.collect(cs2.a);
            }
            pVar.b = list3;
            addressDescriptorA = pVar.a();
        } else {
            addressDescriptorA = null;
        }
        rVarA.w0 = addressDescriptorA;
        String strQ = aadVar.q();
        if (strQ.isEmpty()) {
            strA = null;
        } else {
            kwd kwdVar = qqc.a;
            strA = qqc.a(q1f.f(strQ));
        }
        rVarA.c = strA;
        rVarA.i0 = e(aadVar.X(), aadVar.Y());
        jdd jddVarT = aadVar.t();
        int i3 = 3;
        if (jddVarT.isEmpty()) {
            list = null;
        } else {
            Stream map3 = jddVarT.stream().map(new nne(i3));
            u05 u05Var3 = tr5.b;
            list = (List) map3.collect(cs2.a);
        }
        rVarA.e = list;
        Object obj = this.a.get(aadVar.r());
        if (obj == null) {
            obj = null;
        }
        rVarA.f = (Place.BusinessStatus) obj;
        if (aadVar.d1()) {
            c9d c9dVarE1 = aadVar.e1();
            l lVar2 = new l();
            lVar2.a = n3f.j(c9dVarE1.p());
            if (c9dVarE1.q()) {
                b9d b9dVarR = c9dVarE1.r();
                g gVar = new g();
                gVar.a = n3f.j(b9dVarR.p());
                gVar.b = n3f.j(b9dVarR.q());
                gVar.c = n3f.j(b9dVarR.r().p());
                gVar.d = h(b9dVarR.r().q());
                consumerAlertDetailsA = gVar.a();
            } else {
                consumerAlertDetailsA = null;
            }
            lVar2.b = consumerAlertDetailsA;
            lVar2.c = n3f.j(c9dVarE1.s());
            consumerAlertC = lVar2.c();
        } else {
            consumerAlertC = null;
        }
        rVarA.g = consumerAlertC;
        jdd<d9d> jddVarP0 = aadVar.p0();
        if (jddVarP0.isEmpty()) {
            f99VarG = null;
        } else {
            pr5 pr5VarO = tr5.o();
            for (d9d d9dVar : jddVarP0) {
                String strJ = n3f.j(d9dVar.p());
                String strJ2 = n3f.j(d9dVar.q());
                if (strJ == null || strJ2 == null) {
                    containingPlaceA = null;
                } else {
                    h hVar = new h();
                    hVar.a = strJ;
                    hVar.b = strJ2;
                    containingPlaceA = hVar.a();
                }
                if (containingPlaceA != null) {
                    pr5VarO.b(containingPlaceA);
                }
            }
            f99VarG = pr5VarO.g();
        }
        rVarA.u0 = f99VarG;
        rVarA.h = e(aadVar.E(), aadVar.F());
        rVarA.i = aadVar.x0() ? c(aadVar.y0()) : null;
        rVarA.J = b(aadVar.B0());
        rVarA.j = e(aadVar.A(), aadVar.B());
        rVarA.k = e(aadVar.C(), aadVar.D());
        rVarA.r = aadVar.h1() ? n3f.j(aadVar.i1().p()) : null;
        rVarA.s = aadVar.h1() ? n3f.j(aadVar.i1().q()) : null;
        rVarA.l = aadVar.H0() ? n3f.j(aadVar.I0().p()) : null;
        rVarA.m = aadVar.H0() ? n3f.j(aadVar.I0().q()) : null;
        if (aadVar.Z0()) {
            f9d f9dVarA1 = aadVar.a1();
            ContentBlock contentBlockF = f(f9dVarA1.p());
            i iVar = new i();
            iVar.a = contentBlockF;
            iVar.b = f9dVarA1.q() ? f(f9dVarA1.r()) : null;
            iVar.c = f9dVarA1.s() ? f(f9dVarA1.t()) : null;
            iVar.d = f9dVarA1.u() ? f(f9dVarA1.v()) : null;
            iVar.e = h(f9dVarA1.w());
            iVar.f = n3f.j(f9dVarA1.x().p());
            iVar.g = n3f.j(f9dVarA1.x().q());
            evChargeAmenitySummaryA = iVar.a();
        } else {
            evChargeAmenitySummaryA = null;
        }
        rVarA.q0 = evChargeAmenitySummaryA;
        final int i4 = 1;
        if (aadVar.l0()) {
            y7d y7dVarM0 = aadVar.m0();
            Integer numValueOf2 = Integer.valueOf(y7dVarM0.p());
            Stream map4 = y7dVarM0.q().stream().map(new Function(this) { // from class: yne
                public final /* synthetic */ goe b;

                {
                    this.b = this;
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    int i5 = i4;
                    goe goeVar = this.b;
                    switch (i5) {
                        case 0:
                            f8d f8dVar = (f8d) obj2;
                            Object obj3 = goeVar.d.get(f8dVar.p());
                            if (obj3 == null) {
                                obj3 = FuelPrice.FuelType.a;
                            }
                            Money moneyG = goe.g(f8dVar.q());
                            ked kedVarR = f8dVar.r();
                            return FuelPrice.d((FuelPrice.FuelType) obj3, moneyG, Instant.ofEpochSecond(kedVarR.p(), kedVarR.q()));
                        default:
                            w7d w7dVar = (w7d) obj2;
                            Object obj4 = goeVar.c.get(w7dVar.p());
                            if (obj4 == null) {
                                obj4 = EVConnectorType.a;
                            }
                            Double dValueOf = Double.valueOf(w7dVar.q());
                            Integer numValueOf3 = Integer.valueOf(w7dVar.r());
                            u uVar = new u();
                            uVar.a = (EVConnectorType) obj4;
                            uVar.b = dValueOf;
                            uVar.c = numValueOf3;
                            Instant instantOfEpochSecond = null;
                            uVar.d = w7dVar.s() ? Integer.valueOf(w7dVar.t()) : null;
                            uVar.e = w7dVar.u() ? Integer.valueOf(w7dVar.v()) : null;
                            if (w7dVar.w()) {
                                ked kedVarX = w7dVar.x();
                                instantOfEpochSecond = Instant.ofEpochSecond(kedVarX.p(), kedVarX.q());
                            }
                            uVar.f = instantOfEpochSecond;
                            return uVar.a();
                    }
                }
            });
            u05 u05Var4 = tr5.b;
            eVChargeOptionsC = EVChargeOptions.c(numValueOf2, (tr5) map4.collect(cs2.a));
        } else {
            eVChargeOptionsC = null;
        }
        rVarA.a0 = eVChargeOptionsC;
        rVarA.a = n3f.j(aadVar.p1());
        if (aadVar.j0()) {
            Stream map5 = aadVar.k0().p().stream().map(new Function(this) { // from class: yne
                public final /* synthetic */ goe b;

                {
                    this.b = this;
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    int i5 = i;
                    goe goeVar = this.b;
                    switch (i5) {
                        case 0:
                            f8d f8dVar = (f8d) obj2;
                            Object obj3 = goeVar.d.get(f8dVar.p());
                            if (obj3 == null) {
                                obj3 = FuelPrice.FuelType.a;
                            }
                            Money moneyG = goe.g(f8dVar.q());
                            ked kedVarR = f8dVar.r();
                            return FuelPrice.d((FuelPrice.FuelType) obj3, moneyG, Instant.ofEpochSecond(kedVarR.p(), kedVarR.q()));
                        default:
                            w7d w7dVar = (w7d) obj2;
                            Object obj4 = goeVar.c.get(w7dVar.p());
                            if (obj4 == null) {
                                obj4 = EVConnectorType.a;
                            }
                            Double dValueOf = Double.valueOf(w7dVar.q());
                            Integer numValueOf3 = Integer.valueOf(w7dVar.r());
                            u uVar = new u();
                            uVar.a = (EVConnectorType) obj4;
                            uVar.b = dValueOf;
                            uVar.c = numValueOf3;
                            Instant instantOfEpochSecond = null;
                            uVar.d = w7dVar.s() ? Integer.valueOf(w7dVar.t()) : null;
                            uVar.e = w7dVar.u() ? Integer.valueOf(w7dVar.v()) : null;
                            if (w7dVar.w()) {
                                ked kedVarX = w7dVar.x();
                                instantOfEpochSecond = Instant.ofEpochSecond(kedVarX.p(), kedVarX.q());
                            }
                            uVar.f = instantOfEpochSecond;
                            return uVar.a();
                    }
                }
            });
            u05 u05Var5 = tr5.b;
            fuelOptionsB = FuelOptions.b((tr5) map5.collect(cs2.a));
        } else {
            fuelOptionsB = null;
        }
        rVarA.n0 = fuelOptionsB;
        if (aadVar.n0()) {
            g9d g9dVarO0 = aadVar.o0();
            j jVar = new j();
            jVar.b = g9dVarO0.p() ? n3f.j(g9dVarO0.q().p()) : null;
            jVar.c = g9dVarO0.p() ? n3f.j(g9dVarO0.q().q()) : null;
            jVar.a = h(g9dVarO0.r());
            jVar.d = g9dVarO0.s() ? n3f.j(g9dVarO0.t().p()) : null;
            jVar.e = g9dVarO0.s() ? n3f.j(g9dVarO0.t().q()) : null;
            generativeSummaryA = jVar.a();
        } else {
            generativeSummaryA = null;
        }
        rVarA.p0 = generativeSummaryA;
        rVarA.h0 = e(aadVar.V(), aadVar.W());
        rVarA.k0 = e(aadVar.b0(), aadVar.c0());
        rVarA.l0 = e(aadVar.d0(), aadVar.e0());
        if (aadVar.U0()) {
            h9d h9dVarV0 = aadVar.V0();
            j jVar2 = new j();
            jVar2.a = h(h9dVarV0.p());
            jVar2.b = h(h9dVarV0.q());
            jVar2.c = h(h9dVarV0.r());
            jVar2.d = h(h9dVarV0.s());
            jVar2.e = h(h9dVarV0.t());
            googleMapsLinksB = jVar2.b();
        } else {
            googleMapsLinksB = null;
        }
        rVarA.t0 = googleMapsLinksB;
        rVarA.W = h(aadVar.B1());
        String strX = aadVar.x();
        if (strX.isEmpty()) {
            numValueOf = null;
        } else {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strX));
            } catch (IllegalArgumentException unused) {
                numValueOf = null;
            }
        }
        rVarA.n = numValueOf;
        String strW = aadVar.w();
        rVarA.o = !strW.isEmpty() ? strW.concat(".png") : null;
        rVarA.p = n3f.j(aadVar.g1());
        rVarA.v = n3f.j(aadVar.o1());
        rVarA.c0 = e(aadVar.L0(), aadVar.M0());
        if (aadVar.w1()) {
            rfd rfdVarX1 = aadVar.x1();
            latLng = new LatLng(rfdVarX1.p(), rfdVarX1.q());
        } else {
            latLng = null;
        }
        rVarA.q = latLng;
        rVarA.d0 = e(aadVar.N0(), aadVar.O0());
        rVarA.w = n3f.j(aadVar.n1());
        if (aadVar.b1()) {
            j9d j9dVarC1 = aadVar.c1();
            j jVar3 = new j();
            jVar3.d = j9dVarC1.p() ? f(j9dVarC1.q()) : null;
            jVar3.e = j9dVarC1.r() ? f(j9dVarC1.s()) : null;
            jVar3.a = h(j9dVarC1.t());
            jVar3.b = n3f.j(j9dVarC1.u().p());
            jVar3.c = n3f.j(j9dVarC1.u().q());
            neighborhoodSummaryC = jVar3.c();
        } else {
            neighborhoodSummaryC = null;
        }
        rVarA.r0 = neighborhoodSummaryC;
        rVarA.u = aadVar.z0() ? c(aadVar.A0()) : null;
        rVarA.b0 = e(aadVar.J0(), aadVar.K0());
        u9d u9dVarG0 = aadVar.g0();
        n nVar = new n();
        nVar.a = booleanPlaceAttributeValue;
        nVar.b = booleanPlaceAttributeValue;
        nVar.c = booleanPlaceAttributeValue;
        nVar.d = booleanPlaceAttributeValue;
        nVar.e = booleanPlaceAttributeValue;
        nVar.f = booleanPlaceAttributeValue;
        nVar.g = booleanPlaceAttributeValue;
        nVar.a = e(u9dVarG0.p(), u9dVarG0.q());
        nVar.b = e(u9dVarG0.r(), u9dVarG0.s());
        nVar.c = e(u9dVarG0.t(), u9dVarG0.u());
        nVar.d = e(u9dVarG0.v(), u9dVarG0.w());
        nVar.e = e(u9dVarG0.x(), u9dVarG0.y());
        nVar.f = e(u9dVarG0.z(), u9dVarG0.A());
        nVar.g = e(u9dVarG0.B(), u9dVarG0.C());
        rVarA.Y = nVar.a();
        v9d v9dVarF0 = aadVar.f0();
        o oVar = new o();
        oVar.a = booleanPlaceAttributeValue;
        oVar.b = booleanPlaceAttributeValue;
        oVar.c = booleanPlaceAttributeValue;
        oVar.d = booleanPlaceAttributeValue;
        oVar.a = e(v9dVarF0.p(), v9dVarF0.q());
        oVar.b = e(v9dVarF0.r(), v9dVarF0.s());
        oVar.c = e(v9dVarF0.t(), v9dVarF0.u());
        oVar.d = e(v9dVarF0.v(), v9dVarF0.w());
        rVarA.Z = oVar.a();
        jdd<p8d> jddVarP = aadVar.p();
        int i5 = 2;
        if (jddVarP.isEmpty()) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (p8d p8dVar : jddVarP) {
                String strP2 = p8dVar.p();
                if (strP2.isEmpty() || strP2.split("/").length != 4) {
                    throw d("Photo reference not provided for a PhotoMetadata result.");
                }
                Iterable cyaVar = new cya(fn.x('/'), strP2);
                if (cyaVar instanceof List) {
                    next = ((List) cyaVar).get(3);
                } else {
                    Iterator it = cyaVar.iterator();
                    it.getClass();
                    q4f.c("numberToAdvance must be nonnegative", true);
                    int i6 = 0;
                    while (i6 < 3 && it.hasNext()) {
                        it.next();
                        i6++;
                    }
                    bya byaVar = (bya) it;
                    if (!byaVar.hasNext()) {
                        lo3.g(xf6.f(i6, "position (3) must be less than the number of elements that remained (", ")"));
                        return null;
                    }
                    next = byaVar.next();
                }
                String str = (String) next;
                q qVar = new q();
                if (str == null) {
                    mn5.u("Null photoReference");
                    return null;
                }
                qVar.d = str;
                qVar.c = 0;
                byte b = (byte) (qVar.i | 2);
                qVar.b = 0;
                qVar.i = (byte) (b | 1);
                qVar.a = "";
                qVar.e = p8dVar.p();
                String str2 = (String) p8dVar.s().stream().map(new nne(i5)).collect(Collectors.joining(", "));
                if (str2 == null) {
                    mn5.u("Null attributions");
                    return null;
                }
                qVar.a = str2;
                qVar.b = p8dVar.r();
                qVar.i = (byte) (qVar.i | 1);
                qVar.c = p8dVar.q();
                qVar.i = (byte) (qVar.i | 2);
                jdd jddVarS = p8dVar.s();
                if (jddVarS.isEmpty()) {
                    authorAttributionsB = null;
                } else {
                    pr5 pr5VarO2 = tr5.o();
                    Iterator it2 = jddVarS.iterator();
                    while (it2.hasNext()) {
                        pr5VarO2.b(i((m6d) it2.next()));
                    }
                    authorAttributionsB = AuthorAttributions.b(pr5VarO2.g());
                }
                qVar.f = authorAttributionsB;
                qVar.g = h(p8dVar.t());
                qVar.h = h(p8dVar.u());
                arrayList.add(qVar.a());
            }
        }
        rVarA.x = arrayList;
        rVarA.z = aadVar.j1().isEmpty() ? null : aadVar.j1();
        if (aadVar.u1()) {
            x9d x9dVarV1 = aadVar.v1();
            h hVar2 = new h();
            hVar2.a = n3f.j(x9dVarV1.q());
            hVar2.b = n3f.j(x9dVarV1.p());
            plusCodeB = hVar2.b();
        } else {
            plusCodeB = null;
        }
        rVarA.A = plusCodeB;
        if (aadVar.r1()) {
            ufd ufdVarS1 = aadVar.s1();
            String strJ3 = n3f.j(ufdVarS1.p());
            if (strJ3 == null) {
                postalAddressA = null;
            } else {
                s sVar = new s();
                sVar.a = strJ3;
                sVar.b = n3f.j(ufdVarS1.q());
                sVar.c = n3f.j(ufdVarS1.r());
                sVar.d = n3f.j(ufdVarS1.s());
                sVar.e = n3f.j(ufdVarS1.t());
                sVar.f = n3f.j(ufdVarS1.u());
                sVar.g = n3f.j(ufdVarS1.v());
                sVar.h = ufdVarS1.w().isEmpty() ? null : ufdVarS1.w();
                sVar.i = ufdVarS1.x().isEmpty() ? null : ufdVarS1.x();
                sVar.j = n3f.j(ufdVarS1.y());
                postalAddressA = sVar.a();
            }
        } else {
            postalAddressA = null;
        }
        rVarA.x0 = postalAddressA;
        int iOrdinal = aadVar.s().ordinal();
        if (iOrdinal == 1) {
            num = 0;
        } else if (iOrdinal == 2) {
            num = 1;
        } else if (iOrdinal == 3) {
            num = 2;
        } else if (iOrdinal != 4) {
            num = iOrdinal != 5 ? null : 4;
        } else {
            num = 3;
        }
        rVarA.B = num;
        if (aadVar.W0().p()) {
            p pVar2 = new p();
            pVar2.a = g(aadVar.W0().q());
            if (aadVar.W0().r()) {
                pVar2.b = g(aadVar.W0().s());
            }
            priceRangeC = pVar2.c();
        } else {
            priceRangeC = null;
        }
        rVarA.C = priceRangeC;
        rVarA.D = n3f.j(aadVar.k1());
        rVarA.E = aadVar.l1() ? n3f.j(aadVar.m1().p()) : null;
        rVarA.F = aadVar.l1() ? n3f.j(aadVar.m1().q()) : null;
        rVarA.o0 = e(aadVar.Q0(), aadVar.R0());
        double dA1 = aadVar.A1();
        rVarA.G = dA1 < 1.0d ? null : Double.valueOf(dA1);
        rVarA.H = e(aadVar.G(), aadVar.H());
        rVarA.t = n3f.j(aadVar.P());
        rVarA.j0 = e(aadVar.Z(), aadVar.a0());
        if (aadVar.X0()) {
            y9d y9dVarY0 = aadVar.Y0();
            u uVar = new u();
            uVar.a = n3f.j(y9dVarY0.p().p());
            uVar.b = n3f.j(y9dVarY0.p().q());
            uVar.e = h(y9dVarY0.q());
            uVar.c = n3f.j(y9dVarY0.r().p());
            uVar.d = n3f.j(y9dVarY0.r().q());
            uVar.f = h(y9dVarY0.s());
            reviewSummaryB = uVar.b();
        } else {
            reviewSummaryB = null;
        }
        rVarA.s0 = reviewSummaryB;
        jdd<mad> jddVarD1 = aadVar.D1();
        if (jddVarD1.isEmpty()) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (mad madVar : jddVarD1) {
                double dU = madVar.u();
                if (dU == 0.0d) {
                    throw d("Review rating not provided for a Review result.");
                }
                if (!madVar.v()) {
                    throw d("Author attribution not provided for a Review result.");
                }
                if (madVar.x()) {
                    ked kedVarY = madVar.y();
                    ne neVar = ted.a;
                    long jP = kedVarY.p();
                    int iQ = kedVarY.q();
                    if (jP < -62135596800L || jP > 253402300799L || iQ < 0 || iQ >= 1000000000) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iQ).length() + String.valueOf(jP).length() + 135 + 37);
                        sb.append("Timestamp is not valid. See proto definition for valid values. Seconds (");
                        sb.append(jP);
                        sb.append(") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (");
                        in3.n(ig0.h(iQ, ") must be in range [0, +999,999,999].", sb));
                        return place;
                    }
                    long jP2 = kedVarY.p();
                    int iQ2 = kedVarY.q();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(((SimpleDateFormat) ted.a.get()).format(new Date(jP2 * 1000)));
                    if (iQ2 != 0) {
                        sb2.append(JwtParser.SEPARATOR_CHAR);
                        sb2.append(iQ2 % 1000000 == 0 ? String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(iQ2 / 1000000)) : iQ2 % 1000 == 0 ? String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(iQ2 / 1000)) : String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(iQ2)));
                    }
                    sb2.append('Z');
                    string = sb2.toString();
                } else {
                    string = place;
                }
                String strJ4 = madVar.q() ? n3f.j(madVar.r().p()) : place;
                String strJ5 = madVar.q() ? n3f.j(madVar.r().q()) : place;
                String strJ6 = madVar.s() ? n3f.j(madVar.t().p()) : place;
                String strJ7 = madVar.s() ? n3f.j(madVar.t().q()) : place;
                String strJ8 = n3f.j(madVar.p());
                LocalDate localDateE = (!madVar.B() || madVar.C().p() <= 0 || madVar.C().q() <= 0) ? null : LocalDate.e(madVar.C().p(), madVar.C().q(), 1);
                t tVarA = Review.a(Double.valueOf(dU), i(madVar.w()));
                tVarA.g = string;
                tVarA.b = strJ4;
                tVarA.c = strJ5;
                tVarA.d = strJ6;
                tVarA.e = strJ7;
                tVarA.a = strJ8;
                tVarA.k = h(madVar.z());
                tVarA.l = h(madVar.A());
                tVarA.h = localDateE;
                arrayList2.add(tVarA.a());
                place = null;
            }
        }
        rVarA.y = arrayList2;
        rVarA.I = b(aadVar.C0());
        rVarA.K = e(aadVar.O(), aadVar.q0());
        rVarA.L = e(aadVar.I(), aadVar.J());
        rVarA.M = e(aadVar.t0(), aadVar.u0());
        rVarA.e0 = e(aadVar.P0(), aadVar.Q());
        rVarA.g0 = e(aadVar.T(), aadVar.U());
        rVarA.f0 = e(aadVar.R(), aadVar.S());
        rVarA.N = e(aadVar.M(), aadVar.N());
        rVarA.O = e(aadVar.K(), aadVar.L());
        rVarA.P = e(aadVar.v0(), aadVar.w0());
        rVarA.Q = e(aadVar.r0(), aadVar.s0());
        rVarA.b = n3f.j(aadVar.q1());
        jdd<z9d> jddVarH0 = aadVar.h0();
        if (jddVarH0.isEmpty()) {
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList();
            for (z9d z9dVar : jddVarH0) {
                arrayList3.add(SubDestination.c(z9dVar.q(), z9dVar.p()));
            }
        }
        rVarA.m0 = arrayList3;
        rVarA.R = e(aadVar.y(), aadVar.z());
        rVarA.v0 = aadVar.F0() ? ZoneId.of(aadVar.G0().p()) : null;
        rVarA.S = aadVar.u() ? Integer.valueOf(aadVar.v()) : null;
        rVarA.T = aadVar.D0() ? Integer.valueOf(aadVar.E0()) : null;
        if (aadVar.y1()) {
            k5d k5dVarZ1 = aadVar.z1();
            rfd rfdVarP = k5dVarZ1.p();
            LatLng latLng2 = new LatLng(rfdVarP.p(), rfdVarP.q());
            rfd rfdVarQ = k5dVarZ1.q();
            latLngBounds = new LatLngBounds(latLng2, new LatLng(rfdVarQ.p(), rfdVarQ.q()));
        } else {
            latLngBounds = null;
        }
        rVarA.U = latLngBounds;
        rVarA.V = h(aadVar.C1());
        return rVarA.a();
    }

    public final ArrayList b(jdd jddVar) {
        if (jddVar.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = jddVar.iterator();
        while (it.hasNext()) {
            arrayList.add(c((t9d) it.next()));
        }
        return arrayList;
    }

    public final OpeningHours c(t9d t9dVar) throws ApiException {
        Instant instantOfEpochSecond;
        Instant instantOfEpochSecond2;
        m mVar = new m();
        mVar.b = new ArrayList();
        mVar.c = new ArrayList();
        mVar.d = new ArrayList();
        jdd jddVarR = t9dVar.r();
        ArrayList arrayList = new ArrayList();
        Iterator it = jddVarR.iterator();
        while (true) {
            instantOfEpochSecond = null;
            TimeOfWeek timeOfWeekJ = null;
            if (!it.hasNext()) {
                break;
            }
            q9d q9dVar = (q9d) it.next();
            p pVar = new p();
            pVar.a = q9dVar.p() ? j(q9dVar.q()) : null;
            if (q9dVar.r()) {
                timeOfWeekJ = j(q9dVar.s());
            }
            pVar.b = timeOfWeekJ;
            arrayList.add(pVar.b());
        }
        mVar.b = arrayList;
        jdd jddVarS = t9dVar.s();
        if (jddVarS == null) {
            mn5.u("Null weekdayText");
            return null;
        }
        mVar.d = jddVarS;
        Object obj = this.b.get(t9dVar.t());
        if (obj == null) {
            obj = null;
        }
        mVar.a = (OpeningHours.HoursType) obj;
        jdd jddVarU = t9dVar.u();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = jddVarU.iterator();
        while (it2.hasNext()) {
            try {
                pfd pfdVarP = ((s9d) it2.next()).p();
                LocalDate localDateE = LocalDate.e(pfdVarP.p(), pfdVarP.q(), pfdVarP.r());
                v vVar = new v();
                vVar.a = localDateE;
                vVar.b = true;
                vVar.c = (byte) 1;
                arrayList2.add(vVar.a());
            } catch (IllegalArgumentException e) {
                throw d("Special day is not properly defined: " + e.getMessage());
            }
        }
        mVar.c = arrayList2;
        mVar.e = t9dVar.p() ? Boolean.valueOf(t9dVar.q()) : null;
        if (t9dVar.v()) {
            ked kedVarW = t9dVar.w();
            instantOfEpochSecond2 = Instant.ofEpochSecond(kedVarW.p(), kedVarW.q());
        } else {
            instantOfEpochSecond2 = null;
        }
        mVar.f = instantOfEpochSecond2;
        if (t9dVar.x()) {
            ked kedVarY = t9dVar.y();
            instantOfEpochSecond = Instant.ofEpochSecond(kedVarY.p(), kedVarY.q());
        }
        mVar.g = instantOfEpochSecond;
        return mVar.a();
    }
}
