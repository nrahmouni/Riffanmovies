package io.bidmachine.rendering.internal;

import androidx.annotation.CallSuper;
import io.bidmachine.util.SafeExecutable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface m extends SafeExecutable {
    @CallSuper
    /* bridge */ /* synthetic */ default void execute(Object obj) {
        super.execute(obj);
    }

    /* bridge */ /* synthetic */ default boolean executeSafely(Object obj) {
        return super.executeSafely(obj);
    }

    /* synthetic */ void onExecute(Object obj) throws Throwable;

    default void onThrows(Throwable th) {
        o.b(th);
    }
}
