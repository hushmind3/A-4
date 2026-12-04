package defpackage;

import android.content.Context;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionKt;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreen;
import com.stytch.sdk.ui.b2c.screens.OTPConfirmationScreenViewModel;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreen;
import com.stytch.sdk.ui.b2c.screens.PasswordResetSentScreenViewModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jl6 implements kotlin.jvm.functions.Function0<Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jl6(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01cf A[LOOP:2: B:70:0x019b->B:80:0x01cf, LOOP_END] */
    @Override // defpackage.b75
    public final Object invoke() {
        String strF;
        c53 c53Var;
        int i = 7;
        boolean z = true;
        kotlin.coroutines.Continuation<Object> lc3Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                return new il6((xr9) this.b, wj4.a, (ur9) this.c);
            case 1:
                return MFAEnrollmentSelectionKt.MFAEnrollmentSelectionScreenComposable$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2((Function1) this.b, (MfaMethod) this.c);
            case 2:
                ((Function1) this.b).invoke((ug7) this.c);
                return kxb.a;
            case 3:
                ((Function1) ((androidx.compose.runtime.MutableState<Object>) this.c).getValue()).invoke((uw2) this.b);
                return kxb.a;
            case 4:
                kotlin.jvm.functions.Function0<Object> b75Var = (kotlin.jvm.functions.Function0<Object>) this.b;
                jg7 jg7Var = (jg7) this.c;
                b75Var.invoke();
                jg7Var.j.invoke();
                return kxb.a;
            case 5:
                tka tkaVar = (tka) this.b;
                kotlinx.coroutines.CoroutineScope ye3Var = (kotlinx.coroutines.CoroutineScope) this.c;
                if (((Boolean) ((Function1) tkaVar.d.d).invoke(vka.c)).booleanValue()) {
                    qce.f(ye3Var, null, null, new hk7(tkaVar, lc3Var, i), 3);
                }
                return Boolean.TRUE;
            case 6:
                androidx.compose.runtime.MutableState<Object> lr7Var = (androidx.compose.runtime.MutableState<Object>) this.b;
                qw7 qw7Var = (qw7) this.c;
                Iterable iterable = (Iterable) lr7Var.getValue();
                if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                    z = false;
                } else {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((qw7) it.next()).c.equals(qw7Var.c)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 7:
                aq5 aq5Var = (aq5) this.b;
                d69 d69Var = (d69) this.c;
                if (((p80) aq5Var.d).get() == 0) {
                    d69Var.invoke();
                }
                return kxb.a;
            case 8:
                return OTPConfirmationScreen.Content$lambda$5$lambda$4((OTPConfirmationScreenViewModel) this.b, (OTPConfirmationScreen) this.c);
            case 9:
                return z7e.f((String) this.b, n4b.h, new SerialDescriptor[0], new im7((kc3) this.c, 4));
            case 10:
                return (b) ((Function1) this.b).invoke((q48) this.c);
            case 11:
                lz4 lz4Var = (lz4) this.b;
                String str = ((y48) this.c).c;
                y48 y48Var = lz4Var.b;
                if (x16.d(y48Var != null ? y48Var.c : null, str)) {
                    lz4Var.b = null;
                    lz4Var.c = false;
                    by8.q((era) lz4Var.a, 1);
                }
                return kxb.a;
            case 12:
                return PasswordResetSentScreen.Content$lambda$5$lambda$4((PasswordResetSentScreenViewModel) this.b, (PasswordResetSentScreen) this.c);
            case 13:
                si8 si8Var = (si8) this.b;
                String str2 = (String) this.c;
                y10.b.getClass();
                return (b) bb7.h(str2, si8Var.b(y10.c));
            case 14:
                ((hz5) this.b).a.h((String) ((zk7) this.c).c, f86.a(Boolean.FALSE), null);
                return kxb.a;
            case 15:
                ((r13) this.b).d = (kotlin.jvm.functions.Function2<Object, Object, Object>) this.c;
                return kxb.a;
            case 16:
                return new File(((Context) this.b).getApplicationContext().getFilesDir(), "datastore/".concat(((String) ((hl6) this.c).c).concat(".preferences_pb")));
            case 17:
                er7 er7Var = (er7) this.b;
                q33 q33Var = (q33) this.c;
                Object[] objArr = er7Var.b;
                long[] jArr = er7Var.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j = jArr[i3];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j) < 128) {
                                    q33Var.z(objArr[(i3 << 3) + i5]);
                                }
                                j >>= 8;
                            }
                            if (i4 == 8) {
                                if (i3 != length) {
                                    i3++;
                                }
                            }
                        } else if (i3 != length) {
                            i3++;
                        }
                    }
                }
                return kxb.a;
            case 18:
                v89 v89Var = (v89) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                v89Var.getClass();
                Matcher matcher = v89Var.a.matcher(charSequence);
                matcher.getClass();
                return xn0.d(matcher, 0, charSequence);
            case 19:
                aia aiaVar = (aia) this.b;
                o10 o10Var = (o10) this.c;
                if (aiaVar == null || (c53Var = aiaVar.d) == null) {
                    strF = (String) o10Var.N0.e;
                    if (strF.length() == 0) {
                        strF = k83.f();
                    }
                } else {
                    strF = k83.h(c53Var);
                }
                return f86.c(strF);
            case 20:
                ((qi9[]) this.b)[0] = (qi9) this.c;
                return kxb.a;
            case 21:
                ((o10) this.b).n0.w((String) this.c);
                return kxb.a;
            case cx6.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((Function1) this.b).invoke(((qz9) this.c).a);
                return kxb.a;
            case cx6.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((androidx.compose.runtime.MutableState<Object>) this.b).setValue((Boolean) this.c);
                return kxb.a;
            case cx6.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                androidx.compose.runtime.MutableState<Object> lr7Var2 = (androidx.compose.runtime.MutableState<Object>) this.b;
                pz9 pz9Var = (pz9) this.c;
                Iterable iterable2 = (Iterable) lr7Var2.getValue();
                if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = iterable2.iterator();
                    while (it2.hasNext()) {
                        if (x16.d(((pz9) it2.next()).a, pz9Var.a)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case cx6.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                wv9 wv9Var = (wv9) this.b;
                tu9 tu9Var = (tu9) this.c;
                ArrayList arrayList = wv9Var.k;
                List listO0 = zs2.o0(arrayList);
                arrayList.clear();
                Iterator it3 = listO0.iterator();
                while (it3.hasNext()) {
                    ((yy2) ((xy2) ((vb8) it3.next()).b)).S(Boolean.FALSE);
                }
                if (tu9Var != null) {
                    tu9Var.j.remove(wv9Var);
                    tu9Var.q();
                }
                return kxb.a;
            case cx6.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((dl2[]) this.b)[0] = (dl2) this.c;
                return kxb.a;
            case cx6.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return z7e.f((String) this.b, qp8.f, new SerialDescriptor[0], new o2a((p2a) this.c, i2));
            case cx6.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                yaa yaaVar = (yaa) this.b;
                long j2 = ((qw5) ((androidx.compose.runtime.MutableState<Object>) this.c).getValue()).a;
                aaa aaaVarF = yaaVar.f();
                long jE = 9205357640488583168L;
                if (aaaVarF != null) {
                    ih5 ih5VarE = yaaVar.e();
                    int i6 = ih5VarE == null ? -1 : zaa.a[ih5VarE.ordinal()];
                    if (i6 != -1) {
                        if (i6 == 1) {
                            jE = tn1.e(yaaVar, j2, aaaVarF.a);
                        } else {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    d21.g();
                                    return null;
                                }
                                in3.j("SelectionContainer does not support cursor");
                                return null;
                            }
                            jE = tn1.e(yaaVar, j2, aaaVarF.b);
                        }
                    }
                }
                return new b28(jE);
            default:
                qce.f(((aia) this.b).a.c, null, null, new d8((g8) this.c, lc3Var, 6), 3);
                return kxb.a;
        }
    }
}
