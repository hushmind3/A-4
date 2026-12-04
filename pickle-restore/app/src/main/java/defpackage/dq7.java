package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface dq7 extends androidx.compose.runtime.MutableState<Object>, r0b {
    @Override // defpackage.r0b
    default Object getValue() {
        return Integer.valueOf(((era) this).k());
    }

    @Override // defpackage.lr7
    default void setValue(Object obj) {
        ((era) this).m(((Number) obj).intValue());
    }
}
