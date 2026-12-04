package defpackage;

import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2cd01bb71111a54e47e3331585297cef84bf799acf26aeb51b4d826a7e791229 */
/* JADX INFO: loaded from: classes.dex */
public final class c54 implements Closeable {
    public BufferedWriter Y;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public int y1;
    public long X = 0;
    public final LinkedHashMap Z = new LinkedHashMap(0, 0.75f, true);
    public long z1 = 0;
    public final ThreadPoolExecutor A1 = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new x44());
    public final w44 B1 = new w44(this, 0);
    public final int e = 1;
    public final int g = 1;
    public final long f = 262144000;

    public c54(File file) {
        this.a = file;
        this.b = new File(file, "journal");
        this.c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
    }

    public static void C(File file, File file2, boolean z) throws IOException {
        if (z) {
            f(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void f(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void i(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static c54 s(File file) throws IOException {
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                C(file2, file3, false);
            }
        }
        c54 c54Var = new c54(file);
        if (c54Var.b.exists()) {
            try {
                c54Var.u();
                c54Var.t();
                return c54Var;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                c54Var.close();
                h1c.a(c54Var.a);
            }
        }
        file.mkdirs();
        c54 c54Var2 = new c54(file);
        c54Var2.B();
        return c54Var2;
    }

    public final synchronized void B() {
        try {
            BufferedWriter bufferedWriter = this.Y;
            if (bufferedWriter != null) {
                a(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.c), h1c.a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (y44 y44Var : this.Z.values()) {
                    if (y44Var.f != null) {
                        bufferedWriter2.write("DIRTY " + y44Var.a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + y44Var.a + y44Var.a() + '\n');
                    }
                }
                a(bufferedWriter2);
                if (this.b.exists()) {
                    C(this.b, this.d, true);
                }
                C(this.c, this.b, false);
                this.d.delete();
                this.Y = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), h1c.a));
            } catch (Throwable th) {
                a(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void D() {
        while (this.X > this.f) {
            String str = (String) ((Map.Entry) this.Z.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.Y == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    y44 y44Var = (y44) this.Z.get(str);
                    if (y44Var != null && y44Var.f == null) {
                        for (int i = 0; i < this.g; i++) {
                            File file = y44Var.c[i];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j = this.X;
                            long[] jArr = y44Var.b;
                            this.X = j - jArr[i];
                            jArr[i] = 0;
                        }
                        this.y1++;
                        this.Y.append((CharSequence) "REMOVE");
                        this.Y.append(' ');
                        this.Y.append((CharSequence) str);
                        this.Y.append('\n');
                        this.Z.remove(str);
                        if (p()) {
                            this.A1.submit(this.B1);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void c(v20 v20Var, boolean z) {
        y44 y44Var = (y44) v20Var.c;
        if (y44Var.f != v20Var) {
            throw new IllegalStateException();
        }
        if (z && !y44Var.e) {
            for (int i = 0; i < this.g; i++) {
                if (!((boolean[]) v20Var.d)[i]) {
                    v20Var.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!y44Var.d[i].exists()) {
                    v20Var.a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.g; i2++) {
            File file = y44Var.d[i2];
            if (!z) {
                f(file);
            } else if (file.exists()) {
                File file2 = y44Var.c[i2];
                file.renameTo(file2);
                long j = y44Var.b[i2];
                long length = file2.length();
                y44Var.b[i2] = length;
                this.X = (this.X - j) + length;
            }
        }
        this.y1++;
        y44Var.f = null;
        if (y44Var.e || z) {
            y44Var.e = true;
            this.Y.append((CharSequence) "CLEAN");
            this.Y.append(' ');
            this.Y.append((CharSequence) y44Var.a);
            this.Y.append((CharSequence) y44Var.a());
            this.Y.append('\n');
            if (z) {
                this.z1++;
            }
        } else {
            this.Z.remove(y44Var.a);
            this.Y.append((CharSequence) "REMOVE");
            this.Y.append(' ');
            this.Y.append((CharSequence) y44Var.a);
            this.Y.append('\n');
        }
        i(this.Y);
        if (this.X > this.f || p()) {
            this.A1.submit(this.B1);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.Y == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.Z.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v20 v20Var = ((y44) obj).f;
                if (v20Var != null) {
                    v20Var.a();
                }
            }
            D();
            a(this.Y);
            this.Y = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final v20 h(String str) {
        synchronized (this) {
            try {
                if (this.Y == null) {
                    throw new IllegalStateException("cache is closed");
                }
                y44 y44Var = (y44) this.Z.get(str);
                if (y44Var == null) {
                    y44Var = new y44(this, str);
                    this.Z.put(str, y44Var);
                } else if (y44Var.f != null) {
                    return null;
                }
                v20 v20Var = new v20(this, y44Var);
                y44Var.f = v20Var;
                this.Y.append((CharSequence) "DIRTY");
                this.Y.append(' ');
                this.Y.append((CharSequence) str);
                this.Y.append('\n');
                i(this.Y);
                return v20Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized p87 l(String str) {
        if (this.Y == null) {
            throw new IllegalStateException("cache is closed");
        }
        y44 y44Var = (y44) this.Z.get(str);
        if (y44Var == null) {
            return null;
        }
        if (!y44Var.e) {
            return null;
        }
        for (File file : y44Var.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.y1++;
        this.Y.append((CharSequence) "READ");
        this.Y.append(' ');
        this.Y.append((CharSequence) str);
        this.Y.append('\n');
        if (p()) {
            this.A1.submit(this.B1);
        }
        return new p87(y44Var.c, 18);
    }

    public final boolean p() {
        int i = this.y1;
        return i >= 2000 && i >= this.Z.size();
    }

    public final void t() throws IOException {
        f(this.c);
        Iterator it = this.Z.values().iterator();
        while (it.hasNext()) {
            y44 y44Var = (y44) it.next();
            v20 v20Var = y44Var.f;
            int i = this.g;
            int i2 = 0;
            if (v20Var == null) {
                while (i2 < i) {
                    this.X += y44Var.b[i2];
                    i2++;
                }
            } else {
                y44Var.f = null;
                while (i2 < i) {
                    f(y44Var.c[i2]);
                    f(y44Var.d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final void u() {
        File file = this.b;
        r3b r3bVar = new r3b(new FileInputStream(file), h1c.a);
        try {
            String strA = r3bVar.a();
            String strA2 = r3bVar.a();
            String strA3 = r3bVar.a();
            String strA4 = r3bVar.a();
            String strA5 = r3bVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.e).equals(strA3) || !Integer.toString(this.g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    z(r3bVar.a());
                    i++;
                } catch (EOFException unused) {
                    this.y1 = i - this.Z.size();
                    if (r3bVar.e == -1) {
                        B();
                    } else {
                        this.Y = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), h1c.a));
                    }
                    try {
                        r3bVar.close();
                        return;
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                r3bVar.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void z(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            cp4.n("unexpected journal line: ".concat(str));
            return;
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        LinkedHashMap linkedHashMap = this.Z;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        y44 y44Var = (y44) linkedHashMap.get(strSubstring);
        if (y44Var == null) {
            y44Var = new y44(this, strSubstring);
            linkedHashMap.put(strSubstring, y44Var);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                y44Var.f = new v20(this, y44Var);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                cp4.n("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        y44Var.e = true;
        y44Var.f = null;
        if (strArrSplit.length != y44Var.g.g) {
            cp4.o(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                y44Var.b[i2] = Long.parseLong(strArrSplit[i2]);
            } catch (NumberFormatException unused) {
                cp4.o(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }
}
