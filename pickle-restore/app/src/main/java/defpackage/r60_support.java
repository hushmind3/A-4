package defpackage;

import android.view.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/**
 * Java bridge for the assistant session content.
 *
 * ComposeView.setContent receives the JVM Function2<Composer, Integer, Unit>
 * directly, so the original i4d composable can be called with the same
 * composer and changed flags that the Compose compiler would pass from Kotlin.
 */
public final class r60_support {
    public static void setContent(ComposeView view, pda pdaVar, MutableState<?> state) {
        view.setContent(new Function2<Composer, Integer, Unit>() {
            @Override
            public Unit invoke(Composer composer, Integer changed) {
                Object value = state.getValue();
                i4d.a(pdaVar, (WindowInsets) value, composer, changed.intValue());
                return Unit.INSTANCE;
            }
        });
    }
}
