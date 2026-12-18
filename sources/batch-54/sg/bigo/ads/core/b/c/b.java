package sg.bigo.ads.core.b.c;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.n.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    public static Handler a;
    private static final ExecutorService b = Executors.newFixedThreadPool(1, new c("Callback-Worker"));

    public static class a extends AbstractRunnableC0035b {
        private Future c;

        public a(Runnable runnable) {
            super(runnable);
        }

        @Override // sg.bigo.ads.core.b.c.b.AbstractRunnableC0035b
        public final void a() {
            Runnable runnable = this.a;
            if (runnable != null) {
                this.c = b.a(runnable);
            }
        }
    }

    /* JADX INFO: renamed from: sg.bigo.ads.core.b.c.b$b, reason: collision with other inner class name */
    public static abstract class AbstractRunnableC0035b implements Runnable {
        public final Runnable a;
        public final AtomicBoolean b = new AtomicBoolean(false);

        public AbstractRunnableC0035b(Runnable runnable) {
            this.a = runnable;
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b.get()) {
                return;
            }
            a();
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("BGAd-Callback-Handler");
        handlerThread.start();
        a = new Handler(handlerThread.getLooper());
    }

    public static Future<?> a(final Runnable runnable) {
        return b.submit(new Runnable() { // from class: sg.bigo.ads.core.b.c.b.1
            @Override // java.lang.Runnable
            public final void run() {
                Exception e;
                StringBuilder sb;
                try {
                    runnable.run();
                } catch (Exception e2) {
                    e = e2;
                    sb = new StringBuilder("callback thread get exception:");
                    sb.append(e.getLocalizedMessage());
                    sg.bigo.ads.core.b.c.a.a(sb.toString());
                } catch (Throwable th) {
                    e = th;
                    sb = new StringBuilder("callback thread get throwable:");
                    sb.append(e.getLocalizedMessage());
                    sg.bigo.ads.core.b.c.a.a(sb.toString());
                }
            }
        });
    }

    public static AbstractRunnableC0035b a(Runnable runnable, long j4) {
        a aVar = new a(runnable);
        a.postDelayed(aVar, j4);
        return aVar;
    }

    public static void a(AbstractRunnableC0035b abstractRunnableC0035b) {
        if (abstractRunnableC0035b != null) {
            abstractRunnableC0035b.b.set(true);
            if (abstractRunnableC0035b instanceof a) {
                a aVar = (a) abstractRunnableC0035b;
                if (aVar.c != null) {
                    Future future = aVar.c;
                    if ((future == null || future.isCancelled() || future.isDone()) ? false : true) {
                        future.cancel(true);
                    }
                }
            }
            a.removeCallbacks(abstractRunnableC0035b);
        }
    }
}
