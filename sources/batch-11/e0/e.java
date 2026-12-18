package e0;

import d0.j;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: LruDiskUsage.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class e implements e0.a {
    public final ExecutorService a = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: LruDiskUsage.java */
    public class a implements Callable<Void> {
        public final File a;

        public a(File file) {
            this.a = file;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            e.this.e(this.a);
            return null;
        }
    }

    public abstract boolean b(File file, long j, int i);

    public void a(File file) throws IOException {
        this.a.submit(new a(file));
    }

    public final long d(List<File> list) {
        Iterator<File> it = list.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += it.next().length();
        }
        return length;
    }

    public final void e(File file) throws IOException {
        d.e(file);
        f(d.a(file.getParentFile()));
    }

    public final void f(List<File> list) {
        long jD = d(list);
        int size = list.size();
        for (File file : list) {
            if (!b(file, jD, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    jD -= length;
                    j.c("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    j.b("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
