package o5;

import com.google.common.collect.r1;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ForwardingFuture.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class c<V> extends r1 implements Future<V> {
    public abstract Future<? extends V> e();

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return e().get();
    }

    @Override // java.util.concurrent.Future
    public V get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return e().get(j2, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return e().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return e().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return e().isDone();
    }
}
