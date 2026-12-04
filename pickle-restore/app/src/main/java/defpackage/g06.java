package defpackage;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.inputmethod.BaseInputConnection;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import kotlinx.serialization.descriptors.SerialDescriptor;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketWriter;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g06 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g06(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.b75
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException, IOException {
        int iR;
        vb8 vb8Var;
        vb8 vb8Var2;
        int i = this.a;
        int i2 = 0;
        kxb kxbVar = kxb.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((rw7) obj).b.c(a16.b);
                return kxbVar;
            case 1:
                return Integer.valueOf(((era) ((dq7) ((fw9) obj).c.c)).k());
            case 2:
                ((o15) ((k15) obj)).b(true);
                return kxbVar;
            case 3:
                sj6 sj6Var = ((vj6) obj).j;
                if (sj6Var != null) {
                    b3f.b(sj6Var);
                }
                return kxbVar;
            case 4:
                return new BaseInputConnection(((lm6) obj).a, false);
            case 5:
                return ((fc9) ((l37) obj).g.getValue()).b;
            case 6:
                ((ls1) obj).b(false);
                return kxbVar;
            case 7:
                ((ak7) obj).e.invoke();
                return kxbVar;
            case 8:
                return (n59) ((r59) obj).a.e.getValue();
            case 9:
                return new c38((e38) obj);
            case 10:
                return new c74(xoe.d(24.0f, 16.0f, ((bib) obj).invoke()));
            case 11:
                ue1 ue1Var = ((vj8) obj).a;
                ba1 ba1Var = new ba1();
                String str = ue1Var.a.b;
                return ba1Var;
            case 12:
                rp8 rp8Var = (rp8) obj;
                return new zb3(z7e.f("kotlinx.serialization.Polymorphic", qp8.e, new SerialDescriptor[0], new im7(rp8Var, 10)), rp8Var.a);
            case 13:
                return Boolean.valueOf(((Number) ((tr8) obj).a.e()).floatValue() < 1.0f);
            case 14:
                xv8 xv8Var = (xv8) obj;
                cra craVar = xv8Var.g;
                if (craVar.k() <= 0.0f) {
                    return null;
                }
                long jB = xv8Var.b();
                long j = xv8Var.d;
                float fK = craVar.k();
                float f = xv8Var.b;
                float fIntBitsToFloat = (Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (jB >> 32))) / fK;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (jB & 4294967295L))) / fK;
                float f2 = f / fK;
                return new RectF(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat + f2, f2 + fIntBitsToFloat2);
            case 15:
                return Float.valueOf(((ez4) obj).invoke() < 1.0f ? 0.3f : 1.0f);
            case 16:
                List list = RealWebSocket.M1;
                ((RealWebSocket) obj).cancel();
                return kxbVar;
            case 17:
                List list2 = RealWebSocket.M1;
                _UtilCommonKt.b((WebSocketWriter) obj);
                return kxbVar;
            case 18:
                ld9 ld9Var = (ld9) obj;
                ClassLoader classLoader = ld9Var.c;
                xv4 xv4Var = ld9Var.d;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list3 = Collections.list(resources);
                list3.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list3.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = list3.get(i3);
                    i3++;
                    URL url = (URL) obj2;
                    url.getClass();
                    if (x16.d(url.getProtocol(), "file")) {
                        String str2 = ne8.b;
                        String string = new File(url.toURI()).toString();
                        string.getClass();
                        vb8Var2 = new vb8(xv4Var, tb6.b(string));
                    } else {
                        vb8Var2 = null;
                    }
                    if (vb8Var2 != null) {
                        arrayList.add(vb8Var2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list4 = Collections.list(resources2);
                list4.getClass();
                ArrayList arrayList2 = new ArrayList();
                int size2 = list4.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = list4.get(i4);
                    i4++;
                    URL url2 = (URL) obj3;
                    url2.getClass();
                    String string2 = url2.toString();
                    string2.getClass();
                    if (k4b.y(string2, "jar:file:", false) && (iR = d4b.R(6, string2, "!")) != -1) {
                        String str3 = ne8.b;
                        String string3 = new File(URI.create(string2.substring(4, iR))).toString();
                        string3.getClass();
                        vb8Var = new vb8(i0f.g(tb6.b(string3), xv4Var, new kl8(9)), ld9.f);
                    } else {
                        vb8Var = null;
                    }
                    if (vb8Var != null) {
                        arrayList2.add(vb8Var);
                    }
                }
                return zs2.X(arrayList, arrayList2);
            case 19:
                bk9.f((mr7) obj, bk9.o);
                return kxbVar;
            case 20:
                ((v20) obj).q(q65.a);
                return kxbVar;
            case 21:
                ClassLoader classLoader2 = ((qa3) obj).a;
                Class<?> clsLoadClass = classLoader2.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                clsLoadClass.getClass();
                Method declaredMethod = clsLoadClass.getDeclaredMethod("getWindowExtensions", null);
                Class<?> clsLoadClass2 = classLoader2.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass2.getClass();
                declaredMethod.getClass();
                return Boolean.valueOf(declaredMethod.getReturnType().equals(clsLoadClass2) && Modifier.isPublic(declaredMethod.getModifiers()));
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                tr9 tr9Var = (tr9) obj;
                rs9 rs9Var = tr9Var.a;
                Object obj4 = tr9Var.d;
                if (obj4 != null) {
                    return rs9Var.b(tr9Var, obj4);
                }
                in3.n("Value should be initialized");
                return null;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ms9 ms9Var = ((as9) obj).c;
                if (ms9Var == null) {
                    return null;
                }
                Bundle bundleB = kde.b((vb8[]) Arrays.copyOf(new vb8[0], 0));
                ms9Var.b(bundleB);
                if (bundleB.isEmpty()) {
                    return null;
                }
                return bundleB;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return vxe.f((q8c) obj);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                os9 os9Var = (os9) obj;
                os9Var.getLifecycle().a(new p69(os9Var, i2));
                return kxbVar;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                rv9 rv9Var = ((uv9) obj).d;
                if (rv9Var != null) {
                    return (s66) rv9Var.invoke();
                }
                return null;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((wv9) obj).e();
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((dl2) obj).c.c();
                return kxbVar;
            default:
                return (String) obj;
        }
    }
}
