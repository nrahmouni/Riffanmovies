package io.bidmachine.internal.utils;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import io.bidmachine.core.Logger;
import io.bidmachine.utils.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface LogSafeRunnable extends SafeRunnable {
    @Override // io.bidmachine.utils.SafeRunnable
    /* synthetic */ void onRun() throws Throwable;

    @Override // io.bidmachine.utils.SafeRunnable, java.lang.Runnable
    @CallSuper
    /* bridge */ /* synthetic */ default void run() {
        super.run();
    }

    @Override // io.bidmachine.utils.SafeRunnable
    @CallSuper
    default void onThrows(@NonNull Throwable th) throws Throwable {
        Logger.w(th);
    }
}
