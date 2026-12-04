package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends l {
    public final byte[] c;

    public o(m mVar, byte[] bArr) {
        super((Object) mVar, false);
        if (bArr.length == mVar.b) {
            this.c = o2d.d(bArr);
        } else {
            in3.n("'keyData' has invalid length");
            throw null;
        }
    }
}
