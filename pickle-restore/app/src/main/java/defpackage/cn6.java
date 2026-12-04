package defpackage;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.g;
import androidx.fragment.app.j;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn6 {
    protected final nn6 mLifecycleFragment;

    public cn6(nn6 nn6Var) {
        this.mLifecycleFragment = nn6Var;
    }

    public static nn6 getFragment(bn6 bn6Var) {
        joc jocVar;
        yzd yzdVar;
        Activity activity = bn6Var.a;
        if (!(activity instanceof g)) {
            WeakHashMap weakHashMap = joc.b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (jocVar = (joc) weakReference.get()) != null) {
                return jocVar;
            }
            try {
                joc jocVar2 = (joc) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (jocVar2 == null || jocVar2.isRemoving()) {
                    jocVar2 = new joc();
                    activity.getFragmentManager().beginTransaction().add(jocVar2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(jocVar2));
                return jocVar2;
            } catch (ClassCastException e) {
                cp4.k("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        g gVar = (g) activity;
        WeakHashMap weakHashMap2 = yzd.l2;
        j supportFragmentManager = gVar.getSupportFragmentManager();
        WeakHashMap weakHashMap3 = yzd.l2;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(gVar);
        if (weakReference2 != null && (yzdVar = (yzd) weakReference2.get()) != null) {
            return yzdVar;
        }
        try {
            yzd yzdVar2 = (yzd) supportFragmentManager.C("SLifecycleFragmentImpl");
            if (yzdVar2 == null || yzdVar2.z1) {
                yzdVar2 = new yzd();
                sn0 sn0Var = new sn0(supportFragmentManager);
                sn0Var.f(0, yzdVar2, "SLifecycleFragmentImpl", 1);
                sn0Var.d(true);
            }
            weakHashMap3.put(gVar, new WeakReference(yzdVar2));
            return yzdVar2;
        } catch (ClassCastException e2) {
            cp4.k("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity activityC = this.mLifecycleFragment.c();
        p4f.h(activityC);
        return activityC;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static nn6 getFragment(Activity activity) {
        return getFragment(new bn6(activity));
    }

    public static nn6 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
