package defpackage;

import android.hardware.Camera;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jee {
    public static final u54 a = new u54();
    public static final int b = 9;
    public static final int c = 10;
    public static final int d = 12;

    public static final void a(Object obj, Object obj2, Object obj3, Function1 function1, Composer composer) {
        f95 f95Var = (f95) composer;
        boolean zG = f95Var.g(obj) | f95Var.g(obj2) | f95Var.g(obj3);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new s54(function1);
            f95Var.o0(objS);
        }
    }

    public static final void b(Object obj, Object obj2, Function1 function1, Composer composer) {
        f95 f95Var = (f95) composer;
        boolean zG = f95Var.g(obj) | f95Var.g(obj2);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new s54(function1);
            f95Var.o0(objS);
        }
    }

    public static final void c(Object obj, Function1 function1, Composer composer) {
        f95 f95Var = (f95) composer;
        boolean zG = f95Var.g(obj);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new s54(function1);
            f95Var.o0(objS);
        }
    }

    public static final void d(Object[] objArr, Function1 function1, Composer composer) {
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= ((f95) composer).g(obj);
        }
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            f95Var.o0(new s54(function1));
        }
    }

    public static final void e(kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, Composer composer, Object obj) {
        kotlin.coroutines.CoroutineContext ne3Var = ((f95) composer).R;
        f95 f95Var = (f95) composer;
        boolean zG = f95Var.g(obj);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new d(ne3Var, q75Var);
            f95Var.o0(objS);
        }
    }

    public static final void f(Object obj, Object obj2, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, Composer composer) {
        kotlin.coroutines.CoroutineContext ne3Var = ((f95) composer).R;
        f95 f95Var = (f95) composer;
        boolean zG = f95Var.g(obj) | f95Var.g(obj2);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new d(ne3Var, q75Var);
            f95Var.o0(objS);
        }
    }

    public static final void g(Object obj, Object obj2, Object obj3, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, Composer composer) {
        kotlin.coroutines.CoroutineContext ne3Var = ((f95) composer).R;
        f95 f95Var = (f95) composer;
        boolean zG = f95Var.g(obj) | f95Var.g(obj2) | f95Var.g(obj3);
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            objS = new d(ne3Var, q75Var);
            f95Var.o0(objS);
        }
    }

    public static final void h(Object[] objArr, kotlin.jvm.functions.Function2<Object, Object, Object> q75Var, Composer composer) {
        kotlin.coroutines.CoroutineContext ne3Var = ((f95) composer).R;
        boolean zG = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zG |= ((f95) composer).g(obj);
        }
        f95 f95Var = (f95) composer;
        Object objS = f95Var.S();
        if (zG || objS == h23.a) {
            f95Var.o0(new d(ne3Var, q75Var));
        }
    }

    public static final void i(kotlin.jvm.functions.Function0<Object> b75Var, Composer composer) {
        a78 a78Var = ((f95) composer).M.b.a;
        a78Var.h(r68.d);
        e1f.b(a78Var, 0, b75Var);
    }

    public static final kotlinx.coroutines.CoroutineScope k(Composer composer) {
        return new i(((f95) composer).R);
    }

    public static List l(int i) {
        List list;
        synchronized (i91.class) {
            try {
                if (i91.a == null) {
                    i91.a = new ArrayList();
                    for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
                        i91.a.add(i91.e(i2));
                    }
                }
                list = (List) i91.a.get(i);
            } catch (Throwable th) {
                throw th;
            }
        }
        list.getClass();
        return list;
    }

    public abstract Object j();

    public abstract jee m(String str, Function1 function1);
}
