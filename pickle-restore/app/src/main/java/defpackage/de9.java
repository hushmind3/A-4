package defpackage;

import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class de9 {
    public final String a;
    public final byte[] b;
    public EnumMap c;

    public de9(byte[] bArr, String str) {
        System.currentTimeMillis();
        this.a = str;
        this.b = bArr;
        this.c = null;
    }

    public final void a(ke9 ke9Var, Object obj) {
        EnumMap enumMap = this.c;
        if (enumMap == null) {
            enumMap = new EnumMap(ke9.class);
            this.c = enumMap;
        }
        enumMap.put(ke9Var, obj);
    }

    public final String toString() {
        return this.a;
    }
}
