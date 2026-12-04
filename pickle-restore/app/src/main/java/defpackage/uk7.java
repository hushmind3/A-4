package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.nio.ByteBuffer;
import java.util.concurrent.Executors;
import java.io.IOException;
import okhttp3.ResponseBody;
import kotlin.jvm.functions.Function1;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Locale;
import android.webkit.MimeTypeMap;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import android.graphics.Bitmap;
import java.io.File;
import java.util.HashMap;

// 
// Decompiled by Procyon v0.6.0
// 

public final class uk7 implements jd3, kx0, wrb, xk7, me3, j18, iv3, z64, ny8, pb5, sd9
{
    public static final zq9 A1;
    public static final o1c B1;
    public static final uk7 C1;
    public static final uk7 X;
    public static final uk7 Y;
    public static volatile pi8 Z;
    public static final uk7 b;
    public static final uk7 c;
    public static final uk7 d;
    public static final uk7 e;
    public static final uk7 f;
    public static final uk7 g;
    public static final uk7 y1;
    public static final zq9 z1;
    public final int a;
    
    public uk7(final int n) {
        this.a = 14;
        final HashMap hashMap = new HashMap();
        final int n2 = n - 2;
        final int a = w8e.a(n2);
        final int j = mre.j(-n);
        for (int i = 1; i < a; ++i) {
            final int n3 = 1 << i - 1;
            if (n3 >= 64 && !hashMap.containsKey(n3)) {
                hashMap.put(n3, o(n, j, n3));
            }
            final int n4 = 1 << i;
            if ((n2 & n4) != 0x0) {
                final int n5 = n4 - 1 & n2;
                if (n5 >= 64 && !hashMap.containsKey(n5)) {
                    hashMap.put(n5, o(n, j, n5));
                }
            }
        }
    }
    
    public static void l(final File file, final x80 x80) {
        byte[] array = null;
        try {
            hw4.k(file);
        }
        finally {
            final Throwable t;
            array = (byte[])(Object)new ce9(t);
        }
        byte[] array2 = array;
        if (array instanceof ce9) {
            array2 = null;
        }
        final byte[] array3 = array2;
        if (array3 == null) {
            return;
        }
        final String name = file.getName();
        name.getClass();
        x80.a(array3, name, p(file), null, false);
    }
    
