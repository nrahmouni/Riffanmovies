package hi;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e1 {
    public static final Executor a(CoroutineDispatcher coroutineDispatcher) {
        Executor executorR;
        ExecutorCoroutineDispatcher executorCoroutineDispatcher = coroutineDispatcher instanceof ExecutorCoroutineDispatcher ? (ExecutorCoroutineDispatcher) coroutineDispatcher : null;
        return (executorCoroutineDispatcher == null || (executorR = executorCoroutineDispatcher.r()) == null) ? new t0(coroutineDispatcher) : executorR;
    }

    public static final CoroutineDispatcher b(Executor executor) {
        CoroutineDispatcher coroutineDispatcher;
        t0 t0Var = executor instanceof t0 ? (t0) executor : null;
        return (t0Var == null || (coroutineDispatcher = t0Var.a) == null) ? new kotlinx.coroutines.g(executor) : coroutineDispatcher;
    }

    public static final ExecutorCoroutineDispatcher c(ExecutorService executorService) {
        return new kotlinx.coroutines.g(executorService);
    }
}
