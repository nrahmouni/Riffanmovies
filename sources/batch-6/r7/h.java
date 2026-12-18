package r7;

import android.util.SparseArray;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: FileDownloadThreadPool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    public ThreadPoolExecutor b;
    public int d;
    public SparseArray<DownloadLaunchRunnable> a = new SparseArray<>();
    public final String c = "Network";
    public int e = 0;

    public synchronized int b() {
        d();
        return this.a.size();
    }

    public final synchronized void d() {
        SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.a.keyAt(i);
            DownloadLaunchRunnable downloadLaunchRunnable = this.a.get(iKeyAt);
            if (downloadLaunchRunnable != null && downloadLaunchRunnable.r()) {
                sparseArray.put(iKeyAt, downloadLaunchRunnable);
            }
        }
        this.a = sparseArray;
    }

    public synchronized int e(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            DownloadLaunchRunnable downloadLaunchRunnableValueAt = this.a.valueAt(i2);
            if (downloadLaunchRunnableValueAt != null && downloadLaunchRunnableValueAt.r() && downloadLaunchRunnableValueAt.m() != i && str.equals(downloadLaunchRunnableValueAt.n())) {
                return downloadLaunchRunnableValueAt.m();
            }
        }
        return 0;
    }

    public synchronized List<Integer> f() {
        ArrayList arrayList;
        d();
        arrayList = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            SparseArray<DownloadLaunchRunnable> sparseArray = this.a;
            arrayList.add(Integer.valueOf(sparseArray.get(sparseArray.keyAt(i)).m()));
        }
        return arrayList;
    }

    public synchronized boolean g(int i) {
        DownloadLaunchRunnable downloadLaunchRunnable;
        downloadLaunchRunnable = this.a.get(i);
        return downloadLaunchRunnable != null && downloadLaunchRunnable.r();
    }

    public synchronized boolean h(int i) {
        if (b() > 0) {
            t7.d.i(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int iB = t7.e.b(i);
        if (t7.d.a) {
            t7.d.a(this, "change the max network thread count, from %d to %d", new Object[]{Integer.valueOf(this.d), Integer.valueOf(iB)});
        }
        List<Runnable> listShutdownNow = this.b.shutdownNow();
        this.b = t7.b.a(iB, "Network");
        if (listShutdownNow.size() > 0) {
            t7.d.i(this, "recreate the network thread pool and discard %d tasks", new Object[]{Integer.valueOf(listShutdownNow.size())});
        }
        this.d = iB;
        return true;
    }

    public h(int i) {
        this.b = t7.b.a(i, "Network");
        this.d = i;
    }

    public void a(int i) {
        d();
        synchronized (this) {
            DownloadLaunchRunnable downloadLaunchRunnable = this.a.get(i);
            if (downloadLaunchRunnable != null) {
                downloadLaunchRunnable.u();
                boolean zRemove = this.b.remove(downloadLaunchRunnable);
                if (t7.d.a) {
                    t7.d.a(this, "successful cancel %d %B", new Object[]{Integer.valueOf(i), Boolean.valueOf(zRemove)});
                }
            }
            this.a.remove(i);
        }
    }

    public void c(DownloadLaunchRunnable downloadLaunchRunnable) {
        downloadLaunchRunnable.v();
        synchronized (this) {
            this.a.put(downloadLaunchRunnable.m(), downloadLaunchRunnable);
        }
        this.b.execute(downloadLaunchRunnable);
        int i = this.e;
        if (i >= 600) {
            d();
            this.e = 0;
        } else {
            this.e = i + 1;
        }
    }
}
