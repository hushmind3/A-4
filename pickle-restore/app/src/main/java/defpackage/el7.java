package defpackage;

import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface el7 extends Modifier {
    @Override // androidx.compose.ui.Modifier
    default boolean a(Function1 function1) {
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    @Override // androidx.compose.ui.Modifier
    default Object c(Object obj, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var) {
        return q75Var.invoke(obj, this);
    }
}
