package pl.droidsonroids.gif;

/* JADX INFO: compiled from: ConditionVariable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b {
    public volatile boolean a;

    public synchronized void a() throws InterruptedException {
        while (!this.a) {
            wait();
        }
    }

    public synchronized void b() {
        this.a = false;
    }

    public synchronized void c() {
        boolean z = this.a;
        this.a = true;
        if (!z) {
            notify();
        }
    }

    public synchronized void d(boolean z) {
        try {
            if (z) {
                c();
            } else {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
