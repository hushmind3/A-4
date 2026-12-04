package defpackage;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qk extends wf6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vk b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(vk vkVar, int i) {
        super(1);
        this.a = i;
        this.b = vkVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        vk vkVar = this.b;
        switch (i) {
            case 0:
                ((o15) vkVar.getFocusOwner()).i(((a15) obj).a, false);
                return kxbVar;
            case 1:
                kotlin.jvm.functions.Function0<Object> b75Var = (kotlin.jvm.functions.Function0<Object>) obj;
                vkVar.getUncaughtExceptionHandler$ui();
                Handler handler = vkVar.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    b75Var.invoke();
                } else {
                    Handler handler2 = vkVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new gk(1, b75Var));
                    }
                }
                return kxbVar;
            default:
                return new oo(vkVar, vkVar.getTextInputService(), (kotlinx.coroutines.CoroutineScope) obj);
        }
    }
}
