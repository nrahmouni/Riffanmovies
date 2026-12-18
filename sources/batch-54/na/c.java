package na;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import wh.p;

/* JADX INFO: compiled from: WeakHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class c {
    public final Handler.Callback a;
    public final b b;
    public final Lock c;
    public final a d;

    /* JADX INFO: compiled from: WeakHandler.kt */
    public static final class a {
        public Lock a;
        public final Runnable b;
        public a c;
        public a d;
        public final RunnableC0010c e;

        public a(Lock lock, Runnable runnable) {
            p.g(lock, "lock");
            this.a = lock;
            this.b = runnable;
            this.e = new RunnableC0010c(new WeakReference(runnable), new WeakReference(this));
        }

        public final RunnableC0010c a() {
            return this.e;
        }

        public final void b(a aVar) {
            p.g(aVar, "candidate");
            this.a.lock();
            try {
                a aVar2 = this.c;
                if (aVar2 != null) {
                    p.d(aVar2);
                    aVar2.d = aVar;
                }
                aVar.c = this.c;
                this.c = aVar;
                aVar.d = this;
            } finally {
                this.a.unlock();
            }
        }

        public final RunnableC0010c c() {
            this.a.lock();
            try {
                a aVar = this.d;
                if (aVar != null) {
                    p.d(aVar);
                    aVar.c = this.c;
                }
                a aVar2 = this.c;
                if (aVar2 != null) {
                    p.d(aVar2);
                    aVar2.d = this.d;
                }
                this.d = null;
                this.c = null;
                return this.e;
            } finally {
                this.a.unlock();
            }
        }

        public final RunnableC0010c d(Runnable runnable) {
            p.g(runnable, "obj");
            this.a.lock();
            try {
                for (a aVar = this.c; aVar != null; aVar = aVar.c) {
                    if (aVar.b == runnable) {
                        return aVar.c();
                    }
                }
                return null;
            } finally {
                this.a.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: WeakHandler.kt */
    public static final class b extends Handler {
        public final WeakReference<Handler.Callback> a = null;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler.Callback callback;
            p.g(message, "msg");
            WeakReference<Handler.Callback> weakReference = this.a;
            if (weakReference == null || (callback = weakReference.get()) == null) {
                return;
            }
            callback.handleMessage(message);
        }
    }

    /* JADX INFO: renamed from: na.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WeakHandler.kt */
    public static final class RunnableC0010c implements Runnable {
        public final WeakReference<Runnable> a;
        public final WeakReference<a> b;

        public RunnableC0010c(WeakReference<Runnable> weakReference, WeakReference<a> weakReference2) {
            p.g(weakReference, "mDelegate");
            p.g(weakReference2, "mReference");
            this.a = weakReference;
            this.b = weakReference2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.a.get();
            a aVar = this.b.get();
            if (aVar != null) {
                aVar.c();
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final boolean a(Runnable runnable, long j4) {
        return this.b.postDelayed(c(runnable), j4);
    }

    public final void b(Runnable runnable) {
        p.g(runnable, "r");
        RunnableC0010c runnableC0010cD = this.d.d(runnable);
        if (runnableC0010cD != null) {
            this.b.removeCallbacks(runnableC0010cD);
        }
    }

    public final RunnableC0010c c(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("Runnable can't be null");
        }
        a aVar = new a(this.c, runnable);
        this.d.b(aVar);
        return aVar.a();
    }

    public c() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.c = reentrantLock;
        this.d = new a(reentrantLock, null);
        this.a = null;
        this.b = new b();
    }
}
