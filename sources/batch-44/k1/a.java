package k1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: FilePrinter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements j1.b {
    public final String a;
    public final n1.b b;
    public final l1.a c;
    public final m1.a d;
    public x0.b e;
    public e f;
    public volatile d g;

    /* JADX INFO: compiled from: FilePrinter.java */
    public static class b {
        public String a;
        public n1.b b;
        public l1.a c;
        public m1.a d;
        public x0.b e;

        public b b(n1.b bVar) {
            this.b = bVar;
            return this;
        }

        public final void c() {
            if (this.b == null) {
                this.b = h1.a.e();
            }
            if (this.c == null) {
                this.c = h1.a.b();
            }
            if (this.d == null) {
                this.d = h1.a.d();
            }
            if (this.e == null) {
                this.e = h1.a.f();
            }
        }

        public b d(x0.b bVar) {
            this.e = bVar;
            return this;
        }

        public b(String str) {
            this.a = str;
        }

        public a a() {
            c();
            return new a(this);
        }
    }

    /* JADX INFO: compiled from: FilePrinter.java */
    public class d implements Runnable {
        public BlockingQueue<c> a;
        public volatile boolean b;

        public d() {
            this.a = new LinkedBlockingQueue();
        }

        public boolean c() {
            boolean z;
            synchronized (this) {
                z = this.b;
            }
            return z;
        }

        public void d() {
            synchronized (this) {
                new Thread(this).start();
                this.b = true;
            }
        }

        public void a(c cVar) {
            try {
                this.a.put(cVar);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    c cVarTake = this.a.take();
                    if (cVarTake == null) {
                        return;
                    } else {
                        a.this.f(cVarTake.a, cVarTake.b, cVarTake.c, cVarTake.d);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    synchronized (this) {
                        this.b = false;
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FilePrinter.java */
    public class e {
        public String a;
        public File b;
        public BufferedWriter c;

        public e() {
        }

        public void a(String str) {
            try {
                this.c.write(str);
                this.c.newLine();
                this.c.flush();
            } catch (IOException unused) {
            }
        }

        public boolean b() {
            BufferedWriter bufferedWriter = this.c;
            if (bufferedWriter == null) {
                return true;
            }
            try {
                bufferedWriter.close();
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                return false;
            } finally {
                this.c = null;
                this.a = null;
                this.b = null;
            }
        }

        public File c() {
            return this.b;
        }

        public String d() {
            return this.a;
        }

        public boolean e() {
            return this.c != null;
        }

        public boolean f(String str) {
            this.a = str;
            File file = new File(a.this.a, str);
            this.b = file;
            if (!file.exists()) {
                try {
                    File parentFile = this.b.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    this.b.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                    this.a = null;
                    this.b = null;
                    return false;
                }
            }
            try {
                this.c = new BufferedWriter(new FileWriter(this.b, true));
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
                this.a = null;
                this.b = null;
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: FilePrinter.java */
    public static class c {
        public long a;
        public int b;
        public String c;
        public String d;

        public c(long j2, int i, String str, String str2) {
            this.a = j2;
            this.b = i;
            this.c = str;
            this.d = str2;
        }
    }

    public final void d() {
        File file = new File(this.a);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public final void e() {
        File[] fileArrListFiles = new File(this.a).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.d.a(file)) {
                file.delete();
            }
        }
    }

    public final void f(long j2, int i, String str, String str2) {
        String strD = this.f.d();
        if (strD == null || this.b.isFileNameChangeable()) {
            String strGenerateFileName = this.b.generateFileName(i, System.currentTimeMillis());
            if (strGenerateFileName == null || strGenerateFileName.trim().length() == 0) {
                throw new IllegalArgumentException("File name should not be empty.");
            }
            if (!strGenerateFileName.equals(strD)) {
                if (this.f.e()) {
                    this.f.b();
                }
                e();
                if (!this.f.f(strGenerateFileName)) {
                    return;
                } else {
                    strD = strGenerateFileName;
                }
            }
        }
        File fileC = this.f.c();
        if (this.c.a(fileC)) {
            this.f.b();
            File file = new File(this.a, strD + ".bak");
            if (file.exists()) {
                file.delete();
            }
            fileC.renameTo(file);
            if (!this.f.f(strD)) {
                return;
            }
        }
        this.f.a(this.e.flatten(j2, i, str, str2).toString());
    }

    public a(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = new e();
        this.g = new d();
        d();
    }

    public void a(int i, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.g.c()) {
            this.g.d();
        }
        this.g.a(new c(jCurrentTimeMillis, i, str, str2));
    }
}
