package io.bidmachine.rendering.utils.taskmanager;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class SingleThreadTaskManager extends BaseTaskManager {
    public abstract Handler a();

    public boolean b() {
        return Looper.myLooper() == a().getLooper();
    }

    public void cancel(@NonNull Runnable runnable) {
        super.cancel(runnable);
        a().removeCallbacks(runnable);
    }

    public void execute(@NonNull Runnable runnable) {
        super.execute(runnable);
        if (b()) {
            runnable.run();
        } else {
            a().post(runnable);
        }
    }

    public /* bridge */ /* synthetic */ void schedule(@NonNull Runnable runnable, long j4) {
        super.schedule(runnable, j4);
    }

    public void schedule(@NonNull Runnable runnable, long j4, @NonNull TimeUnit timeUnit) {
        super.schedule(runnable, j4, timeUnit);
        a().postDelayed(runnable, timeUnit.toMillis(j4));
    }
}
