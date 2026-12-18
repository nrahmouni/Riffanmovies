package io.bidmachine.rendering.utils.taskmanager;

import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import io.bidmachine.rendering.utils.Cancelable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class BaseTaskManager implements TaskManager {
    private void a(Runnable runnable, boolean z) {
        try {
            if (runnable instanceof Cancelable) {
                ((Cancelable) runnable).setCancel(z);
            }
        } catch (Throwable unused) {
        }
    }

    @CallSuper
    public void cancel(@NonNull Runnable runnable) {
        a(runnable, true);
    }

    @CallSuper
    public void execute(@NonNull Runnable runnable) {
        a(runnable, false);
    }

    public /* bridge */ /* synthetic */ void schedule(@NonNull Runnable runnable, long j2) {
        super.schedule(runnable, j2);
    }

    @CallSuper
    public void schedule(@NonNull Runnable runnable, long j2, @NonNull TimeUnit timeUnit) {
        a(runnable, false);
    }
}
