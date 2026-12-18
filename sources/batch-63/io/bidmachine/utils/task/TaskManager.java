package io.bidmachine.utils.task;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface TaskManager {
    void cancel(@NonNull CancelableTask cancelableTask);

    void execute(@NonNull Runnable runnable);

    void schedule(@NonNull CancelableTask cancelableTask, long j2, @NonNull TimeUnit timeUnit);

    default void schedule(@NonNull CancelableTask cancelableTask, long j2) {
        schedule(cancelableTask, j2, TimeUnit.MILLISECONDS);
    }
}
