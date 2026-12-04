package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.hardware.display.DisplayManager;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import androidx.compose.ui.Modifier;
import java.io.Closeable;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tpe {
    public static ra8 a(int i, float f) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        return new ra8(f, 0.0f, f, 0.0f);
    }

    public static ra8 b(int i, float f) {
        float f2 = (i & 1) != 0 ? 0.0f : 24.0f;
        float f3 = (i & 2) != 0 ? 0.0f : 12.0f;
        float f4 = (i & 4) != 0 ? 0.0f : 24.0f;
        if ((i & 8) != 0) {
            f = 0.0f;
        }
        return new ra8(f2, f3, f4, f);
    }

    public static final float c(pa8 pa8Var, ig6 ig6Var) {
        return ig6Var == ig6.a ? pa8Var.c(ig6Var) : pa8Var.b(ig6Var);
    }

    public static final float d(pa8 pa8Var, ig6 ig6Var) {
        return ig6Var == ig6.a ? pa8Var.b(ig6Var) : pa8Var.c(ig6Var);
    }

    public static final void e(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                a5f.b(th, th2);
            }
        }
    }

    public static boolean f(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null || !display.isHdr() || (hdrCapabilities = display.getHdrCapabilities()) == null) {
            return false;
        }
        for (int i : hdrCapabilities.getSupportedHdrTypes()) {
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList g(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (!i(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        int i = typedValue.type;
        if (i == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
        }
        if (i >= 28 && i <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        ThreadLocal threadLocal = ut2.a;
        try {
            return ut2.a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
            return null;
        }
    }

    public static fn h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        fn fnVarI;
        if (i(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new fn((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                fnVarI = fn.i(typedArray.getResourceId(i, 0), theme, typedArray.getResources());
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                fnVarI = null;
            }
            if (fnVarI != null) {
                return fnVarI;
            }
        }
        return new fn((Shader) null, (ColorStateList) null, 0);
    }

    public static boolean i(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static TypedArray j(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static final Modifier k(Modifier modifier, pa8 pa8Var) {
        return modifier.e(new qa8(pa8Var));
    }

    public static final Modifier l(Modifier modifier, float f) {
        return modifier.e(new la8(f, f, f, f));
    }

    public static final Modifier m(Modifier modifier, float f, float f2) {
        return modifier.e(new la8(f, f2, f, f2));
    }

    public static Modifier n(Modifier modifier, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        return m(modifier, f, f2);
    }

    public static final Modifier o(Modifier modifier, float f, float f2, float f3, float f4) {
        return modifier.e(new la8(f, f2, f3, f4));
    }

    public static Modifier p(Modifier modifier, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        if ((i & 4) != 0) {
            f3 = 0.0f;
        }
        if ((i & 8) != 0) {
            f4 = 0.0f;
        }
        return o(modifier, f, f2, f3, f4);
    }
}
