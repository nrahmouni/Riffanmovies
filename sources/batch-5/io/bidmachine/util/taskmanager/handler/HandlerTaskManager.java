package io.bidmachine.util.taskmanager.handler;

import android.os.Handler;
import android.os.Looper;
import io.bidmachine.util.taskmanager.BaseTaskManager;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: HandlerTaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class HandlerTaskManager extends BaseTaskManager {
    private final Handler handler;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandlerTaskManager(Looper looper) {
        this(new Handler(looper));
        p.g(looper, "looper");
    }

    public /* bridge */ /* synthetic */ void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    public /* bridge */ /* synthetic */ boolean executeSafely(Runnable runnable) {
        return super.executeSafely(runnable);
    }

    public /* bridge */ /* synthetic */ void schedule(Runnable runnable, long j, TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j, timeUnit);
    }

    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j) {
        return super.scheduleSafely(runnable, j);
    }

    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j, TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j, timeUnit);
    }

    public HandlerTaskManager(Handler handler) {
        p.g(handler, "handler");
        this.handler = handler;
    }

    public void cancelTask(Runnable runnable) throws Throwable {
        p.g(runnable, "task");
        this.handler.removeCallbacks(runnable);
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public void scheduleTask(Runnable runnable, long j) throws Throwable {
        p.g(runnable, "task");
        if (j > 0) {
            this.handler.postDelayed(runnable, j);
        } else if (isCurrentThread()) {
            runnable.run();
        } else {
            this.handler.post(runnable);
        }
    }

    private final boolean isCurrentThread() {
        return p.b(Looper.myLooper(), this.handler.getLooper());
    }
}
