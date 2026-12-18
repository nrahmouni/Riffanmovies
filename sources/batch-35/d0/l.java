package d0;

import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ProxyCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class l {
    public final n a;
    public final d0.a b;
    public volatile Thread f;
    public volatile boolean g;
    public final Object c = new Object();
    public final Object d = new Object();
    public volatile int h = -1;
    public final AtomicInteger e = new AtomicInteger();

    /* JADX INFO: compiled from: ProxyCache.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.k();
        }
    }

    public void g(int i) {
        throw null;
    }

    public final synchronized void l() throws ProxyCacheException {
        boolean z = (this.f == null || this.f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.g && !this.b.d() && !z) {
            this.f = new Thread(new b(), "Source reader for " + this.a);
            this.f.start();
        }
    }

    public final void b() throws ProxyCacheException {
        int i = this.e.get();
        if (i < 1) {
            return;
        }
        this.e.set(0);
        throw new ProxyCacheException("Error reading source " + i + " times");
    }

    public final void c() {
        try {
            this.a.close();
        } catch (ProxyCacheException e) {
            h(new ProxyCacheException("Error closing source " + this.a, e));
        }
    }

    public void f(long j, long j2) {
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((j / j2) * 100.0f);
        boolean z = i != this.h;
        if ((j2 >= 0) && z) {
            g(i);
        }
        this.h = i;
    }

    public final void h(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            j.a("ProxyCache is interrupted");
        } else {
            j.b("ProxyCache error");
        }
    }

    public final void i() {
        this.h = 100;
        g(this.h);
    }

    public final void k() {
        long length = -1;
        long jAvailable = 0;
        try {
            jAvailable = this.b.available();
            this.a.a(jAvailable);
            length = this.a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int i = this.a.read(bArr);
                if (i == -1) {
                    n();
                    i();
                    break;
                }
                synchronized (this.d) {
                    if (d()) {
                        c();
                        e(jAvailable, length);
                        return;
                    }
                    this.b.e(bArr, i);
                }
                jAvailable += (long) i;
                e(jAvailable, length);
            }
        } catch (Throwable th) {
            try {
                this.e.incrementAndGet();
                h(th);
            } finally {
                c();
                e(jAvailable, length);
            }
        }
    }

    public void m() {
        synchronized (this.d) {
            j.a("Shutdown proxy for " + this.a);
            try {
                this.g = true;
                if (this.f != null) {
                    this.f.interrupt();
                }
                this.b.close();
            } catch (ProxyCacheException e) {
                h(e);
            }
        }
    }

    public final void n() throws ProxyCacheException {
        synchronized (this.d) {
            if (!d() && this.b.available() == this.a.length()) {
                this.b.complete();
            }
        }
    }

    public final void o() throws ProxyCacheException {
        synchronized (this.c) {
            try {
                try {
                    this.c.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l(n nVar, d0.a aVar) {
        this.a = (n) k.c(nVar);
        this.b = (d0.a) k.c(aVar);
    }

    public final boolean d() {
        if (!Thread.currentThread().isInterrupted() && !this.g) {
            return false;
        }
        return true;
    }

    public final void e(long j, long j2) {
        f(j, j2);
        synchronized (this.c) {
            this.c.notifyAll();
        }
    }

    public int j(byte[] bArr, long j, int i) throws ProxyCacheException {
        m.a(bArr, j, i);
        while (!this.b.d() && this.b.available() < ((long) i) + j && !this.g) {
            l();
            o();
            b();
        }
        int iF = this.b.f(bArr, j, i);
        if (this.b.d() && this.h != 100) {
            this.h = 100;
            g(100);
        }
        return iF;
    }
}
