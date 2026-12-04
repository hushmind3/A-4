package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.View;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class uq0 implements Function1, Callback {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ uq0(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // okhttp3.Callback
    public void f(Call call, Response response) {
        ((oh1) this.c).resumeWith(response);
    }

    @Override // okhttp3.Callback
    public void h(Call call, IOException iOException) {
        if (call.f()) {
            return;
        }
        ((oh1) this.c).resumeWith(new ce9(iOException));
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        int iB;
        int i;
        int i2 = 4;
        boolean zI = true;
        switch (this.a) {
            case 0:
                KeyEvent keyEvent = ((ib6) obj).a;
                androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) this.c;
                if (!((bpb) this.b).b()) {
                    lr7Var.setValue(Boolean.FALSE);
                }
                return Boolean.FALSE;
            case 1:
                View view = (View) this.b;
                view.post(new j85(i2, view, (h52) this.c));
                return kxb.a;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                return ((vg) this.b).invoke(Integer.valueOf(iIntValue), ((List) this.c).get(iIntValue));
            case 3:
                int iIntValue2 = ((Number) obj).intValue();
                return ((vg) this.b).invoke(Integer.valueOf(iIntValue2), ((List) this.c).get(iIntValue2));
            case 4:
                ze9 ze9Var = ze9.a;
                KeyEvent keyEvent2 = ((ib6) obj).a;
                androidx.compose.runtime.MutableState<Object> lr7Var2 = (androidx.compose.runtime.MutableState<Object>) this.c;
                af9 af9Var = (af9) this.b;
                keyEvent2.getClass();
                if (keyEvent2.getDeviceId() != -1 && (keyEvent2.getFlags() & 2) == 0) {
                    int iD = fee.d(keyEvent2);
                    if (iD == 2) {
                        gi5.a.getClass();
                        if (m7f.k(keyEvent2) != gi5.b) {
                            af9Var.getClass();
                            af9Var.a = ze9Var;
                        } else if (keyEvent2.getRepeatCount() == 0) {
                            ze9 ze9Var2 = ze9.b;
                            ukb ukbVar = ((zib) lr7Var2.getValue()).c;
                            zI = (ukbVar == null || ukb.c(ukbVar.a)) ? false : true;
                            af9Var.a = ze9Var2;
                            af9Var.b = false;
                            af9Var.c = false;
                            af9Var.d = zI;
                        } else {
                            ze9 ze9Var3 = ze9.c;
                            ukb ukbVar2 = ((zib) lr7Var2.getValue()).c;
                            zI = (ukbVar2 == null || ukb.c(ukbVar2.a)) ? false : true;
                            af9Var.a = ze9Var3;
                            af9Var.b = false;
                            af9Var.c = false;
                            af9Var.d = zI;
                        }
                    } else if (iD == 1 && keyEvent2.getKeyCode() == 66) {
                        af9Var.b = true;
                        if (af9Var.c) {
                            af9Var.a = ze9Var;
                        }
                    }
                }
                return Boolean.FALSE;
            case 5:
                try {
                    ((Call) this.b).cancel();
                    break;
                } catch (Throwable unused) {
                }
                return kxb.a;
            case 6:
                KeyEvent keyEvent3 = ((ib6) obj).a;
                if (((km6) this.b).a() == kh5.b && keyEvent3.getKeyCode() == 4 && fee.d(keyEvent3) == 1) {
                    ((rib) this.c).d(null);
                } else {
                    zI = false;
                }
                return Boolean.valueOf(zI);
            case 7:
                vqa vqaVar = (vqa) obj;
                synchronized (xqa.c) {
                    j = xqa.e;
                    xqa.e = 1 + j;
                }
                return new jr7(j, vqaVar, (Function1) this.b, (Function1) this.c);
            case 8:
                v20 v20Var = (v20) this.b;
                Object obj2 = v20Var.c;
                oh1 oh1Var = (oh1) this.c;
                synchronized (obj2) {
                    ((ArrayList) v20Var.d).remove(oh1Var);
                }
                return kxb.a;
            case 9:
                yy2 yy2Var = (yy2) this.b;
                r67 r67Var = (r67) this.c;
                if (yy2Var == r67Var.h) {
                    r67Var.h = null;
                }
                return kxb.a;
            case 10:
                KeyEvent keyEvent4 = ((ib6) obj).a;
                k15 k15Var = (k15) this.b;
                InputDevice device = keyEvent4.getDevice();
                if (device == null || !device.supportsSource(513) || ((device.isVirtual() && keyEvent4.getSource() != 33554433) || fee.d(keyEvent4) != 2 || keyEvent4.getSource() == 257)) {
                    zI = false;
                } else if (fle.e(19, keyEvent4)) {
                    zI = ((o15) k15Var).i(5, true);
                } else if (fle.e(20, keyEvent4)) {
                    zI = ((o15) k15Var).i(6, true);
                } else if (fle.e(21, keyEvent4)) {
                    zI = ((o15) k15Var).i(3, true);
                } else if (fle.e(22, keyEvent4)) {
                    zI = ((o15) k15Var).i(4, true);
                } else if (fle.e(23, keyEvent4)) {
                    cwa cwaVar = ((km6) this.c).c;
                    if (cwaVar != null) {
                        ((xy3) cwaVar).b();
                    }
                } else {
                    zI = false;
                }
                return Boolean.valueOf(zI);
            case 11:
                xrb xrbVar = (xrb) this.b;
                xrbVar.e();
                xp3 xp3Var = xrbVar.o;
                if (xp3Var == null) {
                    xrbVar.b();
                } else {
                    try {
                        xp3Var.a();
                        zc0 zc0Var = new zc0(11);
                        xrbVar.e();
                        xp3 xp3Var2 = xrbVar.o;
                        iB = xp3Var2 != null ? xp3Var2.b(zc0Var) : 0;
                        if (xrbVar.a()) {
                            i = iB == 2 ? zc0Var.b : -1;
                            if (xrbVar.s == null) {
                                xrbVar.c();
                            }
                            ig4 ig4Var = xrbVar.s;
                            ig4Var.getClass();
                            ig4Var.e(i);
                        }
                        xrbVar.o = null;
                        xrbVar.b();
                    } catch (Throwable th) {
                        zc0 zc0Var2 = new zc0(11);
                        xrbVar.e();
                        xp3 xp3Var3 = xrbVar.o;
                        iB = xp3Var3 != null ? xp3Var3.b(zc0Var2) : 0;
                        if (xrbVar.a()) {
                            i = iB == 2 ? zc0Var2.b : -1;
                            if (xrbVar.s == null) {
                                xrbVar.c();
                            }
                            ig4 ig4Var2 = xrbVar.s;
                            ig4Var2.getClass();
                            ig4Var2.e(i);
                        }
                        xrbVar.o = null;
                        xrbVar.b();
                        throw th;
                    }
                }
                ((File) this.c).delete();
                return kxb.a;
            default:
                ((hc9) this.b).l((t4f) this.c);
                return kxb.a;
        }
    }
}
