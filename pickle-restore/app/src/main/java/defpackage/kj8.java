package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public final class kj8 implements Externalizable {
    public final /* synthetic */ int a;
    public boolean b;
    public String c;
    public final ArrayList d;
    public final ArrayList e;
    public boolean f;
    public String g;

    public kj8(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.c = "";
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.g = "";
                break;
            default:
                this.c = "";
                this.d = new ArrayList();
                this.e = new ArrayList();
                this.g = "";
                break;
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        int i = this.a;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.d;
        int i2 = 0;
        switch (i) {
            case 0:
                if (objectInput.readBoolean()) {
                    String utf = objectInput.readUTF();
                    this.b = true;
                    this.c = utf;
                }
                int i3 = objectInput.readInt();
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(Integer.valueOf(objectInput.readInt()));
                }
                int i5 = objectInput.readInt();
                while (i2 < i5) {
                    arrayList.add(Integer.valueOf(objectInput.readInt()));
                    i2++;
                }
                if (objectInput.readBoolean()) {
                    String utf2 = objectInput.readUTF();
                    this.f = true;
                    this.g = utf2;
                }
                break;
            default:
                if (objectInput.readBoolean()) {
                    String utf3 = objectInput.readUTF();
                    this.b = true;
                    this.c = utf3;
                }
                int i6 = objectInput.readInt();
                for (int i7 = 0; i7 < i6; i7++) {
                    arrayList2.add(Integer.valueOf(objectInput.readInt()));
                }
                int i8 = objectInput.readInt();
                while (i2 < i8) {
                    arrayList.add(Integer.valueOf(objectInput.readInt()));
                    i2++;
                }
                if (objectInput.readBoolean()) {
                    String utf4 = objectInput.readUTF();
                    this.f = true;
                    this.g = utf4;
                }
                break;
        }
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        int i = this.a;
        int i2 = 0;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.d;
        switch (i) {
            case 0:
                objectOutput.writeBoolean(this.b);
                if (this.b) {
                    objectOutput.writeUTF(this.c);
                }
                int size = arrayList2.size();
                objectOutput.writeInt(size);
                for (int i3 = 0; i3 < size; i3++) {
                    objectOutput.writeInt(((Integer) arrayList2.get(i3)).intValue());
                }
                int size2 = arrayList.size();
                objectOutput.writeInt(size2);
                while (i2 < size2) {
                    objectOutput.writeInt(((Integer) arrayList.get(i2)).intValue());
                    i2++;
                }
                objectOutput.writeBoolean(this.f);
                if (this.f) {
                    objectOutput.writeUTF(this.g);
                }
                break;
            default:
                objectOutput.writeBoolean(this.b);
                if (this.b) {
                    objectOutput.writeUTF(this.c);
                }
                int size3 = arrayList2.size();
                objectOutput.writeInt(size3);
                for (int i4 = 0; i4 < size3; i4++) {
                    objectOutput.writeInt(((Integer) arrayList2.get(i4)).intValue());
                }
                int size4 = arrayList.size();
                objectOutput.writeInt(size4);
                while (i2 < size4) {
                    objectOutput.writeInt(((Integer) arrayList.get(i2)).intValue());
                    i2++;
                }
                objectOutput.writeBoolean(this.f);
                if (this.f) {
                    objectOutput.writeUTF(this.g);
                }
                break;
        }
    }
}
