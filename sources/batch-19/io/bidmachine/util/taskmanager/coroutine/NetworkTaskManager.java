package io.bidmachine.util.taskmanager.coroutine;

import hi.i2;
import hi.u0;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.b;

/* JADX INFO: compiled from: NetworkTaskManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class NetworkTaskManager extends CoroutineTaskManager {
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

    public NetworkTaskManager() {
        super(new b("NetworkTaskManager").plus(i2.b(null, 1, null)).plus(u0.b()));
    }
}
