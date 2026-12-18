package io.bidmachine.util.taskmanager;

import java.util.concurrent.TimeUnit;
import wh.p;

/* JADX INFO: compiled from: TaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface TaskManager {
    void cancel(Runnable runnable);

    void schedule(Runnable runnable, long j2) throws Throwable;

    default boolean scheduleSafely(Runnable runnable, long j2) {
        Boolean bool;
        p.g(runnable, "task");
        try {
            schedule(runnable, j2);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return p.b(bool, Boolean.TRUE);
    }

    default void execute(Runnable runnable) throws Throwable {
        p.g(runnable, "task");
        schedule(runnable, 0L);
    }

    default boolean executeSafely(Runnable runnable) {
        Boolean bool;
        p.g(runnable, "task");
        try {
            execute(runnable);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return p.b(bool, Boolean.TRUE);
    }

    default void schedule(Runnable runnable, long j2, TimeUnit timeUnit) throws Throwable {
        p.g(runnable, "task");
        p.g(timeUnit, "timeUnit");
        schedule(runnable, timeUnit.toMillis(j2));
    }

    default boolean scheduleSafely(Runnable runnable, long j2, TimeUnit timeUnit) {
        Boolean bool;
        p.g(runnable, "task");
        p.g(timeUnit, "timeUnit");
        try {
            schedule(runnable, j2, timeUnit);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
            bool = null;
        }
        return p.b(bool, Boolean.TRUE);
    }
}
