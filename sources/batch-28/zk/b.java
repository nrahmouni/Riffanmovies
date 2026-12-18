package zk;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: SampleStatistic.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class b {
    public final AtomicLong a = new AtomicLong();
    public final AtomicLong b = new AtomicLong();
    public final AtomicLong c = new AtomicLong();
    public final AtomicLong d = new AtomicLong();

    public void a(long j) {
        long jAddAndGet = this.b.addAndGet(j);
        long jIncrementAndGet = this.c.incrementAndGet();
        if (jIncrementAndGet > 1) {
            long j2 = (10 * j) - ((jAddAndGet * 10) / jIncrementAndGet);
            this.d.addAndGet(j2 * j2);
        }
        tk.a.a(this.a, j);
    }
}
