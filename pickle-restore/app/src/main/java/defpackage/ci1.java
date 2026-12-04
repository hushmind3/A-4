package defpackage;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ci1 {
    public static final gh0 f = new gh0("camerax.core.captureConfig.rotation", Integer.TYPE, null);
    public static final gh0 g = new gh0("camerax.core.captureConfig.jpegQuality", Integer.class, null);
    public static final gh0 h = new gh0("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);
    public final ArrayList a;
    public final j78 b;
    public final int c;
    public final List d;
    public final tdb e;

    public ci1(ArrayList arrayList, j78 j78Var, int i, ArrayList arrayList2, tdb tdbVar) {
        this.a = arrayList;
        this.b = j78Var;
        this.c = i;
        this.d = Collections.unmodifiableList(arrayList2);
        this.e = tdbVar;
    }

    public final Range a() {
        Range range = (Range) this.b.a(h, cj0.h);
        Objects.requireNonNull(range);
        return range;
    }
}
