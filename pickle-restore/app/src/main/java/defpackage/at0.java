package defpackage;

import android.content.DialogInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class at0 implements DialogInterface.OnClickListener {
    public final WeakReference a;

    public at0(bt0 bt0Var) {
        this.a = new WeakReference(bt0Var);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        WeakReference weakReference = this.a;
        if (weakReference.get() != null) {
            ((bt0) weakReference.get()).b(true);
        }
    }
}
