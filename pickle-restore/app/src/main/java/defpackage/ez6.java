package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* loaded from: classes2.dex */
public final class ez6 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ float A1;
    public final /* synthetic */ v36 B1;
    public final /* synthetic */ v56 C1;
    public Bitmap X;
    public int[] Y;
    public int[] Z;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public t46 g;
    public ArrayList y1;
    public int z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez6(float f, v36 v36Var, v56 v56Var, kotlin.coroutines.Continuation<?> lc3Var) {
        super(2, lc3Var);
        this.A1 = f;
        this.B1 = v36Var;
        this.C1 = v56Var;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation<?> create(Object obj, kotlin.coroutines.Continuation<?> lc3Var) {
        return new ez6(this.A1, this.B1, this.C1, lc3Var);
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        return ((ez6) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation<?>) obj2)).invokeSuspend(kxb.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01d3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x01c2 -> B:6:0x01cb). Please report as a decompilation issue!!! */
    @Override // defpackage.xo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Paint paint;
        t46 t46Var;
        Object s;
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        int i6;
        Bitmap bitmap;
        t46 t46Var2;
        int[] iArr;
        int[] iArr2;
        int i7;
        int i8;
        v36 v36Var;
        float f2;
        ez6 ez6Var = this;
        v36 v36Var2 = ez6Var.B1;
        a56 a56Var = v36Var2.a;
        int i9 = ez6Var.z1;
        v56 v56Var = ez6Var.C1;
        float f3 = ez6Var.A1;
        af3 af3Var = af3.a;
        if (i9 == 0) {
            paint = null;
            ac5.d(obj);
            jz6.a.getClass();
            fz6 fz6Var = fz6.a;
            int i10 = ic7.i(160.0f * f3);
            xy4 xy4Var = a56Var.a().b;
            xy4 xy4Var2 = a56.C1.a().b;
            uy4 uy4Var = t46.g;
            float f4 = (xy4Var.a + xy4Var.c) / 2.0f;
            float f5 = (xy4Var.b + xy4Var.d) / 2.0f;
            float f6 = (xy4Var2.c - xy4Var2.a) / (85.05f * f3);
            float f7 = i10;
            float max = Math.max(Math.min(f7, f7), 1.0f);
            xy4 xy4Var3 = a56Var.a().b;
            float f8 = f6 * max;
            t46Var = new t46(1.08f / f8, new uy4((((xy4Var3.a + xy4Var3.c) / 2.0f) - f4) / f8, (((xy4Var3.b + xy4Var3.d) / 2.0f) - f5) / f8), 0.0f, false, (uy4) null, 48);
            int i11 = j56.m;
            j56 s2 = uk7.s(r46.q);
            ez6Var.g = t46Var;
            ez6Var.a = i10;
            ez6Var.z1 = 1;
            oh1 oh1Var = new oh1(1, pia.c(ez6Var));
            oh1Var.u();
            v56Var.l(v36Var2, s2, t46Var, i10, "", new n63(oh1Var, 2));
            s = oh1Var.s();
            if (s != af3Var) {
                i = i10;
            }
            return af3Var;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                in3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i12 = ez6Var.f;
            int i13 = ez6Var.e;
            int i14 = ez6Var.d;
            int i15 = ez6Var.c;
            int i16 = ez6Var.b;
            paint = null;
            int i17 = ez6Var.a;
            ArrayList arrayList2 = ez6Var.y1;
            int[] iArr3 = ez6Var.Z;
            int[] iArr4 = ez6Var.Y;
            Bitmap bitmap2 = ez6Var.X;
            t46 t46Var3 = ez6Var.g;
            ac5.d(obj);
            int[] iArr5 = iArr4;
            int[] iArr6 = iArr3;
            f = f3;
            bitmap = bitmap2;
            int i18 = i17;
            i6 = i12;
            i8 = i15;
            i3 = i16;
            t46Var2 = t46Var3;
            arrayList = arrayList2;
            Object s3 = obj;
            Bitmap bitmap3 = (Bitmap) s3;
            if (bitmap3 != null) {
                return paint;
            }
            bitmap3.getPixels(iArr6, 0, i18, 0, 0, i18, i18);
            int[] iArr7 = iArr6;
            int length = iArr7.length;
            int i19 = 0;
            while (i19 < length) {
                int[] iArr8 = iArr5;
                v56 v56Var2 = v56Var;
                if (iArr7[i19] != iArr8[i19]) {
                    int i20 = i19 % i18;
                    int i21 = i19 / i18;
                    i3 = Math.min(i3, i20);
                    i14 = Math.max(i14, i20);
                    i8 = Math.min(i8, i21);
                    i13 = Math.max(i13, i21);
                }
                i19++;
                iArr5 = iArr8;
                v56Var = v56Var2;
            }
            int[] iArr9 = iArr5;
            arrayList.add(bitmap3);
            i6++;
            i4 = i13;
            iArr = iArr7;
            ez6Var = this;
            iArr2 = iArr9;
            i5 = i14;
            i7 = i18;
            i2 = 22;
            if (i6 < i2) {
                ArrayList arrayList3 = arrayList;
                if (i5 >= i3) {
                    if (i4 < i8) {
                        return paint;
                    }
                    int floor = (int) Math.floor(i3 / f);
                    int floor2 = (int) Math.floor(i8 / f);
                    int ceil = ((int) Math.ceil((i5 + 1) / f)) - floor;
                    int ceil2 = ((int) Math.ceil((i4 + 1) / f)) - floor2;
                    int i22 = ic7.i(floor * f);
                    int i23 = ic7.i(floor2 * f);
                    int min = Math.min(ic7.i(ceil * f), i7 - i22);
                    int min2 = Math.min(ic7.i(ceil2 * f), i7 - i23);
                    Bitmap createBitmap = Bitmap.createBitmap(min, min2 * 22, Bitmap.Config.ARGB_8888);
                    createBitmap.getClass();
                    Canvas canvas = new Canvas(createBitmap);
                    Rect rect = new Rect(i22, i23, i22 + min, i23 + min2);
                    Iterator it = arrayList3.iterator();
                    int i24 = 0;
                    while (it.hasNext()) {
                        int i25 = i24 + 1;
                        canvas.drawBitmap((Bitmap) it.next(), rect, new Rect(0, i24 * min2, min, i25 * min2), paint);
                        it = it;
                        i24 = i25;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                    byte[] byteArray = bitmap.compress(compressFormat, 100, byteArrayOutputStream) ? byteArrayOutputStream.toByteArray() : null;
                    if (byteArray != null) {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        byte[] byteArray2 = createBitmap.compress(compressFormat, 100, byteArrayOutputStream2) ? byteArrayOutputStream2.toByteArray() : null;
                        if (byteArray2 != null) {
                            return new dz6(byteArray, byteArray2, at2.k(new Integer(floor), new Integer(floor2), new Integer(ceil), new Integer(ceil2)));
                        }
                    }
                }
                return null;
            }
            float f9 = (i6 + 0.5f) / 22.0f;
            v56 v56Var3 = v56Var;
            if (f9 < 0.4f) {
                v36Var = v36Var2;
                f2 = gce.f(0.0f, 0.4f, f9);
            } else {
                v36Var = v36Var2;
                f2 = 1.0f - gce.f(0.4f, 1.0f, f9);
            }
            r46 r46Var = r46.q;
            r46 a = r46.a(r46Var, Math.max(r46Var.a, f2), 0.0f, 0.0f, 0.0f, null, 65534);
            int i26 = j56.m;
            j56 s4 = uk7.s(a);
            ez6Var.g = t46Var2;
            ez6Var.X = bitmap;
            ez6Var.Y = iArr2;
            ez6Var.Z = iArr;
            ez6Var.y1 = arrayList;
            ez6Var.a = i7;
            ez6Var.b = i3;
            ez6Var.c = i8;
            ez6Var.d = i5;
            ez6Var.e = i4;
            ez6Var.f = i6;
            ez6Var.z1 = 2;
            oh1 oh1Var2 = new oh1(1, pia.c(ez6Var));
            oh1Var2.u();
            int[] iArr10 = iArr;
            t46 t46Var4 = t46Var2;
            n63 n63Var = new n63(oh1Var2, 2);
            ArrayList arrayList4 = arrayList;
            v36Var2 = v36Var;
            iArr5 = iArr2;
            v56Var = v56Var3;
            v56Var.l(v36Var2, s4, t46Var4, i7, "", n63Var);
            s3 = oh1Var2.s();
            if (s3 != af3Var) {
                t46Var2 = t46Var4;
                i18 = i7;
                i13 = i4;
                i14 = i5;
                iArr6 = iArr10;
                arrayList = arrayList4;
                Bitmap bitmap32 = (Bitmap) s3;
                if (bitmap32 != null) {
                }
            }
            return af3Var;
        }
        paint = null;
        int i27 = ez6Var.a;
        t46Var = ez6Var.g;
        ac5.d(obj);
        i = i27;
        s = obj;
        t46 t46Var5 = t46Var;
        Bitmap bitmap4 = (Bitmap) s;
        if (bitmap4 == null) {
            return paint;
        }
        int i28 = i * i;
        int[] iArr11 = new int[i28];
        bitmap4.getPixels(iArr11, 0, i, 0, 0, i, i);
        i2 = 22;
        arrayList = new ArrayList(22);
        i3 = i;
        i4 = -1;
        i5 = -1;
        f = f3;
        i6 = 0;
        bitmap = bitmap4;
        t46Var2 = t46Var5;
        iArr = new int[i28];
        iArr2 = iArr11;
        i7 = i3;
        i8 = i7;
        if (i6 < i2) {
        }
    }
}
