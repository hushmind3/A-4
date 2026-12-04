package defpackage;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Range;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.pickle.client.R;
import com.pickle.client.app.MainActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public class k04 {
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public k04(List list, List list2) {
        Object next;
        String strConcat;
        String str;
        String str2;
        boolean zI;
        this.a = 1;
        list2.getClass();
        Object obj = cj0.h;
        obj.getClass();
        this.c = list2;
        this.d = obj;
        this.e = zj4.a;
        this.f = vj4.a;
        List listO0 = zs2.o0(zs2.s0(list));
        this.g = listO0;
        this.h = new l04(3);
        ScheduledExecutorService scheduledExecutorServiceB = g87.b();
        scheduledExecutorServiceB.getClass();
        this.i = scheduledExecutorServiceB;
        if (!obj.equals(obj)) {
            Iterator it = listO0.iterator();
            while (it.hasNext()) {
                if (((gzb) it.next()).g.i(e0c.g0)) {
                    in3.n("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                    throw null;
                }
            }
        }
        List list3 = (List) this.f;
        Set set = (Set) this.e;
        if (!set.isEmpty() || !list3.isEmpty()) {
            Set set2 = set;
            ArrayList arrayList = new ArrayList(at2.e(set2, 10));
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((zf5) it2.next()).a());
            }
            for (iu4 iu4Var : zs2.o0(zs2.s0(arrayList))) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : set2) {
                    if (((zf5) obj2).a() == iu4Var) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.size() > 1) {
                    aw7.s(arrayList2, "requiredFeatures has conflicting feature values: ");
                    throw null;
                }
            }
            list3.getClass();
            if (zs2.o0(zs2.s0(list3)).size() != list3.size()) {
                cp4.i("Duplicate values in preferredFeatures(", 41, list3);
                throw null;
            }
            LinkedHashSet linkedHashSetM = zs2.M(set2, list3);
            if (!linkedHashSetM.isEmpty()) {
                aw7.s(linkedHashSetM, "requiredFeatures and preferredFeatures have duplicate values: ");
                throw null;
            }
            for (gzb gzbVar : (List) this.g) {
                g76 g76Var = q0c.b;
                g76Var.getClass();
                if (g76.c(gzbVar) == q0c.UNDEFINED) {
                    mn5.k(gzbVar, " is not supported with feature group");
                    throw null;
                }
                String str3 = gzbVar instanceof ks8 ? "Preview" : gzbVar instanceof cp5 ? "ImageCapture" : gzbVar instanceof co5 ? "ImageAnalysis" : rre.l(gzbVar) ? "VideoCapture" : "UseCase";
                Iterator it3 = iu4.f.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                    g76Var.getClass();
                    int iOrdinal = ((iu4) next).ordinal();
                    if (iOrdinal == 0) {
                        zI = gzbVar.g.i(np5.D);
                    } else if (iOrdinal == 1) {
                        zI = gzbVar.g.i(e0c.g0);
                    } else if (iOrdinal == 2) {
                        zI = gzbVar.g.i(e0c.m0) || gzbVar.g.i(e0c.n0);
                    } else if (iOrdinal == 3) {
                        zI = gzbVar.g.i(dp5.f);
                    } else {
                        if (iOrdinal != 4) {
                            d21.g();
                            throw null;
                        }
                        zI = x16.d(gzbVar.g.a(e0c.o0, Boolean.TRUE), Boolean.FALSE);
                    }
                } while (!zI);
                iu4 iu4Var2 = (iu4) next;
                if (iu4Var2 != null) {
                    StringBuilder sb = new StringBuilder("A ");
                    sb.append(iu4Var2.name());
                    sb.append(" value is set to ");
                    sb.append(str3);
                    sb.append(" despite using feature groups. Do not use APIs like ");
                    int iOrdinal2 = iu4Var2.ordinal();
                    if (iOrdinal2 == 0) {
                        strConcat = str3.concat(".Builder.setDynamicRange");
                    } else if (iOrdinal2 == 1) {
                        strConcat = str3.concat(".Builder.setTargetFrameRateRange");
                    } else if (iOrdinal2 == 2) {
                        strConcat = rre.l(gzbVar) ? str3.concat(".Builder.setVideoStabilizationEnabled") : str3.concat(".Builder.setPreviewStabilizationEnabled");
                    } else if (iOrdinal2 == 3) {
                        strConcat = str3.concat(".Builder.setOutputFormat");
                    } else {
                        if (iOrdinal2 != 4) {
                            d21.g();
                            throw null;
                        }
                        strConcat = "Recorder.Builder.setQualitySelector";
                    }
                    sb.append(strConcat);
                    sb.append(" while using feature groups. If, for example, ");
                    int iOrdinal3 = iu4Var2.ordinal();
                    if (iOrdinal3 == 0) {
                        str = "HDR";
                    } else if (iOrdinal3 == 1) {
                        str = "60 FPS";
                    } else if (iOrdinal3 == 2) {
                        str = "stabilization";
                    } else if (iOrdinal3 == 3) {
                        str = "JPEG_R output format";
                    } else {
                        if (iOrdinal3 != 4) {
                            d21.g();
                            throw null;
                        }
                        str = "UHD recording quality";
                    }
                    sb.append(str);
                    sb.append(" is required, instead set ");
                    int iOrdinal4 = iu4Var2.ordinal();
                    if (iOrdinal4 == 0) {
                        str2 = "GroupableFeature.HDR_HLG10";
                    } else if (iOrdinal4 == 1) {
                        str2 = "GroupableFeature.FPS_60";
                    } else if (iOrdinal4 == 2) {
                        str2 = "GroupableFeature.PREVIEW_STABILIZATION";
                    } else if (iOrdinal4 == 3) {
                        str2 = "GroupableFeature.IMAGE_ULTRA_HDR";
                    } else {
                        if (iOrdinal4 != 4) {
                            d21.g();
                            throw null;
                        }
                        str2 = "GroupableFeatures.UHD_RECORDING";
                    }
                    in3.m(ig0.l(sb, str2, " as either a required or preferred feature."));
                    throw null;
                }
            }
        }
        this.b = true;
    }

    public void a() {
        int i;
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = (MainActivity) this.c;
        Resources.Theme theme = mainActivity.getTheme();
        if (theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true)) {
            this.d = Integer.valueOf(typedValue.resourceId);
            this.e = Integer.valueOf(typedValue.data);
        }
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            this.f = hyc.e(mainActivity, typedValue.resourceId);
        }
        if (theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true)) {
            this.b = typedValue.resourceId == R.dimen.splashscreen_icon_size_with_background;
        }
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        mainActivity.setTheme(i);
    }

    public void b(ig6 ig6Var) {
        v7 v7Var = (v7) this.h;
        if (v7Var == null || ig6Var != ((ig6) this.i) || v7Var.b()) {
            this.i = ig6Var;
            v7Var = new v7((ou) this.c, mne.h((mlb) this.d, ig6Var), (List) this.g, (jz3) this.e, (k25) this.f);
        }
        this.h = v7Var;
    }

    public FileInputStream c(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((yu8) this.d).a();
            return null;
        }
    }

    public void d(int i, Serializable serializable) {
        ((Executor) this.c).execute(new ms0(i, this, serializable, 4));
    }

    public void e(m65 m65Var) {
        this.g = m65Var;
        View viewFindViewById = ((MainActivity) this.c).findViewById(android.R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new h52(this, viewFindViewById, 1));
    }

    public void f(m65 m65Var) {
        float dimension;
        this.h = m65Var;
        MainActivity mainActivity = (MainActivity) this.c;
        cv5 cv5Var = new cv5(mainActivity);
        Integer num = (Integer) this.d;
        Integer num2 = (Integer) this.e;
        ViewGroup viewGroupI = ((kr9) cv5Var.b).I();
        if (num != null && num.intValue() != 0) {
            viewGroupI.setBackgroundResource(num.intValue());
        } else if (num2 != null) {
            viewGroupI.setBackgroundColor(num2.intValue());
        } else {
            viewGroupI.setBackground(mainActivity.getWindow().getDecorView().getBackground());
        }
        Drawable drawable = (Drawable) this.f;
        if (drawable != null) {
            ImageView imageView = (ImageView) viewGroupI.findViewById(R.id.splashscreen_icon_view);
            if (this.b) {
                Drawable drawableE = hyc.e(imageView.getContext(), R.drawable.icon_background);
                dimension = imageView.getResources().getDimension(R.dimen.splashscreen_icon_size_with_background) * 0.6666667f;
                if (drawableE != null) {
                    imageView.setBackground(new gb7(drawableE, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(R.dimen.splashscreen_icon_size_no_background) * 0.6666667f;
            }
            imageView.setImageDrawable(new gb7(drawable, dimension));
        }
        viewGroupI.addOnLayoutChangeListener(new oxa(this, cv5Var));
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("SessionConfig@");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" {useCases=");
                sb.append((List) this.g);
                sb.append(", frameRateRange=");
                sb.append((Range) this.d);
                sb.append(", requiredFeatureGroup=");
                sb.append((Set) this.e);
                sb.append(", preferredFeatureGroup=");
                sb.append((List) this.f);
                sb.append(", effects=");
                return mg1.k(sb, (List) this.c, ", viewPort=null}");
            default:
                return super.toString();
        }
    }

    public k04(AssetManager assetManager, Executor executor, yu8 yu8Var, String str, File file) {
        byte[] bArr;
        this.a = 0;
        this.b = false;
        this.c = executor;
        this.d = yu8Var;
        this.h = str;
        this.g = file;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            bArr = vre.a;
        } else {
            bArr = (i == 29 || i == 30) ? vre.b : null;
        }
        this.e = bArr;
    }

    public k04(ou ouVar, mlb mlbVar, boolean z, jz3 jz3Var, k25 k25Var, List list) {
        this.a = 3;
        this.c = ouVar;
        this.d = mlbVar;
        this.b = z;
        this.e = jz3Var;
        this.f = k25Var;
        this.g = list;
    }

    public k04(MainActivity mainActivity) {
        this.a = 2;
        this.c = mainActivity;
        this.g = new zq9(7);
    }
}
