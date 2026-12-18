package io.bidmachine.util;

import androidx.annotation.CallSuper;
import ih.s;
import wh.p;

/* JADX INFO: compiled from: SafeRunnable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface SafeRunnable extends Runnable {
    void onRun() throws Throwable;

    default void onThrows(Throwable th) throws Throwable {
        p.g(th, "throwable");
    }

    @Override // java.lang.Runnable
    @CallSuper
    default void run() {
        try {
            onRun();
        } catch (Throwable th) {
            try {
                onThrows(th);
                s sVar = s.a;
            } catch (Throwable unused) {
            }
        }
    }
}
