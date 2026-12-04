package defpackage;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class d6b extends wf6 implements kotlin.jvm.functions.Function2<Object, Object, Object> {
    public final /* synthetic */ int a;
    public final /* synthetic */ e6b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6b(e6b e6bVar, int i) {
        super(2);
        this.a = i;
        this.b = e6bVar;
    }

    @Override // defpackage.q75
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        kxb kxbVar = kxb.a;
        e6b e6bVar = this.b;
        switch (i) {
            case 0:
                e6bVar.a().b = (l33) obj2;
                break;
            case 1:
                mh6 mh6VarA = e6bVar.a();
                ((yg6) obj).d0(new ih6(mh6VarA, (kotlin.jvm.functions.Function2<Object, Object, Object>) obj2, mh6VarA.D1));
                break;
            default:
                yg6 yg6Var = (yg6) obj;
                h6b h6bVar = e6bVar.a;
                mh6 mh6Var = yg6Var.V1;
                if (mh6Var == null) {
                    mh6Var = new mh6(yg6Var, h6bVar);
                    yg6Var.V1 = mh6Var;
                }
                e6bVar.b = mh6Var;
                e6bVar.a().h();
                mh6 mh6VarA2 = e6bVar.a();
                if (mh6VarA2.c != h6bVar) {
                    mh6VarA2.c = h6bVar;
                    mh6VarA2.j(false);
                    yg6.W(mh6VarA2.a, false, 7);
                }
                break;
        }
        return kxbVar;
    }
}
