package oi;

import kotlinx.coroutines.CoroutineDispatcher;
import mi.o;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l extends CoroutineDispatcher {
    public static final l a = new l();

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        b.g.w(runnable, k.h, false);
    }

    public void dispatchYield(kotlin.coroutines.d dVar, Runnable runnable) {
        b.g.w(runnable, k.h, true);
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        o.a(i);
        if (i >= k.d) {
            return this;
        }
        return super.limitedParallelism(i);
    }
}
