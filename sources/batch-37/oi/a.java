package oi;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import mi.e0;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a extends ExecutorCoroutineDispatcher implements Executor {
    public static final a b = new a();
    public static final CoroutineDispatcher c = l.a.limitedParallelism(e0.g("kotlinx.coroutines.io.parallelism", ci.i.b(64, e0.a()), 0, 0, 12, null));

    public Executor r() {
        return this;
    }

    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        c.dispatch(dVar, runnable);
    }

    public void dispatchYield(kotlin.coroutines.d dVar, Runnable runnable) {
        c.dispatchYield(dVar, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        dispatch(EmptyCoroutineContext.INSTANCE, runnable);
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        return l.a.limitedParallelism(i);
    }
}
