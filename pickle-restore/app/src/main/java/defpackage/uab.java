package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class uab implements jcb {
    public final String a;

    public uab(String str) {
        this.a = str;
    }

    @Override // defpackage.jcb
    public final String a() {
        return "create_scheduled_action";
    }

    @Override // defpackage.jcb
    public final Map b() {
        Map mapSingletonMap = Collections.singletonMap("name", new u96(this.a));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uab) && this.a.equals(((uab) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return by8.m("CreateScheduledAction(name=", this.a, ")");
    }
}
