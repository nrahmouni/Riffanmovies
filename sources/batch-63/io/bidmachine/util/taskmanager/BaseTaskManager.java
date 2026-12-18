package io.bidmachine.util.taskmanager;

import ih.s;
import io.bidmachine.util.Cancelable;
import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: BaseTaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class BaseTaskManager implements TaskManager {
    @Override // io.bidmachine.util.taskmanager.TaskManager
    public void cancel(Runnable runnable) {
        p.g(runnable, "task");
        cancel(runnable, true);
    }

    public abstract void cancelTask(Runnable runnable) throws Throwable;

    @Override // io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ void execute(Runnable runnable) throws Throwable {
        super.execute(runnable);
    }

    @Override // io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ boolean executeSafely(Runnable runnable) {
        return super.executeSafely(runnable);
    }

    @Override // io.bidmachine.util.taskmanager.TaskManager
    public void schedule(Runnable runnable, long j2) throws Throwable {
        p.g(runnable, "task");
        cancel(runnable, false);
        scheduleTask(runnable, j2);
    }

    @Override // io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ void schedule(Runnable runnable, long j2, TimeUnit timeUnit) throws Throwable {
        super.schedule(runnable, j2, timeUnit);
    }

    @Override // io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j2) {
        return super.scheduleSafely(runnable, j2);
    }

    @Override // io.bidmachine.util.taskmanager.TaskManager
    public /* bridge */ /* synthetic */ boolean scheduleSafely(Runnable runnable, long j2, TimeUnit timeUnit) {
        return super.scheduleSafely(runnable, j2, timeUnit);
    }

    public abstract void scheduleTask(Runnable runnable, long j2) throws Throwable;

    private final void cancel(Runnable runnable, boolean z) {
        Cancelable cancelable = runnable instanceof Cancelable ? (Cancelable) runnable : null;
        if (cancelable != null) {
            try {
                cancelable.setCancel(z);
                s sVar = s.a;
            } catch (Throwable unused) {
            }
        }
        try {
            cancelTask(runnable);
            s sVar2 = s.a;
        } catch (Throwable unused2) {
        }
    }
}
