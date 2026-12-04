package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class jl7 {
    public static final jl7 b = new jl7(Collections.unmodifiableMap(new HashMap()));
    public final Map a;

    public jl7(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jl7) {
            return this.a.equals(((jl7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
