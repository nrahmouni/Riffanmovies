package io.bidmachine.rendering.utils.taskmanager;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface TaskManager {
    void cancel(@NonNull Runnable runnable);

    void execute(@NonNull Runnable runnable);

    void schedule(@NonNull Runnable runnable, long j2, @NonNull TimeUnit timeUnit);

    default void schedule(@NonNull Runnable runnable, long j2) {
        schedule(runnable, j2, TimeUnit.MILLISECONDS);
    }
}
