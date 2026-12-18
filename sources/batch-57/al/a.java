package al;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ExecutorThreadPool.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends uk.a implements d {
    public static final vk.c k = vk.b.a(a.class);
    public final ExecutorService j;

    public a(ExecutorService executorService) {
        this.j = executorService;
    }

    @Override // al.d
    public boolean E() {
        ExecutorService executorService = this.j;
        if (!(executorService instanceof ThreadPoolExecutor)) {
            return false;
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        return threadPoolExecutor.getPoolSize() == threadPoolExecutor.getMaximumPoolSize() && threadPoolExecutor.getQueue().size() >= threadPoolExecutor.getPoolSize() - threadPoolExecutor.getActiveCount();
    }

    @Override // al.d
    public boolean a0(Runnable runnable) {
        try {
            this.j.execute(runnable);
            return true;
        } catch (RejectedExecutionException e) {
            k.e(e);
            return false;
        }
    }

    public a() {
        this(new ThreadPoolExecutor(256, 256, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue()));
    }

    public void e0() throws Exception {
        super.e0();
        this.j.shutdownNow();
    }
}
