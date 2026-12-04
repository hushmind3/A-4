package defpackage;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public class jj8 implements Externalizable {
    public boolean A1;
    public boolean C1;
    public boolean E1;
    public boolean G1;
    public boolean I1;
    public boolean K1;
    public boolean M1;
    public boolean O1;
    public boolean Q1;
    public boolean S1;
    public boolean U1;
    public boolean Y;
    public boolean Z1;
    public boolean a;
    public boolean b2;
    public boolean c;
    public boolean d2;
    public boolean e;
    public boolean f2;
    public boolean g;
    public boolean h2;
    public boolean n2;
    public boolean y1;
    public kj8 b = null;
    public kj8 d = null;
    public kj8 f = null;
    public kj8 X = null;
    public kj8 Z = null;
    public kj8 z1 = null;
    public kj8 B1 = null;
    public kj8 D1 = null;
    public kj8 F1 = null;
    public kj8 H1 = null;
    public kj8 J1 = null;
    public kj8 L1 = null;
    public kj8 N1 = null;
    public kj8 P1 = null;
    public kj8 R1 = null;
    public kj8 T1 = null;
    public kj8 V1 = null;
    public String W1 = "";
    public int X1 = 0;
    public String Y1 = "";
    public String a2 = "";
    public String c2 = "";
    public String e2 = "";
    public String g2 = "";
    public String i2 = "";
    public boolean j2 = false;
    public final ArrayList k2 = new ArrayList();
    public final ArrayList l2 = new ArrayList();
    public boolean m2 = false;
    public String o2 = "";
    public boolean p2 = false;
    public boolean q2 = false;

    public void a(String str) {
        this.W1 = str;
    }

    public void b(String str) {
        this.Y1 = str;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        if (objectInput.readBoolean()) {
            kj8 kj8Var = new kj8(1);
            kj8Var.readExternal(objectInput);
            this.a = true;
            this.b = kj8Var;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var2 = new kj8(1);
            kj8Var2.readExternal(objectInput);
            this.c = true;
            this.d = kj8Var2;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var3 = new kj8(1);
            kj8Var3.readExternal(objectInput);
            this.e = true;
            this.f = kj8Var3;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var4 = new kj8(1);
            kj8Var4.readExternal(objectInput);
            this.g = true;
            this.X = kj8Var4;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var5 = new kj8(1);
            kj8Var5.readExternal(objectInput);
            this.Y = true;
            this.Z = kj8Var5;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var6 = new kj8(1);
            kj8Var6.readExternal(objectInput);
            this.y1 = true;
            this.z1 = kj8Var6;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var7 = new kj8(1);
            kj8Var7.readExternal(objectInput);
            this.A1 = true;
            this.B1 = kj8Var7;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var8 = new kj8(1);
            kj8Var8.readExternal(objectInput);
            this.C1 = true;
            this.D1 = kj8Var8;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var9 = new kj8(1);
            kj8Var9.readExternal(objectInput);
            this.E1 = true;
            this.F1 = kj8Var9;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var10 = new kj8(1);
            kj8Var10.readExternal(objectInput);
            this.G1 = true;
            this.H1 = kj8Var10;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var11 = new kj8(1);
            kj8Var11.readExternal(objectInput);
            this.I1 = true;
            this.J1 = kj8Var11;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var12 = new kj8(1);
            kj8Var12.readExternal(objectInput);
            this.K1 = true;
            this.L1 = kj8Var12;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var13 = new kj8(1);
            kj8Var13.readExternal(objectInput);
            this.M1 = true;
            this.N1 = kj8Var13;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var14 = new kj8(1);
            kj8Var14.readExternal(objectInput);
            this.O1 = true;
            this.P1 = kj8Var14;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var15 = new kj8(1);
            kj8Var15.readExternal(objectInput);
            this.Q1 = true;
            this.R1 = kj8Var15;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var16 = new kj8(1);
            kj8Var16.readExternal(objectInput);
            this.S1 = true;
            this.T1 = kj8Var16;
        }
        if (objectInput.readBoolean()) {
            kj8 kj8Var17 = new kj8(1);
            kj8Var17.readExternal(objectInput);
            this.U1 = true;
            this.V1 = kj8Var17;
        }
        a(objectInput.readUTF());
        this.X1 = objectInput.readInt();
        b(objectInput.readUTF());
        if (objectInput.readBoolean()) {
            String utf = objectInput.readUTF();
            this.Z1 = true;
            this.a2 = utf;
        }
        if (objectInput.readBoolean()) {
            String utf2 = objectInput.readUTF();
            this.b2 = true;
            this.c2 = utf2;
        }
        if (objectInput.readBoolean()) {
            String utf3 = objectInput.readUTF();
            this.d2 = true;
            this.e2 = utf3;
        }
        if (objectInput.readBoolean()) {
            String utf4 = objectInput.readUTF();
            this.f2 = true;
            this.g2 = utf4;
        }
        if (objectInput.readBoolean()) {
            String utf5 = objectInput.readUTF();
            this.h2 = true;
            this.i2 = utf5;
        }
        this.j2 = objectInput.readBoolean();
        int i = objectInput.readInt();
        for (int i2 = 0; i2 < i; i2++) {
            fj8 fj8Var = new fj8();
            fj8Var.readExternal(objectInput);
            this.k2.add(fj8Var);
        }
        int i3 = objectInput.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            fj8 fj8Var2 = new fj8();
            fj8Var2.readExternal(objectInput);
            this.l2.add(fj8Var2);
        }
        this.m2 = objectInput.readBoolean();
        if (objectInput.readBoolean()) {
            String utf6 = objectInput.readUTF();
            this.n2 = true;
            this.o2 = utf6;
        }
        this.p2 = objectInput.readBoolean();
        this.q2 = objectInput.readBoolean();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeBoolean(this.a);
        if (this.a) {
            this.b.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.c);
        if (this.c) {
            this.d.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.e);
        if (this.e) {
            this.f.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.g);
        if (this.g) {
            this.X.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.Y);
        if (this.Y) {
            this.Z.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.y1);
        if (this.y1) {
            this.z1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.A1);
        if (this.A1) {
            this.B1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.C1);
        if (this.C1) {
            this.D1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.E1);
        if (this.E1) {
            this.F1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.G1);
        if (this.G1) {
            this.H1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.I1);
        if (this.I1) {
            this.J1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.K1);
        if (this.K1) {
            this.L1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.M1);
        if (this.M1) {
            this.N1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.O1);
        if (this.O1) {
            this.P1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.Q1);
        if (this.Q1) {
            this.R1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.S1);
        if (this.S1) {
            this.T1.writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.U1);
        if (this.U1) {
            this.V1.writeExternal(objectOutput);
        }
        objectOutput.writeUTF(this.W1);
        objectOutput.writeInt(this.X1);
        objectOutput.writeUTF(this.Y1);
        objectOutput.writeBoolean(this.Z1);
        if (this.Z1) {
            objectOutput.writeUTF(this.a2);
        }
        objectOutput.writeBoolean(this.b2);
        if (this.b2) {
            objectOutput.writeUTF(this.c2);
        }
        objectOutput.writeBoolean(this.d2);
        if (this.d2) {
            objectOutput.writeUTF(this.e2);
        }
        objectOutput.writeBoolean(this.f2);
        if (this.f2) {
            objectOutput.writeUTF(this.g2);
        }
        objectOutput.writeBoolean(this.h2);
        if (this.h2) {
            objectOutput.writeUTF(this.i2);
        }
        objectOutput.writeBoolean(this.j2);
        ArrayList arrayList = this.k2;
        int size = arrayList.size();
        objectOutput.writeInt(size);
        for (int i = 0; i < size; i++) {
            ((fj8) arrayList.get(i)).writeExternal(objectOutput);
        }
        ArrayList arrayList2 = this.l2;
        int size2 = arrayList2.size();
        objectOutput.writeInt(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            ((fj8) arrayList2.get(i2)).writeExternal(objectOutput);
        }
        objectOutput.writeBoolean(this.m2);
        objectOutput.writeBoolean(this.n2);
        if (this.n2) {
            objectOutput.writeUTF(this.o2);
        }
        objectOutput.writeBoolean(this.p2);
        objectOutput.writeBoolean(this.q2);
    }
}
