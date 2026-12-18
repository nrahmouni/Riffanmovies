package mi;

import hi.l0;
import hi.w0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class n extends CoroutineDispatcher implements kotlinx.coroutines.d {
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(n.class, "runningWorkers");
    public final CoroutineDispatcher a;
    public final int b;
    public final /* synthetic */ kotlinx.coroutines.d c;
    public final q<Runnable> d;
    public final Object e;
    private volatile int runningWorkers;

    /* JADX INFO: compiled from: LimitedDispatcher.kt */
    public final class a implements Runnable {
        public Runnable a;

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (true) {
                try {
                    this.a.run();
                } catch (Throwable th) {
                    hi.h0.a(EmptyCoroutineContext.INSTANCE, th);
                }
                Runnable runnableW = n.this.w();
                if (runnableW == null) {
                    return;
                }
                this.a = runnableW;
                i++;
                if (i >= 16 && n.this.a.isDispatchNeeded(n.this)) {
                    n.this.a.dispatch(n.this, this);
                    return;
                }
            }
        }

        public a(Runnable runnable) {
            this.a = runnable;
        }
    }

    public w0 o(long j, Runnable runnable, kotlin.coroutines.d dVar) {
        return this.c.o(j, runnable, dVar);
    }

    public void p(long j, hi.n<? super ih.s> nVar) {
        this.c.p(j, nVar);
    }

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        Runnable runnableW;
        this.d.a(runnable);
        if (f.get(this) >= this.b || !x() || (runnableW = w()) == null) {
            return;
        }
        this.a.dispatch(this, new a(runnableW));
    }

    public void dispatchYield(kotlin.coroutines.d dVar, Runnable runnable) {
        Runnable runnableW;
        this.d.a(runnable);
        if (f.get(this) >= this.b || !x() || (runnableW = w()) == null) {
            return;
        }
        this.a.dispatchYield(this, new a(runnableW));
    }

    public final Runnable w() {
        while (true) {
            Runnable runnableD = this.d.d();
            if (runnableD != null) {
                return runnableD;
            }
            synchronized (this.e) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.d.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean x() {
        synchronized (this.e) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
            if (atomicIntegerFieldUpdater.get(this) >= this.b) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(CoroutineDispatcher coroutineDispatcher, int i) {
        kotlinx.coroutines.d dVar;
        this.a = coroutineDispatcher;
        this.b = i;
        if (coroutineDispatcher instanceof kotlinx.coroutines.d) {
            dVar = (kotlinx.coroutines.d) coroutineDispatcher;
        } else {
            dVar = null;
        }
        this.c = dVar == null ? l0.a() : dVar;
        this.d = new q<>(false);
        this.e = new Object();
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        o.a(i);
        if (i >= this.b) {
            return this;
        }
        return super.limitedParallelism(i);
    }
}
