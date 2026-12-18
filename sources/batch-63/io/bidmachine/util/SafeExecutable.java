package io.bidmachine.util;

import androidx.annotation.CallSuper;
import ih.s;
import wh.p;

/* JADX INFO: compiled from: SafeExecutable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface SafeExecutable<T> extends Executable<T> {
    /* bridge */ /* synthetic */ default boolean executeSafely(Object obj) {
        return super.executeSafely(obj);
    }

    void onExecute(T t) throws Throwable;

    default void onThrows(Throwable th) throws Throwable {
        p.g(th, "throwable");
    }

    @CallSuper
    default void execute(T t) {
        try {
            onExecute(t);
        } catch (Throwable th) {
            try {
                onThrows(th);
                s sVar = s.a;
            } catch (Throwable unused) {
            }
        }
    }
}
