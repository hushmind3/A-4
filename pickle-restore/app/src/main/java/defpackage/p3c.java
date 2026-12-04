package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public interface p3c {
    boolean a();

    long b(iu iuVar, iu iuVar2, iu iuVar3);

    iu i(long j, iu iuVar, iu iuVar2, iu iuVar3);

    iu r(long j, iu iuVar, iu iuVar2, iu iuVar3);

    default iu t(iu iuVar, iu iuVar2, iu iuVar3) {
        return i(b(iuVar, iuVar2, iuVar3), iuVar, iuVar2, iuVar3);
    }
}
