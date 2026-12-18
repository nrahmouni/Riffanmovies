package io.bidmachine.util.taskmanager.handler;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BackgroundHandlerTaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class BackgroundHandlerTaskManager extends HandlerTaskManager {
    public /* bridge */ /* synthetic */ void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    public /* bridge */ /* synthetic */ boolean executeSafely(Runnable runnable) {
        return super.executeSafely(runnable);
    }

    public /* bridge */ /* synthetic */ void schedule(Runnable runnable, long j2, TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j2, timeUnit);
    }

    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j2) {
        return super.scheduleSafely(runnable, j2);
    }

    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j2, TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j2, timeUnit);
    }

    public BackgroundHandlerTaskManager() {
        HandlerThread handlerThread = new HandlerThread("BackgroundHandlerTaskManager");
        handlerThread.start();
        super(new Handler(handlerThread.getLooper()));
    }
}
