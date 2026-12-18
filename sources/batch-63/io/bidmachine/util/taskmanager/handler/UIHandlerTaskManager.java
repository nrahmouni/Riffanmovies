package io.bidmachine.util.taskmanager.handler;

import android.os.Looper;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: UIHandlerTaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class UIHandlerTaskManager extends HandlerTaskManager {
    @Override // io.bidmachine.util.taskmanager.BaseTaskManager, io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    @Override // io.bidmachine.util.taskmanager.BaseTaskManager, io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ boolean executeSafely(Runnable runnable) {
        return super.executeSafely(runnable);
    }

    @Override // io.bidmachine.util.taskmanager.BaseTaskManager, io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ void schedule(Runnable runnable, long j2, TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j2, timeUnit);
    }

    @Override // io.bidmachine.util.taskmanager.BaseTaskManager, io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j2) {
        return super.scheduleSafely(runnable, j2);
    }

    @Override // io.bidmachine.util.taskmanager.BaseTaskManager, io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j2, TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j2, timeUnit);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UIHandlerTaskManager() {
        Looper mainLooper = Looper.getMainLooper();
        p.f(mainLooper, "getMainLooper()");
        super(mainLooper);
    }
}
