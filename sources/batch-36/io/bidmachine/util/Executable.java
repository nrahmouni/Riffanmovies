package io.bidmachine.util;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: Executable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@FunctionalInterface
public interface Executable<I> {
    void execute(@NonNull I i);

    default boolean executeSafely(I i) {
        if (i == null) {
            return false;
        }
        execute(i);
        return true;
    }
}
