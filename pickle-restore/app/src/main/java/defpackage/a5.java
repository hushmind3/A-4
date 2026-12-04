package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.util.SparseIntArray;
import android.view.MenuItem;
import com.google.crypto.tink.shaded.protobuf.n;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import javax.crypto.AEADBadTagException;
import livekit.org.webrtc.VideoCodecInfo;
import livekit.org.webrtc.VideoDecoder;
import livekit.org.webrtc.VideoDecoderFactory;
import livekit.org.webrtc.a;
import livekit.org.webrtc.m;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a5 implements VideoDecoderFactory, xk7 {
    public Object a;
    public Object b;

    public a5(int i) {
        switch (i) {
            case 6:
                this.a = w5d.g(1);
                this.b = n.b();
                break;
            case 7:
                this.a = new SparseIntArray();
                this.b = new SparseIntArray();
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public static byte[] v(byte[] bArr, ByteBuffer byteBuffer) {
        int length = bArr.length % 16 == 0 ? bArr.length : (bArr.length + 16) - (bArr.length % 16);
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining % 16;
        int i2 = (i == 0 ? iRemaining : (iRemaining + 16) - i) + length;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i2 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.position(length);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(i2);
        byteBufferOrder.putLong(bArr.length);
        byteBufferOrder.putLong(iRemaining);
        return byteBufferOrder.array();
    }

    public abstract void B();

    public abstract int[] C(int i);

    public abstract void D();

    public void E() {
        d();
        IntentFilter intentFilterF = f();
        if (intentFilterF.countActions() == 0) {
            return;
        }
        xw xwVar = (xw) this.a;
        if (xwVar == null) {
            xwVar = new xw(this, 0);
            this.a = xwVar;
        }
        ((ax) this.b).y1.registerReceiver(xwVar, intentFilterF);
    }

    @Override // livekit.org.webrtc.VideoDecoderFactory
    public VideoDecoder createDecoder(VideoCodecInfo videoCodecInfo) {
        int iZ = x7b.z(videoCodecInfo.getName());
        MediaCodecInfo mediaCodecInfoJ = j(iZ);
        if (mediaCodecInfoJ == null) {
            return null;
        }
        return new a(new wn6(2), mediaCodecInfoJ.getName(), iZ, m.b(m.a, mediaCodecInfoJ.getCapabilitiesForType(x7b.d(iZ))).intValue(), (mg4) this.a);
    }

    public void d() {
        xw xwVar = (xw) this.a;
        if (xwVar != null) {
            try {
                ((ax) this.b).y1.unregisterReceiver(xwVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public void e() {
        jxa jxaVar = (jxa) this.a;
        rh1 rh1Var = (rh1) this.b;
        HashSet hashSet = jxaVar.e;
        if (hashSet.remove(rh1Var) && hashSet.isEmpty()) {
            jxaVar.b();
        }
    }

    public abstract IntentFilter f();

    public void g() {
        if (o80.b.decrementAndGet((o80) this.a) == 0) {
            ((yy2) this.b).S(new u88(new w88(2)));
            D();
        }
    }

    @Override // livekit.org.webrtc.VideoDecoderFactory
    public VideoCodecInfo[] getSupportedCodecs() {
        ArrayList arrayList = new ArrayList();
        int[] iArr = {1, 2, 3, 4, 5};
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i];
            MediaCodecInfo mediaCodecInfoJ = j(i2);
            if (mediaCodecInfoJ != null) {
                String strV = x7b.v(i2);
                if (i2 == 3) {
                    String name = mediaCodecInfoJ.getName();
                    if (name.startsWith("OMX.qcom.") || name.startsWith("OMX.Exynos.")) {
                        arrayList.add(new VideoCodecInfo(strV, m.a(i2, true), new ArrayList()));
                    }
                }
                arrayList.add(new VideoCodecInfo(strV, m.a(i2, false), new ArrayList()));
            }
        }
        return (VideoCodecInfo[]) arrayList.toArray(new VideoCodecInfo[arrayList.size()]);
    }

    public byte[] h(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (byteBuffer.remaining() < 16) {
            mn5.m("ciphertext too short");
            return null;
        }
        int iPosition = byteBuffer.position();
        byte[] bArr3 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr3);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        try {
            byte[] bArr4 = new byte[32];
            ((tr2) this.b).a(bArr, 0).get(bArr4);
            if (!MessageDigest.isEqual(e4f.a(bArr4, v(bArr2, byteBuffer)), bArr3)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            tr2 tr2Var = (tr2) this.a;
            tr2Var.getClass();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
            tr2Var.t(bArr, byteBufferAllocate, byteBuffer);
            return byteBufferAllocate.array();
        } catch (GeneralSecurityException e) {
            throw new AEADBadTagException(e.toString());
        }
    }

    public void i(ByteBuffer byteBuffer, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (byteBuffer.remaining() < bArr2.length + 16) {
            in3.n("Given ByteBuffer output is too small");
            return;
        }
        int iPosition = byteBuffer.position();
        tr2 tr2Var = (tr2) this.a;
        tr2Var.getClass();
        if (byteBuffer.remaining() < bArr2.length) {
            in3.n("Given ByteBuffer output is too small");
            return;
        }
        tr2Var.t(bArr, byteBuffer, ByteBuffer.wrap(bArr2));
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        if (bArr3 == null) {
            bArr3 = new byte[0];
        }
        ByteBuffer byteBufferA = ((tr2) this.b).a(bArr, 0);
        byte[] bArr4 = new byte[32];
        byteBufferA.get(bArr4);
        byte[] bArrA = e4f.a(bArr4, v(bArr3, byteBuffer));
        byteBuffer.limit(byteBuffer.limit() + 16);
        byteBuffer.put(bArrA);
    }

    public MediaCodecInfo j(int i) {
        boolean zO;
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                int length = supportedTypes.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        if (x7b.d(i).equals(supportedTypes[i2])) {
                            if (m.b(m.a, mediaCodecInfo.getCapabilitiesForType(x7b.d(i))) != null) {
                                zO = ((nq8) this.b).o(mediaCodecInfo);
                                break;
                            }
                            break;
                        }
                        i2++;
                    }
                    zO = false;
                    break;
                }
                if (zO) {
                    return mediaCodecInfo;
                }
            }
        }
        return null;
    }

    public abstract int[] k(int i);

    public abstract int l();

    public MenuItem m(MenuItem menuItem) {
        if (!(menuItem instanceof t7b)) {
            return menuItem;
        }
        t7b t7bVar = (t7b) menuItem;
        kma kmaVar = (kma) this.b;
        if (kmaVar == null) {
            kmaVar = new kma(0);
            this.b = kmaVar;
        }
        MenuItem menuItem2 = (MenuItem) kmaVar.get(t7bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        sg7 sg7Var = new sg7((Context) this.a, t7bVar);
        ((kma) this.b).put(t7bVar, sg7Var);
        return sg7Var;
    }

    public int[] n(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public int o(int i, int i2) {
        int iR = r(i);
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            int iR2 = r(i5);
            i3 += iR2;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = iR2;
            }
        }
        return i3 + iR > i2 ? i4 + 1 : i4;
    }

    public int p(int i, int i2) {
        int iR = r(i);
        if (iR == i2) {
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            int iR2 = r(i4);
            i3 += iR2;
            if (i3 == i2) {
                i3 = 0;
            } else if (i3 > i2) {
                i3 = iR2;
            }
        }
        if (iR + i3 <= i2) {
            return i3;
        }
        return 0;
    }

    @Override // defpackage.xk7
    public wk7 q(t10 t10Var) {
        Context context = (Context) this.a;
        Class cls = (Class) this.b;
        return new b19(context, t10Var.q(File.class, cls), t10Var.q(Uri.class, cls), cls);
    }

    public abstract int r(int i);

    public String s() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        x16.j("text");
        throw null;
    }

    public void t() {
        ((SparseIntArray) this.a).clear();
    }

    public boolean u() {
        return ((kn0) this.a).b && ((jn0) this.b).b;
    }

    public abstract tr2 w(byte[] bArr, int i);

    public abstract void y();

    public void A() {
    }

    public void x() {
    }

    public void z(in0 in0Var) {
    }

    public a5(lgd lgdVar, kgd kgdVar) {
        q4f.l(lgdVar, "channel");
        this.a = lgdVar;
        this.b = kgdVar;
    }

    public a5(Context context) {
        this.a = context;
    }

    public a5(gze gzeVar) {
        this.a = new kn0(this, 0);
        this.b = new jn0(this, gzeVar);
    }

    public /* synthetic */ a5(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public a5(ax axVar) {
        this.b = axVar;
    }
}
