package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ecd {
    protected transient int zza;

    public final byte[] a() {
        try {
            int iB = ((ddd) this).b(null);
            if (iB == 0) {
                return kdd.a;
            }
            byte[] bArr = new byte[iB];
            pcd pcdVar = new pcd(bArr, 0, iB);
            ((ddd) this).l(pcdVar);
            pcdVar.c0();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            xf6.o(sb, "Serializing ", name, " to a ", "byte array");
            sb.append(" threw an IOException (should never happen).");
            aw7.p(sb.toString(), e);
            return null;
        }
    }

    public abstract int b(eed eedVar);
}
