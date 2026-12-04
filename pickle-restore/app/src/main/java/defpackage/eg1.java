package defpackage;

import android.content.Intent;
import com.pickle.client.app.MainActivity;
import com.pickle.client.app.PickleApplication;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class eg1 extends h9b implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ Object X;
    public Serializable Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a;
    public Object b;
    public int c;
    public /* synthetic */ Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(tk8 tk8Var, String str, vk8 vk8Var, js0 js0Var, hz5 hz5Var, i80 i80Var, eo4 eo4Var, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 4;
        this.b = tk8Var;
        this.e = str;
        this.f = vk8Var;
        this.g = js0Var;
        this.d = hz5Var;
        this.X = i80Var;
        this.Z = eo4Var;
    }

    @Override // defpackage.xo0
    public final kotlin.coroutines.Continuation create(Object obj, kotlin.coroutines.Continuation lc3Var) {
        int i = this.a;
        Object obj2 = this.Z;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                eg1 eg1Var = new eg1((fg1) obj3, (String) this.Y, (xj) obj2, lc3Var, 0);
                eg1Var.d = obj;
                return eg1Var;
            case 1:
                eg1 eg1Var2 = new eg1((kotlin.jvm.functions.Function0<Object>) obj3, (ArrayList) this.Y, (ao1) obj2, lc3Var, 1);
                eg1Var2.d = obj;
                return eg1Var2;
            case 2:
                eg1 eg1Var3 = new eg1((byte[]) this.e, (kp1) this.f, (v36) this.g, (z79) this.b, (hl5) obj3, (String) this.Y, (el5) obj2, lc3Var);
                eg1Var3.d = obj;
                return eg1Var3;
            case 3:
                eg1 eg1Var4 = new eg1((PickleApplication) this.g, (MainActivity) obj3, (u79) this.Y, (Intent) obj2, lc3Var);
                eg1Var4.d = obj;
                return eg1Var4;
            default:
                return new eg1((tk8) this.b, (String) this.e, (vk8) this.f, (js0) this.g, (hz5) this.d, (i80) obj3, (eo4) obj2, lc3Var);
        }
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kotlin.Unit kxbVar = kotlin.Unit.INSTANCE;
        switch (i) {
            case 0:
                return ((eg1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 1:
                return ((eg1) create((qu8) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 2:
                return ((eg1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            case 3:
                return ((eg1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
            default:
                return ((eg1) create((kotlinx.coroutines.CoroutineScope) obj, (kotlin.coroutines.Continuation) obj2)).invokeSuspend(kxbVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0638 A[Catch: all -> 0x05cc, TRY_ENTER, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:222:0x0647 A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:225:0x065a A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0671 A[Catch: all -> 0x05cc, TRY_ENTER, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:230:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:233:0x06b0 A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:234:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:237:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:240:0x06ee A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:242:0x0708 A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0711 A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:248:0x071a A[Catch: all -> 0x05cc, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0723 A[Catch: all -> 0x05cc, TRY_LEAVE, TryCatch #1 {all -> 0x05cc, blocks: (B:212:0x05ba, B:238:0x06ea, B:220:0x0638, B:222:0x0647, B:223:0x0654, B:225:0x065a, B:226:0x0667, B:229:0x0671, B:231:0x06aa, B:233:0x06b0, B:235:0x06d6, B:240:0x06ee, B:242:0x0708, B:243:0x070b, B:245:0x0711, B:246:0x0714, B:248:0x071a, B:249:0x071d, B:251:0x0723), top: B:259:0x05ba }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [s66] */
    /* JADX WARN: Type inference failed for: r0v12, types: [s66] */
    /* JADX WARN: Type inference failed for: r0v6, types: [qu3, s66] */
    /* JADX WARN: Type inference failed for: r0v8, types: [qu3, s66] */
    /* JADX WARN: Type inference failed for: r11v3, types: [lc3, xj] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54 */
    /* JADX WARN: Type inference failed for: r31v2, types: [lc3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:236:0x06e7 -> B:238:0x06ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.xo0
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instruction units count: 1864
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eg1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(PickleApplication pickleApplication, MainActivity mainActivity, u79 u79Var, Intent intent, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 3;
        this.g = pickleApplication;
        this.X = mainActivity;
        this.Y = u79Var;
        this.Z = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg1(Object obj, Serializable serializable, Object obj2, kotlin.coroutines.Continuation lc3Var, int i) {
        super(2, lc3Var);
        this.a = i;
        this.X = obj;
        this.Y = serializable;
        this.Z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg1(byte[] bArr, kp1 kp1Var, v36 v36Var, z79 z79Var, hl5 hl5Var, String str, el5 el5Var, kotlin.coroutines.Continuation lc3Var) {
        super(2, lc3Var);
        this.a = 2;
        this.e = bArr;
        this.f = kp1Var;
        this.g = v36Var;
        this.b = z79Var;
        this.X = hl5Var;
        this.Y = str;
        this.Z = el5Var;
    }
}