    public static ByteArrayInputStream n(final String s) {
        if (!s.startsWith("data:image")) {
            in3.n("Not a valid image data URL.");
            return null;
        }
        final int index = s.indexOf(44);
        if (index == -1) {
            in3.n("Missing comma in data URL.");
            return null;
        }
        if (s.substring(0, index).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(s.substring(index + 1), 0));
        }
        in3.n("Not a base64 image data URL.");
        return null;
    }
    
    public static int o(final int n, final int n2, int i) {
        int n3 = 1;
        while (i >= 32) {
            n3 = (int)((0xFFFFFFFFL & (long)(n2 * n3)) * n + n3 >>> 32);
            i -= 32;
        }
        if (i > 0) {
            return (int)((0xFFFFFFFFL & (long)(n2 * n3 & -1 >>> -i)) * n + n3 >>> i);
        }
        return n3;
    }
    
    public static String p(final File file) {
        final MimeTypeMap singleton = MimeTypeMap.getSingleton();
        final Set j = pa2.j;
        final String name = file.getName();
        name.getClass();
        final String lowerCase = ome.e(name).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String mimeTypeFromExtension;
        if ((mimeTypeFromExtension = singleton.getMimeTypeFromExtension(lowerCase)) == null) {
            mimeTypeFromExtension = "application/octet-stream";
        }
        return mimeTypeFromExtension;
    }
    
    public static j56 s(final r46 r46) {
        r46.getClass();
        return new j56(null, null, 0.0f, null, null, 0.0f, 0.0f, 0.0f, 0.0f, r46, 3071);
    }
    
    @Override
    public List a(final String pathname) {
        final File[] listFiles = new File(pathname).listFiles();
        if (listFiles != null) {
            final ArrayList list = new ArrayList();
            final int length = listFiles.length;
            final int n = 0;
            for (final File e : listFiles) {
                if (e.isFile()) {
                    list.add(e);
                }
            }
            final ArrayList list2 = new ArrayList<String>(at2.e(list, 10));
            final int size = list.size();
            int j = n;
            while (j < size) {
                final Object value = list.get(j);
                ++j;
                list2.add(((File)value).getName());
            }
            return zs2.e0(list2);
        }
        return vj4.a;
    }
    
    @Override
    public Object apply(final Object o) {
        return o;
    }
    
    @Override
    public List c(final String pathname) {
        final File file = new File(pathname);
        if (!file.isDirectory()) {
            return vj4.a;
        }
        return oca.l(new ft2(new zdb(new mw4(new ew4(0, file, fw4.a), true, new tw3(2)), new ox3(file, 0), 1), 4));
    }
    
    @Override
    public Object d(final Object o) {
        ((ResponseBody)o).close();
        return null;
    }
    
    @Override
    public void e() {
    }
    
    @Override
    public byte[] f(final String pathname) {
        pathname.getClass();
        final File file = new File(pathname);
        if (!file.isFile()) {
            return null;
        }
        try {
            return hw4.k(file);
        }
        catch (final IOException ex) {
            return null;
        }
    }
    
    @Override
    public boolean g(final String pathname) {
        return new File(pathname).exists();
    }
    
    @Override
    public Object get() {
        return new rj5(Executors.newSingleThreadExecutor(), 3);
    }
    
    @Override
    public dd9 i(final dd9 dd9, final g78 g78) {
        final ByteBuffer readOnlyBuffer = ((cb5)((wa5)dd9.get()).a.b).a.d.asReadOnlyBuffer();
        final AtomicReference a = p31.a;
        u2c u2c;
        if (!readOnlyBuffer.isReadOnly() && readOnlyBuffer.hasArray()) {
            u2c = new u2c(readOnlyBuffer.array(), readOnlyBuffer.arrayOffset(), readOnlyBuffer.limit());
        }
        else {
            u2c = null;
        }
        byte[] array;
        if (u2c != null && u2c.b == 0 && u2c.c == u2c.a.length) {
            array = readOnlyBuffer.array();
        }
        else {
            final ByteBuffer readOnlyBuffer2 = readOnlyBuffer.asReadOnlyBuffer();
            array = new byte[readOnlyBuffer2.limit()];
            final ByteBuffer byteBuffer = (ByteBuffer)readOnlyBuffer2.position(0);
            readOnlyBuffer2.get(array);
        }
        return new bt(array);
    }
    
    @Override
    public long j(final t9a t9a, final int n) {
        final String b = t9a.f.a.a.b;
        return wme.a(bge.e(n, b), bge.d(n, b));
    }
    
    public Object m(File a, x80 b, final mc3 mc3) {
        mc3 mc4 = null;
        Label_0054: {
            if (mc3 instanceof ss5) {
                mc4 = mc3;
                final int e = ((ss5)mc4).e;
                if ((e & Integer.MIN_VALUE) != 0x0) {
                    ((ss5)mc4).e = e + Integer.MIN_VALUE;
                    break Label_0054;
                }
            }
            mc4 = new ss5(this, mc3);
        }
        Object o = ((ss5)mc4).c;
        final int e2 = ((ss5)mc4).e;
        final ds5 ds5 = null;
        File file = null;
        Label_0707: {
            Label_0484: {
                Label_0156: {
                    x80 b2 = null;
                    Label_0110: {
                        if (e2 == 0) {
                            ac5.d(o);
                            a.getClass();
                            final String p3 = p(a);
                            rs5 rs5;
                            if (k4b.y(p3, "image/", false)) {
                                rs5 = rs5.a;
                            }
                            else if (k4b.y(p3, "video/", false)) {
                                rs5 = rs5.b;
                            }
                            else {
                                rs5 = rs5.c;
                            }
                            final int ordinal = rs5.ordinal();
                            final af3 a2 = af3.a;
                            if (ordinal != 0) {
                                if (ordinal != 1) {
                                    if (ordinal != 2) {
                                        d21.g();
                                        return null;
                                    }
                                    final as3 a3 = j54.a;
                                    final tq1 tq1 = new tq1(a, null, 2);
                                    ((ss5)mc4).a = a;
                                    ((ss5)mc4).b = b;
                                    ((ss5)mc4).e = 3;
                                    final Object o2 = o = qce.g(a3, tq1, mc4);
                                    b2 = b;
                                    if (o2 != a2) {
                                        break Label_0110;
                                    }
                                }
                                else {
                                    final Set j = pa2.j;
                                    final String name = a.getName();
                                    name.getClass();
                                    final String lowerCase = ome.e(name).toLowerCase(Locale.ROOT);
                                    lowerCase.getClass();
                                    String s;
                                    if (!lowerCase.equals("mp4") && !lowerCase.equals("m4v")) {
                                        s = "video/quicktime";
                                    }
                                    else {
                                        s = "video/mp4";
                                    }
                                    final as3 a4 = j54.a;
                                    final aw3 aw3 = new aw3(a, s, null, 5);
                                    ((ss5)mc4).a = a;
                                    ((ss5)mc4).b = b;
                                    ((ss5)mc4).e = 2;
                                    if ((o = qce.g(a4, aw3, mc4)) != a2) {
                                        break Label_0484;
                                    }
                                }
                            }
                            else {
                                final String name2 = a.getName();
                                name2.getClass();
                                final String name3 = a.getName();
                                name3.getClass();
                                final String j2 = d4b.j0('.', name2, name3);
                                final boolean m = b.m;
                                final as3 a5 = j54.a;
                                final uf2 uf2 = new uf2(a, j2, m, null, 3);
                                ((ss5)mc4).a = a;
                                ((ss5)mc4).b = b;
                                ((ss5)mc4).e = 1;
                                o = qce.g(a5, uf2, mc4);
                                if (o != a2) {
                                    break Label_0156;
                                }
                            }
                            return a2;
                        }
                        if (e2 == 1) {
                            b = ((ss5)mc4).b;
                            a = ((ss5)mc4).a;
                            ac5.d(o);
                            break Label_0156;
                        }
                        if (e2 == 2) {
                            b = ((ss5)mc4).b;
                            a = ((ss5)mc4).a;
                            ac5.d(o);
                            break Label_0484;
                        }
                        if (e2 != 3) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        b2 = ((ss5)mc4).b;
                        a = ((ss5)mc4).a;
                        ac5.d(o);
                    }
                    final byte[] array = (byte[])o;
                    if (!xce.l(mc4.getContext())) {
                        return Boolean.FALSE;
                    }
                    file = a;
                    if (array != null) {
                        final String name4 = a.getName();
                        name4.getClass();
                        b2.a(array, name4, p(a), null, false);
                        file = a;
                    }
                    break Label_0707;
                }
                Object a6 = ((ee9)o).a;
                if (!xce.l(mc4.getContext())) {
                    return Boolean.FALSE;
                }
                if (a6 instanceof ce9) {
                    a6 = ds5;
                }
                final ds5 ds6 = (ds5)a6;
                if (ds6 != null) {
                    b.a(ds6.a, ds6.b, ds6.d, ds6.c, false);
                    file = a;
                    break Label_0707;
                }
                l(a, b);
                file = a;
                break Label_0707;
            }
            final es5 es5 = (es5)o;
            if (!xce.l(mc4.getContext())) {
                return Boolean.FALSE;
            }
            if (es5 != null) {
                b.b(es5);
                file = a;
            }
            else {
                l(a, b);
                file = a;
            }
        }
        a = file.getParentFile();
        if (a != null) {
            hw4.h(a);
        }
        return Boolean.TRUE;
    }
    
    @Override
    public wk7 q(final t10 t10) {
        return new lxb(1);
    }
    
    @Override
    public void r(final ut0 ut0, final Bitmap bitmap) {
    }
    
    @Override
    public Object t() {
        return new bq6(true);
    }
    
    @Override
    public String toString() {
        switch (this.a) {
            default: {
                return super.toString();
            }
            case 19: {
                return "CompositionErrorContext";
            }
        }
    }
}
