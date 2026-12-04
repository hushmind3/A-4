package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class ek implements xq2 {
    public final Context a;
    public ClipboardManager b;

    public ek(Context context) {
        this.a = context;
    }

    public final ClipboardManager a() {
        ClipboardManager clipboardManager = this.b;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = this.a.getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.b = clipboardManager2;
        return clipboardManager2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c0  */
    public final void b(ou ouVar) {
        ClipboardManager clipboardManagerA = a();
        List list = ouVar.c;
        vj4 vj4Var = vj4.a;
        List list2 = list == null ? vj4Var : list;
        CharSequence charSequence = ouVar.b;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            p87 p87Var = new p87(21, false);
            p87Var.b = Parcel.obtain();
            if (list == null) {
                list = vj4Var;
            }
            int size = list.size();
            int i = 0;
            while (i < size) {
                nu nuVar = (nu) list.get(i);
                ywa ywaVar = (ywa) nuVar.a;
                int i2 = nuVar.b;
                int i3 = nuVar.c;
                ((Parcel) p87Var.b).recycle();
                p87Var.b = Parcel.obtain();
                bjb bjbVar = ywaVar.a;
                long j = ywaVar.l;
                long j2 = ywaVar.h;
                long j3 = ywaVar.b;
                List list3 = list;
                int i4 = size;
                long jA = bjbVar.a();
                SpannableString spannableString2 = spannableString;
                int i5 = i;
                long j4 = gt2.j;
                if (!pvb.a(jA, j4)) {
                    p87Var.q((byte) 1);
                    p87Var.u(ywaVar.a.a());
                }
                long j5 = olb.c;
                byte b = 2;
                if (!olb.a(j3, j5)) {
                    p87Var.q((byte) 2);
                    p87Var.s(j3);
                }
                m35 m35Var = ywaVar.c;
                if (m35Var != null) {
                    p87Var.q((byte) 3);
                    ((Parcel) p87Var.b).writeInt(m35Var.a);
                }
                i35 i35Var = ywaVar.d;
                if (i35Var != null) {
                    int i6 = i35Var.a;
                    p87Var.q((byte) 4);
                    p87Var.q((i6 != 0 && i6 == 1) ? (byte) 1 : (byte) 0);
                }
                j35 j35Var = ywaVar.e;
                if (j35Var != null) {
                    int i7 = j35Var.a;
                    p87Var.q((byte) 5);
                    if (i7 == 0) {
                        b = 0;
                    } else if (i7 == 65535) {
                        b = 1;
                    } else if (i7 != 1) {
                        if (i7 == 2) {
                            b = 3;
                        } else {
                            b = 0;
                        }
                    }
                    p87Var.q(b);
                }
                String str = ywaVar.g;
                if (str != null) {
                    p87Var.q((byte) 6);
                    ((Parcel) p87Var.b).writeString(str);
                }
                if (!olb.a(j2, j5)) {
                    p87Var.q((byte) 7);
                    p87Var.s(j2);
                }
                sp0 sp0Var = ywaVar.i;
                if (sp0Var != null) {
                    float f = sp0Var.a;
                    p87Var.q((byte) 8);
                    p87Var.r(f);
                }
                cjb cjbVar = ywaVar.j;
                if (cjbVar != null) {
                    p87Var.q((byte) 9);
                    p87Var.r(cjbVar.a);
                    p87Var.r(cjbVar.b);
                }
                if (!pvb.a(j, j4)) {
                    p87Var.q((byte) 10);
                    p87Var.u(j);
                }
                mhb mhbVar = ywaVar.m;
                if (mhbVar != null) {
                    p87Var.q((byte) 11);
                    ((Parcel) p87Var.b).writeInt(mhbVar.a);
                }
                yia yiaVar = ywaVar.n;
                if (yiaVar != null) {
                    p87Var.q((byte) 12);
                    p87Var.u(yiaVar.a);
                    long j6 = yiaVar.b;
                    p87Var.r(Float.intBitsToFloat((int) (j6 >> 32)));
                    p87Var.r(Float.intBitsToFloat((int) (j6 & 4294967295L)));
                    p87Var.r(yiaVar.c);
                }
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) p87Var.b).marshall(), 0)), i2, i3, 33);
                i = i5 + 1;
                spannableString = spannableString2;
                list = list3;
                size = i4;
            }
            charSequence = spannableString;
        }
        clipboardManagerA.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
