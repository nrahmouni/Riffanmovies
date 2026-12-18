package io.bidmachine.rendering.internal;

import androidx.annotation.CallSuper;
import io.bidmachine.util.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface n extends SafeRunnable {
    /* synthetic */ void onRun() throws Throwable;

    default void onThrows(Throwable th) {
        o.b(th);
    }

    @Override // java.lang.Runnable
    @CallSuper
    /* bridge */ /* synthetic */ default void run() {
        super.run();
    }
}
