package defpackage;

import android.os.LocaleList;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class mk extends wf6 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ vk b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mk(vk vkVar, int i) {
        super(0);
        this.a = i;
        this.b = vkVar;
    }

    @Override // defpackage.b75
    public final Object invoke() {
        int actionMasked;
        int i = this.a;
        vk vkVar = this.b;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) ((jra) vkVar.H1).getValue();
                bool.getClass();
                return bool;
            case 1:
                LocaleList locales = vkVar.getConfiguration().getLocales();
                m17 m17Var = new m17(new n17(locales));
                if (locales.isEmpty()) {
                    m17Var = new m17(new n17(LocaleList.getDefault()));
                }
                int iC = m17Var.c();
                ArrayList arrayList = new ArrayList(iC);
                for (int i2 = 0; i2 < iC; i2++) {
                    Locale localeB = m17Var.b(i2);
                    localeB.getClass();
                    arrayList.add(new k17(localeB));
                }
                return new l17(arrayList);
            case 2:
                MotionEvent motionEvent = vkVar.K2;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    vkVar.L2 = SystemClock.uptimeMillis();
                    vkVar.post(vkVar.Q2);
                }
                return kxb.a;
            default:
                vkVar.get_viewTreeOwners();
                return null;
        }
    }
}
