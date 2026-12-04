package com.google.protobuf;

import defpackage.tt9;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    protected int memoizedHashCode;

    public abstract int a(tt9 tt9Var);

    public final byte[] b() {
        try {
            int iA = ((e) this).a(null);
            byte[] bArr = new byte[iA];
            d dVar = new d(bArr, iA);
            c(dVar);
            if (iA - dVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void c(d dVar);
}
