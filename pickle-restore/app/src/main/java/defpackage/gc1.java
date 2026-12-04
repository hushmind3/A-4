package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface gc1 extends e59 {
    public static final gh0 j = new gh0("camerax.core.camera.useCaseConfigFactory", h0c.class, null);
    public static final gh0 k = new gh0("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final gh0 l = new gh0("camerax.core.camera.SessionProcessor", hha.class, null);
    public static final gh0 m = new gh0("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final gh0 n = new gh0("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void y() {
        if (a(l, null) == null) {
            return;
        }
        aw7.a();
    }
}
