package io.reactivex.disposables;

import java.util.concurrent.atomic.AtomicReference;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
abstract class ReferenceDisposable<T> extends AtomicReference<T> implements b {
    private static final long serialVersionUID = 6537757548749041217L;

    public abstract void onDisposed(T t);

    public ReferenceDisposable(T t) {
        super(ng.a.e(t, "value is null"));
    }

    public final void dispose() {
        T andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            onDisposed(andSet);
        }
    }

    public final boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }
}
