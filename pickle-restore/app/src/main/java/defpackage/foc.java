package defpackage;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class foc extends ju4 {
    public String a;
    public List b;
    public AutocompleteSessionToken c;
    public CancellationToken d;

    @Override // defpackage.ju4
    public final n1d b() {
        List list;
        String str = this.a;
        if (str != null && (list = this.b) != null) {
            return new n1d(str, list, this.c, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" placeId");
        }
        if (this.b == null) {
            sb.append(" placeFields");
        }
        in3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
