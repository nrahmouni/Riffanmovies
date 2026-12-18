package j7;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: FileDownloadTaskLauncher.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class q {
    public final b a = new b();

    /* JADX INFO: compiled from: FileDownloadTaskLauncher.java */
    public static class a {
        public static final q a = new q();

        static {
            p7.c.a().c(new b0());
        }
    }

    /* JADX INFO: compiled from: FileDownloadTaskLauncher.java */
    public static class b {
        public ThreadPoolExecutor a;
        public LinkedBlockingQueue<Runnable> b;

        public void a(y.b bVar) {
            this.a.execute(new c(bVar));
        }

        public final void b() {
            LinkedBlockingQueue<Runnable> linkedBlockingQueue = new LinkedBlockingQueue<>();
            this.b = linkedBlockingQueue;
            this.a = t7.b.b(3, linkedBlockingQueue, "LauncherTask");
        }

        public b() {
            b();
        }
    }

    /* JADX INFO: compiled from: FileDownloadTaskLauncher.java */
    public static class c implements Runnable {
        public final y.b a;
        public boolean b = false;

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                return;
            }
            this.a.start();
        }

        public c(y.b bVar) {
            this.a = bVar;
        }

        public boolean equals(Object obj) {
            if (!super.equals(obj) && obj != this.a) {
                return false;
            }
            return true;
        }
    }

    public synchronized void b(y.b bVar) {
        this.a.a(bVar);
    }

    public static q a() {
        return a.a;
    }
}
