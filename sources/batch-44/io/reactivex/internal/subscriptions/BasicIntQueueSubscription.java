package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import og.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements e<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    public abstract /* synthetic */ void cancel();

    public abstract /* synthetic */ void clear();

    public abstract /* synthetic */ boolean isEmpty();

    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public abstract /* synthetic */ T poll() throws Exception;

    public abstract /* synthetic */ void request(long j2);

    public abstract /* synthetic */ int requestFusion(int i);

    public final boolean offer(T t, T t3) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
