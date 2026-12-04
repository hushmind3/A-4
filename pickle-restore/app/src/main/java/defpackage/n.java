package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends l {
    public final byte[] c;

    public n(m mVar, byte[] bArr) {
        super((Object) mVar, true);
        if (bArr.length == mVar.c) {
            this.c = o2d.d(bArr);
        } else {
            in3.n("'keyData' has invalid length");
            throw null;
        }
    }
}
