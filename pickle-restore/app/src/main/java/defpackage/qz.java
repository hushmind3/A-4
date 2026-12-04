package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextPaint;
import com.pickle.client.protocol.account.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function3;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class qz extends h9b implements Function3 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qz(Object obj, kotlin.coroutines.Continuation<?> lc3Var, int i) {
        super(3, lc3Var);
        this.a = i;
        this.e = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        switch (i) {
            case 0:
                qz qzVar = new qz((a) this.e, (kotlin.coroutines.Continuation<?>) obj3, 0);
                qzVar.c = (String) obj;
                qzVar.d = (String) obj2;
                return qzVar.invokeSuspend(kxbVar);
            case 1:
                qz qzVar2 = new qz((o10) this.e, (kotlin.coroutines.Continuation<?>) obj3, 1);
                qzVar2.c = (String) obj;
                qzVar2.d = (String) obj2;
                return qzVar2.invokeSuspend(kxbVar);
            case 2:
                qz qzVar3 = new qz((q7) this.e, (kotlin.coroutines.Continuation<?>) obj3, 2);
                qzVar3.c = (y10) obj;
                qzVar3.d = (z10) obj2;
                return qzVar3.invokeSuspend(kxbVar);
            case 3:
                qz qzVar4 = new qz((String) this.c, (kotlin.coroutines.Continuation<?>) obj3);
                qzVar4.d = (mz4) obj;
                qzVar4.e = (Object[]) obj2;
                return qzVar4.invokeSuspend(kxbVar);
            case 4:
                qz qzVar5 = new qz((s8) this.e, (kotlin.coroutines.Continuation<?>) obj3, 4);
                qzVar5.c = (mz4) obj;
                qzVar5.d = obj2;
                return qzVar5.invokeSuspend(kxbVar);
            case 5:
                qz qzVar6 = new qz((y87) this.e, (kotlin.coroutines.Continuation<?>) obj3, 5);
                qzVar6.c = (aia) obj;
                qzVar6.d = (Map) obj2;
                return qzVar6.invokeSuspend(kxbVar);
            case 6:
                qz qzVar7 = new qz((y87) this.e, (kotlin.coroutines.Continuation<?>) obj3, 6);
                qzVar7.d = (aia) obj;
                return qzVar7.invokeSuspend(kxbVar);
            default:
                qz qzVar8 = new qz((p87) this.e, (kotlin.coroutines.Continuation<?>) obj3, 7);
                qzVar8.c = (String) obj;
                qzVar8.d = (String) obj2;
                return qzVar8.invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x04c7, code lost:
    
        if (r0.equals("") == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0564, code lost:
    
        if (defpackage.gd5.g(r2, (defpackage.jz4) r3, r25) == r0) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0555, code lost:
    
        if (r3 == r0) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0110, code lost:
    
        if (r0 == r8) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00b5, code lost:
    
        if (r5 == r8) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0516  */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        Object obj2;
        mz4 mz4Var;
        Object invoke;
        Object f;
        String str2;
        Uri uri;
        Object ce9Var;
        boolean z;
        Object ce9Var2;
        vb8 vb8Var;
        Object ce9Var3;
        String str3;
        String str4;
        Bitmap createBitmap;
        zx5 n;
        o10 o10Var;
        Object u;
        Object ce9Var4;
        Object e;
        zx5 zx5Var;
        Object L;
        kotlin.coroutines.Continuation<?> lc3Var = null;
        switch (this.a) {
            case 0:
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                af3 af3Var = af3.a;
                int i = this.b;
                if (i == 0) {
                    ac5.d(obj);
                    List list = a.f;
                    str6.getClass();
                    if (!pha.l0.e(str6)) {
                        a aVar = (a) this.e;
                        this.c = null;
                        this.d = null;
                        this.b = 1;
                        if (aVar.m(str5, str6, this) == af3Var) {
                            return af3Var;
                        }
                    }
                } else {
                    if (i != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 1:
                String str7 = (String) this.c;
                String str8 = (String) this.d;
                af3 af3Var2 = af3.a;
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                tz9 tz9Var = ((o10) this.e).O;
                this.c = null;
                this.d = null;
                this.b = 1;
                Object k = tz9Var.k(str7, str8, this);
                return k == af3Var2 ? af3Var2 : k;
            case 2:
                y10 y10Var = (y10) this.c;
                z10 z10Var = (z10) this.d;
                af3 af3Var3 = af3.a;
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        ac5.d(obj);
                        return obj;
                    }
                    in3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ac5.d(obj);
                q7 q7Var = (q7) this.e;
                this.c = null;
                this.d = null;
                this.b = 1;
                Object s = q7Var.s(y10Var, z10Var, this);
                return s == af3Var3 ? af3Var3 : s;
            case 3:
                mz4 mz4Var2 = (mz4) this.d;
                Object[] objArr = (Object[]) this.e;
                af3 af3Var4 = af3.a;
                int i4 = this.b;
                if (i4 == 0) {
                    ac5.d(obj);
                    dz1[] dz1VarArr = (dz1[]) objArr;
                    int length = dz1VarArr.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 < length) {
                            Iterator it = dz1VarArr[i5].e.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj2 = it.next();
                                    if (x16.d(((cz1) obj2).a, (String) this.c)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            cz1 cz1Var = (cz1) obj2;
                            str = cz1Var != null ? cz1Var.D : null;
                            if (str == null) {
                                i5++;
                            }
                        } else {
                            str = null;
                        }
                    }
                    this.d = null;
                    this.e = null;
                    this.b = 1;
                    if (mz4Var2.emit(str, this) == af3Var4) {
                        return af3Var4;
                    }
                } else {
                    if (i4 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                }
                return kxb.a;
            case 4:
                af3 af3Var5 = af3.a;
                int i6 = this.b;
                if (i6 == 0) {
                    ac5.d(obj);
                    mz4Var = (mz4) this.c;
                    Object obj3 = this.d;
                    s8 s8Var = (s8) this.e;
                    this.c = mz4Var;
                    this.b = 1;
                    invoke = s8Var.invoke(obj3, this);
                    break;
                } else {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            ac5.d(obj);
                            return kxb.a;
                        }
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mz4Var = (mz4) this.c;
                    ac5.d(obj);
                    invoke = obj;
                }
                this.c = null;
                this.b = 2;
                break;
            case 5:
                aia aiaVar = (aia) this.c;
                Map map = (Map) this.d;
                af3 af3Var6 = af3.a;
                int i7 = this.b;
                if (i7 == 0) {
                    ac5.d(obj);
                    jva jvaVar = aiaVar.a.B0;
                    this.c = aiaVar;
                    this.d = map;
                    this.b = 1;
                    f = nz9.f(jvaVar, this);
                    if (f == af3Var6) {
                        return af3Var6;
                    }
                } else {
                    if (i7 != 1) {
                        in3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ac5.d(obj);
                    f = obj;
                }
                String str9 = (String) f;
                if (str9 == null) {
                    e2f e2fVar = zx5.d;
                    return e2f.n("no_invite_link");
                }
                wz2 wz2Var = aiaVar.a.J;
                if (wz2Var == null) {
                    e2f e2fVar2 = zx5.d;
                    return e2f.n("no_scene");
                }
                String g = nz9.g(str9, map);
                t43 t43Var = ((u43) aiaVar.d.e.a.getValue()).l;
                String str10 = t43Var.d0;
                if (str10 == null) {
                    str10 = "";
                }
                if (str10.length() == 0) {
                    String str11 = t43Var.e0;
                    str10 = str11 == null ? "" : str11;
                }
                String k2 = nz9.k("app", map);
                if (k2 == null) {
                    k2 = "";
                }
                switch (k2.hashCode()) {
                    case -1337936983:
                        str2 = "no_scene";
                        if (k2.equals("threads")) {
                            g.getClass();
                            uri = null;
                            if (pae.f(wz2Var, pae.h(null, g), "com.instagram.barcelona")) {
                                return zx5.e;
                            }
                            if (pae.g(wz2Var, g, uri)) {
                                return zx5.e;
                            }
                            e2f e2fVar3 = zx5.d;
                            return e2f.n(str2);
                        }
                        return nz9.b;
                    case -462094004:
                        str2 = "no_scene";
                        if (k2.equals("messages")) {
                            uri = null;
                            if (wz2Var.getPackageManager().resolveActivity(bye.g(null, ""), 65536) != null) {
                                if (bye.A(wz2Var, null, g)) {
                                    return zx5.e;
                                }
                                uri = null;
                            }
                            if (pae.g(wz2Var, g, uri)) {
                            }
                        }
                        return nz9.b;
                    case 0:
                        str2 = "no_scene";
                        break;
                    case 3321844:
                        str2 = "no_scene";
                        if (k2.equals("line")) {
                            g.getClass();
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://line.me/R/share").buildUpon().appendQueryParameter("text", g).build());
                            intent.setPackage("jp.naver.line.android");
                            if (wz2Var.getPackageManager().resolveActivity(intent, 65536) != null) {
                                try {
                                    wz2Var.startActivity(intent);
                                    ce9Var = kxb.a;
                                } catch (Throwable th) {
                                    ce9Var = new ce9(th);
                                }
                                z = !(ce9Var instanceof ce9);
                            } else {
                                z = false;
                            }
                            if (z) {
                                return zx5.e;
                            }
                            uri = null;
                            if (pae.g(wz2Var, g, uri)) {
                            }
                        }
                        return nz9.b;
                    case 28903346:
                        if (k2.equals("instagram")) {
                            try {
                                dk8 dk8Var = dk8.a;
                                ce9Var2 = vd9.a(wz2Var, dk8.c());
                            } catch (Throwable th2) {
                                ce9Var2 = new ce9(th2);
                            }
                            if (ce9Var2 instanceof ce9) {
                                ce9Var2 = null;
                            }
                            Typeface typeface = (Typeface) ce9Var2;
                            if (typeface == null) {
                                typeface = Typeface.DEFAULT;
                            }
                            Typeface typeface2 = typeface;
                            int i8 = i26.a;
                            y10.b.getClass();
                            y10 y10Var2 = y10.c;
                            typeface2.getClass();
                            ok okVar = new ok(3, dk8.a, dk8.class, "baselineInLine", "baselineInLine(FFF)F", 0, 3);
                            int i9 = i26.b;
                            y10Var2.getClass();
                            String concat = str10.concat("’s Pickle invite");
                            String concat2 = str10.concat("님의 피클 초대장");
                            String concat3 = str10.concat("さんからのPickle招待状");
                            String str12 = y10Var2.a;
                            if (!str12.equals("ko")) {
                                concat2 = str12.equals("ja") ? concat3 : concat;
                            }
                            String b = vo7.a.b(y10Var2);
                            String X = d4b.X(d4b.X(str9, "https://"), "http://");
                            Bitmap createBitmap2 = Bitmap.createBitmap(1080, 1920, Bitmap.Config.ARGB_8888);
                            createBitmap2.getClass();
                            Canvas canvas = new Canvas(createBitmap2);
                            canvas.drawColor(i26.a);
                            RectF rectF = new RectF(96.0f, 420.0f, 984.0f, 1500.0f);
                            Paint paint = new Paint(1);
                            paint.setColor(-1);
                            canvas.drawRoundRect(rectF, 72.0f, 72.0f, paint);
                            float width = rectF.width() - 128.0f;
                            float f2 = 60.0f;
                            TextPaint b2 = i26.b(60.0f, typeface2, 700, -16777216);
                            while (true) {
                                if (f2 >= 44.0f) {
                                    b2.setTextSize(f2);
                                    if (b2.measureText(concat2) <= width) {
                                        vb8Var = new vb8(Float.valueOf(f2), 1);
                                    } else {
                                        f2 -= 4.0f;
                                    }
                                } else {
                                    vb8Var = new vb8(Float.valueOf(44.0f), 2);
                                }
                            }
                            float floatValue = ((Number) vb8Var.a).floatValue();
                            int intValue = ((Number) vb8Var.b).intValue();
                            TextPaint b3 = i26.b(floatValue, typeface2, 700, -16777216);
                            float f3 = rectF.top + (intValue == 1 ? 88.0f : 72.0f);
                            i26.a(canvas, concat2, b3, width, rectF.centerX(), f3, intValue, okVar);
                            i26.a(canvas, b, i26.b(36.0f, typeface2, 400, i9), width, rectF.centerX(), f3 + (intValue == 1 ? 80.0f : 112.0f) + 12.0f, 1, okVar);
                            float centerX = rectF.centerX() - 280.0f;
                            float f4 = 292.0f + rectF.top;
                            try {
                                ce9Var3 = f6f.c(str9, bb7.j(new vb8(ck4.a, in4.H), new vb8(ck4.c, 1)));
                            } catch (Throwable th3) {
                                ce9Var3 = new ce9(th3);
                            }
                            if (ce9Var3 instanceof ce9) {
                                ce9Var3 = null;
                            }
                            dt0 dt0Var = (dt0) ce9Var3;
                            if (dt0Var == null) {
                                str4 = str9;
                                str3 = "no_scene";
                                createBitmap = null;
                            } else {
                                int i10 = dt0Var.a;
                                int[] iArr = new int[313600];
                                str3 = "no_scene";
                                int i11 = 0;
                                while (true) {
                                    if (i11 < 560) {
                                        int i12 = i10;
                                        int i13 = (i11 * i12) / 560;
                                        String str13 = str9;
                                        int i14 = 0;
                                        for (int i15 = 560; i14 < i15; i15 = 560) {
                                            int i16 = i14;
                                            iArr[(i11 * 560) + i14] = dt0Var.d((i16 * i12) / 560, i13) ? -16777216 : -1;
                                            i14 = i16 + 1;
                                        }
                                        i11++;
                                        str9 = str13;
                                        i10 = i12;
                                    } else {
                                        str4 = str9;
                                        createBitmap = Bitmap.createBitmap(iArr, 560, 560, Bitmap.Config.ARGB_8888);
                                    }
                                }
                            }
                            if (createBitmap != null) {
                                canvas.drawBitmap(createBitmap, centerX, f4, (Paint) null);
                            }
                            i26.a(canvas, X, i26.b(40.0f, typeface2, 500, -16777216), width, rectF.centerX(), f4 + 560.0f + 72.0f, 1, okVar);
                            String host = Uri.parse(str4).getHost();
                            if (host == null) {
                                host = "pickle.com";
                            }
                            i26.a(canvas, host, i26.b(34.0f, typeface2, 500, i9), 1080.0f, 540.0f, rectF.bottom + 72.0f, 1, okVar);
                            Uri c = pae.c(wz2Var, createBitmap2, "invite-card.png");
                            if (c != null) {
                                g.getClass();
                                if (pae.f(wz2Var, pae.h(c, g), "com.instagram.android")) {
                                    return zx5.e;
                                }
                            }
                            if (pae.g(wz2Var, str4, c)) {
                                n = zx5.e;
                            } else {
                                e2f e2fVar4 = zx5.d;
                                n = e2f.n(str3);
                            }
                            return n;
                        }
                        return nz9.b;
                    case 486515695:
                        if (k2.equals("kakaotalk")) {
                            g.getClass();
                            if (pae.f(wz2Var, pae.h(null, g), "com.kakao.talk")) {
                                return zx5.e;
                            }
                            str2 = "no_scene";
                            uri = null;
                            if (pae.g(wz2Var, g, uri)) {
                            }
                        }
                        return nz9.b;
                    case 2066215990:
                        if (k2.equals("instagram_dm")) {
                            g.getClass();
                            if (pae.f(wz2Var, pae.h(null, g), "com.instagram.android")) {
                                return zx5.e;
                            }
                            str2 = "no_scene";
                            uri = null;
                            if (pae.g(wz2Var, g, uri)) {
                            }
                        }
                        return nz9.b;
                    default:
                        return nz9.b;
                }
            case 6:
                aia aiaVar2 = (aia) this.d;
                af3 af3Var7 = af3.a;
                int i17 = this.b;
                if (i17 == 0) {
                    ac5.d(obj);
                    o10Var = aiaVar2.a;
                    v20 v20Var = o10Var.F0;
                    v00 v00Var = new v00(o10Var, lc3Var, 7);
                    this.d = aiaVar2;
                    this.c = o10Var;
                    this.b = 1;
                    u = v20Var.u(v00Var, this);
                    break;
                } else {
                    if (i17 != 1) {
                        if (i17 != 2) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        e = obj;
                        String str14 = (String) e;
                        if (str14 != null) {
                            e2f e2fVar5 = zx5.d;
                            zx5Var = e2f.n(str14);
                        } else {
                            zx5Var = zx5.e;
                        }
                        return zx5Var;
                    }
                    o10Var = (o10) this.c;
                    ac5.d(obj);
                    u = obj;
                }
                o10 o10Var2 = o10Var;
                t65 t65Var = (t65) u;
                if (!(t65Var instanceof s65)) {
                    if (x16.d(t65Var, q65.a)) {
                        e2f e2fVar6 = zx5.d;
                        return e2f.n("cancelled");
                    }
                    if (x16.d(t65Var, p65.a)) {
                        e2f e2fVar7 = zx5.d;
                        return e2f.n("camera_denied");
                    }
                    if (x16.d(t65Var, r65.a)) {
                        e2f e2fVar8 = zx5.d;
                        return e2f.n("no_scene");
                    }
                    d21.g();
                    return null;
                }
                try {
                    ce9Var4 = Uri.parse(((s65) t65Var).a);
                } catch (Throwable th4) {
                    ce9Var4 = new ce9(th4);
                }
                if (ce9Var4 instanceof ce9) {
                    ce9Var4 = null;
                }
                Uri uri2 = (Uri) ce9Var4;
                if (uri2 == null) {
                    e2f e2fVar9 = zx5.d;
                    return e2f.n("not_pickle_link");
                }
                LinkedHashMap linkedHashMap = o10.X1;
                c20 a = f00.a(uri2);
                if (a == null) {
                    e2f e2fVar10 = zx5.d;
                    return e2f.n("not_pickle_link");
                }
                if (a.b != o10Var2.m) {
                    e2f e2fVar11 = zx5.d;
                    return e2f.n("wrong_environment");
                }
                c53 c53Var = aiaVar2.d;
                String str15 = a.a;
                this.d = null;
                this.c = null;
                this.b = 2;
                e = r83.e(c53Var, str15, "qr", this);
                break;
            default:
                String str16 = (String) this.c;
                String str17 = (String) this.d;
                af3 af3Var8 = af3.a;
                int i18 = this.b;
                try {
                    if (i18 == 0) {
                        ac5.d(obj);
                        String obj4 = d4b.p0(str17).toString();
                        if (obj4.length() == 0) {
                            e2f e2fVar12 = zx5.d;
                            return e2f.n("empty");
                        }
                        p87 p87Var = (p87) this.e;
                        this.c = null;
                        this.d = null;
                        this.b = 1;
                        L = p87Var.L(str16, obj4, this);
                        if (L == af3Var8) {
                            return af3Var8;
                        }
                    } else {
                        if (i18 != 1) {
                            in3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ac5.d(obj);
                        L = obj;
                    }
                    if (((Boolean) L).booleanValue()) {
                        e2f e2fVar13 = zx5.d;
                        return e2f.y(null);
                    }
                    e2f e2fVar14 = zx5.d;
                    return e2f.n("invalid_key");
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused) {
                    e2f e2fVar15 = zx5.d;
                    return e2f.n("unavailable");
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz(String str, kotlin.coroutines.Continuation<?> lc3Var) {
        super(3, lc3Var);
        this.a = 3;
        this.c = str;
    }
}
