package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public abstract l a(Object obj);

    public final boolean b(Object obj, c cVar) throws InvalidProtocolBufferException {
        b bVar = cVar.a;
        int i = cVar.b;
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            cVar.z(0);
            ((l) obj).d(i2 << 3, Long.valueOf(bVar.T()));
            return true;
        }
        if (i3 == 1) {
            cVar.z(1);
            ((l) obj).d((i2 << 3) | 1, Long.valueOf(bVar.R()));
            return true;
        }
        if (i3 == 2) {
            ((l) obj).d((i2 << 3) | 2, cVar.f());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            cVar.z(5);
            ((l) obj).d(5 | (i2 << 3), Integer.valueOf(bVar.Q()));
            return true;
        }
        l lVarC = l.c();
        int i4 = i2 << 3;
        int i5 = i4 | 4;
        while (cVar.a() != Integer.MAX_VALUE && b(lVarC, cVar)) {
        }
        if (i5 != cVar.b) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
        lVarC.e = false;
        ((l) obj).d(i4 | 3, lVarC);
        return true;
    }
}
