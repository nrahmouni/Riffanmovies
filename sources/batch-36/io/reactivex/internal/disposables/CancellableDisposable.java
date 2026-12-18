package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import kg.a;
import lg.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class CancellableDisposable extends AtomicReference<f> implements b {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(f fVar) {
        super(fVar);
    }

    public void dispose() {
        f andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Exception e) {
                a.b(e);
                bh.a.s(e);
            }
        }
    }

    public boolean isDisposed() {
        if (get() == null) {
            return true;
        }
        return false;
    }
}
