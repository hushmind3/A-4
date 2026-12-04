package defpackage;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import com.pickle.client.R;
import com.pickle.client.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class rxa extends k04 {
    public h52 j;
    public boolean k;
    public final qxa l;

    public rxa(MainActivity mainActivity) {
        super(mainActivity);
        this.k = true;
        this.l = new qxa(this, mainActivity);
    }

    @Override // defpackage.k04
    public final void a() {
        int i;
        MainActivity mainActivity = (MainActivity) this.c;
        Resources.Theme theme = mainActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) && (i = typedValue.resourceId) != 0) {
            mainActivity.setTheme(i);
        }
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.l);
        }
    }

    @Override // defpackage.k04
    public final void e(m65 m65Var) {
        this.g = m65Var;
        View viewFindViewById = ((MainActivity) this.c).findViewById(android.R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.j != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.j);
        }
        h52 h52Var = new h52(this, viewFindViewById, 2);
        this.j = h52Var;
        viewTreeObserver.addOnPreDrawListener(h52Var);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [pxa] */
    @Override // defpackage.k04
    public final void f(final m65 m65Var) {
        ((MainActivity) this.c).getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: pxa
            @Override // android.window.SplashScreen.OnExitAnimationListener
            public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                rxa rxaVar = this.a;
                MainActivity mainActivity = (MainActivity) rxaVar.c;
                m65 m65Var2 = m65Var;
                splashScreenView.getClass();
                if (Build.VERSION.SDK_INT < 33) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = mainActivity.getTheme();
                    Window window = mainActivity.getWindow();
                    if (theme.resolveAttribute(android.R.attr.statusBarColor, typedValue, true)) {
                        window.setStatusBarColor(typedValue.data);
                    }
                    if (theme.resolveAttribute(android.R.attr.navigationBarColor, typedValue, true)) {
                        window.setNavigationBarColor(typedValue.data);
                    }
                    if (theme.resolveAttribute(android.R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                        if (typedValue.data != 0) {
                            window.addFlags(Integer.MIN_VALUE);
                        } else {
                            window.clearFlags(Integer.MIN_VALUE);
                        }
                    }
                    View decorView = window.getDecorView();
                    decorView.getClass();
                    ViewGroup viewGroup = (ViewGroup) decorView;
                    rne.c(theme, viewGroup, typedValue);
                    viewGroup.setOnHierarchyChangeListener(null);
                    window.setDecorFitsSystemWindows(rxaVar.k);
                }
                cv5 cv5Var = new cv5(mainActivity);
                ((uxa) ((kr9) cv5Var.b)).d = splashScreenView;
                m65Var2.j(cv5Var);
            }
        });
    }
}
