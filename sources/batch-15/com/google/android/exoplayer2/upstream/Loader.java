package com.google.android.exoplayer2.upstream;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import c5.o;
import e5.e0;
import e5.h0;
import e5.k;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Loader implements o {
    public static final c d = g(false, -9223372036854775807L);
    public static final c e = g(true, -9223372036854775807L);
    public static final c f;
    public static final c g;
    public final ExecutorService a;

    @Nullable
    public d<? extends e> b;

    @Nullable
    public IOException c;

    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    public interface b<T extends e> {
        void e(T t, long j, long j2, boolean z);

        void g(T t, long j, long j2);

        c l(T t, long j, long j2, IOException iOException, int i);
    }

    public static final class c {
        public final int a;
        public final long b;

        public c(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public boolean c() {
            int i = this.a;
            return i == 0 || i == 1;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public final class d<T extends e> extends Handler implements Runnable {
        public final int a;
        public final T b;
        public final long c;

        @Nullable
        public b<T> d;

        @Nullable
        public IOException e;
        public int f;

        @Nullable
        public Thread g;
        public boolean h;
        public volatile boolean i;

        public final void c() {
            this.e = null;
            Loader.this.a.execute((Runnable) e5.a.e(Loader.this.b));
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = !this.h;
                    this.g = Thread.currentThread();
                }
                if (z) {
                    e0.a("load:" + this.b.getClass().getSimpleName());
                    try {
                        this.b.load();
                        e0.c();
                    } catch (Throwable th) {
                        e0.c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.g = null;
                    Thread.interrupted();
                }
                if (this.i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e) {
                if (this.i) {
                    return;
                }
                obtainMessage(2, e).sendToTarget();
            } catch (Error e2) {
                k.d("LoadTask", "Unexpected error loading stream", e2);
                if (!this.i) {
                    obtainMessage(3, e2).sendToTarget();
                }
                throw e2;
            } catch (InterruptedException unused) {
                e5.a.f(this.h);
                if (this.i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (Exception e3) {
                k.d("LoadTask", "Unexpected exception loading stream", e3);
                if (this.i) {
                    return;
                }
                obtainMessage(2, new UnexpectedLoaderException(e3)).sendToTarget();
            } catch (OutOfMemoryError e4) {
                k.d("LoadTask", "OutOfMemory error loading stream", e4);
                if (this.i) {
                    return;
                }
                obtainMessage(2, new UnexpectedLoaderException(e4)).sendToTarget();
            }
        }

        public d(Looper looper, T t, b<T> bVar, int i, long j) {
            super(looper);
            this.b = t;
            this.d = bVar;
            this.a = i;
            this.c = j;
        }

        public void a(boolean z) {
            this.i = z;
            this.e = null;
            if (hasMessages(0)) {
                this.h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    this.h = true;
                    this.b.cancelLoad();
                    Thread thread = this.g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                }
            }
            if (z) {
                d();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) e5.a.e(this.d)).e(this.b, jElapsedRealtime, jElapsedRealtime - this.c, true);
                this.d = null;
            }
        }

        public final void d() {
            Loader.this.b = null;
        }

        public final long e() {
            return Math.min((this.f - 1) * 1000, 5000);
        }

        public void f(int i) throws IOException {
            IOException iOException = this.e;
            if (iOException != null && this.f > i) {
                throw iOException;
            }
        }

        public void g(long j) {
            e5.a.f(Loader.this.b == null);
            Loader.this.b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                c();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.i) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                c();
                return;
            }
            if (i == 3) {
                throw ((Error) message.obj);
            }
            d();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = jElapsedRealtime - this.c;
            b bVar = (b) e5.a.e(this.d);
            if (this.h) {
                bVar.e(this.b, jElapsedRealtime, j, false);
                return;
            }
            int i2 = message.what;
            if (i2 == 1) {
                try {
                    bVar.g(this.b, jElapsedRealtime, j);
                    return;
                } catch (RuntimeException e) {
                    k.d("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.c = new UnexpectedLoaderException(e);
                    return;
                }
            }
            if (i2 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.e = iOException;
            int i3 = this.f + 1;
            this.f = i3;
            c cVarL = bVar.l(this.b, jElapsedRealtime, j, iOException, i3);
            if (cVarL.a == 3) {
                Loader.this.c = this.e;
            } else if (cVarL.a != 2) {
                if (cVarL.a == 1) {
                    this.f = 1;
                }
                g(cVarL.b != -9223372036854775807L ? cVarL.b : e());
            }
        }
    }

    public interface e {
        void cancelLoad();

        void load() throws InterruptedException, IOException;
    }

    public interface f {
        void onLoaderReleased();
    }

    public static final class g implements Runnable {
        public final f a;

        @Override // java.lang.Runnable
        public void run() {
            this.a.onLoaderReleased();
        }

        public g(f fVar) {
            this.a = fVar;
        }
    }

    static {
        long j = -9223372036854775807L;
        f = new c(2, j);
        g = new c(3, j);
    }

    public void f() {
        this.c = null;
    }

    public void k() {
        l(null);
    }

    public static c g(boolean z, long j) {
        return new c(z ? 1 : 0, j);
    }

    public void e() {
        ((d) e5.a.h(this.b)).a(false);
    }

    public boolean h() {
        return this.c != null;
    }

    public boolean i() {
        return this.b != null;
    }

    public void j(int i) throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.b;
        if (dVar != null) {
            if (i == Integer.MIN_VALUE) {
                i = dVar.a;
            }
            dVar.f(i);
        }
    }

    public void l(@Nullable f fVar) {
        d<? extends e> dVar = this.b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.a.execute(new g(fVar));
        }
        this.a.shutdown();
    }

    public void maybeThrowError() throws IOException {
        j(Integer.MIN_VALUE);
    }

    public Loader(String str) {
        this.a = h0.g0(str);
    }

    public <T extends e> long m(T t, b<T> bVar, int i) {
        Looper looper = (Looper) e5.a.h(Looper.myLooper());
        this.c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t, bVar, i, jElapsedRealtime).g(0L);
        return jElapsedRealtime;
    }
}
