package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class nd2 {
    public final List a;
    public final int b;
    public final HashMap c;
    public final UUID d;

    public nd2(List list, int i, HashMap map) {
        this.a = list;
        this.b = i;
        this.c = map;
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.d = uuidRandomUUID;
    }

    public final db2 a(int i) {
        return (db2) this.c.get(((os1) this.a.get(i)).a.a);
    }
}
