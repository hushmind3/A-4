package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class qub {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final pda b;
    public volatile int c = 0;

    public qub(pda pdaVar, int i) {
        this.b = pdaVar;
        this.a = i;
    }

    public final int a(int i) {
        ui7 ui7VarC = c();
        int iA = ui7VarC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) ui7VarC.d;
        int i2 = iA + ui7VarC.a;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final short b() {
        ui7 ui7VarC = c();
        int iA = ui7VarC.a(10);
        if (iA != 0) {
            return ((ByteBuffer) ui7VarC.d).getShort(iA + ui7VarC.a);
        }
        return (short) 0;
    }

    public final ui7 c() {
        ThreadLocal threadLocal = d;
        ui7 ui7Var = (ui7) threadLocal.get();
        if (ui7Var == null) {
            ui7Var = new ui7(1);
            threadLocal.set(ui7Var);
        }
        vi7 vi7Var = (vi7) this.b.b;
        int iA = vi7Var.a(6);
        if (iA != 0) {
            int i = iA + vi7Var.a;
            int i2 = (this.a * 4) + ((ByteBuffer) vi7Var.d).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) vi7Var.d).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) vi7Var.d;
            ui7Var.d = byteBuffer;
            if (byteBuffer != null) {
                ui7Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                ui7Var.b = i4;
                ui7Var.c = ((ByteBuffer) ui7Var.d).getShort(i4);
                return ui7Var;
            }
            ui7Var.a = 0;
            ui7Var.b = 0;
            ui7Var.c = 0;
        }
        return ui7Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        ui7 ui7VarC = c();
        int iA = ui7VarC.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) ui7VarC.d).getInt(iA + ui7VarC.a) : 0));
        sb.append(", codepoints:");
        ui7 ui7VarC2 = c();
        int iA2 = ui7VarC2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + ui7VarC2.a;
            i = ((ByteBuffer) ui7VarC2.d).getInt(((ByteBuffer) ui7VarC2.d).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
