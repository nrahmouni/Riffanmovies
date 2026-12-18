package io.bidmachine.utils;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface SimpleSafeRunnable extends SafeRunnable {
    /* synthetic */ void onRun() throws Throwable;

    default void onThrows(@NonNull Throwable th) throws Throwable {
    }

    @Override // java.lang.Runnable
    @CallSuper
    /* bridge */ /* synthetic */ default void run() {
        super.run();
    }
}
