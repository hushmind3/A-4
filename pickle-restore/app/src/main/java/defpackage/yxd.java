package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class yxd extends InputStream implements gjd {
    public ecd a;
    public final zcd b;
    public ByteArrayInputStream c;

    public yxd(ecd ecdVar, zcd zcdVar) {
        this.a = ecdVar;
        this.b = zcdVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        ecd ecdVar = this.a;
        if (ecdVar != null) {
            return ((ddd) ecdVar).b(null);
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        ecd ecdVar = this.a;
        if (ecdVar != null) {
            int iB = ((ddd) ecdVar).b(null);
            if (iB == 0) {
                this.a = null;
                this.c = null;
                return -1;
            }
            if (i2 >= iB) {
                pcd pcdVar = new pcd(bArr, i, iB);
                ((ddd) this.a).l(pcdVar);
                pcdVar.c0();
                this.a = null;
                this.c = null;
                return iB;
            }
            this.c = new ByteArrayInputStream(this.a.a());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read() {
        ecd ecdVar = this.a;
        if (ecdVar != null) {
            this.c = new ByteArrayInputStream(ecdVar.a());
            this.a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }
}
