package defpackage;

import com.squareup.moshi.JsonDataException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o76 {
    public final o76 failOnUnknown() {
        return new m76(this, 2);
    }

    public abstract Object fromJson(c96 c96Var);

    public final Object fromJson(String str) {
        f11 f11Var = new f11();
        f11Var.G0(str);
        l96 l96Var = new l96(f11Var);
        Object objFromJson = fromJson(l96Var);
        if (isLenient() || l96Var.C() == b96.Z) {
            return objFromJson;
        }
        throw new JsonDataException("JSON document was not fully consumed.");
    }

    public final Object fromJsonValue(Object obj) {
        y96 y96Var = new y96();
        int[] iArr = y96Var.b;
        int i = y96Var.a;
        iArr[i] = 7;
        Object[] objArr = new Object[32];
        y96Var.g = objArr;
        y96Var.a = i + 1;
        objArr[i] = obj;
        try {
            return fromJson(y96Var);
        } catch (IOException e) {
            in3.h(e);
            return null;
        }
    }

    public o76 indent(String str) {
        if (str != null) {
            return new q30(this, str);
        }
        mn5.u("indent == null");
        return null;
    }

    public boolean isLenient() {
        return false;
    }

    public final o76 lenient() {
        return new m76(this, 1);
    }

    public final o76 nonNull() {
        return this instanceof wz7 ? this : new wz7(this);
    }

    public final o76 nullSafe() {
        return this instanceof z08 ? this : new z08(this);
    }

    public final o76 serializeNulls() {
        return new m76(this, 0);
    }

    public final String toJson(Object obj) {
        f11 f11Var = new f11();
        try {
            toJson(f11Var, obj);
            return f11Var.c0();
        } catch (IOException e) {
            in3.h(e);
            return null;
        }
    }

    public abstract void toJson(ba6 ba6Var, Object obj);

    public final Object toJsonValue(Object obj) {
        aa6 aa6Var = new aa6();
        aa6Var.Z = new Object[32];
        aa6Var.u(6);
        try {
            toJson(aa6Var, obj);
            int i = aa6Var.a;
            if (i > 1 || (i == 1 && aa6Var.b[i - 1] != 7)) {
                throw new IllegalStateException("Incomplete document");
            }
            return aa6Var.Z[0];
        } catch (IOException e) {
            in3.h(e);
            return null;
        }
    }

    public final void toJson(v11 v11Var, Object obj) {
        toJson(new m96(v11Var), obj);
    }

    public final Object fromJson(w11 w11Var) {
        return fromJson(new l96(w11Var));
    }
}
