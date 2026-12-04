package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends k {
    @Override // com.google.protobuf.k
    public final l a(Object obj) {
        e eVar = (e) obj;
        l lVar = eVar.unknownFields;
        if (lVar != l.f) {
            return lVar;
        }
        l lVarC = l.c();
        eVar.unknownFields = lVarC;
        return lVarC;
    }
}
