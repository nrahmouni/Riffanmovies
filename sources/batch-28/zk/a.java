package zk;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: CounterStatistic.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class a {
    public final AtomicLong a = new AtomicLong();
    public final AtomicLong b = new AtomicLong();
    public final AtomicLong c = new AtomicLong();

    public void a(long j) {
        long jAddAndGet = this.b.addAndGet(j);
        if (j > 0) {
            this.c.addAndGet(j);
        }
        tk.a.a(this.a, jAddAndGet);
    }

    public void b() {
        a(-1L);
    }

    public void c() {
        a(1L);
    }
}
