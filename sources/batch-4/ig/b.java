package ig;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import fg.s;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: HandlerScheduler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b extends s {
    public final Handler b;
    public final boolean c;

    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class a extends s.c {
        public final Handler a;
        public final boolean b;
        public volatile boolean c;

        public void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @SuppressLint({"NewApi"})
        public jg.b c(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.c) {
                return io.reactivex.disposables.a.a();
            }
            RunnableC0008b runnableC0008b = new RunnableC0008b(this.a, bh.a.u(runnable));
            Message messageObtain = Message.obtain(this.a, runnableC0008b);
            messageObtain.obj = this;
            if (this.b) {
                messageObtain.setAsynchronous(true);
            }
            this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.c) {
                return runnableC0008b;
            }
            this.a.removeCallbacks(runnableC0008b);
            return io.reactivex.disposables.a.a();
        }

        public boolean isDisposed() {
            return this.c;
        }

        public a(Handler handler, boolean z) {
            this.a = handler;
            this.b = z;
        }
    }

    /* JADX INFO: renamed from: ig.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HandlerScheduler.java */
    public static final class RunnableC0008b implements Runnable, jg.b {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                bh.a.s(th);
            }
        }

        public RunnableC0008b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }
    }

    public s.c a() {
        return new a(this.b, this.c);
    }

    public jg.b d(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        RunnableC0008b runnableC0008b = new RunnableC0008b(this.b, bh.a.u(runnable));
        this.b.postDelayed(runnableC0008b, timeUnit.toMillis(j));
        return runnableC0008b;
    }

    public b(Handler handler, boolean z) {
        this.b = handler;
        this.c = z;
    }
}
