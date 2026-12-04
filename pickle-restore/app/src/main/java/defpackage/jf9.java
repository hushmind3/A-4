package defpackage;

import com.squareup.moshi.JsonDataException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class jf9 extends o76 {
    public final /* synthetic */ int a;

    public /* synthetic */ jf9(int i) {
        this.a = i;
    }

    @Override // defpackage.o76
    public final Object fromJson(c96 c96Var) {
        switch (this.a) {
            case 0:
                synchronized (this) {
                    if (c96Var.C() == b96.Y) {
                        c96Var.z();
                        return null;
                    }
                    return o26.d(c96Var.B());
                }
            case 1:
                return c96Var.B();
            case 2:
                return Boolean.valueOf(c96Var.p());
            case 3:
                return Byte.valueOf((byte) k1f.e(c96Var, "a byte", -128, 255));
            case 4:
                String strB = c96Var.B();
                if (strB.length() <= 1) {
                    return Character.valueOf(strB.charAt(0));
                }
                throw new JsonDataException(ig0.j("Expected a char but was ", ig0.f('\"', "\"", strB), " at path ", c96Var.i()));
            case 5:
                return Double.valueOf(c96Var.s());
            case 6:
                float fS = (float) c96Var.s();
                if (c96Var.e || !Float.isInfinite(fS)) {
                    return Float.valueOf(fS);
                }
                throw new JsonDataException("JSON forbids NaN and infinities: " + fS + " at path " + c96Var.i());
            case 7:
                return Integer.valueOf(c96Var.t());
            case 8:
                return Long.valueOf(c96Var.u());
            default:
                return Short.valueOf((short) k1f.e(c96Var, "a short", -32768, 32767));
        }
    }

    @Override // defpackage.o76
    public final void toJson(ba6 ba6Var, Object obj) {
        switch (this.a) {
            case 0:
                Date date = (Date) obj;
                synchronized (this) {
                    try {
                        if (date == null) {
                            ba6Var.s();
                        } else {
                            ba6Var.J(o26.b(date));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 1:
                ba6Var.J((String) obj);
                return;
            case 2:
                ba6Var.K(((Boolean) obj).booleanValue());
                return;
            case 3:
                ba6Var.C(((Byte) obj).intValue() & 255);
                return;
            case 4:
                ba6Var.J(((Character) obj).toString());
                return;
            case 5:
                ba6Var.B(((Double) obj).doubleValue());
                return;
            case 6:
                Float f = (Float) obj;
                f.getClass();
                ba6Var.D(f);
                return;
            case 7:
                ba6Var.C(((Integer) obj).intValue());
                return;
            case 8:
                ba6Var.C(((Long) obj).longValue());
                return;
            default:
                ba6Var.C(((Short) obj).intValue());
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "JsonAdapter(String)";
            case 2:
                return "JsonAdapter(Boolean)";
            case 3:
                return "JsonAdapter(Byte)";
            case 4:
                return "JsonAdapter(Character)";
            case 5:
                return "JsonAdapter(Double)";
            case 6:
                return "JsonAdapter(Float)";
            case 7:
                return "JsonAdapter(Integer)";
            case 8:
                return "JsonAdapter(Long)";
            case 9:
                return "JsonAdapter(Short)";
            default:
                return super.toString();
        }
    }
}
