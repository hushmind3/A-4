package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes2.dex */
public class ea6 extends xv4 {
    @Override // defpackage.xv4
    public final pna B(ne8 ne8Var, boolean z) throws IOException {
        ne8Var.getClass();
        if (!z || !p(ne8Var)) {
            return new s70(1, new FileOutputStream(ne8Var.toFile(), false), new jnb());
        }
        throw new IOException(ne8Var + " already exists.");
    }

    @Override // defpackage.xv4
    public final owa C(ne8 ne8Var) {
        ne8Var.getClass();
        return new t70(new FileInputStream(ne8Var.toFile()), jnb.d);
    }

    @Override // defpackage.xv4
    public final pna a(ne8 ne8Var) {
        return new s70(1, new FileOutputStream(ne8Var.toFile(), true), new jnb());
    }

    @Override // defpackage.xv4
    public void c(ne8 ne8Var, ne8 ne8Var2) throws IOException {
        ne8Var2.getClass();
        if (ne8Var.toFile().renameTo(ne8Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + ne8Var + " to " + ne8Var2);
    }

    @Override // defpackage.xv4
    public final void h(ne8 ne8Var) throws IOException {
        ne8Var.getClass();
        if (ne8Var.toFile().mkdir()) {
            return;
        }
        gv3 gv3VarU = u(ne8Var);
        if (gv3VarU == null || !gv3VarU.c) {
            o1c.h(ne8Var, "failed to create directory: ");
        }
    }

    @Override // defpackage.xv4
    public final void i(ne8 ne8Var) throws IOException {
        ne8Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = ne8Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        o1c.h(ne8Var, "failed to delete ");
    }

    @Override // defpackage.xv4
    public final List s(ne8 ne8Var) throws IOException {
        ne8Var.getClass();
        File file = ne8Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                o1c.h(ne8Var, "failed to list ");
                return null;
            }
            cp4.g(ne8Var, "no such file: ");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(ne8Var.e(str));
        }
        dt2.s(arrayList);
        return arrayList;
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // defpackage.xv4
    public gv3 u(ne8 ne8Var) {
        ne8Var.getClass();
        File file = ne8Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new gv3(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    @Override // defpackage.xv4
    public final da6 z(ne8 ne8Var) {
        return new da6(new RandomAccessFile(ne8Var.toFile(), "r"));
    }
}
